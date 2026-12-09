package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nj implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;

    public /* synthetic */ nj(rg5 rg5Var, byte b) {
        this.q = b;
        this.t = rg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:129:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:144:0x0232  */
    /* JADX WARN: Code duplicated, block: B:159:0x026d  */
    /* JADX WARN: Code duplicated, block: B:174:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:204:0x031e  */
    /* JADX WARN: Code duplicated, block: B:219:0x0359  */
    /* JADX WARN: Code duplicated, block: B:234:0x0394  */
    /* JADX WARN: Code duplicated, block: B:249:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:264:0x040a  */
    /* JADX WARN: Code duplicated, block: B:279:0x0445  */
    /* JADX WARN: Code duplicated, block: B:294:0x0480  */
    /* JADX WARN: Code duplicated, block: B:309:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:324:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:339:0x052f  */
    /* JADX WARN: Code duplicated, block: B:354:0x056a  */
    /* JADX WARN: Code duplicated, block: B:369:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:384:0x05dd  */
    /* JADX WARN: Code duplicated, block: B:399:0x0617  */
    /* JADX WARN: Code duplicated, block: B:39:0x0096  */
    /* JADX WARN: Code duplicated, block: B:414:0x0651  */
    /* JADX WARN: Code duplicated, block: B:429:0x068b  */
    /* JADX WARN: Code duplicated, block: B:444:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:69:0x010b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0146  */
    /* JADX WARN: Code duplicated, block: B:99:0x0181  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        lj ljVar;
        oj ojVar;
        qj qjVar;
        sj sjVar;
        uj ujVar;
        u90 u90Var;
        w90 w90Var;
        wa0 wa0Var;
        n51 n51Var;
        p51 p51Var;
        r51 r51Var;
        t51 t51Var;
        l51 l51Var;
        x51 x51Var;
        v51 v51Var;
        z51 z51Var;
        b61 b61Var;
        d61 d61Var;
        f61 f61Var;
        h61 h61Var;
        j61 j61Var;
        l61 l61Var;
        i91 i91Var;
        k91 k91Var;
        m91 m91Var;
        o91 o91Var;
        q91 q91Var;
        s91 s91Var;
        v91 v91Var;
        x91 x91Var;
        byte b = this.q;
        byte b2 = 6;
        byte b3 = 2;
        woi woiVar = woi.a;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b4 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof lj) {
                    ljVar = (lj) ja3Var;
                    int i = ljVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        ljVar.w = i - Integer.MIN_VALUE;
                    } else {
                        ljVar = new lj(this, ja3Var);
                    }
                } else {
                    ljVar = new lj(this, ja3Var);
                }
                Object obj = ljVar.v;
                int i2 = ljVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    e9 e9Var = new e9(sg5Var, b3);
                    ljVar.w = 1;
                    return rg5Var.a(e9Var, ljVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof oj) {
                    ojVar = (oj) ja3Var;
                    int i3 = ojVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        ojVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        ojVar = new oj(this, ja3Var);
                    }
                } else {
                    ojVar = new oj(this, ja3Var);
                }
                Object obj2 = ojVar.v;
                int i4 = ojVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    ed edVar = new ed(sg5Var, b3);
                    ojVar.w = 1;
                    return rg5Var.a(edVar, ojVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof qj) {
                    qjVar = (qj) ja3Var;
                    int i5 = qjVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        qjVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        qjVar = new qj(this, ja3Var);
                    }
                } else {
                    qjVar = new qj(this, ja3Var);
                }
                Object obj3 = qjVar.v;
                int i6 = qjVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    ed edVar2 = new ed(sg5Var, (byte) 3);
                    qjVar.w = 1;
                    return rg5Var.a(edVar2, qjVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof sj) {
                    sjVar = (sj) ja3Var;
                    int i7 = sjVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        sjVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        sjVar = new sj(this, ja3Var);
                    }
                } else {
                    sjVar = new sj(this, ja3Var);
                }
                Object obj4 = sjVar.v;
                int i8 = sjVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    ed edVar3 = new ed(sg5Var, (byte) 4);
                    sjVar.w = 1;
                    return rg5Var.a(edVar3, sjVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof uj) {
                    ujVar = (uj) ja3Var;
                    int i9 = ujVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        ujVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        ujVar = new uj(this, ja3Var);
                    }
                } else {
                    ujVar = new uj(this, ja3Var);
                }
                Object obj5 = ujVar.v;
                int i10 = ujVar.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    ed edVar4 = new ed(sg5Var, (byte) 5);
                    ujVar.w = 1;
                    return rg5Var.a(edVar4, ujVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof u90) {
                    u90Var = (u90) ja3Var;
                    int i11 = u90Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        u90Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        u90Var = new u90(this, ja3Var);
                    }
                } else {
                    u90Var = new u90(this, ja3Var);
                }
                Object obj6 = u90Var.v;
                int i12 = u90Var.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    ed edVar5 = new ed(sg5Var, b2);
                    u90Var.w = 1;
                    return rg5Var.a(edVar5, u90Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof w90) {
                    w90Var = (w90) ja3Var;
                    int i13 = w90Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        w90Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        w90Var = new w90(this, ja3Var);
                    }
                } else {
                    w90Var = new w90(this, ja3Var);
                }
                Object obj7 = w90Var.v;
                int i14 = w90Var.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    ed edVar6 = new ed(sg5Var, (byte) 7);
                    w90Var.w = 1;
                    return rg5Var.a(edVar6, w90Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (ja3Var instanceof wa0) {
                    wa0Var = (wa0) ja3Var;
                    int i15 = wa0Var.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        wa0Var.w = i15 - Integer.MIN_VALUE;
                    } else {
                        wa0Var = new wa0(this, ja3Var);
                    }
                } else {
                    wa0Var = new wa0(this, ja3Var);
                }
                Object obj8 = wa0Var.v;
                int i16 = wa0Var.w;
                if (i16 == 0) {
                    d26.N(obj8);
                    ed edVar7 = new ed(sg5Var, (byte) 9);
                    wa0Var.w = 1;
                    return rg5Var.a(edVar7, wa0Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i16 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (ja3Var instanceof n51) {
                    n51Var = (n51) ja3Var;
                    int i17 = n51Var.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        n51Var.w = i17 - Integer.MIN_VALUE;
                    } else {
                        n51Var = new n51(this, ja3Var);
                    }
                } else {
                    n51Var = new n51(this, ja3Var);
                }
                Object obj9 = n51Var.v;
                int i18 = n51Var.w;
                if (i18 == 0) {
                    d26.N(obj9);
                    ed edVar8 = new ed(sg5Var, (byte) 13);
                    n51Var.w = 1;
                    return rg5Var.a(edVar8, n51Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj9);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (ja3Var instanceof p51) {
                    p51Var = (p51) ja3Var;
                    int i19 = p51Var.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        p51Var.w = i19 - Integer.MIN_VALUE;
                    } else {
                        p51Var = new p51(this, ja3Var);
                    }
                } else {
                    p51Var = new p51(this, ja3Var);
                }
                Object obj10 = p51Var.v;
                int i20 = p51Var.w;
                if (i20 == 0) {
                    d26.N(obj10);
                    ed edVar9 = new ed(sg5Var, (byte) 14);
                    p51Var.w = 1;
                    return rg5Var.a(edVar9, p51Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i20 == 1) {
                    d26.N(obj10);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (ja3Var instanceof r51) {
                    r51Var = (r51) ja3Var;
                    int i21 = r51Var.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        r51Var.w = i21 - Integer.MIN_VALUE;
                    } else {
                        r51Var = new r51(this, ja3Var);
                    }
                } else {
                    r51Var = new r51(this, ja3Var);
                }
                Object obj11 = r51Var.v;
                int i22 = r51Var.w;
                if (i22 == 0) {
                    d26.N(obj11);
                    e9 e9Var2 = new e9(sg5Var, b2);
                    r51Var.w = 1;
                    return rg5Var.a(e9Var2, r51Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i22 == 1) {
                    d26.N(obj11);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (ja3Var instanceof t51) {
                    t51Var = (t51) ja3Var;
                    int i23 = t51Var.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        t51Var.w = i23 - Integer.MIN_VALUE;
                    } else {
                        t51Var = new t51(this, ja3Var);
                    }
                } else {
                    t51Var = new t51(this, ja3Var);
                }
                Object obj12 = t51Var.v;
                int i24 = t51Var.w;
                if (i24 == 0) {
                    d26.N(obj12);
                    ed edVar10 = new ed(sg5Var, (byte) 15);
                    t51Var.w = 1;
                    return rg5Var.a(edVar10, t51Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i24 == 1) {
                    d26.N(obj12);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (ja3Var instanceof l51) {
                    l51Var = (l51) ja3Var;
                    int i25 = l51Var.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        l51Var.w = i25 - Integer.MIN_VALUE;
                    } else {
                        l51Var = new l51(this, ja3Var);
                    }
                } else {
                    l51Var = new l51(this, ja3Var);
                }
                Object obj13 = l51Var.v;
                int i26 = l51Var.w;
                if (i26 == 0) {
                    d26.N(obj13);
                    ed edVar11 = new ed(sg5Var, (byte) 12);
                    l51Var.w = 1;
                    return rg5Var.a(edVar11, l51Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i26 == 1) {
                    d26.N(obj13);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof x51) {
                    x51Var = (x51) ja3Var;
                    int i27 = x51Var.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        x51Var.w = i27 - Integer.MIN_VALUE;
                    } else {
                        x51Var = new x51(this, ja3Var);
                    }
                } else {
                    x51Var = new x51(this, ja3Var);
                }
                Object obj14 = x51Var.v;
                int i28 = x51Var.w;
                if (i28 == 0) {
                    d26.N(obj14);
                    ed edVar12 = new ed(sg5Var, (byte) 17);
                    x51Var.w = 1;
                    return rg5Var.a(edVar12, x51Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i28 == 1) {
                    d26.N(obj14);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (ja3Var instanceof v51) {
                    v51Var = (v51) ja3Var;
                    int i29 = v51Var.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        v51Var.w = i29 - Integer.MIN_VALUE;
                    } else {
                        v51Var = new v51(this, ja3Var);
                    }
                } else {
                    v51Var = new v51(this, ja3Var);
                }
                Object obj15 = v51Var.v;
                int i30 = v51Var.w;
                if (i30 == 0) {
                    d26.N(obj15);
                    ed edVar13 = new ed(sg5Var, (byte) 16);
                    v51Var.w = 1;
                    return rg5Var.a(edVar13, v51Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i30 == 1) {
                    d26.N(obj15);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (ja3Var instanceof z51) {
                    z51Var = (z51) ja3Var;
                    int i31 = z51Var.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        z51Var.w = i31 - Integer.MIN_VALUE;
                    } else {
                        z51Var = new z51(this, ja3Var);
                    }
                } else {
                    z51Var = new z51(this, ja3Var);
                }
                Object obj16 = z51Var.v;
                int i32 = z51Var.w;
                if (i32 == 0) {
                    d26.N(obj16);
                    ed edVar14 = new ed(sg5Var, (byte) 18);
                    z51Var.w = 1;
                    return rg5Var.a(edVar14, z51Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i32 == 1) {
                    d26.N(obj16);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ja3Var instanceof b61) {
                    b61Var = (b61) ja3Var;
                    int i33 = b61Var.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        b61Var.w = i33 - Integer.MIN_VALUE;
                    } else {
                        b61Var = new b61(this, ja3Var);
                    }
                } else {
                    b61Var = new b61(this, ja3Var);
                }
                Object obj17 = b61Var.v;
                int i34 = b61Var.w;
                if (i34 == 0) {
                    d26.N(obj17);
                    ed edVar15 = new ed(sg5Var, (byte) 19);
                    b61Var.w = 1;
                    return rg5Var.a(edVar15, b61Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i34 == 1) {
                    d26.N(obj17);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                if (ja3Var instanceof d61) {
                    d61Var = (d61) ja3Var;
                    int i35 = d61Var.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        d61Var.w = i35 - Integer.MIN_VALUE;
                    } else {
                        d61Var = new d61(this, ja3Var);
                    }
                } else {
                    d61Var = new d61(this, ja3Var);
                }
                Object obj18 = d61Var.v;
                int i36 = d61Var.w;
                if (i36 == 0) {
                    d26.N(obj18);
                    ed edVar16 = new ed(sg5Var, (byte) 20);
                    d61Var.w = 1;
                    return rg5Var.a(edVar16, d61Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i36 == 1) {
                    d26.N(obj18);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                if (ja3Var instanceof f61) {
                    f61Var = (f61) ja3Var;
                    int i37 = f61Var.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        f61Var.w = i37 - Integer.MIN_VALUE;
                    } else {
                        f61Var = new f61(this, ja3Var);
                    }
                } else {
                    f61Var = new f61(this, ja3Var);
                }
                Object obj19 = f61Var.v;
                int i38 = f61Var.w;
                if (i38 == 0) {
                    d26.N(obj19);
                    ed edVar17 = new ed(sg5Var, (byte) 21);
                    f61Var.w = 1;
                    return rg5Var.a(edVar17, f61Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i38 == 1) {
                    d26.N(obj19);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                if (ja3Var instanceof h61) {
                    h61Var = (h61) ja3Var;
                    int i39 = h61Var.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        h61Var.w = i39 - Integer.MIN_VALUE;
                    } else {
                        h61Var = new h61(this, ja3Var);
                    }
                } else {
                    h61Var = new h61(this, ja3Var);
                }
                Object obj20 = h61Var.v;
                int i40 = h61Var.w;
                if (i40 == 0) {
                    d26.N(obj20);
                    ed edVar18 = new ed(sg5Var, (byte) 22);
                    h61Var.w = 1;
                    return rg5Var.a(edVar18, h61Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i40 == 1) {
                    d26.N(obj20);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                if (ja3Var instanceof j61) {
                    j61Var = (j61) ja3Var;
                    int i41 = j61Var.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        j61Var.w = i41 - Integer.MIN_VALUE;
                    } else {
                        j61Var = new j61(this, ja3Var);
                    }
                } else {
                    j61Var = new j61(this, ja3Var);
                }
                Object obj21 = j61Var.v;
                int i42 = j61Var.w;
                if (i42 == 0) {
                    d26.N(obj21);
                    ed edVar19 = new ed(sg5Var, (byte) 23);
                    j61Var.w = 1;
                    return rg5Var.a(edVar19, j61Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i42 == 1) {
                    d26.N(obj21);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                if (ja3Var instanceof l61) {
                    l61Var = (l61) ja3Var;
                    int i43 = l61Var.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        l61Var.w = i43 - Integer.MIN_VALUE;
                    } else {
                        l61Var = new l61(this, ja3Var);
                    }
                } else {
                    l61Var = new l61(this, ja3Var);
                }
                Object obj22 = l61Var.v;
                int i44 = l61Var.w;
                if (i44 == 0) {
                    d26.N(obj22);
                    ed edVar20 = new ed(sg5Var, (byte) 24);
                    l61Var.w = 1;
                    return rg5Var.a(edVar20, l61Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i44 == 1) {
                    d26.N(obj22);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                if (ja3Var instanceof i91) {
                    i91Var = (i91) ja3Var;
                    int i45 = i91Var.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        i91Var.w = i45 - Integer.MIN_VALUE;
                    } else {
                        i91Var = new i91(this, ja3Var);
                    }
                } else {
                    i91Var = new i91(this, ja3Var);
                }
                Object obj23 = i91Var.v;
                int i46 = i91Var.w;
                if (i46 == 0) {
                    d26.N(obj23);
                    ed edVar21 = new ed(sg5Var, (byte) 25);
                    i91Var.w = 1;
                    return rg5Var.a(edVar21, i91Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i46 == 1) {
                    d26.N(obj23);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                if (ja3Var instanceof k91) {
                    k91Var = (k91) ja3Var;
                    int i47 = k91Var.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        k91Var.w = i47 - Integer.MIN_VALUE;
                    } else {
                        k91Var = new k91(this, ja3Var);
                    }
                } else {
                    k91Var = new k91(this, ja3Var);
                }
                Object obj24 = k91Var.v;
                int i48 = k91Var.w;
                if (i48 == 0) {
                    d26.N(obj24);
                    ed edVar22 = new ed(sg5Var, (byte) 26);
                    k91Var.w = 1;
                    return rg5Var.a(edVar22, k91Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i48 == 1) {
                    d26.N(obj24);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                if (ja3Var instanceof m91) {
                    m91Var = (m91) ja3Var;
                    int i49 = m91Var.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        m91Var.w = i49 - Integer.MIN_VALUE;
                    } else {
                        m91Var = new m91(this, ja3Var);
                    }
                } else {
                    m91Var = new m91(this, ja3Var);
                }
                Object obj25 = m91Var.v;
                int i50 = m91Var.w;
                if (i50 == 0) {
                    d26.N(obj25);
                    ed edVar23 = new ed(sg5Var, (byte) 27);
                    m91Var.w = 1;
                    return rg5Var.a(edVar23, m91Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i50 == 1) {
                    d26.N(obj25);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 25:
                if (ja3Var instanceof o91) {
                    o91Var = (o91) ja3Var;
                    int i51 = o91Var.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        o91Var.w = i51 - Integer.MIN_VALUE;
                    } else {
                        o91Var = new o91(this, ja3Var);
                    }
                } else {
                    o91Var = new o91(this, ja3Var);
                }
                Object obj26 = o91Var.v;
                int i52 = o91Var.w;
                if (i52 == 0) {
                    d26.N(obj26);
                    ed edVar24 = new ed(sg5Var, (byte) 28);
                    o91Var.w = 1;
                    return rg5Var.a(edVar24, o91Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i52 == 1) {
                    d26.N(obj26);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 26:
                if (ja3Var instanceof q91) {
                    q91Var = (q91) ja3Var;
                    int i53 = q91Var.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        q91Var.w = i53 - Integer.MIN_VALUE;
                    } else {
                        q91Var = new q91(this, ja3Var);
                    }
                } else {
                    q91Var = new q91(this, ja3Var);
                }
                Object obj27 = q91Var.v;
                int i54 = q91Var.w;
                if (i54 == 0) {
                    d26.N(obj27);
                    ed edVar25 = new ed(sg5Var, (byte) 29);
                    q91Var.w = 1;
                    return rg5Var.a(edVar25, q91Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i54 == 1) {
                    d26.N(obj27);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                if (ja3Var instanceof s91) {
                    s91Var = (s91) ja3Var;
                    int i55 = s91Var.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        s91Var.w = i55 - Integer.MIN_VALUE;
                    } else {
                        s91Var = new s91(this, ja3Var);
                    }
                } else {
                    s91Var = new s91(this, ja3Var);
                }
                Object obj28 = s91Var.v;
                int i56 = s91Var.w;
                if (i56 == 0) {
                    d26.N(obj28);
                    u91 u91Var = new u91(sg5Var, (byte) 0);
                    s91Var.w = 1;
                    return rg5Var.a(u91Var, s91Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i56 == 1) {
                    d26.N(obj28);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 28:
                if (ja3Var instanceof v91) {
                    v91Var = (v91) ja3Var;
                    int i57 = v91Var.w;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        v91Var.w = i57 - Integer.MIN_VALUE;
                    } else {
                        v91Var = new v91(this, ja3Var);
                    }
                } else {
                    v91Var = new v91(this, ja3Var);
                }
                Object obj29 = v91Var.v;
                int i58 = v91Var.w;
                if (i58 == 0) {
                    d26.N(obj29);
                    u91 u91Var2 = new u91(sg5Var, b4);
                    v91Var.w = 1;
                    return rg5Var.a(u91Var2, v91Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i58 == 1) {
                    d26.N(obj29);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof x91) {
                    x91Var = (x91) ja3Var;
                    int i59 = x91Var.w;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        x91Var.w = i59 - Integer.MIN_VALUE;
                    } else {
                        x91Var = new x91(this, ja3Var);
                    }
                } else {
                    x91Var = new x91(this, ja3Var);
                }
                Object obj30 = x91Var.v;
                int i60 = x91Var.w;
                if (i60 == 0) {
                    d26.N(obj30);
                    u91 u91Var3 = new u91(sg5Var, b3);
                    x91Var.w = 1;
                    return rg5Var.a(u91Var3, x91Var) == jc3Var ? jc3Var : woiVar;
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
