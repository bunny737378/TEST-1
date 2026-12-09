package defpackage;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class evg implements xb3, suk {
    public final /* synthetic */ byte q;
    public static final /* synthetic */ evg t = new evg(8);
    public static final /* synthetic */ evg u = new evg(9);
    public static final /* synthetic */ evg v = new evg(10);
    public static final /* synthetic */ evg w = new evg(11);
    public static final /* synthetic */ evg x = new evg(12);
    public static final /* synthetic */ evg y = new evg(13);
    public static final /* synthetic */ evg z = new evg(14);
    public static final /* synthetic */ evg A = new evg(15);
    public static final /* synthetic */ evg B = new evg(16);
    public static final /* synthetic */ evg C = new evg(17);
    public static final /* synthetic */ evg D = new evg(18);
    public static final /* synthetic */ evg E = new evg(19);
    public static final /* synthetic */ evg F = new evg(20);
    public static final /* synthetic */ evg G = new evg(21);
    public static final /* synthetic */ evg H = new evg(22);
    public static final /* synthetic */ evg I = new evg(23);
    public static final /* synthetic */ evg J = new evg(24);
    public static final /* synthetic */ evg K = new evg(25);
    public static final /* synthetic */ evg L = new evg(26);
    public static final /* synthetic */ evg M = new evg(27);
    public static final /* synthetic */ evg N = new evg(28);
    public static final /* synthetic */ evg O = new evg(29);

    public /* synthetic */ evg(byte b) {
        this.q = b;
    }

    public static ArrayList b(List list) {
        Object next;
        ArrayList arrayListW = tb2.w(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            fji.q.getClass();
            str.getClass();
            Iterator it2 = fji.v.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!edg.x0(((fji) next).name(), str, true));
            fji fjiVar = (fji) next;
            if (fjiVar != null) {
                arrayListW.add(fjiVar);
            }
        }
        return arrayListW;
    }

    @Override // defpackage.suk
    public final Object a() {
        switch (this.q) {
            case 8:
                return new Boolean(iqk.a());
            case 9:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(15, "45770418", true).get()).booleanValue());
            case 10:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(3, "45817994", false).get()).booleanValue());
            case 11:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(10, "45771837", false).get()).booleanValue());
            case 12:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(13, "45770414", true).get()).booleanValue());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(14, "45770417", true).get()).booleanValue());
            case 14:
                List list = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(1, 3600000L, "measurement.app_uninstalled_additional_ad_id_cache_time").get();
            case 15:
                List list2 = z0l.a;
                krk.t.get();
                return (Boolean) lrk.a.C(2, "measurement.rb.attribution.service.enable_max_trigger_uris_queried_at_once", true).get();
            case 16:
                List list3 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(12, 10L, "45776281").get()).longValue());
            case 17:
                List list4 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(79, 10L, "measurement.upload.max_realtime_events_per_day").get()).longValue());
            case 18:
                List list5 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(48, "measurement.sgtm.service_upload_apps_list", "de.aboutyou.mobile.app").get();
            case 19:
                List list6 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(56, 120000L, "measurement.sgtm.upload.retry_interval").get();
            case 20:
                List list7 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(41, -1L, "measurement.sgtm.batch.retry_max_count").get()).longValue());
            case 21:
                List list8 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(50, 50L, "45784435").get()).longValue());
            case 22:
                List list9 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(53, 600000L, "measurement.sgtm.upload.min_delay_after_background").get();
            case 23:
                List list10 = z0l.a;
                return Boolean.valueOf(srk.c());
            case 24:
                List list11 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(39, 14400000L, "measurement.sgtm.batch.long_queuing_threshold").get();
            case 25:
                List list12 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(84, 3600000L, "measurement.upload.window_interval").get();
            case 26:
                List list13 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(27, 500L, "measurement.upload.minimum_delay").get();
            case 27:
                List list14 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(69, 15000L, "measurement.upload.initial_upload_delay_time").get();
            case 28:
                List list15 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(78, 518400000L, "measurement.upload.max_queue_time").get();
            default:
                List list16 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(35, 5000L, "measurement.service_client.idle_disconnect_millis").get();
        }
    }

    public final long c() {
        switch (this.q) {
            case 4:
                return SystemClock.elapsedRealtime();
            default:
                return System.currentTimeMillis();
        }
    }
}
