package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cv4 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ int u;
    public final /* synthetic */ qt5 v;

    public /* synthetic */ cv4(byte b, int i, qt5 qt5Var, Object obj) {
        this.q = b;
        this.t = obj;
        this.u = i;
        this.v = qt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        int i = this.u;
        woi woiVar = woi.a;
        qt5 qt5Var = this.v;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                String str = (String) obj4;
                et5 et5Var = (et5) qt5Var;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    String strX = m20.x(2, uu5Var, str);
                    if (strX == null) {
                        uu5Var.i0(289162551);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(289162552);
                        sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13);
                        wa9 wa9VarC = tn1.c(xe8.y, false);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, wa9VarC);
                        tl8.P(akd.x, uu5Var, scbVarM);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF0);
                        m20.j(strX, this.u, et5Var != null, et5Var, false, null, uu5Var, 0, 48);
                        uu5Var.r(true);
                        uu5Var.r(false);
                    }
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                String str2 = (String) obj4;
                an4 an4Var = (an4) qt5Var;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    String strX2 = m20.x(2, uu5Var2, str2);
                    if (strX2 == null) {
                        uu5Var2.i0(1959325528);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1959325529);
                        sr9 sr9VarJ1 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13);
                        wa9 wa9VarC2 = tn1.c(xe8.y, false);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ1);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, wa9VarC2);
                        tl8.P(akd.x, uu5Var2, scbVarM2);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF1);
                        m20.j(strX2, this.u, an4Var != null, an4Var, false, null, uu5Var2, 0, 48);
                        uu5Var2.r(true);
                        uu5Var2.r(false);
                    }
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                ArrayList arrayList = (ArrayList) obj4;
                gt5 gt5Var = (gt5) qt5Var;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    int size = arrayList.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj5 = arrayList.get(i3);
                        i3++;
                        int i4 = i2 + 1;
                        if (i2 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        String str3 = (String) obj5;
                        boolean z = i2 == i;
                        boolean zG = uu5Var3.g(gt5Var) | uu5Var3.e(i2);
                        Object objT = uu5Var3.T();
                        if (zG || objT == a13.a) {
                            objT = new pf(gt5Var, i2, (byte) 4);
                            uu5Var3.t0(objT);
                        }
                        q6e.e(str3, z, (et5) objT, false, null, uu5Var3, 0, 24);
                        i2 = i4;
                    }
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            default:
                tdb tdbVar = (tdb) obj4;
                gt5 gt5Var2 = (gt5) qt5Var;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    syd.A(tdbVar, i, gt5Var2, uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
        }
    }
}
