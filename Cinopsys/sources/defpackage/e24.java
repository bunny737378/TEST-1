package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class e24 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ et5 u;
    public final /* synthetic */ sr9 v;

    public /* synthetic */ e24(et5 et5Var, boolean z, sr9 sr9Var, int i) {
        this.q = (byte) 0;
        this.u = et5Var;
        this.t = z;
        this.v = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        sr9 sr9Var = this.v;
        boolean z = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sy1.n(nal.K(1), et5Var, (uu5) obj, sr9Var, z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                aab.l(nal.K(1), et5Var, (uu5) obj, sr9Var, z);
                break;
            case 2:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    cz2 cz2VarN = ul8.N(1125290011, new gu(z, sr9Var, (byte) 5), uu5Var);
                    cz2 cz2VarN2 = ul8.N(1241254557, new a6(et5Var, (byte) 22), uu5Var);
                    s1b s1bVar = nqh.a;
                    zk4 zk4Var = sl8.a;
                    v60.b(cz2VarN, null, cz2VarN2, null, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var.k(zk4Var)).a.n, uu5Var, 62), uu5Var), null, uu5Var, 390, 442);
                    r4h.b(ual.d0(R.string.reorder_profile_sections_hint, uu5Var), leg.H0(pr9Var, 16.0f, 0.0f, 2), wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 48, 0, 131064);
                    ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    cz2 cz2VarN3 = ul8.N(-1652929142, new gu(z, sr9Var, (byte) 6), uu5Var2);
                    cz2 cz2VarN4 = ul8.N(-2052435572, new a6(et5Var, (byte) 25), uu5Var2);
                    s1b s1bVar2 = nqh.a;
                    zk4 zk4Var2 = sl8.a;
                    v60.b(cz2VarN3, null, cz2VarN4, null, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var2.k(zk4Var2)).a.n, uu5Var2, 62), uu5Var2), null, uu5Var2, 390, 442);
                    r4h.b(ual.d0(R.string.reorder_rating_sources_hint, uu5Var2), leg.H0(pr9Var, 16.0f, 0.0f, 2), wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var2)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.l, uu5Var2, 48, 0, 131064);
                    ayc.k(uu5Var2, ttf.h(pr9Var, 8.0f));
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ e24(boolean z, et5 et5Var, sr9 sr9Var, int i) {
        this.q = (byte) 1;
        this.t = z;
        this.u = et5Var;
        this.v = sr9Var;
    }

    public /* synthetic */ e24(boolean z, sr9 sr9Var, et5 et5Var, byte b) {
        this.q = b;
        this.t = z;
        this.v = sr9Var;
        this.u = et5Var;
    }
}
