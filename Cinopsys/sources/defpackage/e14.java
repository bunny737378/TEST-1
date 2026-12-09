package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class e14 extends bn1 {
    public final /* synthetic */ byte j;

    public /* synthetic */ e14(byte b) {
        this.j = b;
    }

    @Override // defpackage.bn1
    public final void k(jjd jjdVar, Object obj) {
        int i;
        int i2 = 1;
        switch (this.j) {
            case 0:
                c14 c14Var = (c14) obj;
                jjdVar.getClass();
                c14Var.getClass();
                jjdVar.A(1, c14Var.a);
                jjdVar.A(2, c14Var.b);
                break;
            case 1:
                mpb mpbVar = (mpb) obj;
                jjdVar.getClass();
                mpbVar.getClass();
                jjdVar.A(1, mpbVar.a);
                jjdVar.e(2, mpbVar.b.longValue());
                break;
            case 2:
                mvg mvgVar = (mvg) obj;
                jjdVar.getClass();
                mvgVar.getClass();
                jjdVar.A(1, mvgVar.a);
                jjdVar.e(2, mvgVar.b);
                jjdVar.e(3, mvgVar.c);
                break;
            case 3:
                rck rckVar = (rck) obj;
                jjdVar.getClass();
                rckVar.getClass();
                jjdVar.A(1, rckVar.a);
                jjdVar.A(2, rckVar.b);
                break;
            case 4:
                bdk bdkVar = (bdk) obj;
                jjdVar.getClass();
                bdkVar.getClass();
                jjdVar.A(1, bdkVar.a);
                jjdVar.e(2, qgl.l0(bdkVar.b));
                jjdVar.A(3, bdkVar.c);
                jjdVar.A(4, bdkVar.d);
                ln3 ln3Var = ln3.b;
                jjdVar.f(5, ick.C0(bdkVar.e));
                jjdVar.f(6, ick.C0(bdkVar.f));
                jjdVar.e(7, bdkVar.g);
                jjdVar.e(8, bdkVar.h);
                jjdVar.e(9, bdkVar.i);
                jjdVar.e(10, bdkVar.k);
                k31 k31Var = bdkVar.l;
                k31Var.getClass();
                int iOrdinal = k31Var.ordinal();
                if (iOrdinal == 0) {
                    i = 0;
                } else if (iOrdinal != 1) {
                    qp3.c();
                } else {
                    i = 1;
                }
                jjdVar.e(11, i);
                jjdVar.e(12, bdkVar.m);
                jjdVar.e(13, bdkVar.n);
                jjdVar.e(14, bdkVar.o);
                jjdVar.e(15, bdkVar.p);
                jjdVar.e(16, bdkVar.q ? 1L : 0L);
                hua huaVar = bdkVar.r;
                huaVar.getClass();
                int iOrdinal2 = huaVar.ordinal();
                if (iOrdinal2 == 0) {
                    i2 = 0;
                } else if (iOrdinal2 != 1) {
                    qp3.c();
                }
                jjdVar.e(17, i2);
                jjdVar.e(18, bdkVar.s);
                jjdVar.e(19, bdkVar.t);
                jjdVar.e(20, bdkVar.u);
                jjdVar.e(21, bdkVar.v);
                jjdVar.e(22, bdkVar.w);
                String str = bdkVar.x;
                if (str == null) {
                    jjdVar.j(23);
                } else {
                    jjdVar.A(23, str);
                }
                Boolean bool = bdkVar.y;
                Integer numValueOf = bool != null ? Integer.valueOf(bool.booleanValue() ? 1 : 0) : null;
                if (numValueOf == null) {
                    jjdVar.j(24);
                } else {
                    jjdVar.e(24, numValueOf.intValue());
                }
                f63 f63Var = bdkVar.j;
                jjdVar.e(25, qgl.U(f63Var.a));
                jjdVar.f(26, qgl.L(f63Var.b));
                jjdVar.e(27, f63Var.c ? 1L : 0L);
                jjdVar.e(28, f63Var.d ? 1L : 0L);
                jjdVar.e(29, f63Var.e ? 1L : 0L);
                jjdVar.e(30, f63Var.f ? 1L : 0L);
                jjdVar.e(31, f63Var.g);
                jjdVar.e(32, f63Var.h);
                jjdVar.f(33, qgl.k0(f63Var.i));
                break;
            default:
                hdk hdkVar = (hdk) obj;
                jjdVar.getClass();
                hdkVar.getClass();
                jjdVar.A(1, hdkVar.a);
                jjdVar.A(2, hdkVar.b);
                break;
        }
    }

    @Override // defpackage.bn1
    public final String x() {
        switch (this.j) {
            case 0:
                return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
            case 1:
                return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
            case 2:
                return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
            case 3:
                return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
            case 4:
                return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`last_enqueue_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`period_count`,`generation`,`next_schedule_time_override`,`next_schedule_time_override_generation`,`stop_reason`,`trace_tag`,`backoff_on_system_interruptions`,`required_network_type`,`required_network_request`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            default:
                return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }
}
