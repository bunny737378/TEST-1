package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p28 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ c83 t;

    public /* synthetic */ p28(c83 c83Var, byte b) {
        this.q = b;
        this.t = c83Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:144:0x0238  */
    /* JADX WARN: Code duplicated, block: B:159:0x0271  */
    /* JADX WARN: Code duplicated, block: B:174:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:189:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:204:0x031d  */
    /* JADX WARN: Code duplicated, block: B:219:0x0356  */
    /* JADX WARN: Code duplicated, block: B:234:0x0390  */
    /* JADX WARN: Code duplicated, block: B:249:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:264:0x0404  */
    /* JADX WARN: Code duplicated, block: B:279:0x043f  */
    /* JADX WARN: Code duplicated, block: B:294:0x047a  */
    /* JADX WARN: Code duplicated, block: B:309:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x0119  */
    /* JADX WARN: Code duplicated, block: B:84:0x0152  */
    /* JADX WARN: Code duplicated, block: B:99:0x018b  */
    /* JADX WARN: Code duplicated, block: B:9:0x0031  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        n28 n28Var;
        t28 t28Var;
        b38 b38Var;
        ke9 ke9Var;
        me9 me9Var;
        se9 se9Var;
        cfa cfaVar;
        vwb vwbVar;
        lmc lmcVar;
        jwc jwcVar;
        lwc lwcVar;
        owc owcVar;
        cxc cxcVar;
        k3e k3eVar;
        gbg gbgVar;
        puh puhVar;
        a5j a5jVar;
        d5j d5jVar;
        f5j f5jVar;
        l5j l5jVar;
        g0k g0kVar;
        byte b = this.q;
        byte b2 = 21;
        byte b3 = 26;
        byte b4 = 6;
        byte b5 = 7;
        byte b6 = 8;
        byte b7 = 9;
        woi woiVar = woi.a;
        c83 c83Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof n28) {
                    n28Var = (n28) ja3Var;
                    int i = n28Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        n28Var.w = i - Integer.MIN_VALUE;
                    } else {
                        n28Var = new n28(this, ja3Var);
                    }
                } else {
                    n28Var = new n28(this, ja3Var);
                }
                Object obj = n28Var.v;
                int i2 = n28Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    e9 e9Var = new e9(sg5Var, (byte) 20);
                    n28Var.w = 1;
                    return c83Var.a(e9Var, n28Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof t28) {
                    t28Var = (t28) ja3Var;
                    int i3 = t28Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        t28Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        t28Var = new t28(this, ja3Var);
                    }
                } else {
                    t28Var = new t28(this, ja3Var);
                }
                Object obj2 = t28Var.v;
                int i4 = t28Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    e9 e9Var2 = new e9(sg5Var, b2);
                    t28Var.w = 1;
                    return c83Var.a(e9Var2, t28Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof b38) {
                    b38Var = (b38) ja3Var;
                    int i5 = b38Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        b38Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        b38Var = new b38(this, ja3Var);
                    }
                } else {
                    b38Var = new b38(this, ja3Var);
                }
                Object obj3 = b38Var.v;
                int i6 = b38Var.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    e9 e9Var3 = new e9(sg5Var, (byte) 22);
                    b38Var.w = 1;
                    return c83Var.a(e9Var3, b38Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof ke9) {
                    ke9Var = (ke9) ja3Var;
                    int i7 = ke9Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        ke9Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        ke9Var = new ke9(this, ja3Var);
                    }
                } else {
                    ke9Var = new ke9(this, ja3Var);
                }
                Object obj4 = ke9Var.v;
                int i8 = ke9Var.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    e9 e9Var4 = new e9(sg5Var, (byte) 24);
                    ke9Var.w = 1;
                    return c83Var.a(e9Var4, ke9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof me9) {
                    me9Var = (me9) ja3Var;
                    int i9 = me9Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        me9Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        me9Var = new me9(this, ja3Var);
                    }
                } else {
                    me9Var = new me9(this, ja3Var);
                }
                Object obj5 = me9Var.v;
                int i10 = me9Var.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    e9 e9Var5 = new e9(sg5Var, (byte) 25);
                    me9Var.w = 1;
                    return c83Var.a(e9Var5, me9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof se9) {
                    se9Var = (se9) ja3Var;
                    int i11 = se9Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        se9Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        se9Var = new se9(this, ja3Var);
                    }
                } else {
                    se9Var = new se9(this, ja3Var);
                }
                Object obj6 = se9Var.v;
                int i12 = se9Var.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    e9 e9Var6 = new e9(sg5Var, b3);
                    se9Var.w = 1;
                    return c83Var.a(e9Var6, se9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof cfa) {
                    cfaVar = (cfa) ja3Var;
                    int i13 = cfaVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        cfaVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        cfaVar = new cfa(this, ja3Var);
                    }
                } else {
                    cfaVar = new cfa(this, ja3Var);
                }
                Object obj7 = cfaVar.v;
                int i14 = cfaVar.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    yq9 yq9Var = new yq9(sg5Var, (byte) 3);
                    cfaVar.w = 1;
                    return c83Var.a(yq9Var, cfaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (ja3Var instanceof vwb) {
                    vwbVar = (vwb) ja3Var;
                    int i15 = vwbVar.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        vwbVar.w = i15 - Integer.MIN_VALUE;
                    } else {
                        vwbVar = new vwb(this, ja3Var);
                    }
                } else {
                    vwbVar = new vwb(this, ja3Var);
                }
                Object obj8 = vwbVar.v;
                int i16 = vwbVar.w;
                if (i16 == 0) {
                    d26.N(obj8);
                    yq9 yq9Var2 = new yq9(sg5Var, b2);
                    vwbVar.w = 1;
                    return c83Var.a(yq9Var2, vwbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i16 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                if (ja3Var instanceof lmc) {
                    lmcVar = (lmc) ja3Var;
                    int i17 = lmcVar.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        lmcVar.w = i17 - Integer.MIN_VALUE;
                    } else {
                        lmcVar = new lmc(this, ja3Var);
                    }
                } else {
                    lmcVar = new lmc(this, ja3Var);
                }
                Object obj9 = lmcVar.v;
                int i18 = lmcVar.w;
                if (i18 == 0) {
                    d26.N(obj9);
                    xdc xdcVar = new xdc(sg5Var, (byte) 5);
                    lmcVar.w = 1;
                    return c83Var.a(xdcVar, lmcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj9);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (ja3Var instanceof jwc) {
                    jwcVar = (jwc) ja3Var;
                    int i19 = jwcVar.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        jwcVar.w = i19 - Integer.MIN_VALUE;
                    } else {
                        jwcVar = new jwc(this, ja3Var);
                    }
                } else {
                    jwcVar = new jwc(this, ja3Var);
                }
                Object obj10 = jwcVar.v;
                int i20 = jwcVar.w;
                if (i20 == 0) {
                    d26.N(obj10);
                    xdc xdcVar2 = new xdc(sg5Var, b4);
                    jwcVar.w = 1;
                    return c83Var.a(xdcVar2, jwcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i20 == 1) {
                    d26.N(obj10);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (ja3Var instanceof lwc) {
                    lwcVar = (lwc) ja3Var;
                    int i21 = lwcVar.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        lwcVar.w = i21 - Integer.MIN_VALUE;
                    } else {
                        lwcVar = new lwc(this, ja3Var);
                    }
                } else {
                    lwcVar = new lwc(this, ja3Var);
                }
                Object obj11 = lwcVar.v;
                int i22 = lwcVar.w;
                if (i22 == 0) {
                    d26.N(obj11);
                    xdc xdcVar3 = new xdc(sg5Var, b5);
                    lwcVar.w = 1;
                    return c83Var.a(xdcVar3, lwcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i22 == 1) {
                    d26.N(obj11);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (ja3Var instanceof owc) {
                    owcVar = (owc) ja3Var;
                    int i23 = owcVar.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        owcVar.w = i23 - Integer.MIN_VALUE;
                    } else {
                        owcVar = new owc(this, ja3Var);
                    }
                } else {
                    owcVar = new owc(this, ja3Var);
                }
                Object obj12 = owcVar.v;
                int i24 = owcVar.w;
                if (i24 == 0) {
                    d26.N(obj12);
                    xdc xdcVar4 = new xdc(sg5Var, b6);
                    owcVar.w = 1;
                    return c83Var.a(xdcVar4, owcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i24 == 1) {
                    d26.N(obj12);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (ja3Var instanceof cxc) {
                    cxcVar = (cxc) ja3Var;
                    int i25 = cxcVar.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        cxcVar.w = i25 - Integer.MIN_VALUE;
                    } else {
                        cxcVar = new cxc(this, ja3Var);
                    }
                } else {
                    cxcVar = new cxc(this, ja3Var);
                }
                Object obj13 = cxcVar.v;
                int i26 = cxcVar.w;
                if (i26 == 0) {
                    d26.N(obj13);
                    xdc xdcVar5 = new xdc(sg5Var, b7);
                    cxcVar.w = 1;
                    return c83Var.a(xdcVar5, cxcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i26 == 1) {
                    d26.N(obj13);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof k3e) {
                    k3eVar = (k3e) ja3Var;
                    int i27 = k3eVar.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        k3eVar.w = i27 - Integer.MIN_VALUE;
                    } else {
                        k3eVar = new k3e(this, ja3Var);
                    }
                } else {
                    k3eVar = new k3e(this, ja3Var);
                }
                Object obj14 = k3eVar.v;
                int i28 = k3eVar.w;
                if (i28 == 0) {
                    d26.N(obj14);
                    xdc xdcVar6 = new xdc(sg5Var, (byte) 16);
                    k3eVar.w = 1;
                    return c83Var.a(xdcVar6, k3eVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i28 == 1) {
                    d26.N(obj14);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (ja3Var instanceof gbg) {
                    gbgVar = (gbg) ja3Var;
                    int i29 = gbgVar.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        gbgVar.w = i29 - Integer.MIN_VALUE;
                    } else {
                        gbgVar = new gbg(this, ja3Var);
                    }
                } else {
                    gbgVar = new gbg(this, ja3Var);
                }
                Object obj15 = gbgVar.v;
                int i30 = gbgVar.w;
                if (i30 == 0) {
                    d26.N(obj15);
                    xdc xdcVar7 = new xdc(sg5Var, b3);
                    gbgVar.w = 1;
                    return c83Var.a(xdcVar7, gbgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i30 == 1) {
                    d26.N(obj15);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (ja3Var instanceof puh) {
                    puhVar = (puh) ja3Var;
                    int i31 = puhVar.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        puhVar.w = i31 - Integer.MIN_VALUE;
                    } else {
                        puhVar = new puh(this, ja3Var);
                    }
                } else {
                    puhVar = new puh(this, ja3Var);
                }
                Object obj16 = puhVar.v;
                int i32 = puhVar.w;
                if (i32 == 0) {
                    d26.N(obj16);
                    dsg dsgVar = new dsg(sg5Var, b4);
                    puhVar.w = 1;
                    return c83Var.a(dsgVar, puhVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i32 == 1) {
                    d26.N(obj16);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ja3Var instanceof a5j) {
                    a5jVar = (a5j) ja3Var;
                    int i33 = a5jVar.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        a5jVar.w = i33 - Integer.MIN_VALUE;
                    } else {
                        a5jVar = new a5j(this, ja3Var);
                    }
                } else {
                    a5jVar = new a5j(this, ja3Var);
                }
                Object obj17 = a5jVar.v;
                int i34 = a5jVar.w;
                if (i34 == 0) {
                    d26.N(obj17);
                    dsg dsgVar2 = new dsg(sg5Var, b5);
                    a5jVar.w = 1;
                    return c83Var.a(dsgVar2, a5jVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i34 == 1) {
                    d26.N(obj17);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                if (ja3Var instanceof d5j) {
                    d5jVar = (d5j) ja3Var;
                    int i35 = d5jVar.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        d5jVar.w = i35 - Integer.MIN_VALUE;
                    } else {
                        d5jVar = new d5j(this, ja3Var);
                    }
                } else {
                    d5jVar = new d5j(this, ja3Var);
                }
                Object obj18 = d5jVar.v;
                int i36 = d5jVar.w;
                if (i36 == 0) {
                    d26.N(obj18);
                    dsg dsgVar3 = new dsg(sg5Var, b6);
                    d5jVar.w = 1;
                    return c83Var.a(dsgVar3, d5jVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i36 == 1) {
                    d26.N(obj18);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                if (ja3Var instanceof f5j) {
                    f5jVar = (f5j) ja3Var;
                    int i37 = f5jVar.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        f5jVar.w = i37 - Integer.MIN_VALUE;
                    } else {
                        f5jVar = new f5j(this, ja3Var);
                    }
                } else {
                    f5jVar = new f5j(this, ja3Var);
                }
                Object obj19 = f5jVar.v;
                int i38 = f5jVar.w;
                if (i38 == 0) {
                    d26.N(obj19);
                    dsg dsgVar4 = new dsg(sg5Var, b7);
                    f5jVar.w = 1;
                    return c83Var.a(dsgVar4, f5jVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i38 == 1) {
                    d26.N(obj19);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                if (ja3Var instanceof l5j) {
                    l5jVar = (l5j) ja3Var;
                    int i39 = l5jVar.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        l5jVar.w = i39 - Integer.MIN_VALUE;
                    } else {
                        l5jVar = new l5j(this, ja3Var);
                    }
                } else {
                    l5jVar = new l5j(this, ja3Var);
                }
                Object obj20 = l5jVar.v;
                int i40 = l5jVar.w;
                if (i40 == 0) {
                    d26.N(obj20);
                    dsg dsgVar5 = new dsg(sg5Var, (byte) 12);
                    l5jVar.w = 1;
                    return c83Var.a(dsgVar5, l5jVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i40 == 1) {
                    d26.N(obj20);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof g0k) {
                    g0kVar = (g0k) ja3Var;
                    int i41 = g0kVar.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        g0kVar.w = i41 - Integer.MIN_VALUE;
                    } else {
                        g0kVar = new g0k(this, ja3Var);
                    }
                } else {
                    g0kVar = new g0k(this, ja3Var);
                }
                Object obj21 = g0kVar.v;
                int i42 = g0kVar.w;
                if (i42 == 0) {
                    d26.N(obj21);
                    dsg dsgVar6 = new dsg(sg5Var, (byte) 14);
                    g0kVar.w = 1;
                    return c83Var.a(dsgVar6, g0kVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i42 == 1) {
                    d26.N(obj21);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
