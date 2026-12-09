package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class el3 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ el3(gt5 gt5Var, e4a e4aVar, boolean z) {
        this.u = gt5Var;
        this.v = e4aVar;
        this.t = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        e4a e4aVar = this.v;
        gt5 gt5Var = this.u;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.g(e4aVar);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new fl3(gt5Var, e4aVar, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    rpe.y((et5) objT, null, this.t, null, null, null, dok.B, uu5Var, 805306368, 506);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    String str = (String) e4aVar.getValue();
                    xd7 xd7Var = new xd7(0, 5, 7, 115);
                    boolean z = this.t;
                    boolean zH = uu5Var2.h(z) | uu5Var2.g(gt5Var) | uu5Var2.g(e4aVar);
                    Object objT2 = uu5Var2.T();
                    if (zH || objT2 == jy1Var) {
                        objT2 = new qt0(z, gt5Var, e4aVar);
                        uu5Var2.t0(objT2);
                    }
                    vd7 vd7Var = new vd7((gt5) objT2, null, null, null, 62);
                    sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
                    boolean zG2 = uu5Var2.g(e4aVar);
                    Object objT3 = uu5Var2.T();
                    if (zG2 || objT3 == jy1Var) {
                        objT3 = new vj3(e4aVar, (byte) 1);
                        uu5Var2.t0(objT3);
                    }
                    wj7.n(str, (gt5) objT3, sr9VarF2, false, null, null, dok.D, null, null, null, xd7Var, vd7Var, true, 0, 0, null, null, uu5Var2, 12583296, 12779520, 0, 8159096);
                    String strL = fk2.l(8.0f, R.string.custom_url_dialog_helper, uu5Var2, uu5Var2, pr9Var);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strL, null, wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var2, 0, 0, 131066);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ el3(boolean z, gt5 gt5Var, e4a e4aVar) {
        this.t = z;
        this.u = gt5Var;
        this.v = e4aVar;
    }
}
