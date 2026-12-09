package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class yf7 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ wv0 u;

    public yf7(sg5 sg5Var, wv0 wv0Var) {
        this.q = (byte) 0;
        this.t = sg5Var;
        this.u = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:118:0x0200  */
    /* JADX WARN: Code duplicated, block: B:137:0x0262  */
    /* JADX WARN: Code duplicated, block: B:152:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:173:0x0309  */
    /* JADX WARN: Code duplicated, block: B:191:0x034e  */
    /* JADX WARN: Code duplicated, block: B:209:0x039b  */
    /* JADX WARN: Code duplicated, block: B:227:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:245:0x0449  */
    /* JADX WARN: Code duplicated, block: B:265:0x0494  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:64:0x011c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0168  */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        xf7 xf7Var;
        bc8 bc8Var;
        iog iogVar;
        log logVar;
        tog togVar;
        vog vogVar;
        zog zogVar;
        hpg hpgVar;
        ppg ppgVar;
        tpg tpgVar;
        vpg vpgVar;
        zpg zpgVar;
        dqg dqgVar;
        fqg fqgVar;
        xsg xsgVar;
        byte b = this.q;
        Object obj2 = tp4.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.u;
        sg5 sg5Var = this.t;
        Object obj3 = jc3.q;
        Object ff6Var = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof xf7) {
                    xf7Var = (xf7) ja3Var;
                    int i = xf7Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        xf7Var.w = i - Integer.MIN_VALUE;
                    } else {
                        xf7Var = new xf7(this, ja3Var);
                    }
                } else {
                    xf7Var = new xf7(this, ja3Var);
                }
                Object obj4 = xf7Var.v;
                int i2 = xf7Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                qpb qpbVar = hg7.g;
                Object objC = ((t3a) obj).c(s06.p(wv0Var));
                xf7Var.w = 1;
                return sg5Var.m(objC, xf7Var) == obj3 ? obj3 : woiVar;
            case 1:
                if (ja3Var instanceof bc8) {
                    bc8Var = (bc8) ja3Var;
                    int i3 = bc8Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        bc8Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        bc8Var = new bc8(this, ja3Var);
                    }
                } else {
                    bc8Var = new bc8(this, ja3Var);
                }
                Object obj5 = bc8Var.v;
                int i4 = bc8Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                String str = (String) ((t3a) obj).c(vc8.b(wv0Var));
                if (str != null && !xcg.X0(str)) {
                    ff6Var = str;
                }
                bc8Var.w = 1;
                return sg5Var.m(ff6Var, bc8Var) == obj3 ? obj3 : woiVar;
            case 2:
                if (ja3Var instanceof iog) {
                    iogVar = (iog) ja3Var;
                    int i5 = iogVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        iogVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        iogVar = new iog(this, ja3Var);
                    }
                } else {
                    iogVar = new iog(this, ja3Var);
                }
                Object obj6 = iogVar.v;
                int i6 = iogVar.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                Integer num = (Integer) ((t3a) obj).c(zsg.p(wv0Var));
                Object num2 = new Integer(num != null ? num.intValue() : 0);
                iogVar.w = 1;
                return sg5Var.m(num2, iogVar) == obj3 ? obj3 : woiVar;
            case 3:
                if (ja3Var instanceof log) {
                    logVar = (log) ja3Var;
                    int i7 = logVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        logVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        logVar = new log(this, ja3Var);
                    }
                } else {
                    logVar = new log(this, ja3Var);
                }
                Object obj7 = logVar.v;
                int i8 = logVar.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj7);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj7);
                t3a t3aVar = (t3a) obj;
                Integer num3 = (Integer) t3aVar.c(zsg.y(wv0Var));
                ff6Var = num3 != null ? new ff6(num3.intValue(), (String) t3aVar.c(zsg.z(wv0Var)), (String) t3aVar.c(zsg.w(wv0Var))) : null;
                logVar.w = 1;
                return sg5Var.m(ff6Var, logVar) == obj3 ? obj3 : woiVar;
            case 4:
                if (ja3Var instanceof tog) {
                    togVar = (tog) ja3Var;
                    int i9 = togVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        togVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        togVar = new tog(this, ja3Var);
                    }
                } else {
                    togVar = new tog(this, ja3Var);
                }
                Object obj8 = togVar.v;
                int i10 = togVar.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj8);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj8);
                Integer num4 = (Integer) ((t3a) obj).c(zsg.L(wv0Var));
                Object num5 = new Integer(num4 != null ? num4.intValue() : 0);
                togVar.w = 1;
                return sg5Var.m(num5, togVar) == obj3 ? obj3 : woiVar;
            case 5:
                if (ja3Var instanceof vog) {
                    vogVar = (vog) ja3Var;
                    int i11 = vogVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        vogVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        vogVar = new vog(this, ja3Var);
                    }
                } else {
                    vogVar = new vog(this, ja3Var);
                }
                Object obj9 = vogVar.v;
                int i12 = vogVar.w;
                if (i12 != 0) {
                    if (i12 == 1) {
                        d26.N(obj9);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj9);
                Object obj10 = (Set) ((t3a) obj).c(zsg.N(wv0Var));
                if (obj10 != null) {
                    obj2 = obj10;
                }
                vogVar.w = 1;
                return sg5Var.m(obj2, vogVar) == obj3 ? obj3 : woiVar;
            case 6:
                if (ja3Var instanceof zog) {
                    zogVar = (zog) ja3Var;
                    int i13 = zogVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        zogVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        zogVar = new zog(this, ja3Var);
                    }
                } else {
                    zogVar = new zog(this, ja3Var);
                }
                Object obj11 = zogVar.v;
                int i14 = zogVar.w;
                if (i14 != 0) {
                    if (i14 == 1) {
                        d26.N(obj11);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj11);
                t3a t3aVar2 = (t3a) obj;
                Object obj12 = (Set) t3aVar2.c(zsg.S(wv0Var));
                if (obj12 != null) {
                    obj2 = obj12;
                }
                Long l = (Long) t3aVar2.c(zsg.T(wv0Var));
                Object k3bVar = new k3b(obj2, new Long(l != null ? l.longValue() : 0L));
                zogVar.w = 1;
                return sg5Var.m(k3bVar, zogVar) == obj3 ? obj3 : woiVar;
            case 7:
                if (ja3Var instanceof hpg) {
                    hpgVar = (hpg) ja3Var;
                    int i15 = hpgVar.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        hpgVar.w = i15 - Integer.MIN_VALUE;
                    } else {
                        hpgVar = new hpg(this, ja3Var);
                    }
                } else {
                    hpgVar = new hpg(this, ja3Var);
                }
                Object obj13 = hpgVar.v;
                int i16 = hpgVar.w;
                if (i16 != 0) {
                    if (i16 == 1) {
                        d26.N(obj13);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj13);
                qpb qpbVar2 = zsg.p;
                Object objJ = tb2.j((t3a) obj, bjb.p("watermarks_owner_slug_", wv0Var.name()));
                hpgVar.w = 1;
                return sg5Var.m(objJ, hpgVar) == obj3 ? obj3 : woiVar;
            case 8:
                if (ja3Var instanceof ppg) {
                    ppgVar = (ppg) ja3Var;
                    int i17 = ppgVar.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        ppgVar.w = i17 - Integer.MIN_VALUE;
                    } else {
                        ppgVar = new ppg(this, ja3Var);
                    }
                } else {
                    ppgVar = new ppg(this, ja3Var);
                }
                Object obj14 = ppgVar.v;
                int i18 = ppgVar.w;
                if (i18 != 0) {
                    if (i18 == 1) {
                        d26.N(obj14);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj14);
                qpb qpbVar3 = zsg.p;
                wv0Var.getClass();
                String lowerCase = wv0Var.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Boolean bool = (Boolean) tb2.j((t3a) obj, lowerCase.concat("_instant_sync"));
                Object objValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
                ppgVar.w = 1;
                return sg5Var.m(objValueOf, ppgVar) == obj3 ? obj3 : woiVar;
            case 9:
                if (ja3Var instanceof tpg) {
                    tpgVar = (tpg) ja3Var;
                    int i19 = tpgVar.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        tpgVar.w = i19 - Integer.MIN_VALUE;
                    } else {
                        tpgVar = new tpg(this, ja3Var);
                    }
                } else {
                    tpgVar = new tpg(this, ja3Var);
                }
                Object obj15 = tpgVar.v;
                int i20 = tpgVar.w;
                if (i20 != 0) {
                    if (i20 == 1) {
                        d26.N(obj15);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj15);
                Boolean bool2 = (Boolean) ((t3a) obj).c(zsg.q(wv0Var));
                Object objValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                tpgVar.w = 1;
                return sg5Var.m(objValueOf2, tpgVar) == obj3 ? obj3 : woiVar;
            case 10:
                if (ja3Var instanceof vpg) {
                    vpgVar = (vpg) ja3Var;
                    int i21 = vpgVar.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        vpgVar.w = i21 - Integer.MIN_VALUE;
                    } else {
                        vpgVar = new vpg(this, ja3Var);
                    }
                } else {
                    vpgVar = new vpg(this, ja3Var);
                }
                Object obj16 = vpgVar.v;
                int i22 = vpgVar.w;
                if (i22 != 0) {
                    if (i22 == 1) {
                        d26.N(obj16);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj16);
                Boolean bool3 = (Boolean) ((t3a) obj).c(zsg.x(wv0Var));
                Object objValueOf3 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
                vpgVar.w = 1;
                return sg5Var.m(objValueOf3, vpgVar) == obj3 ? obj3 : woiVar;
            case 11:
                if (ja3Var instanceof zpg) {
                    zpgVar = (zpg) ja3Var;
                    int i23 = zpgVar.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        zpgVar.w = i23 - Integer.MIN_VALUE;
                    } else {
                        zpgVar = new zpg(this, ja3Var);
                    }
                } else {
                    zpgVar = new zpg(this, ja3Var);
                }
                Object obj17 = zpgVar.v;
                int i24 = zpgVar.w;
                if (i24 != 0) {
                    if (i24 == 1) {
                        d26.N(obj17);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj17);
                Boolean bool4 = (Boolean) ((t3a) obj).c(zsg.M(wv0Var));
                Object objValueOf4 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false);
                zpgVar.w = 1;
                return sg5Var.m(objValueOf4, zpgVar) == obj3 ? obj3 : woiVar;
            case 12:
                if (ja3Var instanceof dqg) {
                    dqgVar = (dqg) ja3Var;
                    int i25 = dqgVar.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        dqgVar.w = i25 - Integer.MIN_VALUE;
                    } else {
                        dqgVar = new dqg(this, ja3Var);
                    }
                } else {
                    dqgVar = new dqg(this, ja3Var);
                }
                Object obj18 = dqgVar.v;
                int i26 = dqgVar.w;
                if (i26 != 0) {
                    if (i26 == 1) {
                        d26.N(obj18);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj18);
                qpb qpbVar4 = zsg.p;
                Long l2 = (Long) tb2.j((t3a) obj, bjb.p("last_sync_at_", wv0Var.name()));
                Object l3 = new Long(l2 != null ? l2.longValue() : 0L);
                dqgVar.w = 1;
                return sg5Var.m(l3, dqgVar) == obj3 ? obj3 : woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof fqg) {
                    fqgVar = (fqg) ja3Var;
                    int i27 = fqgVar.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        fqgVar.w = i27 - Integer.MIN_VALUE;
                    } else {
                        fqgVar = new fqg(this, ja3Var);
                    }
                } else {
                    fqgVar = new fqg(this, ja3Var);
                }
                Object obj19 = fqgVar.v;
                int i28 = fqgVar.w;
                if (i28 != 0) {
                    if (i28 == 1) {
                        d26.N(obj19);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj19);
                Boolean bool5 = (Boolean) ((t3a) obj).c(zsg.I(wv0Var));
                Object objValueOf5 = Boolean.valueOf(bool5 != null ? bool5.booleanValue() : false);
                fqgVar.w = 1;
                return sg5Var.m(objValueOf5, fqgVar) == obj3 ? obj3 : woiVar;
            default:
                if (ja3Var instanceof xsg) {
                    xsgVar = (xsg) ja3Var;
                    int i29 = xsgVar.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        xsgVar.w = i29 - Integer.MIN_VALUE;
                    } else {
                        xsgVar = new xsg(this, ja3Var);
                    }
                } else {
                    xsgVar = new xsg(this, ja3Var);
                }
                Object obj20 = xsgVar.v;
                int i30 = xsgVar.w;
                if (i30 != 0) {
                    if (i30 == 1) {
                        d26.N(obj20);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj20);
                Boolean bool6 = (Boolean) ((t3a) obj).c(zsg.z0(wv0Var));
                Object objValueOf6 = Boolean.valueOf(bool6 != null ? bool6.booleanValue() : true);
                xsgVar.w = 1;
                return sg5Var.m(objValueOf6, xsgVar) == obj3 ? obj3 : woiVar;
        }
    }

    public /* synthetic */ yf7(sg5 sg5Var, Object obj, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = wv0Var;
    }
}
