"""Publish the complete set of tracked packages for one nightly channel."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import re
import shutil
import subprocess
import tempfile
import zipfile


def output(*args):
    return subprocess.check_output(args, encoding="utf-8").strip()


def asset_name(path, channel):
    # GitHub 附件目录是扁平的。用构建产品区分相同的模块文件名。
    stem = path.stem
    if "build" in path.parts and "outputs" in path.parts:
        product = path.parts[path.parts.index("build") + 1]
        if product != "default" and "-default" in stem:
            stem = stem.replace("-default", "-" + product, 1)
    if channel == "crx":
        stem = re.sub(r"(-(un)?signed)?$", r"-crx\1", stem, count=1)
    return stem + path.suffix


def packages(channel, config):
    files = output("git", "ls-files", "-z", "--", "*.hap", "*.app").split("\0")
    assets = {}
    for path in sorted(Path(name) for name in files if name):
        if path.is_symlink() or not path.is_file():
            raise ValueError(f"找不到有效安装包：{path}")
        name = asset_name(path, channel)
        if name in assets:
            raise ValueError(f"附件重名：{assets[name][0]} 和 {path}")
        with zipfile.ZipFile(path) as archive:
            if archive.testzip():
                raise ValueError(f"安装包损坏：{path}")
            if path.suffix == ".hap":
                app = json.loads(archive.read("module.json"))["app"]
                if any(app[key] != config[key] for key in ("bundleName", "versionName", "versionCode")):
                    raise ValueError(f"包内版本与配置不一致：{path}")
                routes = archive.read("resources/base/profile/router_map.json")
                if (b"CrxExtensionsPage" in routes) != (channel == "crx"):
                    raise ValueError(f"安装包与发布渠道不匹配：{path}")
        digest = "sha256:" + hashlib.sha256(path.read_bytes()).hexdigest()
        assets[name] = path, digest
        print(f"{path} -> {name}  {digest}")
    if not assets:
        raise ValueError("未跟踪任何安装包")
    return assets


def release_info(tag):
    return json.loads(output("gh", "api", f"repos/{os.environ['GH_REPO']}/releases/tags/{tag}"))


def release_assets(release):
    return {item["name"]: item for item in release["assets"] if item["state"] == "uploaded"}


def publish(channel, config, assets):
    crx = channel == "crx"
    version, code = config["versionName"], config["versionCode"]
    tag = f"v{version}{'-crx' if crx else ''}-nightly-build"
    title = f"{version} ({code}){' CRX' if crx else ''} nightly-build"
    # CRX 的标签只能指向公开仓提交，发布说明也不取私有提交信息。
    target = "main" if crx else output("git", "rev-parse", "HEAD")
    notes = (f"Uia {version}（{code}）CRX 扩展预发布版。" if crx
             else output("git", "log", "-1", "--format=%B"))
    notes += "\n\ndefault 为调试版，sideload 为侧载版。signed 为已签名包，unsigned 为未签名包。"
    existing = subprocess.run(["gh", "release", "view", tag], stdout=subprocess.DEVNULL).returncode == 0
    previous = release_info(tag) if existing else {}
    remote = release_assets(previous) if existing else {}
    # 迁移旧附件名，保留已有附件的 ID。
    legacy = "entry-default-unsigned.hap"
    renamed = "entry-default-crx-unsigned.hap"
    if crx and legacy in remote and renamed in assets and renamed not in remote:
        item = remote.pop(legacy)
        output("gh", "api", "--method", "PATCH", f"repos/{os.environ['GH_REPO']}/releases/assets/{item['id']}",
               "-f", f"name={renamed}")
        remote[renamed] = item
    pending = [name for name, (_, digest) in assets.items() if remote.get(name, {}).get("digest") != digest]
    metadata = ["--title", title, "--notes", notes, "--prerelease", "--latest=false"]
    with tempfile.TemporaryDirectory() as folder:
        upload = [shutil.copyfile(assets[name][0], Path(folder) / name) for name in pending]
        if not existing:
            subprocess.run(["gh", "release", "create", tag, *upload, "--target", target, *metadata], check=True)
        elif upload:
            subprocess.run(["gh", "release", "upload", tag, *upload, "--clobber"], check=True)
    published = release_assets(release_info(tag))
    for name, (_, digest) in assets.items():
        if published.get(name, {}).get("digest") != digest:
            raise ValueError(f"公开附件 SHA-256 校验失败：{name}")
    if existing and (pending or previous["name"] != title or not previous["prerelease"] or not previous["body"]):
        if not crx:
            output("gh", "api", "--method", "PATCH", f"repos/{os.environ['GH_REPO']}/git/refs/tags/{tag}",
                   "-f", f"sha={target}")
        subprocess.run(["gh", "release", "edit", tag, *metadata], check=True)
    print(f"{tag}: 已核对 {len(assets)} 个附件，上传 {len(pending)} 个")


if __name__ == "__main__":
    parser = argparse.ArgumentParser()
    parser.add_argument("channel", choices=("main", "crx"))
    parser.add_argument("--check", action="store_true")
    args = parser.parse_args()
    app = json.loads(Path("AppScope/app.json5").read_text(encoding="utf-8"))["app"]
    if not re.fullmatch(r"\d+\.\d+\.\d+", app["versionName"]) or not re.fullmatch(r"\d{8}", str(app["versionCode"])):
        raise ValueError("应用版本格式有误")
    artifacts = packages(args.channel, app)
    if not args.check:
        publish(args.channel, app, artifacts)
