package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s34 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ecb t;
    public final /* synthetic */ q8g u;

    public /* synthetic */ s34(q8g q8gVar, ecb ecbVar) {
        this.q = (byte) 7;
        this.u = q8gVar;
        this.t = ecbVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.q;
        jy1 jy1Var = a13.a;
        ecb ecbVar = this.t;
        woi woiVar = woi.a;
        final q8g q8gVar = this.u;
        boolean z = false;
        final byte b2 = 1;
        switch (b) {
            case 0:
                ((Boolean) obj2).getClass();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 129) != 128)) {
                    uu5Var.b0();
                } else {
                    d8g.h(this.t, q8gVar.a(), q8gVar.a.h, q8gVar.e, null, uu5Var, 0);
                }
                break;
            case 1:
                ((Boolean) obj2).getClass();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 129) != 128)) {
                    uu5Var2.b0();
                } else {
                    h3j h3jVar = ecbVar.a;
                    o7g.H(h3jVar.b, h3jVar.c, q8gVar.d, null, uu5Var2, 0);
                }
                break;
            case 2:
                ((Boolean) obj2).getClass();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 129) != 128)) {
                    uu5Var3.b0();
                } else {
                    eh ehVar = ecbVar.C;
                    kg7 kg7Var = ehVar != null ? ehVar.j : null;
                    if (kg7Var != null) {
                        uu5Var3.i0(1790004629);
                        d8g.b(kg7Var, q8gVar.d, q8gVar.e, null, uu5Var3, 0);
                        uu5Var3.r(false);
                    } else {
                        uu5Var3.i0(1790004628);
                        uu5Var3.r(false);
                    }
                }
                break;
            case 3:
                et5 et5Var = (et5) obj;
                ((Boolean) obj2).getClass();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                et5Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var4.i(et5Var) ? 4 : 2;
                }
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 131) != 130)) {
                    uu5Var4.b0();
                } else {
                    eh ehVar2 = ecbVar.C;
                    if (ehVar2 != null) {
                        uu5Var4.i0(1971745690);
                        y9h y9hVarA = q8gVar.a();
                        boolean zI = uu5Var4.i(q8gVar);
                        Object objT = uu5Var4.T();
                        if (zI || objT == jy1Var) {
                            objT = new p34(q8gVar, b2);
                            uu5Var4.t0(objT);
                        }
                        h6e.U(ehVar2, y9hVarA, (gt5) objT, q8gVar.d, q8gVar.e, et5Var, null, uu5Var4, (iIntValue4 << 15) & 458752);
                        uu5Var4.r(false);
                    } else {
                        uu5Var4.i0(1971745689);
                        uu5Var4.r(false);
                    }
                }
                break;
            case 4:
                ((Boolean) obj2).getClass();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue5 = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 129) != 128)) {
                    uu5Var5.b0();
                } else {
                    mx6 mx6Var = ecbVar.g;
                    mx6 mx6Var2 = ecbVar.h;
                    h3j h3jVar2 = ecbVar.a;
                    s6e.f(mx6Var, mx6Var2, h3jVar2.c > h3jVar2.b, q8gVar.d, q8gVar.f, null, uu5Var5, 0);
                }
                break;
            case 5:
                ((Boolean) obj2).getClass();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue6 = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 129) != 128)) {
                    uu5Var6.b0();
                } else {
                    mx6 mx6Var3 = ecbVar.i;
                    mx6 mx6Var4 = ecbVar.j;
                    t8g t8gVar = q8gVar.d;
                    l8g l8gVar = q8gVar.f;
                    boolean zI2 = uu5Var6.i(q8gVar);
                    Object objT2 = uu5Var6.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new et5() { // from class: w34
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b3 = b2;
                                woi woiVar2 = woi.a;
                                q8g q8gVar2 = q8gVar;
                                switch (b3) {
                                    case 0:
                                        q8gVar2.g.j(k34.a);
                                        break;
                                    default:
                                        q8gVar2.g.j(j34.a);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var6.t0(objT2);
                    }
                    s6e.d(mx6Var3, mx6Var4, t8gVar, l8gVar, (et5) objT2, null, uu5Var6, 0);
                }
                break;
            case 6:
                ((Boolean) obj2).getClass();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue7 = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 129) != 128)) {
                    uu5Var7.b0();
                } else {
                    dt5 dt5Var = ecbVar.z;
                    h3j h3jVar3 = ecbVar.a;
                    y9h y9hVarA2 = q8gVar.a();
                    t8g t8gVar2 = q8gVar.d;
                    k9g k9gVar = q8gVar.e;
                    boolean zI3 = uu5Var7.i(q8gVar);
                    Object objT3 = uu5Var7.T();
                    if (zI3 || objT3 == jy1Var) {
                        final byte b3 = z ? (byte) 1 : (byte) 0;
                        objT3 = new et5() { // from class: w34
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b4 = b3;
                                woi woiVar2 = woi.a;
                                q8g q8gVar2 = q8gVar;
                                switch (b4) {
                                    case 0:
                                        q8gVar2.g.j(k34.a);
                                        break;
                                    default:
                                        q8gVar2.g.j(j34.a);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var7.t0(objT3);
                    }
                    s6e.b(dt5Var, h3jVar3, y9hVarA2, t8gVar2, k9gVar, (et5) objT3, null, uu5Var7, 0);
                }
                break;
            case 7:
                et5 et5Var2 = (et5) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue8 = ((Integer) obj4).intValue();
                et5Var2.getClass();
                int i = (iIntValue8 & 6) == 0 ? (uu5Var8.i(et5Var2) ? 4 : 2) | iIntValue8 : iIntValue8;
                if ((iIntValue8 & 48) == 0) {
                    i |= uu5Var8.h(zBooleanValue) ? 32 : 16;
                }
                if (!uu5Var8.Y(i & 1, (i & 147) != 146)) {
                    uu5Var8.b0();
                } else {
                    gt5 gt5Var = q8gVar.g;
                    zd9 zd9Var = q8gVar.a.h;
                    e4a e4aVarN = tl8.N(gt5Var, uu5Var8);
                    Object objT4 = uu5Var8.T();
                    if (objT4 == jy1Var) {
                        objT4 = new vj3(e4aVarN, (byte) 5);
                        uu5Var8.t0(objT4);
                    }
                    gt5 gt5Var2 = (gt5) objT4;
                    y9h y9hVarA3 = q8gVar.a();
                    ea8 ea8Var = q8gVar.i;
                    t8g t8gVar3 = q8gVar.d;
                    k9g k9gVar2 = q8gVar.e;
                    y9h y9hVarA4 = q8gVar.a();
                    ecb ecbVar2 = this.t;
                    int i2 = i << 18;
                    h6e.Y(ecbVar2, y9hVarA3, ea8Var, gt5Var2, t8gVar3, k9gVar2, et5Var2, zBooleanValue, c6e.Z(ecbVar2, y9hVarA4, zd9Var), q8gVar.h, null, zd9Var, uu5Var8, (3670016 & i2) | 3072 | (i2 & 29360128));
                }
                break;
            case 8:
                ((Boolean) obj2).getClass();
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue9 = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 129) != 128)) {
                    uu5Var9.b0();
                } else {
                    z6e.l(ecbVar.s, ecbVar.t, q8gVar.d, null, uu5Var9, 0);
                }
                break;
            case 9:
                ((Boolean) obj2).getClass();
                uu5 uu5Var10 = (uu5) obj3;
                int iIntValue10 = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 129) != 128)) {
                    uu5Var10.b0();
                } else {
                    h6e.i(this.t, q8gVar.a(), q8gVar.d, q8gVar.e, q8gVar.f, null, uu5Var10, 0);
                }
                break;
            case 10:
                ((Boolean) obj2).getClass();
                uu5 uu5Var11 = (uu5) obj3;
                int iIntValue11 = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 129) != 128)) {
                    uu5Var11.b0();
                } else {
                    o7g.s(q8gVar.a.h == zd9.t ? ecbVar.I : ecbVar.J, q8gVar.d, null, uu5Var11, 0);
                }
                break;
            default:
                ((Boolean) obj2).getClass();
                uu5 uu5Var12 = (uu5) obj3;
                int iIntValue12 = ((Integer) obj4).intValue();
                ((et5) obj).getClass();
                if (!uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 129) != 128)) {
                    uu5Var12.b0();
                } else {
                    o7g.t(ecbVar.K, q8gVar.f, null, uu5Var12, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ s34(ecb ecbVar, q8g q8gVar, byte b) {
        this.q = b;
        this.t = ecbVar;
        this.u = q8gVar;
    }
}
