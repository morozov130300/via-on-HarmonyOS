import BackupExtensionAbility from "@ohos:application.BackupExtensionAbility";
import type { BundleVersion } from "@ohos:application.BackupExtensionAbility";
import Logger from "@normalized:N&&&entry/src/main/ets/common/Logger&";
export default class EntryBackupAbility extends BackupExtensionAbility {
    async onBackup() {
        Logger.info('testTag', 'onBackup ok');
        await Promise.resolve();
    }
    async onRestore(bundleVersion: BundleVersion) {
        Logger.info('testTag', 'onRestore ok', JSON.stringify(bundleVersion));
        await Promise.resolve();
    }
}
