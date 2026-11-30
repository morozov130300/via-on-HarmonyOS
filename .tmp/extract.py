import re, sys, io, json, os

ROOT = r"D:\Uia\via_v7.5.0反编译产物"
SRC = os.path.join(ROOT, "sources")
RES = os.path.join(ROOT, "resources", "res")

def parse_r_fields(path):
    fields = {}
    with io.open(path, encoding="utf-8") as f:
        for m in re.finditer(r"public static int (\w+) = (\d+);", f.read()):
            fields[m.group(1)] = int(m.group(2))
    return fields

def parse_public():
    id2name = {}
    with io.open(os.path.join(RES, "values", "public.xml"), encoding="utf-8") as f:
        for m in re.finditer(r'<public type="(\w+)" name="(\w+)" id="0x([0-9a-fA-F]+)"', f.read()):
            id2name[(m.group(1), int(m.group(3), 16))] = m.group(2)
    return id2name

def parse_strings(dirname):
    texts = {}
    p = os.path.join(RES, dirname, "strings.xml")
    with io.open(p, encoding="utf-8") as f:
        content = f.read()
    for m in re.finditer(r'<string name="(\w+)">([^<]*(?:<[^/][^>]*>[^<]*)*)</string>', content):
        texts[m.group(1)] = m.group(2)
    return texts

def parse_arrays():
    arrs = {}
    p = os.path.join(RES, "values", "arrays.xml")
    with io.open(p, encoding="utf-8") as f:
        content = f.read()
    for m in re.finditer(r'<array name="(\w+)">(.*?)</array>', content, re.S):
        items = re.findall(r"<item>(@string/(\w+))</item>", m.group(2))
        arrs[m.group(1)] = [i[1] for i in items]
    return arrs

rfields = parse_r_fields(os.path.join(SRC, "w7", "u.java"))          # string ids used as w7.u.X
rfields_j = parse_r_fields(os.path.join(SRC, "w7", "j.java"))        # array ids used as w7.j.X
pub = parse_public()
en = parse_strings("values")
zh = parse_strings("values-zh-rCN")
arrays = parse_arrays()

# id(hex)->name only for strings/arrays
idname = {}
for (t, i), n in pub.items():
    if t in ("string", "array"):
        idname[i] = (t, n)

def res_text(name, lang="zh"):
    d = zh if lang == "zh" else en
    return d.get(name, en.get(name, "?" + name))

def fld_to_name(v):
    t, n = idname.get(v, (None, None))
    return n

providers = [
    ("hb", "b4", "e4"), ("hb", "u", "k3"), ("nb", "n", "h3"), ("w7", "s3"),
    ("y7", "d", "j3"), ("y7", "t0", "F3"), ("hb", "y4", "l3"), ("jb", "k5", "t3"),
    ("jb", "v5", "r3"), ("jb", "r0", "q3"), ("jb", "n1", "r3"), ("jb", "y1", "q3"),
    ("jb", "i0", "h3"), ("jb", "u3", "h3"), ("jb", "i", "q3"), ("jb", "e0", "q3"),
    ("jb", "f3", "q3"), ("jb", "j2", "q3"), ("jb", "t", "q3"), ("jb", "u2", "q3"),
    ("jb", "q3", "q3"), ("jb", "z5", "g3"), ("jb", "c1", "q3"), ("va", "e1", "r3"),
    ("hb", "o4", "m3"), ("hb", "o5", "l3"), ("hb", "l7", "p3"), ("g8", "s", "r3"),
    ("g8", "w", "i3"), ("hb", "b6", "k3"), ("hb", "i6", "q3"), ("y8", "o", "j3"),
    ("hb", "v4", "o3"), ("hb", "c8", "g3"), ("b9", "q", "t3"),
    ("c9", "t", "h3"), ("c9", "u", "Z2"), ("c9", "h", "h3"), ("c9", "k", "Z2"),
    ("c9", "x", "b3"), ("hb", "y4", "g3"), ("hb", "z", "i3"), ("oa", "f1", "b4"),
    ("hb", "b2", "i3"), ("hb", "d", "i3"), ("hb", "n0", "q3"),
]

def extract_method(pkg, cls, method):
    path = os.path.join(SRC, pkg, cls + ".java")
    if not os.path.exists(path):
        return None, "NOFILE %s/%s" % (pkg, cls)
    with io.open(path, encoding="utf-8") as f:
        content = f.read()
    # find "public static List METHOD(Context..." then balance braces
    m = re.search(r"(?:public|private)?\s*static\s+List\s+" + re.escape(method) + r"\s*\(", content)
    if not m:
        return None, "NOMETHOD"
    i = content.index("{", m.end() - 1) if False else content.find("{", m.start())
    depth = 0; j = i
    while j < len(content):
        if content[j] == "{": depth += 1
        elif content[j] == "}":
            depth -= 1
            if depth == 0: break
        j += 1
    return content[m.start():j+1], None

out = io.open(r"D:\Uia\.tmp\providers_dump.txt", "w", encoding="utf-8")
summary = []
for pkg, cls, method in providers:
    body, err = extract_method(pkg, cls, method)
    if err:
        summary.append("%s.%s.%s: %s" % (pkg, cls, method, err))
        continue
    out.write("===== %s.%s.%s =====\n%s\n\n" % (pkg, cls, method, body))
out.close()
print("\n".join(summary) if summary else "ALL OK")
