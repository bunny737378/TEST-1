package defpackage;

import androidx.work.impl.WorkDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class ybk extends zgd {
    public final /* synthetic */ WorkDatabase_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ybk(WorkDatabase_Impl workDatabase_Impl) {
        super(24, "08b926448d86528e697981ddd30459f7", "149fd8ad55885d3fe3549a37a0163243");
        this.d = workDatabase_Impl;
    }

    @Override // defpackage.zgd
    public final void a(bjd bjdVar) {
        bjdVar.getClass();
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT NOT NULL, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `last_enqueue_time` INTEGER NOT NULL DEFAULT -1, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `period_count` INTEGER NOT NULL DEFAULT 0, `generation` INTEGER NOT NULL DEFAULT 0, `next_schedule_time_override` INTEGER NOT NULL DEFAULT 9223372036854775807, `next_schedule_time_override_generation` INTEGER NOT NULL DEFAULT 0, `stop_reason` INTEGER NOT NULL DEFAULT -256, `trace_tag` TEXT, `backoff_on_system_interruptions` INTEGER, `required_network_type` INTEGER NOT NULL, `required_network_request` BLOB NOT NULL DEFAULT x'', `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB NOT NULL, PRIMARY KEY(`id`))");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_WorkSpec_last_enqueue_time` ON `WorkSpec` (`last_enqueue_time`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `generation` INTEGER NOT NULL DEFAULT 0, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`, `generation`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qt.u(bjdVar, "CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
        qt.u(bjdVar, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        qt.u(bjdVar, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '08b926448d86528e697981ddd30459f7')");
    }

    @Override // defpackage.zgd
    public final void b(bjd bjdVar) {
        bjdVar.getClass();
        qt.u(bjdVar, "DROP TABLE IF EXISTS `Dependency`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `WorkSpec`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `WorkTag`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `SystemIdInfo`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `WorkName`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `WorkProgress`");
        qt.u(bjdVar, "DROP TABLE IF EXISTS `Preference`");
    }

    @Override // defpackage.zgd
    public final void c(bjd bjdVar) {
        bjdVar.getClass();
    }

    @Override // defpackage.zgd
    public final void d(bjd bjdVar) {
        bjdVar.getClass();
        qt.u(bjdVar, "PRAGMA foreign_keys = ON");
        y87 y87VarF = this.d.f();
        eji ejiVar = y87VarF.b;
        ejiVar.getClass();
        jjd jjdVarF0 = bjdVar.f0("PRAGMA query_only");
        try {
            jjdVarF0.Z();
            boolean zC = jjdVarF0.C();
            bv3.l(jjdVarF0, null);
            if (!zC) {
                qt.u(bjdVar, "PRAGMA temp_store = MEMORY");
                qt.u(bjdVar, "PRAGMA recursive_triggers = 1");
                qt.u(bjdVar, "DROP TABLE IF EXISTS room_table_modification_log");
                if (ejiVar.a) {
                    qt.u(bjdVar, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    qt.u(bjdVar, edg.B0("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", "", false));
                }
                bc4 bc4Var = (bc4) ejiVar.h;
                ReentrantLock reentrantLock = (ReentrantLock) bc4Var.c;
                reentrantLock.lock();
                try {
                    bc4Var.a = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (y87VarF.g) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                bv3.l(jjdVarF0, th2);
                throw th3;
            }
        }
    }

    @Override // defpackage.zgd
    public final void e(bjd bjdVar) {
        bjdVar.getClass();
    }

    @Override // defpackage.zgd
    public final void f(bjd bjdVar) {
        bjdVar.getClass();
        jz1.y(bjdVar);
    }

    @Override // defpackage.zgd
    public final hl g(bjd bjdVar) {
        bjdVar.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("work_spec_id", new mwg("work_spec_id", "TEXT", true, 1, null, 1));
        linkedHashMap.put("prerequisite_id", new mwg("prerequisite_id", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new owg("WorkSpec", "CASCADE", "CASCADE", bn1.N("work_spec_id"), bn1.N("id")));
        linkedHashSet.add(new owg("WorkSpec", "CASCADE", "CASCADE", bn1.N("prerequisite_id"), bn1.N("id")));
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new qwg("index_Dependency_work_spec_id", false, bn1.N("work_spec_id"), bn1.N("ASC")));
        linkedHashSet2.add(new qwg("index_Dependency_prerequisite_id", false, bn1.N("prerequisite_id"), bn1.N("ASC")));
        swg swgVar = new swg("Dependency", linkedHashMap, linkedHashSet, linkedHashSet2);
        swg swgVarV = s6e.V(bjdVar, "Dependency");
        if (!swgVar.equals(swgVarV)) {
            return new hl(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + swgVar + "\n Found:\n" + swgVarV);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new mwg("id", "TEXT", true, 1, null, 1));
        linkedHashMap2.put("state", new mwg("state", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("worker_class_name", new mwg("worker_class_name", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("input_merger_class_name", new mwg("input_merger_class_name", "TEXT", true, 0, null, 1));
        linkedHashMap2.put("input", new mwg("input", "BLOB", true, 0, null, 1));
        linkedHashMap2.put("output", new mwg("output", "BLOB", true, 0, null, 1));
        linkedHashMap2.put("initial_delay", new mwg("initial_delay", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("interval_duration", new mwg("interval_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("flex_duration", new mwg("flex_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("run_attempt_count", new mwg("run_attempt_count", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("backoff_policy", new mwg("backoff_policy", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("backoff_delay_duration", new mwg("backoff_delay_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("last_enqueue_time", new mwg("last_enqueue_time", "INTEGER", true, 0, "-1", 1));
        linkedHashMap2.put("minimum_retention_duration", new mwg("minimum_retention_duration", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("schedule_requested_at", new mwg("schedule_requested_at", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("run_in_foreground", new mwg("run_in_foreground", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("out_of_quota_policy", new mwg("out_of_quota_policy", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("period_count", new mwg("period_count", "INTEGER", true, 0, "0", 1));
        linkedHashMap2.put("generation", new mwg("generation", "INTEGER", true, 0, "0", 1));
        linkedHashMap2.put("next_schedule_time_override", new mwg("next_schedule_time_override", "INTEGER", true, 0, "9223372036854775807", 1));
        linkedHashMap2.put("next_schedule_time_override_generation", new mwg("next_schedule_time_override_generation", "INTEGER", true, 0, "0", 1));
        linkedHashMap2.put("stop_reason", new mwg("stop_reason", "INTEGER", true, 0, "-256", 1));
        linkedHashMap2.put("trace_tag", new mwg("trace_tag", "TEXT", false, 0, null, 1));
        linkedHashMap2.put("backoff_on_system_interruptions", new mwg("backoff_on_system_interruptions", "INTEGER", false, 0, null, 1));
        linkedHashMap2.put("required_network_type", new mwg("required_network_type", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("required_network_request", new mwg("required_network_request", "BLOB", true, 0, "x''", 1));
        linkedHashMap2.put("requires_charging", new mwg("requires_charging", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("requires_device_idle", new mwg("requires_device_idle", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("requires_battery_not_low", new mwg("requires_battery_not_low", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("requires_storage_not_low", new mwg("requires_storage_not_low", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("trigger_content_update_delay", new mwg("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("trigger_max_content_delay", new mwg("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
        linkedHashMap2.put("content_uri_triggers", new mwg("content_uri_triggers", "BLOB", true, 0, null, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new qwg("index_WorkSpec_schedule_requested_at", false, bn1.N("schedule_requested_at"), bn1.N("ASC")));
        linkedHashSet4.add(new qwg("index_WorkSpec_last_enqueue_time", false, bn1.N("last_enqueue_time"), bn1.N("ASC")));
        swg swgVar2 = new swg("WorkSpec", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        swg swgVarV2 = s6e.V(bjdVar, "WorkSpec");
        if (!swgVar2.equals(swgVarV2)) {
            return new hl(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + swgVar2 + "\n Found:\n" + swgVarV2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("tag", new mwg("tag", "TEXT", true, 1, null, 1));
        linkedHashMap3.put("work_spec_id", new mwg("work_spec_id", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet5 = new LinkedHashSet();
        linkedHashSet5.add(new owg("WorkSpec", "CASCADE", "CASCADE", bn1.N("work_spec_id"), bn1.N("id")));
        LinkedHashSet linkedHashSet6 = new LinkedHashSet();
        linkedHashSet6.add(new qwg("index_WorkTag_work_spec_id", false, bn1.N("work_spec_id"), bn1.N("ASC")));
        swg swgVar3 = new swg("WorkTag", linkedHashMap3, linkedHashSet5, linkedHashSet6);
        swg swgVarV3 = s6e.V(bjdVar, "WorkTag");
        if (!swgVar3.equals(swgVarV3)) {
            return new hl(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + swgVar3 + "\n Found:\n" + swgVarV3);
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        linkedHashMap4.put("work_spec_id", new mwg("work_spec_id", "TEXT", true, 1, null, 1));
        linkedHashMap4.put("generation", new mwg("generation", "INTEGER", true, 2, "0", 1));
        linkedHashMap4.put("system_id", new mwg("system_id", "INTEGER", true, 0, null, 1));
        LinkedHashSet linkedHashSet7 = new LinkedHashSet();
        linkedHashSet7.add(new owg("WorkSpec", "CASCADE", "CASCADE", bn1.N("work_spec_id"), bn1.N("id")));
        swg swgVar4 = new swg("SystemIdInfo", linkedHashMap4, linkedHashSet7, new LinkedHashSet());
        swg swgVarV4 = s6e.V(bjdVar, "SystemIdInfo");
        if (!swgVar4.equals(swgVarV4)) {
            return new hl(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + swgVar4 + "\n Found:\n" + swgVarV4);
        }
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        linkedHashMap5.put("name", new mwg("name", "TEXT", true, 1, null, 1));
        linkedHashMap5.put("work_spec_id", new mwg("work_spec_id", "TEXT", true, 2, null, 1));
        LinkedHashSet linkedHashSet8 = new LinkedHashSet();
        linkedHashSet8.add(new owg("WorkSpec", "CASCADE", "CASCADE", bn1.N("work_spec_id"), bn1.N("id")));
        LinkedHashSet linkedHashSet9 = new LinkedHashSet();
        linkedHashSet9.add(new qwg("index_WorkName_work_spec_id", false, bn1.N("work_spec_id"), bn1.N("ASC")));
        swg swgVar5 = new swg("WorkName", linkedHashMap5, linkedHashSet8, linkedHashSet9);
        swg swgVarV5 = s6e.V(bjdVar, "WorkName");
        if (!swgVar5.equals(swgVarV5)) {
            return new hl(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + swgVar5 + "\n Found:\n" + swgVarV5);
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        linkedHashMap6.put("work_spec_id", new mwg("work_spec_id", "TEXT", true, 1, null, 1));
        linkedHashMap6.put("progress", new mwg("progress", "BLOB", true, 0, null, 1));
        LinkedHashSet linkedHashSet10 = new LinkedHashSet();
        linkedHashSet10.add(new owg("WorkSpec", "CASCADE", "CASCADE", bn1.N("work_spec_id"), bn1.N("id")));
        swg swgVar6 = new swg("WorkProgress", linkedHashMap6, linkedHashSet10, new LinkedHashSet());
        swg swgVarV6 = s6e.V(bjdVar, "WorkProgress");
        if (!swgVar6.equals(swgVarV6)) {
            return new hl(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + swgVar6 + "\n Found:\n" + swgVarV6);
        }
        LinkedHashMap linkedHashMap7 = new LinkedHashMap();
        linkedHashMap7.put("key", new mwg("key", "TEXT", true, 1, null, 1));
        linkedHashMap7.put("long_value", new mwg("long_value", "INTEGER", false, 0, null, 1));
        swg swgVar7 = new swg("Preference", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
        swg swgVarV7 = s6e.V(bjdVar, "Preference");
        if (swgVar7.equals(swgVarV7)) {
            return new hl(true, (String) null);
        }
        return new hl(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + swgVar7 + "\n Found:\n" + swgVarV7);
    }
}
