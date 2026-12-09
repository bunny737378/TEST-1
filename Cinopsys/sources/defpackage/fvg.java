package defpackage;

import android.app.Application;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class fvg implements ssh, grk, suk {
    public final /* synthetic */ byte q;
    public static final /* synthetic */ fvg t = new fvg(6);
    public static final /* synthetic */ fvg u = new fvg(7);
    public static final /* synthetic */ fvg v = new fvg(8);
    public static final /* synthetic */ fvg w = new fvg(9);
    public static final /* synthetic */ fvg x = new fvg(10);
    public static final /* synthetic */ fvg y = new fvg(11);
    public static final /* synthetic */ fvg z = new fvg(12);
    public static final /* synthetic */ fvg A = new fvg(13);
    public static final /* synthetic */ fvg B = new fvg(14);
    public static final /* synthetic */ fvg C = new fvg(15);
    public static final /* synthetic */ fvg D = new fvg(16);
    public static final /* synthetic */ fvg E = new fvg(17);
    public static final /* synthetic */ fvg F = new fvg(18);
    public static final /* synthetic */ fvg G = new fvg(19);
    public static final /* synthetic */ fvg H = new fvg(20);
    public static final /* synthetic */ fvg I = new fvg(21);
    public static final /* synthetic */ fvg J = new fvg(22);
    public static final /* synthetic */ fvg K = new fvg(23);
    public static final /* synthetic */ fvg L = new fvg(24);
    public static final /* synthetic */ fvg M = new fvg(25);
    public static final /* synthetic */ fvg N = new fvg(26);
    public static final /* synthetic */ fvg O = new fvg(27);
    public static final /* synthetic */ fvg P = new fvg(28);
    public static final /* synthetic */ fvg Q = new fvg(29);

    public /* synthetic */ fvg(byte b) {
        this.q = b;
    }

    @Override // defpackage.suk
    public final Object a() {
        switch (this.q) {
            case 8:
                return new Boolean(((Boolean) pqk.a.get()).booleanValue());
            case 9:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(6, "45784434", false).get()).booleanValue());
            case 10:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(2, "45817640", false).get()).booleanValue());
            case 11:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(11, "45770412", true).get()).booleanValue());
            case 12:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(18, "45770415", true).get()).booleanValue());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(8, "45767976", true).get()).booleanValue());
            case 14:
                List list = z0l.a;
                krk.t.get();
                return (Boolean) lrk.a.C(4, "measurement.rb.attribution.service", true).get();
            case 15:
                List list2 = z0l.a;
                return Boolean.valueOf(mrk.a());
            case 16:
                List list3 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(74, 1000L, "measurement.upload.max_error_events_per_day").get()).longValue());
            case 17:
                List list4 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(20, 100000L, "measurement.store.max_stored_events_per_app").get()).longValue());
            case 18:
                List list5 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(47, "45787041", "de.aboutyou.mobile.app:100,de.zalando.prive:100,it.gruppobper.ams.android.bper:100").get();
            case 19:
                List list6 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(57, 7200000L, "measurement.sgtm.upload.retry_max_wait").get();
            case 20:
                List list7 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(52, 5000L, "measurement.sgtm.upload.max_queued_batches").get()).longValue());
            case 21:
                List list8 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(55, 5000L, "measurement.sgtm.upload.min_delay_after_startup").get();
            case 22:
                List list9 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(45, 3600000L, "45811200").get();
            case 23:
                List list10 = z0l.a;
                return Boolean.valueOf(srk.a());
            case 24:
                List list11 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(8, "measurement.config.url_scheme", "https").get();
            case 25:
                List list12 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(70, 3600000L, "measurement.upload.interval").get();
            case 26:
                List list13 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(26, 60000L, "measurement.alarm_manager.minimum_interval").get();
            case 27:
                List list14 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(7, "measurement.config.url_authority", "app-measurement.com").get();
            case 28:
                List list15 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(15, 605000L, "measurement.upload.google_signal_max_queue_time").get();
            default:
                List list16 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(37, 1000L, "measurement.service_client.reconnect_millis").get();
        }
    }

    @Override // defpackage.grk
    public final /* synthetic */ String b(String str, String str2) {
        return null;
    }

    public final String toString() {
        switch (this.q) {
            case 4:
                int iHashCode = hashCode();
                jn4.y(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return bjb.q("CreationExtras.Key@", string, "<", r1d.a(Application.class).d(), ">");
            default:
                return super.toString();
        }
    }
}
