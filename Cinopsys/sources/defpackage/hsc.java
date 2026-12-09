package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class hsc extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ msc B;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ byte w;
    public msc x;
    public z2b y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hsc(msc mscVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = mscVar;
        this.C = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return ((hsc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.C;
        msc mscVar = this.B;
        switch (b) {
            case 0:
                hsc hscVar = new hsc(mscVar, z, ja3Var, (byte) 0);
                hscVar.A = obj;
                return hscVar;
            case 1:
                hsc hscVar2 = new hsc(mscVar, z, ja3Var, (byte) 1);
                hscVar2.A = obj;
                return hscVar2;
            case 2:
                hsc hscVar3 = new hsc(mscVar, z, ja3Var, (byte) 2);
                hscVar3.A = obj;
                return hscVar3;
            case 3:
                hsc hscVar4 = new hsc(mscVar, z, ja3Var, (byte) 3);
                hscVar4.A = obj;
                return hscVar4;
            default:
                hsc hscVar5 = new hsc(mscVar, z, ja3Var, (byte) 4);
                hscVar5.A = obj;
                return hscVar5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x03c1 A[Catch: all -> 0x041a, TryCatch #2 {all -> 0x041a, blocks: (B:89:0x0308, B:106:0x03a0, B:107:0x03a4, B:108:0x03bb, B:110:0x03c1, B:112:0x03d2, B:113:0x03d6, B:93:0x0318, B:104:0x038c, B:102:0x0376), top: B:211:0x02fe }] */
    /* JADX WARN: Code duplicated, block: B:120:0x0426 A[LOOP:10: B:120:0x0426->B:247:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:150:0x0537 A[Catch: all -> 0x058f, TryCatch #4 {all -> 0x058f, blocks: (B:129:0x047d, B:146:0x0516, B:147:0x051a, B:148:0x0531, B:150:0x0537, B:152:0x0548, B:153:0x054c, B:133:0x048d, B:144:0x0502, B:142:0x04ec), top: B:215:0x0473 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x059b A[LOOP:14: B:160:0x059b->B:258:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:192:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:196:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:203:0x0726 A[LOOP:18: B:203:0x0726->B:269:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:220:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x03d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x03bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0548 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0531 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x06dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x06c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x00dc A[Catch: all -> 0x0134, TryCatch #0 {all -> 0x0134, blocks: (B:9:0x0024, B:26:0x00bb, B:27:0x00bf, B:28:0x00d6, B:30:0x00dc, B:32:0x00ed, B:33:0x00f1, B:13:0x0034, B:24:0x00a7, B:22:0x0091), top: B:207:0x001a }] */
    /* JADX WARN: Code duplicated, block: B:40:0x0140 A[LOOP:2: B:40:0x0140->B:225:?, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:70:0x024e A[Catch: all -> 0x02a6, TryCatch #1 {all -> 0x02a6, blocks: (B:49:0x0196, B:66:0x022d, B:67:0x0231, B:68:0x0248, B:70:0x024e, B:72:0x025f, B:73:0x0263, B:53:0x01a6, B:64:0x0219, B:62:0x0203), top: B:209:0x018c }] */
    /* JADX WARN: Code duplicated, block: B:80:0x02b2 A[LOOP:6: B:80:0x02b2->B:236:?, LOOP_START] */
    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object acdVar;
        Throwable thA;
        Object value;
        csc cscVar;
        z2b z2bVar;
        Object value2;
        csc cscVar2;
        a3b a3bVar;
        HashSet hashSet;
        ArrayList arrayList;
        Object value3;
        csc cscVar3;
        a3b a3bVar2;
        boolean z;
        Object objL;
        z2b z2bVar2;
        Object objE;
        Object acdVar2;
        Throwable thA2;
        Object value4;
        csc cscVar4;
        Object value5;
        csc cscVar5;
        a3b a3bVar3;
        boolean z2;
        Object objM;
        z2b z2bVar3;
        Object objE2;
        List list;
        n5g n5gVar;
        Object value6;
        csc cscVar6;
        a3b a3bVar4;
        HashSet hashSet2;
        ArrayList arrayList2;
        Object acdVar3;
        Throwable thA3;
        Object value7;
        csc cscVar7;
        Object value8;
        csc cscVar8;
        a3b a3bVar5;
        boolean z3;
        Object objN;
        z2b z2bVar4;
        Object objE3;
        List list2;
        n5g n5gVar2;
        Object value9;
        csc cscVar9;
        a3b a3bVar6;
        HashSet hashSet3;
        ArrayList arrayList3;
        Object acdVar4;
        Throwable thA4;
        Object value10;
        csc cscVar10;
        Object value11;
        csc cscVar11;
        a3b a3bVar7;
        boolean z4;
        Object objO;
        z2b z2bVar5;
        Object objE4;
        List list3;
        n5g n5gVar3;
        Object value12;
        csc cscVar12;
        a3b a3bVar8;
        HashSet hashSet4;
        ArrayList arrayList4;
        Object acdVar5;
        Throwable thA5;
        Object value13;
        csc cscVar13;
        Object value14;
        csc cscVar14;
        a3b a3bVar9;
        boolean z5;
        Object objP;
        z2b z2bVar6;
        Object objE5;
        List list4;
        n5g n5gVar4;
        Object value15;
        csc cscVar15;
        a3b a3bVar10;
        HashSet hashSet5;
        ArrayList arrayList5;
        hsc hscVar = this;
        byte b = hscVar.w;
        jc3 jc3Var = jc3.q;
        msc mscVar = hscVar.B;
        woi woiVar = woi.a;
        n5g n5gVar5 = mscVar.k;
        switch (b) {
            case 0:
                byte b2 = hscVar.z;
                try {
                    if (b2 != 0) {
                        if (b2 == 1) {
                            mscVar = hscVar.x;
                            d26.N(obj);
                            objL = obj;
                        } else {
                            if (b2 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z2bVar2 = hscVar.y;
                            d26.N(obj);
                            objE = obj;
                        }
                        acdVar = z2b.a(z2bVar2, (List) objE);
                        if (!(acdVar instanceof acd)) {
                            z2bVar = (z2b) acdVar;
                            do {
                                value2 = n5gVar5.getValue();
                                cscVar2 = (csc) value2;
                                a3bVar = cscVar2.c;
                                Iterable iterable = (Iterable) z2bVar.a;
                                hashSet = new HashSet();
                                arrayList = new ArrayList();
                                for (Object obj2 : iterable) {
                                    if (hashSet.add(((src) obj2).j())) {
                                        arrayList.add(obj2);
                                    }
                                }
                            } while (!n5gVar5.i(value2, csc.a(cscVar2, null, a3b.a(a3bVar, ayc.k0(arrayList), false, false, false, null, z2bVar.b, 20), null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048571)));
                        }
                        thA = dcd.a(acdVar);
                        if (thA != null) {
                            do {
                                value = n5gVar5.getValue();
                                cscVar = (csc) value;
                            } while (!n5gVar5.i(value, csc.a(cscVar, null, a3b.a(cscVar.c, null, false, false, false, gk7.L(thA), null, 37), null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048571)));
                        }
                        return woiVar;
                    }
                    d26.N(obj);
                    do {
                        value3 = n5gVar5.getValue();
                        cscVar3 = (csc) value3;
                        a3bVar2 = cscVar3.c;
                        z = hscVar.C;
                    } while (!n5gVar5.i(value3, csc.a(cscVar3, null, a3b.a(a3bVar2, null, !z, false, z, null, null, 37), null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048571)));
                    deb debVar = ((csc) n5gVar5.getValue()).i;
                    deb debVar2 = !debVar.isEmpty() ? debVar : null;
                    lxc lxcVar = mscVar.d;
                    String str = mscVar.h;
                    str.getClass();
                    hscVar.A = null;
                    hscVar.x = mscVar;
                    hscVar.y = null;
                    hscVar.z = (byte) 1;
                    objL = lxc.l(lxcVar, str, 1, debVar2, this, 4);
                    hscVar = this;
                    if (objL == jc3Var) {
                        return jc3Var;
                    }
                    z2bVar2 = (z2b) objL;
                    List list5 = (List) z2bVar2.a;
                    hscVar.A = null;
                    hscVar.x = null;
                    hscVar.y = z2bVar2;
                    hscVar.z = (byte) 2;
                    objE = mscVar.e(list5, hscVar);
                    if (objE == jc3Var) {
                        return jc3Var;
                    }
                    acdVar = z2b.a(z2bVar2, (List) objE);
                    break;
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                if (!(acdVar instanceof acd)) {
                    z2bVar = (z2b) acdVar;
                    do {
                        value2 = n5gVar5.getValue();
                        cscVar2 = (csc) value2;
                        a3bVar = cscVar2.c;
                        Iterable iterable2 = (Iterable) z2bVar.a;
                        hashSet = new HashSet();
                        arrayList = new ArrayList();
                        while (r3.hasNext()) {
                            if (hashSet.add(((src) obj2).j())) {
                                arrayList.add(obj2);
                            }
                        }
                    } while (!n5gVar5.i(value2, csc.a(cscVar2, null, a3b.a(a3bVar, ayc.k0(arrayList), false, false, false, null, z2bVar.b, 20), null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048571)));
                }
                thA = dcd.a(acdVar);
                if (thA != null) {
                    do {
                        value = n5gVar5.getValue();
                        cscVar = (csc) value;
                    } while (!n5gVar5.i(value, csc.a(cscVar, null, a3b.a(cscVar.c, null, false, false, false, gk7.L(thA), null, 37), null, null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048571)));
                }
                return woiVar;
            case 1:
                byte b3 = hscVar.z;
                try {
                    if (b3 != 0) {
                        if (b3 == 1) {
                            mscVar = hscVar.x;
                            d26.N(obj);
                            objM = obj;
                        } else {
                            if (b3 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z2bVar3 = hscVar.y;
                            msc mscVar2 = hscVar.x;
                            d26.N(obj);
                            mscVar = mscVar2;
                            objE2 = obj;
                        }
                        list = (List) objE2;
                        n5gVar = mscVar.k;
                        do {
                            value6 = n5gVar.getValue();
                            cscVar6 = (csc) value6;
                            a3bVar4 = cscVar6.g;
                            hashSet2 = new HashSet();
                            arrayList2 = new ArrayList();
                            for (Object obj3 : list) {
                                if (hashSet2.add(((nrc) obj3).j())) {
                                    arrayList2.add(obj3);
                                }
                            }
                        } while (!n5gVar.i(value6, csc.a(cscVar6, null, null, null, null, null, a3b.a(a3bVar4, ayc.k0(arrayList2), false, false, false, null, z2bVar3.b, 20), null, null, false, null, null, null, null, null, false, null, false, null, 1048511)));
                        acdVar2 = woiVar;
                        thA2 = dcd.a(acdVar2);
                        if (thA2 != null) {
                            do {
                                value4 = n5gVar5.getValue();
                                cscVar4 = (csc) value4;
                            } while (!n5gVar5.i(value4, csc.a(cscVar4, null, null, null, null, null, a3b.a(cscVar4.g, null, false, false, false, gk7.L(thA2), null, 37), null, null, false, null, null, null, null, null, false, null, false, null, 1048511)));
                        }
                        return woiVar;
                    }
                    d26.N(obj);
                    do {
                        value5 = n5gVar5.getValue();
                        cscVar5 = (csc) value5;
                        a3bVar3 = cscVar5.g;
                        z2 = hscVar.C;
                    } while (!n5gVar5.i(value5, csc.a(cscVar5, null, null, null, null, null, a3b.a(a3bVar3, null, !z2, false, z2, null, null, 37), null, null, false, null, null, null, null, null, false, null, false, null, 1048511)));
                    deb debVar3 = ((csc) n5gVar5.getValue()).i;
                    deb debVar4 = !debVar3.isEmpty() ? debVar3 : null;
                    lxc lxcVar2 = mscVar.d;
                    String str2 = mscVar.h;
                    str2.getClass();
                    hscVar.A = null;
                    hscVar.x = mscVar;
                    hscVar.z = (byte) 1;
                    objM = lxcVar2.m(str2, 1, 30, debVar4, hscVar);
                    if (objM == jc3Var) {
                        return jc3Var;
                    }
                    z2bVar3 = (z2b) objM;
                    List list6 = (List) z2bVar3.a;
                    hscVar.A = null;
                    hscVar.x = mscVar;
                    hscVar.y = z2bVar3;
                    hscVar.z = (byte) 2;
                    objE2 = mscVar.e(list6, hscVar);
                    if (objE2 == jc3Var) {
                        return jc3Var;
                    }
                    list = (List) objE2;
                    n5gVar = mscVar.k;
                    do {
                        value6 = n5gVar.getValue();
                        cscVar6 = (csc) value6;
                        a3bVar4 = cscVar6.g;
                        hashSet2 = new HashSet();
                        arrayList2 = new ArrayList();
                        while (r6.hasNext()) {
                            if (hashSet2.add(((nrc) obj3).j())) {
                                arrayList2.add(obj3);
                            }
                        }
                    } while (!n5gVar.i(value6, csc.a(cscVar6, null, null, null, null, null, a3b.a(a3bVar4, ayc.k0(arrayList2), false, false, false, null, z2bVar3.b, 20), null, null, false, null, null, null, null, null, false, null, false, null, 1048511)));
                    acdVar2 = woiVar;
                } catch (Throwable th2) {
                    acdVar2 = new acd(th2);
                }
                thA2 = dcd.a(acdVar2);
                if (thA2 != null) {
                    do {
                        value4 = n5gVar5.getValue();
                        cscVar4 = (csc) value4;
                    } while (!n5gVar5.i(value4, csc.a(cscVar4, null, null, null, null, null, a3b.a(cscVar4.g, null, false, false, false, gk7.L(thA2), null, 37), null, null, false, null, null, null, null, null, false, null, false, null, 1048511)));
                }
                return woiVar;
            case 2:
                byte b4 = hscVar.z;
                try {
                    if (b4 != 0) {
                        if (b4 == 1) {
                            mscVar = hscVar.x;
                            d26.N(obj);
                            objN = obj;
                        } else {
                            if (b4 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z2bVar4 = hscVar.y;
                            msc mscVar3 = hscVar.x;
                            d26.N(obj);
                            mscVar = mscVar3;
                            objE3 = obj;
                        }
                        list2 = (List) objE3;
                        n5gVar2 = mscVar.k;
                        do {
                            value9 = n5gVar2.getValue();
                            cscVar9 = (csc) value9;
                            a3bVar6 = cscVar9.d;
                            hashSet3 = new HashSet();
                            arrayList3 = new ArrayList();
                            for (Object obj4 : list2) {
                                if (hashSet3.add(((orc) obj4).j())) {
                                    arrayList3.add(obj4);
                                }
                            }
                        } while (!n5gVar2.i(value9, csc.a(cscVar9, null, null, a3b.a(a3bVar6, ayc.k0(arrayList3), false, false, false, null, z2bVar4.b, 20), null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048567)));
                        acdVar3 = woiVar;
                        thA3 = dcd.a(acdVar3);
                        if (thA3 != null) {
                            do {
                                value7 = n5gVar5.getValue();
                                cscVar7 = (csc) value7;
                            } while (!n5gVar5.i(value7, csc.a(cscVar7, null, null, a3b.a(cscVar7.d, null, false, false, false, gk7.L(thA3), null, 37), null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048567)));
                        }
                        return woiVar;
                    }
                    d26.N(obj);
                    do {
                        value8 = n5gVar5.getValue();
                        cscVar8 = (csc) value8;
                        a3bVar5 = cscVar8.d;
                        z3 = hscVar.C;
                    } while (!n5gVar5.i(value8, csc.a(cscVar8, null, null, a3b.a(a3bVar5, null, !z3, false, z3, null, null, 37), null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048567)));
                    deb debVar5 = ((csc) n5gVar5.getValue()).i;
                    deb debVar6 = !debVar5.isEmpty() ? debVar5 : null;
                    lxc lxcVar3 = mscVar.d;
                    String str3 = mscVar.h;
                    str3.getClass();
                    hscVar.A = null;
                    hscVar.x = mscVar;
                    hscVar.z = (byte) 1;
                    objN = lxcVar3.n(str3, 1, 30, debVar6, hscVar);
                    if (objN == jc3Var) {
                        return jc3Var;
                    }
                    z2bVar4 = (z2b) objN;
                    List list7 = (List) z2bVar4.a;
                    hscVar.A = null;
                    hscVar.x = mscVar;
                    hscVar.y = z2bVar4;
                    hscVar.z = (byte) 2;
                    objE3 = mscVar.e(list7, hscVar);
                    if (objE3 == jc3Var) {
                        return jc3Var;
                    }
                    list2 = (List) objE3;
                    n5gVar2 = mscVar.k;
                    do {
                        value9 = n5gVar2.getValue();
                        cscVar9 = (csc) value9;
                        a3bVar6 = cscVar9.d;
                        hashSet3 = new HashSet();
                        arrayList3 = new ArrayList();
                        while (r6.hasNext()) {
                            if (hashSet3.add(((orc) obj4).j())) {
                                arrayList3.add(obj4);
                            }
                        }
                    } while (!n5gVar2.i(value9, csc.a(cscVar9, null, null, a3b.a(a3bVar6, ayc.k0(arrayList3), false, false, false, null, z2bVar4.b, 20), null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048567)));
                    acdVar3 = woiVar;
                } catch (Throwable th3) {
                    acdVar3 = new acd(th3);
                }
                thA3 = dcd.a(acdVar3);
                if (thA3 != null) {
                    do {
                        value7 = n5gVar5.getValue();
                        cscVar7 = (csc) value7;
                    } while (!n5gVar5.i(value7, csc.a(cscVar7, null, null, a3b.a(cscVar7.d, null, false, false, false, gk7.L(thA3), null, 37), null, null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048567)));
                }
                return woiVar;
            case 3:
                byte b5 = hscVar.z;
                try {
                    if (b5 != 0) {
                        if (b5 == 1) {
                            mscVar = hscVar.x;
                            d26.N(obj);
                            objO = obj;
                        } else {
                            if (b5 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z2bVar5 = hscVar.y;
                            msc mscVar4 = hscVar.x;
                            d26.N(obj);
                            mscVar = mscVar4;
                            objE4 = obj;
                        }
                        list3 = (List) objE4;
                        n5gVar3 = mscVar.k;
                        do {
                            value12 = n5gVar3.getValue();
                            cscVar12 = (csc) value12;
                            a3bVar8 = cscVar12.f;
                            hashSet4 = new HashSet();
                            arrayList4 = new ArrayList();
                            for (Object obj5 : list3) {
                                if (hashSet4.add(((prc) obj5).j())) {
                                    arrayList4.add(obj5);
                                }
                            }
                        } while (!n5gVar3.i(value12, csc.a(cscVar12, null, null, null, null, a3b.a(a3bVar8, ayc.k0(arrayList4), false, false, false, null, z2bVar5.b, 20), null, null, null, false, null, null, null, null, null, false, null, false, null, 1048543)));
                        acdVar4 = woiVar;
                        thA4 = dcd.a(acdVar4);
                        if (thA4 != null) {
                            do {
                                value10 = n5gVar5.getValue();
                                cscVar10 = (csc) value10;
                            } while (!n5gVar5.i(value10, csc.a(cscVar10, null, null, null, null, a3b.a(cscVar10.f, null, false, false, false, gk7.L(thA4), null, 37), null, null, null, false, null, null, null, null, null, false, null, false, null, 1048543)));
                        }
                        return woiVar;
                    }
                    d26.N(obj);
                    do {
                        value11 = n5gVar5.getValue();
                        cscVar11 = (csc) value11;
                        a3bVar7 = cscVar11.f;
                        z4 = hscVar.C;
                    } while (!n5gVar5.i(value11, csc.a(cscVar11, null, null, null, null, a3b.a(a3bVar7, null, !z4, false, z4, null, null, 37), null, null, null, false, null, null, null, null, null, false, null, false, null, 1048543)));
                    deb debVar7 = ((csc) n5gVar5.getValue()).i;
                    deb debVar8 = !debVar7.isEmpty() ? debVar7 : null;
                    lxc lxcVar4 = mscVar.d;
                    String str4 = mscVar.h;
                    str4.getClass();
                    hscVar.A = null;
                    hscVar.x = mscVar;
                    hscVar.z = (byte) 1;
                    objO = lxcVar4.o(str4, 1, 30, debVar8, hscVar);
                    if (objO == jc3Var) {
                        return jc3Var;
                    }
                    z2bVar5 = (z2b) objO;
                    List list8 = (List) z2bVar5.a;
                    hscVar.A = null;
                    hscVar.x = mscVar;
                    hscVar.y = z2bVar5;
                    hscVar.z = (byte) 2;
                    objE4 = mscVar.e(list8, hscVar);
                    if (objE4 == jc3Var) {
                        return jc3Var;
                    }
                    list3 = (List) objE4;
                    n5gVar3 = mscVar.k;
                    do {
                        value12 = n5gVar3.getValue();
                        cscVar12 = (csc) value12;
                        a3bVar8 = cscVar12.f;
                        hashSet4 = new HashSet();
                        arrayList4 = new ArrayList();
                        while (r6.hasNext()) {
                            if (hashSet4.add(((prc) obj5).j())) {
                                arrayList4.add(obj5);
                            }
                        }
                    } while (!n5gVar3.i(value12, csc.a(cscVar12, null, null, null, null, a3b.a(a3bVar8, ayc.k0(arrayList4), false, false, false, null, z2bVar5.b, 20), null, null, null, false, null, null, null, null, null, false, null, false, null, 1048543)));
                    acdVar4 = woiVar;
                } catch (Throwable th4) {
                    acdVar4 = new acd(th4);
                }
                thA4 = dcd.a(acdVar4);
                if (thA4 != null) {
                    do {
                        value10 = n5gVar5.getValue();
                        cscVar10 = (csc) value10;
                    } while (!n5gVar5.i(value10, csc.a(cscVar10, null, null, null, null, a3b.a(cscVar10.f, null, false, false, false, gk7.L(thA4), null, 37), null, null, null, false, null, null, null, null, null, false, null, false, null, 1048543)));
                }
                return woiVar;
            default:
                byte b6 = hscVar.z;
                try {
                    if (b6 != 0) {
                        if (b6 == 1) {
                            mscVar = hscVar.x;
                            d26.N(obj);
                            objP = obj;
                        } else {
                            if (b6 != 2) {
                                ds.r("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            z2bVar6 = hscVar.y;
                            msc mscVar5 = hscVar.x;
                            d26.N(obj);
                            mscVar = mscVar5;
                            objE5 = obj;
                        }
                        list4 = (List) objE5;
                        n5gVar4 = mscVar.k;
                        do {
                            value15 = n5gVar4.getValue();
                            cscVar15 = (csc) value15;
                            a3bVar10 = cscVar15.e;
                            hashSet5 = new HashSet();
                            arrayList5 = new ArrayList();
                            for (Object obj6 : list4) {
                                if (hashSet5.add(((qrc) obj6).j())) {
                                    arrayList5.add(obj6);
                                }
                            }
                        } while (!n5gVar4.i(value15, csc.a(cscVar15, null, null, null, a3b.a(a3bVar10, ayc.k0(arrayList5), false, false, false, null, z2bVar6.b, 20), null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048559)));
                        acdVar5 = woiVar;
                        thA5 = dcd.a(acdVar5);
                        if (thA5 != null) {
                            do {
                                value13 = n5gVar5.getValue();
                                cscVar13 = (csc) value13;
                            } while (!n5gVar5.i(value13, csc.a(cscVar13, null, null, null, a3b.a(cscVar13.e, null, false, false, false, gk7.L(thA5), null, 37), null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048559)));
                        }
                        return woiVar;
                    }
                    d26.N(obj);
                    do {
                        value14 = n5gVar5.getValue();
                        cscVar14 = (csc) value14;
                        a3bVar9 = cscVar14.e;
                        z5 = hscVar.C;
                    } while (!n5gVar5.i(value14, csc.a(cscVar14, null, null, null, a3b.a(a3bVar9, null, !z5, false, z5, null, null, 37), null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048559)));
                    deb debVar9 = ((csc) n5gVar5.getValue()).i;
                    deb debVar10 = !debVar9.isEmpty() ? debVar9 : null;
                    lxc lxcVar5 = mscVar.d;
                    String str5 = mscVar.h;
                    str5.getClass();
                    hscVar.A = null;
                    hscVar.x = mscVar;
                    hscVar.z = (byte) 1;
                    objP = lxcVar5.p(str5, 1, 30, debVar10, hscVar);
                    if (objP == jc3Var) {
                        return jc3Var;
                    }
                    z2bVar6 = (z2b) objP;
                    List list9 = (List) z2bVar6.a;
                    hscVar.A = null;
                    hscVar.x = mscVar;
                    hscVar.y = z2bVar6;
                    hscVar.z = (byte) 2;
                    objE5 = mscVar.e(list9, hscVar);
                    if (objE5 == jc3Var) {
                        return jc3Var;
                    }
                    list4 = (List) objE5;
                    n5gVar4 = mscVar.k;
                    do {
                        value15 = n5gVar4.getValue();
                        cscVar15 = (csc) value15;
                        a3bVar10 = cscVar15.e;
                        hashSet5 = new HashSet();
                        arrayList5 = new ArrayList();
                        while (r6.hasNext()) {
                            if (hashSet5.add(((qrc) obj6).j())) {
                                arrayList5.add(obj6);
                            }
                        }
                    } while (!n5gVar4.i(value15, csc.a(cscVar15, null, null, null, a3b.a(a3bVar10, ayc.k0(arrayList5), false, false, false, null, z2bVar6.b, 20), null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048559)));
                    acdVar5 = woiVar;
                } catch (Throwable th5) {
                    acdVar5 = new acd(th5);
                }
                thA5 = dcd.a(acdVar5);
                if (thA5 != null) {
                    do {
                        value13 = n5gVar5.getValue();
                        cscVar13 = (csc) value13;
                    } while (!n5gVar5.i(value13, csc.a(cscVar13, null, null, null, a3b.a(cscVar13.e, null, false, false, false, gk7.L(thA5), null, 37), null, null, null, null, false, null, null, null, null, null, false, null, false, null, 1048559)));
                }
                return woiVar;
        }
    }
}
