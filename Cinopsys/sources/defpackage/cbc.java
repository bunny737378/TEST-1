package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cbc implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ lcc u;
    public final /* synthetic */ gt5 v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ cbc(List list, lcc lccVar, gt5 gt5Var, gt5 gt5Var2, byte b) {
        this.q = b;
        this.t = list;
        this.u = lccVar;
        this.v = gt5Var;
        this.w = gt5Var2;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        List list = this.t;
        lcc lccVar = this.u;
        gt5 gt5Var = this.v;
        jy1 jy1Var = a13.a;
        gt5 gt5Var2 = this.w;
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
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    m0f m0fVar = (m0f) list.get(iIntValue);
                    uu5Var.i0(1555103665);
                    boolean zContains = lccVar.W0.contains(m0fVar.a);
                    List list2 = (List) lccVar.m1.get(m0fVar.b);
                    if (list2 == null) {
                        list2 = mp4.q;
                    }
                    List list3 = list2;
                    sr9 sr9VarA = et9.a(qk7Var, true);
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.g(m0fVar);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new uac(gt5Var, m0fVar, (byte) 0);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean zG2 = uu5Var.g(gt5Var2) | uu5Var.g(m0fVar);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new uac(gt5Var2, m0fVar, (byte) 1);
                        uu5Var.t0(objT2);
                    }
                    f4c.e(m0fVar, et5Var, sr9VarA, (et5) objT2, zContains, false, null, list3, uu5Var, 196608, 64);
                    uu5Var.r(false);
                }
                break;
            case 1:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(qk7Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    m0f m0fVar2 = (m0f) list.get(iIntValue3);
                    uu5Var2.i0(-1900329217);
                    boolean zContains2 = lccVar.X0.contains(m0fVar2.a);
                    sr9 sr9VarA2 = et9.a(qk7Var2, true);
                    boolean zG3 = uu5Var2.g(gt5Var) | uu5Var2.g(m0fVar2);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new uac(gt5Var, m0fVar2, (byte) 2);
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var2 = (et5) objT3;
                    boolean zG4 = uu5Var2.g(gt5Var2) | uu5Var2.g(m0fVar2);
                    Object objT4 = uu5Var2.T();
                    if (zG4 || objT4 == jy1Var) {
                        objT4 = new uac(gt5Var2, m0fVar2, (byte) 3);
                        uu5Var2.t0(objT4);
                    }
                    f4c.e(m0fVar2, et5Var2, sr9VarA2, (et5) objT4, zContains2, false, null, null, uu5Var2, 196608, 192);
                    uu5Var2.r(false);
                }
                break;
            default:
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
                    m0f m0fVar3 = (m0f) list.get(iIntValue5);
                    uu5Var3.i0(-1101726229);
                    boolean zContains3 = lccVar.X0.contains(m0fVar3.a);
                    wv0 wv0Var = lccVar.z0;
                    sr9 sr9VarB = et9.b(rl7Var, true);
                    boolean zG5 = uu5Var3.g(gt5Var) | uu5Var3.g(m0fVar3);
                    Object objT5 = uu5Var3.T();
                    if (zG5 || objT5 == jy1Var) {
                        objT5 = new uac(gt5Var, m0fVar3, (byte) 6);
                        uu5Var3.t0(objT5);
                    }
                    et5 et5Var3 = (et5) objT5;
                    boolean zG6 = uu5Var3.g(gt5Var2) | uu5Var3.g(m0fVar3);
                    Object objT6 = uu5Var3.T();
                    if (zG6 || objT6 == jy1Var) {
                        objT6 = new uac(gt5Var2, m0fVar3, (byte) 7);
                        uu5Var3.t0(objT6);
                    }
                    s6e.j(m0fVar3, et5Var3, sr9VarB, (et5) objT6, zContains3, null, wv0Var, false, null, uu5Var3, 0, 416);
                    uu5Var3.r(false);
                }
                break;
        }
        return woiVar;
    }
}
