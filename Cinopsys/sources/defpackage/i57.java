package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class i57 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;

    public /* synthetic */ i57(sg5 sg5Var, byte b) {
        this.q = b;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:135:0x024a  */
    /* JADX WARN: Code duplicated, block: B:150:0x0284  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:180:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:195:0x0338  */
    /* JADX WARN: Code duplicated, block: B:210:0x0372  */
    /* JADX WARN: Code duplicated, block: B:225:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:240:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:255:0x0420  */
    /* JADX WARN: Code duplicated, block: B:270:0x045a  */
    /* JADX WARN: Code duplicated, block: B:285:0x0494  */
    /* JADX WARN: Code duplicated, block: B:300:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:315:0x0508  */
    /* JADX WARN: Code duplicated, block: B:344:0x0576  */
    /* JADX WARN: Code duplicated, block: B:359:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:376:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:391:0x0632  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:406:0x0677  */
    /* JADX WARN: Code duplicated, block: B:421:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:443:0x0710  */
    /* JADX WARN: Code duplicated, block: B:461:0x0758  */
    /* JADX WARN: Code duplicated, block: B:479:0x07a0  */
    /* JADX WARN: Code duplicated, block: B:497:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:69:0x0111  */
    /* JADX WARN: Code duplicated, block: B:91:0x017c  */
    /* JADX WARN: Code duplicated, block: B:9:0x0029  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        h57 h57Var;
        k57 k57Var;
        m57 m57Var;
        o57 o57Var;
        p77 p77Var;
        r77 r77Var;
        eg7 eg7Var;
        gg7 gg7Var;
        i88 i88Var;
        c59 c59Var;
        ge9 ge9Var;
        sf9 sf9Var;
        uf9 uf9Var;
        wf9 wf9Var;
        yf9 yf9Var;
        ag9 ag9Var;
        dg9 dg9Var;
        fg9 fg9Var;
        hg9 hg9Var;
        jg9 jg9Var;
        lg9 lg9Var;
        ng9 ng9Var;
        pg9 pg9Var;
        rg9 rg9Var;
        tg9 tg9Var;
        vg9 vg9Var;
        bh9 bh9Var;
        dh9 dh9Var;
        fh9 fh9Var;
        hh9 hh9Var;
        byte b = this.q;
        ya6 ya6Var = kb0.v;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof h57) {
                    h57Var = (h57) ja3Var;
                    int i = h57Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        h57Var.w = i - Integer.MIN_VALUE;
                    } else {
                        h57Var = new h57(this, ja3Var);
                    }
                } else {
                    h57Var = new h57(this, ja3Var);
                }
                Object obj2 = h57Var.v;
                int i2 = h57Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                Boolean bool = (Boolean) ((t3a) obj).c(p57.f);
                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                h57Var.w = 1;
                return sg5Var.m(boolValueOf, h57Var) == jc3Var ? jc3Var : woiVar;
            case 1:
                if (ja3Var instanceof k57) {
                    k57Var = (k57) ja3Var;
                    int i3 = k57Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        k57Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        k57Var = new k57(this, ja3Var);
                    }
                } else {
                    k57Var = new k57(this, ja3Var);
                }
                Object obj3 = k57Var.v;
                int i4 = k57Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                Boolean bool2 = (Boolean) ((t3a) obj).c(p57.g);
                Boolean boolValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                k57Var.w = 1;
                return sg5Var.m(boolValueOf2, k57Var) == jc3Var ? jc3Var : woiVar;
            case 2:
                if (ja3Var instanceof m57) {
                    m57Var = (m57) ja3Var;
                    int i5 = m57Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        m57Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        m57Var = new m57(this, ja3Var);
                    }
                } else {
                    m57Var = new m57(this, ja3Var);
                }
                Object obj4 = m57Var.v;
                int i6 = m57Var.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                Boolean bool3 = (Boolean) ((t3a) obj).c(p57.h);
                Boolean boolValueOf3 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
                m57Var.w = 1;
                return sg5Var.m(boolValueOf3, m57Var) == jc3Var ? jc3Var : woiVar;
            case 3:
                if (ja3Var instanceof o57) {
                    o57Var = (o57) ja3Var;
                    int i7 = o57Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        o57Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        o57Var = new o57(this, ja3Var);
                    }
                } else {
                    o57Var = new o57(this, ja3Var);
                }
                Object obj5 = o57Var.v;
                int i8 = o57Var.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                Boolean bool4 = (Boolean) ((t3a) obj).c(p57.i);
                Boolean boolValueOf4 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false);
                o57Var.w = 1;
                return sg5Var.m(boolValueOf4, o57Var) == jc3Var ? jc3Var : woiVar;
            case 4:
                if (ja3Var instanceof p77) {
                    p77Var = (p77) ja3Var;
                    int i9 = p77Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        p77Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        p77Var = new p77(this, ja3Var);
                    }
                } else {
                    p77Var = new p77(this, ja3Var);
                }
                Object obj6 = p77Var.v;
                int i10 = p77Var.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                t3a t3aVar = (t3a) obj;
                Object objC = t3aVar.c(s77.d);
                Boolean bool5 = Boolean.TRUE;
                Boolean boolValueOf5 = Boolean.valueOf(e77.i(objC, bool5) || e77.i(t3aVar.c(s77.e), bool5) || t3aVar.c(s77.f) != null);
                p77Var.w = 1;
                return sg5Var.m(boolValueOf5, p77Var) == jc3Var ? jc3Var : woiVar;
            case 5:
                if (ja3Var instanceof r77) {
                    r77Var = (r77) ja3Var;
                    int i11 = r77Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        r77Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        r77Var = new r77(this, ja3Var);
                    }
                } else {
                    r77Var = new r77(this, ja3Var);
                }
                Object obj7 = r77Var.v;
                int i12 = r77Var.w;
                if (i12 == 0) {
                    d26.N(obj7);
                    Object objC2 = ((t3a) obj).c(s77.g);
                    r77Var.w = 1;
                    return sg5Var.m(objC2, r77Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof eg7) {
                    eg7Var = (eg7) ja3Var;
                    int i13 = eg7Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        eg7Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        eg7Var = new eg7(this, ja3Var);
                    }
                } else {
                    eg7Var = new eg7(this, ja3Var);
                }
                Object obj8 = eg7Var.v;
                int i14 = eg7Var.w;
                if (i14 != 0) {
                    if (i14 == 1) {
                        d26.N(obj8);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj8);
                String str = (String) ((t3a) obj).c(hg7.g);
                ya6Var.getClass();
                kb0 kb0VarD = ya6.d(str);
                eg7Var.w = 1;
                return sg5Var.m(kb0VarD, eg7Var) == jc3Var ? jc3Var : woiVar;
            case 7:
                if (ja3Var instanceof gg7) {
                    gg7Var = (gg7) ja3Var;
                    int i15 = gg7Var.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        gg7Var.w = i15 - Integer.MIN_VALUE;
                    } else {
                        gg7Var = new gg7(this, ja3Var);
                    }
                } else {
                    gg7Var = new gg7(this, ja3Var);
                }
                Object obj9 = gg7Var.v;
                int i16 = gg7Var.w;
                if (i16 != 0) {
                    if (i16 == 1) {
                        d26.N(obj9);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj9);
                String str2 = (String) ((t3a) obj).c(hg7.g);
                ya6Var.getClass();
                kb0 kb0VarD2 = ya6.d(str2);
                gg7Var.w = 1;
                return sg5Var.m(kb0VarD2, gg7Var) == jc3Var ? jc3Var : woiVar;
            case 8:
                if (ja3Var instanceof i88) {
                    i88Var = (i88) ja3Var;
                    int i17 = i88Var.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        i88Var.w = i17 - Integer.MIN_VALUE;
                    } else {
                        i88Var = new i88(this, ja3Var);
                    }
                } else {
                    i88Var = new i88(this, ja3Var);
                }
                Object obj10 = i88Var.v;
                int i18 = i88Var.w;
                if (i18 != 0) {
                    if (i18 == 1) {
                        d26.N(obj10);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj10);
                if (((Number) obj).intValue() < 0) {
                    return woiVar;
                }
                i88Var.w = 1;
                return sg5Var.m(obj, i88Var) == jc3Var ? jc3Var : woiVar;
            case 9:
                if (ja3Var instanceof c59) {
                    c59Var = (c59) ja3Var;
                    int i19 = c59Var.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        c59Var.w = i19 - Integer.MIN_VALUE;
                    } else {
                        c59Var = new c59(this, ja3Var);
                    }
                } else {
                    c59Var = new c59(this, ja3Var);
                }
                Object obj11 = c59Var.v;
                int i20 = c59Var.w;
                if (i20 == 0) {
                    d26.N(obj11);
                    Set setD1 = ql2.D1((List) obj);
                    c59Var.w = 1;
                    return sg5Var.m(setD1, c59Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i20 == 1) {
                    d26.N(obj11);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (ja3Var instanceof ge9) {
                    ge9Var = (ge9) ja3Var;
                    int i21 = ge9Var.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        ge9Var.w = i21 - Integer.MIN_VALUE;
                    } else {
                        ge9Var = new ge9(this, ja3Var);
                    }
                } else {
                    ge9Var = new ge9(this, ja3Var);
                }
                Object obj12 = ge9Var.v;
                int i22 = ge9Var.w;
                if (i22 != 0) {
                    if (i22 == 1) {
                        d26.N(obj12);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj12);
                List<n0a> list = (List) obj;
                int iQ = kk8.Q(rl2.t0(list, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                for (n0a n0aVar : list) {
                    d3j d3jVar = n0aVar.h;
                    linkedHashMap.put(n0aVar.b, d3jVar == d3j.u ? jsh.v : d3jVar == d3j.t ? jsh.t : jsh.q);
                }
                ge9Var.w = 1;
                return sg5Var.m(linkedHashMap, ge9Var) == jc3Var ? jc3Var : woiVar;
            case 11:
                if (ja3Var instanceof sf9) {
                    sf9Var = (sf9) ja3Var;
                    int i23 = sf9Var.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        sf9Var.w = i23 - Integer.MIN_VALUE;
                    } else {
                        sf9Var = new sf9(this, ja3Var);
                    }
                } else {
                    sf9Var = new sf9(this, ja3Var);
                }
                Object obj13 = sf9Var.v;
                int i24 = sf9Var.w;
                if (i24 == 0) {
                    d26.N(obj13);
                    tdb tdbVarL0 = ayc.l0((Map) obj);
                    sf9Var.w = 1;
                    return sg5Var.m(tdbVarL0, sf9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i24 == 1) {
                    d26.N(obj13);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 12:
                if (ja3Var instanceof uf9) {
                    uf9Var = (uf9) ja3Var;
                    int i25 = uf9Var.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        uf9Var.w = i25 - Integer.MIN_VALUE;
                    } else {
                        uf9Var = new uf9(this, ja3Var);
                    }
                } else {
                    uf9Var = new uf9(this, ja3Var);
                }
                Object obj14 = uf9Var.v;
                int i26 = uf9Var.w;
                if (i26 == 0) {
                    d26.N(obj14);
                    deb debVarM0 = ayc.m0((List) obj);
                    uf9Var.w = 1;
                    return sg5Var.m(debVarM0, uf9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i26 == 1) {
                    d26.N(obj14);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof wf9) {
                    wf9Var = (wf9) ja3Var;
                    int i27 = wf9Var.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        wf9Var.w = i27 - Integer.MIN_VALUE;
                    } else {
                        wf9Var = new wf9(this, ja3Var);
                    }
                } else {
                    wf9Var = new wf9(this, ja3Var);
                }
                Object obj15 = wf9Var.v;
                int i28 = wf9Var.w;
                if (i28 == 0) {
                    d26.N(obj15);
                    deb debVarM1 = ayc.m0((List) obj);
                    wf9Var.w = 1;
                    return sg5Var.m(debVarM1, wf9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i28 == 1) {
                    d26.N(obj15);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (ja3Var instanceof yf9) {
                    yf9Var = (yf9) ja3Var;
                    int i29 = yf9Var.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        yf9Var.w = i29 - Integer.MIN_VALUE;
                    } else {
                        yf9Var = new yf9(this, ja3Var);
                    }
                } else {
                    yf9Var = new yf9(this, ja3Var);
                }
                Object obj16 = yf9Var.v;
                int i30 = yf9Var.w;
                if (i30 == 0) {
                    d26.N(obj16);
                    deb debVarM2 = ayc.m0((List) obj);
                    yf9Var.w = 1;
                    return sg5Var.m(debVarM2, yf9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i30 == 1) {
                    d26.N(obj16);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (ja3Var instanceof ag9) {
                    ag9Var = (ag9) ja3Var;
                    int i31 = ag9Var.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        ag9Var.w = i31 - Integer.MIN_VALUE;
                    } else {
                        ag9Var = new ag9(this, ja3Var);
                    }
                } else {
                    ag9Var = new ag9(this, ja3Var);
                }
                Object obj17 = ag9Var.v;
                int i32 = ag9Var.w;
                if (i32 == 0) {
                    d26.N(obj17);
                    deb debVarM3 = ayc.m0((List) obj);
                    ag9Var.w = 1;
                    return sg5Var.m(debVarM3, ag9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i32 == 1) {
                    d26.N(obj17);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ja3Var instanceof dg9) {
                    dg9Var = (dg9) ja3Var;
                    int i33 = dg9Var.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        dg9Var.w = i33 - Integer.MIN_VALUE;
                    } else {
                        dg9Var = new dg9(this, ja3Var);
                    }
                } else {
                    dg9Var = new dg9(this, ja3Var);
                }
                Object obj18 = dg9Var.v;
                int i34 = dg9Var.w;
                if (i34 == 0) {
                    d26.N(obj18);
                    deb debVarM4 = ayc.m0((List) obj);
                    dg9Var.w = 1;
                    return sg5Var.m(debVarM4, dg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i34 == 1) {
                    d26.N(obj18);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                if (ja3Var instanceof fg9) {
                    fg9Var = (fg9) ja3Var;
                    int i35 = fg9Var.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        fg9Var.w = i35 - Integer.MIN_VALUE;
                    } else {
                        fg9Var = new fg9(this, ja3Var);
                    }
                } else {
                    fg9Var = new fg9(this, ja3Var);
                }
                Object obj19 = fg9Var.v;
                int i36 = fg9Var.w;
                if (i36 == 0) {
                    d26.N(obj19);
                    deb debVarM5 = ayc.m0((List) obj);
                    fg9Var.w = 1;
                    return sg5Var.m(debVarM5, fg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i36 == 1) {
                    d26.N(obj19);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 18:
                if (ja3Var instanceof hg9) {
                    hg9Var = (hg9) ja3Var;
                    int i37 = hg9Var.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        hg9Var.w = i37 - Integer.MIN_VALUE;
                    } else {
                        hg9Var = new hg9(this, ja3Var);
                    }
                } else {
                    hg9Var = new hg9(this, ja3Var);
                }
                Object obj20 = hg9Var.v;
                int i38 = hg9Var.w;
                if (i38 == 0) {
                    d26.N(obj20);
                    deb debVarM6 = ayc.m0((List) obj);
                    hg9Var.w = 1;
                    return sg5Var.m(debVarM6, hg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i38 == 1) {
                    d26.N(obj20);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 19:
                if (ja3Var instanceof jg9) {
                    jg9Var = (jg9) ja3Var;
                    int i39 = jg9Var.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        jg9Var.w = i39 - Integer.MIN_VALUE;
                    } else {
                        jg9Var = new jg9(this, ja3Var);
                    }
                } else {
                    jg9Var = new jg9(this, ja3Var);
                }
                Object obj21 = jg9Var.v;
                int i40 = jg9Var.w;
                if (i40 == 0) {
                    d26.N(obj21);
                    deb debVarM7 = ayc.m0((List) obj);
                    jg9Var.w = 1;
                    return sg5Var.m(debVarM7, jg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i40 == 1) {
                    d26.N(obj21);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                if (ja3Var instanceof lg9) {
                    lg9Var = (lg9) ja3Var;
                    int i41 = lg9Var.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        lg9Var.w = i41 - Integer.MIN_VALUE;
                    } else {
                        lg9Var = new lg9(this, ja3Var);
                    }
                } else {
                    lg9Var = new lg9(this, ja3Var);
                }
                Object obj22 = lg9Var.v;
                int i42 = lg9Var.w;
                if (i42 == 0) {
                    d26.N(obj22);
                    deb debVarM8 = ayc.m0((List) obj);
                    lg9Var.w = 1;
                    return sg5Var.m(debVarM8, lg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i42 == 1) {
                    d26.N(obj22);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                if (ja3Var instanceof ng9) {
                    ng9Var = (ng9) ja3Var;
                    int i43 = ng9Var.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        ng9Var.w = i43 - Integer.MIN_VALUE;
                    } else {
                        ng9Var = new ng9(this, ja3Var);
                    }
                } else {
                    ng9Var = new ng9(this, ja3Var);
                }
                Object obj23 = ng9Var.v;
                int i44 = ng9Var.w;
                if (i44 == 0) {
                    d26.N(obj23);
                    deb debVarM9 = ayc.m0(((Map) obj).keySet());
                    ng9Var.w = 1;
                    return sg5Var.m(debVarM9, ng9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i44 == 1) {
                    d26.N(obj23);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                if (ja3Var instanceof pg9) {
                    pg9Var = (pg9) ja3Var;
                    int i45 = pg9Var.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        pg9Var.w = i45 - Integer.MIN_VALUE;
                    } else {
                        pg9Var = new pg9(this, ja3Var);
                    }
                } else {
                    pg9Var = new pg9(this, ja3Var);
                }
                Object obj24 = pg9Var.v;
                int i46 = pg9Var.w;
                if (i46 == 0) {
                    d26.N(obj24);
                    tdb tdbVarL1 = ayc.l0((Map) obj);
                    pg9Var.w = 1;
                    return sg5Var.m(tdbVarL1, pg9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i46 == 1) {
                    d26.N(obj24);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                if (ja3Var instanceof rg9) {
                    rg9Var = (rg9) ja3Var;
                    int i47 = rg9Var.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        rg9Var.w = i47 - Integer.MIN_VALUE;
                    } else {
                        rg9Var = new rg9(this, ja3Var);
                    }
                } else {
                    rg9Var = new rg9(this, ja3Var);
                }
                Object obj25 = rg9Var.v;
                int i48 = rg9Var.w;
                if (i48 != 0) {
                    if (i48 == 1) {
                        d26.N(obj25);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj25);
                List<fu9> list2 = (List) obj;
                int iQ2 = kk8.Q(rl2.t0(list2, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
                for (fu9 fu9Var : list2) {
                    linkedHashMap2.put(fu9Var.a, new Integer(fu9Var.b));
                }
                tdb tdbVarL2 = ayc.l0(linkedHashMap2);
                rg9Var.w = 1;
                return sg5Var.m(tdbVarL2, rg9Var) == jc3Var ? jc3Var : woiVar;
            case 24:
                if (ja3Var instanceof tg9) {
                    tg9Var = (tg9) ja3Var;
                    int i49 = tg9Var.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        tg9Var.w = i49 - Integer.MIN_VALUE;
                    } else {
                        tg9Var = new tg9(this, ja3Var);
                    }
                } else {
                    tg9Var = new tg9(this, ja3Var);
                }
                Object obj26 = tg9Var.v;
                int i50 = tg9Var.w;
                if (i50 != 0) {
                    if (i50 == 1) {
                        d26.N(obj26);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj26);
                List<cse> list3 = (List) obj;
                int iQ3 = kk8.Q(rl2.t0(list3, 10));
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ3 >= 16 ? iQ3 : 16);
                for (cse cseVar : list3) {
                    linkedHashMap3.put(cseVar.a, new Integer(cseVar.b));
                }
                tdb tdbVarL3 = ayc.l0(linkedHashMap3);
                tg9Var.w = 1;
                return sg5Var.m(tdbVarL3, tg9Var) == jc3Var ? jc3Var : woiVar;
            case 25:
                if (ja3Var instanceof vg9) {
                    vg9Var = (vg9) ja3Var;
                    int i51 = vg9Var.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        vg9Var.w = i51 - Integer.MIN_VALUE;
                    } else {
                        vg9Var = new vg9(this, ja3Var);
                    }
                } else {
                    vg9Var = new vg9(this, ja3Var);
                }
                Object obj27 = vg9Var.v;
                int i52 = vg9Var.w;
                if (i52 != 0) {
                    if (i52 == 1) {
                        d26.N(obj27);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj27);
                List<apb> list4 = (List) obj;
                int iQ4 = kk8.Q(rl2.t0(list4, 10));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iQ4 >= 16 ? iQ4 : 16);
                for (apb apbVar : list4) {
                    linkedHashMap4.put(apbVar.a(), new Double(apbVar.b()));
                }
                tdb tdbVarL4 = ayc.l0(linkedHashMap4);
                vg9Var.w = 1;
                return sg5Var.m(tdbVarL4, vg9Var) == jc3Var ? jc3Var : woiVar;
            case 26:
                if (ja3Var instanceof bh9) {
                    bh9Var = (bh9) ja3Var;
                    int i53 = bh9Var.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        bh9Var.w = i53 - Integer.MIN_VALUE;
                    } else {
                        bh9Var = new bh9(this, ja3Var);
                    }
                } else {
                    bh9Var = new bh9(this, ja3Var);
                }
                Object obj28 = bh9Var.v;
                int i54 = bh9Var.w;
                if (i54 == 0) {
                    d26.N(obj28);
                    deb debVarM10 = ayc.m0((List) obj);
                    bh9Var.w = 1;
                    return sg5Var.m(debVarM10, bh9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i54 == 1) {
                    d26.N(obj28);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                if (ja3Var instanceof dh9) {
                    dh9Var = (dh9) ja3Var;
                    int i55 = dh9Var.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        dh9Var.w = i55 - Integer.MIN_VALUE;
                    } else {
                        dh9Var = new dh9(this, ja3Var);
                    }
                } else {
                    dh9Var = new dh9(this, ja3Var);
                }
                Object obj29 = dh9Var.v;
                int i56 = dh9Var.w;
                if (i56 == 0) {
                    d26.N(obj29);
                    deb debVarM11 = ayc.m0((List) obj);
                    dh9Var.w = 1;
                    return sg5Var.m(debVarM11, dh9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i56 == 1) {
                    d26.N(obj29);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 28:
                if (ja3Var instanceof fh9) {
                    fh9Var = (fh9) ja3Var;
                    int i57 = fh9Var.w;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        fh9Var.w = i57 - Integer.MIN_VALUE;
                    } else {
                        fh9Var = new fh9(this, ja3Var);
                    }
                } else {
                    fh9Var = new fh9(this, ja3Var);
                }
                Object obj30 = fh9Var.v;
                int i58 = fh9Var.w;
                if (i58 == 0) {
                    d26.N(obj30);
                    deb debVarM12 = ayc.m0((List) obj);
                    fh9Var.w = 1;
                    return sg5Var.m(debVarM12, fh9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i58 == 1) {
                    d26.N(obj30);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof hh9) {
                    hh9Var = (hh9) ja3Var;
                    int i59 = hh9Var.w;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        hh9Var.w = i59 - Integer.MIN_VALUE;
                    } else {
                        hh9Var = new hh9(this, ja3Var);
                    }
                } else {
                    hh9Var = new hh9(this, ja3Var);
                }
                Object obj31 = hh9Var.v;
                int i60 = hh9Var.w;
                if (i60 == 0) {
                    d26.N(obj31);
                    deb debVarM13 = ayc.m0((List) obj);
                    hh9Var.w = 1;
                    return sg5Var.m(debVarM13, hh9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i60 == 1) {
                    d26.N(obj31);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
