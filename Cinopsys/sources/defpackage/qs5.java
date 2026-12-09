package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qs5 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ e4a u;

    public /* synthetic */ qs5(e4a e4aVar, e4a e4aVar2, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = e4aVar2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.u;
        e4a e4aVar2 = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    sr9 sr9VarF0 = leg.F0(ttf.f(pr9.q, 1.0f), 16.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF1);
                    String strD0 = ual.d0(((xs5) e4aVar2.getValue()).f ? ((wv0) e4aVar.getValue()) == wv0.w ? R.string.feed_throttled_mdblist : R.string.feed_throttled : R.string.feed_end_of_feed, uu5Var);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strD0, null, wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, 0, 0, 131066);
                    uu5Var.r(true);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    cz2 cz2Var = pyk.I;
                    Object objT = uu5Var2.T();
                    if (objT == a13.a) {
                        objT = new nl1(e4aVar2, e4aVar, (byte) 5);
                        uu5Var2.t0(objT);
                    }
                    o7g.o(cz2Var, (et5) objT, null, pyk.J, null, false, null, null, uu5Var2, 3126, 500);
                }
                break;
        }
        return woiVar;
    }
}
