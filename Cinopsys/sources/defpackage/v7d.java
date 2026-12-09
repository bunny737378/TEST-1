package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class v7d implements wt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ e4a w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public v7d(mx6 mx6Var, a6a a6aVar, ut5 ut5Var, ut5 ut5Var2, vt5 vt5Var, wt5 wt5Var, msc mscVar, e4a e4aVar) {
        this.q = (byte) 3;
        this.t = mx6Var;
        this.u = a6aVar;
        this.v = ut5Var;
        this.x = ut5Var2;
        this.y = vt5Var;
        this.z = wt5Var;
        this.A = mscVar;
        this.w = e4aVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        woi woiVar = woi.a;
        List list = this.t;
        Object obj5 = this.A;
        Object obj6 = this.z;
        Object obj7 = this.y;
        Object obj8 = this.x;
        Object obj9 = this.v;
        Object obj10 = this.u;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? iIntValue2 | (uu5Var.g(rl7Var) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                int i2 = i;
                if (!uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    a1a a1aVar = (a1a) list.get(iIntValue);
                    uu5Var.i0(2017079657);
                    q7b.q(rl7Var, (h9d) obj10, bjb.p("movie_", a1aVar.name()), null, false, null, ul8.N(2040294249, new t7d(a1aVar, iIntValue, (b8d) obj9, this.w, (kcc) obj8, (hc3) obj7, (String) obj6, (cyf) obj5, (byte) 2), uu5Var), uu5Var, (i2 & 14) | 1572864);
                    uu5Var.r(false);
                }
                break;
            case 1:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i3 = (iIntValue4 & 6) == 0 ? iIntValue4 | (uu5Var2.g(rl7Var2) ? 4 : 2) : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i3 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                int i4 = i3;
                if (!uu5Var2.Y(i4 & 1, (i4 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    i1f i1fVar = (i1f) list.get(iIntValue3);
                    uu5Var2.i0(118998837);
                    q7b.q(rl7Var2, (h9d) obj10, bjb.p("show_", i1fVar.name()), null, false, null, ul8.N(-1036772691, new t7d(i1fVar, iIntValue3, (b8d) obj9, this.w, (kcc) obj8, (hc3) obj7, (String) obj6, (cyf) obj5, (byte) 0), uu5Var2), uu5Var2, (i4 & 14) | 1572864);
                    uu5Var2.r(false);
                }
                break;
            case 2:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                int i5 = (iIntValue6 & 6) == 0 ? iIntValue6 | (uu5Var3.g(rl7Var3) ? 4 : 2) : iIntValue6;
                if ((iIntValue6 & 48) == 0) {
                    i5 |= uu5Var3.e(iIntValue5) ? 32 : 16;
                }
                int i6 = i5;
                if (!uu5Var3.Y(i6 & 1, (i6 & 147) != 146)) {
                    uu5Var3.b0();
                } else {
                    i1f i1fVar2 = (i1f) list.get(iIntValue5);
                    uu5Var3.i0(-685416366);
                    q7b.q(rl7Var3, (h9d) obj10, bjb.p("anime_", i1fVar2.name()), null, false, null, ul8.N(-1018345938, new t7d(i1fVar2, iIntValue5, (b8d) obj9, this.w, (kcc) obj8, (hc3) obj7, (String) obj6, (cyf) obj5, (byte) 1), uu5Var3), uu5Var3, (i6 & 14) | 1572864);
                    uu5Var3.r(false);
                }
                break;
            default:
                rl7 rl7Var4 = (rl7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                msc mscVar = (msc) obj5;
                int i7 = (iIntValue8 & 6) == 0 ? iIntValue8 | (uu5Var4.g(rl7Var4) ? 4 : 2) : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i7 |= uu5Var4.e(iIntValue7) ? 32 : 16;
                }
                int i8 = i7;
                if (!uu5Var4.Y(i8 & 1, (i8 & 147) != 146)) {
                    uu5Var4.b0();
                } else {
                    src srcVar = (src) ((mx6) list).get(iIntValue7);
                    uu5Var4.i0(824549617);
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarA = rl7Var4.a(pr9Var, ayc.e0(0.0f, 400.0f, null, 5), ayc.e0(0.0f, 400.0f, new r47(4294967297L), 1), ayc.e0(0.0f, 400.0f, null, 5));
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarA);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(ci7.l0);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, bo2VarA);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    e4a e4aVar = this.w;
                    boolean z = ((csc) e4aVar.getValue()).a;
                    boolean zG = uu5Var4.g(srcVar) | uu5Var4.i((a6a) obj10) | uu5Var4.g((ut5) obj9) | uu5Var4.g((ut5) obj8) | uu5Var4.g((vt5) obj7) | uu5Var4.g((wt5) obj6);
                    Object objT = uu5Var4.T();
                    jy1 jy1Var = a13.a;
                    if (zG || objT == jy1Var) {
                        objT = new y65(srcVar, (a6a) obj10, (ut5) obj9, (ut5) obj8, (vt5) obj7, (wt5) obj6, (byte) 1);
                        uu5Var4.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean zI = uu5Var4.i(mscVar) | uu5Var4.g(srcVar);
                    Object objT2 = uu5Var4.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new asc(mscVar, srcVar, (byte) 0);
                        uu5Var4.t0(objT2);
                    }
                    et5 et5Var2 = (et5) objT2;
                    wv0 wv0Var = ((csc) e4aVar.getValue()).s;
                    boolean zI2 = uu5Var4.i(mscVar) | uu5Var4.g(srcVar);
                    Object objT3 = uu5Var4.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new asc(mscVar, srcVar, (byte) 1);
                        uu5Var4.t0(objT3);
                    }
                    q7b.l(srcVar, z, et5Var, et5Var2, wv0Var, (et5) objT3, null, uu5Var4, 0);
                    jz1.l(leg.H0(pr9Var, 16.0f, 0.0f, 2), 0.0f, wl2.c(0.3f, ((pl8) uu5Var4.k(sl8.a)).a.B), uu5Var4, 6, 2);
                    uu5Var4.r(true);
                    uu5Var4.r(false);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ v7d(List list, h9d h9dVar, b8d b8dVar, e4a e4aVar, kcc kccVar, hc3 hc3Var, String str, cyf cyfVar, byte b) {
        this.q = b;
        this.t = list;
        this.u = h9dVar;
        this.v = b8dVar;
        this.w = e4aVar;
        this.x = kccVar;
        this.y = hc3Var;
        this.z = str;
        this.A = cyfVar;
    }
}
