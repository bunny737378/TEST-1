package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cri implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ cri(Object obj, qt5 qt5Var, qt5 qt5Var2, sr9 sr9Var, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = qt5Var;
        this.w = qt5Var2;
        this.t = sr9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        Object obj4 = this.w;
        Object obj5 = this.v;
        Object obj6 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                dri.a((List) obj6, (ut5) obj5, (gt5) obj4, (sr9) obj3, (uu5) obj, nal.K(3073));
                break;
            case 1:
                ((Integer) obj2).getClass();
                dri.b((k1f) obj6, (et5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 2:
                fui fuiVar = (fui) obj6;
                et5 et5Var = (et5) obj5;
                qx3 qx3Var = (qx3) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String str = fuiVar.g;
                    jw6 jw6VarE0 = yy1.e0();
                    pr9 pr9Var = pr9.q;
                    aab.N(str, jw6VarE0, et5Var, hoe.X(ttf.f(pr9Var, 1.0f)), null, uu5Var, 0, 16);
                    ((aui) e4aVar.getValue()).getClass();
                    uu5Var.i0(1426170600);
                    ArrayList arrayList = zti.c;
                    String str2 = ((aui) e4aVar.getValue()).f;
                    boolean zI = uu5Var.i(fuiVar);
                    Object objT = uu5Var.T();
                    byte b2 = 6;
                    if (zI || objT == jy1Var) {
                        objT = new pdi(fuiVar, b2);
                        uu5Var.t0(objT);
                    }
                    mbc.d(arrayList, str2, (gt5) objT, new np6((byte) 29), ttf.f(pr9Var, 1.0f), ((c4b) qx3Var.e.u).h(), ((b4b) qx3Var.e.v).h(), 0.0f, 0.0f, uu5Var, 24576, 800);
                    uu5 uu5Var2 = uu5Var;
                    b3.t(uu5Var2, false, pr9Var, 8.0f, uu5Var2);
                    sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var2), false), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 8.0f, 7);
                    xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var2, 6);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    boolean z = uu5Var2.k(m26.b) != null;
                    uu5Var2.i0(-325847359);
                    for (k3b k3bVar : zti.a) {
                        String str3 = (String) k3bVar.q;
                        String strD0 = ual.d0(((Number) k3bVar.t).intValue(), uu5Var2);
                        boolean zEquals = ((aui) e4aVar.getValue()).e.equals(str3);
                        boolean zI2 = uu5Var2.i(fuiVar) | uu5Var2.g(str3);
                        Object objT2 = uu5Var2.T();
                        if (zI2 || objT2 == jy1Var) {
                            objT2 = new uch(fuiVar, str3, (byte) 6);
                            uu5Var2.t0(objT2);
                        }
                        et5 et5Var2 = (et5) objT2;
                        if (z) {
                            uu5Var2.i0(2061974382);
                            uu5 uu5Var3 = uu5Var2;
                            as4.e(strD0, zEquals, et5Var2, null, false, null, uu5Var3, 0, 56);
                            uu5Var2 = uu5Var3;
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(2062109201);
                            uu5 uu5Var4 = uu5Var2;
                            q6e.e(strD0, zEquals, et5Var2, false, null, uu5Var4, 0, 24);
                            uu5Var2 = uu5Var4;
                            uu5Var2.r(false);
                        }
                    }
                    uu5Var2.r(false);
                    uu5Var2.r(true);
                } else {
                    uu5Var.b0();
                }
                break;
            default:
                vs3 vs3Var = (vs3) obj6;
                e4a e4aVar2 = (e4a) obj5;
                e4a e4aVar3 = (e4a) obj4;
                e4a e4aVar4 = (e4a) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    boolean zG = uu5Var5.g(vs3Var);
                    Object objT3 = uu5Var5.T();
                    if (zG || objT3 == jy1Var) {
                        t01 t01Var = new t01((Object) vs3Var, (Object) e4aVar2, (Object) e4aVar3, (Object) e4aVar4, (byte) 22);
                        uu5Var5.t0(t01Var);
                        objT3 = t01Var;
                    }
                    rpe.y((et5) objT3, null, false, null, null, null, lyb.O, uu5Var5, 805306368, 510);
                } else {
                    uu5Var5.b0();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ cri(Object obj, Object obj2, Object obj3, e4a e4aVar, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = e4aVar;
    }
}
