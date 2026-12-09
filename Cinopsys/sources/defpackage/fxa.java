package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fxa implements wt5 {
    public final /* synthetic */ byte q = 2;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ fxa(et5 et5Var, List list, boolean z, b40 b40Var, eu0 eu0Var) {
        this.u = et5Var;
        this.v = list;
        this.t = z;
        this.w = b40Var;
        this.x = eu0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        byte b = this.q;
        boolean z = this.t;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        Object obj5 = this.x;
        Object obj6 = this.w;
        Object obj7 = this.v;
        Object obj8 = this.u;
        switch (b) {
            case 0:
                pxa pxaVar = (pxa) obj8;
                gt5 gt5Var = (gt5) obj7;
                gt5 gt5Var2 = (gt5) obj6;
                qx3 qx3Var = (qx3) obj5;
                int iIntValue = ((Integer) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    uu5Var.b0();
                } else if (z && iIntValue == 0) {
                    uu5Var.i0(-1369980227);
                    gu3 gu3Var = gu3.a;
                    ea8 ea8VarN = gu3.N();
                    int iX = pxaVar.Z;
                    if (1 > iX || iX >= 13) {
                        int year = ea8VarN.q.getYear();
                        iX = gk7.x(ea8VarN.c());
                        i = year;
                    } else {
                        i = pxaVar.Y;
                    }
                    String strI = gu3.i(iX, true);
                    Boolean bool = pxaVar.d0;
                    String strP = e77.P(bool != null ? bool.booleanValue() ? wh9.t : wh9.u : null, pxaVar.b0, pxaVar.a0, pxaVar.c0, uu5Var, 0);
                    String strD0 = ual.d0(R.string.stats_month_in_review, uu5Var);
                    String str = strI + " " + i;
                    h3j h3jVar = pxaVar.X;
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.e(i) | uu5Var.e(iX);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new hxa((byte) 0, i, iX, gt5Var);
                        uu5Var.t0(objT);
                    }
                    cz1.G(strD0, str, h3jVar, (et5) objT, null, strP, pxaVar.W, uu5Var, 0);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1367597040);
                    di9 di9Var = pxaVar.e0;
                    if (di9Var == null) {
                        uu5Var.i0(-1367597041);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1367597040);
                        v30 v30Var = pxaVar.a;
                        boolean zG2 = uu5Var.g(gt5Var2);
                        Object objT2 = uu5Var.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new py9(gt5Var2, (byte) 17);
                            uu5Var.t0(objT2);
                        }
                        ck7.h(di9Var, v30Var, (et5) objT2, null, qx3Var.p() == iIntValue, uu5Var, 0);
                        uu5Var.r(false);
                    }
                    uu5Var.r(false);
                }
                break;
            case 1:
                Integer num = (Integer) obj8;
                List list = (List) obj7;
                sr9 sr9Var = (sr9) obj6;
                mzf mzfVar = (mzf) obj5;
                rl7 rl7Var = (rl7) obj;
                ((Integer) obj2).getClass();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                rl7Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var2.g(rl7Var) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 131) != 130)) {
                    uu5Var2.b0();
                } else {
                    Object objValueOf = num != null ? String.valueOf(num.intValue()) : null;
                    if (objValueOf == null) {
                        objValueOf = cg5.l(uu5Var2, 404290490, R.string.filmography_upcoming, uu5Var2, false);
                    } else {
                        uu5Var2.i0(404289870);
                        uu5Var2.r(false);
                    }
                    String str2 = objValueOf;
                    int size = list.size();
                    sr9 sr9VarA = rl7Var.a(sr9Var, ayc.e0(0.0f, 400.0f, null, 5), ayc.e0(0.0f, 400.0f, new r47(4294967297L), 1), ayc.e0(0.0f, 400.0f, null, 5));
                    Integer numValueOf = Integer.valueOf(size);
                    Boolean boolValueOf = Boolean.valueOf(z);
                    boolean zG3 = uu5Var2.g(num) | uu5Var2.h(z);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new w10(mzfVar, num, z, (byte) 6);
                        uu5Var2.t0(objT3);
                    }
                    x0e.b(str2, sr9VarA, null, null, null, numValueOf, null, boolValueOf, (et5) objT3, 0.0f, uu5Var2, 0, 0, 1244);
                }
                break;
            default:
                et5 et5Var = (et5) obj8;
                List list2 = (List) obj7;
                b40 b40Var = (b40) obj6;
                eu0 eu0Var = (eu0) obj5;
                xn1 xn1Var = (xn1) obj;
                cf4 cf4Var = (cf4) obj2;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                xn1Var.getClass();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var3.g(xn1Var) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var3.d(cf4Var.q) ? 32 : 16;
                }
                if (!uu5Var3.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarA0 = ick.a0(pr9Var, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, false, 1048575);
                    boolean zG4 = uu5Var3.g(b40Var);
                    Object objT4 = uu5Var3.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new tof(b40Var, (byte) 9);
                        uu5Var3.t0(objT4);
                    }
                    sr9 sr9VarA2 = a8e.a(sr9VarA0, (gt5) objT4);
                    boolean z2 = this.t;
                    whg.a(et5Var, list2, z2, sr9VarA2, uu5Var3, 0);
                    float f = ((cf4Var.q * 0.65f) + 0.0f) / 23.0f;
                    sr9 sr9VarA3 = xn1Var.a(pr9Var, xe8.y);
                    boolean zD = uu5Var3.d(f) | uu5Var3.g(eu0Var);
                    Object objT5 = uu5Var3.T();
                    if (zD || objT5 == jy1Var) {
                        objT5 = new yhg(f, eu0Var);
                        uu5Var3.t0(objT5);
                    }
                    sr9 sr9VarZ = ick.Z(sr9VarA3, (gt5) objT5);
                    Object objT6 = uu5Var3.T();
                    if (objT6 == jy1Var) {
                        objT6 = new f9g((byte) 10);
                        uu5Var3.t0(objT6);
                    }
                    sr9 sr9VarA4 = a8e.a(sr9VarZ, (gt5) objT6);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarA4);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(ci7.l0);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, wa9VarC);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                    whg.b(6, 4, null, uu5Var3, z2);
                    uu5Var3.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ fxa(Integer num, List list, sr9 sr9Var, boolean z, mzf mzfVar) {
        this.u = num;
        this.v = list;
        this.w = sr9Var;
        this.t = z;
        this.x = mzfVar;
    }

    public /* synthetic */ fxa(boolean z, pxa pxaVar, gt5 gt5Var, gt5 gt5Var2, qx3 qx3Var) {
        this.t = z;
        this.u = pxaVar;
        this.v = gt5Var;
        this.w = gt5Var2;
        this.x = qx3Var;
    }
}
