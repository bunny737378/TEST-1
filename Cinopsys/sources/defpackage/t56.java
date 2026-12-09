package defpackage;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class t56 implements mod, loa, h05 {
    public static final String G = df8.g("GreedyScheduler");
    public final n33 A;
    public Boolean C;
    public final na6 D;
    public final pck E;
    public final gy0 F;
    public final Context q;
    public final oz3 u;
    public boolean v;
    public final ssb y;
    public final y9e z;
    public final HashMap t = new HashMap();
    public final Object w = new Object();
    public final y9e x = new y9e(new vgl((byte) 28));
    public final HashMap B = new HashMap();

    public t56(Context context, n33 n33Var, frh frhVar, ssb ssbVar, y9e y9eVar, pck pckVar) {
        this.q = context;
        p26 p26Var = n33Var.f;
        this.u = new oz3(this, p26Var, n33Var.d);
        this.F = new gy0(p26Var, y9eVar);
        this.E = pckVar;
        this.D = new na6(frhVar);
        this.A = n33Var;
        this.y = ssbVar;
        this.z = y9eVar;
    }

    @Override // defpackage.loa
    public final void a(bdk bdkVar, m63 m63Var) {
        bck bckVarF = ual.F(bdkVar);
        boolean z = m63Var instanceof k63;
        y9e y9eVar = this.z;
        gy0 gy0Var = this.F;
        String str = G;
        y9e y9eVar2 = this.x;
        if (z) {
            if (y9eVar2.f(bckVarF)) {
                return;
            }
            df8.e().a(str, "Constraints met: Scheduling work ID " + bckVarF);
            v4g v4gVarZ = y9eVar2.z(bckVarF);
            gy0Var.K(v4gVarZ);
            y9eVar.getClass();
            y9eVar.x(v4gVarZ, null);
            return;
        }
        df8.e().a(str, "Constraints not met: Cancelling work ID " + bckVarF);
        v4g v4gVarT = y9eVar2.t(bckVarF);
        if (v4gVarT != null) {
            gy0Var.m(v4gVarT);
            int i = ((l63) m63Var).a;
            y9eVar.getClass();
            y9eVar.y(v4gVarT, i);
        }
    }

    @Override // defpackage.h05
    public final void b(bck bckVar, boolean z) {
        u97 u97Var;
        v4g v4gVarT = this.x.t(bckVar);
        if (v4gVarT != null) {
            this.F.m(v4gVarT);
        }
        synchronized (this.w) {
            u97Var = (u97) this.t.remove(bckVar);
        }
        if (u97Var != null) {
            df8.e().a(G, "Stopping tracking for " + bckVar);
            u97Var.l(null);
        }
        if (z) {
            return;
        }
        synchronized (this.w) {
            this.B.remove(bckVar);
        }
    }

    @Override // defpackage.mod
    public final boolean c() {
        return false;
    }

    @Override // defpackage.mod
    public final void d(String str) {
        List<v4g> listR;
        Runnable runnable;
        String str2 = G;
        Boolean boolValueOf = this.C;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(qsb.a(this.q, this.A));
            this.C = boolValueOf;
        }
        if (!boolValueOf.booleanValue()) {
            df8.e().f(str2, "Ignoring schedule request in non-main process");
            return;
        }
        if (!this.v) {
            this.y.a(this);
            this.v = true;
        }
        df8.e().a(str2, "Cancelling work ID " + str);
        oz3 oz3Var = this.u;
        if (oz3Var != null && (runnable = (Runnable) oz3Var.c.remove(str)) != null) {
            ((Handler) oz3Var.b.t).removeCallbacks(runnable);
        }
        y9e y9eVar = this.x;
        y9eVar.getClass();
        str.getClass();
        synchronized (y9eVar.u) {
            listR = ((vgl) y9eVar.t).r(str);
        }
        for (v4g v4gVar : listR) {
            this.F.m(v4gVar);
            y9e y9eVar2 = this.z;
            y9eVar2.getClass();
            y9eVar2.y(v4gVar, -512);
        }
    }

    @Override // defpackage.mod
    public final void e(bdk... bdkVarArr) {
        long jMax;
        Boolean boolValueOf = this.C;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(qsb.a(this.q, this.A));
            this.C = boolValueOf;
        }
        if (!boolValueOf.booleanValue()) {
            df8.e().f(G, "Ignoring schedule request in a secondary process");
            return;
        }
        if (!this.v) {
            this.y.a(this);
            this.v = true;
        }
        HashSet<bdk> hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (bdk bdkVar : bdkVarArr) {
            if (!this.x.f(ual.F(bdkVar))) {
                synchronized (this.w) {
                    bck bckVarF = ual.F(bdkVar);
                    s56 s56Var = (s56) this.B.get(bckVarF);
                    if (s56Var == null) {
                        int i = bdkVar.k;
                        dvg dvgVar = this.A.d;
                        s56Var = new s56(i, System.currentTimeMillis());
                        this.B.put(bckVarF, s56Var);
                    }
                    jMax = (((long) Math.max((bdkVar.k - s56Var.a) - 5, 0)) * 30000) + s56Var.b;
                }
                long jMax2 = Math.max(bdkVar.a(), jMax);
                dvg dvgVar2 = this.A.d;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (bdkVar.b == dck.q) {
                    if (jCurrentTimeMillis < jMax2) {
                        oz3 oz3Var = this.u;
                        if (oz3Var != null) {
                            p26 p26Var = oz3Var.b;
                            HashMap map = oz3Var.c;
                            Runnable runnable = (Runnable) map.remove(bdkVar.a);
                            if (runnable != null) {
                                ((Handler) p26Var.t).removeCallbacks(runnable);
                            }
                            nz3 nz3Var = new nz3(oz3Var, bdkVar, (byte) 0);
                            map.put(bdkVar.a, nz3Var);
                            ((Handler) p26Var.t).postDelayed(nz3Var, jMax2 - System.currentTimeMillis());
                        }
                    } else if (!e77.i(f63.j, bdkVar.j)) {
                        f63 f63Var = bdkVar.j;
                        if (f63Var.d) {
                            df8.e().a(G, "Ignoring " + bdkVar + ". Requires device idle.");
                        } else if (f63Var.i.isEmpty()) {
                            hashSet.add(bdkVar);
                            hashSet2.add(bdkVar.a);
                        } else {
                            df8.e().a(G, "Ignoring " + bdkVar + ". Requires ContentUri triggers.");
                        }
                    } else if (!this.x.f(ual.F(bdkVar))) {
                        df8.e().a(G, "Starting work for " + bdkVar.a);
                        y9e y9eVar = this.x;
                        y9eVar.getClass();
                        v4g v4gVarZ = y9eVar.z(ual.F(bdkVar));
                        this.F.K(v4gVarZ);
                        y9e y9eVar2 = this.z;
                        y9eVar2.getClass();
                        y9eVar2.x(v4gVarZ, null);
                    }
                }
            }
        }
        synchronized (this.w) {
            if (!hashSet.isEmpty()) {
                df8.e().a(G, "Starting tracking for " + TextUtils.join(",", hashSet2));
                for (bdk bdkVar2 : hashSet) {
                    bck bckVarF2 = ual.F(bdkVar2);
                    if (!this.t.containsKey(bckVarF2)) {
                        this.t.put(bckVarF2, tbk.a(this.D, bdkVar2, this.E.b, this));
                    }
                }
            }
        }
    }
}
