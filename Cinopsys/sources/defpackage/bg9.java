package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bg9 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;

    public /* synthetic */ bg9(rg5 rg5Var, byte b) {
        this.q = b;
        this.t = rg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:144:0x022d  */
    /* JADX WARN: Code duplicated, block: B:159:0x0266  */
    /* JADX WARN: Code duplicated, block: B:174:0x029f  */
    /* JADX WARN: Code duplicated, block: B:189:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:204:0x0312  */
    /* JADX WARN: Code duplicated, block: B:219:0x034b  */
    /* JADX WARN: Code duplicated, block: B:234:0x0385  */
    /* JADX WARN: Code duplicated, block: B:249:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:24:0x0062  */
    /* JADX WARN: Code duplicated, block: B:264:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:279:0x0436  */
    /* JADX WARN: Code duplicated, block: B:294:0x0471  */
    /* JADX WARN: Code duplicated, block: B:309:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:324:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:339:0x0522  */
    /* JADX WARN: Code duplicated, block: B:354:0x055d  */
    /* JADX WARN: Code duplicated, block: B:369:0x0598  */
    /* JADX WARN: Code duplicated, block: B:384:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:399:0x060e  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    /* JADX WARN: Code duplicated, block: B:414:0x0649  */
    /* JADX WARN: Code duplicated, block: B:429:0x0684  */
    /* JADX WARN: Code duplicated, block: B:444:0x06bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146  */
    /* JADX WARN: Code duplicated, block: B:99:0x0181  */
    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        zf9 zf9Var;
        cg9 cg9Var;
        eg9 eg9Var;
        gg9 gg9Var;
        ig9 ig9Var;
        kg9 kg9Var;
        rf9 rf9Var;
        qg9 qg9Var;
        sg9 sg9Var;
        ug9 ug9Var;
        og9 og9Var;
        ah9 ah9Var;
        ch9 ch9Var;
        eh9 eh9Var;
        gh9 gh9Var;
        ih9 ih9Var;
        lh9 lh9Var;
        nh9 nh9Var;
        v6a v6aVar;
        gia giaVar;
        iia iiaVar;
        kia kiaVar;
        mia miaVar;
        oia oiaVar;
        qia qiaVar;
        sia siaVar;
        uia uiaVar;
        wia wiaVar;
        xab xabVar;
        trb trbVar;
        byte b = this.q;
        byte b2 = 4;
        byte b3 = 6;
        byte b4 = 7;
        byte b5 = 9;
        byte b6 = 10;
        woi woiVar = woi.a;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b7 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof zf9) {
                    zf9Var = (zf9) ja3Var;
                    int i = zf9Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        zf9Var.w = i - Integer.MIN_VALUE;
                    } else {
                        zf9Var = new zf9(this, ja3Var);
                    }
                } else {
                    zf9Var = new zf9(this, ja3Var);
                }
                Object obj = zf9Var.v;
                int i2 = zf9Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    i57 i57Var = new i57(sg5Var, (byte) 15);
                    zf9Var.w = 1;
                    return rg5Var.a(i57Var, zf9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof cg9) {
                    cg9Var = (cg9) ja3Var;
                    int i3 = cg9Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        cg9Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        cg9Var = new cg9(this, ja3Var);
                    }
                } else {
                    cg9Var = new cg9(this, ja3Var);
                }
                Object obj2 = cg9Var.v;
                int i4 = cg9Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    i57 i57Var2 = new i57(sg5Var, (byte) 16);
                    cg9Var.w = 1;
                    return rg5Var.a(i57Var2, cg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof eg9) {
                    eg9Var = (eg9) ja3Var;
                    int i5 = eg9Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        eg9Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        eg9Var = new eg9(this, ja3Var);
                    }
                } else {
                    eg9Var = new eg9(this, ja3Var);
                }
                Object obj3 = eg9Var.v;
                int i6 = eg9Var.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    i57 i57Var3 = new i57(sg5Var, (byte) 17);
                    eg9Var.w = 1;
                    return rg5Var.a(i57Var3, eg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof gg9) {
                    gg9Var = (gg9) ja3Var;
                    int i7 = gg9Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        gg9Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        gg9Var = new gg9(this, ja3Var);
                    }
                } else {
                    gg9Var = new gg9(this, ja3Var);
                }
                Object obj4 = gg9Var.v;
                int i8 = gg9Var.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    i57 i57Var4 = new i57(sg5Var, (byte) 18);
                    gg9Var.w = 1;
                    return rg5Var.a(i57Var4, gg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof ig9) {
                    ig9Var = (ig9) ja3Var;
                    int i9 = ig9Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        ig9Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        ig9Var = new ig9(this, ja3Var);
                    }
                } else {
                    ig9Var = new ig9(this, ja3Var);
                }
                Object obj5 = ig9Var.v;
                int i10 = ig9Var.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    i57 i57Var5 = new i57(sg5Var, (byte) 19);
                    ig9Var.w = 1;
                    return rg5Var.a(i57Var5, ig9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof kg9) {
                    kg9Var = (kg9) ja3Var;
                    int i11 = kg9Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        kg9Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        kg9Var = new kg9(this, ja3Var);
                    }
                } else {
                    kg9Var = new kg9(this, ja3Var);
                }
                Object obj6 = kg9Var.v;
                int i12 = kg9Var.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    i57 i57Var6 = new i57(sg5Var, (byte) 20);
                    kg9Var.w = 1;
                    return rg5Var.a(i57Var6, kg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof rf9) {
                    rf9Var = (rf9) ja3Var;
                    int i13 = rf9Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        rf9Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        rf9Var = new rf9(this, ja3Var);
                    }
                } else {
                    rf9Var = new rf9(this, ja3Var);
                }
                Object obj7 = rf9Var.v;
                int i14 = rf9Var.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    i57 i57Var7 = new i57(sg5Var, (byte) 11);
                    rf9Var.w = 1;
                    return rg5Var.a(i57Var7, rf9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (ja3Var instanceof qg9) {
                    qg9Var = (qg9) ja3Var;
                    int i15 = qg9Var.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        qg9Var.w = i15 - Integer.MIN_VALUE;
                    } else {
                        qg9Var = new qg9(this, ja3Var);
                    }
                } else {
                    qg9Var = new qg9(this, ja3Var);
                }
                Object obj8 = qg9Var.v;
                int i16 = qg9Var.w;
                if (i16 == 0) {
                    d26.N(obj8);
                    i57 i57Var8 = new i57(sg5Var, (byte) 23);
                    qg9Var.w = 1;
                    return rg5Var.a(i57Var8, qg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i16 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (ja3Var instanceof sg9) {
                    sg9Var = (sg9) ja3Var;
                    int i17 = sg9Var.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        sg9Var.w = i17 - Integer.MIN_VALUE;
                    } else {
                        sg9Var = new sg9(this, ja3Var);
                    }
                } else {
                    sg9Var = new sg9(this, ja3Var);
                }
                Object obj9 = sg9Var.v;
                int i18 = sg9Var.w;
                if (i18 == 0) {
                    d26.N(obj9);
                    i57 i57Var9 = new i57(sg5Var, (byte) 24);
                    sg9Var.w = 1;
                    return rg5Var.a(i57Var9, sg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj9);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (ja3Var instanceof ug9) {
                    ug9Var = (ug9) ja3Var;
                    int i19 = ug9Var.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        ug9Var.w = i19 - Integer.MIN_VALUE;
                    } else {
                        ug9Var = new ug9(this, ja3Var);
                    }
                } else {
                    ug9Var = new ug9(this, ja3Var);
                }
                Object obj10 = ug9Var.v;
                int i20 = ug9Var.w;
                if (i20 == 0) {
                    d26.N(obj10);
                    i57 i57Var10 = new i57(sg5Var, (byte) 25);
                    ug9Var.w = 1;
                    return rg5Var.a(i57Var10, ug9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i20 == 1) {
                    d26.N(obj10);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (ja3Var instanceof og9) {
                    og9Var = (og9) ja3Var;
                    int i21 = og9Var.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        og9Var.w = i21 - Integer.MIN_VALUE;
                    } else {
                        og9Var = new og9(this, ja3Var);
                    }
                } else {
                    og9Var = new og9(this, ja3Var);
                }
                Object obj11 = og9Var.v;
                int i22 = og9Var.w;
                if (i22 == 0) {
                    d26.N(obj11);
                    i57 i57Var11 = new i57(sg5Var, (byte) 22);
                    og9Var.w = 1;
                    return rg5Var.a(i57Var11, og9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i22 == 1) {
                    d26.N(obj11);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (ja3Var instanceof ah9) {
                    ah9Var = (ah9) ja3Var;
                    int i23 = ah9Var.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        ah9Var.w = i23 - Integer.MIN_VALUE;
                    } else {
                        ah9Var = new ah9(this, ja3Var);
                    }
                } else {
                    ah9Var = new ah9(this, ja3Var);
                }
                Object obj12 = ah9Var.v;
                int i24 = ah9Var.w;
                if (i24 == 0) {
                    d26.N(obj12);
                    i57 i57Var12 = new i57(sg5Var, (byte) 26);
                    ah9Var.w = 1;
                    return rg5Var.a(i57Var12, ah9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i24 == 1) {
                    d26.N(obj12);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (ja3Var instanceof ch9) {
                    ch9Var = (ch9) ja3Var;
                    int i25 = ch9Var.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        ch9Var.w = i25 - Integer.MIN_VALUE;
                    } else {
                        ch9Var = new ch9(this, ja3Var);
                    }
                } else {
                    ch9Var = new ch9(this, ja3Var);
                }
                Object obj13 = ch9Var.v;
                int i26 = ch9Var.w;
                if (i26 == 0) {
                    d26.N(obj13);
                    i57 i57Var13 = new i57(sg5Var, (byte) 27);
                    ch9Var.w = 1;
                    return rg5Var.a(i57Var13, ch9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i26 == 1) {
                    d26.N(obj13);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof eh9) {
                    eh9Var = (eh9) ja3Var;
                    int i27 = eh9Var.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        eh9Var.w = i27 - Integer.MIN_VALUE;
                    } else {
                        eh9Var = new eh9(this, ja3Var);
                    }
                } else {
                    eh9Var = new eh9(this, ja3Var);
                }
                Object obj14 = eh9Var.v;
                int i28 = eh9Var.w;
                if (i28 == 0) {
                    d26.N(obj14);
                    i57 i57Var14 = new i57(sg5Var, (byte) 28);
                    eh9Var.w = 1;
                    return rg5Var.a(i57Var14, eh9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i28 == 1) {
                    d26.N(obj14);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (ja3Var instanceof gh9) {
                    gh9Var = (gh9) ja3Var;
                    int i29 = gh9Var.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        gh9Var.w = i29 - Integer.MIN_VALUE;
                    } else {
                        gh9Var = new gh9(this, ja3Var);
                    }
                } else {
                    gh9Var = new gh9(this, ja3Var);
                }
                Object obj15 = gh9Var.v;
                int i30 = gh9Var.w;
                if (i30 == 0) {
                    d26.N(obj15);
                    i57 i57Var15 = new i57(sg5Var, (byte) 29);
                    gh9Var.w = 1;
                    return rg5Var.a(i57Var15, gh9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i30 == 1) {
                    d26.N(obj15);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (ja3Var instanceof ih9) {
                    ih9Var = (ih9) ja3Var;
                    int i31 = ih9Var.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        ih9Var.w = i31 - Integer.MIN_VALUE;
                    } else {
                        ih9Var = new ih9(this, ja3Var);
                    }
                } else {
                    ih9Var = new ih9(this, ja3Var);
                }
                Object obj16 = ih9Var.v;
                int i32 = ih9Var.w;
                if (i32 == 0) {
                    d26.N(obj16);
                    kh9 kh9Var = new kh9(sg5Var, (byte) 0);
                    ih9Var.w = 1;
                    return rg5Var.a(kh9Var, ih9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i32 == 1) {
                    d26.N(obj16);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ja3Var instanceof lh9) {
                    lh9Var = (lh9) ja3Var;
                    int i33 = lh9Var.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        lh9Var.w = i33 - Integer.MIN_VALUE;
                    } else {
                        lh9Var = new lh9(this, ja3Var);
                    }
                } else {
                    lh9Var = new lh9(this, ja3Var);
                }
                Object obj17 = lh9Var.v;
                int i34 = lh9Var.w;
                if (i34 == 0) {
                    d26.N(obj17);
                    kh9 kh9Var2 = new kh9(sg5Var, b7);
                    lh9Var.w = 1;
                    return rg5Var.a(kh9Var2, lh9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i34 == 1) {
                    d26.N(obj17);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                if (ja3Var instanceof nh9) {
                    nh9Var = (nh9) ja3Var;
                    int i35 = nh9Var.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        nh9Var.w = i35 - Integer.MIN_VALUE;
                    } else {
                        nh9Var = new nh9(this, ja3Var);
                    }
                } else {
                    nh9Var = new nh9(this, ja3Var);
                }
                Object obj18 = nh9Var.v;
                int i36 = nh9Var.w;
                if (i36 == 0) {
                    d26.N(obj18);
                    kh9 kh9Var3 = new kh9(sg5Var, (byte) 2);
                    nh9Var.w = 1;
                    return rg5Var.a(kh9Var3, nh9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i36 == 1) {
                    d26.N(obj18);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                if (ja3Var instanceof v6a) {
                    v6aVar = (v6a) ja3Var;
                    int i37 = v6aVar.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        v6aVar.w = i37 - Integer.MIN_VALUE;
                    } else {
                        v6aVar = new v6a(this, ja3Var);
                    }
                } else {
                    v6aVar = new v6a(this, ja3Var);
                }
                Object obj19 = v6aVar.v;
                int i38 = v6aVar.w;
                if (i38 == 0) {
                    d26.N(obj19);
                    kh9 kh9Var4 = new kh9(sg5Var, b2);
                    v6aVar.w = 1;
                    return rg5Var.a(kh9Var4, v6aVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i38 == 1) {
                    d26.N(obj19);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                if (ja3Var instanceof gia) {
                    giaVar = (gia) ja3Var;
                    int i39 = giaVar.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        giaVar.w = i39 - Integer.MIN_VALUE;
                    } else {
                        giaVar = new gia(this, ja3Var);
                    }
                } else {
                    giaVar = new gia(this, ja3Var);
                }
                Object obj20 = giaVar.v;
                int i40 = giaVar.w;
                if (i40 == 0) {
                    d26.N(obj20);
                    kh9 kh9Var5 = new kh9(sg5Var, b3);
                    giaVar.w = 1;
                    return rg5Var.a(kh9Var5, giaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i40 == 1) {
                    d26.N(obj20);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                if (ja3Var instanceof iia) {
                    iiaVar = (iia) ja3Var;
                    int i41 = iiaVar.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        iiaVar.w = i41 - Integer.MIN_VALUE;
                    } else {
                        iiaVar = new iia(this, ja3Var);
                    }
                } else {
                    iiaVar = new iia(this, ja3Var);
                }
                Object obj21 = iiaVar.v;
                int i42 = iiaVar.w;
                if (i42 == 0) {
                    d26.N(obj21);
                    yq9 yq9Var = new yq9(sg5Var, b2);
                    iiaVar.w = 1;
                    return rg5Var.a(yq9Var, iiaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i42 == 1) {
                    d26.N(obj21);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                if (ja3Var instanceof kia) {
                    kiaVar = (kia) ja3Var;
                    int i43 = kiaVar.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        kiaVar.w = i43 - Integer.MIN_VALUE;
                    } else {
                        kiaVar = new kia(this, ja3Var);
                    }
                } else {
                    kiaVar = new kia(this, ja3Var);
                }
                Object obj22 = kiaVar.v;
                int i44 = kiaVar.w;
                if (i44 == 0) {
                    d26.N(obj22);
                    yq9 yq9Var2 = new yq9(sg5Var, (byte) 5);
                    kiaVar.w = 1;
                    return rg5Var.a(yq9Var2, kiaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i44 == 1) {
                    d26.N(obj22);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                if (ja3Var instanceof mia) {
                    miaVar = (mia) ja3Var;
                    int i45 = miaVar.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        miaVar.w = i45 - Integer.MIN_VALUE;
                    } else {
                        miaVar = new mia(this, ja3Var);
                    }
                } else {
                    miaVar = new mia(this, ja3Var);
                }
                Object obj23 = miaVar.v;
                int i46 = miaVar.w;
                if (i46 == 0) {
                    d26.N(obj23);
                    yq9 yq9Var3 = new yq9(sg5Var, b3);
                    miaVar.w = 1;
                    return rg5Var.a(yq9Var3, miaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i46 == 1) {
                    d26.N(obj23);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                if (ja3Var instanceof oia) {
                    oiaVar = (oia) ja3Var;
                    int i47 = oiaVar.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        oiaVar.w = i47 - Integer.MIN_VALUE;
                    } else {
                        oiaVar = new oia(this, ja3Var);
                    }
                } else {
                    oiaVar = new oia(this, ja3Var);
                }
                Object obj24 = oiaVar.v;
                int i48 = oiaVar.w;
                if (i48 == 0) {
                    d26.N(obj24);
                    yq9 yq9Var4 = new yq9(sg5Var, b4);
                    oiaVar.w = 1;
                    return rg5Var.a(yq9Var4, oiaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i48 == 1) {
                    d26.N(obj24);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                if (ja3Var instanceof qia) {
                    qiaVar = (qia) ja3Var;
                    int i49 = qiaVar.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        qiaVar.w = i49 - Integer.MIN_VALUE;
                    } else {
                        qiaVar = new qia(this, ja3Var);
                    }
                } else {
                    qiaVar = new qia(this, ja3Var);
                }
                Object obj25 = qiaVar.v;
                int i50 = qiaVar.w;
                if (i50 == 0) {
                    d26.N(obj25);
                    yq9 yq9Var5 = new yq9(sg5Var, (byte) 8);
                    qiaVar.w = 1;
                    return rg5Var.a(yq9Var5, qiaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i50 == 1) {
                    d26.N(obj25);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 25:
                if (ja3Var instanceof sia) {
                    siaVar = (sia) ja3Var;
                    int i51 = siaVar.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        siaVar.w = i51 - Integer.MIN_VALUE;
                    } else {
                        siaVar = new sia(this, ja3Var);
                    }
                } else {
                    siaVar = new sia(this, ja3Var);
                }
                Object obj26 = siaVar.v;
                int i52 = siaVar.w;
                if (i52 == 0) {
                    d26.N(obj26);
                    yq9 yq9Var6 = new yq9(sg5Var, b5);
                    siaVar.w = 1;
                    return rg5Var.a(yq9Var6, siaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i52 == 1) {
                    d26.N(obj26);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 26:
                if (ja3Var instanceof uia) {
                    uiaVar = (uia) ja3Var;
                    int i53 = uiaVar.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        uiaVar.w = i53 - Integer.MIN_VALUE;
                    } else {
                        uiaVar = new uia(this, ja3Var);
                    }
                } else {
                    uiaVar = new uia(this, ja3Var);
                }
                Object obj27 = uiaVar.v;
                int i54 = uiaVar.w;
                if (i54 == 0) {
                    d26.N(obj27);
                    yq9 yq9Var7 = new yq9(sg5Var, b6);
                    uiaVar.w = 1;
                    return rg5Var.a(yq9Var7, uiaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i54 == 1) {
                    d26.N(obj27);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                if (ja3Var instanceof wia) {
                    wiaVar = (wia) ja3Var;
                    int i55 = wiaVar.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        wiaVar.w = i55 - Integer.MIN_VALUE;
                    } else {
                        wiaVar = new wia(this, ja3Var);
                    }
                } else {
                    wiaVar = new wia(this, ja3Var);
                }
                Object obj28 = wiaVar.v;
                int i56 = wiaVar.w;
                if (i56 == 0) {
                    d26.N(obj28);
                    kh9 kh9Var6 = new kh9(sg5Var, b4);
                    wiaVar.w = 1;
                    return rg5Var.a(kh9Var6, wiaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i56 == 1) {
                    d26.N(obj28);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 28:
                if (ja3Var instanceof xab) {
                    xabVar = (xab) ja3Var;
                    int i57 = xabVar.w;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        xabVar.w = i57 - Integer.MIN_VALUE;
                    } else {
                        xabVar = new xab(this, ja3Var);
                    }
                } else {
                    xabVar = new xab(this, ja3Var);
                }
                Object obj29 = xabVar.v;
                int i58 = xabVar.w;
                if (i58 == 0) {
                    d26.N(obj29);
                    kh9 kh9Var7 = new kh9(sg5Var, b5);
                    xabVar.w = 1;
                    return rg5Var.a(kh9Var7, xabVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i58 == 1) {
                    d26.N(obj29);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof trb) {
                    trbVar = (trb) ja3Var;
                    int i59 = trbVar.w;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        trbVar.w = i59 - Integer.MIN_VALUE;
                    } else {
                        trbVar = new trb(this, ja3Var);
                    }
                } else {
                    trbVar = new trb(this, ja3Var);
                }
                Object obj30 = trbVar.v;
                int i60 = trbVar.w;
                if (i60 == 0) {
                    d26.N(obj30);
                    kh9 kh9Var8 = new kh9(sg5Var, b6);
                    trbVar.w = 1;
                    return rg5Var.a(kh9Var8, trbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i60 == 1) {
                    d26.N(obj30);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
