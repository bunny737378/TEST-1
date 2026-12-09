package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wk implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ int u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ wk(List list, int i, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = i;
        this.v = gt5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        float f = 0.0f;
        gt5 gt5Var = this.v;
        int i = this.u;
        List list = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    c6e.M(leg.J0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 16.0f, 12.0f, 2), 0.0f, ul8.N(-546647678, new wk(list, i, gt5Var, b2), uu5Var), uu5Var, 384);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                asf asfVar = (asf) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                asfVar.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.g(asfVar) ? 4 : 2;
                }
                int i2 = iIntValue2;
                if (!uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
                    uu5Var2.b0();
                    return woiVar;
                }
                int i3 = 0;
                for (Object obj4 : list) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        bn1.b0();
                        throw null;
                    }
                    int iIntValue3 = ((Number) obj4).intValue();
                    byte b3 = i == iIntValue3 ? b2 : (byte) 0;
                    boolean zG = uu5Var2.g(gt5Var) | uu5Var2.e(iIntValue3);
                    Object objT = uu5Var2.T();
                    if (zG || objT == a13.a) {
                        objT = new pf(gt5Var, iIntValue3, b2);
                        uu5Var2.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    x5e x5eVar = x5e.a;
                    int size = list.size();
                    fje fjeVarB = kje.b(6, uu5Var2);
                    fjeVarB.getClass();
                    jhd jhdVar = (jhd) fjeVarB;
                    fje fjeVarC = jhdVar;
                    if (size != b2) {
                        fjeVarC = i3 == 0 ? kje.c(jhdVar) : i3 == size + (-1) ? kje.a(jhdVar) : qt.e;
                    }
                    zk4 zk4Var = p6h.g;
                    byte b4 = b2;
                    asf asfVar2 = asfVar;
                    long j = ((hc2) uu5Var2.k(zk4Var)).j;
                    long j2 = ((hc2) uu5Var2.k(zk4Var)).k;
                    ned nedVar = in2.u;
                    long jE = rn3.e(f, f, f, f, nedVar);
                    long jE2 = rn3.e(f, f, f, f, nedVar);
                    long jE3 = rn3.e(f, f, f, f, nedVar);
                    long jE4 = rn3.e(f, f, f, f, nedVar);
                    long jE5 = rn3.e(f, f, f, f, nedVar);
                    long jE6 = rn3.e(f, f, f, f, nedVar);
                    long jE7 = rn3.e(f, f, f, f, nedVar);
                    long jE8 = rn3.e(f, f, f, f, nedVar);
                    long jE9 = rn3.e(f, f, f, f, nedVar);
                    cn2 cn2Var = ((pl8) uu5Var2.k(sl8.a)).a;
                    v5e v5eVar = cn2Var.n0;
                    woi woiVar2 = woiVar;
                    if (v5eVar == null) {
                        v5eVar = new v5e(dn2.d(cn2Var, 31), dn2.d(cn2Var, 14), dn2.d(cn2Var, 23), 0L, dn2.d(cn2Var, 17), dn2.d(cn2Var, 23), dn2.d(cn2Var, 31), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.12f, dn2.d(cn2Var, 23)), 0L, wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.12f, dn2.d(cn2Var, 23)));
                        cn2Var.n0 = v5eVar;
                    }
                    long j3 = j != 16 ? j : v5eVar.a;
                    long j4 = j2 != r6 ? j2 : v5eVar.b;
                    long j5 = jE != r6 ? jE : v5eVar.d;
                    long j6 = jE2 != r6 ? jE2 : v5eVar.e;
                    long j7 = jE3 != r6 ? jE3 : v5eVar.f;
                    long j8 = jE4 != r6 ? jE4 : v5eVar.g;
                    long j9 = jE5 != r6 ? jE5 : v5eVar.h;
                    long j10 = jE6 != r6 ? jE6 : v5eVar.i;
                    long j11 = jE7 != r6 ? jE7 : v5eVar.j;
                    long j12 = jE8 != r6 ? jE8 : v5eVar.k;
                    if (jE9 == 16) {
                        jE9 = v5eVar.l;
                    }
                    asfVar = asfVar2;
                    c6e.p(asfVar, b3, et5Var, fjeVarC, null, false, new v5e(j3, j4, 0L, j5, j6, j7, j8, j9, j10, j11, j12, jE9), null, null, null, ul8.N(1002316088, new tk(iIntValue3, (byte) 0), uu5Var2), uu5Var2, i2 & 14);
                    b2 = b4;
                    i3 = i4;
                    woiVar = woiVar2;
                    f = 0.0f;
                }
                return woiVar;
        }
    }
}
