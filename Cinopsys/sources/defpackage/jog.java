package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jog implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ zsg u;
    public final /* synthetic */ wv0 v;

    public /* synthetic */ jog(rg5 rg5Var, zsg zsgVar, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = zsgVar;
        this.v = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:144:0x0237  */
    /* JADX WARN: Code duplicated, block: B:159:0x0270  */
    /* JADX WARN: Code duplicated, block: B:174:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:204:0x031e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:84:0x014e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0189  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        hog hogVar;
        kog kogVar;
        sog sogVar;
        uog uogVar;
        yog yogVar;
        gpg gpgVar;
        opg opgVar;
        qpg qpgVar;
        spg spgVar;
        upg upgVar;
        ypg ypgVar;
        cqg cqgVar;
        eqg eqgVar;
        wsg wsgVar;
        byte b = this.q;
        byte b2 = 6;
        woi woiVar = woi.a;
        wv0 wv0Var = this.v;
        zsg zsgVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof hog) {
                    hogVar = (hog) ja3Var;
                    int i = hogVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        hogVar.w = i - Integer.MIN_VALUE;
                    } else {
                        hogVar = new hog(this, ja3Var);
                    }
                } else {
                    hogVar = new hog(this, ja3Var);
                }
                Object obj = hogVar.v;
                int i2 = hogVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    yf7 yf7Var = new yf7(sg5Var, zsgVar, wv0Var, (byte) 2);
                    hogVar.w = 1;
                    return rg5Var.a(yf7Var, hogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof kog) {
                    kogVar = (kog) ja3Var;
                    int i3 = kogVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        kogVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        kogVar = new kog(this, ja3Var);
                    }
                } else {
                    kogVar = new kog(this, ja3Var);
                }
                Object obj2 = kogVar.v;
                int i4 = kogVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    yf7 yf7Var2 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 3);
                    kogVar.w = 1;
                    return rg5Var.a(yf7Var2, kogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof sog) {
                    sogVar = (sog) ja3Var;
                    int i5 = sogVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        sogVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        sogVar = new sog(this, ja3Var);
                    }
                } else {
                    sogVar = new sog(this, ja3Var);
                }
                Object obj3 = sogVar.v;
                int i6 = sogVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    yf7 yf7Var3 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 4);
                    sogVar.w = 1;
                    return rg5Var.a(yf7Var3, sogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof uog) {
                    uogVar = (uog) ja3Var;
                    int i7 = uogVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        uogVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        uogVar = new uog(this, ja3Var);
                    }
                } else {
                    uogVar = new uog(this, ja3Var);
                }
                Object obj4 = uogVar.v;
                int i8 = uogVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    yf7 yf7Var4 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 5);
                    uogVar.w = 1;
                    return rg5Var.a(yf7Var4, uogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof yog) {
                    yogVar = (yog) ja3Var;
                    int i9 = yogVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        yogVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        yogVar = new yog(this, ja3Var);
                    }
                } else {
                    yogVar = new yog(this, ja3Var);
                }
                Object obj5 = yogVar.v;
                int i10 = yogVar.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    yf7 yf7Var5 = new yf7(sg5Var, zsgVar, wv0Var, b2);
                    yogVar.w = 1;
                    return rg5Var.a(yf7Var5, yogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof gpg) {
                    gpgVar = (gpg) ja3Var;
                    int i11 = gpgVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        gpgVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        gpgVar = new gpg(this, ja3Var);
                    }
                } else {
                    gpgVar = new gpg(this, ja3Var);
                }
                Object obj6 = gpgVar.v;
                int i12 = gpgVar.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    yf7 yf7Var6 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 7);
                    gpgVar.w = 1;
                    return rg5Var.a(yf7Var6, gpgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof opg) {
                    opgVar = (opg) ja3Var;
                    int i13 = opgVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        opgVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        opgVar = new opg(this, ja3Var);
                    }
                } else {
                    opgVar = new opg(this, ja3Var);
                }
                Object obj7 = opgVar.v;
                int i14 = opgVar.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    yf7 yf7Var7 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 8);
                    opgVar.w = 1;
                    return rg5Var.a(yf7Var7, opgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (ja3Var instanceof qpg) {
                    qpgVar = (qpg) ja3Var;
                    int i15 = qpgVar.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        qpgVar.w = i15 - Integer.MIN_VALUE;
                    } else {
                        qpgVar = new qpg(this, ja3Var);
                    }
                } else {
                    qpgVar = new qpg(this, ja3Var);
                }
                Object obj8 = qpgVar.v;
                int i16 = qpgVar.w;
                if (i16 == 0) {
                    d26.N(obj8);
                    f83 f83Var = new f83(sg5Var, zsgVar, wv0Var, b2);
                    qpgVar.w = 1;
                    return rg5Var.a(f83Var, qpgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i16 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (ja3Var instanceof spg) {
                    spgVar = (spg) ja3Var;
                    int i17 = spgVar.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        spgVar.w = i17 - Integer.MIN_VALUE;
                    } else {
                        spgVar = new spg(this, ja3Var);
                    }
                } else {
                    spgVar = new spg(this, ja3Var);
                }
                Object obj9 = spgVar.v;
                int i18 = spgVar.w;
                if (i18 == 0) {
                    d26.N(obj9);
                    yf7 yf7Var8 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 9);
                    spgVar.w = 1;
                    return rg5Var.a(yf7Var8, spgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj9);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (ja3Var instanceof upg) {
                    upgVar = (upg) ja3Var;
                    int i19 = upgVar.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        upgVar.w = i19 - Integer.MIN_VALUE;
                    } else {
                        upgVar = new upg(this, ja3Var);
                    }
                } else {
                    upgVar = new upg(this, ja3Var);
                }
                Object obj10 = upgVar.v;
                int i20 = upgVar.w;
                if (i20 == 0) {
                    d26.N(obj10);
                    yf7 yf7Var9 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 10);
                    upgVar.w = 1;
                    return rg5Var.a(yf7Var9, upgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i20 == 1) {
                    d26.N(obj10);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (ja3Var instanceof ypg) {
                    ypgVar = (ypg) ja3Var;
                    int i21 = ypgVar.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        ypgVar.w = i21 - Integer.MIN_VALUE;
                    } else {
                        ypgVar = new ypg(this, ja3Var);
                    }
                } else {
                    ypgVar = new ypg(this, ja3Var);
                }
                Object obj11 = ypgVar.v;
                int i22 = ypgVar.w;
                if (i22 == 0) {
                    d26.N(obj11);
                    yf7 yf7Var10 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 11);
                    ypgVar.w = 1;
                    return rg5Var.a(yf7Var10, ypgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i22 == 1) {
                    d26.N(obj11);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (ja3Var instanceof cqg) {
                    cqgVar = (cqg) ja3Var;
                    int i23 = cqgVar.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        cqgVar.w = i23 - Integer.MIN_VALUE;
                    } else {
                        cqgVar = new cqg(this, ja3Var);
                    }
                } else {
                    cqgVar = new cqg(this, ja3Var);
                }
                Object obj12 = cqgVar.v;
                int i24 = cqgVar.w;
                if (i24 == 0) {
                    d26.N(obj12);
                    yf7 yf7Var11 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 12);
                    cqgVar.w = 1;
                    return rg5Var.a(yf7Var11, cqgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i24 == 1) {
                    d26.N(obj12);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (ja3Var instanceof eqg) {
                    eqgVar = (eqg) ja3Var;
                    int i25 = eqgVar.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        eqgVar.w = i25 - Integer.MIN_VALUE;
                    } else {
                        eqgVar = new eqg(this, ja3Var);
                    }
                } else {
                    eqgVar = new eqg(this, ja3Var);
                }
                Object obj13 = eqgVar.v;
                int i26 = eqgVar.w;
                if (i26 == 0) {
                    d26.N(obj13);
                    yf7 yf7Var12 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 13);
                    eqgVar.w = 1;
                    return rg5Var.a(yf7Var12, eqgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i26 == 1) {
                    d26.N(obj13);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof wsg) {
                    wsgVar = (wsg) ja3Var;
                    int i27 = wsgVar.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        wsgVar.w = i27 - Integer.MIN_VALUE;
                    } else {
                        wsgVar = new wsg(this, ja3Var);
                    }
                } else {
                    wsgVar = new wsg(this, ja3Var);
                }
                Object obj14 = wsgVar.v;
                int i28 = wsgVar.w;
                if (i28 == 0) {
                    d26.N(obj14);
                    yf7 yf7Var13 = new yf7(sg5Var, zsgVar, wv0Var, (byte) 14);
                    wsgVar.w = 1;
                    return rg5Var.a(yf7Var13, wsgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i28 == 1) {
                    d26.N(obj14);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
