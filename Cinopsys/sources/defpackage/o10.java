package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class o10 implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ o10(et5 et5Var, c30 c30Var, c3a c3aVar, boolean z, boolean z2, zm1 zm1Var, et5 et5Var2, c30 c30Var2, c3a c3aVar2) {
        this.v = et5Var;
        this.x = c30Var;
        this.z = c3aVar;
        this.t = z;
        this.u = z2;
        this.B = zm1Var;
        this.w = et5Var2;
        this.y = c30Var2;
        this.A = c3aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x010c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0112  */
    /* JADX WARN: Code duplicated, block: B:59:0x0136  */
    /* JADX WARN: Code duplicated, block: B:61:0x014d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0155  */
    /* JADX WARN: Code duplicated, block: B:65:0x0158  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:69:0x017b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0183  */
    /* JADX WARN: Code duplicated, block: B:73:0x018f  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:77:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:79:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e8  */
    /* JADX WARN: Instruction removed from duplicated block: B:59:0x0136, please report this as an issue */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        woi woiVar;
        boolean z;
        boolean z2;
        boolean z3;
        Integer numValueOf;
        String str;
        boolean z4;
        boolean z5;
        uu5 uu5Var;
        String str2;
        boolean z6;
        int i;
        byte b = this.q;
        woi woiVar2 = woi.a;
        pr9 pr9Var = pr9.q;
        Object obj4 = this.B;
        Object obj5 = this.A;
        Object obj6 = this.z;
        Object obj7 = this.y;
        boolean z7 = this.u;
        Object obj8 = this.x;
        boolean z8 = this.t;
        Object obj9 = this.w;
        Object obj10 = this.v;
        switch (b) {
            case 0:
                et5 et5Var = (et5) obj10;
                c30 c30Var = (c30) obj8;
                c3a c3aVar = (c3a) obj6;
                zm1 zm1Var = (zm1) obj4;
                et5 et5Var2 = (et5) obj9;
                c30 c30Var2 = (c30) obj7;
                c3a c3aVar2 = (c3a) obj5;
                yhd yhdVar = (yhd) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                yhdVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var2.g(yhdVar) ? 4 : 2;
                }
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    String strD0 = ual.d0(R.string.watched, uu5Var2);
                    sr9 sr9VarB = yhdVar.b(m20.w(uu5Var2), pr9Var, true);
                    boolean zG = uu5Var2.g(c30Var);
                    Object objT = uu5Var2.T();
                    jy1 jy1Var = a13.a;
                    if (zG || objT == jy1Var) {
                        objT = new t10(c30Var, (byte) 1);
                        uu5Var2.t0(objT);
                    }
                    m20.k(et5Var, strD0, sr9VarB, null, true, false, (et5) objT, c3aVar, null, null, d77.g, uu5Var2, 12607488, 808);
                    if (z8) {
                        uu5Var2.i0(1847167766);
                        boolean z9 = !z7;
                        String strD1 = ual.d0(R.string.rewatch, uu5Var2);
                        boolean zH = uu5Var2.h(z7) | uu5Var2.i(zm1Var) | uu5Var2.g(et5Var2);
                        Object objT2 = uu5Var2.T();
                        if (zH || objT2 == jy1Var) {
                            objT2 = new w10(z7, zm1Var, et5Var2, (byte) 0);
                            uu5Var2.t0(objT2);
                        }
                        et5 et5Var3 = (et5) objT2;
                        boolean zI = uu5Var2.i(zm1Var) | uu5Var2.g(c30Var2);
                        Object objT3 = uu5Var2.T();
                        if (zI || objT3 == jy1Var) {
                            objT3 = new v10(zm1Var, c30Var2, (byte) 1);
                            uu5Var2.t0(objT3);
                        }
                        m20.m(yhdVar, strD1, et5Var3, null, null, 0.0f, null, false, z9, (et5) objT3, c3aVar2, null, ul8.N(1489944873, new x10((byte) 0, z7), uu5Var2), uu5Var2, iIntValue & 14, 390, 1148);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1848578948);
                        uu5Var2.r(false);
                    }
                } else {
                    uu5Var2.b0();
                }
                return woiVar2;
            default:
                String str3 = (String) obj10;
                String str4 = (String) obj9;
                byte b2 = ((jt6) obj8).h;
                String str5 = (String) obj7;
                t5h t5hVar = (t5h) obj6;
                t5h t5hVar2 = (t5h) obj5;
                c5h c5hVar = (c5h) obj4;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var3.g(ao1Var) ? 4 : 2;
                }
                if (!uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var3.b0();
                    return woiVar2;
                }
                int iH = g63.h(ao1Var.b);
                String strP = str3 != null ? lra.p("\u2068", str3, "\u2069") : null;
                String strR0 = ql2.R0(ze0.M0(new String[]{strP, str4}), " · ", null, null, null, 62);
                int i2 = iH - (z8 ? b2 + 9 : 0);
                if (!z7 && !xcg.X0(str5)) {
                    woiVar = woiVar2;
                    z = ht6.d(i2, c5hVar, t5hVar, lra.p("\u2068", str5, "\u2069")) ? false : true;
                    if (str4 != null || strP == null || ht6.d(iH, c5hVar, t5hVar2, strR0)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z && (!z7 || strP == null || ht6.d(iH, c5hVar, t5hVar2, strP))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z8 || !xcg.X0(str5)) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(b2);
                    }
                    str = strP;
                    z4 = z3;
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                    z5 = z2;
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, pr9Var);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(ci7.l0);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, bo2VarA);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                    if (xcg.X0(str5)) {
                        uu5Var = uu5Var3;
                        uu5Var.i0(-854233018);
                        uu5Var.r(false);
                    } else {
                        uu5Var3.i0(-854381012);
                        String str6 = "\u2068" + str5 + "\u2069";
                        Integer numValueOf2 = z8 ? Integer.valueOf(b2) : null;
                        if (z7) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        ht6.e(str6, t5hVar, numValueOf2, i, uu5Var3, 0, 0);
                        uu5Var = uu5Var3;
                        uu5Var.r(false);
                    }
                    if (z4) {
                        uu5Var.i0(-854185433);
                        if (z5) {
                            uu5Var.i0(-854153007);
                            if (strR0.length() > 0) {
                                uu5Var.i0(-166098976);
                                ht6.e(strR0, t5hVar2, numValueOf, 0, uu5Var, 0, 8);
                                z6 = false;
                            } else {
                                z6 = false;
                                uu5Var.i0(-854066362);
                            }
                            uu5Var.r(z6);
                            uu5Var.r(z6);
                        } else {
                            Integer num = numValueOf;
                            uu5Var.i0(-854029472);
                            if (str == null) {
                                str2 = "";
                            } else {
                                str2 = str;
                            }
                            uu5 uu5Var4 = uu5Var;
                            ht6.e(str2, t5hVar2, num, 0, uu5Var4, 0, 8);
                            ht6.e(str4, t5hVar2, null, 0, uu5Var4, 384, 8);
                            z6 = false;
                            uu5Var.r(false);
                        }
                        uu5Var.r(z6);
                    } else {
                        uu5Var.i0(-853848122);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    return woiVar;
                }
                woiVar = woiVar2;
                if (str4 != null) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                if (z) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (z8) {
                    numValueOf = null;
                } else {
                    numValueOf = null;
                }
                str = strP;
                z4 = z3;
                bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
                z5 = z2;
                int iHashCode2 = Long.hashCode(uu5Var3.U);
                scb scbVarM2 = uu5Var3.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var3, pr9Var);
                u03.d.getClass();
                uu5Var3.m0();
                if (uu5Var3.T) {
                    uu5Var3.l(ci7.l0);
                } else {
                    uu5Var3.w0();
                }
                tl8.P(akd.y, uu5Var3, bo2VarA2);
                tl8.P(akd.x, uu5Var3, scbVarM2);
                tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var3);
                tl8.P(akd.w, uu5Var3, sr9VarF1);
                if (xcg.X0(str5)) {
                    uu5Var3.i0(-854381012);
                    String str7 = "\u2068" + str5 + "\u2069";
                    Integer numValueOf3 = z8 ? Integer.valueOf(b2) : null;
                    if (z7) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    ht6.e(str7, t5hVar, numValueOf3, i, uu5Var3, 0, 0);
                    uu5Var = uu5Var3;
                    uu5Var.r(false);
                } else {
                    uu5Var = uu5Var3;
                    uu5Var.i0(-854233018);
                    uu5Var.r(false);
                }
                if (z4) {
                    uu5Var.i0(-854185433);
                    if (z5) {
                        uu5Var.i0(-854153007);
                        if (strR0.length() > 0) {
                            uu5Var.i0(-166098976);
                            ht6.e(strR0, t5hVar2, numValueOf, 0, uu5Var, 0, 8);
                            z6 = false;
                        } else {
                            z6 = false;
                            uu5Var.i0(-854066362);
                        }
                        uu5Var.r(z6);
                        uu5Var.r(z6);
                    } else {
                        Integer num2 = numValueOf;
                        uu5Var.i0(-854029472);
                        if (str == null) {
                            str2 = "";
                        } else {
                            str2 = str;
                        }
                        uu5 uu5Var5 = uu5Var;
                        ht6.e(str2, t5hVar2, num2, 0, uu5Var5, 0, 8);
                        ht6.e(str4, t5hVar2, null, 0, uu5Var5, 384, 8);
                        z6 = false;
                        uu5Var.r(false);
                    }
                    uu5Var.r(z6);
                } else {
                    uu5Var.i0(-853848122);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                return woiVar;
        }
    }

    public /* synthetic */ o10(String str, String str2, boolean z, jt6 jt6Var, boolean z2, String str3, t5h t5hVar, t5h t5hVar2, c5h c5hVar) {
        this.v = str;
        this.w = str2;
        this.t = z;
        this.x = jt6Var;
        this.u = z2;
        this.y = str3;
        this.z = t5hVar;
        this.A = t5hVar2;
        this.B = c5hVar;
    }
}
