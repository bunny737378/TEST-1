package defpackage;

import android.app.Application;
import android.os.Build;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.firebase.perf.session.SessionManager;
import j$.time.Instant;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public final class hi2 implements u73, did, lgc, kgc, wn6, ii2 {
    public final /* synthetic */ byte q;

    public hi2(k90 k90Var, xw2 xw2Var) {
        this.q = (byte) 7;
        k3b k3bVar = new k3b("app_version", new kid(k90Var.i));
        kag kagVar = k90Var.c;
        kagVar.getClass();
        jk8.S(k3bVar, new k3b("platform", new kid(nag.a[kagVar.ordinal()] == 1 ? "amazon" : "android")), new k3b("platform_version", new kid(String.valueOf(Build.VERSION.SDK_INT))), new k3b("sdk_version", new kid("11.3.0")));
    }

    public static pbd c(int i) {
        ubd ubdVar = ubd.b;
        ubdVar.getClass();
        if (i >= 400) {
            return new pbd(i, "Response.error()", ubdVar, null, new v1(""));
        }
        ds.g(bjb.C(i, "code < 400: "));
        return null;
    }

    public static ny4 g(wc6 wc6Var) {
        cc6 cc6VarA;
        be6 be6VarB;
        int iB;
        int iA;
        int iC;
        List listB;
        List listC;
        List listA;
        if (wc6Var != null) {
            cc6VarA = wc6Var.a();
            be6VarB = wc6Var.b();
        } else {
            cc6VarA = null;
            be6VarB = null;
        }
        int size = 0;
        if (cc6VarA != null) {
            iA = cc6VarA.a();
            iC = cc6VarA.c();
            iB = cc6VarA.b();
        } else {
            iB = 0;
            iA = 0;
            iC = 0;
        }
        int i = iA + iC + iB;
        int size2 = ((be6VarB == null || (listA = be6VarB.a()) == null) ? 0 : listA.size()) + ((be6VarB == null || (listC = be6VarB.c()) == null) ? 0 : listC.size());
        if (be6VarB != null && (listB = be6VarB.b()) != null) {
            size = listB.size();
        }
        int i2 = size2 + size;
        return i > 0 ? new ly4(i, i2) : new my4(i2);
    }

    public static ny4 h(zc6 zc6Var, int i) {
        cc6 cc6VarA;
        be6 be6VarB;
        int iB;
        int iA;
        int iC;
        List listB;
        List listC;
        List listA;
        if (zc6Var != null) {
            cc6VarA = zc6Var.a();
            be6VarB = zc6Var.b();
        } else {
            cc6VarA = null;
            be6VarB = null;
        }
        if (cc6VarA != null) {
            iA = cc6VarA.a();
            iC = cc6VarA.c();
            iB = cc6VarA.b();
        } else {
            iB = 0;
            iA = 0;
            iC = 0;
        }
        int i2 = iA + iC + iB;
        int size = ((be6VarB == null || (listA = be6VarB.a()) == null) ? 0 : listA.size()) + ((be6VarB == null || (listC = be6VarB.c()) == null) ? 0 : listC.size()) + ((be6VarB == null || (listB = be6VarB.b()) == null) ? 0 : listB.size());
        boolean z = size == i;
        if (i2 > 0) {
            return new ly4(i2, size);
        }
        return z ? new ly4(0, size) : new my4(size);
    }

    public static String i(de6 de6Var) {
        de6Var.getClass();
        return de6Var.name();
    }

    public static String j(wh9 wh9Var) {
        wh9Var.getClass();
        return wh9Var.name();
    }

    public static String k(List list) {
        if (list == null) {
            return null;
        }
        ga7 ga7Var = ha7.d;
        ga7Var.getClass();
        return ga7Var.c(new le0(ocg.a), list);
    }

    public static String l(rmg rmgVar) {
        rmgVar.getClass();
        return rmgVar.name();
    }

    public static jqf m(String str) {
        Object next;
        ws4 ws4Var = jqf.w;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!((jqf) next).q.equals(str));
        jqf jqfVar = (jqf) next;
        return jqfVar == null ? jqf.u : jqfVar;
    }

    public static String n(d3j d3jVar) {
        d3jVar.getClass();
        return d3jVar.name();
    }

    public static wh9 o(String str) {
        str.getClass();
        return wh9.valueOf(str);
    }

    public static List p(String str) {
        Object acdVar;
        if (str == null) {
            return null;
        }
        try {
            ga7 ga7Var = ha7.d;
            ga7Var.getClass();
            acdVar = (List) ga7Var.b(new le0(ocg.a), str);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        return (List) (acdVar instanceof acd ? null : acdVar);
    }

    public static rmg q(String str) {
        str.getClass();
        return rmg.valueOf(str);
    }

    public static d3j r(String str) {
        str.getClass();
        return d3j.valueOf(str);
    }

    public final ztk a(int i, int i2, String str) throws ProtocolException {
        str.getClass();
        URLConnection uRLConnection = (URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection());
        uRLConnection.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnection;
        httpURLConnection.setConnectTimeout(i);
        httpURLConnection.setReadTimeout(i2);
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setDoInput(true);
        return new ztk((Object) httpURLConnection, (byte) 16);
    }

    @Override // defpackage.u73
    public final long b(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j2 & 4294967295L)) / Float.intBitsToFloat((int) (j & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
    }

    @Override // defpackage.wn6
    public final void d(Object obj, jn6 jn6Var) {
        lq6 lq6Var = (lq6) obj;
        lq6Var.getClass();
        jn6Var.v.f(ap6.m, new kq6(lq6Var, jn6Var, null));
    }

    @Override // defpackage.ii2
    public final o37 e() {
        Instant instantNow = Instant.now();
        instantNow.getClass();
        o37 o37Var = o37.u;
        return rn3.A(instantNow.getNano(), instantNow.getEpochSecond());
    }

    @Override // defpackage.wn6
    public final Object f(gt5 gt5Var) {
        gt5Var.j(new bg2((byte) 14));
        return new lq6();
    }

    @Override // defpackage.kgc
    public final Object get() {
        switch (this.q) {
            case 9:
                return new vjd(Executors.newSingleThreadExecutor(), (byte) 0);
            case 10:
            default:
                evg evgVar = new evg((byte) 5);
                HashMap map = new HashMap();
                Set set = Collections.EMPTY_SET;
                if (set == null) {
                    vbd.s("Null flags");
                    return null;
                }
                map.put(frb.q, new gr0(30000L, 86400000L, set));
                if (set == null) {
                    vbd.s("Null flags");
                    return null;
                }
                map.put(frb.u, new gr0(1000L, 86400000L, set));
                if (set == null) {
                    vbd.s("Null flags");
                    return null;
                }
                Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(nod.t)));
                if (setUnmodifiableSet == null) {
                    vbd.s("Null flags");
                    return null;
                }
                map.put(frb.t, new gr0(86400000L, 86400000L, setUnmodifiableSet));
                if (map.keySet().size() >= frb.values().length) {
                    return new fr0(evgVar, map);
                }
                ds.r("Not all priorities have been configured");
                return null;
            case 11:
                SessionManager sessionManager = SessionManager.getInstance();
                s06.r(sessionManager);
                return sessionManager;
        }
    }

    @Override // defpackage.wn6
    public final al0 getKey() {
        return lq6.c;
    }

    public /* synthetic */ hi2(Object obj, byte b) {
        this.q = b;
    }

    public /* synthetic */ hi2(Object obj, qt5 qt5Var, byte b) {
        this.q = b;
    }

    public hi2(Application application) {
        this.q = (byte) 5;
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        oca ocaVar = oca.t;
        gx3Var.getClass();
        bv3.a(i53.G(gx3Var, ocaVar));
    }

    public /* synthetic */ hi2(byte b) {
        this.q = b;
    }

    public hi2(b46 b46Var, y9e y9eVar, bkc bkcVar) {
        this.q = (byte) 29;
    }
}
