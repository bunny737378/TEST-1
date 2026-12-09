package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class bbc implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ lcc u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ gt5 w;
    public final /* synthetic */ gt5 x;
    public final /* synthetic */ gt5 y;
    public final /* synthetic */ gt5 z;

    public /* synthetic */ bbc(List list, lcc lccVar, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, gt5 gt5Var4, gt5 gt5Var5, byte b) {
        this.q = b;
        this.t = list;
        this.u = lccVar;
        this.v = gt5Var;
        this.w = gt5Var2;
        this.x = gt5Var3;
        this.y = gt5Var4;
        this.z = gt5Var5;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        mp4 mp4Var = mp4.q;
        List list = this.t;
        jy1 jy1Var = a13.a;
        lcc lccVar = this.u;
        gt5 gt5Var = this.v;
        gt5 gt5Var2 = this.w;
        gt5 gt5Var3 = this.x;
        gt5 gt5Var4 = this.y;
        gt5 gt5Var5 = this.z;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? iIntValue2 | (uu5Var.g(qk7Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                int i2 = i;
                if (!uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    l1f l1fVar = (l1f) list.get(iIntValue);
                    uu5Var.i0(-1171653410);
                    deb debVar = lccVar.V0;
                    String str = l1fVar.a;
                    boolean zContains = debVar.contains(str);
                    List list2 = (List) lccVar.m1.get(l1fVar.b);
                    List list3 = list2 == null ? mp4Var : list2;
                    boolean zContains2 = lccVar.d0.contains(str);
                    boolean zContains3 = lccVar.f0.contains(str);
                    sr9 sr9VarA = et9.a(qk7Var, true);
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.g(l1fVar);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new tac(gt5Var, l1fVar, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean zG2 = uu5Var.g(gt5Var2) | uu5Var.g(l1fVar);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new tac(gt5Var2, l1fVar, (byte) 1);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var2 = (et5) objT2;
                    boolean zG3 = uu5Var.g(gt5Var3) | uu5Var.g(l1fVar);
                    Object objT3 = uu5Var.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new tac(gt5Var3, l1fVar, (byte) 2);
                        uu5Var.t0(objT3);
                    }
                    et5 et5Var3 = (et5) objT3;
                    boolean zG4 = uu5Var.g(gt5Var4) | uu5Var.g(l1fVar);
                    Object objT4 = uu5Var.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new tac(gt5Var4, l1fVar, (byte) 3);
                        uu5Var.t0(objT4);
                    }
                    et5 et5Var4 = (et5) objT4;
                    boolean zG5 = uu5Var.g(gt5Var5) | uu5Var.g(l1fVar);
                    Object objT5 = uu5Var.T();
                    if (zG5 || objT5 == jy1Var) {
                        objT5 = new tac(gt5Var5, l1fVar, (byte) 4);
                        uu5Var.t0(objT5);
                    }
                    f4c.f(l1fVar, et5Var, sr9VarA, et5Var2, zContains, true, et5Var3, et5Var4, (et5) objT5, zContains2, zContains3, list3, uu5Var, 196608);
                    uu5Var.r(false);
                }
                break;
            case 1:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i3 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(qk7Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                int i4 = i3;
                if (!uu5Var2.Y(i4 & 1, (i4 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    l1f l1fVar2 = (l1f) list.get(iIntValue3);
                    uu5Var2.i0(-187543766);
                    deb debVar2 = lccVar.V0;
                    String str2 = l1fVar2.a;
                    boolean zContains4 = debVar2.contains(str2);
                    boolean zContains5 = lccVar.b1.contains(str2);
                    List list4 = (List) lccVar.m1.get(l1fVar2.b);
                    List list5 = list4 == null ? mp4Var : list4;
                    boolean zContains6 = lccVar.d0.contains(str2);
                    boolean zContains7 = lccVar.f0.contains(str2);
                    sr9 sr9VarA2 = et9.a(qk7Var2, true);
                    boolean zG6 = uu5Var2.g(gt5Var) | uu5Var2.g(l1fVar2);
                    Object objT6 = uu5Var2.T();
                    if (zG6 || objT6 == jy1Var) {
                        objT6 = new tac(gt5Var, l1fVar2, (byte) 5);
                        uu5Var2.t0(objT6);
                    }
                    et5 et5Var5 = (et5) objT6;
                    boolean zG7 = uu5Var2.g(gt5Var2) | uu5Var2.g(l1fVar2);
                    Object objT7 = uu5Var2.T();
                    if (zG7 || objT7 == jy1Var) {
                        objT7 = new tac(gt5Var2, l1fVar2, (byte) 6);
                        uu5Var2.t0(objT7);
                    }
                    et5 et5Var6 = (et5) objT7;
                    boolean zG8 = uu5Var2.g(gt5Var3) | uu5Var2.g(l1fVar2);
                    Object objT8 = uu5Var2.T();
                    if (zG8 || objT8 == jy1Var) {
                        objT8 = new tac(gt5Var3, l1fVar2, (byte) 7);
                        uu5Var2.t0(objT8);
                    }
                    et5 et5Var7 = (et5) objT8;
                    boolean zG9 = uu5Var2.g(gt5Var4) | uu5Var2.g(l1fVar2);
                    Object objT9 = uu5Var2.T();
                    if (zG9 || objT9 == jy1Var) {
                        objT9 = new tac(gt5Var4, l1fVar2, (byte) 8);
                        uu5Var2.t0(objT9);
                    }
                    et5 et5Var8 = (et5) objT9;
                    boolean zG10 = uu5Var2.g(gt5Var5) | uu5Var2.g(l1fVar2);
                    Object objT10 = uu5Var2.T();
                    if (zG10 || objT10 == jy1Var) {
                        objT10 = new tac(gt5Var5, l1fVar2, (byte) 9);
                        uu5Var2.t0(objT10);
                    }
                    f4c.f(l1fVar2, et5Var5, sr9VarA2, et5Var6, zContains4, zContains5, et5Var7, et5Var8, (et5) objT10, zContains6, zContains7, list5, uu5Var2, 0);
                    uu5Var2.r(false);
                }
                break;
            case 2:
                rl7 rl7Var = (rl7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                int i5 = (iIntValue6 & 6) == 0 ? iIntValue6 | (uu5Var3.g(rl7Var) ? 4 : 2) : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i5 |= uu5Var3.e(iIntValue5) ? 32 : 16;
                }
                int i6 = i5;
                if (!uu5Var3.Y(i6 & 1, (i6 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    l1f l1fVar3 = (l1f) list.get(iIntValue5);
                    uu5Var3.i0(1834221833);
                    deb debVar3 = lccVar.d0;
                    String str3 = l1fVar3.a;
                    boolean zContains8 = debVar3.contains(str3);
                    boolean zContains9 = lccVar.f0.contains(str3);
                    boolean zContains10 = lccVar.V0.contains(str3);
                    boolean zContains11 = lccVar.b1.contains(str3);
                    List list6 = (List) lccVar.m1.get(l1fVar3.b);
                    List list7 = list6 == null ? mp4Var : list6;
                    sr9 sr9VarB = et9.b(rl7Var, true);
                    boolean zG11 = uu5Var3.g(gt5Var) | uu5Var3.g(l1fVar3);
                    Object objT11 = uu5Var3.T();
                    if (zG11 || objT11 == jy1Var) {
                        objT11 = new tac(gt5Var, l1fVar3, (byte) 10);
                        uu5Var3.t0(objT11);
                    }
                    et5 et5Var9 = (et5) objT11;
                    boolean zG12 = uu5Var3.g(gt5Var2) | uu5Var3.g(l1fVar3);
                    Object objT12 = uu5Var3.T();
                    if (zG12 || objT12 == jy1Var) {
                        objT12 = new tac(gt5Var2, l1fVar3, (byte) 11);
                        uu5Var3.t0(objT12);
                    }
                    et5 et5Var10 = (et5) objT12;
                    boolean zG13 = uu5Var3.g(gt5Var3) | uu5Var3.g(l1fVar3);
                    Object objT13 = uu5Var3.T();
                    if (zG13 || objT13 == jy1Var) {
                        objT13 = new tac(gt5Var3, l1fVar3, (byte) 12);
                        uu5Var3.t0(objT13);
                    }
                    et5 et5Var11 = (et5) objT13;
                    boolean zG14 = uu5Var3.g(gt5Var4) | uu5Var3.g(l1fVar3);
                    Object objT14 = uu5Var3.T();
                    if (zG14 || objT14 == jy1Var) {
                        objT14 = new tac(gt5Var4, l1fVar3, (byte) 13);
                        uu5Var3.t0(objT14);
                    }
                    et5 et5Var12 = (et5) objT14;
                    boolean zG15 = uu5Var3.g(gt5Var5) | uu5Var3.g(l1fVar3);
                    Object objT15 = uu5Var3.T();
                    if (zG15 || objT15 == jy1Var) {
                        objT15 = new tac(gt5Var5, l1fVar3, (byte) 14);
                        uu5Var3.t0(objT15);
                    }
                    c6e.K(l1fVar3, et5Var9, et5Var10, et5Var11, sr9VarB, et5Var12, (et5) objT15, zContains8, zContains9, zContains10, zContains11, list7, uu5Var3, 0, 0);
                    uu5Var3.r(false);
                }
                break;
            default:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                int i7 = (iIntValue8 & 6) == 0 ? iIntValue8 | (uu5Var4.g(rl7Var2) ? 4 : 2) : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i7 |= uu5Var4.e(iIntValue7) ? 32 : 16;
                }
                int i8 = i7;
                if (!uu5Var4.Y(i8 & 1, (i8 & 147) != 146)) {
                    uu5Var4.b0();
                } else {
                    l1f l1fVar4 = (l1f) list.get(iIntValue7);
                    uu5Var4.i0(-438285507);
                    deb debVar4 = lccVar.d0;
                    String str4 = l1fVar4.a;
                    boolean zContains12 = debVar4.contains(str4);
                    boolean zContains13 = lccVar.f0.contains(str4);
                    boolean zContains14 = lccVar.V0.contains(str4);
                    List list8 = (List) lccVar.m1.get(l1fVar4.b);
                    List list9 = list8 == null ? mp4Var : list8;
                    sr9 sr9VarB2 = et9.b(rl7Var2, true);
                    boolean zG16 = uu5Var4.g(gt5Var) | uu5Var4.g(l1fVar4);
                    Object objT16 = uu5Var4.T();
                    if (zG16 || objT16 == jy1Var) {
                        objT16 = new tac(gt5Var, l1fVar4, (byte) 15);
                        uu5Var4.t0(objT16);
                    }
                    et5 et5Var13 = (et5) objT16;
                    boolean zG17 = uu5Var4.g(gt5Var2) | uu5Var4.g(l1fVar4);
                    Object objT17 = uu5Var4.T();
                    if (zG17 || objT17 == jy1Var) {
                        objT17 = new tac(gt5Var2, l1fVar4, (byte) 16);
                        uu5Var4.t0(objT17);
                    }
                    et5 et5Var14 = (et5) objT17;
                    boolean zG18 = uu5Var4.g(gt5Var3) | uu5Var4.g(l1fVar4);
                    Object objT18 = uu5Var4.T();
                    if (zG18 || objT18 == jy1Var) {
                        objT18 = new tac(gt5Var3, l1fVar4, (byte) 17);
                        uu5Var4.t0(objT18);
                    }
                    et5 et5Var15 = (et5) objT18;
                    boolean zG19 = uu5Var4.g(gt5Var4) | uu5Var4.g(l1fVar4);
                    Object objT19 = uu5Var4.T();
                    if (zG19 || objT19 == jy1Var) {
                        objT19 = new tac(gt5Var4, l1fVar4, (byte) 18);
                        uu5Var4.t0(objT19);
                    }
                    et5 et5Var16 = (et5) objT19;
                    boolean zG20 = uu5Var4.g(gt5Var5) | uu5Var4.g(l1fVar4);
                    Object objT20 = uu5Var4.T();
                    if (zG20 || objT20 == jy1Var) {
                        objT20 = new tac(gt5Var5, l1fVar4, (byte) 19);
                        uu5Var4.t0(objT20);
                    }
                    c6e.K(l1fVar4, et5Var13, et5Var14, et5Var15, sr9VarB2, et5Var16, (et5) objT20, zContains12, zContains13, zContains14, true, list9, uu5Var4, 0, 6);
                    uu5Var4.r(false);
                }
                break;
        }
        return woiVar;
    }
}
