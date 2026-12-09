package defpackage;

import android.os.Looper;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class dvg implements xb3, suk, fgi {
    public final /* synthetic */ byte q;
    public static final /* synthetic */ dvg t = new dvg(8);
    public static final /* synthetic */ dvg u = new dvg(9);
    public static final /* synthetic */ dvg v = new dvg(10);
    public static final /* synthetic */ dvg w = new dvg(11);
    public static final /* synthetic */ dvg x = new dvg(12);
    public static final /* synthetic */ dvg y = new dvg(13);
    public static final /* synthetic */ dvg z = new dvg(14);
    public static final /* synthetic */ dvg A = new dvg(15);
    public static final /* synthetic */ dvg B = new dvg(16);
    public static final /* synthetic */ dvg C = new dvg(17);
    public static final /* synthetic */ dvg D = new dvg(18);
    public static final /* synthetic */ dvg E = new dvg(19);
    public static final /* synthetic */ dvg F = new dvg(20);
    public static final /* synthetic */ dvg G = new dvg(21);
    public static final /* synthetic */ dvg H = new dvg(22);
    public static final /* synthetic */ dvg I = new dvg(23);
    public static final /* synthetic */ dvg J = new dvg(24);
    public static final /* synthetic */ dvg K = new dvg(26);
    public static final /* synthetic */ dvg L = new dvg(27);
    public static final /* synthetic */ dvg M = new dvg(28);
    public static final /* synthetic */ dvg N = new dvg(29);

    public dvg(it6 it6Var, u54 u54Var, vv0 vv0Var, k90 k90Var) {
        this.q = (byte) 5;
        it6Var.getClass();
    }

    public static final boolean b() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    @Override // defpackage.suk
    public final Object a() {
        switch (this.q) {
            case 8:
                return new Boolean(cqk.a());
            case 9:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(9, "45770616", true).get()).booleanValue());
            case 10:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(5, "45817380", false).get()).booleanValue());
            case 11:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(0, "45834224", false).get()).booleanValue());
            case 12:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(17, "45770773", true).get()).booleanValue());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(12, "45770443", true).get()).booleanValue());
            case 14:
                return new Boolean(yqk.b());
            case 15:
                List list = z0l.a;
                krk.t.get();
                return (Boolean) lrk.a.C(5, "measurement.rb.attribution.enable_trigger_redaction", true).get();
            case 16:
                List list2 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(4, "measurement.gbraid_campaign.campaign_params_triggering_info_update", "gclid,gbraid,gad_campaignid").get();
            case 17:
                List list3 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(73, 10000L, "measurement.upload.max_conversions_per_day").get()).longValue());
            case 18:
                List list4 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(16, "measurement.sgtm.google_signal.url", "https://app-measurement.com/s/d").get();
            case 19:
                List list5 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(28, 86400000L, "measurement.monitoring.sample_period_millis").get();
            case 20:
                List list6 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(42, 7200000L, "measurement.sgtm.batch.retry_max_wait").get();
            case 21:
                List list7 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(43, 20000L, "45786130").get();
            case 22:
                List list8 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(54, 1000L, "measurement.sgtm.upload.min_delay_after_broadcast").get();
            case 23:
                List list9 = z0l.a;
                return Boolean.valueOf(srk.b());
            case 24:
                List list10 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(46, 300000L, "45782767").get();
            case 25:
            default:
                List list11 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(22, 200L, "measurement.audience.filter_result_max_count").get()).longValue());
            case 26:
                List list12 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(9, 1000L, "measurement.upload.debug_upload_interval").get();
            case 27:
                List list13 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(33, 604800000L, "measurement.upload.refresh_blacklisted_config_interval").get();
            case 28:
                List list14 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(81, 6L, "measurement.upload.retry_count").get()).longValue());
        }
    }

    @Override // defpackage.fgi
    public final Object apply(Object obj) {
        return ((d8l) obj).b();
    }

    public /* synthetic */ dvg(byte b) {
        this.q = b;
    }

    public dvg(iph iphVar, tq0 tq0Var, gy0 gy0Var, sc4 sc4Var, k90 k90Var) {
        this.q = (byte) 2;
    }
}
