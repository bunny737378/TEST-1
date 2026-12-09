package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kp2 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ kp2(byte b, gt5 gt5Var, String str) {
        this.q = b;
        this.t = str;
        this.u = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        gt5 gt5Var = this.u;
        String str = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    pr9 pr9Var = pr9.q;
                    byte b3 = 2;
                    sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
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
                    qf2.d(0, 30, null, uu5Var, null, ual.d0(R.string.comment_language_filter, uu5Var), null, false);
                    p7e.a(null, ul8.N(-1362728438, new kp2(b2, gt5Var, str), uu5Var), uu5Var, 48, 1);
                    ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
                    p7e.a(null, ul8.N(2062854579, new kp2(b3, gt5Var, str), uu5Var), uu5Var, 48, 1);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    String strD0 = ual.d0(R.string.comment_language_all, uu5Var2);
                    boolean z = str == null;
                    boolean zG = uu5Var2.g(gt5Var);
                    Object objT = uu5Var2.T();
                    if (zG || objT == jy1Var) {
                        objT = new ab0(gt5Var, (byte) 10);
                        uu5Var2.t0(objT);
                    }
                    p7e.b(strD0, z, (et5) objT, null, false, null, dok.A, null, uu5Var2, 1572864, 184);
                } else {
                    uu5Var2.b0();
                }
                break;
            case 2:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    for (kb0 kb0Var : kb0.z) {
                        String strC0 = a7e.C0(kb0Var, uu5Var3);
                        boolean zI = e77.i(str, xcg.t1(kb0Var.t, '-'));
                        boolean zG2 = uu5Var3.g(gt5Var) | uu5Var3.e(kb0Var.ordinal());
                        Object objT2 = uu5Var3.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new m12(gt5Var, kb0Var, (byte) 5);
                            uu5Var3.t0(objT2);
                        }
                        p7e.b(strC0, zI, (et5) objT2, null, false, null, ul8.N(-268342192, new f6(kb0Var, (byte) 14), uu5Var3), null, uu5Var3, 1572864, 184);
                    }
                } else {
                    uu5Var3.b0();
                }
                break;
            default:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    boolean zG3 = uu5Var4.g(gt5Var);
                    Object objT3 = uu5Var4.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new py9(gt5Var, (byte) 20);
                        uu5Var4.t0(objT3);
                    }
                    vbb.t(str, (et5) objT3, null, uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                break;
        }
        return woiVar;
    }
}
