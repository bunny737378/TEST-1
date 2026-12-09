package defpackage;

import android.content.Context;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cyk implements suk, gl4 {
    public final /* synthetic */ byte q;
    public static final /* synthetic */ cyk t = new cyk(0);
    public static final /* synthetic */ cyk u = new cyk(1);
    public static final /* synthetic */ cyk v = new cyk(2);
    public static final /* synthetic */ cyk w = new cyk(3);
    public static final /* synthetic */ cyk x = new cyk(4);
    public static final /* synthetic */ cyk y = new cyk(5);
    public static final /* synthetic */ cyk z = new cyk(6);
    public static final /* synthetic */ cyk A = new cyk(7);
    public static final /* synthetic */ cyk B = new cyk(8);
    public static final /* synthetic */ cyk C = new cyk(9);
    public static final /* synthetic */ cyk D = new cyk(10);
    public static final /* synthetic */ cyk E = new cyk(11);
    public static final /* synthetic */ cyk F = new cyk(12);
    public static final /* synthetic */ cyk G = new cyk(13);

    public /* synthetic */ cyk(byte b) {
        this.q = b;
    }

    @Override // defpackage.suk
    public final Object a() {
        switch (this.q) {
            case 0:
                List list = z0l.a;
                irk.t.get();
                return (Boolean) jrk.a.C(0, "measurement.test.boolean_flag", false).get();
            case 1:
                List list2 = z0l.a;
                irk.t.get();
                return (Long) jrk.a.E(1, -1L, "measurement.test.cached_long_flag").get();
            case 2:
                List list3 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(23, 27L, "measurement.upload.max_item_scoped_custom_parameters").get()).longValue());
            case 3:
                List list4 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(67, 7200000L, "measurement.redaction.app_instance_id.ttl").get();
            case 4:
                List list5 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(18, 1L, "measurement.dma_consent.max_daily_dcu_realtime_events").get()).longValue());
            case 5:
                List list6 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(13, 3600000L, "measurement.session.engagement_interval").get();
            case 6:
                List list7 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(64, "measurement.rb.attribution.query_parameters_to_remove", "").get();
            case 7:
                List list8 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(60, 90L, "measurement.rb.attribution.client.min_time_after_boot_seconds").get()).longValue());
            case 8:
                List list9 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(29, 3000L, "measurement.rb.attribution.notify_app_delay_millis").get()).longValue());
            case 9:
                List list10 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(75, 1000L, "measurement.upload.max_events_per_bundle").get()).longValue());
            case 10:
                List list11 = z0l.a;
                return Boolean.valueOf(kqk.c());
            case 11:
                List list12 = z0l.a;
                return Integer.valueOf((int) gqk.a());
            case 12:
                List list13 = z0l.a;
                return Boolean.valueOf(qrk.a());
            default:
                return new Boolean(erk.a());
        }
    }

    @Override // defpackage.gl4
    public final fl4 d(Context context, String str, el4 el4Var) {
        fl4 fl4Var = new fl4();
        int iC = el4Var.c(context, str);
        fl4Var.a = iC;
        if (iC != 0) {
            fl4Var.c = -1;
            return fl4Var;
        }
        int iB = el4Var.b(context, str, true);
        fl4Var.b = iB;
        if (iB != 0) {
            fl4Var.c = 1;
        }
        return fl4Var;
    }
}
