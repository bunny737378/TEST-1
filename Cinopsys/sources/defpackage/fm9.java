package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fm9 extends am9 {
    public final List c;
    public final List d;

    public fm9() {
        super(53, 54);
        this.c = bn1.O("CREATE_SMART_LIST", "UPDATE_SMART_LIST", "DELETE_SMART_LIST");
        this.d = bn1.O("CREATE_SAVED_FILTER", "UPDATE_SAVED_FILTER", "DELETE_SAVED_FILTER");
    }

    @Override // defpackage.am9
    public final void a(bjd bjdVar) {
        qt.u(bjdVar, "DROP INDEX IF EXISTS `index_smart_lists_local_id`");
        qt.u(bjdVar, "DROP INDEX IF EXISTS `index_smart_lists_backend_id`");
        qt.u(bjdVar, "ALTER TABLE `smart_lists` RENAME TO `saved_filters`");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_saved_filters_local_id` ON `saved_filters` (`local_id`)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_saved_filters_backend_id` ON `saved_filters` (`backend_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `smart_lists` (\n    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n    `local_id` TEXT NOT NULL,\n    `backend_id` TEXT,\n    `rank` INTEGER NOT NULL,\n    `name` TEXT NOT NULL,\n    `source` TEXT NOT NULL,\n    `media_type` TEXT NOT NULL,\n    `filters` TEXT NOT NULL,\n    `privacy` TEXT NOT NULL,\n    `updated_at` TEXT NOT NULL\n)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_smart_lists_local_id` ON `smart_lists` (`local_id`)");
        qt.u(bjdVar, "CREATE UNIQUE INDEX IF NOT EXISTS `index_smart_lists_backend_id` ON `smart_lists` (`backend_id`)");
        ArrayList arrayListF1 = ql2.F1(this.c, this.d);
        int size = arrayListF1.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListF1.get(i);
            i++;
            k3b k3bVar = (k3b) obj;
            qt.u(bjdVar, bjb.q("UPDATE sync_queue SET operation_type = '", (String) k3bVar.t, "' WHERE operation_type = '", (String) k3bVar.q, "'"));
        }
        qt.u(bjdVar, "UPDATE sync_metadata SET category = 'SAVED_FILTERS' WHERE category = 'SMART_LISTS'");
    }
}
