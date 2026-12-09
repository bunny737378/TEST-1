package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class yq9 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;

    public /* synthetic */ yq9(sg5 sg5Var, byte b) {
        this.q = b;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:129:0x0201  */
    /* JADX WARN: Code duplicated, block: B:155:0x026d  */
    /* JADX WARN: Code duplicated, block: B:170:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:185:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:199:0x032d  */
    /* JADX WARN: Code duplicated, block: B:202:0x0337  */
    /* JADX WARN: Code duplicated, block: B:209:0x034a  */
    /* JADX WARN: Code duplicated, block: B:229:0x0395  */
    /* JADX WARN: Code duplicated, block: B:249:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:267:0x0419  */
    /* JADX WARN: Code duplicated, block: B:282:0x0455  */
    /* JADX WARN: Code duplicated, block: B:297:0x048b  */
    /* JADX WARN: Code duplicated, block: B:314:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:332:0x0506  */
    /* JADX WARN: Code duplicated, block: B:350:0x054e  */
    /* JADX WARN: Code duplicated, block: B:369:0x0598  */
    /* JADX WARN: Code duplicated, block: B:388:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:39:0x0099  */
    /* JADX WARN: Code duplicated, block: B:406:0x062a  */
    /* JADX WARN: Code duplicated, block: B:424:0x0672  */
    /* JADX WARN: Code duplicated, block: B:448:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:467:0x0734  */
    /* JADX WARN: Code duplicated, block: B:489:0x079b  */
    /* JADX WARN: Code duplicated, block: B:504:0x07d7  */
    /* JADX WARN: Code duplicated, block: B:522:0x0818  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:582:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0111  */
    /* JADX WARN: Code duplicated, block: B:84:0x014d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0189  */
    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        xq9 xq9Var;
        zaa zaaVar;
        fba fbaVar;
        dfa dfaVar;
        jia jiaVar;
        lia liaVar;
        nia niaVar;
        pia piaVar;
        ria riaVar;
        tia tiaVar;
        via viaVar;
        bua buaVar;
        lxa lxaVar;
        nxa nxaVar;
        jya jyaVar;
        sya syaVar;
        cza czaVar;
        hza hzaVar;
        bsb bsbVar;
        sja sjaVar;
        ewb ewbVar;
        gwb gwbVar;
        wwb wwbVar;
        ybc ybcVar;
        acc accVar;
        ccc cccVar;
        ecc eccVar;
        gcc gccVar;
        icc iccVar;
        idc idcVar;
        kdc kdcVar;
        byte b = this.q;
        Set setD1 = tp4.q;
        boolean z = false;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        Object objE0 = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof xq9) {
                    xq9Var = (xq9) ja3Var;
                    int i = xq9Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        xq9Var.w = i - Integer.MIN_VALUE;
                    } else {
                        xq9Var = new xq9(this, ja3Var);
                    }
                } else {
                    xq9Var = new xq9(this, ja3Var);
                }
                Object obj2 = xq9Var.v;
                int i2 = xq9Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                Set set = (Set) ((t3a) obj).c(zq9.e);
                if (set != null) {
                    setD1 = set;
                }
                xq9Var.w = 1;
                return sg5Var.m(setD1, xq9Var) == jc3Var ? jc3Var : woiVar;
            case 1:
                if (ja3Var instanceof zaa) {
                    zaaVar = (zaa) ja3Var;
                    int i3 = zaaVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        zaaVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        zaaVar = new zaa(this, ja3Var);
                    }
                } else {
                    zaaVar = new zaa(this, ja3Var);
                }
                Object obj3 = zaaVar.v;
                int i4 = zaaVar.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                Set set2 = (Set) ((t3a) obj).c(aba.c);
                if (set2 != null) {
                    setD1 = set2;
                }
                zaaVar.w = 1;
                return sg5Var.m(setD1, zaaVar) == jc3Var ? jc3Var : woiVar;
            case 2:
                if (ja3Var instanceof fba) {
                    fbaVar = (fba) ja3Var;
                    int i5 = fbaVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        fbaVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        fbaVar = new fba(this, ja3Var);
                    }
                } else {
                    fbaVar = new fba(this, ja3Var);
                }
                Object obj4 = fbaVar.v;
                int i6 = fbaVar.w;
                if (i6 == 0) {
                    d26.N(obj4);
                    deb debVarM0 = ayc.m0((Set) obj);
                    fbaVar.w = 1;
                    return sg5Var.m(debVarM0, fbaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof dfa) {
                    dfaVar = (dfa) ja3Var;
                    int i7 = dfaVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        dfaVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        dfaVar = new dfa(this, ja3Var);
                    }
                } else {
                    dfaVar = new dfa(this, ja3Var);
                }
                Object obj5 = dfaVar.v;
                int i8 = dfaVar.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                List<cea> list = (List) obj;
                int iQ = kk8.Q(rl2.t0(list, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (cea ceaVar : list) {
                    linkedHashMap.put(new Integer(ceaVar.f), ceaVar.g);
                }
                dfaVar.w = 1;
                return sg5Var.m(linkedHashMap, dfaVar) == jc3Var ? jc3Var : woiVar;
            case 4:
                if (ja3Var instanceof jia) {
                    jiaVar = (jia) ja3Var;
                    int i9 = jiaVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        jiaVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        jiaVar = new jia(this, ja3Var);
                    }
                } else {
                    jiaVar = new jia(this, ja3Var);
                }
                Object obj6 = jiaVar.v;
                int i10 = jiaVar.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                Long l = (Long) ((t3a) obj).c(yia.t);
                Long l2 = new Long(l != null ? l.longValue() : 0L);
                jiaVar.w = 1;
                return sg5Var.m(l2, jiaVar) == jc3Var ? jc3Var : woiVar;
            case 5:
                if (ja3Var instanceof lia) {
                    liaVar = (lia) ja3Var;
                    int i11 = liaVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        liaVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        liaVar = new lia(this, ja3Var);
                    }
                } else {
                    liaVar = new lia(this, ja3Var);
                }
                Object obj7 = liaVar.v;
                int i12 = liaVar.w;
                if (i12 != 0) {
                    if (i12 == 1) {
                        d26.N(obj7);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj7);
                String str = (String) ((t3a) obj).c(yia.k);
                if (str != null) {
                    List listM1 = xcg.m1(str, new String[]{","}, 6);
                    ArrayList arrayList = new ArrayList();
                    Iterator it = listM1.iterator();
                    while (it.hasNext()) {
                        Integer numH0 = edg.H0(xcg.y1((String) it.next()).toString());
                        if (numH0 != null) {
                            arrayList.add(numH0);
                        }
                    }
                    setD1 = ql2.D1(arrayList);
                }
                liaVar.w = 1;
                return sg5Var.m(setD1, liaVar) == jc3Var ? jc3Var : woiVar;
            case 6:
                if (ja3Var instanceof nia) {
                    niaVar = (nia) ja3Var;
                    int i13 = niaVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        niaVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        niaVar = new nia(this, ja3Var);
                    }
                } else {
                    niaVar = new nia(this, ja3Var);
                }
                Object obj8 = niaVar.v;
                int i14 = niaVar.w;
                if (i14 != 0) {
                    if (i14 == 1) {
                        d26.N(obj8);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj8);
                Boolean bool = (Boolean) ((t3a) obj).c(yia.l);
                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                niaVar.w = 1;
                return sg5Var.m(boolValueOf, niaVar) == jc3Var ? jc3Var : woiVar;
            case 7:
                if (ja3Var instanceof pia) {
                    piaVar = (pia) ja3Var;
                    int i15 = piaVar.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        piaVar.w = i15 - Integer.MIN_VALUE;
                    } else {
                        piaVar = new pia(this, ja3Var);
                    }
                } else {
                    piaVar = new pia(this, ja3Var);
                }
                Object obj9 = piaVar.v;
                int i16 = piaVar.w;
                if (i16 != 0) {
                    if (i16 == 1) {
                        d26.N(obj9);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj9);
                Boolean bool2 = (Boolean) ((t3a) obj).c(yia.o);
                Boolean boolValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                piaVar.w = 1;
                return sg5Var.m(boolValueOf2, piaVar) == jc3Var ? jc3Var : woiVar;
            case 8:
                if (ja3Var instanceof ria) {
                    riaVar = (ria) ja3Var;
                    int i17 = riaVar.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        riaVar.w = i17 - Integer.MIN_VALUE;
                    } else {
                        riaVar = new ria(this, ja3Var);
                    }
                } else {
                    riaVar = new ria(this, ja3Var);
                }
                Object obj10 = riaVar.v;
                int i18 = riaVar.w;
                if (i18 != 0) {
                    if (i18 == 1) {
                        d26.N(obj10);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj10);
                Boolean bool3 = (Boolean) ((t3a) obj).c(yia.m);
                Boolean boolValueOf3 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : true);
                riaVar.w = 1;
                return sg5Var.m(boolValueOf3, riaVar) == jc3Var ? jc3Var : woiVar;
            case 9:
                if (ja3Var instanceof tia) {
                    tiaVar = (tia) ja3Var;
                    int i19 = tiaVar.w;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        tiaVar.w = i19 - Integer.MIN_VALUE;
                    } else {
                        tiaVar = new tia(this, ja3Var);
                    }
                } else {
                    tiaVar = new tia(this, ja3Var);
                }
                Object obj11 = tiaVar.v;
                int i20 = tiaVar.w;
                if (i20 != 0) {
                    if (i20 == 1) {
                        d26.N(obj11);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj11);
                Boolean bool4 = (Boolean) ((t3a) obj).c(yia.n);
                Boolean boolValueOf4 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : true);
                tiaVar.w = 1;
                return sg5Var.m(boolValueOf4, tiaVar) == jc3Var ? jc3Var : woiVar;
            case 10:
                if (ja3Var instanceof via) {
                    viaVar = (via) ja3Var;
                    int i21 = viaVar.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        viaVar.w = i21 - Integer.MIN_VALUE;
                    } else {
                        viaVar = new via(this, ja3Var);
                    }
                } else {
                    viaVar = new via(this, ja3Var);
                }
                Object obj12 = viaVar.v;
                int i22 = viaVar.w;
                if (i22 != 0) {
                    if (i22 == 1) {
                        d26.N(obj12);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj12);
                Boolean bool5 = (Boolean) ((t3a) obj).c(yia.p);
                Boolean boolValueOf5 = Boolean.valueOf(bool5 != null ? bool5.booleanValue() : false);
                viaVar.w = 1;
                return sg5Var.m(boolValueOf5, viaVar) == jc3Var ? jc3Var : woiVar;
            case 11:
                if (ja3Var instanceof bua) {
                    buaVar = (bua) ja3Var;
                    int i23 = buaVar.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        buaVar.w = i23 - Integer.MIN_VALUE;
                    } else {
                        buaVar = new bua(this, ja3Var);
                    }
                } else {
                    buaVar = new bua(this, ja3Var);
                }
                Object obj13 = buaVar.v;
                int i24 = buaVar.w;
                if (i24 != 0) {
                    if (i24 == 1) {
                        d26.N(obj13);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj13);
                sui suiVar = ((fta) obj).j;
                objE0 = suiVar != null ? suiVar.a : null;
                buaVar.w = 1;
                return sg5Var.m(objE0, buaVar) == jc3Var ? jc3Var : woiVar;
            case 12:
                if (ja3Var instanceof lxa) {
                    lxaVar = (lxa) ja3Var;
                    int i25 = lxaVar.w;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        lxaVar.w = i25 - Integer.MIN_VALUE;
                    } else {
                        lxaVar = new lxa(this, ja3Var);
                    }
                } else {
                    lxaVar = new lxa(this, ja3Var);
                }
                Object obj14 = lxaVar.v;
                int i26 = lxaVar.w;
                if (i26 != 0) {
                    if (i26 == 1) {
                        d26.N(obj14);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj14);
                if (!e77.i((nm4) obj, jm4.a)) {
                    return woiVar;
                }
                lxaVar.w = 1;
                return sg5Var.m(obj, lxaVar) == jc3Var ? jc3Var : woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof nxa) {
                    nxaVar = (nxa) ja3Var;
                    int i27 = nxaVar.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        nxaVar.w = i27 - Integer.MIN_VALUE;
                    } else {
                        nxaVar = new nxa(this, ja3Var);
                    }
                } else {
                    nxaVar = new nxa(this, ja3Var);
                }
                Object obj15 = nxaVar.v;
                int i28 = nxaVar.w;
                if (i28 == 0) {
                    d26.N(obj15);
                    nxaVar.w = 1;
                    return sg5Var.m(woiVar, nxaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i28 == 1) {
                    d26.N(obj15);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (ja3Var instanceof jya) {
                    jyaVar = (jya) ja3Var;
                    int i29 = jyaVar.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        jyaVar.w = i29 - Integer.MIN_VALUE;
                    } else {
                        jyaVar = new jya(this, ja3Var);
                    }
                } else {
                    jyaVar = new jya(this, ja3Var);
                }
                Object obj16 = jyaVar.v;
                int i30 = jyaVar.w;
                if (i30 != 0) {
                    if (i30 == 1) {
                        d26.N(obj16);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj16);
                gu3 gu3Var = gu3.a;
                ea8 ea8VarN = gu3.N();
                jyaVar.w = 1;
                return sg5Var.m(ea8VarN, jyaVar) == jc3Var ? jc3Var : woiVar;
            case 15:
                if (ja3Var instanceof sya) {
                    syaVar = (sya) ja3Var;
                    int i31 = syaVar.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        syaVar.w = i31 - Integer.MIN_VALUE;
                    } else {
                        syaVar = new sya(this, ja3Var);
                    }
                } else {
                    syaVar = new sya(this, ja3Var);
                }
                Object obj17 = syaVar.v;
                int i32 = syaVar.w;
                if (i32 == 0) {
                    d26.N(obj17);
                    Boolean boolValueOf6 = Boolean.valueOf(((Number) obj).intValue() > 0);
                    syaVar.w = 1;
                    return sg5Var.m(boolValueOf6, syaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i32 == 1) {
                    d26.N(obj17);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ja3Var instanceof cza) {
                    czaVar = (cza) ja3Var;
                    int i33 = czaVar.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        czaVar.w = i33 - Integer.MIN_VALUE;
                    } else {
                        czaVar = new cza(this, ja3Var);
                    }
                } else {
                    czaVar = new cza(this, ja3Var);
                }
                Object obj18 = czaVar.v;
                int i34 = czaVar.w;
                if (i34 != 0) {
                    if (i34 == 1) {
                        d26.N(obj18);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj18);
                cqc cqcVar = (cqc) obj;
                if (cqcVar.c && cqcVar.a > 0) {
                    z = true;
                }
                Boolean boolValueOf7 = Boolean.valueOf(z);
                czaVar.w = 1;
                return sg5Var.m(boolValueOf7, czaVar) == jc3Var ? jc3Var : woiVar;
            case 17:
                if (ja3Var instanceof hza) {
                    hzaVar = (hza) ja3Var;
                    int i35 = hzaVar.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        hzaVar.w = i35 - Integer.MIN_VALUE;
                    } else {
                        hzaVar = new hza(this, ja3Var);
                    }
                } else {
                    hzaVar = new hza(this, ja3Var);
                }
                Object obj19 = hzaVar.v;
                int i36 = hzaVar.w;
                if (i36 != 0) {
                    if (i36 == 1) {
                        d26.N(obj19);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj19);
                pxa pxaVar = (pxa) obj;
                pxaVar.getClass();
                if (xg7.i0(pxaVar) == eub.q && (objE0 = xg7.E0(pxaVar)) == null) {
                    objE0 = xg7.a0(pxaVar);
                }
                hzaVar.w = 1;
                return sg5Var.m(objE0, hzaVar) == jc3Var ? jc3Var : woiVar;
            case 18:
                if (ja3Var instanceof bsb) {
                    bsbVar = (bsb) ja3Var;
                    int i37 = bsbVar.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        bsbVar.w = i37 - Integer.MIN_VALUE;
                    } else {
                        bsbVar = new bsb(this, ja3Var);
                    }
                } else {
                    bsbVar = new bsb(this, ja3Var);
                }
                Object obj20 = bsbVar.v;
                int i38 = bsbVar.w;
                if (i38 != 0) {
                    if (i38 == 1) {
                        d26.N(obj20);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj20);
                String str2 = (String) ((t3a) obj).c(csb.i);
                sja.u.getClass();
                for (Object obj21 : sja.x) {
                    if (((sja) obj21).q.equals(str2)) {
                        objE0 = obj21;
                        sjaVar = (sja) objE0;
                        if (sjaVar == null) {
                            sjaVar = sja.v;
                        }
                        bsbVar.w = 1;
                        if (sg5Var.m(sjaVar, bsbVar) == jc3Var) {
                            return jc3Var;
                        }
                        return woiVar;
                    }
                }
                sjaVar = (sja) objE0;
                if (sjaVar == null) {
                    sjaVar = sja.v;
                }
                bsbVar.w = 1;
                if (sg5Var.m(sjaVar, bsbVar) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 19:
                if (ja3Var instanceof ewb) {
                    ewbVar = (ewb) ja3Var;
                    int i39 = ewbVar.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        ewbVar.w = i39 - Integer.MIN_VALUE;
                    } else {
                        ewbVar = new ewb(this, ja3Var);
                    }
                } else {
                    ewbVar = new ewb(this, ja3Var);
                }
                Object obj22 = ewbVar.v;
                int i40 = ewbVar.w;
                if (i40 == 0) {
                    d26.N(obj22);
                    Object objC = ((t3a) obj).c(jwb.d);
                    ewbVar.w = 1;
                    return sg5Var.m(objC, ewbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i40 == 1) {
                    d26.N(obj22);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                if (ja3Var instanceof gwb) {
                    gwbVar = (gwb) ja3Var;
                    int i41 = gwbVar.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        gwbVar.w = i41 - Integer.MIN_VALUE;
                    } else {
                        gwbVar = new gwb(this, ja3Var);
                    }
                } else {
                    gwbVar = new gwb(this, ja3Var);
                }
                Object obj23 = gwbVar.v;
                int i42 = gwbVar.w;
                if (i42 == 0) {
                    d26.N(obj23);
                    Object objC2 = ((t3a) obj).c(jwb.e);
                    gwbVar.w = 1;
                    return sg5Var.m(objC2, gwbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i42 == 1) {
                    d26.N(obj23);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                if (ja3Var instanceof wwb) {
                    wwbVar = (wwb) ja3Var;
                    int i43 = wwbVar.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        wwbVar.w = i43 - Integer.MIN_VALUE;
                    } else {
                        wwbVar = new wwb(this, ja3Var);
                    }
                } else {
                    wwbVar = new wwb(this, ja3Var);
                }
                Object obj24 = wwbVar.v;
                int i44 = wwbVar.w;
                if (i44 != 0) {
                    if (i44 == 1) {
                        d26.N(obj24);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj24);
                List<iu9> list2 = (List) obj;
                Integer num = new Integer(list2.size());
                int i45 = 0;
                for (iu9 iu9Var : list2) {
                    Integer num2 = iu9Var.a;
                    int iIntValue = num2 != null ? num2.intValue() : 0;
                    int i46 = iu9Var.b;
                    if (i46 < 1) {
                        i46 = 1;
                    }
                    i45 += iIntValue * i46;
                }
                k3b k3bVar = new k3b(num, new Integer(i45));
                wwbVar.w = 1;
                return sg5Var.m(k3bVar, wwbVar) == jc3Var ? jc3Var : woiVar;
            case 22:
                if (ja3Var instanceof ybc) {
                    ybcVar = (ybc) ja3Var;
                    int i47 = ybcVar.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        ybcVar.w = i47 - Integer.MIN_VALUE;
                    } else {
                        ybcVar = new ybc(this, ja3Var);
                    }
                } else {
                    ybcVar = new ybc(this, ja3Var);
                }
                Object obj25 = ybcVar.v;
                int i48 = ybcVar.w;
                if (i48 == 0) {
                    d26.N(obj25);
                    Object objC3 = ((t3a) obj).c(jcc.h);
                    ybcVar.w = 1;
                    return sg5Var.m(objC3, ybcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i48 == 1) {
                    d26.N(obj25);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                if (ja3Var instanceof acc) {
                    accVar = (acc) ja3Var;
                    int i49 = accVar.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        accVar.w = i49 - Integer.MIN_VALUE;
                    } else {
                        accVar = new acc(this, ja3Var);
                    }
                } else {
                    accVar = new acc(this, ja3Var);
                }
                Object obj26 = accVar.v;
                int i50 = accVar.w;
                if (i50 == 0) {
                    d26.N(obj26);
                    Object objC4 = ((t3a) obj).c(jcc.i);
                    accVar.w = 1;
                    return sg5Var.m(objC4, accVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i50 == 1) {
                    d26.N(obj26);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 24:
                if (ja3Var instanceof ccc) {
                    cccVar = (ccc) ja3Var;
                    int i51 = cccVar.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        cccVar.w = i51 - Integer.MIN_VALUE;
                    } else {
                        cccVar = new ccc(this, ja3Var);
                    }
                } else {
                    cccVar = new ccc(this, ja3Var);
                }
                Object obj27 = cccVar.v;
                int i52 = cccVar.w;
                if (i52 == 0) {
                    d26.N(obj27);
                    Object objC5 = ((t3a) obj).c(jcc.j);
                    cccVar.w = 1;
                    return sg5Var.m(objC5, cccVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i52 == 1) {
                    d26.N(obj27);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 25:
                if (ja3Var instanceof ecc) {
                    eccVar = (ecc) ja3Var;
                    int i53 = eccVar.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        eccVar.w = i53 - Integer.MIN_VALUE;
                    } else {
                        eccVar = new ecc(this, ja3Var);
                    }
                } else {
                    eccVar = new ecc(this, ja3Var);
                }
                Object obj28 = eccVar.v;
                int i54 = eccVar.w;
                if (i54 == 0) {
                    d26.N(obj28);
                    Object objC6 = ((t3a) obj).c(jcc.k);
                    eccVar.w = 1;
                    return sg5Var.m(objC6, eccVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i54 == 1) {
                    d26.N(obj28);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 26:
                if (ja3Var instanceof gcc) {
                    gccVar = (gcc) ja3Var;
                    int i55 = gccVar.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        gccVar.w = i55 - Integer.MIN_VALUE;
                    } else {
                        gccVar = new gcc(this, ja3Var);
                    }
                } else {
                    gccVar = new gcc(this, ja3Var);
                }
                Object obj29 = gccVar.v;
                int i56 = gccVar.w;
                if (i56 == 0) {
                    d26.N(obj29);
                    Object objC7 = ((t3a) obj).c(jcc.l);
                    gccVar.w = 1;
                    return sg5Var.m(objC7, gccVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i56 == 1) {
                    d26.N(obj29);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 27:
                if (ja3Var instanceof icc) {
                    iccVar = (icc) ja3Var;
                    int i57 = iccVar.w;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        iccVar.w = i57 - Integer.MIN_VALUE;
                    } else {
                        iccVar = new icc(this, ja3Var);
                    }
                } else {
                    iccVar = new icc(this, ja3Var);
                }
                Object obj30 = iccVar.v;
                int i58 = iccVar.w;
                if (i58 == 0) {
                    d26.N(obj30);
                    Object objC8 = ((t3a) obj).c(jcc.m);
                    iccVar.w = 1;
                    return sg5Var.m(objC8, iccVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i58 == 1) {
                    d26.N(obj30);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 28:
                if (ja3Var instanceof idc) {
                    idcVar = (idc) ja3Var;
                    int i59 = idcVar.w;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        idcVar.w = i59 - Integer.MIN_VALUE;
                    } else {
                        idcVar = new idc(this, ja3Var);
                    }
                } else {
                    idcVar = new idc(this, ja3Var);
                }
                Object obj31 = idcVar.v;
                int i60 = idcVar.w;
                if (i60 == 0) {
                    d26.N(obj31);
                    v4c v4cVar = ((w4c) obj).i0;
                    idcVar.w = 1;
                    return sg5Var.m(v4cVar, idcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i60 == 1) {
                    d26.N(obj31);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof kdc) {
                    kdcVar = (kdc) ja3Var;
                    int i61 = kdcVar.w;
                    if ((i61 & Integer.MIN_VALUE) != 0) {
                        kdcVar.w = i61 - Integer.MIN_VALUE;
                    } else {
                        kdcVar = new kdc(this, ja3Var);
                    }
                } else {
                    kdcVar = new kdc(this, ja3Var);
                }
                Object obj32 = kdcVar.v;
                int i62 = kdcVar.w;
                if (i62 == 0) {
                    d26.N(obj32);
                    Boolean boolValueOf8 = Boolean.valueOf(((w4c) obj).j0);
                    kdcVar.w = 1;
                    return sg5Var.m(boolValueOf8, kdcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i62 == 1) {
                    d26.N(obj32);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
