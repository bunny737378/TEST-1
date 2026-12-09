package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class k2e implements wt5 {
    public final /* synthetic */ ut5 A;
    public final /* synthetic */ wt5 B;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ gt5 E;
    public final /* synthetic */ deb F;
    public final /* synthetic */ String G;
    public final /* synthetic */ boolean H;
    public final /* synthetic */ deb I;
    public final /* synthetic */ mx6 q;
    public final /* synthetic */ Map t;
    public final /* synthetic */ v30 u;
    public final /* synthetic */ wv0 v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ a6a y;
    public final /* synthetic */ ut5 z;

    public k2e(mx6 mx6Var, Map map, v30 v30Var, wv0 wv0Var, gt5 gt5Var, boolean z, a6a a6aVar, ut5 ut5Var, ut5 ut5Var2, wt5 wt5Var, boolean z2, boolean z3, gt5 gt5Var2, deb debVar, String str, boolean z4, deb debVar2) {
        this.q = mx6Var;
        this.t = map;
        this.u = v30Var;
        this.v = wv0Var;
        this.w = gt5Var;
        this.x = z;
        this.y = a6aVar;
        this.z = ut5Var;
        this.A = ut5Var2;
        this.B = wt5Var;
        this.C = z2;
        this.D = z3;
        this.E = gt5Var2;
        this.F = debVar;
        this.G = str;
        this.H = z4;
        this.I = debVar2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        v30 v30Var;
        et5 et5Var;
        rl7 rl7Var = (rl7) obj;
        int iIntValue = ((Number) obj2).intValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        if ((iIntValue2 & 6) == 0) {
            i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i |= uu5Var.e(iIntValue) ? 32 : 16;
        }
        if (uu5Var.Y(i & 1, (i & 147) != 146)) {
            mui muiVar = (mui) this.q.get(iIntValue);
            uu5Var.i0(-1645470881);
            ne6 ne6Var = (ne6) this.t.get(muiVar.h);
            String str = muiVar.h;
            boolean z = this.x;
            boolean zH = uu5Var.h(z) | uu5Var.g(this.w) | uu5Var.g(str) | uu5Var.i(this.y) | uu5Var.i(muiVar) | uu5Var.i(ne6Var);
            v30 v30Var2 = this.u;
            boolean zE = zH | uu5Var.e(v30Var2.ordinal()) | uu5Var.g(this.z) | uu5Var.g(this.A) | uu5Var.g(this.B);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zE || objT == jy1Var) {
                v30Var = v30Var2;
                j2e j2eVar = new j2e(this.x, this.w, str, this.y, muiVar, ne6Var, v30Var, this.z, this.A, this.B);
                uu5Var.t0(j2eVar);
                objT = j2eVar;
            } else {
                v30Var = v30Var2;
            }
            et5 et5Var2 = (et5) objT;
            String str2 = null;
            if (this.C && this.D) {
                uu5Var.i0(-1644387215);
                gt5 gt5Var = this.E;
                boolean zG = uu5Var.g(gt5Var) | uu5Var.i(muiVar);
                Object objT2 = uu5Var.T();
                if (zG || objT2 == jy1Var) {
                    objT2 = new rkc(gt5Var, muiVar, (byte) 5);
                    uu5Var.t0(objT2);
                }
                et5Var = (et5) objT2;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1644301562);
                uu5Var.r(false);
                et5Var = null;
            }
            Boolean boolValueOf = z ? Boolean.valueOf(this.F.contains(str)) : null;
            if (z && this.I.contains(str)) {
                str2 = this.G;
            }
            o2e.h(muiVar, ne6Var, v30Var, this.v, et5Var2, et5Var, boolValueOf, str2, et9.b(rl7Var, !this.H), uu5Var, 0);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
