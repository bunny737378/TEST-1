package defpackage;

import j$.time.LocalDate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class xdc implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;

    public xdc(sg5 sg5Var, mkf mkfVar) {
        this.q = (byte) 23;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0089  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    private final Object a(ja3 ja3Var, Object obj) {
        hbg hbgVar;
        ea8 ea8VarZ;
        ea8 ea8VarZ2;
        int i;
        Object acdVar;
        k3b k3bVar;
        if (ja3Var instanceof hbg) {
            hbgVar = (hbg) ja3Var;
            int i2 = hbgVar.w;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hbgVar.w = i2 - Integer.MIN_VALUE;
            } else {
                hbgVar = new hbg(this, ja3Var);
            }
        } else {
            hbgVar = new hbg(this, ja3Var);
        }
        Object obj2 = hbgVar.v;
        int i3 = hbgVar.w;
        if (i3 == 0) {
            d26.N(obj2);
            List<gn3> list = (List) obj;
            gu3 gu3Var = gu3.a;
            ea8 ea8VarN = gu3.N();
            list.getClass();
            LocalDate localDate = ea8VarN.q;
            ArrayList arrayList = new ArrayList();
            for (gn3 gn3Var : list) {
                try {
                    acdVar = ca8.b(ea8.Companion, gn3Var.a);
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (acdVar instanceof acd) {
                    acdVar = null;
                }
                ea8 ea8Var = (ea8) acdVar;
                if (ea8Var != null) {
                    int i4 = gn3Var.d;
                    int i5 = gn3Var.e;
                    if (i4 + i5 <= 0) {
                        ea8Var = null;
                    }
                    if (ea8Var != null) {
                        k3bVar = new k3b(ea8Var, new ks9(i5, i4));
                    } else {
                        k3bVar = null;
                    }
                } else {
                    k3bVar = null;
                }
                if (k3bVar != null) {
                    arrayList.add(k3bVar);
                }
            }
            Map mapB0 = jk8.b0(arrayList);
            Set setKeySet = mapB0.keySet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : mapB0.entrySet()) {
                ea8 ea8Var2 = (ea8) entry.getKey();
                if (ea8Var2.q.getYear() == localDate.getYear() && ea8Var2.c() == ea8VarN.c()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            int iC = ez1.C(ea8VarN.b()) - 1;
            eu3.Companion.getClass();
            ea8 ea8VarZ3 = tl8.z(ea8VarN, iC, eu3.a);
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry entry2 : mapB0.entrySet()) {
                if (new ka8(ea8VarZ3, ea8VarN).contains((ea8) entry2.getKey())) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            setKeySet.getClass();
            if (setKeySet.contains(ea8VarN)) {
                ea8VarZ = ea8VarN;
            } else {
                eu3.Companion.getClass();
                ea8VarZ = tl8.z(ea8VarN, 1, eu3.a);
            }
            int i6 = 0;
            while (setKeySet.contains(ea8VarZ)) {
                i6++;
                eu3.Companion.getClass();
                ea8VarZ = tl8.z(ea8VarZ, 1, eu3.a);
            }
            int i7 = setKeySet.contains(ea8VarN) ? i6 : i6 + 1;
            eu3.Companion.getClass();
            ea8 ea8VarZ4 = tl8.z(ea8VarN, i7, eu3.a);
            ea8 ea8VarZ5 = tl8.z(ea8VarN, 1, eu3.c);
            while (!setKeySet.contains(ea8VarZ4) && ea8VarZ4.compareTo(ea8VarZ5) > 0) {
                eu3.Companion.getClass();
                ea8VarZ4 = tl8.z(ea8VarZ4, 1, eu3.a);
            }
            int i8 = 0;
            while (setKeySet.contains(ea8VarZ4)) {
                i8++;
                eu3.Companion.getClass();
                ea8VarZ4 = tl8.z(ea8VarZ4, 1, eu3.a);
            }
            Set setKeySet2 = linkedHashMap.keySet();
            setKeySet2.getClass();
            if (setKeySet2.contains(ea8VarN)) {
                ea8VarZ2 = ea8VarN;
            } else {
                eu3.Companion.getClass();
                ea8VarZ2 = tl8.z(ea8VarN, 1, eu3.a);
            }
            int i9 = 0;
            while (setKeySet2.contains(ea8VarZ2)) {
                i9++;
                eu3.Companion.getClass();
                ea8VarZ2 = tl8.z(ea8VarZ2, 1, eu3.a);
            }
            int size = linkedHashMap.size();
            Set set = setKeySet;
            if ((set instanceof Collection) && set.isEmpty()) {
                i = 0;
            } else {
                Iterator it = set.iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    if (((ea8) it.next()).q.getYear() == localDate.getYear() && (i10 = i10 + 1) < 0) {
                        bn1.a0();
                        throw null;
                    }
                }
                i = i10;
            }
            tdb tdbVarI0 = ayc.i0(linkedHashMap);
            tdb tdbVarI1 = ayc.i0(linkedHashMap2);
            Set setKeySet3 = linkedHashMap.keySet();
            setKeySet3.getClass();
            ea8 ea8Var3 = new ea8(localDate.getYear(), ea8VarN.c());
            eu3.Companion.getClass();
            ea8 ea8VarZ6 = tl8.z(ea8VarN, 1, eu3.a);
            boolean z = false;
            int i11 = 0;
            while (ea8Var3.compareTo(ea8VarZ6) <= 0) {
                boolean zContains = setKeySet3.contains(ea8Var3);
                if (z && !zContains) {
                    i11++;
                }
                eu3.Companion.getClass();
                ea8Var3 = tl8.I(ea8Var3, 1, eu3.a);
                z = zContains;
            }
            ls9 ls9Var = new ls9(tdbVarI0, tdbVarI1, i6, i8, i9, i11, size, localDate.getDayOfMonth() > 0 ? (size * 100) / localDate.getDayOfMonth() : 0, i);
            hbgVar.w = 1;
            Object objM = this.t.m(ls9Var, hbgVar);
            jc3 jc3Var = jc3.q;
            if (objM == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj2);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:144:0x028e  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:174:0x0307  */
    /* JADX WARN: Code duplicated, block: B:199:0x0368  */
    /* JADX WARN: Code duplicated, block: B:224:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:244:0x040c  */
    /* JADX WARN: Code duplicated, block: B:260:0x0458  */
    /* JADX WARN: Code duplicated, block: B:27:0x0076  */
    /* JADX WARN: Code duplicated, block: B:283:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:298:0x04fb  */
    /* JADX WARN: Code duplicated, block: B:313:0x0535  */
    /* JADX WARN: Code duplicated, block: B:328:0x056f  */
    /* JADX WARN: Code duplicated, block: B:343:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:369:0x061b  */
    /* JADX WARN: Code duplicated, block: B:384:0x0658  */
    /* JADX WARN: Code duplicated, block: B:409:0x06aa  */
    /* JADX WARN: Code duplicated, block: B:434:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:460:0x0789  */
    /* JADX WARN: Code duplicated, block: B:489:0x080d  */
    /* JADX WARN: Code duplicated, block: B:507:0x0849  */
    /* JADX WARN: Code duplicated, block: B:522:0x0883  */
    /* JADX WARN: Code duplicated, block: B:537:0x08c1  */
    /* JADX WARN: Code duplicated, block: B:552:0x08fb  */
    /* JADX WARN: Code duplicated, block: B:573:0x0943  */
    /* JADX WARN: Code duplicated, block: B:65:0x010d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0156  */
    /* JADX WARN: Code duplicated, block: B:9:0x002d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14, types: [mp4] */
    /* JADX WARN: Type inference failed for: r1v18, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) throws Exception {
        wdc wdcVar;
        zdc zdcVar;
        eec eecVar;
        gec gecVar;
        iec iecVar;
        mmc mmcVar;
        kwc kwcVar;
        mwc mwcVar;
        pwc pwcVar;
        Object obj2;
        Integer num;
        dxc dxcVar;
        Object obj3;
        Integer num2;
        npd npdVar;
        qsd qsdVar;
        Object arrayList;
        jzd jzdVar;
        lzd lzdVar;
        nzd nzdVar;
        j3e j3eVar;
        l3e l3eVar;
        n3e n3eVar;
        y3e y3eVar;
        Object objValueOf;
        dle dleVar;
        fle fleVar;
        kye kyeVar;
        nye nyeVar;
        lkf lkfVar;
        int i;
        mwf mwfVar;
        pwf pwfVar;
        vig vigVar;
        zig zigVar;
        asg asgVar;
        byte b = this.q;
        boolean z = false;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        Object obj4 = jc3.q;
        Object objValueOf2 = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof wdc) {
                    wdcVar = (wdc) ja3Var;
                    int i2 = wdcVar.w;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        wdcVar.w = i2 - Integer.MIN_VALUE;
                    } else {
                        wdcVar = new wdc(this, ja3Var);
                    }
                } else {
                    wdcVar = new wdc(this, ja3Var);
                }
                Object obj5 = wdcVar.v;
                int i3 = wdcVar.w;
                if (i3 != 0) {
                    if (i3 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                if (!((Boolean) obj).booleanValue()) {
                    return woiVar;
                }
                wdcVar.w = 1;
                return sg5Var.m(obj, wdcVar) == obj4 ? obj4 : woiVar;
            case 1:
                if (ja3Var instanceof zdc) {
                    zdcVar = (zdc) ja3Var;
                    int i4 = zdcVar.w;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        zdcVar.w = i4 - Integer.MIN_VALUE;
                    } else {
                        zdcVar = new zdc(this, ja3Var);
                    }
                } else {
                    zdcVar = new zdc(this, ja3Var);
                }
                Object obj6 = zdcVar.v;
                int i5 = zdcVar.w;
                if (i5 != 0) {
                    if (i5 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                lcc lccVar = (lcc) obj;
                if (lccVar.m0 == th9.v && lccVar.H0) {
                    z = true;
                }
                Object objValueOf3 = Boolean.valueOf(z);
                zdcVar.w = 1;
                return sg5Var.m(objValueOf3, zdcVar) == obj4 ? obj4 : woiVar;
            case 2:
                if (ja3Var instanceof eec) {
                    eecVar = (eec) ja3Var;
                    int i6 = eecVar.w;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        eecVar.w = i6 - Integer.MIN_VALUE;
                    } else {
                        eecVar = new eec(this, ja3Var);
                    }
                } else {
                    eecVar = new eec(this, ja3Var);
                }
                Object obj7 = eecVar.v;
                int i7 = eecVar.w;
                if (i7 == 0) {
                    d26.N(obj7);
                    Object obj8 = ((w4c) obj).i0;
                    eecVar.w = 1;
                    return sg5Var.m(obj8, eecVar) == obj4 ? obj4 : woiVar;
                }
                if (i7 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof gec) {
                    gecVar = (gec) ja3Var;
                    int i8 = gecVar.w;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        gecVar.w = i8 - Integer.MIN_VALUE;
                    } else {
                        gecVar = new gec(this, ja3Var);
                    }
                } else {
                    gecVar = new gec(this, ja3Var);
                }
                Object obj9 = gecVar.v;
                int i9 = gecVar.w;
                if (i9 == 0) {
                    d26.N(obj9);
                    Object objValueOf4 = Boolean.valueOf(((w4c) obj).j0);
                    gecVar.w = 1;
                    return sg5Var.m(objValueOf4, gecVar) == obj4 ? obj4 : woiVar;
                }
                if (i9 == 1) {
                    d26.N(obj9);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof iec) {
                    iecVar = (iec) ja3Var;
                    int i10 = iecVar.w;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        iecVar.w = i10 - Integer.MIN_VALUE;
                    } else {
                        iecVar = new iec(this, ja3Var);
                    }
                } else {
                    iecVar = new iec(this, ja3Var);
                }
                Object obj10 = iecVar.v;
                int i11 = iecVar.w;
                if (i11 == 0) {
                    d26.N(obj10);
                    Object obj11 = ((lcc) obj).Z;
                    iecVar.w = 1;
                    return sg5Var.m(obj11, iecVar) == obj4 ? obj4 : woiVar;
                }
                if (i11 == 1) {
                    d26.N(obj10);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof mmc) {
                    mmcVar = (mmc) ja3Var;
                    int i12 = mmcVar.w;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        mmcVar.w = i12 - Integer.MIN_VALUE;
                    } else {
                        mmcVar = new mmc(this, ja3Var);
                    }
                } else {
                    mmcVar = new mmc(this, ja3Var);
                }
                Object obj12 = mmcVar.v;
                int i13 = mmcVar.w;
                if (i13 != 0) {
                    if (i13 == 1) {
                        d26.N(obj12);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj12);
                cea ceaVar = (cea) obj;
                objValueOf2 = ceaVar != null ? ceaVar.g : null;
                mmcVar.w = 1;
                return sg5Var.m(objValueOf2, mmcVar) == obj4 ? obj4 : woiVar;
            case 6:
                if (ja3Var instanceof kwc) {
                    kwcVar = (kwc) ja3Var;
                    int i14 = kwcVar.w;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        kwcVar.w = i14 - Integer.MIN_VALUE;
                    } else {
                        kwcVar = new kwc(this, ja3Var);
                    }
                } else {
                    kwcVar = new kwc(this, ja3Var);
                }
                Object obj13 = kwcVar.v;
                int i15 = kwcVar.w;
                if (i15 != 0) {
                    if (i15 == 1) {
                        d26.N(obj13);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj13);
                ArrayList arrayList2 = new ArrayList();
                for (aw4 aw4Var : (List) obj) {
                    Integer num3 = aw4Var.b;
                    Double dValueOf = aw4Var.c;
                    if (dValueOf == null) {
                        dValueOf = num3 != null ? Double.valueOf(num3.intValue()) : null;
                    }
                    k3b k3bVar = dValueOf != null ? new k3b(new Integer(aw4Var.a), new Double(dValueOf.doubleValue())) : null;
                    if (k3bVar != null) {
                        arrayList2.add(k3bVar);
                    }
                }
                Object objB0 = jk8.b0(arrayList2);
                kwcVar.w = 1;
                return sg5Var.m(objB0, kwcVar) == obj4 ? obj4 : woiVar;
            case 7:
                if (ja3Var instanceof mwc) {
                    mwcVar = (mwc) ja3Var;
                    int i16 = mwcVar.w;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        mwcVar.w = i16 - Integer.MIN_VALUE;
                    } else {
                        mwcVar = new mwc(this, ja3Var);
                    }
                } else {
                    mwcVar = new mwc(this, ja3Var);
                }
                Object obj14 = mwcVar.v;
                int i17 = mwcVar.w;
                if (i17 != 0) {
                    if (i17 == 1) {
                        d26.N(obj14);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj14);
                List<cw4> list = (List) obj;
                int iQ = kk8.Q(rl2.t0(list, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                for (cw4 cw4Var : list) {
                    int i18 = cw4Var.b;
                    int i19 = cw4Var.d;
                    k3b k3bVar2 = new k3b(new Integer(i18), new Integer(cw4Var.c));
                    Integer num4 = new Integer(i19);
                    Double dValueOf2 = cw4Var.e;
                    if (dValueOf2 == null) {
                        dValueOf2 = Double.valueOf(num4.intValue());
                    }
                    linkedHashMap.put(k3bVar2, new Double(dValueOf2.doubleValue()));
                }
                mwcVar.w = 1;
                return sg5Var.m(linkedHashMap, mwcVar) == obj4 ? obj4 : woiVar;
            case 8:
                if (ja3Var instanceof pwc) {
                    pwcVar = (pwc) ja3Var;
                    int i20 = pwcVar.w;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        pwcVar.w = i20 - Integer.MIN_VALUE;
                    } else {
                        pwcVar = new pwc(this, ja3Var);
                    }
                } else {
                    pwcVar = new pwc(this, ja3Var);
                }
                Object obj15 = pwcVar.v;
                int i21 = pwcVar.w;
                if (i21 != 0) {
                    if (i21 == 1) {
                        d26.N(obj15);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj15);
                ttc ttcVar = (ttc) obj;
                if (ttcVar != null) {
                    num = ttcVar.a;
                    obj2 = ttcVar.b;
                } else {
                    obj2 = null;
                    num = null;
                }
                if (obj2 != null) {
                    objValueOf2 = obj2;
                } else if (num != null) {
                    objValueOf2 = Double.valueOf(num.intValue());
                }
                pwcVar.w = 1;
                return sg5Var.m(objValueOf2, pwcVar) == obj4 ? obj4 : woiVar;
            case 9:
                if (ja3Var instanceof dxc) {
                    dxcVar = (dxc) ja3Var;
                    int i22 = dxcVar.w;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        dxcVar.w = i22 - Integer.MIN_VALUE;
                    } else {
                        dxcVar = new dxc(this, ja3Var);
                    }
                } else {
                    dxcVar = new dxc(this, ja3Var);
                }
                Object obj16 = dxcVar.v;
                int i23 = dxcVar.w;
                if (i23 != 0) {
                    if (i23 == 1) {
                        d26.N(obj16);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj16);
                ttc ttcVar2 = (ttc) obj;
                if (ttcVar2 != null) {
                    num2 = ttcVar2.a;
                    obj3 = ttcVar2.b;
                } else {
                    obj3 = null;
                    num2 = null;
                }
                if (obj3 != null) {
                    objValueOf2 = obj3;
                } else if (num2 != null) {
                    objValueOf2 = Double.valueOf(num2.intValue());
                }
                dxcVar.w = 1;
                return sg5Var.m(objValueOf2, dxcVar) == obj4 ? obj4 : woiVar;
            case 10:
                if (ja3Var instanceof npd) {
                    npdVar = (npd) ja3Var;
                    int i24 = npdVar.w;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        npdVar.w = i24 - Integer.MIN_VALUE;
                    } else {
                        npdVar = new npd(this, ja3Var);
                    }
                } else {
                    npdVar = new npd(this, ja3Var);
                }
                Object obj17 = npdVar.v;
                int i25 = npdVar.w;
                if (i25 == 0) {
                    d26.N(obj17);
                    Object lpdVar = new lpd((jpd) obj, false);
                    npdVar.w = 1;
                    return sg5Var.m(lpdVar, npdVar) == obj4 ? obj4 : woiVar;
                }
                if (i25 == 1) {
                    d26.N(obj17);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 11:
                if (ja3Var instanceof qsd) {
                    qsdVar = (qsd) ja3Var;
                    int i26 = qsdVar.w;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        qsdVar.w = i26 - Integer.MIN_VALUE;
                    } else {
                        qsdVar = new qsd(this, ja3Var);
                    }
                } else {
                    qsdVar = new qsd(this, ja3Var);
                }
                Object obj18 = qsdVar.v;
                int i27 = qsdVar.w;
                if (i27 != 0) {
                    if (i27 == 1) {
                        d26.N(obj18);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj18);
                String str = (String) ((t3a) obj).c(rsd.c);
                if (str != null) {
                    List listM1 = xcg.m1(str, new String[]{"|||"}, 6);
                    arrayList = new ArrayList();
                    for (Object obj19 : listM1) {
                        if (!xcg.X0((String) obj19)) {
                            arrayList.add(obj19);
                        }
                    }
                } else {
                    arrayList = mp4.q;
                }
                qsdVar.w = 1;
                return sg5Var.m(arrayList, qsdVar) == obj4 ? obj4 : woiVar;
            case 12:
                if (ja3Var instanceof jzd) {
                    jzdVar = (jzd) ja3Var;
                    int i28 = jzdVar.w;
                    if ((i28 & Integer.MIN_VALUE) != 0) {
                        jzdVar.w = i28 - Integer.MIN_VALUE;
                    } else {
                        jzdVar = new jzd(this, ja3Var);
                    }
                } else {
                    jzdVar = new jzd(this, ja3Var);
                }
                Object obj20 = jzdVar.v;
                int i29 = jzdVar.w;
                if (i29 == 0) {
                    d26.N(obj20);
                    Object obj21 = ((tyd) obj).C;
                    jzdVar.w = 1;
                    return sg5Var.m(obj21, jzdVar) == obj4 ? obj4 : woiVar;
                }
                if (i29 == 1) {
                    d26.N(obj20);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof lzd) {
                    lzdVar = (lzd) ja3Var;
                    int i30 = lzdVar.w;
                    if ((i30 & Integer.MIN_VALUE) != 0) {
                        lzdVar.w = i30 - Integer.MIN_VALUE;
                    } else {
                        lzdVar = new lzd(this, ja3Var);
                    }
                } else {
                    lzdVar = new lzd(this, ja3Var);
                }
                Object obj22 = lzdVar.v;
                int i31 = lzdVar.w;
                if (i31 == 0) {
                    d26.N(obj22);
                    Object obj23 = ((tyd) obj).h;
                    lzdVar.w = 1;
                    return sg5Var.m(obj23, lzdVar) == obj4 ? obj4 : woiVar;
                }
                if (i31 == 1) {
                    d26.N(obj22);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 14:
                if (ja3Var instanceof nzd) {
                    nzdVar = (nzd) ja3Var;
                    int i32 = nzdVar.w;
                    if ((i32 & Integer.MIN_VALUE) != 0) {
                        nzdVar.w = i32 - Integer.MIN_VALUE;
                    } else {
                        nzdVar = new nzd(this, ja3Var);
                    }
                } else {
                    nzdVar = new nzd(this, ja3Var);
                }
                Object obj24 = nzdVar.v;
                int i33 = nzdVar.w;
                if (i33 == 0) {
                    d26.N(obj24);
                    Object obj25 = ((tyd) obj).C;
                    nzdVar.w = 1;
                    return sg5Var.m(obj25, nzdVar) == obj4 ? obj4 : woiVar;
                }
                if (i33 == 1) {
                    d26.N(obj24);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 15:
                if (ja3Var instanceof j3e) {
                    j3eVar = (j3e) ja3Var;
                    int i34 = j3eVar.w;
                    if ((i34 & Integer.MIN_VALUE) != 0) {
                        j3eVar.w = i34 - Integer.MIN_VALUE;
                    } else {
                        j3eVar = new j3e(this, ja3Var);
                    }
                } else {
                    j3eVar = new j3e(this, ja3Var);
                }
                Object obj26 = j3eVar.v;
                int i35 = j3eVar.w;
                if (i35 == 0) {
                    d26.N(obj26);
                    Object objValueOf5 = Boolean.valueOf(!xcg.X0(((p2e) obj).s));
                    j3eVar.w = 1;
                    return sg5Var.m(objValueOf5, j3eVar) == obj4 ? obj4 : woiVar;
                }
                if (i35 == 1) {
                    d26.N(obj26);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 16:
                if (ja3Var instanceof l3e) {
                    l3eVar = (l3e) ja3Var;
                    int i36 = l3eVar.w;
                    if ((i36 & Integer.MIN_VALUE) != 0) {
                        l3eVar.w = i36 - Integer.MIN_VALUE;
                    } else {
                        l3eVar = new l3e(this, ja3Var);
                    }
                } else {
                    l3eVar = new l3e(this, ja3Var);
                }
                Object obj27 = l3eVar.v;
                int i37 = l3eVar.w;
                if (i37 != 0) {
                    if (i37 == 1) {
                        d26.N(obj27);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj27);
                List list2 = (List) obj;
                int iQ2 = kk8.Q(rl2.t0(list2, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
                for (Object obj28 : list2) {
                    linkedHashMap2.put(((gn3) obj28).a, obj28);
                }
                l3eVar.w = 1;
                return sg5Var.m(linkedHashMap2, l3eVar) == obj4 ? obj4 : woiVar;
            case 17:
                if (ja3Var instanceof n3e) {
                    n3eVar = (n3e) ja3Var;
                    int i38 = n3eVar.w;
                    if ((i38 & Integer.MIN_VALUE) != 0) {
                        n3eVar.w = i38 - Integer.MIN_VALUE;
                    } else {
                        n3eVar = new n3e(this, ja3Var);
                    }
                } else {
                    n3eVar = new n3e(this, ja3Var);
                }
                Object obj29 = n3eVar.v;
                int i39 = n3eVar.w;
                if (i39 != 0) {
                    if (i39 == 1) {
                        d26.N(obj29);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj29);
                Object lowerCase = xcg.y1(((p2e) obj).s).toString().toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                n3eVar.w = 1;
                return sg5Var.m(lowerCase, n3eVar) == obj4 ? obj4 : woiVar;
            case 18:
                if (ja3Var instanceof y3e) {
                    y3eVar = (y3e) ja3Var;
                    int i40 = y3eVar.w;
                    if ((i40 & Integer.MIN_VALUE) != 0) {
                        y3eVar.w = i40 - Integer.MIN_VALUE;
                    } else {
                        y3eVar = new y3e(this, ja3Var);
                    }
                } else {
                    y3eVar = new y3e(this, ja3Var);
                }
                Object obj30 = y3eVar.v;
                int i41 = y3eVar.w;
                if (i41 != 0) {
                    if (i41 == 1) {
                        d26.N(obj30);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj30);
                try {
                    objValueOf = s4c.valueOf(((w4c) obj).Z);
                    break;
                } catch (Exception unused) {
                    objValueOf = s4c.q;
                }
                y3eVar.w = 1;
                return sg5Var.m(objValueOf, y3eVar) == obj4 ? obj4 : woiVar;
            case 19:
                if (ja3Var instanceof dle) {
                    dleVar = (dle) ja3Var;
                    int i42 = dleVar.w;
                    if ((i42 & Integer.MIN_VALUE) != 0) {
                        dleVar.w = i42 - Integer.MIN_VALUE;
                    } else {
                        dleVar = new dle(this, ja3Var);
                    }
                } else {
                    dleVar = new dle(this, ja3Var);
                }
                Object obj31 = dleVar.v;
                int i43 = dleVar.w;
                if (i43 != 0) {
                    if (i43 == 1) {
                        d26.N(obj31);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj31);
                String str2 = (String) ((t3a) obj).c(gle.d);
                if (str2 != null) {
                    ws4 ws4Var = kb0.z;
                    g2 g2VarE = tb2.e(ws4Var, ws4Var);
                    while (g2VarE.hasNext()) {
                        Object next = g2VarE.next();
                        if (((kb0) next).q.equals(str2)) {
                            objValueOf2 = next;
                            objValueOf2 = (kb0) objValueOf2;
                        }
                    }
                    objValueOf2 = (kb0) objValueOf2;
                }
                dleVar.w = 1;
                return sg5Var.m(objValueOf2, dleVar) == obj4 ? obj4 : woiVar;
            case 20:
                if (ja3Var instanceof fle) {
                    fleVar = (fle) ja3Var;
                    int i44 = fleVar.w;
                    if ((i44 & Integer.MIN_VALUE) != 0) {
                        fleVar.w = i44 - Integer.MIN_VALUE;
                    } else {
                        fleVar = new fle(this, ja3Var);
                    }
                } else {
                    fleVar = new fle(this, ja3Var);
                }
                Object obj32 = fleVar.v;
                int i45 = fleVar.w;
                if (i45 != 0) {
                    if (i45 == 1) {
                        d26.N(obj32);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj32);
                String str3 = (String) ((t3a) obj).c(gle.e);
                if (str3 != null) {
                    ws4 ws4Var2 = i4.F;
                    g2 g2VarE2 = tb2.e(ws4Var2, ws4Var2);
                    while (g2VarE2.hasNext()) {
                        Object next2 = g2VarE2.next();
                        if (((i4) next2).q.equals(str3)) {
                            objValueOf2 = next2;
                            objValueOf2 = (i4) objValueOf2;
                        }
                    }
                    objValueOf2 = (i4) objValueOf2;
                }
                fleVar.w = 1;
                return sg5Var.m(objValueOf2, fleVar) == obj4 ? obj4 : woiVar;
            case 21:
                if (ja3Var instanceof kye) {
                    kyeVar = (kye) ja3Var;
                    int i46 = kyeVar.w;
                    if ((i46 & Integer.MIN_VALUE) != 0) {
                        kyeVar.w = i46 - Integer.MIN_VALUE;
                    } else {
                        kyeVar = new kye(this, ja3Var);
                    }
                } else {
                    kyeVar = new kye(this, ja3Var);
                }
                Object obj33 = kyeVar.v;
                int i47 = kyeVar.w;
                if (i47 == 0) {
                    d26.N(obj33);
                    Object obj34 = ((w4c) obj).i0;
                    kyeVar.w = 1;
                    return sg5Var.m(obj34, kyeVar) == obj4 ? obj4 : woiVar;
                }
                if (i47 == 1) {
                    d26.N(obj33);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 22:
                if (ja3Var instanceof nye) {
                    nyeVar = (nye) ja3Var;
                    int i48 = nyeVar.w;
                    if ((i48 & Integer.MIN_VALUE) != 0) {
                        nyeVar.w = i48 - Integer.MIN_VALUE;
                    } else {
                        nyeVar = new nye(this, ja3Var);
                    }
                } else {
                    nyeVar = new nye(this, ja3Var);
                }
                Object obj35 = nyeVar.v;
                int i49 = nyeVar.w;
                if (i49 == 0) {
                    d26.N(obj35);
                    Object num5 = new Integer(((nxe) obj).q0);
                    nyeVar.w = 1;
                    return sg5Var.m(num5, nyeVar) == obj4 ? obj4 : woiVar;
                }
                if (i49 == 1) {
                    d26.N(obj35);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                if (ja3Var instanceof lkf) {
                    lkfVar = (lkf) ja3Var;
                    int i50 = lkfVar.w;
                    if ((i50 & Integer.MIN_VALUE) != 0) {
                        lkfVar.w = i50 - Integer.MIN_VALUE;
                    } else {
                        lkfVar = new lkf(this, ja3Var);
                    }
                } else {
                    lkfVar = new lkf(this, ja3Var);
                }
                Object obj36 = lkfVar.v;
                int i51 = lkfVar.w;
                if (i51 != 0) {
                    if (i51 == 1) {
                        d26.N(obj36);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj36);
                nkf nkfVar = (nkf) obj;
                if (nkfVar != null) {
                    int i52 = nkfVar.b;
                    int iU = zsk.u(nkfVar.a, 0, i52);
                    int i53 = nkfVar.b;
                    int i54 = i53 - iU;
                    gu3 gu3Var = gu3.a;
                    long jA = gu3.A();
                    of5 of5Var = vah.b;
                    vah vahVarS = bf3.S("America/New_York");
                    o37 o37Var = o37.u;
                    ea8 ea8VarA = rn3.b0(rn3.z(jA), vahVarS).a();
                    eu3.Companion.getClass();
                    objValueOf2 = new fn3(i54, i53, rn3.t(tl8.I(ea8VarA, 1, eu3.a), vahVarS).q, iU == 0 ? dn3.u : ((double) iU) < ((double) i52) * 0.1d ? dn3.t : dn3.q, en3.t);
                    i = 1;
                } else {
                    i = 1;
                }
                lkfVar.w = i;
                return sg5Var.m(objValueOf2, lkfVar) == obj4 ? obj4 : woiVar;
            case 24:
                if (ja3Var instanceof mwf) {
                    mwfVar = (mwf) ja3Var;
                    int i55 = mwfVar.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        mwfVar.w = i55 - Integer.MIN_VALUE;
                    } else {
                        mwfVar = new mwf(this, ja3Var);
                    }
                } else {
                    mwfVar = new mwf(this, ja3Var);
                }
                Object obj37 = mwfVar.v;
                int i56 = mwfVar.w;
                if (i56 != 0) {
                    if (i56 == 1) {
                        d26.N(obj37);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj37);
                t3a t3aVar = (t3a) obj;
                Boolean bool = (Boolean) t3aVar.c(qwf.d);
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                Boolean bool2 = (Boolean) t3aVar.c(qwf.e);
                boolean zBooleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                Boolean bool3 = (Boolean) t3aVar.c(qwf.f);
                boolean zBooleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                Boolean bool4 = (Boolean) t3aVar.c(qwf.g);
                boolean zBooleanValue4 = bool4 != null ? bool4.booleanValue() : false;
                Boolean bool5 = (Boolean) t3aVar.c(qwf.h);
                Object swfVar = new swf(zBooleanValue, zBooleanValue2, zBooleanValue3, zBooleanValue4, bool5 != null ? bool5.booleanValue() : false);
                mwfVar.w = 1;
                return sg5Var.m(swfVar, mwfVar) == obj4 ? obj4 : woiVar;
            case 25:
                if (ja3Var instanceof pwf) {
                    pwfVar = (pwf) ja3Var;
                    int i57 = pwfVar.w;
                    if ((i57 & Integer.MIN_VALUE) != 0) {
                        pwfVar.w = i57 - Integer.MIN_VALUE;
                    } else {
                        pwfVar = new pwf(this, ja3Var);
                    }
                } else {
                    pwfVar = new pwf(this, ja3Var);
                }
                Object obj38 = pwfVar.v;
                int i58 = pwfVar.w;
                if (i58 != 0) {
                    if (i58 == 1) {
                        d26.N(obj38);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj38);
                Boolean bool6 = (Boolean) ((t3a) obj).c(qwf.i);
                Object objValueOf6 = Boolean.valueOf(bool6 != null ? bool6.booleanValue() : false);
                pwfVar.w = 1;
                return sg5Var.m(objValueOf6, pwfVar) == obj4 ? obj4 : woiVar;
            case 26:
                return a(ja3Var, obj);
            case 27:
                if (ja3Var instanceof vig) {
                    vigVar = (vig) ja3Var;
                    int i59 = vigVar.w;
                    if ((i59 & Integer.MIN_VALUE) != 0) {
                        vigVar.w = i59 - Integer.MIN_VALUE;
                    } else {
                        vigVar = new vig(this, ja3Var);
                    }
                } else {
                    vigVar = new vig(this, ja3Var);
                }
                Object obj39 = vigVar.v;
                int i60 = vigVar.w;
                if (i60 != 0) {
                    if (i60 == 1) {
                        d26.N(obj39);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj39);
                Boolean bool7 = (Boolean) ((t3a) obj).c(bjg.r);
                Object objValueOf7 = Boolean.valueOf(bool7 != null ? bool7.booleanValue() : false);
                vigVar.w = 1;
                return sg5Var.m(objValueOf7, vigVar) == obj4 ? obj4 : woiVar;
            case 28:
                if (ja3Var instanceof zig) {
                    zigVar = (zig) ja3Var;
                    int i61 = zigVar.w;
                    if ((i61 & Integer.MIN_VALUE) != 0) {
                        zigVar.w = i61 - Integer.MIN_VALUE;
                    } else {
                        zigVar = new zig(this, ja3Var);
                    }
                } else {
                    zigVar = new zig(this, ja3Var);
                }
                Object obj40 = zigVar.v;
                int i62 = zigVar.w;
                if (i62 != 0) {
                    if (i62 == 1) {
                        d26.N(obj40);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj40);
                Boolean bool8 = (Boolean) ((t3a) obj).c(bjg.s);
                Object objValueOf8 = Boolean.valueOf(bool8 != null ? bool8.booleanValue() : false);
                zigVar.w = 1;
                return sg5Var.m(objValueOf8, zigVar) == obj4 ? obj4 : woiVar;
            default:
                if (ja3Var instanceof asg) {
                    asgVar = (asg) ja3Var;
                    int i63 = asgVar.w;
                    if ((i63 & Integer.MIN_VALUE) != 0) {
                        asgVar.w = i63 - Integer.MIN_VALUE;
                    } else {
                        asgVar = new asg(this, ja3Var);
                    }
                } else {
                    asgVar = new asg(this, ja3Var);
                }
                Object obj41 = asgVar.v;
                int i64 = asgVar.w;
                if (i64 != 0) {
                    if (i64 == 1) {
                        d26.N(obj41);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj41);
                Boolean bool9 = (Boolean) ((t3a) obj).c(zsg.z);
                Object objValueOf9 = Boolean.valueOf(bool9 != null ? bool9.booleanValue() : false);
                asgVar.w = 1;
                return sg5Var.m(objValueOf9, asgVar) == obj4 ? obj4 : woiVar;
        }
    }

    public /* synthetic */ xdc(sg5 sg5Var, byte b) {
        this.q = b;
        this.t = sg5Var;
    }
}
