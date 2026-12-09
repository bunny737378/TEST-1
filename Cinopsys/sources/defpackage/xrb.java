package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xrb implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;

    public /* synthetic */ xrb(rg5 rg5Var, byte b) {
        this.q = b;
        this.t = rg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:144:0x0234  */
    /* JADX WARN: Code duplicated, block: B:159:0x026e  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:204:0x031b  */
    /* JADX WARN: Code duplicated, block: B:219:0x0354  */
    /* JADX WARN: Code duplicated, block: B:234:0x038d  */
    /* JADX WARN: Code duplicated, block: B:249:0x03c8  */
    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:264:0x0401  */
    /* JADX WARN: Code duplicated, block: B:279:0x043c  */
    /* JADX WARN: Code duplicated, block: B:294:0x0477  */
    /* JADX WARN: Code duplicated, block: B:309:0x04b2  */
    /* JADX WARN: Code duplicated, block: B:324:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:339:0x0528  */
    /* JADX WARN: Code duplicated, block: B:354:0x0563  */
    /* JADX WARN: Code duplicated, block: B:369:0x059e  */
    /* JADX WARN: Code duplicated, block: B:384:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:399:0x0612  */
    /* JADX WARN: Code duplicated, block: B:39:0x009f  */
    /* JADX WARN: Code duplicated, block: B:414:0x064d  */
    /* JADX WARN: Code duplicated, block: B:429:0x0686  */
    /* JADX WARN: Code duplicated, block: B:444:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00da  */
    /* JADX WARN: Code duplicated, block: B:69:0x0113  */
    /* JADX WARN: Code duplicated, block: B:84:0x014c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0187  */
    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        vrb vrbVar;
        yrb yrbVar;
        asb asbVar;
        juc jucVar;
        luc lucVar;
        tze tzeVar;
        rze rzeVar;
        vze vzeVar;
        xze xzeVar;
        zze zzeVar;
        b0f b0fVar;
        d0f d0fVar;
        f0f f0fVar;
        h0f h0fVar;
        j0f j0fVar;
        g3g g3gVar;
        hig higVar;
        kig kigVar;
        mig migVar;
        qig qigVar;
        sig sigVar;
        uig uigVar;
        wig wigVar;
        ong ongVar;
        xrg xrgVar;
        zrg zrgVar;
        bsg bsgVar;
        vrg vrgVar;
        esg esgVar;
        gsg gsgVar;
        byte b = this.q;
        byte b2 = 18;
        byte b3 = 27;
        byte b4 = 29;
        byte b5 = 0;
        byte b6 = 11;
        woi woiVar = woi.a;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b7 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof vrb) {
                    vrbVar = (vrb) ja3Var;
                    int i = vrbVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        vrbVar.w = i - Integer.MIN_VALUE;
                    } else {
                        vrbVar = new vrb(this, ja3Var);
                    }
                } else {
                    vrbVar = new vrb(this, ja3Var);
                }
                Object obj = vrbVar.v;
                int i2 = vrbVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    kh9 kh9Var = new kh9(sg5Var, b6);
                    vrbVar.w = 1;
                    return rg5Var.a(kh9Var, vrbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof yrb) {
                    yrbVar = (yrb) ja3Var;
                    int i3 = yrbVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        yrbVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        yrbVar = new yrb(this, ja3Var);
                    }
                } else {
                    yrbVar = new yrb(this, ja3Var);
                }
                Object obj2 = yrbVar.v;
                int i4 = yrbVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    kh9 kh9Var2 = new kh9(sg5Var, (byte) 12);
                    yrbVar.w = 1;
                    return rg5Var.a(kh9Var2, yrbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof asb) {
                    asbVar = (asb) ja3Var;
                    int i5 = asbVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        asbVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        asbVar = new asb(this, ja3Var);
                    }
                } else {
                    asbVar = new asb(this, ja3Var);
                }
                Object obj3 = asbVar.v;
                int i6 = asbVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    yq9 yq9Var = new yq9(sg5Var, b2);
                    asbVar.w = 1;
                    return rg5Var.a(yq9Var, asbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof juc) {
                    jucVar = (juc) ja3Var;
                    int i7 = jucVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        jucVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        jucVar = new juc(this, ja3Var);
                    }
                } else {
                    jucVar = new juc(this, ja3Var);
                }
                Object obj4 = jucVar.v;
                int i8 = jucVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    kh9 kh9Var3 = new kh9(sg5Var, (byte) 17);
                    jucVar.w = 1;
                    return rg5Var.a(kh9Var3, jucVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof luc) {
                    lucVar = (luc) ja3Var;
                    int i9 = lucVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        lucVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        lucVar = new luc(this, ja3Var);
                    }
                } else {
                    lucVar = new luc(this, ja3Var);
                }
                Object obj5 = lucVar.v;
                int i10 = lucVar.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    kh9 kh9Var4 = new kh9(sg5Var, b2);
                    lucVar.w = 1;
                    return rg5Var.a(kh9Var4, lucVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof tze) {
                    tzeVar = (tze) ja3Var;
                    int i11 = tzeVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        tzeVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        tzeVar = new tze(this, ja3Var);
                    }
                } else {
                    tzeVar = new tze(this, ja3Var);
                }
                Object obj6 = tzeVar.v;
                int i12 = tzeVar.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    kh9 kh9Var5 = new kh9(sg5Var, (byte) 20);
                    tzeVar.w = 1;
                    return rg5Var.a(kh9Var5, tzeVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof rze) {
                    rzeVar = (rze) ja3Var;
                    int i13 = rzeVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        rzeVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        rzeVar = new rze(this, ja3Var);
                    }
                } else {
                    rzeVar = new rze(this, ja3Var);
                }
                Object obj7 = rzeVar.v;
                int i14 = rzeVar.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    kh9 kh9Var6 = new kh9(sg5Var, (byte) 19);
                    rzeVar.w = 1;
                    return rg5Var.a(kh9Var6, rzeVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (ja3Var instanceof vze) {
                    vzeVar = (vze) ja3Var;
                    int i15 = vzeVar.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        vzeVar.w = i15 - Integer.MIN_VALUE;
                    } else {
                        vzeVar = new vze(this, ja3Var);
                    }
                } else {
                    vzeVar = new vze(this, ja3Var);
                }
                Object obj8 = vzeVar.v;
                int i16 = vzeVar.w;
                if (i16 == 0) {
                    d26.N(obj8);
                    kh9 kh9Var7 = new kh9(sg5Var, (byte) 21);
                    vzeVar.w = 1;
                    return rg5Var.a(kh9Var7, vzeVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i16 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (ja3Var instanceof xze) {
                    xzeVar = (xze) ja3Var;
                    int i17 = xzeVar.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        xzeVar.w = i17 - Integer.MIN_VALUE;
                    } else {
                        xzeVar = new xze(this, ja3Var);
                    }
                } else {
                    xzeVar = new xze(this, ja3Var);
                }
                Object obj9 = xzeVar.v;
                int i18 = xzeVar.w;
                if (i18 == 0) {
                    d26.N(obj9);
                    kh9 kh9Var8 = new kh9(sg5Var, (byte) 22);
                    xzeVar.w = 1;
                    return rg5Var.a(kh9Var8, xzeVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj9);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (ja3Var instanceof zze) {
                    zzeVar = (zze) ja3Var;
                    int i19 = zzeVar.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        zzeVar.w = i19 - Integer.MIN_VALUE;
                    } else {
                        zzeVar = new zze(this, ja3Var);
                    }
                } else {
                    zzeVar = new zze(this, ja3Var);
                }
                Object obj10 = zzeVar.v;
                int i20 = zzeVar.w;
                if (i20 == 0) {
                    d26.N(obj10);
                    kh9 kh9Var9 = new kh9(sg5Var, (byte) 23);
                    zzeVar.w = 1;
                    return rg5Var.a(kh9Var9, zzeVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i20 == 1) {
                    d26.N(obj10);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (ja3Var instanceof b0f) {
                    b0fVar = (b0f) ja3Var;
                    int i21 = b0fVar.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        b0fVar.w = i21 - Integer.MIN_VALUE;
                    } else {
                        b0fVar = new b0f(this, ja3Var);
                    }
                } else {
                    b0fVar = new b0f(this, ja3Var);
                }
                Object obj11 = b0fVar.v;
                int i22 = b0fVar.w;
                if (i22 == 0) {
                    d26.N(obj11);
                    kh9 kh9Var10 = new kh9(sg5Var, (byte) 24);
                    b0fVar.w = 1;
                    return rg5Var.a(kh9Var10, b0fVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i22 == 1) {
                    d26.N(obj11);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (ja3Var instanceof d0f) {
                    d0fVar = (d0f) ja3Var;
                    int i23 = d0fVar.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        d0fVar.w = i23 - Integer.MIN_VALUE;
                    } else {
                        d0fVar = new d0f(this, ja3Var);
                    }
                } else {
                    d0fVar = new d0f(this, ja3Var);
                }
                Object obj12 = d0fVar.v;
                int i24 = d0fVar.w;
                if (i24 == 0) {
                    d26.N(obj12);
                    kh9 kh9Var11 = new kh9(sg5Var, (byte) 25);
                    d0fVar.w = 1;
                    return rg5Var.a(kh9Var11, d0fVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i24 == 1) {
                    d26.N(obj12);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (ja3Var instanceof f0f) {
                    f0fVar = (f0f) ja3Var;
                    int i25 = f0fVar.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        f0fVar.w = i25 - Integer.MIN_VALUE;
                    } else {
                        f0fVar = new f0f(this, ja3Var);
                    }
                } else {
                    f0fVar = new f0f(this, ja3Var);
                }
                Object obj13 = f0fVar.v;
                int i26 = f0fVar.w;
                if (i26 == 0) {
                    d26.N(obj13);
                    kh9 kh9Var12 = new kh9(sg5Var, (byte) 26);
                    f0fVar.w = 1;
                    return rg5Var.a(kh9Var12, f0fVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i26 == 1) {
                    d26.N(obj13);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof h0f) {
                    h0fVar = (h0f) ja3Var;
                    int i27 = h0fVar.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        h0fVar.w = i27 - Integer.MIN_VALUE;
                    } else {
                        h0fVar = new h0f(this, ja3Var);
                    }
                } else {
                    h0fVar = new h0f(this, ja3Var);
                }
                Object obj14 = h0fVar.v;
                int i28 = h0fVar.w;
                if (i28 == 0) {
                    d26.N(obj14);
                    kh9 kh9Var13 = new kh9(sg5Var, b3);
                    h0fVar.w = 1;
                    return rg5Var.a(kh9Var13, h0fVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i28 == 1) {
                    d26.N(obj14);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (ja3Var instanceof j0f) {
                    j0fVar = (j0f) ja3Var;
                    int i29 = j0fVar.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        j0fVar.w = i29 - Integer.MIN_VALUE;
                    } else {
                        j0fVar = new j0f(this, ja3Var);
                    }
                } else {
                    j0fVar = new j0f(this, ja3Var);
                }
                Object obj15 = j0fVar.v;
                int i30 = j0fVar.w;
                if (i30 == 0) {
                    d26.N(obj15);
                    kh9 kh9Var14 = new kh9(sg5Var, (byte) 28);
                    j0fVar.w = 1;
                    return rg5Var.a(kh9Var14, j0fVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i30 == 1) {
                    d26.N(obj15);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (ja3Var instanceof g3g) {
                    g3gVar = (g3g) ja3Var;
                    int i31 = g3gVar.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        g3gVar.w = i31 - Integer.MIN_VALUE;
                    } else {
                        g3gVar = new g3g(this, ja3Var);
                    }
                } else {
                    g3gVar = new g3g(this, ja3Var);
                }
                Object obj16 = g3gVar.v;
                int i32 = g3gVar.w;
                if (i32 == 0) {
                    d26.N(obj16);
                    kh9 kh9Var15 = new kh9(sg5Var, b4);
                    g3gVar.w = 1;
                    return rg5Var.a(kh9Var15, g3gVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i32 == 1) {
                    d26.N(obj16);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ja3Var instanceof hig) {
                    higVar = (hig) ja3Var;
                    int i33 = higVar.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        higVar.w = i33 - Integer.MIN_VALUE;
                    } else {
                        higVar = new hig(this, ja3Var);
                    }
                } else {
                    higVar = new hig(this, ja3Var);
                }
                Object obj17 = higVar.v;
                int i34 = higVar.w;
                if (i34 == 0) {
                    d26.N(obj17);
                    jig jigVar = new jig(sg5Var, b5);
                    higVar.w = 1;
                    return rg5Var.a(jigVar, higVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i34 == 1) {
                    d26.N(obj17);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                if (ja3Var instanceof kig) {
                    kigVar = (kig) ja3Var;
                    int i35 = kigVar.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        kigVar.w = i35 - Integer.MIN_VALUE;
                    } else {
                        kigVar = new kig(this, ja3Var);
                    }
                } else {
                    kigVar = new kig(this, ja3Var);
                }
                Object obj18 = kigVar.v;
                int i36 = kigVar.w;
                if (i36 == 0) {
                    d26.N(obj18);
                    jig jigVar2 = new jig(sg5Var, b7);
                    kigVar.w = 1;
                    return rg5Var.a(jigVar2, kigVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i36 == 1) {
                    d26.N(obj18);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                if (ja3Var instanceof mig) {
                    migVar = (mig) ja3Var;
                    int i37 = migVar.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        migVar.w = i37 - Integer.MIN_VALUE;
                    } else {
                        migVar = new mig(this, ja3Var);
                    }
                } else {
                    migVar = new mig(this, ja3Var);
                }
                Object obj19 = migVar.v;
                int i38 = migVar.w;
                if (i38 == 0) {
                    d26.N(obj19);
                    jig jigVar3 = new jig(sg5Var, (byte) 2);
                    migVar.w = 1;
                    return rg5Var.a(jigVar3, migVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i38 == 1) {
                    d26.N(obj19);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                if (ja3Var instanceof qig) {
                    qigVar = (qig) ja3Var;
                    int i39 = qigVar.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        qigVar.w = i39 - Integer.MIN_VALUE;
                    } else {
                        qigVar = new qig(this, ja3Var);
                    }
                } else {
                    qigVar = new qig(this, ja3Var);
                }
                Object obj20 = qigVar.v;
                int i40 = qigVar.w;
                if (i40 == 0) {
                    d26.N(obj20);
                    jig jigVar4 = new jig(sg5Var, (byte) 4);
                    qigVar.w = 1;
                    return rg5Var.a(jigVar4, qigVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i40 == 1) {
                    d26.N(obj20);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                if (ja3Var instanceof sig) {
                    sigVar = (sig) ja3Var;
                    int i41 = sigVar.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        sigVar.w = i41 - Integer.MIN_VALUE;
                    } else {
                        sigVar = new sig(this, ja3Var);
                    }
                } else {
                    sigVar = new sig(this, ja3Var);
                }
                Object obj21 = sigVar.v;
                int i42 = sigVar.w;
                if (i42 == 0) {
                    d26.N(obj21);
                    jig jigVar5 = new jig(sg5Var, (byte) 5);
                    sigVar.w = 1;
                    return rg5Var.a(jigVar5, sigVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i42 == 1) {
                    d26.N(obj21);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                if (ja3Var instanceof uig) {
                    uigVar = (uig) ja3Var;
                    int i43 = uigVar.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        uigVar.w = i43 - Integer.MIN_VALUE;
                    } else {
                        uigVar = new uig(this, ja3Var);
                    }
                } else {
                    uigVar = new uig(this, ja3Var);
                }
                Object obj22 = uigVar.v;
                int i44 = uigVar.w;
                if (i44 == 0) {
                    d26.N(obj22);
                    xdc xdcVar = new xdc(sg5Var, b3);
                    uigVar.w = 1;
                    return rg5Var.a(xdcVar, uigVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i44 == 1) {
                    d26.N(obj22);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                if (ja3Var instanceof wig) {
                    wigVar = (wig) ja3Var;
                    int i45 = wigVar.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        wigVar.w = i45 - Integer.MIN_VALUE;
                    } else {
                        wigVar = new wig(this, ja3Var);
                    }
                } else {
                    wigVar = new wig(this, ja3Var);
                }
                Object obj23 = wigVar.v;
                int i46 = wigVar.w;
                if (i46 == 0) {
                    d26.N(obj23);
                    jig jigVar6 = new jig(sg5Var, (byte) 6);
                    wigVar.w = 1;
                    return rg5Var.a(jigVar6, wigVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i46 == 1) {
                    d26.N(obj23);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                if (ja3Var instanceof ong) {
                    ongVar = (ong) ja3Var;
                    int i47 = ongVar.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        ongVar.w = i47 - Integer.MIN_VALUE;
                    } else {
                        ongVar = new ong(this, ja3Var);
                    }
                } else {
                    ongVar = new ong(this, ja3Var);
                }
                Object obj24 = ongVar.v;
                int i48 = ongVar.w;
                if (i48 == 0) {
                    d26.N(obj24);
                    jig jigVar7 = new jig(sg5Var, (byte) 7);
                    ongVar.w = 1;
                    return rg5Var.a(jigVar7, ongVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i48 == 1) {
                    d26.N(obj24);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                if (ja3Var instanceof xrg) {
                    xrgVar = (xrg) ja3Var;
                    int i49 = xrgVar.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        xrgVar.w = i49 - Integer.MIN_VALUE;
                    } else {
                        xrgVar = new xrg(this, ja3Var);
                    }
                } else {
                    xrgVar = new xrg(this, ja3Var);
                }
                Object obj25 = xrgVar.v;
                int i50 = xrgVar.w;
                if (i50 == 0) {
                    d26.N(obj25);
                    jig jigVar8 = new jig(sg5Var, (byte) 9);
                    xrgVar.w = 1;
                    return rg5Var.a(jigVar8, xrgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i50 == 1) {
                    d26.N(obj25);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 25:
                if (ja3Var instanceof zrg) {
                    zrgVar = (zrg) ja3Var;
                    int i51 = zrgVar.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        zrgVar.w = i51 - Integer.MIN_VALUE;
                    } else {
                        zrgVar = new zrg(this, ja3Var);
                    }
                } else {
                    zrgVar = new zrg(this, ja3Var);
                }
                Object obj26 = zrgVar.v;
                int i52 = zrgVar.w;
                if (i52 == 0) {
                    d26.N(obj26);
                    xdc xdcVar2 = new xdc(sg5Var, b4);
                    zrgVar.w = 1;
                    return rg5Var.a(xdcVar2, zrgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i52 == 1) {
                    d26.N(obj26);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 26:
                if (ja3Var instanceof bsg) {
                    bsgVar = (bsg) ja3Var;
                    int i53 = bsgVar.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        bsgVar.w = i53 - Integer.MIN_VALUE;
                    } else {
                        bsgVar = new bsg(this, ja3Var);
                    }
                } else {
                    bsgVar = new bsg(this, ja3Var);
                }
                Object obj27 = bsgVar.v;
                int i54 = bsgVar.w;
                if (i54 == 0) {
                    d26.N(obj27);
                    dsg dsgVar = new dsg(sg5Var, b5);
                    bsgVar.w = 1;
                    return rg5Var.a(dsgVar, bsgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i54 == 1) {
                    d26.N(obj27);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                if (ja3Var instanceof vrg) {
                    vrgVar = (vrg) ja3Var;
                    int i55 = vrgVar.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        vrgVar.w = i55 - Integer.MIN_VALUE;
                    } else {
                        vrgVar = new vrg(this, ja3Var);
                    }
                } else {
                    vrgVar = new vrg(this, ja3Var);
                }
                Object obj28 = vrgVar.v;
                int i56 = vrgVar.w;
                if (i56 == 0) {
                    d26.N(obj28);
                    jig jigVar9 = new jig(sg5Var, (byte) 8);
                    vrgVar.w = 1;
                    return rg5Var.a(jigVar9, vrgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i56 == 1) {
                    d26.N(obj28);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 28:
                if (ja3Var instanceof esg) {
                    esgVar = (esg) ja3Var;
                    int i57 = esgVar.w;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        esgVar.w = i57 - Integer.MIN_VALUE;
                    } else {
                        esgVar = new esg(this, ja3Var);
                    }
                } else {
                    esgVar = new esg(this, ja3Var);
                }
                Object obj29 = esgVar.v;
                int i58 = esgVar.w;
                if (i58 == 0) {
                    d26.N(obj29);
                    jig jigVar10 = new jig(sg5Var, (byte) 10);
                    esgVar.w = 1;
                    return rg5Var.a(jigVar10, esgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i58 == 1) {
                    d26.N(obj29);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof gsg) {
                    gsgVar = (gsg) ja3Var;
                    int i59 = gsgVar.w;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        gsgVar.w = i59 - Integer.MIN_VALUE;
                    } else {
                        gsgVar = new gsg(this, ja3Var);
                    }
                } else {
                    gsgVar = new gsg(this, ja3Var);
                }
                Object obj30 = gsgVar.v;
                int i60 = gsgVar.w;
                if (i60 == 0) {
                    d26.N(obj30);
                    jig jigVar11 = new jig(sg5Var, b6);
                    gsgVar.w = 1;
                    return rg5Var.a(jigVar11, gsgVar) == jc3Var ? jc3Var : woiVar;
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
