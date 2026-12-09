package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i6d implements wt5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ hc3 B;
    public final /* synthetic */ String C;
    public final /* synthetic */ cyf D;
    public final /* synthetic */ List q;
    public final /* synthetic */ int t;
    public final /* synthetic */ uc u;
    public final /* synthetic */ int v;
    public final /* synthetic */ deb w;
    public final /* synthetic */ String x;
    public final /* synthetic */ deb y;
    public final /* synthetic */ n6d z;

    public i6d(List list, int i, uc ucVar, int i2, deb debVar, String str, deb debVar2, n6d n6dVar, e4a e4aVar, hc3 hc3Var, String str2, cyf cyfVar) {
        this.q = list;
        this.t = i;
        this.u = ucVar;
        this.v = i2;
        this.w = debVar;
        this.x = str;
        this.y = debVar2;
        this.z = n6dVar;
        this.A = e4aVar;
        this.B = hc3Var;
        this.C = str2;
        this.D = cyfVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        l8d l8dVar = (l8d) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        uu5 uu5Var = (uu5) obj3;
        int iIntValue = ((Number) obj4).intValue();
        l8dVar.getClass();
        if ((iIntValue & 6) == 0) {
            i = (uu5Var.g(l8dVar) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= uu5Var.h(zBooleanValue) ? 32 : 16;
        }
        int i2 = i;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            f8d.a(zBooleanValue, ttf.f(pr9Var, 1.0f), ul8.N(-358790849, new h6d(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, l8dVar, this.D), uu5Var), uu5Var, ((i2 >> 3) & 14) | 432);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }
}
