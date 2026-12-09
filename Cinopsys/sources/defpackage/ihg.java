package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ihg implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sch t;

    public /* synthetic */ ihg(sch schVar, byte b) {
        this.q = b;
        this.t = schVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        sch schVar = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    mhg.i(54, ul8.N(752753090, new old(schVar, (byte) 9), uu5Var), ul8.N(716747882, new ihg(schVar, b2), uu5Var), uu5Var, leg.F0(ttf.f(pr9Var, 1.0f), 16.0f));
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.I, uu5Var2, 48);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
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
                    String str = schVar.c;
                    zk4 zk4Var = sl8.a;
                    r4h.b(str, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.g, uu5Var2, 1572864, 0, 131006);
                    r4h.b(ual.d0(R.string.support_screen_one_time_purchase, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var2, 0, 0, 131066);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }
}
