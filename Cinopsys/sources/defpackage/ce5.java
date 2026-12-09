package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class ce5 {
    public final hc3 a;
    public final FirebaseAnalytics b;
    public final od5 c;
    public final csb d;
    public final Map e;
    public final ew0 f;
    public final ef8 g;

    public ce5(hc3 hc3Var, FirebaseAnalytics firebaseAnalytics, od5 od5Var, csb csbVar, Map map, ew0 ew0Var) {
        hc3Var.getClass();
        firebaseAnalytics.getClass();
        od5Var.getClass();
        csbVar.getClass();
        map.getClass();
        ew0Var.getClass();
        this.a = hc3Var;
        this.b = firebaseAnalytics;
        this.c = od5Var;
        this.d = csbVar;
        this.e = map;
        this.f = ew0Var;
        this.g = new ef8("FirebaseManager");
    }

    public final void a(boolean z) {
        qe3 qe3Var = this.c.a;
        Boolean boolValueOf = Boolean.valueOf(z);
        pn3 pn3Var = qe3Var.b;
        synchronized (pn3Var) {
            pn3Var.c = false;
            pn3Var.i = boolValueOf;
            SharedPreferences.Editor editorEdit = ((SharedPreferences) pn3Var.d).edit();
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", z);
            editorEdit.apply();
            synchronized (pn3Var.f) {
                try {
                    boolean zK = pn3Var.k();
                    boolean z2 = pn3Var.b;
                    if (zK) {
                        if (!z2) {
                            ((jyg) pn3Var.g).b(null);
                            pn3Var.b = true;
                        }
                    } else if (z2) {
                        pn3Var.g = new jyg();
                        pn3Var.b = false;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void b(gq gqVar) {
        boolean z = gqVar instanceof fp;
        FirebaseAnalytics firebaseAnalytics = this.b;
        if (z) {
            Bundle bundle = new Bundle();
            fp fpVar = (fp) gqVar;
            bundle.putString("screen_name", fpVar.a);
            uyk uykVar = firebaseAnalytics.a;
            uykVar.getClass();
            uykVar.c(new hyk(uykVar, null, "screen_view", bundle, false));
            Objects.toString(fpVar.b);
            return;
        }
        String name = gqVar.getName();
        Map mapA = gqVar.a();
        Bundle bundle2 = new Bundle();
        for (Map.Entry entry : mapA.entrySet()) {
            bundle2.putString((String) entry.getKey(), (String) entry.getValue());
        }
        uyk uykVar2 = firebaseAnalytics.a;
        uykVar2.getClass();
        uykVar2.c(new hyk(uykVar2, null, name, bundle2, false));
        mapA.toString();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(ja3 ja3Var) {
        ae5 ae5Var;
        if (ja3Var instanceof ae5) {
            ae5Var = (ae5) ja3Var;
            int i = ae5Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ae5Var.x = i - Integer.MIN_VALUE;
            } else {
                ae5Var = new ae5(this, ja3Var);
            }
        } else {
            ae5Var = new ae5(this, ja3Var);
        }
        Object objV = ae5Var.v;
        int i2 = ae5Var.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5Var = ((yc1) jk8.R(this.f.m.q.getValue(), this.e)).l;
            ae5Var.x = 1;
            objV = bf3.v(rg5Var, ae5Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        this.b.a("account_type", ((String) objV) != null ? "authenticated" : "guest");
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(ja3 ja3Var) {
        be5 be5Var;
        od5 od5Var;
        if (ja3Var instanceof be5) {
            be5Var = (be5) ja3Var;
            int i = be5Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                be5Var.y = i - Integer.MIN_VALUE;
            } else {
                be5Var = new be5(this, ja3Var);
            }
        } else {
            be5Var = new be5(this, ja3Var);
        }
        Object obj = be5Var.w;
        int i2 = be5Var.y;
        try {
            if (i2 == 0) {
                d26.N(obj);
                od5 od5Var2 = this.c;
                csb csbVar = this.d;
                be5Var.v = od5Var2;
                be5Var.y = 1;
                Object objA = csbVar.a(be5Var);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
                od5Var = od5Var2;
                obj = objA;
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                od5Var = be5Var.v;
                d26.N(obj);
            }
            qe3 qe3Var = od5Var.a;
            ((eg3) qe3Var.o.t).a(new xh1(qe3Var, (String) obj, (byte) 6));
        } catch (Exception e) {
            leg.g0(this.g.a, "Failed to set Crashlytics user ID", e);
        }
        return woi.a;
    }
}
