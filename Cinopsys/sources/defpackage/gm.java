package defpackage;

import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gm implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ cz2 t;

    public /* synthetic */ gm(cz2 cz2Var, byte b) {
        this.q = b;
        this.t = cz2Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        do2 do2Var = do2.a;
        aid aidVar = aid.a;
        pr9 pr9Var = pr9.q;
        za7 za7Var = ci7.l0;
        woi woiVar = woi.a;
        cz2 cz2Var = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    sr9 sr9VarK = leg.E0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), leg.M(0.0f, 0.0f, 0.0f, ((Boolean) cpb.a.getValue()).booleanValue() ? 16.0f : 24.0f, 7)).K(new tk6(xe8.G));
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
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
                    fk2.t(0, cz2Var, uu5Var, true);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    sr9 sr9VarK2 = leg.E0(pr9Var, pm.a).K(new tk6(xe8.G));
                    wa9 wa9VarC2 = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarK2);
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
                    fk2.t(0, cz2Var, uu5Var2, true);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                m20.l(cz2Var, (uu5) obj, nal.K(7));
                break;
            case 3:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    xhd xhdVarA = uhd.a(jn4.b, xe8.E, uu5Var3, 54);
                    int iHashCode3 = Long.hashCode(uu5Var3.U);
                    scb scbVarM3 = uu5Var3.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var3, pr9Var);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, xhdVarA);
                    tl8.P(akd.x, uu5Var3, scbVarM3);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF2);
                    cz2Var.g(aidVar, uu5Var3, 6);
                    uu5Var3.r(true);
                }
                break;
            case 4:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                    int iHashCode4 = Long.hashCode(uu5Var4.U);
                    scb scbVarM4 = uu5Var4.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var4, pr9Var);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, bo2VarA);
                    tl8.P(akd.x, uu5Var4, scbVarM4);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF3);
                    cz2Var.g(do2Var, uu5Var4, 6);
                    uu5Var4.r(true);
                }
                break;
            case 5:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    ViewParent parent = ((View) uu5Var5.k(st.f)).getParent();
                    w64 w64Var = parent instanceof w64 ? (w64) parent : null;
                    Window window = w64Var != null ? w64Var.getWindow() : null;
                    boolean zI = uu5Var5.i(window);
                    Object objT = uu5Var5.T();
                    if (zI || objT == a13.a) {
                        objT = new qi((Object) window, (byte) 13);
                        uu5Var5.t0(objT);
                    }
                    jn4.p((et5) objT, uu5Var5);
                    cz2Var.p(uu5Var5, 6);
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                rpe.w(cz2Var, (uu5) obj, nal.K(7));
                break;
            case 7:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var6.b0();
                } else {
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var6, 0);
                    int iHashCode5 = Long.hashCode(uu5Var6.U);
                    scb scbVarM5 = uu5Var6.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var6, pr9Var);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, bo2VarA2);
                    tl8.P(akd.x, uu5Var6, scbVarM5);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode5));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF4);
                    cz2Var.g(do2Var, uu5Var6, 6);
                    uu5Var6.r(true);
                }
                break;
            case 8:
                ((Integer) obj2).getClass();
                yy1.c(cz2Var, (uu5) obj, nal.K(7));
                break;
            case 9:
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uu5Var7.b0();
                } else {
                    wa9 wa9VarC3 = tn1.c(xe8.A, false);
                    int iHashCode6 = Long.hashCode(uu5Var7.U);
                    scb scbVarM6 = uu5Var7.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var7, pr9Var);
                    u03.d.getClass();
                    uu5Var7.m0();
                    if (uu5Var7.T) {
                        uu5Var7.l(za7Var);
                    } else {
                        uu5Var7.w0();
                    }
                    tl8.P(akd.y, uu5Var7, wa9VarC3);
                    tl8.P(akd.x, uu5Var7, scbVarM6);
                    tl8.P(akd.z, uu5Var7, Integer.valueOf(iHashCode6));
                    tl8.K(uu5Var7);
                    tl8.P(akd.w, uu5Var7, sr9VarF5);
                    fk2.t(0, cz2Var, uu5Var7, true);
                }
                break;
            case 10:
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    uu5Var8.b0();
                } else {
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                    wa9 wa9VarC4 = tn1.c(xe8.u, false);
                    int iHashCode7 = Long.hashCode(uu5Var8.U);
                    scb scbVarM7 = uu5Var8.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var8, xj7Var);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(akd.y, uu5Var8, wa9VarC4);
                    tl8.P(akd.x, uu5Var8, scbVarM7);
                    tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode7));
                    tl8.K(uu5Var8);
                    tl8.P(akd.w, uu5Var8, sr9VarF6);
                    fk2.t(0, cz2Var, uu5Var8, true);
                }
                break;
            case 11:
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    uu5Var9.b0();
                } else {
                    WeakHashMap weakHashMap = mak.w;
                    sr9 sr9VarG0 = leg.G0(h8e.A0(pr9Var, e9e.j(uu5Var9).e), 20.0f, 16.0f);
                    wa9 wa9VarC5 = tn1.c(xe8.u, false);
                    int iHashCode8 = Long.hashCode(uu5Var9.U);
                    scb scbVarM8 = uu5Var9.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var9, sr9VarG0);
                    u03.d.getClass();
                    uu5Var9.m0();
                    if (uu5Var9.T) {
                        uu5Var9.l(za7Var);
                    } else {
                        uu5Var9.w0();
                    }
                    tl8.P(akd.y, uu5Var9, wa9VarC5);
                    tl8.P(akd.x, uu5Var9, scbVarM8);
                    tl8.P(akd.z, uu5Var9, Integer.valueOf(iHashCode8));
                    tl8.K(uu5Var9);
                    tl8.P(akd.w, uu5Var9, sr9VarF7);
                    fk2.t(0, cz2Var, uu5Var9, true);
                }
                break;
            case 12:
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (!uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    uu5Var10.b0();
                } else {
                    cz2Var.g(wi5.a, uu5Var10, 6);
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (!uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    uu5Var11.b0();
                } else {
                    cz2Var.p(uu5Var11, 0);
                }
                break;
            case 14:
                ((Integer) obj2).getClass();
                vp5.c(cz2Var, (uu5) obj, nal.K(7));
                break;
            case 15:
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (!uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    uu5Var12.b0();
                } else {
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var12, 0);
                    int iHashCode9 = Long.hashCode(uu5Var12.U);
                    scb scbVarM9 = uu5Var12.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var12, sr9VarF);
                    u03.d.getClass();
                    uu5Var12.m0();
                    if (uu5Var12.T) {
                        uu5Var12.l(za7Var);
                    } else {
                        uu5Var12.w0();
                    }
                    tl8.P(akd.y, uu5Var12, bo2VarA3);
                    tl8.P(akd.x, uu5Var12, scbVarM9);
                    tl8.P(akd.z, uu5Var12, Integer.valueOf(iHashCode9));
                    tl8.K(uu5Var12);
                    tl8.P(akd.w, uu5Var12, sr9VarF8);
                    fk2.t(0, cz2Var, uu5Var12, true);
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                n86.b(cz2Var, (uu5) obj, nal.K(7));
                break;
            case 17:
                uu5 uu5Var13 = (uu5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (!uu5Var13.Y(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    uu5Var13.b0();
                } else {
                    long jG = ayc.g(40.0f, 40.0f);
                    sr9 sr9VarQ = ttf.q(pr9Var, ff4.b(jG), ff4.a(jG));
                    wa9 wa9VarC6 = tn1.c(xe8.y, false);
                    int iHashCode10 = Long.hashCode(uu5Var13.U);
                    scb scbVarM10 = uu5Var13.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var13, sr9VarQ);
                    u03.d.getClass();
                    uu5Var13.m0();
                    if (uu5Var13.T) {
                        uu5Var13.l(za7Var);
                    } else {
                        uu5Var13.w0();
                    }
                    tl8.P(akd.y, uu5Var13, wa9VarC6);
                    tl8.P(akd.x, uu5Var13, scbVarM10);
                    tl8.P(akd.z, uu5Var13, Integer.valueOf(iHashCode10));
                    tl8.K(uu5Var13);
                    tl8.P(akd.w, uu5Var13, sr9VarF9);
                    fk2.t(0, cz2Var, uu5Var13, true);
                }
                break;
            case 18:
                uu5 uu5Var14 = (uu5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (!uu5Var14.Y(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    uu5Var14.b0();
                } else {
                    cz2Var.g(aidVar, uu5Var14, 0);
                }
                break;
            case 19:
                uu5 uu5Var15 = (uu5) obj;
                int iIntValue15 = ((Integer) obj2).intValue();
                if (!uu5Var15.Y(iIntValue15 & 1, (iIntValue15 & 3) != 2)) {
                    uu5Var15.b0();
                } else {
                    cz2Var.p(uu5Var15, 0);
                }
                break;
            case 20:
                uu5 uu5Var16 = (uu5) obj;
                int iIntValue16 = ((Integer) obj2).intValue();
                if (!uu5Var16.Y(iIntValue16 & 1, (iIntValue16 & 3) != 2)) {
                    uu5Var16.b0();
                } else {
                    sr9 sr9VarB = ttf.b(pr9Var, 24.0f, 0.0f, 2);
                    wa9 wa9VarC7 = tn1.c(xe8.u, false);
                    int iHashCode11 = Long.hashCode(uu5Var16.U);
                    scb scbVarM11 = uu5Var16.m();
                    sr9 sr9VarF10 = v7h.f0(uu5Var16, sr9VarB);
                    u03.d.getClass();
                    uu5Var16.m0();
                    if (uu5Var16.T) {
                        uu5Var16.l(za7Var);
                    } else {
                        uu5Var16.w0();
                    }
                    tl8.P(akd.y, uu5Var16, wa9VarC7);
                    tl8.P(akd.x, uu5Var16, scbVarM11);
                    tl8.P(akd.z, uu5Var16, Integer.valueOf(iHashCode11));
                    tl8.K(uu5Var16);
                    tl8.P(akd.w, uu5Var16, sr9VarF10);
                    fk2.t(0, cz2Var, uu5Var16, true);
                }
                break;
            case 21:
                uu5 uu5Var17 = (uu5) obj;
                int iIntValue17 = ((Integer) obj2).intValue();
                if (!uu5Var17.Y(iIntValue17 & 1, (iIntValue17 & 3) != 2)) {
                    uu5Var17.b0();
                } else {
                    cz2Var.g(ued.a, uu5Var17, 0);
                }
                break;
            case 22:
                uu5 uu5Var18 = (uu5) obj;
                int iIntValue18 = ((Integer) obj2).intValue();
                if (!uu5Var18.Y(iIntValue18 & 1, (iIntValue18 & 3) != 2)) {
                    uu5Var18.b0();
                } else {
                    cz2Var.p(uu5Var18, 0);
                }
                break;
            case 23:
                uu5 uu5Var19 = (uu5) obj;
                int iIntValue19 = ((Integer) obj2).intValue();
                if (!uu5Var19.Y(iIntValue19 & 1, (iIntValue19 & 3) != 2)) {
                    uu5Var19.b0();
                } else {
                    wa9 wa9VarC8 = tn1.c(xe8.y, false);
                    int iHashCode12 = Long.hashCode(uu5Var19.U);
                    scb scbVarM12 = uu5Var19.m();
                    sr9 sr9VarF11 = v7h.f0(uu5Var19, pr9Var);
                    u03.d.getClass();
                    uu5Var19.m0();
                    if (uu5Var19.T) {
                        uu5Var19.l(za7Var);
                    } else {
                        uu5Var19.w0();
                    }
                    tl8.P(akd.y, uu5Var19, wa9VarC8);
                    tl8.P(akd.x, uu5Var19, scbVarM12);
                    tl8.P(akd.z, uu5Var19, Integer.valueOf(iHashCode12));
                    tl8.K(uu5Var19);
                    tl8.P(akd.w, uu5Var19, sr9VarF11);
                    fk2.t(0, cz2Var, uu5Var19, true);
                }
                break;
            case 24:
                uu5 uu5Var20 = (uu5) obj;
                int iIntValue20 = ((Integer) obj2).intValue();
                if (!uu5Var20.Y(iIntValue20 & 1, (iIntValue20 & 3) != 2)) {
                    uu5Var20.b0();
                } else {
                    cz2Var.p(uu5Var20, 6);
                }
                break;
            case 25:
                ((Integer) obj2).getClass();
                a7e.o(cz2Var, (uu5) obj, nal.K(7));
                break;
            case 26:
                ((Integer) obj2).getClass();
                ere.c(cz2Var, (uu5) obj, nal.K(7));
                break;
            case 27:
                ((Integer) obj2).getClass();
                z6e.o(cz2Var, (uu5) obj, nal.K(7));
                break;
            case 28:
                uu5 uu5Var21 = (uu5) obj;
                int iIntValue21 = ((Integer) obj2).intValue();
                if (!uu5Var21.Y(iIntValue21 & 1, (iIntValue21 & 3) != 2)) {
                    uu5Var21.b0();
                } else {
                    sr9 sr9VarM = f81.m(pr9Var, "Container");
                    wa9 wa9VarC9 = tn1.c(xe8.u, true);
                    int iHashCode13 = Long.hashCode(uu5Var21.U);
                    scb scbVarM13 = uu5Var21.m();
                    sr9 sr9VarF12 = v7h.f0(uu5Var21, sr9VarM);
                    u03.d.getClass();
                    uu5Var21.m0();
                    if (uu5Var21.T) {
                        uu5Var21.l(za7Var);
                    } else {
                        uu5Var21.w0();
                    }
                    tl8.P(akd.y, uu5Var21, wa9VarC9);
                    tl8.P(akd.x, uu5Var21, scbVarM13);
                    tl8.P(akd.z, uu5Var21, Integer.valueOf(iHashCode13));
                    tl8.K(uu5Var21);
                    tl8.P(akd.w, uu5Var21, sr9VarF12);
                    fk2.t(0, cz2Var, uu5Var21, true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                g9h.b(cz2Var, (uu5) obj, nal.K(7));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ gm(cz2 cz2Var, int i, byte b) {
        this.q = b;
        this.t = cz2Var;
    }
}
