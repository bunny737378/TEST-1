package defpackage;

import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dyk implements suk, vfg {
    public final /* synthetic */ byte q;
    public static final /* synthetic */ dyk t = new dyk(0);
    public static final /* synthetic */ dyk u = new dyk(1);
    public static final /* synthetic */ dyk v = new dyk(2);
    public static final /* synthetic */ dyk w = new dyk(3);
    public static final /* synthetic */ dyk x = new dyk(4);
    public static final /* synthetic */ dyk y = new dyk(5);
    public static final /* synthetic */ dyk z = new dyk(6);
    public static final /* synthetic */ dyk A = new dyk(7);
    public static final /* synthetic */ dyk B = new dyk(8);
    public static final /* synthetic */ dyk C = new dyk(9);
    public static final /* synthetic */ dyk D = new dyk(10);
    public static final /* synthetic */ dyk E = new dyk(11);
    public static final /* synthetic */ dyk F = new dyk(12);
    public static final /* synthetic */ dyk G = new dyk(13);
    public static final /* synthetic */ dyk H = new dyk(15);

    public /* synthetic */ dyk(byte b) {
        this.q = b;
    }

    @Override // defpackage.suk
    public final Object a() {
        switch (this.q) {
            case 0:
                List list = z0l.a;
                irk.t.get();
                return (String) jrk.a.H(5, "measurement.test.string_flag", "---").get();
            case 1:
                List list2 = z0l.a;
                irk.t.get();
                return Integer.valueOf((int) ((Long) jrk.a.E(3, -2L, "measurement.test.int_flag").get()).longValue());
            case 2:
                List list3 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(19, 500L, "measurement.upload.max_event_parameter_value_length").get()).longValue());
            case 3:
                List list4 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(80, 65536L, "measurement.upload.max_batch_size").get()).longValue());
            case 4:
                List list5 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(65, "measurement.rb.attribution.uri_scheme", "https").get();
            case 5:
                List list6 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(31, "measurement.rb.attribution.app_allowlist", "").get();
            case 6:
                List list7 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(71, 65536L, "measurement.upload.max_bundle_size").get()).longValue());
            case 7:
                List list8 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(24, 1000L, "measurement.rb.max_trigger_registrations_per_day").get()).longValue());
            case 8:
                List list9 = z0l.a;
                eqk.t.get();
                return (Boolean) fqk.a.C(10, "measurement.config.default_flag_values", true).get();
            case 9:
                List list10 = z0l.a;
                return (Boolean) xqk.a.get();
            case 10:
                List list11 = z0l.a;
                return kqk.b();
            case 11:
                List list12 = z0l.a;
                return Boolean.valueOf(uqk.a());
            case 12:
                List list13 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(76, 100000L, "measurement.upload.max_events_per_day").get()).longValue());
            default:
                return new Boolean(((Boolean) prk.b.get()).booleanValue());
        }
    }

    @Override // defpackage.vfg
    public final Object get() {
        Object obj = zal.i;
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(cbl.a);
        return scheduledExecutorServiceNewSingleThreadScheduledExecutor instanceof ts9 ? (ts9) scheduledExecutorServiceNewSingleThreadScheduledExecutor : new ts9(scheduledExecutorServiceNewSingleThreadScheduledExecutor);
    }
}
