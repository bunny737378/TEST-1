package defpackage;

import android.content.Context;
import android.content.res.Resources;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vb implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ vb(e4a e4aVar, e4a e4aVar2, e4a e4aVar3) {
        this.q = (byte) 1;
        this.t = e4aVar;
        this.u = e4aVar2;
        this.v = e4aVar3;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        boolean z;
        long jC;
        long j;
        boolean z2;
        byte b = this.q;
        byte b2 = 6;
        ja3 ja3Var = null;
        byte b3 = 5;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj5 = this.v;
        Object obj6 = this.t;
        Object obj7 = this.u;
        switch (b) {
            case 0:
                ml7 ml7Var = (ml7) obj7;
                e4a e4aVar = (e4a) obj6;
                nb1 nb1Var = (nb1) obj5;
                cf4 cf4Var = (cf4) obj2;
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var.d(cf4Var.q) ? 32 : 16;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 145) != 144)) {
                    uu5Var.b0();
                } else if (((cre) e4aVar.getValue()).e) {
                    v56 v56Var = new v56(3);
                    sr9 sr9VarH0 = leg.H0(ttf.d(pr9Var, 1.0f), 8.0f, 0.0f, 2);
                    float f = cf4Var.q;
                    WeakHashMap weakHashMap = mak.w;
                    s1b s1bVarM = leg.M(0.0f, f, 0.0f, nal.c(e9e.j(uu5Var).e, uu5Var).a() + 16.0f + 0.0f, 5);
                    ee0 ee0Var = new ee0(4.0f, true, new ds());
                    ee0 ee0Var2 = new ee0(14.0f, true, new ds());
                    boolean zG = uu5Var.g(e4aVar) | uu5Var.g(nb1Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new z(nb1Var, e4aVar, b2);
                        uu5Var.t0(objT);
                    }
                    jn4.n(v56Var, sr9VarH0, ml7Var, s1bVarM, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var, 1769520, 1936);
                }
                break;
            case 1:
                e4a e4aVar2 = (e4a) obj6;
                e4a e4aVar3 = (e4a) obj5;
                rma rmaVar = (rma) obj2;
                float fFloatValue = ((Float) obj3).floatValue();
                ((Float) obj4).getClass();
                ok0.b(e4aVar2, (e4a) obj7, e4aVar3, fFloatValue, ((rma) obj).a);
                tk0 tk0Var = (tk0) e4aVar3.getValue();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (rmaVar.a >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (rmaVar.a & 4294967295L));
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (((ysf) e4aVar2.getValue()).a >> 32));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (((ysf) e4aVar2.getValue()).a & 4294967295L));
                if (tk0Var.a != 1.0f) {
                    float fA = tk0Var.a(fIntBitsToFloat3, fIntBitsToFloat4);
                    tk0Var = new tk0(tk0Var.a, zsk.t(tk0Var.b - (fIntBitsToFloat / fA), 0.0f, 1000.0f), zsk.t(tk0Var.c - (fIntBitsToFloat2 / fA), 0.0f, 438.8f));
                }
                e4aVar3.setValue(tk0Var);
                break;
            case 2:
                String str = (String) obj;
                String str2 = (String) obj2;
                Integer num = (Integer) obj3;
                int iIntValue2 = num.intValue();
                Integer num2 = (Integer) obj4;
                int iIntValue3 = num2.intValue();
                str.getClass();
                str2.getClass();
                ((m7a) obj7).f(new oyb(c1e.z, (String) null, str, wh9.w, ez1.V((Resources) obj6, str2, iIntValue2, iIntValue3), (String) null, ((exd) obj5).a, num, num2, 34));
                break;
            case 3:
                String str3 = (String) obj;
                String str4 = (String) obj2;
                Integer num3 = (Integer) obj3;
                int iIntValue4 = num3.intValue();
                Integer num4 = (Integer) obj4;
                int iIntValue5 = num4.intValue();
                str3.getClass();
                str4.getClass();
                ((m7a) obj7).f(new oyb(c1e.z, (String) null, str3, wh9.w, ez1.V((Resources) obj6, str4, iIntValue4, iIntValue5), (String) null, ((owe) obj5).a, num3, num4, 34));
                break;
            case 4:
                gt5 gt5Var = (gt5) obj6;
                ArrayList arrayList = (ArrayList) obj5;
                et5 et5Var = (et5) obj2;
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                et5Var.getClass();
                if ((iIntValue6 & 48) == 0) {
                    iIntValue6 |= uu5Var2.i(et5Var) ? 32 : 16;
                }
                if (uu5Var2.Y(iIntValue6 & 1, (iIntValue6 & 145) != 144)) {
                    uu5Var2.i0(-1537593518);
                    uu5Var2.r(false);
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj8 = arrayList.get(i2);
                        i2++;
                        k3b k3bVar = (k3b) obj8;
                        Object obj9 = k3bVar.q;
                        String str5 = (String) k3bVar.t;
                        boolean zI = e77.i(obj9, obj7);
                        boolean zG2 = uu5Var2.g(gt5Var) | uu5Var2.i(obj9) | ((iIntValue6 & 112) == 32);
                        Object objT2 = uu5Var2.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new u01((Object) gt5Var, obj9, (Object) et5Var, (byte) 15);
                            uu5Var2.t0(objT2);
                        }
                        in4.a(0, (et5) objT2, uu5Var2, str5, zI);
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
            case 5:
                List<k3b> list = (List) obj7;
                List list2 = (List) obj6;
                gt5 gt5Var2 = (gt5) obj5;
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((do2) obj).getClass();
                ((et5) obj2).getClass();
                if (uu5Var3.Y(iIntValue7 & 1, (iIntValue7 & 129) != 128)) {
                    for (k3b k3bVar2 : list) {
                        String str6 = (String) k3bVar2.q;
                        String str7 = (String) k3bVar2.t;
                        boolean zContains = list2.contains(str6);
                        boolean zG3 = uu5Var3.g(gt5Var2) | uu5Var3.g(str6);
                        Object objT3 = uu5Var3.T();
                        if (zG3 || objT3 == jy1Var) {
                            i = 0;
                            objT3 = new hn4((byte) 0, gt5Var2, str6);
                            uu5Var3.t0(objT3);
                        } else {
                            i = 0;
                        }
                        in4.a(i, (et5) objT3, uu5Var3, str7, zContains);
                    }
                } else {
                    uu5Var3.b0();
                }
                break;
            case 6:
                dw6 dw6Var = (dw6) obj7;
                v2 v2Var = (v2) obj6;
                vt5 vt5Var = (vt5) obj5;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue8 & 48) == 0) {
                    iIntValue8 |= uu5Var4.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var4.Y(iIntValue8 & 1, (iIntValue8 & 145) != 144)) {
                    uu5Var4.b0();
                } else if (zBooleanValue) {
                    uu5Var4.i0(559477293);
                    ee0 ee0Var3 = new ee0(12.0f, true, new ds());
                    boolean zE = uu5Var4.e(dw6Var.ordinal());
                    Object objT4 = uu5Var4.T();
                    if (zE || objT4 == jy1Var) {
                        objT4 = new or4(dw6Var, (byte) 17);
                        uu5Var4.t0(objT4);
                    }
                    gk7.d(null, null, null, ee0Var3, null, null, false, null, null, (gt5) objT4, uu5Var4, 12582912, 0, 879);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.i0(559771142);
                    ee0 ee0Var4 = new ee0(12.0f, true, new ds());
                    boolean zI2 = uu5Var4.i(v2Var) | uu5Var4.e(dw6Var.ordinal()) | uu5Var4.g(vt5Var);
                    Object objT5 = uu5Var4.T();
                    if (zI2 || objT5 == jy1Var) {
                        objT5 = new sm4((Object) v2Var, (Object) dw6Var, (Object) vt5Var, (byte) 10);
                        uu5Var4.t0(objT5);
                    }
                    gk7.d(null, null, null, ee0Var4, null, null, false, null, null, (gt5) objT5, uu5Var4, 0, 0, 1007);
                    uu5Var4.r(false);
                }
                break;
            case 7:
                epa epaVar = (epa) obj7;
                gt5 gt5Var3 = (gt5) obj6;
                et5 et5Var2 = (et5) obj5;
                int iIntValue9 = ((Integer) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue10 = ((Integer) obj4).intValue();
                ((l2b) obj).getClass();
                if ((iIntValue10 & 48) == 0) {
                    iIntValue10 |= uu5Var5.e(iIntValue9) ? 32 : 16;
                }
                if (!uu5Var5.Y(iIntValue10 & 1, (iIntValue10 & 145) != 144)) {
                    uu5Var5.b0();
                } else if (iIntValue9 == 0) {
                    uu5Var5.i0(1133867230);
                    zr4.s(epaVar.a, uu5Var5, 0);
                    uu5Var5.r(false);
                } else if (iIntValue9 == 1) {
                    uu5Var5.i0(1133869624);
                    zr4.c(0, uu5Var5);
                    uu5Var5.r(false);
                } else if (iIntValue9 != 2) {
                    uu5Var5.i0(790398042);
                    uu5Var5.r(false);
                } else {
                    uu5Var5.i0(1133870952);
                    z6e.A(gt5Var3, et5Var2, null, uu5Var5, 0);
                    uu5Var5.r(false);
                }
                break;
            case 8:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                v2 v2Var2 = (v2) obj7;
                String str8 = (String) obj6;
                Context context = (Context) obj5;
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue11 = ((Integer) obj4).intValue();
                pg1 pg1Var = xe8.G;
                be0 be0Var = jn4.c;
                ((m00) obj).getClass();
                if ((iIntValue11 & 48) == 0) {
                    iIntValue11 |= uu5Var6.h(zBooleanValue2) ? 32 : 16;
                }
                if (uu5Var6.Y(iIntValue11 & 1, (iIntValue11 & 145) != 144)) {
                    za7 za7Var = ci7.l0;
                    if (zBooleanValue2) {
                        uu5Var6.i0(358150984);
                        bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var6, 0);
                        int iHashCode = Long.hashCode(uu5Var6.U);
                        scb scbVarM = uu5Var6.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var6, pr9Var);
                        u03.d.getClass();
                        uu5Var6.m0();
                        if (uu5Var6.T) {
                            uu5Var6.l(za7Var);
                        } else {
                            uu5Var6.w0();
                        }
                        tl8.P(e00Var4, uu5Var6, bo2VarA);
                        tl8.P(e00Var3, uu5Var6, scbVarM);
                        tb2.x(iHashCode, uu5Var6, e00Var2, uu5Var6);
                        tl8.P(e00Var, uu5Var6, sr9VarF0);
                        ere.e(0, 0, uu5Var6, bv3.t(ick.Z(pr9Var, new fw4((byte) 4)), new fw4((byte) 5)));
                        ayc.k(uu5Var6, ttf.h(pr9Var, 20.0f));
                        uu5Var6.r(true);
                        uu5Var6.r(false);
                    } else if (v2Var2.isEmpty()) {
                        uu5Var6.i0(359229226);
                        uu5Var6.r(false);
                    } else {
                        uu5Var6.i0(358402766);
                        bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var6, 0);
                        int iHashCode2 = Long.hashCode(uu5Var6.U);
                        scb scbVarM2 = uu5Var6.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var6, pr9Var);
                        u03.d.getClass();
                        uu5Var6.m0();
                        if (uu5Var6.T) {
                            uu5Var6.l(za7Var);
                        } else {
                            uu5Var6.w0();
                        }
                        tl8.P(e00Var4, uu5Var6, bo2VarA2);
                        tl8.P(e00Var3, uu5Var6, scbVarM2);
                        tb2.x(iHashCode2, uu5Var6, e00Var2, uu5Var6);
                        tl8.P(e00Var, uu5Var6, sr9VarF1);
                        sr9 sr9VarT = bv3.t(ick.Z(pr9Var, new fw4((byte) 4)), new fw4((byte) 5));
                        ee0 ee0Var5 = new ee0(10.0f, true, new ds());
                        boolean zI3 = uu5Var6.i(v2Var2) | uu5Var6.g(str8) | uu5Var6.i(context);
                        Object objT6 = uu5Var6.T();
                        if (zI3 || objT6 == jy1Var) {
                            objT6 = new sm4((Object) v2Var2, (Object) str8, (Object) context, (byte) 18);
                            uu5Var6.t0(objT6);
                        }
                        gk7.d(sr9VarT, null, null, ee0Var5, null, null, false, null, null, (gt5) objT6, uu5Var6, 24576, 0, 1006);
                        ayc.k(uu5Var6, ttf.h(pr9Var, 20.0f));
                        uu5Var6.r(true);
                        uu5Var6.r(false);
                    }
                } else {
                    uu5Var6.b0();
                }
                break;
            case 9:
                List list3 = (List) obj7;
                Integer num5 = (Integer) obj6;
                gt5 gt5Var4 = (gt5) obj5;
                int iIntValue12 = ((Integer) obj2).intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue13 = ((Integer) obj4).intValue();
                ((rl7) obj).getClass();
                if ((iIntValue13 & 48) == 0) {
                    iIntValue13 |= uu5Var7.e(iIntValue12) ? 32 : 16;
                }
                if (uu5Var7.Y(iIntValue13 & 1, (iIntValue13 & 145) != 144)) {
                    int iIntValue14 = ((Number) list3.get(iIntValue12)).intValue();
                    boolean z3 = num5 != null && iIntValue14 == num5.intValue();
                    boolean zG4 = uu5Var7.g(gt5Var4) | uu5Var7.e(iIntValue14);
                    Object objT7 = uu5Var7.T();
                    if (zG4 || objT7 == jy1Var) {
                        objT7 = new pf(gt5Var4, iIntValue14, (byte) 7);
                        uu5Var7.t0(objT7);
                    }
                    et5 et5Var3 = (et5) objT7;
                    boolean z4 = !z3;
                    jhd jhdVarA = khd.a(50);
                    if (z3) {
                        uu5Var7.i0(-1352498103);
                        zk4 zk4Var = p6h.g;
                        jC = ((hc2) uu5Var7.k(zk4Var)).j;
                        z = false;
                        uu5Var7.r(false);
                        uu5Var7.i0(-1352493589);
                        j = ((hc2) uu5Var7.k(zk4Var)).k;
                    } else {
                        z = false;
                        uu5Var7.i0(-1352496147);
                        zk4 zk4Var2 = sl8.a;
                        jC = wl2.c(0.6f, ((pl8) uu5Var7.k(zk4Var2)).a.r);
                        uu5Var7.r(false);
                        uu5Var7.i0(-1352492060);
                        j = ((pl8) uu5Var7.k(zk4Var2)).a.q;
                    }
                    uu5Var7.r(z);
                    gjg.c(et5Var3, null, z4, jhdVarA, jC, j, 0.0f, 0.0f, null, null, ul8.N(248506512, new tk(iIntValue14, b3), uu5Var7), uu5Var7, 0, 962);
                } else {
                    uu5Var7.b0();
                }
                break;
            case 10:
                ArrayList arrayList2 = (ArrayList) obj7;
                suc sucVar = (suc) obj5;
                e4a e4aVar4 = (e4a) obj6;
                boolean zBooleanValue3 = ((Boolean) obj2).booleanValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue15 = ((Integer) obj4).intValue();
                ((m00) obj).getClass();
                if ((iIntValue15 & 48) == 0) {
                    iIntValue15 |= uu5Var8.h(zBooleanValue3) ? 32 : 16;
                }
                if (!uu5Var8.Y(iIntValue15 & 1, (iIntValue15 & 145) != 144)) {
                    uu5Var8.b0();
                } else if (zBooleanValue3) {
                    uu5Var8.i0(1255353310);
                    ere.b(0, 0, 3, uu5Var8, null);
                    uu5Var8.r(false);
                } else if (arrayList2.isEmpty()) {
                    uu5Var8.i0(1256618327);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.i0(1255476659);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var8, 48);
                    int iHashCode3 = Long.hashCode(uu5Var8.U);
                    scb scbVarM3 = uu5Var8.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var8, pr9Var);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(ci7.l0);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(akd.y, uu5Var8, xhdVarA);
                    tl8.P(akd.x, uu5Var8, scbVarM3);
                    tl8.P(akd.z, uu5Var8, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var8);
                    sr9 sr9VarT2 = bv3.t(ick.Z(bvc.h(uu5Var8, sr9VarF2, akd.w, 1.0f, true), new fw4((byte) 4)), new fw4((byte) 5));
                    ee0 ee0Var6 = new ee0(10.0f, true, new ds());
                    boolean zI4 = uu5Var8.i(arrayList2);
                    Object objT8 = uu5Var8.T();
                    if (zI4 || objT8 == jy1Var) {
                        objT8 = new nu(arrayList2, (byte) 9);
                        uu5Var8.t0(objT8);
                    }
                    gk7.d(sr9VarT2, null, null, ee0Var6, null, null, false, null, null, (gt5) objT8, uu5Var8, 24576, 0, 1006);
                    if (sucVar.c) {
                        uu5Var8.i0(1361587290);
                        ayc.k(uu5Var8, ttf.t(pr9Var, 4.0f));
                        Object objT9 = uu5Var8.T();
                        if (objT9 == jy1Var) {
                            objT9 = new wnc(e4aVar4, (byte) 18);
                            uu5Var8.t0(objT9);
                        }
                        ick.g((et5) objT9, null, false, null, null, null, dok.q0, uu5Var8, 1572870, 62);
                        z2 = false;
                        uu5Var8.r(false);
                    } else {
                        z2 = false;
                        uu5Var8.i0(1362191759);
                        uu5Var8.r(false);
                    }
                    uu5Var8.r(true);
                    uu5Var8.r(z2);
                }
                break;
            case 11:
                do7 do7Var = (do7) obj7;
                u6d u6dVar = (u6d) obj5;
                e4a e4aVar5 = (e4a) obj6;
                do2 do2Var = (do2) obj;
                cf4 cf4Var2 = (cf4) obj2;
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue16 = ((Integer) obj4).intValue();
                do2Var.getClass();
                int i3 = (iIntValue16 & 6) == 0 ? iIntValue16 | (uu5Var9.g(do2Var) ? 4 : 2) : iIntValue16;
                if ((iIntValue16 & 48) == 0) {
                    i3 |= uu5Var9.d(cf4Var2.q) ? 32 : 16;
                }
                int i4 = i3;
                if (uu5Var9.Y(i4 & 1, (i4 & 147) != 146)) {
                    et5 et5VarB = f8d.b(uu5Var9);
                    s1b s1bVarM2 = leg.M(0.0f, cf4Var2.q, 0.0f, 0.0f, 13);
                    boolean zG5 = uu5Var9.g(et5VarB) | uu5Var9.i(u6dVar);
                    Object objT10 = uu5Var9.T();
                    if (zG5 || objT10 == jy1Var) {
                        objT10 = new k93(et5VarB, u6dVar, ja3Var, b3);
                        uu5Var9.t0(objT10);
                    }
                    h9d h9dVarG0 = q7b.g0(do7Var, s1bVarM2, (wt5) objT10, uu5Var9, 12);
                    sr9 sr9VarF = ttf.f(do2Var.b(1.0f, pr9Var, true), 1.0f);
                    s1b s1bVarM3 = leg.M(16.0f, cf4Var2.q, 16.0f, 0.0f, 8);
                    boolean zG6 = uu5Var9.g(e4aVar5) | uu5Var9.g(h9dVarG0) | uu5Var9.i(u6dVar);
                    Object objT11 = uu5Var9.T();
                    if (zG6 || objT11 == jy1Var) {
                        objT11 = new qxb((Object) e4aVar5, (Object) h9dVarG0, (Object) u6dVar, (byte) 8);
                        uu5Var9.t0(objT11);
                    }
                    gk7.b(sr9VarF, do7Var, s1bVarM3, null, null, null, false, null, null, (gt5) objT11, uu5Var9, 0, 0, 1016);
                    boolean zI5 = uu5Var9.i(u6dVar);
                    Object objT12 = uu5Var9.T();
                    if (zI5 || objT12 == jy1Var) {
                        objT12 = new ogb(0, u6dVar, u6d.class, "reset", "reset()V", 0, (byte) 13);
                        uu5Var9.t0(objT12);
                    }
                    rpe.y((et5) ((fu5) objT12), hoe.R(leg.F0(ttf.f(pr9Var, 1.0f), 16.0f)), false, null, null, null, wpa.Q, uu5Var9, 805306368, 508);
                } else {
                    uu5Var9.b0();
                }
                break;
            case 12:
                do7 do7Var2 = (do7) obj7;
                i7d i7dVar = (i7d) obj5;
                e4a e4aVar6 = (e4a) obj6;
                do2 do2Var2 = (do2) obj;
                cf4 cf4Var3 = (cf4) obj2;
                uu5 uu5Var10 = (uu5) obj3;
                int iIntValue17 = ((Integer) obj4).intValue();
                do2Var2.getClass();
                int i5 = (iIntValue17 & 6) == 0 ? iIntValue17 | (uu5Var10.g(do2Var2) ? 4 : 2) : iIntValue17;
                if ((iIntValue17 & 48) == 0) {
                    i5 |= uu5Var10.d(cf4Var3.q) ? 32 : 16;
                }
                int i6 = i5;
                if (uu5Var10.Y(i6 & 1, (i6 & 147) != 146)) {
                    et5 et5VarB2 = f8d.b(uu5Var10);
                    s1b s1bVarM4 = leg.M(0.0f, cf4Var3.q, 0.0f, 0.0f, 13);
                    boolean zG7 = uu5Var10.g(et5VarB2) | uu5Var10.i(i7dVar);
                    Object objT13 = uu5Var10.T();
                    if (zG7 || objT13 == jy1Var) {
                        objT13 = new k93(et5VarB2, i7dVar, ja3Var, b2);
                        uu5Var10.t0(objT13);
                    }
                    h9d h9dVarG1 = q7b.g0(do7Var2, s1bVarM4, (wt5) objT13, uu5Var10, 12);
                    sr9 sr9VarF3 = ttf.f(do2Var2.b(1.0f, pr9Var, true), 1.0f);
                    s1b s1bVarM5 = leg.M(16.0f, cf4Var3.q, 16.0f, 0.0f, 8);
                    boolean zG8 = uu5Var10.g(e4aVar6) | uu5Var10.g(h9dVarG1) | uu5Var10.i(i7dVar);
                    Object objT14 = uu5Var10.T();
                    if (zG8 || objT14 == jy1Var) {
                        objT14 = new qxb((Object) e4aVar6, (Object) h9dVarG1, (Object) i7dVar, (byte) 9);
                        uu5Var10.t0(objT14);
                    }
                    gk7.b(sr9VarF3, do7Var2, s1bVarM5, null, null, null, false, null, null, (gt5) objT14, uu5Var10, 0, 0, 1016);
                    boolean zI6 = uu5Var10.i(i7dVar);
                    Object objT15 = uu5Var10.T();
                    if (zI6 || objT15 == jy1Var) {
                        objT15 = new ok5((Object) i7dVar, (byte) 26);
                        uu5Var10.t0(objT15);
                    }
                    rpe.y((et5) objT15, hoe.R(leg.F0(ttf.f(pr9Var, 1.0f), 16.0f)), false, null, null, null, lyb.C, uu5Var10, 805306368, 508);
                } else {
                    uu5Var10.b0();
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                do7 do7Var3 = (do7) obj7;
                e8d e8dVar = (e8d) obj5;
                e4a e4aVar7 = (e4a) obj6;
                do2 do2Var3 = (do2) obj;
                cf4 cf4Var4 = (cf4) obj2;
                uu5 uu5Var11 = (uu5) obj3;
                int iIntValue18 = ((Integer) obj4).intValue();
                do2Var3.getClass();
                int i7 = (iIntValue18 & 6) == 0 ? iIntValue18 | (uu5Var11.g(do2Var3) ? 4 : 2) : iIntValue18;
                if ((iIntValue18 & 48) == 0) {
                    i7 |= uu5Var11.d(cf4Var4.q) ? 32 : 16;
                }
                int i8 = i7;
                if (uu5Var11.Y(i8 & 1, (i8 & 147) != 146)) {
                    et5 et5VarB3 = f8d.b(uu5Var11);
                    s1b s1bVarM6 = leg.M(0.0f, cf4Var4.q, 0.0f, 0.0f, 13);
                    boolean zG9 = uu5Var11.g(et5VarB3) | uu5Var11.i(e8dVar);
                    Object objT16 = uu5Var11.T();
                    if (zG9 || objT16 == jy1Var) {
                        objT16 = new k93(et5VarB3, e8dVar, ja3Var, (byte) 7);
                        uu5Var11.t0(objT16);
                    }
                    h9d h9dVarG2 = q7b.g0(do7Var3, s1bVarM6, (wt5) objT16, uu5Var11, 12);
                    sr9 sr9VarF4 = ttf.f(do2Var3.b(1.0f, pr9Var, true), 1.0f);
                    s1b s1bVarM7 = leg.M(16.0f, cf4Var4.q, 16.0f, 0.0f, 8);
                    boolean zG10 = uu5Var11.g(e4aVar7) | uu5Var11.g(h9dVarG2) | uu5Var11.i(e8dVar);
                    Object objT17 = uu5Var11.T();
                    if (zG10 || objT17 == jy1Var) {
                        objT17 = new qxb((Object) e4aVar7, (Object) h9dVarG2, (Object) e8dVar, (byte) 10);
                        uu5Var11.t0(objT17);
                    }
                    gk7.b(sr9VarF4, do7Var3, s1bVarM7, null, null, null, false, null, null, (gt5) objT17, uu5Var11, 0, 0, 1016);
                    boolean zI7 = uu5Var11.i(e8dVar);
                    Object objT18 = uu5Var11.T();
                    if (zI7 || objT18 == jy1Var) {
                        objT18 = new ok5((Object) e8dVar, (byte) 27);
                        uu5Var11.t0(objT18);
                    }
                    rpe.y((et5) objT18, hoe.R(leg.F0(ttf.f(pr9Var, 1.0f), 16.0f)), false, null, null, null, dok.r0, uu5Var11, 805306368, 508);
                } else {
                    uu5Var11.b0();
                }
                break;
            default:
                ArrayList arrayList3 = (ArrayList) obj7;
                List list4 = (List) obj6;
                t8g t8gVar = (t8g) obj5;
                int iIntValue19 = ((Integer) obj2).intValue();
                uu5 uu5Var12 = (uu5) obj3;
                int iIntValue20 = ((Integer) obj4).intValue();
                ((rl7) obj).getClass();
                if ((iIntValue20 & 48) == 0) {
                    iIntValue20 |= uu5Var12.e(iIntValue19) ? 32 : 16;
                }
                if (uu5Var12.Y(iIntValue20 & 1, (iIntValue20 & 145) != 144)) {
                    o7g.u((yv1) arrayList3.get(iIntValue19), (int[]) list4.get(iIntValue19), t8gVar, iIntValue19 == 0 || ((yv1) arrayList3.get(iIntValue19)).b == 1, 0.0f, null, false, null, null, uu5Var12, 0, 496);
                } else {
                    uu5Var12.b0();
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ vb(byte b, e4a e4aVar, Object obj, Object obj2) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = e4aVar;
    }

    public /* synthetic */ vb(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
        this.v = obj3;
    }
}
