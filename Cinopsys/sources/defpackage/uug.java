package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.cinopsys.movieshows.data.worker.SyncWorker;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class uug implements xb3, hq, vw2, suk {
    public static uug t;
    public final /* synthetic */ byte q;
    public static final /* synthetic */ uug u = new uug(8);
    public static final /* synthetic */ uug v = new uug(9);
    public static final /* synthetic */ uug w = new uug(10);
    public static final /* synthetic */ uug x = new uug(11);
    public static final /* synthetic */ uug y = new uug(12);
    public static final /* synthetic */ uug z = new uug(13);
    public static final /* synthetic */ uug A = new uug(14);
    public static final /* synthetic */ uug B = new uug(15);
    public static final /* synthetic */ uug C = new uug(16);
    public static final /* synthetic */ uug D = new uug(17);
    public static final /* synthetic */ uug E = new uug(18);
    public static final /* synthetic */ uug F = new uug(19);
    public static final /* synthetic */ uug G = new uug(20);
    public static final /* synthetic */ uug H = new uug(21);
    public static final /* synthetic */ uug I = new uug(22);
    public static final /* synthetic */ uug J = new uug(23);
    public static final /* synthetic */ uug K = new uug(24);
    public static final /* synthetic */ uug L = new uug(25);
    public static final /* synthetic */ uug M = new uug(26);
    public static final /* synthetic */ uug N = new uug(27);
    public static final /* synthetic */ uug O = new uug(28);
    public static final /* synthetic */ uug P = new uug(29);

    public /* synthetic */ uug(byte b) {
        this.q = b;
    }

    public static void b(jjd jjdVar, Object obj) {
        int i;
        bdk bdkVar = (bdk) obj;
        jjdVar.getClass();
        String str = bdkVar.a;
        int i2 = 1;
        jjdVar.A(1, str);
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
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return;
            }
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
            return;
        }
        jjdVar.e(17, i2);
        jjdVar.e(18, bdkVar.s);
        jjdVar.e(19, bdkVar.t);
        jjdVar.e(20, bdkVar.u);
        jjdVar.e(21, bdkVar.v);
        jjdVar.e(22, bdkVar.w);
        String str2 = bdkVar.x;
        if (str2 == null) {
            jjdVar.j(23);
        } else {
            jjdVar.A(23, str2);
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
        jjdVar.A(34, str);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static ceh c(String str) {
        str.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 79201641) {
            if (iHashCode != 79923350) {
                switch (iHashCode) {
                    case -503070503:
                        if (str.equals("TLSv1.1")) {
                            return ceh.w;
                        }
                        break;
                    case -503070502:
                        if (str.equals("TLSv1.2")) {
                            return ceh.v;
                        }
                        break;
                    case -503070501:
                        if (str.equals("TLSv1.3")) {
                            return ceh.u;
                        }
                        break;
                }
            } else if (str.equals("TLSv1")) {
                return ceh.x;
            }
        } else if (str.equals("SSLv3")) {
            return ceh.y;
        }
        ds.i("Unexpected TLS version: ".concat(str));
        return null;
    }

    public static ba0 d(Context context) {
        context.getClass();
        return new ba0(new sb2(context, null, (byte) 7), (byte) 11);
    }

    public static void e(Context context, long j) {
        context.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        f63 f63Var = new f63(new eaa(null), taa.t, false, false, false, false, -1L, -1L, ql2.D1(linkedHashSet));
        lpa lpaVar = new lpa(SyncWorker.class);
        lpaVar.c.j = f63Var;
        k3b[] k3bVarArr = {new k3b("defer_on_lock", Boolean.TRUE)};
        kn3 kn3Var = new kn3((byte) 0);
        k3b k3bVar = k3bVarArr[0];
        kn3Var.c((String) k3bVar.q, k3bVar.t);
        lpa lpaVar2 = (lpa) lpaVar.h(kn3Var.b());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        mpa mpaVar = (mpa) ((lpa) ((lpa) lpaVar2.g(j, timeUnit)).e(k31.q, 30L, timeUnit)).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.d("cinopsys_sync_once_delayed", y05.q, mpaVar);
    }

    public static void f(Context context, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        context.getClass();
        f63 f63Var = new f63(new eaa(null), taa.t, false, false, false, false, -1L, -1L, ql2.D1(new LinkedHashSet()));
        k3b[] k3bVarArr = {new k3b("user_initiated", Boolean.valueOf(z2)), new k3b("initial_sync", Boolean.valueOf(z3)), new k3b("force", Boolean.valueOf(z5))};
        kn3 kn3Var = new kn3((byte) 0);
        for (int i = 0; i < 3; i++) {
            k3b k3bVar = k3bVarArr[i];
            kn3Var.c((String) k3bVar.q, k3bVar.t);
        }
        ln3 ln3VarB = kn3Var.b();
        lpa lpaVar = new lpa(SyncWorker.class);
        lpaVar.c.j = f63Var;
        lpa lpaVar2 = (lpa) ((lpa) lpaVar.h(ln3VarB)).e(k31.q, 30L, TimeUnit.SECONDS);
        if (z6) {
            lpaVar2.f();
        }
        mpa mpaVar = (mpa) lpaVar2.b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.d("cinopsys_sync_once", z4 ? y05.q : y05.t, mpaVar);
    }

    public static void i(Context context) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        f63 f63Var = new f63(new eaa(null), taa.t, false, false, false, false, -1L, -1L, ql2.D1(linkedHashSet));
        mcb mcbVar = new mcb(SyncWorker.class, 1L, TimeUnit.HOURS);
        mcbVar.c.j = f63Var;
        ncb ncbVar = (ncb) ((mcb) ((mcb) mcbVar.e(k31.q, 30L, TimeUnit.SECONDS)).g(15L, TimeUnit.MINUTES)).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        Iterator it = SyncWorker.j.iterator();
        while (it.hasNext()) {
            gckVarE.a((String) it.next());
        }
        gckVarE.c("cinopsys_sync_periodic", x05.q, ncbVar);
        SyncWorker.i.getClass();
    }

    @Override // defpackage.suk
    public final Object a() {
        switch (this.q) {
            case 9:
                return new Boolean(((Boolean) rqk.a.get()).booleanValue());
            case 10:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(4, "45816274", false).get()).booleanValue());
            case 11:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(7, "45835040", false).get()).booleanValue());
            case 12:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(16, "45770413", true).get()).booleanValue());
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                sqk.t.get();
                return new Boolean(((Boolean) tqk.a.C(19, "45770416", true).get()).booleanValue());
            case 14:
                return new Boolean(yqk.a());
            case 15:
                List list = z0l.a;
                krk.t.get();
                return (Boolean) lrk.a.C(6, "measurement.rb.attribution.uuid_generation", true).get();
            case 16:
                List list2 = z0l.a;
                krk.t.get();
                return (Boolean) lrk.a.C(1, "measurement.rb.attribution.service.trigger_uris_high_priority", true).get();
            case 17:
                List list3 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(77, 50000L, "measurement.upload.max_public_events_per_day").get()).longValue());
            case 18:
                List list4 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(83, "measurement.upload.url", "https://app-measurement.com/a").get();
            case 19:
                List list5 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(49, "measurement.sgtm.upload.backoff_http_codes", "404,429,503,504").get();
            case 20:
                List list6 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(40, 120000L, "measurement.sgtm.batch.retry_interval").get();
            case 21:
                List list7 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(51, 5L, "measurement.sgtm.upload.batches_retrieval_limit").get()).longValue());
            case 22:
                List list8 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(5, 86400000L, "measurement.config.cache_time").get();
            case 23:
                List list9 = z0l.a;
                eqk.t.get();
                return (String) fqk.a.H(44, "45811201", "de.aboutyou.mobile.app,de.zalando.prive,it.gruppobper.ams.android.bper,com.measurement.testapp,com.ingka.ikea.app,net.skyscanner.android.main,pl.com.rossmann.centauros").get();
            case 24:
                List list10 = z0l.a;
                return Boolean.valueOf(srk.d());
            case 25:
                List list11 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(68, 43200000L, "measurement.upload.backoff_period").get();
            case 26:
                List list12 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(32, 10000L, "measurement.upload.realtime_upload_interval").get();
            case 27:
                List list13 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(58, 86400000L, "measurement.upload.stale_data_deletion_interval").get();
            case 28:
                List list14 = z0l.a;
                eqk.t.get();
                return (Long) fqk.a.E(82, 1800000L, "measurement.upload.retry_time").get();
            default:
                List list15 = z0l.a;
                eqk.t.get();
                return Integer.valueOf((int) ((Long) fqk.a.E(17, 4L, "measurement.lifetimevalue.max_currency_tracked").get()).longValue());
        }
    }

    @Override // defpackage.vw2
    public final /* synthetic */ Object g(v70 v70Var) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(v70Var);
    }

    @Override // defpackage.hq
    public final void k(Bundle bundle) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
    }

    public final String toString() {
        switch (this.q) {
            case 5:
                int iHashCode = hashCode();
                jn4.y(16);
                String string = Integer.toString(iHashCode, 16);
                string.getClass();
                return bjb.q("CreationExtras.Key@", string, "<", r1d.a(String.class).d(), ">");
            default:
                return super.toString();
        }
    }
}
