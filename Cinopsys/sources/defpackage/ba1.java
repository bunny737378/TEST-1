package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class ba1 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;

    public /* synthetic */ ba1(rg5 rg5Var, byte b) {
        this.q = b;
        this.t = rg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x018b  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:137:0x0200  */
    /* JADX WARN: Code duplicated, block: B:153:0x023a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0274  */
    /* JADX WARN: Code duplicated, block: B:185:0x02af  */
    /* JADX WARN: Code duplicated, block: B:201:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:225:0x0346  */
    /* JADX WARN: Code duplicated, block: B:241:0x0382  */
    /* JADX WARN: Code duplicated, block: B:257:0x03be  */
    /* JADX WARN: Code duplicated, block: B:25:0x0065  */
    /* JADX WARN: Code duplicated, block: B:273:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:289:0x0436  */
    /* JADX WARN: Code duplicated, block: B:305:0x0472  */
    /* JADX WARN: Code duplicated, block: B:321:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:337:0x04ea  */
    /* JADX WARN: Code duplicated, block: B:353:0x0526  */
    /* JADX WARN: Code duplicated, block: B:369:0x0562  */
    /* JADX WARN: Code duplicated, block: B:385:0x059e  */
    /* JADX WARN: Code duplicated, block: B:401:0x05d8  */
    /* JADX WARN: Code duplicated, block: B:417:0x0612  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:433:0x064e  */
    /* JADX WARN: Code duplicated, block: B:449:0x0688  */
    /* JADX WARN: Code duplicated, block: B:57:0x00db  */
    /* JADX WARN: Code duplicated, block: B:73:0x0116  */
    /* JADX WARN: Code duplicated, block: B:89:0x0151  */
    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        z91 z91Var;
        l72 l72Var;
        jd3 jd3Var;
        ld3 ld3Var;
        eb4 eb4Var;
        gb4 gb4Var;
        cb4 cb4Var;
        ib4 ib4Var;
        kb4 kb4Var;
        mb4 mb4Var;
        ob4 ob4Var;
        qb4 qb4Var;
        sb4 sb4Var;
        ub4 ub4Var;
        wb4 wb4Var;
        uh6 uh6Var;
        wh6 wh6Var;
        g57 g57Var;
        j57 j57Var;
        l57 l57Var;
        n57 n57Var;
        o77 o77Var;
        q77 q77Var;
        dg7 dg7Var;
        fg7 fg7Var;
        tf9 tf9Var;
        vf9 vf9Var;
        xf9 xf9Var;
        byte b = this.q;
        byte b2 = 17;
        byte b3 = 2;
        byte b4 = 3;
        byte b5 = 5;
        byte b6 = 12;
        byte b7 = 1;
        woi woiVar = woi.a;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof z91) {
                    z91Var = (z91) ja3Var;
                    int i = z91Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        z91Var.w = i - Integer.MIN_VALUE;
                    } else {
                        z91Var = new z91(this, ja3Var);
                    }
                } else {
                    z91Var = new z91(this, ja3Var);
                }
                Object obj = z91Var.v;
                int i2 = z91Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    u91 u91Var = new u91(sg5Var, b4);
                    z91Var.w = 1;
                    if (rg5Var.a(u91Var, z91Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 1:
                if (ja3Var instanceof l72) {
                    l72Var = (l72) ja3Var;
                    int i3 = l72Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        l72Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        l72Var = new l72(this, ja3Var);
                    }
                } else {
                    l72Var = new l72(this, ja3Var);
                }
                Object obj2 = l72Var.v;
                int i4 = l72Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    u91 u91Var2 = new u91(sg5Var, b5);
                    l72Var.w = 1;
                    if (rg5Var.a(u91Var2, l72Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i4 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj2);
                }
                return woiVar;
            case 2:
                if (ja3Var instanceof jd3) {
                    jd3Var = (jd3) ja3Var;
                    int i5 = jd3Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        jd3Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        jd3Var = new jd3(this, ja3Var);
                    }
                } else {
                    jd3Var = new jd3(this, ja3Var);
                }
                Object obj3 = jd3Var.v;
                int i6 = jd3Var.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    u91 u91Var3 = new u91(sg5Var, (byte) 11);
                    jd3Var.w = 1;
                    if (rg5Var.a(u91Var3, jd3Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i6 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj3);
                }
                return woiVar;
            case 3:
                if (ja3Var instanceof ld3) {
                    ld3Var = (ld3) ja3Var;
                    int i7 = ld3Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        ld3Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        ld3Var = new ld3(this, ja3Var);
                    }
                } else {
                    ld3Var = new ld3(this, ja3Var);
                }
                Object obj4 = ld3Var.v;
                int i8 = ld3Var.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    u91 u91Var4 = new u91(sg5Var, b6);
                    ld3Var.w = 1;
                    if (rg5Var.a(u91Var4, ld3Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i8 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj4);
                }
                return woiVar;
            case 4:
                if (ja3Var instanceof eb4) {
                    eb4Var = (eb4) ja3Var;
                    int i9 = eb4Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        eb4Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        eb4Var = new eb4(this, ja3Var);
                    }
                } else {
                    eb4Var = new eb4(this, ja3Var);
                }
                Object obj5 = eb4Var.v;
                int i10 = eb4Var.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    u91 u91Var5 = new u91(sg5Var, b2);
                    eb4Var.w = 1;
                    if (rg5Var.a(u91Var5, eb4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i10 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj5);
                }
                return woiVar;
            case 5:
                if (ja3Var instanceof gb4) {
                    gb4Var = (gb4) ja3Var;
                    int i11 = gb4Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        gb4Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        gb4Var = new gb4(this, ja3Var);
                    }
                } else {
                    gb4Var = new gb4(this, ja3Var);
                }
                Object obj6 = gb4Var.v;
                int i12 = gb4Var.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    u91 u91Var6 = new u91(sg5Var, (byte) 18);
                    gb4Var.w = 1;
                    if (rg5Var.a(u91Var6, gb4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i12 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj6);
                }
                return woiVar;
            case 6:
                if (ja3Var instanceof cb4) {
                    cb4Var = (cb4) ja3Var;
                    int i13 = cb4Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        cb4Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        cb4Var = new cb4(this, ja3Var);
                    }
                } else {
                    cb4Var = new cb4(this, ja3Var);
                }
                Object obj7 = cb4Var.v;
                int i14 = cb4Var.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    u91 u91Var7 = new u91(sg5Var, (byte) 16);
                    cb4Var.w = 1;
                    if (rg5Var.a(u91Var7, cb4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i14 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj7);
                }
                return woiVar;
            case 7:
                if (ja3Var instanceof ib4) {
                    ib4Var = (ib4) ja3Var;
                    int i15 = ib4Var.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        ib4Var.w = i15 - Integer.MIN_VALUE;
                    } else {
                        ib4Var = new ib4(this, ja3Var);
                    }
                } else {
                    ib4Var = new ib4(this, ja3Var);
                }
                Object obj8 = ib4Var.v;
                int i16 = ib4Var.w;
                if (i16 == 0) {
                    d26.N(obj8);
                    u91 u91Var8 = new u91(sg5Var, (byte) 19);
                    ib4Var.w = 1;
                    if (rg5Var.a(u91Var8, ib4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i16 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj8);
                }
                return woiVar;
            case 8:
                if (ja3Var instanceof kb4) {
                    kb4Var = (kb4) ja3Var;
                    int i17 = kb4Var.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        kb4Var.w = i17 - Integer.MIN_VALUE;
                    } else {
                        kb4Var = new kb4(this, ja3Var);
                    }
                } else {
                    kb4Var = new kb4(this, ja3Var);
                }
                Object obj9 = kb4Var.v;
                int i18 = kb4Var.w;
                if (i18 == 0) {
                    d26.N(obj9);
                    u91 u91Var9 = new u91(sg5Var, (byte) 20);
                    kb4Var.w = 1;
                    if (rg5Var.a(u91Var9, kb4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i18 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj9);
                }
                return woiVar;
            case 9:
                if (ja3Var instanceof mb4) {
                    mb4Var = (mb4) ja3Var;
                    int i19 = mb4Var.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        mb4Var.w = i19 - Integer.MIN_VALUE;
                    } else {
                        mb4Var = new mb4(this, ja3Var);
                    }
                } else {
                    mb4Var = new mb4(this, ja3Var);
                }
                Object obj10 = mb4Var.v;
                int i20 = mb4Var.w;
                if (i20 == 0) {
                    d26.N(obj10);
                    u91 u91Var10 = new u91(sg5Var, (byte) 21);
                    mb4Var.w = 1;
                    if (rg5Var.a(u91Var10, mb4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i20 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj10);
                }
                return woiVar;
            case 10:
                if (ja3Var instanceof ob4) {
                    ob4Var = (ob4) ja3Var;
                    int i21 = ob4Var.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        ob4Var.w = i21 - Integer.MIN_VALUE;
                    } else {
                        ob4Var = new ob4(this, ja3Var);
                    }
                } else {
                    ob4Var = new ob4(this, ja3Var);
                }
                Object obj11 = ob4Var.v;
                int i22 = ob4Var.w;
                if (i22 == 0) {
                    d26.N(obj11);
                    u91 u91Var11 = new u91(sg5Var, (byte) 22);
                    ob4Var.w = 1;
                    if (rg5Var.a(u91Var11, ob4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i22 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj11);
                }
                return woiVar;
            case 11:
                if (ja3Var instanceof qb4) {
                    qb4Var = (qb4) ja3Var;
                    int i23 = qb4Var.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        qb4Var.w = i23 - Integer.MIN_VALUE;
                    } else {
                        qb4Var = new qb4(this, ja3Var);
                    }
                } else {
                    qb4Var = new qb4(this, ja3Var);
                }
                Object obj12 = qb4Var.v;
                int i24 = qb4Var.w;
                if (i24 == 0) {
                    d26.N(obj12);
                    u91 u91Var12 = new u91(sg5Var, (byte) 23);
                    qb4Var.w = 1;
                    if (rg5Var.a(u91Var12, qb4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i24 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj12);
                }
                return woiVar;
            case 12:
                if (ja3Var instanceof sb4) {
                    sb4Var = (sb4) ja3Var;
                    int i25 = sb4Var.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        sb4Var.w = i25 - Integer.MIN_VALUE;
                    } else {
                        sb4Var = new sb4(this, ja3Var);
                    }
                } else {
                    sb4Var = new sb4(this, ja3Var);
                }
                Object obj13 = sb4Var.v;
                int i26 = sb4Var.w;
                if (i26 == 0) {
                    d26.N(obj13);
                    u91 u91Var13 = new u91(sg5Var, (byte) 24);
                    sb4Var.w = 1;
                    if (rg5Var.a(u91Var13, sb4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i26 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj13);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof ub4) {
                    ub4Var = (ub4) ja3Var;
                    int i27 = ub4Var.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        ub4Var.w = i27 - Integer.MIN_VALUE;
                    } else {
                        ub4Var = new ub4(this, ja3Var);
                    }
                } else {
                    ub4Var = new ub4(this, ja3Var);
                }
                Object obj14 = ub4Var.v;
                int i28 = ub4Var.w;
                if (i28 == 0) {
                    d26.N(obj14);
                    u91 u91Var14 = new u91(sg5Var, (byte) 25);
                    ub4Var.w = 1;
                    if (rg5Var.a(u91Var14, ub4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i28 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj14);
                }
                return woiVar;
            case 14:
                if (ja3Var instanceof wb4) {
                    wb4Var = (wb4) ja3Var;
                    int i29 = wb4Var.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        wb4Var.w = i29 - Integer.MIN_VALUE;
                    } else {
                        wb4Var = new wb4(this, ja3Var);
                    }
                } else {
                    wb4Var = new wb4(this, ja3Var);
                }
                Object obj15 = wb4Var.v;
                int i30 = wb4Var.w;
                if (i30 == 0) {
                    d26.N(obj15);
                    u91 u91Var15 = new u91(sg5Var, (byte) 26);
                    wb4Var.w = 1;
                    if (rg5Var.a(u91Var15, wb4Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i30 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj15);
                }
                return woiVar;
            case 15:
                Object objA = rg5Var.a(new b83((Serializable) new m1d(), sg5Var, b3), ja3Var);
                return objA == jc3Var ? objA : woiVar;
            case 16:
                Object objA2 = rg5Var.a(new u91(sg5Var, (byte) 27), ja3Var);
                return objA2 == jc3Var ? objA2 : woiVar;
            case 17:
                if (ja3Var instanceof uh6) {
                    uh6Var = (uh6) ja3Var;
                    int i31 = uh6Var.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        uh6Var.w = i31 - Integer.MIN_VALUE;
                    } else {
                        uh6Var = new uh6(this, ja3Var);
                    }
                } else {
                    uh6Var = new uh6(this, ja3Var);
                }
                Object obj16 = uh6Var.v;
                int i32 = uh6Var.w;
                if (i32 == 0) {
                    d26.N(obj16);
                    e9 e9Var = new e9(sg5Var, b2);
                    uh6Var.w = 1;
                    if (rg5Var.a(e9Var, uh6Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i32 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj16);
                }
                return woiVar;
            case 18:
                if (ja3Var instanceof wh6) {
                    wh6Var = (wh6) ja3Var;
                    int i33 = wh6Var.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        wh6Var.w = i33 - Integer.MIN_VALUE;
                    } else {
                        wh6Var = new wh6(this, ja3Var);
                    }
                } else {
                    wh6Var = new wh6(this, ja3Var);
                }
                Object obj17 = wh6Var.v;
                int i34 = wh6Var.w;
                if (i34 == 0) {
                    d26.N(obj17);
                    u91 u91Var16 = new u91(sg5Var, (byte) 28);
                    wh6Var.w = 1;
                    if (rg5Var.a(u91Var16, wh6Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i34 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj17);
                }
                return woiVar;
            case 19:
                if (ja3Var instanceof g57) {
                    g57Var = (g57) ja3Var;
                    int i35 = g57Var.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        g57Var.w = i35 - Integer.MIN_VALUE;
                    } else {
                        g57Var = new g57(this, ja3Var);
                    }
                } else {
                    g57Var = new g57(this, ja3Var);
                }
                Object obj18 = g57Var.v;
                int i36 = g57Var.w;
                if (i36 == 0) {
                    d26.N(obj18);
                    i57 i57Var = new i57(sg5Var, (byte) 0);
                    g57Var.w = 1;
                    if (rg5Var.a(i57Var, g57Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i36 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj18);
                }
                return woiVar;
            case 20:
                if (ja3Var instanceof j57) {
                    j57Var = (j57) ja3Var;
                    int i37 = j57Var.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        j57Var.w = i37 - Integer.MIN_VALUE;
                    } else {
                        j57Var = new j57(this, ja3Var);
                    }
                } else {
                    j57Var = new j57(this, ja3Var);
                }
                Object obj19 = j57Var.v;
                int i38 = j57Var.w;
                if (i38 == 0) {
                    d26.N(obj19);
                    i57 i57Var2 = new i57(sg5Var, b7);
                    j57Var.w = 1;
                    if (rg5Var.a(i57Var2, j57Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i38 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj19);
                }
                return woiVar;
            case 21:
                if (ja3Var instanceof l57) {
                    l57Var = (l57) ja3Var;
                    int i39 = l57Var.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        l57Var.w = i39 - Integer.MIN_VALUE;
                    } else {
                        l57Var = new l57(this, ja3Var);
                    }
                } else {
                    l57Var = new l57(this, ja3Var);
                }
                Object obj20 = l57Var.v;
                int i40 = l57Var.w;
                if (i40 == 0) {
                    d26.N(obj20);
                    i57 i57Var3 = new i57(sg5Var, b3);
                    l57Var.w = 1;
                    if (rg5Var.a(i57Var3, l57Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i40 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj20);
                }
                return woiVar;
            case 22:
                if (ja3Var instanceof n57) {
                    n57Var = (n57) ja3Var;
                    int i41 = n57Var.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        n57Var.w = i41 - Integer.MIN_VALUE;
                    } else {
                        n57Var = new n57(this, ja3Var);
                    }
                } else {
                    n57Var = new n57(this, ja3Var);
                }
                Object obj21 = n57Var.v;
                int i42 = n57Var.w;
                if (i42 == 0) {
                    d26.N(obj21);
                    i57 i57Var4 = new i57(sg5Var, b4);
                    n57Var.w = 1;
                    if (rg5Var.a(i57Var4, n57Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i42 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj21);
                }
                return woiVar;
            case 23:
                if (ja3Var instanceof o77) {
                    o77Var = (o77) ja3Var;
                    int i43 = o77Var.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        o77Var.w = i43 - Integer.MIN_VALUE;
                    } else {
                        o77Var = new o77(this, ja3Var);
                    }
                } else {
                    o77Var = new o77(this, ja3Var);
                }
                Object obj22 = o77Var.v;
                int i44 = o77Var.w;
                if (i44 == 0) {
                    d26.N(obj22);
                    i57 i57Var5 = new i57(sg5Var, (byte) 4);
                    o77Var.w = 1;
                    if (rg5Var.a(i57Var5, o77Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i44 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj22);
                }
                return woiVar;
            case 24:
                if (ja3Var instanceof q77) {
                    q77Var = (q77) ja3Var;
                    int i45 = q77Var.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        q77Var.w = i45 - Integer.MIN_VALUE;
                    } else {
                        q77Var = new q77(this, ja3Var);
                    }
                } else {
                    q77Var = new q77(this, ja3Var);
                }
                Object obj23 = q77Var.v;
                int i46 = q77Var.w;
                if (i46 == 0) {
                    d26.N(obj23);
                    i57 i57Var6 = new i57(sg5Var, b5);
                    q77Var.w = 1;
                    if (rg5Var.a(i57Var6, q77Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i46 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj23);
                }
                return woiVar;
            case 25:
                if (ja3Var instanceof dg7) {
                    dg7Var = (dg7) ja3Var;
                    int i47 = dg7Var.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        dg7Var.w = i47 - Integer.MIN_VALUE;
                    } else {
                        dg7Var = new dg7(this, ja3Var);
                    }
                } else {
                    dg7Var = new dg7(this, ja3Var);
                }
                Object obj24 = dg7Var.v;
                int i48 = dg7Var.w;
                if (i48 == 0) {
                    d26.N(obj24);
                    i57 i57Var7 = new i57(sg5Var, (byte) 6);
                    dg7Var.w = 1;
                    if (rg5Var.a(i57Var7, dg7Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i48 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj24);
                }
                return woiVar;
            case 26:
                if (ja3Var instanceof fg7) {
                    fg7Var = (fg7) ja3Var;
                    int i49 = fg7Var.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        fg7Var.w = i49 - Integer.MIN_VALUE;
                    } else {
                        fg7Var = new fg7(this, ja3Var);
                    }
                } else {
                    fg7Var = new fg7(this, ja3Var);
                }
                Object obj25 = fg7Var.v;
                int i50 = fg7Var.w;
                if (i50 == 0) {
                    d26.N(obj25);
                    i57 i57Var8 = new i57(sg5Var, (byte) 7);
                    fg7Var.w = 1;
                    if (rg5Var.a(i57Var8, fg7Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i50 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj25);
                }
                return woiVar;
            case 27:
                if (ja3Var instanceof tf9) {
                    tf9Var = (tf9) ja3Var;
                    int i51 = tf9Var.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        tf9Var.w = i51 - Integer.MIN_VALUE;
                    } else {
                        tf9Var = new tf9(this, ja3Var);
                    }
                } else {
                    tf9Var = new tf9(this, ja3Var);
                }
                Object obj26 = tf9Var.v;
                int i52 = tf9Var.w;
                if (i52 == 0) {
                    d26.N(obj26);
                    i57 i57Var9 = new i57(sg5Var, b6);
                    tf9Var.w = 1;
                    if (rg5Var.a(i57Var9, tf9Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i52 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj26);
                }
                return woiVar;
            case 28:
                if (ja3Var instanceof vf9) {
                    vf9Var = (vf9) ja3Var;
                    int i53 = vf9Var.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        vf9Var.w = i53 - Integer.MIN_VALUE;
                    } else {
                        vf9Var = new vf9(this, ja3Var);
                    }
                } else {
                    vf9Var = new vf9(this, ja3Var);
                }
                Object obj27 = vf9Var.v;
                int i54 = vf9Var.w;
                if (i54 == 0) {
                    d26.N(obj27);
                    i57 i57Var10 = new i57(sg5Var, (byte) 13);
                    vf9Var.w = 1;
                    if (rg5Var.a(i57Var10, vf9Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i54 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj27);
                }
                return woiVar;
            default:
                if (ja3Var instanceof xf9) {
                    xf9Var = (xf9) ja3Var;
                    int i55 = xf9Var.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        xf9Var.w = i55 - Integer.MIN_VALUE;
                    } else {
                        xf9Var = new xf9(this, ja3Var);
                    }
                } else {
                    xf9Var = new xf9(this, ja3Var);
                }
                Object obj28 = xf9Var.v;
                int i56 = xf9Var.w;
                if (i56 == 0) {
                    d26.N(obj28);
                    i57 i57Var11 = new i57(sg5Var, (byte) 14);
                    xf9Var.w = 1;
                    if (rg5Var.a(i57Var11, xf9Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i56 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj28);
                }
                return woiVar;
        }
    }
}
