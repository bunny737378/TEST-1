package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class pn3 {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;
    public final Object h;
    public Object i;

    public pn3(nd5 nd5Var) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        this.a = (byte) 0;
        Object obj = new Object();
        this.f = obj;
        this.g = new jyg();
        this.b = false;
        this.c = false;
        this.h = new jyg();
        nd5Var.a();
        Context context = nd5Var.a;
        this.e = nd5Var;
        String str = iv2.a;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.d = sharedPreferences;
        if (sharedPreferences.contains("firebase_crashlytics_collection_enabled")) {
            this.c = false;
            boolValueOf = Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true));
        } else {
            boolValueOf = null;
        }
        if (boolValueOf == null) {
            try {
                PackageManager packageManager = context.getPackageManager();
                boolValueOf2 = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) ? null : Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
            } catch (PackageManager.NameNotFoundException e) {
                Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e);
            }
            if (boolValueOf2 == null) {
                this.c = false;
                boolValueOf = null;
            } else {
                this.c = true;
                boolValueOf = Boolean.valueOf(Boolean.TRUE.equals(boolValueOf2));
            }
        }
        this.i = boolValueOf;
        synchronized (obj) {
            if (k()) {
                ((jyg) this.g).b(null);
                this.b = true;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    public static boolean c(ci7 ci7Var, g63 g63Var) {
        boolean zK0;
        ci7 ci7Var2 = ci7Var.A;
        gi7 gi7Var = ci7Var.Z;
        if (ci7Var2 == null) {
            return false;
        }
        if (g63Var == null) {
            ug8 ug8Var = gi7Var.q;
            g63 g63Var2 = ug8Var != null ? ug8Var.F : null;
            if (g63Var2 == null || ci7Var2 == null) {
                zK0 = false;
            } else {
                ug8Var.getClass();
                zK0 = ug8Var.K0(g63Var2.a);
            }
        } else if (ci7Var2 != null) {
            ug8 ug8Var2 = gi7Var.q;
            ug8Var2.getClass();
            zK0 = ug8Var2.K0(g63Var.a);
        } else {
            zK0 = false;
        }
        ci7 ci7VarV = ci7Var.v();
        if (zK0 && ci7VarV != null) {
            if (ci7VarV.A == null) {
                ci7.Z(ci7VarV, false, 3);
                return zK0;
            }
            if (ci7Var.t() == ai7.q) {
                ci7.X(ci7VarV, false, 3);
                return zK0;
            }
            if (ci7Var.t() == ai7.t) {
                ci7VarV.W(false);
            }
        }
        return zK0;
    }

    public static boolean d(ci7 ci7Var, g63 g63Var) {
        boolean zR = g63Var != null ? ci7Var.R(g63Var) : ci7.S(ci7Var);
        ci7 ci7VarV = ci7Var.v();
        if (zR && ci7VarV != null) {
            if (ci7Var.s() == ai7.q) {
                ci7.Z(ci7VarV, false, 3);
                return zR;
            }
            if (ci7Var.s() == ai7.t) {
                ci7VarV.Y(false);
            }
        }
        return zR;
    }

    public static boolean i(ci7 ci7Var) {
        ug8 ug8Var;
        di7 di7Var;
        if (ci7Var.Z.e) {
            return (ci7Var.t() == ai7.u && ((ug8Var = ci7Var.Z.q) == null || (di7Var = ug8Var.K) == null || !di7Var.e())) ? false : true;
        }
        return false;
    }

    public static boolean j(ci7 ci7Var) {
        if (!ci7Var.r()) {
            return false;
        }
        do {
            if (ci7Var.s() == ai7.u && !ci7Var.Z.p.Q.e()) {
                ci7 ci7VarV = ci7Var.v();
                if ((ci7VarV != null ? ci7VarV.Z.d : null) != yh7.q) {
                    return false;
                }
            }
            ci7Var = ci7Var.v();
            if (ci7Var == null) {
                return false;
            }
        } while (!ci7Var.K());
        return true;
    }

    public static boolean l(ci7 ci7Var) {
        ug8 ug8Var;
        di7 di7Var;
        gi7 gi7Var = ci7Var.Z;
        return ci7Var.K() || gi7Var.p.M || j(ci7Var) || e77.i(ci7Var.L(), Boolean.TRUE) || i(ci7Var) || gi7Var.p.Q.e() || !((ug8Var = gi7Var.q) == null || (di7Var = ug8Var.K) == null || !di7Var.e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v2, types: [rr9] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [rr9] */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public final void a() {
        h4a h4aVar = (h4a) this.g;
        Object[] objArr = h4aVar.q;
        int i = h4aVar.u;
        for (int i2 = 0; i2 < i; i2++) {
            aca acaVar = ((ci7) objArr[i2]).Y;
            b27 b27Var = (b27) acaVar.d;
            boolean zG = hca.g(4194304);
            rr9 rr9Var = b27Var.w0;
            if (zG || (rr9Var = rr9Var.w) != null) {
                x5a x5aVar = gca.p0;
                for (rr9 rr9VarT1 = b27Var.t1(zG); rr9VarT1 != null && (rr9VarT1.v & 4194304) != 0; rr9VarT1 = rr9VarT1.x) {
                    if ((rr9VarT1.u & 4194304) != 0) {
                        ?? K = rr9VarT1;
                        ?? h4aVar2 = 0;
                        while (K != 0) {
                            if (K instanceof zg7) {
                                ((zg7) K).u((b27) acaVar.d);
                            } else if ((K.u & 4194304) != 0 && (K instanceof sz3)) {
                                rr9 rr9Var2 = ((sz3) K).H;
                                int i3 = 0;
                                K = K;
                                h4aVar2 = h4aVar2;
                                while (rr9Var2 != null) {
                                    if ((rr9Var2.u & 4194304) != 0) {
                                        i3++;
                                        h4aVar2 = h4aVar2;
                                        if (i3 == 1) {
                                            K = rr9Var2;
                                        } else {
                                            if (h4aVar2 == 0) {
                                                h4aVar2 = new h4a(0, new rr9[16]);
                                            }
                                            if (K != 0) {
                                                h4aVar2.b(K);
                                                K = 0;
                                            }
                                            h4aVar2.b(rr9Var2);
                                        }
                                    }
                                    rr9Var2 = rr9Var2.x;
                                    K = K;
                                    h4aVar2 = h4aVar2;
                                }
                                if (i3 != 1) {
                                }
                            }
                            K = rn3.K(h4aVar2);
                        }
                    }
                    if (rr9VarT1 == rr9Var) {
                        break;
                    }
                }
            }
        }
        h4aVar.i();
    }

    public final void b(boolean z) {
        pq6 pq6Var = (pq6) this.f;
        h4a h4aVar = (h4a) pq6Var.t;
        if (z) {
            ci7 ci7Var = (ci7) this.d;
            if (ci7Var.i0 > 0) {
                h4aVar.i();
                h4aVar.b(ci7Var);
                ci7Var.h0 = true;
            }
        }
        if (h4aVar.u != 0) {
            Trace.beginSection("Compose:onPositionedCallbacks");
            try {
                pq6Var.p();
            } finally {
                Trace.endSection();
            }
        }
    }

    public final void e() {
        h4a h4aVar = (h4a) this.h;
        int i = h4aVar.u;
        if (i != 0) {
            Object[] objArr = h4aVar.q;
            for (int i2 = 0; i2 < i; i2++) {
                ta9 ta9Var = (ta9) objArr[i2];
                if (ta9Var.a.J()) {
                    boolean z = ta9Var.b;
                    ci7 ci7Var = ta9Var.a;
                    boolean z2 = ta9Var.c;
                    if (z) {
                        ci7.X(ci7Var, z2, 2);
                    } else {
                        ci7.Z(ci7Var, z2, 2);
                    }
                }
            }
            h4aVar.i();
        }
    }

    public final void f(ci7 ci7Var) {
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var2 = (ci7) objArr[i2];
            if (e77.i(ci7Var2.L(), Boolean.TRUE) && !ci7Var2.j0) {
                if (((ai2) this.e).s(ci7Var2)) {
                    ci7Var2.M();
                }
                f(ci7Var2);
            }
        }
    }

    public final void g(ci7 ci7Var, boolean z) {
        if (!this.b) {
            j17.c("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
        }
        if (z ? ci7Var.Z.e : ci7Var.r()) {
            j17.a("node not yet measured");
        }
        h(ci7Var, z);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003d  */
    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0067  */
    /* JADX WARN: Code duplicated, block: B:34:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0075  */
    /* JADX WARN: Code duplicated, block: B:51:0x0078 A[SYNTHETIC] */
    public final void h(ci7 ci7Var, boolean z) {
        ug8 ug8Var;
        di7 di7Var;
        boolean zE;
        gi7 gi7Var;
        boolean zR;
        boolean zR2;
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var2 = (ci7) objArr[i2];
            ai7 ai7Var = ai7.q;
            if (z) {
                if (ci7Var2.t() == ai7Var || ((ug8Var = ci7Var2.Z.q) != null && (di7Var = ug8Var.K) != null && di7Var.e())) {
                    zE = rn3.E(ci7Var2);
                    gi7Var = ci7Var2.Z;
                    if (zE) {
                        if (gi7Var.e) {
                            g(ci7Var2, true);
                        } else {
                            g(ci7Var2, true);
                        }
                    }
                    if (z) {
                        zR = gi7Var.e;
                    } else {
                        zR = ci7Var2.r();
                    }
                    if (zR) {
                        r(ci7Var2, z);
                    }
                    if (z) {
                        zR2 = gi7Var.e;
                    } else {
                        zR2 = ci7Var2.r();
                    }
                    if (!zR2) {
                        h(ci7Var2, z);
                    }
                }
            } else if (ci7Var2.s() == ai7Var || ci7Var2.Z.p.Q.e()) {
                zE = rn3.E(ci7Var2);
                gi7Var = ci7Var2.Z;
                if (zE && !z) {
                    if (gi7Var.e || !((ai2) this.e).s(ci7Var2)) {
                        g(ci7Var2, true);
                    } else {
                        r(ci7Var2, true);
                    }
                }
                if (z) {
                    zR = gi7Var.e;
                } else {
                    zR = ci7Var2.r();
                }
                if (zR) {
                    r(ci7Var2, z);
                }
                if (z) {
                    zR2 = gi7Var.e;
                } else {
                    zR2 = ci7Var2.r();
                }
                if (!zR2) {
                    h(ci7Var2, z);
                }
            }
        }
        if (z ? ci7Var.Z.e : ci7Var.r()) {
            r(ci7Var, z);
        }
    }

    public final synchronized boolean k() {
        boolean zH;
        Boolean bool = (Boolean) this.i;
        if (bool != null) {
            zH = bool.booleanValue();
        } else {
            try {
                zH = ((nd5) this.e).h();
            } catch (IllegalStateException unused) {
                zH = false;
            }
        }
        m(zH);
        return zH;
    }

    public final void m(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (((Boolean) this.i) == null) {
            str = "global Firebase setting";
        } else {
            str = this.c ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        String strQ = bjb.q("Crashlytics automatic data collection ", str2, " by ", str, ".");
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strQ, null);
        }
    }

    public final boolean n(et5 et5Var) {
        boolean z;
        boolean z2;
        ci7 ci7Var;
        boolean z3;
        boolean zR;
        ai2 ai2Var = (ai2) this.e;
        p26 p26Var = (p26) ai2Var.t;
        ci7 ci7Var2 = (ci7) this.d;
        if (!ci7Var2.J()) {
            j17.a("performMeasureAndLayout called with unattached root");
        }
        if (!ci7Var2.K()) {
            j17.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.b) {
            j17.a("performMeasureAndLayout called during measure layout");
        }
        boolean z4 = false;
        if (((g63) this.i) != null) {
            this.b = true;
            this.c = true;
            try {
                if (ai2Var.X()) {
                    z = false;
                    while (true) {
                        p26 p26Var2 = (p26) ai2Var.v;
                        j1g j1gVar = (j1g) p26Var2.t;
                        p26 p26Var3 = (p26) ai2Var.u;
                        j1g j1gVar2 = (j1g) p26Var3.t;
                        if (!((j1g) p26Var.t).isEmpty()) {
                            ci7Var = (ci7) ((j1g) p26Var.t).first();
                            p26Var.y(ci7Var);
                            z3 = ci7Var.A != null;
                            z2 = false;
                        } else if (!j1gVar2.isEmpty()) {
                            ci7Var = (ci7) j1gVar2.first();
                            p26Var3.y(ci7Var);
                            z3 = ci7Var.A != null;
                            z2 = true;
                        } else {
                            if (j1gVar.isEmpty()) {
                                break;
                            }
                            ci7 ci7Var3 = (ci7) j1gVar.first();
                            p26Var2.y(ci7Var3);
                            z2 = true;
                            ci7Var = ci7Var3;
                            z3 = false;
                        }
                        if (z2) {
                            zR = q(ci7Var, z3);
                        } else {
                            zR = r(ci7Var, z3);
                            if (ci7Var.Z.f) {
                                ai2Var.m(ci7Var, s87.t);
                            }
                            if (ci7Var.q()) {
                                ai2Var.m(ci7Var, s87.v);
                            }
                        }
                        if (ci7Var == ci7Var2 && zR) {
                            z = true;
                        }
                    }
                    if (et5Var != null) {
                        et5Var.b();
                    }
                } else {
                    z = false;
                }
                this.b = false;
                this.c = false;
                z4 = z;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.b = false;
                    this.c = false;
                    throw th2;
                }
            }
        }
        a();
        return z4;
    }

    public final void o(ci7 ci7Var, long j) {
        ci7 ci7Var2 = (ci7) this.d;
        if (ci7Var.j0) {
            return;
        }
        if (ci7Var == ci7Var2) {
            j17.a("measureAndLayout called on root");
        }
        if (!ci7Var2.J()) {
            j17.a("performMeasureAndLayout called with unattached root");
        }
        if (!ci7Var2.K()) {
            j17.a("performMeasureAndLayout called with unplaced root");
        }
        if (this.b) {
            j17.a("performMeasureAndLayout called during measure layout");
        }
        if (((g63) this.i) != null) {
            this.b = true;
            this.c = false;
            try {
                ((ai2) this.e).c0(ci7Var);
                if ((c(ci7Var, new g63(j)) || ci7Var.Z.f) && e77.i(ci7Var.L(), Boolean.TRUE)) {
                    ci7Var.M();
                }
                f(ci7Var);
                d(ci7Var, new g63(j));
                if (ci7Var.q() && ci7Var.K()) {
                    ci7Var.V();
                    pq6 pq6Var = (pq6) this.f;
                    if (ci7Var.i0 > 0) {
                        ((h4a) pq6Var.t).b(ci7Var);
                        ci7Var.h0 = true;
                    }
                }
                e();
                this.b = false;
                this.c = false;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    this.b = false;
                    this.c = false;
                    throw th2;
                }
            }
        }
        a();
    }

    public final void p() {
        ci7 ci7Var = (ci7) this.d;
        ai2 ai2Var = (ai2) this.e;
        if (ai2Var.X()) {
            if (!ci7Var.J()) {
                j17.a("performMeasureAndLayout called with unattached root");
            }
            if (!ci7Var.K()) {
                j17.a("performMeasureAndLayout called with unplaced root");
            }
            if (this.b) {
                j17.a("performMeasureAndLayout called during measure layout");
            }
            if (((g63) this.i) != null) {
                this.b = true;
                this.c = false;
                try {
                    if ((((j1g) ((p26) ai2Var.v).t).isEmpty() || ((j1g) ((p26) ai2Var.t).t).isEmpty()) ? false : true) {
                        if (ci7Var.A != null) {
                            t(ci7Var, true);
                        } else {
                            s(ci7Var);
                        }
                    }
                    t(ci7Var, false);
                    this.b = false;
                    this.c = false;
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        this.b = false;
                        this.c = false;
                        throw th2;
                    }
                }
            }
        }
    }

    public final boolean q(ci7 ci7Var, boolean z) {
        g63 g63Var;
        ci7 ci7Var2 = (ci7) this.d;
        boolean z2 = ci7Var.j0;
        gi7 gi7Var = ci7Var.Z;
        boolean zC = false;
        if (!z2 && l(ci7Var)) {
            if (ci7Var == ci7Var2) {
                g63Var = (g63) this.i;
                g63Var.getClass();
            } else {
                g63Var = null;
            }
            if (z) {
                zC = gi7Var.e ? c(ci7Var, g63Var) : false;
                if ((zC || gi7Var.f) && e77.i(ci7Var.L(), Boolean.TRUE)) {
                    ci7Var.M();
                }
            } else {
                boolean zD = ci7Var.r() ? d(ci7Var, g63Var) : false;
                if (ci7Var.q()) {
                    if (ci7Var != ci7Var2) {
                        ci7 ci7VarV = ci7Var.v();
                        if (ci7VarV != null && ci7VarV.K() && gi7Var.p.M) {
                            ci7Var.V();
                        }
                    } else {
                        if (ci7Var.V == ai7.u) {
                            ci7Var.f();
                        }
                        ci7 ci7VarV2 = ci7Var.v();
                        kib.m(ci7VarV2 != null ? ((b27) ci7VarV2.Y.d).H : ((gt) fi7.a(ci7Var)).getPlacementScope(), gi7Var.p, 0, 0);
                    }
                    pq6 pq6Var = (pq6) this.f;
                    if (ci7Var.i0 > 0) {
                        ((h4a) pq6Var.t).b(ci7Var);
                        ci7Var.h0 = true;
                    }
                }
                zC = zD;
            }
            e();
        }
        return zC;
    }

    public final boolean r(ci7 ci7Var, boolean z) {
        g63 g63Var;
        boolean zD = false;
        if (!ci7Var.j0 && l(ci7Var)) {
            if (ci7Var == ((ci7) this.d)) {
                g63Var = (g63) this.i;
                g63Var.getClass();
            } else {
                g63Var = null;
            }
            if (z) {
                if (ci7Var.Z.e) {
                    zD = c(ci7Var, g63Var);
                }
            } else if (ci7Var.r()) {
                zD = d(ci7Var, g63Var);
            }
            e();
        }
        return zD;
    }

    public final void s(ci7 ci7Var) {
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            ci7 ci7Var2 = (ci7) objArr[i2];
            if (ci7Var2.s() == ai7.q || ci7Var2.Z.p.Q.e()) {
                if (rn3.E(ci7Var2)) {
                    t(ci7Var2, true);
                } else {
                    s(ci7Var2);
                }
            }
        }
    }

    public final void t(ci7 ci7Var, boolean z) {
        g63 g63Var;
        if (ci7Var.j0) {
            return;
        }
        if (ci7Var == ((ci7) this.d)) {
            g63Var = (g63) this.i;
            g63Var.getClass();
        } else {
            g63Var = null;
        }
        if (z) {
            c(ci7Var, g63Var);
        } else {
            d(ci7Var, g63Var);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 1:
                Map map = (Map) this.i;
                Long l = (Long) this.h;
                Long l2 = (Long) this.g;
                Long l3 = (Long) this.f;
                Long l4 = (Long) this.e;
                ArrayList arrayList = new ArrayList();
                if (this.b) {
                    arrayList.add("isRegularFile");
                }
                if (this.c) {
                    arrayList.add("isDirectory");
                }
                if (l4 != null) {
                    arrayList.add("byteCount=" + l4.longValue());
                }
                if (l3 != null) {
                    arrayList.add("createdAt=" + l3.longValue());
                }
                if (l2 != null) {
                    arrayList.add("lastModifiedAt=" + l2.longValue());
                }
                if (l != null) {
                    arrayList.add("lastAccessedAt=" + l.longValue());
                }
                if (!map.isEmpty()) {
                    arrayList.add("extras=" + map);
                }
                return ql2.R0(arrayList, ", ", "FileMetadata(", ")", null, 56);
            default:
                return super.toString();
        }
    }

    public final boolean u(ci7 ci7Var, boolean z) {
        int iOrdinal = ci7Var.Z.d.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2 || iOrdinal == 3) {
                ((h4a) this.h).b(new ta9(ci7Var, false, z));
            } else {
                if (iOrdinal != 4) {
                    qp3.c();
                    return false;
                }
                if (!ci7Var.r() || z) {
                    ci7Var.Z.p.N = true;
                    if (!ci7Var.j0 && (ci7Var.K() || j(ci7Var))) {
                        ci7 ci7VarV = ci7Var.v();
                        if (ci7VarV == null || !ci7VarV.r()) {
                            ((ai2) this.e).m(ci7Var, s87.u);
                        }
                        if (!this.c) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void v(long j) {
        ci7 ci7Var = (ci7) this.d;
        g63 g63Var = (g63) this.i;
        if (g63Var == null ? false : g63.b(g63Var.a, j)) {
            return;
        }
        if (this.b) {
            j17.a("updateRootConstraints called while measuring");
        }
        this.i = new g63(j);
        boolean zJ = ci7Var.J();
        gi7 gi7Var = ci7Var.Z;
        if (zJ) {
            ci7 ci7Var2 = ci7Var.A;
            if (ci7Var2 != null) {
                gi7Var.e = true;
            }
            gi7Var.p.N = true;
            ((ai2) this.e).m(ci7Var, ci7Var2 != null ? s87.q : s87.u);
        }
    }

    public pn3(ci7 ci7Var) {
        this.a = (byte) 2;
        this.d = ci7Var;
        this.e = new ai2((byte) 15);
        this.f = new pq6((byte) 17);
        this.g = new h4a(0, new ci7[16]);
        this.h = new h4a(0, new ta9[16]);
    }

    public pn3(boolean z, boolean z2, p6b p6bVar, Long l, Long l2, Long l3, Long l4, Map map) {
        this.a = (byte) 1;
        map.getClass();
        this.b = z;
        this.c = z2;
        this.d = p6bVar;
        this.e = l;
        this.f = l2;
        this.g = l3;
        this.h = l4;
        this.i = jk8.c0(map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pn3(boolean z, boolean z2, p6b p6bVar, Long l, Long l2, Long l3, Long l4) {
        this(z, z2, p6bVar, l, l2, l3, l4, np4.q);
        this.a = (byte) 1;
    }
}
