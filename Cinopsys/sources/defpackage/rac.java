package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class rac implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ lcc u;
    public final /* synthetic */ a6a v;
    public final /* synthetic */ ut5 w;
    public final /* synthetic */ gt5 x;

    public /* synthetic */ rac(List list, lcc lccVar, a6a a6aVar, ut5 ut5Var, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = lccVar;
        this.v = a6aVar;
        this.w = ut5Var;
        this.x = gt5Var;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean z;
        byte b = this.q;
        woi woiVar = woi.a;
        List list = this.t;
        lcc lccVar = this.u;
        a6a a6aVar = this.v;
        ut5 ut5Var = this.w;
        jy1 jy1Var = a13.a;
        gt5 gt5Var = this.x;
        switch (b) {
            case 0:
                qk7 qk7Var = (qk7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(qk7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    q0a q0aVar = (q0a) list.get(iIntValue);
                    uu5Var.i0(-1687034422);
                    boolean zContains = lccVar.U0.contains(q0aVar.a);
                    sr9 sr9VarA = et9.a(qk7Var, true);
                    List list2 = (List) lccVar.o1.get(q0aVar.b);
                    if (list2 == null) {
                        list2 = mp4.q;
                    }
                    List list3 = list2;
                    boolean zI = uu5Var.i(a6aVar) | uu5Var.g(q0aVar) | uu5Var.g(ut5Var);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new mac(a6aVar, q0aVar, ut5Var, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.g(q0aVar);
                    Object objT2 = uu5Var.T();
                    if (zG || objT2 == jy1Var) {
                        z = false;
                        objT2 = new nac(gt5Var, q0aVar, (byte) 0);
                        uu5Var.t0(objT2);
                    } else {
                        z = false;
                    }
                    f4c.e(q0aVar, et5Var, sr9VarA, (et5) objT2, zContains, false, null, list3, uu5Var, 0, 96);
                    uu5Var.r(z);
                }
                break;
            case 1:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(qk7Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    q0a q0aVar2 = (q0a) list.get(iIntValue3);
                    uu5Var2.i0(1863492026);
                    boolean zContains2 = lccVar.T0.contains(q0aVar2.a);
                    sr9 sr9VarA2 = et9.a(qk7Var2, true);
                    boolean zI2 = uu5Var2.i(a6aVar) | uu5Var2.g(q0aVar2) | uu5Var2.g(ut5Var);
                    Object objT3 = uu5Var2.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new mac(a6aVar, q0aVar2, ut5Var, (byte) 1);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var2 = (et5) objT3;
                    boolean zG2 = uu5Var2.g(gt5Var) | uu5Var2.g(q0aVar2);
                    Object objT4 = uu5Var2.T();
                    if (zG2 || objT4 == jy1Var) {
                        objT4 = new nac(gt5Var, q0aVar2, (byte) 1);
                        uu5Var2.t0(objT4);
                    }
                    f4c.e(q0aVar2, et5Var2, sr9VarA2, (et5) objT4, zContains2, false, null, null, uu5Var2, 0, 224);
                    uu5Var2.r(false);
                }
                break;
            case 2:
                rl7 rl7Var = (rl7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                int i3 = (iIntValue6 & 6) == 0 ? iIntValue6 | (uu5Var3.g(rl7Var) ? 4 : 2) : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i3 |= uu5Var3.e(iIntValue5) ? 32 : 16;
                }
                if (!uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    jk4 jk4Var = (jk4) list.get(iIntValue5);
                    uu5Var3.i0(630799644);
                    q0a q0aVar3 = new q0a(jk4Var.a, jk4Var.b, jk4Var.c, jk4Var.d, jk4Var.f, jk4Var.h, jk4Var.n, jk4Var.i, jk4Var.j, jk4Var.k, jk4Var.l, jk4Var.m, jk4Var.p, jk4Var.q);
                    String str = jk4Var.o;
                    wv0 wv0Var = lccVar.z0;
                    sr9 sr9VarB = et9.b(rl7Var, true);
                    boolean zI3 = uu5Var3.i(a6aVar) | uu5Var3.g(jk4Var) | uu5Var3.g(ut5Var);
                    Object objT5 = uu5Var3.T();
                    if (zI3 || objT5 == jy1Var) {
                        objT5 = new pac(a6aVar, jk4Var, ut5Var, (byte) 1);
                        uu5Var3.t0(objT5);
                    }
                    et5 et5Var3 = (et5) objT5;
                    boolean zG3 = uu5Var3.g(gt5Var) | uu5Var3.g(jk4Var);
                    Object objT6 = uu5Var3.T();
                    if (zG3 || objT6 == jy1Var) {
                        objT6 = new qac(gt5Var, jk4Var, (byte) 1);
                        uu5Var3.t0(objT6);
                    }
                    ck7.m(q0aVar3, et5Var3, sr9VarB, (et5) objT6, false, false, str, wv0Var, false, null, uu5Var3, 221184, 768);
                    uu5Var3.r(false);
                }
                break;
            default:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                int i4 = (iIntValue8 & 6) == 0 ? iIntValue8 | (uu5Var4.g(rl7Var2) ? 4 : 2) : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i4 |= uu5Var4.e(iIntValue7) ? 32 : 16;
                }
                if (!uu5Var4.Y(i4 & 1, (i4 & 147) != 146)) {
                    uu5Var4.b0();
                } else {
                    q0a q0aVar4 = (q0a) list.get(iIntValue7);
                    uu5Var4.i0(-1654050558);
                    boolean zContains3 = lccVar.T0.contains(q0aVar4.a);
                    wv0 wv0Var2 = lccVar.z0;
                    sr9 sr9VarB2 = et9.b(rl7Var2, true);
                    boolean zI4 = uu5Var4.i(a6aVar) | uu5Var4.g(q0aVar4) | uu5Var4.g(ut5Var);
                    Object objT7 = uu5Var4.T();
                    if (zI4 || objT7 == jy1Var) {
                        objT7 = new mac(a6aVar, q0aVar4, ut5Var, (byte) 2);
                        uu5Var4.t0(objT7);
                    }
                    et5 et5Var4 = (et5) objT7;
                    boolean zG4 = uu5Var4.g(gt5Var) | uu5Var4.g(q0aVar4);
                    Object objT8 = uu5Var4.T();
                    if (zG4 || objT8 == jy1Var) {
                        objT8 = new nac(gt5Var, q0aVar4, (byte) 2);
                        uu5Var4.t0(objT8);
                    }
                    ck7.m(q0aVar4, et5Var4, sr9VarB2, (et5) objT8, true, zContains3, null, wv0Var2, false, null, uu5Var4, 24576, 832);
                    uu5Var4.r(false);
                }
                break;
        }
        return woiVar;
    }
}
