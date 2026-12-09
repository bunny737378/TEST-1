package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class my0 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ my0(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019a  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:131:0x0216  */
    /* JADX WARN: Code duplicated, block: B:147:0x0256  */
    /* JADX WARN: Code duplicated, block: B:163:0x029c  */
    /* JADX WARN: Code duplicated, block: B:179:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:195:0x031c  */
    /* JADX WARN: Code duplicated, block: B:211:0x035c  */
    /* JADX WARN: Code duplicated, block: B:227:0x039c  */
    /* JADX WARN: Code duplicated, block: B:243:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:256:0x0416  */
    /* JADX WARN: Code duplicated, block: B:25:0x0067  */
    /* JADX WARN: Code duplicated, block: B:272:0x0456  */
    /* JADX WARN: Code duplicated, block: B:288:0x0496  */
    /* JADX WARN: Code duplicated, block: B:301:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:317:0x0510  */
    /* JADX WARN: Code duplicated, block: B:333:0x0550  */
    /* JADX WARN: Code duplicated, block: B:357:0x05bd  */
    /* JADX WARN: Code duplicated, block: B:373:0x05fc  */
    /* JADX WARN: Code duplicated, block: B:389:0x063a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:70:0x011e  */
    /* JADX WARN: Code duplicated, block: B:86:0x015c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        jy0 jy0Var;
        wx1 wx1Var;
        n24 n24Var;
        xm5 xm5Var;
        ls5 ls5Var;
        tb6 tb6Var;
        s18 s18Var;
        v28 v28Var;
        gk8 gk8Var;
        g29 g29Var;
        pe9 pe9Var;
        bba bbaVar;
        dua duaVar;
        zya zyaVar;
        twb twbVar;
        ywb ywbVar;
        kxb kxbVar;
        ibc ibcVar;
        jec jecVar;
        cld cldVar;
        she sheVar;
        kkf kkfVar;
        rnf rnfVar;
        dwf dwfVar;
        lbg lbgVar;
        byte b = this.q;
        byte b2 = 2;
        byte b3 = 0;
        byte b4 = 6;
        ja3 ja3Var2 = null;
        woi woiVar = woi.a;
        Object obj = this.u;
        Object obj2 = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof jy0) {
                    jy0Var = (jy0) ja3Var;
                    int i = jy0Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        jy0Var.w = i - Integer.MIN_VALUE;
                    } else {
                        jy0Var = new jy0(this, ja3Var);
                    }
                } else {
                    jy0Var = new jy0(this, ja3Var);
                }
                Object obj3 = jy0Var.v;
                int i2 = jy0Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                ly0 ly0Var = new ly0(sg5Var, (uy0) obj, b3);
                jy0Var.w = 1;
                ((oyc) obj2).a(ly0Var, jy0Var);
                return jc3Var;
            case 1:
                if (ja3Var instanceof wx1) {
                    wx1Var = (wx1) ja3Var;
                    int i3 = wx1Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        wx1Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        wx1Var = new wx1(this, ja3Var);
                    }
                } else {
                    wx1Var = new wx1(this, ja3Var);
                }
                Object obj4 = wx1Var.v;
                int i4 = wx1Var.w;
                if (i4 == 0) {
                    d26.N(obj4);
                    ly0 ly0Var2 = new ly0(sg5Var, (e4a) obj, b2);
                    wx1Var.w = 1;
                    if (((ba0) obj2).a(ly0Var2, wx1Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i4 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj4);
                }
                return woiVar;
            case 2:
                if (ja3Var instanceof n24) {
                    n24Var = (n24) ja3Var;
                    int i5 = n24Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        n24Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        n24Var = new n24(this, ja3Var);
                    }
                } else {
                    n24Var = new n24(this, ja3Var);
                }
                Object obj5 = n24Var.v;
                int i6 = n24Var.w;
                if (i6 == 0) {
                    d26.N(obj5);
                    ly0 ly0Var3 = new ly0((Object) sg5Var, obj, (byte) 3);
                    n24Var.w = 1;
                    if (((rg5) obj2).a(ly0Var3, n24Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i6 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj5);
                }
                return woiVar;
            case 3:
                Object objA = ((b63) obj2).a(new ly0((Object) sg5Var, obj, (byte) 10), ja3Var);
                return objA == jc3Var ? objA : woiVar;
            case 4:
                o1d o1dVar = new o1d();
                o1dVar.q = aka.a;
                Object objA2 = ((rg5) obj2).a(new xq(o1dVar, (vt5) obj, sg5Var, b2), ja3Var);
                return objA2 == jc3Var ? objA2 : woiVar;
            case 5:
                if (ja3Var instanceof xm5) {
                    xm5Var = (xm5) ja3Var;
                    int i7 = xm5Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        xm5Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        xm5Var = new xm5(this, ja3Var);
                    }
                } else {
                    xm5Var = new xm5(this, ja3Var);
                }
                Object obj6 = xm5Var.v;
                int i8 = xm5Var.w;
                if (i8 == 0) {
                    d26.N(obj6);
                    ly0 ly0Var4 = new ly0((Object) sg5Var, obj, (byte) 11);
                    xm5Var.w = 1;
                    if (((c83) obj2).a(ly0Var4, xm5Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i8 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj6);
                }
                return woiVar;
            case 6:
                if (ja3Var instanceof ls5) {
                    ls5Var = (ls5) ja3Var;
                    int i9 = ls5Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        ls5Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        ls5Var = new ls5(this, ja3Var);
                    }
                } else {
                    ls5Var = new ls5(this, ja3Var);
                }
                Object obj7 = ls5Var.v;
                int i10 = ls5Var.w;
                if (i10 == 0) {
                    d26.N(obj7);
                    ly0 ly0Var5 = new ly0((Object) sg5Var, obj, (byte) 12);
                    ls5Var.w = 1;
                    if (((c83) obj2).a(ly0Var5, ls5Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i10 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj7);
                }
                return woiVar;
            case 7:
                if (ja3Var instanceof tb6) {
                    tb6Var = (tb6) ja3Var;
                    int i11 = tb6Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        tb6Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        tb6Var = new tb6(this, ja3Var);
                    }
                } else {
                    tb6Var = new tb6(this, ja3Var);
                }
                Object obj8 = tb6Var.v;
                int i12 = tb6Var.w;
                if (i12 == 0) {
                    d26.N(obj8);
                    ly0 ly0Var6 = new ly0((Object) sg5Var, obj, (byte) 14);
                    tb6Var.w = 1;
                    if (((ba0) obj2).a(ly0Var6, tb6Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i12 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj8);
                }
                return woiVar;
            case 8:
                if (ja3Var instanceof s18) {
                    s18Var = (s18) ja3Var;
                    int i13 = s18Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        s18Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        s18Var = new s18(this, ja3Var);
                    }
                } else {
                    s18Var = new s18(this, ja3Var);
                }
                Object obj9 = s18Var.v;
                int i14 = s18Var.w;
                if (i14 != 0) {
                    if (i14 == 1) {
                        d26.N(obj9);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj9);
                an3 an3Var = new an3(sg5Var, (String) obj);
                s18Var.w = 1;
                ((myc) obj2).a(an3Var, s18Var);
                return jc3Var;
            case 9:
                if (ja3Var instanceof v28) {
                    v28Var = (v28) ja3Var;
                    int i15 = v28Var.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        v28Var.w = i15 - Integer.MIN_VALUE;
                    } else {
                        v28Var = new v28(this, ja3Var);
                    }
                } else {
                    v28Var = new v28(this, ja3Var);
                }
                Object obj10 = v28Var.v;
                int i16 = v28Var.w;
                if (i16 == 0) {
                    d26.N(obj10);
                    ly0 ly0Var7 = new ly0((Object) sg5Var, obj, (byte) 17);
                    v28Var.w = 1;
                    if (((c83) obj2).a(ly0Var7, v28Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i16 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj10);
                }
                return woiVar;
            case 10:
                if (ja3Var instanceof gk8) {
                    gk8Var = (gk8) ja3Var;
                    int i17 = gk8Var.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        gk8Var.w = i17 - Integer.MIN_VALUE;
                    } else {
                        gk8Var = new gk8(this, ja3Var);
                    }
                } else {
                    gk8Var = new gk8(this, ja3Var);
                }
                Object obj11 = gk8Var.v;
                int i18 = gk8Var.w;
                if (i18 == 0) {
                    d26.N(obj11);
                    ly0 ly0Var8 = new ly0((Object) sg5Var, obj, (byte) 19);
                    gk8Var.w = 1;
                    if (((rg5) obj2).a(ly0Var8, gk8Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i18 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj11);
                }
                return woiVar;
            case 11:
                if (ja3Var instanceof g29) {
                    g29Var = (g29) ja3Var;
                    int i19 = g29Var.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        g29Var.w = i19 - Integer.MIN_VALUE;
                    } else {
                        g29Var = new g29(this, ja3Var);
                    }
                } else {
                    g29Var = new g29(this, ja3Var);
                }
                Object obj12 = g29Var.v;
                int i20 = g29Var.w;
                if (i20 != 0) {
                    if (i20 == 1) {
                        d26.N(obj12);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj12);
                e9 e9Var = new e9(sg5Var, (i29) obj);
                g29Var.w = 1;
                ((oyc) obj2).a(e9Var, g29Var);
                return jc3Var;
            case 12:
                if (ja3Var instanceof pe9) {
                    pe9Var = (pe9) ja3Var;
                    int i21 = pe9Var.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        pe9Var.w = i21 - Integer.MIN_VALUE;
                    } else {
                        pe9Var = new pe9(this, ja3Var);
                    }
                } else {
                    pe9Var = new pe9(this, ja3Var);
                }
                Object obj13 = pe9Var.v;
                int i22 = pe9Var.w;
                if (i22 == 0) {
                    d26.N(obj13);
                    ly0 ly0Var9 = new ly0((Object) sg5Var, obj, (byte) 20);
                    pe9Var.w = 1;
                    if (((c83) obj2).a(ly0Var9, pe9Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i22 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj13);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof bba) {
                    bbaVar = (bba) ja3Var;
                    int i23 = bbaVar.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        bbaVar.w = i23 - Integer.MIN_VALUE;
                    } else {
                        bbaVar = new bba(this, ja3Var);
                    }
                } else {
                    bbaVar = new bba(this, ja3Var);
                }
                Object obj14 = bbaVar.v;
                int i24 = bbaVar.w;
                if (i24 == 0) {
                    d26.N(obj14);
                    ly0 ly0Var10 = new ly0((Object) sg5Var, obj, (byte) 21);
                    bbaVar.w = 1;
                    if (((ba0) obj2).a(ly0Var10, bbaVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i24 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj14);
                }
                return woiVar;
            case 14:
                if (ja3Var instanceof dua) {
                    duaVar = (dua) ja3Var;
                    int i25 = duaVar.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        duaVar.w = i25 - Integer.MIN_VALUE;
                    } else {
                        duaVar = new dua(this, ja3Var);
                    }
                } else {
                    duaVar = new dua(this, ja3Var);
                }
                Object obj15 = duaVar.v;
                int i26 = duaVar.w;
                if (i26 == 0) {
                    d26.N(obj15);
                    ly0 ly0Var11 = new ly0((Object) sg5Var, obj, (byte) 22);
                    duaVar.w = 1;
                    if (((rg5) obj2).a(ly0Var11, duaVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i26 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj15);
                }
                return woiVar;
            case 15:
                if (ja3Var instanceof zya) {
                    zyaVar = (zya) ja3Var;
                    int i27 = zyaVar.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        zyaVar.w = i27 - Integer.MIN_VALUE;
                    } else {
                        zyaVar = new zya(this, ja3Var);
                    }
                } else {
                    zyaVar = new zya(this, ja3Var);
                }
                Object obj16 = zyaVar.v;
                int i28 = zyaVar.w;
                if (i28 == 0) {
                    d26.N(obj16);
                    ly0 ly0Var12 = new ly0((Object) sg5Var, obj, (byte) 24);
                    zyaVar.w = 1;
                    if (((ph5) obj2).a(ly0Var12, zyaVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i28 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj16);
                }
                return woiVar;
            case 16:
                if (ja3Var instanceof twb) {
                    twbVar = (twb) ja3Var;
                    int i29 = twbVar.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        twbVar.w = i29 - Integer.MIN_VALUE;
                    } else {
                        twbVar = new twb(this, ja3Var);
                    }
                } else {
                    twbVar = new twb(this, ja3Var);
                }
                Object obj17 = twbVar.v;
                int i30 = twbVar.w;
                if (i30 == 0) {
                    d26.N(obj17);
                    ly0 ly0Var13 = new ly0((Object) sg5Var, obj, (byte) 25);
                    twbVar.w = 1;
                    if (((ph5) obj2).a(ly0Var13, twbVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i30 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj17);
                }
                return woiVar;
            case 17:
                if (ja3Var instanceof ywb) {
                    ywbVar = (ywb) ja3Var;
                    int i31 = ywbVar.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        ywbVar.w = i31 - Integer.MIN_VALUE;
                    } else {
                        ywbVar = new ywb(this, ja3Var);
                    }
                } else {
                    ywbVar = new ywb(this, ja3Var);
                }
                Object obj18 = ywbVar.v;
                int i32 = ywbVar.w;
                if (i32 == 0) {
                    d26.N(obj18);
                    rg5[] rg5VarArr = (rg5[]) obj2;
                    sw0 sw0Var = new sw0(rg5VarArr, (byte) 4);
                    yq yqVar = new yq(ja3Var2, obj, (byte) 8);
                    ywbVar.w = 1;
                    if (d26.m(ywbVar, sg5Var, sw0Var, yqVar, rg5VarArr) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i32 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj18);
                }
                return woiVar;
            case 18:
                if (ja3Var instanceof kxb) {
                    kxbVar = (kxb) ja3Var;
                    int i33 = kxbVar.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        kxbVar.w = i33 - Integer.MIN_VALUE;
                    } else {
                        kxbVar = new kxb(this, ja3Var);
                    }
                } else {
                    kxbVar = new kxb(this, ja3Var);
                }
                Object obj19 = kxbVar.v;
                int i34 = kxbVar.w;
                if (i34 == 0) {
                    d26.N(obj19);
                    ly0 ly0Var14 = new ly0((Object) sg5Var, obj, (byte) 26);
                    kxbVar.w = 1;
                    if (((f42) obj2).a(ly0Var14, kxbVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i34 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj19);
                }
                return woiVar;
            case 19:
                if (ja3Var instanceof ibc) {
                    ibcVar = (ibc) ja3Var;
                    int i35 = ibcVar.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        ibcVar.w = i35 - Integer.MIN_VALUE;
                    } else {
                        ibcVar = new ibc(this, ja3Var);
                    }
                } else {
                    ibcVar = new ibc(this, ja3Var);
                }
                Object obj20 = ibcVar.v;
                int i36 = ibcVar.w;
                if (i36 == 0) {
                    d26.N(obj20);
                    ly0 ly0Var15 = new ly0((Object) sg5Var, obj, (byte) 28);
                    ibcVar.w = 1;
                    if (((ba0) obj2).a(ly0Var15, ibcVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i36 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj20);
                }
                return woiVar;
            case 20:
                if (ja3Var instanceof jec) {
                    jecVar = (jec) ja3Var;
                    int i37 = jecVar.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        jecVar.w = i37 - Integer.MIN_VALUE;
                    } else {
                        jecVar = new jec(this, ja3Var);
                    }
                } else {
                    jecVar = new jec(this, ja3Var);
                }
                Object obj21 = jecVar.v;
                int i38 = jecVar.w;
                if (i38 != 0) {
                    if (i38 == 1) {
                        d26.N(obj21);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj21);
                ly0 ly0Var16 = new ly0((Object) sg5Var, obj, (byte) 29);
                jecVar.w = 1;
                ((oyc) obj2).a(ly0Var16, jecVar);
                return jc3Var;
            case 21:
                if (ja3Var instanceof cld) {
                    cldVar = (cld) ja3Var;
                    int i39 = cldVar.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        cldVar.w = i39 - Integer.MIN_VALUE;
                    } else {
                        cldVar = new cld(this, ja3Var);
                    }
                } else {
                    cldVar = new cld(this, ja3Var);
                }
                Object obj22 = cldVar.v;
                int i40 = cldVar.w;
                if (i40 == 0) {
                    d26.N(obj22);
                    eld eldVar = new eld(sg5Var, (jld) obj, b3);
                    cldVar.w = 1;
                    if (((c83) obj2).a(eldVar, cldVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i40 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj22);
                }
                return woiVar;
            case 22:
                if (ja3Var instanceof she) {
                    sheVar = (she) ja3Var;
                    int i41 = sheVar.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        sheVar.w = i41 - Integer.MIN_VALUE;
                    } else {
                        sheVar = new she(this, ja3Var);
                    }
                } else {
                    sheVar = new she(this, ja3Var);
                }
                Object obj23 = sheVar.v;
                int i42 = sheVar.w;
                if (i42 == 0) {
                    d26.N(obj23);
                    d87 d87Var = new d87(sg5Var, (wv0) obj, b4);
                    sheVar.w = 1;
                    if (((aog) obj2).a(d87Var, sheVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i42 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj23);
                }
                return woiVar;
            case 23:
                if (ja3Var instanceof kkf) {
                    kkfVar = (kkf) ja3Var;
                    int i43 = kkfVar.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        kkfVar.w = i43 - Integer.MIN_VALUE;
                    } else {
                        kkfVar = new kkf(this, ja3Var);
                    }
                } else {
                    kkfVar = new kkf(this, ja3Var);
                }
                Object obj24 = kkfVar.v;
                int i44 = kkfVar.w;
                if (i44 != 0) {
                    if (i44 == 1) {
                        d26.N(obj24);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj24);
                xdc xdcVar = new xdc(sg5Var, (mkf) obj);
                kkfVar.w = 1;
                ((oyc) obj2).a(xdcVar, kkfVar);
                return jc3Var;
            case 24:
                if (ja3Var instanceof rnf) {
                    rnfVar = (rnf) ja3Var;
                    int i45 = rnfVar.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        rnfVar.w = i45 - Integer.MIN_VALUE;
                    } else {
                        rnfVar = new rnf(this, ja3Var);
                    }
                } else {
                    rnfVar = new rnf(this, ja3Var);
                }
                Object obj25 = rnfVar.v;
                int i46 = rnfVar.w;
                if (i46 == 0) {
                    d26.N(obj25);
                    eld eldVar2 = new eld(sg5Var, (cof) obj, (byte) 5);
                    rnfVar.w = 1;
                    if (((rg5) obj2).a(eldVar2, rnfVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i46 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj25);
                }
                return woiVar;
            case 25:
                if (ja3Var instanceof dwf) {
                    dwfVar = (dwf) ja3Var;
                    int i47 = dwfVar.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        dwfVar.w = i47 - Integer.MIN_VALUE;
                    } else {
                        dwfVar = new dwf(this, ja3Var);
                    }
                } else {
                    dwfVar = new dwf(this, ja3Var);
                }
                Object obj26 = dwfVar.v;
                int i48 = dwfVar.w;
                if (i48 == 0) {
                    d26.N(obj26);
                    eld eldVar3 = new eld(sg5Var, (hwf) obj, b4);
                    dwfVar.w = 1;
                    if (((c83) obj2).a(eldVar3, dwfVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i48 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj26);
                }
                return woiVar;
            default:
                if (ja3Var instanceof lbg) {
                    lbgVar = (lbg) ja3Var;
                    int i49 = lbgVar.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        lbgVar.w = i49 - Integer.MIN_VALUE;
                    } else {
                        lbgVar = new lbg(this, ja3Var);
                    }
                } else {
                    lbgVar = new lbg(this, ja3Var);
                }
                Object obj27 = lbgVar.v;
                int i50 = lbgVar.w;
                if (i50 == 0) {
                    d26.N(obj27);
                    eld eldVar4 = new eld(sg5Var, (nbg) obj, (byte) 9);
                    lbgVar.w = 1;
                    if (((c83) obj2).a(eldVar4, lbgVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i50 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj27);
                }
                return woiVar;
        }
    }
}
