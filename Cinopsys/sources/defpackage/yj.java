package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yj implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;

    public /* synthetic */ yj(rg5 rg5Var, byte b) {
        this.q = b;
        this.t = rg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:129:0x0208  */
    /* JADX WARN: Code duplicated, block: B:144:0x0242  */
    /* JADX WARN: Code duplicated, block: B:159:0x027e  */
    /* JADX WARN: Code duplicated, block: B:174:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:189:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:204:0x0332  */
    /* JADX WARN: Code duplicated, block: B:219:0x036e  */
    /* JADX WARN: Code duplicated, block: B:234:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:24:0x0070  */
    /* JADX WARN: Code duplicated, block: B:264:0x041c  */
    /* JADX WARN: Code duplicated, block: B:279:0x0456  */
    /* JADX WARN: Code duplicated, block: B:294:0x0490  */
    /* JADX WARN: Code duplicated, block: B:309:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:324:0x0506  */
    /* JADX WARN: Code duplicated, block: B:339:0x0542  */
    /* JADX WARN: Code duplicated, block: B:354:0x057e  */
    /* JADX WARN: Code duplicated, block: B:369:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:384:0x05f2  */
    /* JADX WARN: Code duplicated, block: B:399:0x062e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:414:0x066a  */
    /* JADX WARN: Code duplicated, block: B:429:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:444:0x06df  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x011e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0158  */
    /* JADX WARN: Code duplicated, block: B:99:0x0194  */
    /* JADX WARN: Code duplicated, block: B:9:0x0036  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        wj wjVar;
        k41 k41Var;
        rw1 rw1Var;
        pj2 pj2Var;
        gq2 gq2Var;
        dr2 dr2Var;
        cm5 cm5Var;
        wg9 wg9Var;
        yg9 yg9Var;
        uq9 uq9Var;
        wq9 wq9Var;
        yaa yaaVar;
        gza gzaVar;
        dwb dwbVar;
        fwb fwbVar;
        xbc xbcVar;
        zbc zbcVar;
        bcc bccVar;
        dcc dccVar;
        fcc fccVar;
        hcc hccVar;
        vdc vdcVar;
        hec hecVar;
        mpd mpdVar;
        psd psdVar;
        i3e i3eVar;
        m3e m3eVar;
        cle cleVar;
        ele eleVar;
        mye myeVar;
        byte b = this.q;
        byte b2 = 0;
        byte b3 = 4;
        byte b4 = 10;
        byte b5 = 15;
        byte b6 = 17;
        byte b7 = 19;
        byte b8 = 20;
        byte b9 = 22;
        woi woiVar = woi.a;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b10 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof wj) {
                    wjVar = (wj) ja3Var;
                    int i = wjVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        wjVar.w = i - Integer.MIN_VALUE;
                    } else {
                        wjVar = new wj(this, ja3Var);
                    }
                } else {
                    wjVar = new wj(this, ja3Var);
                }
                Object obj = wjVar.v;
                int i2 = wjVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    e9 e9Var = new e9(sg5Var, (byte) 3);
                    wjVar.w = 1;
                    return rg5Var.a(e9Var, wjVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof k41) {
                    k41Var = (k41) ja3Var;
                    int i3 = k41Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        k41Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        k41Var = new k41(this, ja3Var);
                    }
                } else {
                    k41Var = new k41(this, ja3Var);
                }
                Object obj2 = k41Var.v;
                int i4 = k41Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    e9 e9Var2 = new e9(sg5Var, b3);
                    k41Var.w = 1;
                    return rg5Var.a(e9Var2, k41Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof rw1) {
                    rw1Var = (rw1) ja3Var;
                    int i5 = rw1Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        rw1Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        rw1Var = new rw1(this, ja3Var);
                    }
                } else {
                    rw1Var = new rw1(this, ja3Var);
                }
                Object obj3 = rw1Var.v;
                int i6 = rw1Var.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    e9 e9Var3 = new e9(sg5Var, (byte) 7);
                    rw1Var.w = 1;
                    return rg5Var.a(e9Var3, rw1Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof pj2) {
                    pj2Var = (pj2) ja3Var;
                    int i7 = pj2Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        pj2Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        pj2Var = new pj2(this, ja3Var);
                    }
                } else {
                    pj2Var = new pj2(this, ja3Var);
                }
                Object obj4 = pj2Var.v;
                int i8 = pj2Var.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    e9 e9Var4 = new e9(sg5Var, (byte) 8);
                    pj2Var.w = 1;
                    return rg5Var.a(e9Var4, pj2Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof gq2) {
                    gq2Var = (gq2) ja3Var;
                    int i9 = gq2Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        gq2Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        gq2Var = new gq2(this, ja3Var);
                    }
                } else {
                    gq2Var = new gq2(this, ja3Var);
                }
                Object obj5 = gq2Var.v;
                int i10 = gq2Var.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    e9 e9Var5 = new e9(sg5Var, (byte) 9);
                    gq2Var.w = 1;
                    return rg5Var.a(e9Var5, gq2Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof dr2) {
                    dr2Var = (dr2) ja3Var;
                    int i11 = dr2Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        dr2Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        dr2Var = new dr2(this, ja3Var);
                    }
                } else {
                    dr2Var = new dr2(this, ja3Var);
                }
                Object obj6 = dr2Var.v;
                int i12 = dr2Var.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    e9 e9Var6 = new e9(sg5Var, b4);
                    dr2Var.w = 1;
                    return rg5Var.a(e9Var6, dr2Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof cm5) {
                    cm5Var = (cm5) ja3Var;
                    int i13 = cm5Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        cm5Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        cm5Var = new cm5(this, ja3Var);
                    }
                } else {
                    cm5Var = new cm5(this, ja3Var);
                }
                Object obj7 = cm5Var.v;
                int i14 = cm5Var.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    e9 e9Var7 = new e9(sg5Var, b5);
                    cm5Var.w = 1;
                    return rg5Var.a(e9Var7, cm5Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (ja3Var instanceof wg9) {
                    wg9Var = (wg9) ja3Var;
                    int i15 = wg9Var.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        wg9Var.w = i15 - Integer.MIN_VALUE;
                    } else {
                        wg9Var = new wg9(this, ja3Var);
                    }
                } else {
                    wg9Var = new wg9(this, ja3Var);
                }
                Object obj8 = wg9Var.v;
                int i16 = wg9Var.w;
                if (i16 == 0) {
                    d26.N(obj8);
                    e9 e9Var8 = new e9(sg5Var, (byte) 27);
                    wg9Var.w = 1;
                    return rg5Var.a(e9Var8, wg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i16 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (ja3Var instanceof yg9) {
                    yg9Var = (yg9) ja3Var;
                    int i17 = yg9Var.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        yg9Var.w = i17 - Integer.MIN_VALUE;
                    } else {
                        yg9Var = new yg9(this, ja3Var);
                    }
                } else {
                    yg9Var = new yg9(this, ja3Var);
                }
                Object obj9 = yg9Var.v;
                int i18 = yg9Var.w;
                if (i18 == 0) {
                    d26.N(obj9);
                    e9 e9Var9 = new e9(sg5Var, (byte) 28);
                    yg9Var.w = 1;
                    return rg5Var.a(e9Var9, yg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj9);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (ja3Var instanceof uq9) {
                    uq9Var = (uq9) ja3Var;
                    int i19 = uq9Var.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        uq9Var.w = i19 - Integer.MIN_VALUE;
                    } else {
                        uq9Var = new uq9(this, ja3Var);
                    }
                } else {
                    uq9Var = new uq9(this, ja3Var);
                }
                Object obj10 = uq9Var.v;
                int i20 = uq9Var.w;
                if (i20 == 0) {
                    d26.N(obj10);
                    e9 e9Var10 = new e9(sg5Var, (byte) 29);
                    uq9Var.w = 1;
                    return rg5Var.a(e9Var10, uq9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i20 == 1) {
                    d26.N(obj10);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (ja3Var instanceof wq9) {
                    wq9Var = (wq9) ja3Var;
                    int i21 = wq9Var.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        wq9Var.w = i21 - Integer.MIN_VALUE;
                    } else {
                        wq9Var = new wq9(this, ja3Var);
                    }
                } else {
                    wq9Var = new wq9(this, ja3Var);
                }
                Object obj11 = wq9Var.v;
                int i22 = wq9Var.w;
                if (i22 == 0) {
                    d26.N(obj11);
                    yq9 yq9Var = new yq9(sg5Var, b2);
                    wq9Var.w = 1;
                    return rg5Var.a(yq9Var, wq9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i22 == 1) {
                    d26.N(obj11);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (ja3Var instanceof yaa) {
                    yaaVar = (yaa) ja3Var;
                    int i23 = yaaVar.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        yaaVar.w = i23 - Integer.MIN_VALUE;
                    } else {
                        yaaVar = new yaa(this, ja3Var);
                    }
                } else {
                    yaaVar = new yaa(this, ja3Var);
                }
                Object obj12 = yaaVar.v;
                int i24 = yaaVar.w;
                if (i24 == 0) {
                    d26.N(obj12);
                    yq9 yq9Var2 = new yq9(sg5Var, b10);
                    yaaVar.w = 1;
                    return rg5Var.a(yq9Var2, yaaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i24 == 1) {
                    d26.N(obj12);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (ja3Var instanceof gza) {
                    gzaVar = (gza) ja3Var;
                    int i25 = gzaVar.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        gzaVar.w = i25 - Integer.MIN_VALUE;
                    } else {
                        gzaVar = new gza(this, ja3Var);
                    }
                } else {
                    gzaVar = new gza(this, ja3Var);
                }
                Object obj13 = gzaVar.v;
                int i26 = gzaVar.w;
                if (i26 == 0) {
                    d26.N(obj13);
                    yq9 yq9Var3 = new yq9(sg5Var, b6);
                    gzaVar.w = 1;
                    return rg5Var.a(yq9Var3, gzaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i26 == 1) {
                    d26.N(obj13);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof dwb) {
                    dwbVar = (dwb) ja3Var;
                    int i27 = dwbVar.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        dwbVar.w = i27 - Integer.MIN_VALUE;
                    } else {
                        dwbVar = new dwb(this, ja3Var);
                    }
                } else {
                    dwbVar = new dwb(this, ja3Var);
                }
                Object obj14 = dwbVar.v;
                int i28 = dwbVar.w;
                if (i28 == 0) {
                    d26.N(obj14);
                    yq9 yq9Var4 = new yq9(sg5Var, b7);
                    dwbVar.w = 1;
                    return rg5Var.a(yq9Var4, dwbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i28 == 1) {
                    d26.N(obj14);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (ja3Var instanceof fwb) {
                    fwbVar = (fwb) ja3Var;
                    int i29 = fwbVar.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        fwbVar.w = i29 - Integer.MIN_VALUE;
                    } else {
                        fwbVar = new fwb(this, ja3Var);
                    }
                } else {
                    fwbVar = new fwb(this, ja3Var);
                }
                Object obj15 = fwbVar.v;
                int i30 = fwbVar.w;
                if (i30 == 0) {
                    d26.N(obj15);
                    yq9 yq9Var5 = new yq9(sg5Var, b8);
                    fwbVar.w = 1;
                    return rg5Var.a(yq9Var5, fwbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i30 == 1) {
                    d26.N(obj15);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (ja3Var instanceof xbc) {
                    xbcVar = (xbc) ja3Var;
                    int i31 = xbcVar.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        xbcVar.w = i31 - Integer.MIN_VALUE;
                    } else {
                        xbcVar = new xbc(this, ja3Var);
                    }
                } else {
                    xbcVar = new xbc(this, ja3Var);
                }
                Object obj16 = xbcVar.v;
                int i32 = xbcVar.w;
                if (i32 == 0) {
                    d26.N(obj16);
                    yq9 yq9Var6 = new yq9(sg5Var, b9);
                    xbcVar.w = 1;
                    return rg5Var.a(yq9Var6, xbcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i32 == 1) {
                    d26.N(obj16);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ja3Var instanceof zbc) {
                    zbcVar = (zbc) ja3Var;
                    int i33 = zbcVar.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        zbcVar.w = i33 - Integer.MIN_VALUE;
                    } else {
                        zbcVar = new zbc(this, ja3Var);
                    }
                } else {
                    zbcVar = new zbc(this, ja3Var);
                }
                Object obj17 = zbcVar.v;
                int i34 = zbcVar.w;
                if (i34 == 0) {
                    d26.N(obj17);
                    yq9 yq9Var7 = new yq9(sg5Var, (byte) 23);
                    zbcVar.w = 1;
                    return rg5Var.a(yq9Var7, zbcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i34 == 1) {
                    d26.N(obj17);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                if (ja3Var instanceof bcc) {
                    bccVar = (bcc) ja3Var;
                    int i35 = bccVar.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        bccVar.w = i35 - Integer.MIN_VALUE;
                    } else {
                        bccVar = new bcc(this, ja3Var);
                    }
                } else {
                    bccVar = new bcc(this, ja3Var);
                }
                Object obj18 = bccVar.v;
                int i36 = bccVar.w;
                if (i36 == 0) {
                    d26.N(obj18);
                    yq9 yq9Var8 = new yq9(sg5Var, (byte) 24);
                    bccVar.w = 1;
                    return rg5Var.a(yq9Var8, bccVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i36 == 1) {
                    d26.N(obj18);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                if (ja3Var instanceof dcc) {
                    dccVar = (dcc) ja3Var;
                    int i37 = dccVar.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        dccVar.w = i37 - Integer.MIN_VALUE;
                    } else {
                        dccVar = new dcc(this, ja3Var);
                    }
                } else {
                    dccVar = new dcc(this, ja3Var);
                }
                Object obj19 = dccVar.v;
                int i38 = dccVar.w;
                if (i38 == 0) {
                    d26.N(obj19);
                    yq9 yq9Var9 = new yq9(sg5Var, (byte) 25);
                    dccVar.w = 1;
                    return rg5Var.a(yq9Var9, dccVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i38 == 1) {
                    d26.N(obj19);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                if (ja3Var instanceof fcc) {
                    fccVar = (fcc) ja3Var;
                    int i39 = fccVar.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        fccVar.w = i39 - Integer.MIN_VALUE;
                    } else {
                        fccVar = new fcc(this, ja3Var);
                    }
                } else {
                    fccVar = new fcc(this, ja3Var);
                }
                Object obj20 = fccVar.v;
                int i40 = fccVar.w;
                if (i40 == 0) {
                    d26.N(obj20);
                    yq9 yq9Var10 = new yq9(sg5Var, (byte) 26);
                    fccVar.w = 1;
                    return rg5Var.a(yq9Var10, fccVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i40 == 1) {
                    d26.N(obj20);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                if (ja3Var instanceof hcc) {
                    hccVar = (hcc) ja3Var;
                    int i41 = hccVar.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        hccVar.w = i41 - Integer.MIN_VALUE;
                    } else {
                        hccVar = new hcc(this, ja3Var);
                    }
                } else {
                    hccVar = new hcc(this, ja3Var);
                }
                Object obj21 = hccVar.v;
                int i42 = hccVar.w;
                if (i42 == 0) {
                    d26.N(obj21);
                    yq9 yq9Var11 = new yq9(sg5Var, (byte) 27);
                    hccVar.w = 1;
                    return rg5Var.a(yq9Var11, hccVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i42 == 1) {
                    d26.N(obj21);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                if (ja3Var instanceof vdc) {
                    vdcVar = (vdc) ja3Var;
                    int i43 = vdcVar.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        vdcVar.w = i43 - Integer.MIN_VALUE;
                    } else {
                        vdcVar = new vdc(this, ja3Var);
                    }
                } else {
                    vdcVar = new vdc(this, ja3Var);
                }
                Object obj22 = vdcVar.v;
                int i44 = vdcVar.w;
                if (i44 == 0) {
                    d26.N(obj22);
                    xdc xdcVar = new xdc(sg5Var, b2);
                    vdcVar.w = 1;
                    return rg5Var.a(xdcVar, vdcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i44 == 1) {
                    d26.N(obj22);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                if (ja3Var instanceof hec) {
                    hecVar = (hec) ja3Var;
                    int i45 = hecVar.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        hecVar.w = i45 - Integer.MIN_VALUE;
                    } else {
                        hecVar = new hec(this, ja3Var);
                    }
                } else {
                    hecVar = new hec(this, ja3Var);
                }
                Object obj23 = hecVar.v;
                int i46 = hecVar.w;
                if (i46 == 0) {
                    d26.N(obj23);
                    xdc xdcVar2 = new xdc(sg5Var, b3);
                    hecVar.w = 1;
                    return rg5Var.a(xdcVar2, hecVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i46 == 1) {
                    d26.N(obj23);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                if (ja3Var instanceof mpd) {
                    mpdVar = (mpd) ja3Var;
                    int i47 = mpdVar.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        mpdVar.w = i47 - Integer.MIN_VALUE;
                    } else {
                        mpdVar = new mpd(this, ja3Var);
                    }
                } else {
                    mpdVar = new mpd(this, ja3Var);
                }
                Object obj24 = mpdVar.v;
                int i48 = mpdVar.w;
                if (i48 == 0) {
                    d26.N(obj24);
                    xdc xdcVar3 = new xdc(sg5Var, b4);
                    mpdVar.w = 1;
                    return rg5Var.a(xdcVar3, mpdVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i48 == 1) {
                    d26.N(obj24);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                if (ja3Var instanceof psd) {
                    psdVar = (psd) ja3Var;
                    int i49 = psdVar.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        psdVar.w = i49 - Integer.MIN_VALUE;
                    } else {
                        psdVar = new psd(this, ja3Var);
                    }
                } else {
                    psdVar = new psd(this, ja3Var);
                }
                Object obj25 = psdVar.v;
                int i50 = psdVar.w;
                if (i50 == 0) {
                    d26.N(obj25);
                    xdc xdcVar4 = new xdc(sg5Var, (byte) 11);
                    psdVar.w = 1;
                    return rg5Var.a(xdcVar4, psdVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i50 == 1) {
                    d26.N(obj25);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 25:
                if (ja3Var instanceof i3e) {
                    i3eVar = (i3e) ja3Var;
                    int i51 = i3eVar.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        i3eVar.w = i51 - Integer.MIN_VALUE;
                    } else {
                        i3eVar = new i3e(this, ja3Var);
                    }
                } else {
                    i3eVar = new i3e(this, ja3Var);
                }
                Object obj26 = i3eVar.v;
                int i52 = i3eVar.w;
                if (i52 == 0) {
                    d26.N(obj26);
                    xdc xdcVar5 = new xdc(sg5Var, b5);
                    i3eVar.w = 1;
                    return rg5Var.a(xdcVar5, i3eVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i52 == 1) {
                    d26.N(obj26);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 26:
                if (ja3Var instanceof m3e) {
                    m3eVar = (m3e) ja3Var;
                    int i53 = m3eVar.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        m3eVar.w = i53 - Integer.MIN_VALUE;
                    } else {
                        m3eVar = new m3e(this, ja3Var);
                    }
                } else {
                    m3eVar = new m3e(this, ja3Var);
                }
                Object obj27 = m3eVar.v;
                int i54 = m3eVar.w;
                if (i54 == 0) {
                    d26.N(obj27);
                    xdc xdcVar6 = new xdc(sg5Var, b6);
                    m3eVar.w = 1;
                    return rg5Var.a(xdcVar6, m3eVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i54 == 1) {
                    d26.N(obj27);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                if (ja3Var instanceof cle) {
                    cleVar = (cle) ja3Var;
                    int i55 = cleVar.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        cleVar.w = i55 - Integer.MIN_VALUE;
                    } else {
                        cleVar = new cle(this, ja3Var);
                    }
                } else {
                    cleVar = new cle(this, ja3Var);
                }
                Object obj28 = cleVar.v;
                int i56 = cleVar.w;
                if (i56 == 0) {
                    d26.N(obj28);
                    xdc xdcVar7 = new xdc(sg5Var, b7);
                    cleVar.w = 1;
                    return rg5Var.a(xdcVar7, cleVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i56 == 1) {
                    d26.N(obj28);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 28:
                if (ja3Var instanceof ele) {
                    eleVar = (ele) ja3Var;
                    int i57 = eleVar.w;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        eleVar.w = i57 - Integer.MIN_VALUE;
                    } else {
                        eleVar = new ele(this, ja3Var);
                    }
                } else {
                    eleVar = new ele(this, ja3Var);
                }
                Object obj29 = eleVar.v;
                int i58 = eleVar.w;
                if (i58 == 0) {
                    d26.N(obj29);
                    xdc xdcVar8 = new xdc(sg5Var, b8);
                    eleVar.w = 1;
                    return rg5Var.a(xdcVar8, eleVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i58 == 1) {
                    d26.N(obj29);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof mye) {
                    myeVar = (mye) ja3Var;
                    int i59 = myeVar.w;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        myeVar.w = i59 - Integer.MIN_VALUE;
                    } else {
                        myeVar = new mye(this, ja3Var);
                    }
                } else {
                    myeVar = new mye(this, ja3Var);
                }
                Object obj30 = myeVar.v;
                int i60 = myeVar.w;
                if (i60 == 0) {
                    d26.N(obj30);
                    xdc xdcVar9 = new xdc(sg5Var, b9);
                    myeVar.w = 1;
                    return rg5Var.a(xdcVar9, myeVar) == jc3Var ? jc3Var : woiVar;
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
