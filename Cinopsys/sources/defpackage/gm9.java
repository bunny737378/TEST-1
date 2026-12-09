package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gm9 extends am9 {
    public final /* synthetic */ byte c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gm9(byte b) {
        super(64, 66);
        this.c = b;
        switch (b) {
            case 1:
                super(65, 66);
                break;
            case 2:
                super(66, 67);
                break;
            case 3:
                super(67, 68);
                break;
            case 4:
                super(68, 69);
                break;
            case 5:
                super(69, 70);
                break;
            case 6:
                super(70, 71);
                break;
            case 7:
                super(71, 72);
                break;
            default:
                break;
        }
    }

    @Override // defpackage.am9
    public final void a(bjd bjdVar) {
        switch (this.c) {
            case 0:
                break;
            case 1:
                qt.u(bjdVar, "DROP TABLE IF EXISTS `achievement_unlocks`");
                qt.u(bjdVar, "DROP TABLE IF EXISTS `achievement_state`");
                break;
            case 2:
                qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `title_countries` (`tmdb_id` INTEGER NOT NULL, `media_type` TEXT NOT NULL, `country` TEXT NOT NULL, PRIMARY KEY(`tmdb_id`, `media_type`, `country`))");
                qt.u(bjdVar, "UPDATE credits SET updated_at = 0");
                break;
            case 3:
                qt.u(bjdVar, "ALTER TABLE `local_lists` ADD COLUMN `show_progress` INTEGER NOT NULL DEFAULT 0");
                break;
            case 4:
                qt.u(bjdVar, "ALTER TABLE `local_list_items` ADD COLUMN `runtime` INTEGER");
                break;
            case 5:
                qt.u(bjdVar, "ALTER TABLE `unsynced_item` ADD COLUMN `held_because` TEXT");
                break;
            case 6:
                qt.u(bjdVar, "ALTER TABLE `local_lists` ADD COLUMN `media_type` TEXT");
                break;
            default:
                qt.u(bjdVar, "ALTER TABLE `watch_history` ADD COLUMN `pushed_at` INTEGER NOT NULL DEFAULT 0");
                break;
        }
    }

    private final void b(bjd bjdVar) {
    }
}
