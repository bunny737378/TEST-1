package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class y08 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ qt5 y;

    public y08(List list, gt5 gt5Var, a6a a6aVar, boolean z, ut5 ut5Var, ut5 ut5Var2) {
        this.q = (byte) 1;
        this.t = list;
        this.u = gt5Var;
        this.w = a6aVar;
        this.v = z;
        this.x = ut5Var;
        this.y = ut5Var2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        uu5 uu5Var;
        boolean z;
        int i2;
        et5 et5Var;
        int i3;
        uu5 uu5Var2;
        boolean z2;
        int i4;
        int i5;
        byte b = this.q;
        boolean z3 = this.v;
        jy1 jy1Var = a13.a;
        gt5 gt5Var = this.u;
        woi woiVar = woi.a;
        List list = this.t;
        Object obj5 = this.w;
        Object obj6 = this.x;
        qt5 qt5Var = this.y;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                gt5 gt5Var2 = (gt5) qt5Var;
                gt5 gt5Var3 = (gt5) obj6;
                d18 d18Var = (d18) obj5;
                if ((iIntValue2 & 6) == 0) {
                    i = (uu5Var3.g(qk7Var) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var3.e(iIntValue) ? 32 : 16;
                }
                if (uu5Var3.Y(i & 1, (i & 147) != 146)) {
                    pz7 pz7Var = (pz7) list.get(iIntValue);
                    uu5Var3.i0(-549913528);
                    if (z3) {
                        uu5Var3.i0(-549921217);
                        boolean z4 = d18Var.C;
                        boolean z5 = d18Var.J;
                        boolean zContains = d18Var.K.contains(wj7.H(pz7Var));
                        boolean zContains2 = d18Var.G.contains(wj7.H(pz7Var));
                        wv0 wv0Var = d18Var.Z;
                        boolean zG = uu5Var3.g(gt5Var) | uu5Var3.i(pz7Var);
                        Object objT = uu5Var3.T();
                        if (zG || objT == jy1Var) {
                            objT = new x08(gt5Var, pz7Var, (byte) 0);
                            uu5Var3.t0(objT);
                        }
                        et5 et5Var2 = (et5) objT;
                        boolean zG2 = uu5Var3.g(gt5Var3) | uu5Var3.i(pz7Var);
                        Object objT2 = uu5Var3.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new x08(gt5Var3, pz7Var, (byte) 1);
                            uu5Var3.t0(objT2);
                        }
                        et5 et5Var3 = (et5) objT2;
                        boolean zG3 = uu5Var3.g(gt5Var2) | uu5Var3.i(pz7Var);
                        Object objT3 = uu5Var3.T();
                        if (zG3 || objT3 == jy1Var) {
                            objT3 = new x08(gt5Var2, pz7Var, (byte) 2);
                            uu5Var3.t0(objT3);
                        }
                        a18.g(pz7Var, z4, z5, zContains, zContains2, wv0Var, et5Var2, et5Var3, (et5) objT3, et9.a(qk7Var, true), uu5Var3, 0);
                        uu5Var = uu5Var3;
                        z = false;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var3;
                        uu5Var.i0(-549251400);
                        boolean z6 = d18Var.C;
                        boolean z7 = d18Var.J;
                        boolean zContains3 = d18Var.K.contains(wj7.H(pz7Var));
                        boolean zContains4 = d18Var.G.contains(wj7.H(pz7Var));
                        boolean zG4 = uu5Var.g(gt5Var) | uu5Var.i(pz7Var);
                        Object objT4 = uu5Var.T();
                        if (zG4 || objT4 == jy1Var) {
                            objT4 = new x08(gt5Var, pz7Var, (byte) 3);
                            uu5Var.t0(objT4);
                        }
                        et5 et5Var4 = (et5) objT4;
                        boolean zG5 = uu5Var.g(gt5Var3) | uu5Var.i(pz7Var);
                        Object objT5 = uu5Var.T();
                        if (zG5 || objT5 == jy1Var) {
                            objT5 = new x08(gt5Var3, pz7Var, (byte) 4);
                            uu5Var.t0(objT5);
                        }
                        et5 et5Var5 = (et5) objT5;
                        boolean zG6 = uu5Var.g(gt5Var2) | uu5Var.i(pz7Var);
                        Object objT6 = uu5Var.T();
                        if (zG6 || objT6 == jy1Var) {
                            objT6 = new x08(gt5Var2, pz7Var, (byte) 5);
                            uu5Var.t0(objT6);
                        }
                        a18.d(pz7Var, z6, z7, zContains3, zContains4, et5Var4, et5Var5, (et5) objT6, et9.a(qk7Var, true), null, uu5Var, 0, 512);
                        z = false;
                        uu5Var.r(false);
                    }
                    uu5Var.r(z);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 1:
                rl7 rl7Var = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = (uu5Var4.g(rl7Var) ? 4 : 2) | iIntValue4;
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var4.e(iIntValue3) ? 32 : 16;
                }
                if (uu5Var4.Y(i2 & 1, (i2 & 147) != 146)) {
                    rvb rvbVar = (rvb) list.get(iIntValue3);
                    uu5Var4.i0(1674138884);
                    String str = rvbVar.b;
                    String str2 = rvbVar.d;
                    if (gt5Var == null) {
                        uu5Var4.i0(1675440386);
                        uu5Var4.r(false);
                        et5Var = null;
                    } else {
                        uu5Var4.i0(1675440387);
                        boolean zG7 = uu5Var4.g(gt5Var) | uu5Var4.g(rvbVar);
                        Object objT7 = uu5Var4.T();
                        if (zG7 || objT7 == jy1Var) {
                            objT7 = new zh(gt5Var, rvbVar, (byte) 25);
                            uu5Var4.t0(objT7);
                        }
                        et5Var = (et5) objT7;
                        uu5Var4.r(false);
                    }
                    et5 et5Var6 = et5Var;
                    sr9 sr9VarT = ttf.t(pr9.q, 100.0f);
                    String str3 = rvbVar.a;
                    boolean z8 = rvbVar.l;
                    boolean z9 = !z8;
                    wh9 wh9Var = z8 ? wh9.u : wh9.t;
                    Integer num = rvbVar.i;
                    boolean zI = uu5Var4.i((a6a) obj5) | uu5Var4.g(rvbVar) | uu5Var4.h(z3) | uu5Var4.g((ut5) obj6) | uu5Var4.g((ut5) qt5Var);
                    Object objT8 = uu5Var4.T();
                    if (zI || objT8 == jy1Var) {
                        objT8 = new ku2((a6a) obj5, rvbVar, this.v, (ut5) obj6, (ut5) qt5Var, (byte) 1);
                        uu5Var4.t0(objT8);
                    }
                    hd9.d(str, str2, (et5) objT8, sr9VarT, et5Var6, 0.0f, 0.0f, null, str3, z9, wh9Var, num, null, null, uu5Var4, 3072, 0, 200672);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 2:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = (uu5Var5.g(rl7Var2) ? 4 : 2) | iIntValue6;
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= uu5Var5.e(iIntValue5) ? 32 : 16;
                }
                if (uu5Var5.Y(i3 & 1, (i3 & 147) != 146)) {
                    t45 t45Var = (t45) list.get(iIntValue5);
                    uu5Var5.i0(-369432713);
                    if (t45Var instanceof s45) {
                        uu5Var5.i0(403727220);
                        lyb.e(((s45) t45Var).a, (ut5) obj5, (ut5) qt5Var, this.u, this.v, uu5Var5, 0);
                        uu5Var2 = uu5Var5;
                        z2 = false;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var5;
                        z2 = false;
                        if (!(t45Var instanceof r45)) {
                            throw q8k.g(403724812, uu5Var2, false);
                        }
                        uu5Var2.i0(403731494);
                        lyb.j(((r45) t45Var).a, (gt5) obj6, uu5Var2, 0);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(z2);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 3:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                ut5 ut5Var = (ut5) qt5Var;
                a6a a6aVar = (a6a) obj6;
                lcc lccVar = (lcc) obj5;
                if ((iIntValue8 & 6) == 0) {
                    i4 = (uu5Var6.g(rl7Var3) ? 4 : 2) | iIntValue8;
                } else {
                    i4 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i4 |= uu5Var6.e(iIntValue7) ? 32 : 16;
                }
                if (uu5Var6.Y(i4 & 1, (i4 & 147) != 146)) {
                    q0a q0aVar = (q0a) list.get(iIntValue7);
                    uu5Var6.i0(1538292387);
                    boolean zContains5 = lccVar.U0.contains(q0aVar.a);
                    wv0 wv0Var2 = lccVar.z0;
                    sr9 sr9VarB = et9.b(rl7Var3, true);
                    List list2 = (List) lccVar.o1.get(q0aVar.b);
                    if (list2 == null) {
                        list2 = mp4.q;
                    }
                    List list3 = list2;
                    boolean zI2 = uu5Var6.i(a6aVar) | uu5Var6.g(q0aVar) | uu5Var6.g(ut5Var);
                    Object objT9 = uu5Var6.T();
                    if (zI2 || objT9 == jy1Var) {
                        objT9 = new mac(a6aVar, q0aVar, ut5Var, (byte) 3);
                        uu5Var6.t0(objT9);
                    }
                    et5 et5Var7 = (et5) objT9;
                    boolean zG8 = uu5Var6.g(gt5Var) | uu5Var6.g(q0aVar);
                    Object objT10 = uu5Var6.T();
                    if (zG8 || objT10 == jy1Var) {
                        objT10 = new nac(gt5Var, q0aVar, (byte) 3);
                        uu5Var6.t0(objT10);
                    }
                    ck7.m(q0aVar, et5Var7, sr9VarB, (et5) objT10, false, zContains5, null, wv0Var2, this.v, list3, uu5Var6, 24576, 64);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            default:
                rl7 rl7Var4 = (rl7) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                ut5 ut5Var2 = (ut5) qt5Var;
                a6a a6aVar2 = (a6a) obj6;
                if ((iIntValue10 & 6) == 0) {
                    i5 = iIntValue10 | (uu5Var7.g(rl7Var4) ? 4 : 2);
                } else {
                    i5 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i5 |= uu5Var7.e(iIntValue9) ? 32 : 16;
                }
                if (uu5Var7.Y(i5 & 1, (i5 & 147) != 146)) {
                    cw1 cw1Var = (cw1) ((mx6) list).get(iIntValue9);
                    uu5Var7.i0(-2085250866);
                    q0a q0aVar2 = new q0a(cw1Var.a, cw1Var.b, cw1Var.c, cw1Var.d, cw1Var.f, cw1Var.h, cw1Var.i, cw1Var.k, cw1Var.l, cw1Var.m, cw1Var.n, cw1Var.o, cw1Var.p, true);
                    wv0 wv0Var3 = ((lcc) obj5).z0;
                    sr9 sr9VarB2 = et9.b(rl7Var4, true);
                    boolean zI3 = uu5Var7.i(a6aVar2) | uu5Var7.g(cw1Var) | uu5Var7.g(ut5Var2);
                    Object objT11 = uu5Var7.T();
                    if (zI3 || objT11 == jy1Var) {
                        objT11 = new q94(a6aVar2, cw1Var, ut5Var2, (byte) 3);
                        uu5Var7.t0(objT11);
                    }
                    et5 et5Var8 = (et5) objT11;
                    boolean zG9 = uu5Var7.g(gt5Var) | uu5Var7.g(cw1Var);
                    Object objT12 = uu5Var7.T();
                    if (zG9 || objT12 == jy1Var) {
                        objT12 = new oac(gt5Var, cw1Var, (byte) 1);
                        uu5Var7.t0(objT12);
                    }
                    ck7.m(q0aVar2, et5Var8, sr9VarB2, (et5) objT12, false, false, null, wv0Var3, this.v, null, uu5Var7, 221184, 576);
                    uu5Var7.r(false);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
        }
    }

    public y08(List list, ut5 ut5Var, ut5 ut5Var2, gt5 gt5Var, boolean z, gt5 gt5Var2) {
        this.q = (byte) 2;
        this.t = list;
        this.w = ut5Var;
        this.y = ut5Var2;
        this.u = gt5Var;
        this.v = z;
        this.x = gt5Var2;
    }

    public /* synthetic */ y08(List list, lcc lccVar, a6a a6aVar, ut5 ut5Var, gt5 gt5Var, boolean z, byte b) {
        this.q = b;
        this.t = list;
        this.w = lccVar;
        this.x = a6aVar;
        this.y = ut5Var;
        this.u = gt5Var;
        this.v = z;
    }

    public y08(List list, boolean z, d18 d18Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3) {
        this.q = (byte) 0;
        this.t = list;
        this.v = z;
        this.w = d18Var;
        this.u = gt5Var;
        this.x = gt5Var2;
        this.y = gt5Var3;
    }
}
