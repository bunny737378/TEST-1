package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class lm5 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ um5 t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ et5 x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    public /* synthetic */ lm5(um5 um5Var, gt5 gt5Var, boolean z, boolean z2, et5 et5Var, int i, int i2, byte b) {
        this.q = b;
        this.t = um5Var;
        this.u = gt5Var;
        this.v = z;
        this.w = z2;
        this.x = et5Var;
        this.y = i;
        this.z = i2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int i;
        cz2 cz2Var;
        cz2 cz2VarN;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(pr9.q, 1.0f), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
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
                    qf2.d(0, 30, null, uu5Var, null, ual.d0(R.string.sort_by, uu5Var), null, false);
                    p7e.a(null, ul8.N(-22778916, new lm5(this.t, this.u, this.v, this.w, this.x, this.y, this.z, (byte) 1), uu5Var), uu5Var, 48, 1);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                    return woiVar;
                }
                for (um5 um5Var : um5.x) {
                    um5Var.getClass();
                    int iOrdinal = um5Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.followed_people_sort_followed;
                    } else if (iOrdinal == 1) {
                        i = R.string.followed_people_sort_name;
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.followed_people_sort_age;
                    }
                    String strD0 = ual.d0(i, uu5Var2);
                    um5 um5Var2 = this.t;
                    boolean z = um5Var == um5Var2;
                    gt5 gt5Var = this.u;
                    boolean zG = uu5Var2.g(gt5Var) | uu5Var2.e(um5Var.ordinal());
                    Object objT = uu5Var2.T();
                    if (zG || objT == a13.a) {
                        objT = new ik5(gt5Var, um5Var, (byte) 3);
                        uu5Var2.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean z2 = this.v;
                    um5 um5Var3 = um5.v;
                    boolean z3 = um5Var != um5Var3 || z2;
                    if (um5Var == um5Var2) {
                        uu5Var2.i0(-1274306563);
                        cz2VarN = ul8.N(1861303518, new o21((byte) 5, this.x, this.w), uu5Var2);
                        uu5Var2.r(false);
                    } else {
                        if (um5Var != um5Var3 || z2) {
                            uu5Var2.i0(-1273934843);
                            uu5Var2.r(false);
                            cz2Var = null;
                        } else {
                            uu5Var2.i0(-1274087951);
                            cz2VarN = ul8.N(920723797, new xb(this.y, this.z), uu5Var2);
                            uu5Var2.r(false);
                        }
                        uu5 uu5Var3 = uu5Var2;
                        p7e.b(strD0, z, et5Var, null, z3, null, null, cz2Var, uu5Var3, 0, 104);
                        uu5Var2 = uu5Var3;
                    }
                    cz2Var = cz2VarN;
                    uu5 uu5Var4 = uu5Var2;
                    p7e.b(strD0, z, et5Var, null, z3, null, null, cz2Var, uu5Var4, 0, 104);
                    uu5Var2 = uu5Var4;
                }
                return woiVar;
        }
    }
}
