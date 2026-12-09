package defpackage;

import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class d87 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ wv0 u;

    public /* synthetic */ d87(sg5 sg5Var, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:130:0x0247  */
    /* JADX WARN: Code duplicated, block: B:148:0x0284  */
    /* JADX WARN: Code duplicated, block: B:163:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:178:0x0302  */
    /* JADX WARN: Code duplicated, block: B:193:0x033d  */
    /* JADX WARN: Code duplicated, block: B:213:0x038a  */
    /* JADX WARN: Code duplicated, block: B:228:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:28:0x007b  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:61:0x0115  */
    /* JADX WARN: Code duplicated, block: B:79:0x0160  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        c87 c87Var;
        ec8 ec8Var;
        gc8 gc8Var;
        pya pyaVar;
        jub jubVar;
        mub mubVar;
        the theVar;
        zng zngVar;
        gog gogVar;
        nog nogVar;
        rog rogVar;
        jpg jpgVar;
        xpg xpgVar;
        iqg iqgVar;
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.u;
        sg5 sg5Var = this.t;
        Object obj2 = jc3.q;
        Object obj3 = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof c87) {
                    c87Var = (c87) ja3Var;
                    int i = c87Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c87Var.w = i - Integer.MIN_VALUE;
                    } else {
                        c87Var = new c87(this, ja3Var);
                    }
                } else {
                    c87Var = new c87(this, ja3Var);
                }
                Object obj4 = c87Var.v;
                int i2 = c87Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                Boolean bool = (Boolean) obj;
                bool.getClass();
                Object k3bVar = new k3b(wv0Var, bool);
                c87Var.w = 1;
                return sg5Var.m(k3bVar, c87Var) == obj2 ? obj2 : woiVar;
            case 1:
                if (ja3Var instanceof ec8) {
                    ec8Var = (ec8) ja3Var;
                    int i3 = ec8Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        ec8Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        ec8Var = new ec8(this, ja3Var);
                    }
                } else {
                    ec8Var = new ec8(this, ja3Var);
                }
                Object obj5 = ec8Var.v;
                int i4 = ec8Var.w;
                if (i4 == 0) {
                    d26.N(obj5);
                    Object objL = gq4.L((String) ((t3a) obj).c(vc8.d(wv0Var)));
                    ec8Var.w = 1;
                    return sg5Var.m(objL, ec8Var) == obj2 ? obj2 : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof gc8) {
                    gc8Var = (gc8) ja3Var;
                    int i5 = gc8Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        gc8Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        gc8Var = new gc8(this, ja3Var);
                    }
                } else {
                    gc8Var = new gc8(this, ja3Var);
                }
                Object obj6 = gc8Var.v;
                int i6 = gc8Var.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                ArrayList arrayList = vc8.j;
                String str = (String) tb2.j((t3a) obj, ul8.T(wv0Var, "local_profile_avatar_recipe"));
                if (str != null && !xcg.X0(str)) {
                    obj3 = str;
                }
                gc8Var.w = 1;
                return sg5Var.m(obj3, gc8Var) == obj2 ? obj2 : woiVar;
            case 3:
                if (ja3Var instanceof pya) {
                    pyaVar = (pya) ja3Var;
                    int i7 = pyaVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        pyaVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        pyaVar = new pya(this, ja3Var);
                    }
                } else {
                    pyaVar = new pya(this, ja3Var);
                }
                Object obj7 = pyaVar.v;
                int i8 = pyaVar.w;
                if (i8 == 0) {
                    d26.N(obj7);
                    Object k3bVar2 = new k3b(wv0Var, (dub) obj);
                    pyaVar.w = 1;
                    return sg5Var.m(k3bVar2, pyaVar) == obj2 ? obj2 : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof jub) {
                    jubVar = (jub) ja3Var;
                    int i9 = jubVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        jubVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        jubVar = new jub(this, ja3Var);
                    }
                } else {
                    jubVar = new jub(this, ja3Var);
                }
                Object obj8 = jubVar.v;
                int i10 = jubVar.w;
                if (i10 == 0) {
                    d26.N(obj8);
                    Object objC = pub.c((t3a) obj, wv0Var);
                    jubVar.w = 1;
                    return sg5Var.m(objC, jubVar) == obj2 ? obj2 : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof mub) {
                    mubVar = (mub) ja3Var;
                    int i11 = mubVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        mubVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        mubVar = new mub(this, ja3Var);
                    }
                } else {
                    mubVar = new mub(this, ja3Var);
                }
                Object obj9 = mubVar.v;
                int i12 = mubVar.w;
                if (i12 == 0) {
                    d26.N(obj9);
                    Object objL2 = gq4.L((String) ((t3a) obj).c(pub.d(wv0Var)));
                    mubVar.w = 1;
                    return sg5Var.m(objL2, mubVar) == obj2 ? obj2 : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj9);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof the) {
                    theVar = (the) ja3Var;
                    int i13 = theVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        theVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        theVar = new the(this, ja3Var);
                    }
                } else {
                    theVar = new the(this, ja3Var);
                }
                Object obj10 = theVar.v;
                int i14 = theVar.w;
                if (i14 != 0) {
                    if (i14 == 1) {
                        d26.N(obj10);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj10);
                if (!((Boolean) obj).booleanValue()) {
                    wv0Var = null;
                }
                theVar.w = 1;
                return sg5Var.m(wv0Var, theVar) == obj2 ? obj2 : woiVar;
            case 7:
                if (ja3Var instanceof zng) {
                    zngVar = (zng) ja3Var;
                    int i15 = zngVar.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        zngVar.w = i15 - Integer.MIN_VALUE;
                    } else {
                        zngVar = new zng(this, ja3Var);
                    }
                } else {
                    zngVar = new zng(this, ja3Var);
                }
                Object obj11 = zngVar.v;
                int i16 = zngVar.w;
                if (i16 != 0) {
                    if (i16 == 1) {
                        d26.N(obj11);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj11);
                qpb qpbVar = zsg.p;
                wv0Var.getClass();
                String lowerCase = wv0Var.name().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                Boolean bool2 = (Boolean) tb2.j((t3a) obj, lowerCase.concat("_copy_activity"));
                Object objValueOf = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                zngVar.w = 1;
                return sg5Var.m(objValueOf, zngVar) == obj2 ? obj2 : woiVar;
            case 8:
                if (ja3Var instanceof gog) {
                    gogVar = (gog) ja3Var;
                    int i17 = gogVar.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        gogVar.w = i17 - Integer.MIN_VALUE;
                    } else {
                        gogVar = new gog(this, ja3Var);
                    }
                } else {
                    gogVar = new gog(this, ja3Var);
                }
                Object obj12 = gogVar.v;
                int i18 = gogVar.w;
                if (i18 == 0) {
                    d26.N(obj12);
                    Object objC2 = ((t3a) obj).c(zsg.n(wv0Var));
                    gogVar.w = 1;
                    return sg5Var.m(objC2, gogVar) == obj2 ? obj2 : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj12);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 9:
                if (ja3Var instanceof nog) {
                    nogVar = (nog) ja3Var;
                    int i19 = nogVar.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        nogVar.w = i19 - Integer.MIN_VALUE;
                    } else {
                        nogVar = new nog(this, ja3Var);
                    }
                } else {
                    nogVar = new nog(this, ja3Var);
                }
                Object obj13 = nogVar.v;
                int i20 = nogVar.w;
                if (i20 != 0) {
                    if (i20 == 1) {
                        d26.N(obj13);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj13);
                Integer num = (Integer) ((t3a) obj).c(zsg.v(wv0Var));
                Object num2 = new Integer(num != null ? num.intValue() : 0);
                nogVar.w = 1;
                return sg5Var.m(num2, nogVar) == obj2 ? obj2 : woiVar;
            case 10:
                if (ja3Var instanceof rog) {
                    rogVar = (rog) ja3Var;
                    int i21 = rogVar.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        rogVar.w = i21 - Integer.MIN_VALUE;
                    } else {
                        rogVar = new rog(this, ja3Var);
                    }
                } else {
                    rogVar = new rog(this, ja3Var);
                }
                Object obj14 = rogVar.v;
                int i22 = rogVar.w;
                if (i22 != 0) {
                    if (i22 == 1) {
                        d26.N(obj14);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj14);
                Integer num3 = (Integer) ((t3a) obj).c(zsg.K(wv0Var));
                Object num4 = new Integer(num3 != null ? num3.intValue() : 0);
                rogVar.w = 1;
                return sg5Var.m(num4, rogVar) == obj2 ? obj2 : woiVar;
            case 11:
                if (ja3Var instanceof jpg) {
                    jpgVar = (jpg) ja3Var;
                    int i23 = jpgVar.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        jpgVar.w = i23 - Integer.MIN_VALUE;
                    } else {
                        jpgVar = new jpg(this, ja3Var);
                    }
                } else {
                    jpgVar = new jpg(this, ja3Var);
                }
                Object obj15 = jpgVar.v;
                int i24 = jpgVar.w;
                if (i24 != 0) {
                    if (i24 == 1) {
                        d26.N(obj15);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj15);
                Boolean bool3 = (Boolean) ((t3a) obj).c(zsg.A(wv0Var));
                Object objValueOf2 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
                jpgVar.w = 1;
                return sg5Var.m(objValueOf2, jpgVar) == obj2 ? obj2 : woiVar;
            case 12:
                if (ja3Var instanceof xpg) {
                    xpgVar = (xpg) ja3Var;
                    int i25 = xpgVar.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        xpgVar.w = i25 - Integer.MIN_VALUE;
                    } else {
                        xpgVar = new xpg(this, ja3Var);
                    }
                } else {
                    xpgVar = new xpg(this, ja3Var);
                }
                Object obj16 = xpgVar.v;
                int i26 = xpgVar.w;
                if (i26 != 0) {
                    if (i26 == 1) {
                        d26.N(obj16);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj16);
                qpb qpbVar2 = zsg.p;
                Object objValueOf3 = Boolean.valueOf(e77.i(tb2.j((t3a) obj, bjb.p("local_library_seen_", wv0Var.name())), Boolean.TRUE));
                xpgVar.w = 1;
                return sg5Var.m(objValueOf3, xpgVar) == obj2 ? obj2 : woiVar;
            default:
                if (ja3Var instanceof iqg) {
                    iqgVar = (iqg) ja3Var;
                    int i27 = iqgVar.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        iqgVar.w = i27 - Integer.MIN_VALUE;
                    } else {
                        iqgVar = new iqg(this, ja3Var);
                    }
                } else {
                    iqgVar = new iqg(this, ja3Var);
                }
                Object obj17 = iqgVar.v;
                int i28 = iqgVar.w;
                if (i28 != 0) {
                    if (i28 == 1) {
                        d26.N(obj17);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj17);
                qpb qpbVar3 = zsg.p;
                Long l = (Long) tb2.j((t3a) obj, bjb.p("pull_before_seed_armed_at_", wv0Var.name()));
                Object l2 = new Long(l != null ? l.longValue() : 0L);
                iqgVar.w = 1;
                return sg5Var.m(l2, iqgVar) == obj2 ? obj2 : woiVar;
        }
    }

    public /* synthetic */ d87(sg5 sg5Var, Object obj, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = wv0Var;
    }
}
