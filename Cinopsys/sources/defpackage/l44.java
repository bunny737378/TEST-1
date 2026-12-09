package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class l44 extends ojg implements ut5 {
    public byte A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public int D;
    public Object E;
    public final /* synthetic */ byte w;
    public String x;
    public Object y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l44(w44 w44Var, y9h y9hVar, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.B = w44Var;
        this.C = y9hVar;
        this.D = i;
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
        }
        return ((l44) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        switch (b) {
            case 0:
                return new l44((w44) obj3, (y9h) obj2, this.D, ja3Var, (byte) 0);
            case 1:
                return new l44((w44) obj3, (y9h) obj2, this.D, ja3Var, (byte) 1);
            default:
                return new l44((yec) this.E, (cbb) obj3, (sv2) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0400  */
    /* JADX WARN: Code duplicated, block: B:111:0x041e  */
    /* JADX WARN: Code duplicated, block: B:116:0x043f A[LOOP:5: B:114:0x0439->B:116:0x043f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:129:0x0422 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x013d  */
    /* JADX WARN: Code duplicated, block: B:44:0x014b  */
    /* JADX WARN: Code duplicated, block: B:45:0x014e  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:54:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:64:0x023c A[LOOP:1: B:62:0x0236->B:64:0x023c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:70:0x02ac A[LOOP:0: B:68:0x02a6->B:70:0x02ac, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v1, types: [ja3] */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v2, types: [ja3] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        String str;
        int i;
        Object objM0;
        String str2;
        int i2;
        Object objM1;
        int i3;
        List list;
        int i4;
        Object objM2;
        Object objM3;
        List list2;
        ArrayList arrayListF1;
        ?? linkedHashMap;
        int size;
        ArrayList arrayList;
        Integer num;
        ?? V;
        String str3;
        String str4;
        Object objM4;
        int i5;
        int i6;
        Object objM5;
        String str5;
        ArrayList arrayList2;
        Object objM6;
        String str6;
        String str7;
        ArrayList arrayList3;
        String str8;
        String str9;
        ArrayList arrayList4;
        Object objM7;
        ArrayList arrayList5;
        Object objC;
        int i7;
        yec yecVar;
        int i8;
        String str10;
        boolean zBooleanValue;
        byte b = this.w;
        Object obj2 = this.C;
        Object obj3 = this.B;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                w44 w44Var = (w44) obj3;
                byte b2 = this.A;
                String str11 = null;
                ?? r17 = 0;
                if (b2 == 0) {
                    d26.N(obj);
                    w44Var.getClass();
                    k3b k3bVarL = w44.l((y9h) obj2);
                    String str12 = (String) k3bVarL.q;
                    str = (String) k3bVarL.t;
                    i = this.D;
                    if (str12 == null || str == null) {
                        mv9 mv9Var = w44Var.b;
                        this.x = str12;
                        this.y = str;
                        this.z = i;
                        this.A = (byte) 2;
                        objM0 = leg.M0(this, new xu9(str12, str, i, null, (byte) 13), mv9Var.a, true, false);
                        if (objM0 == jc3Var) {
                            return jc3Var;
                        }
                        str2 = str12;
                        i2 = i;
                        List list3 = (List) objM0;
                        i3 = i2;
                        list = list3;
                    } else {
                        w1j w1jVar = w44Var.h;
                        this.x = str12;
                        this.y = str;
                        this.z = i;
                        this.A = (byte) 1;
                        objM1 = leg.M0(this, new p1j(str12, str, i, r17 == true ? 1 : 0, (byte) 26), w1jVar.a, true, false);
                        if (objM1 == jc3Var) {
                            return jc3Var;
                        }
                        str2 = str12;
                        List list4 = (List) objM1;
                        i3 = i;
                        list = list4;
                        str11 = null;
                    }
                } else if (b2 == 1) {
                    i = this.z;
                    String str13 = (String) this.y;
                    str2 = this.x;
                    d26.N(obj);
                    str = str13;
                    objM1 = obj;
                    List list5 = (List) objM1;
                    i3 = i;
                    list = list5;
                    str11 = null;
                } else {
                    if (b2 != 2) {
                        if (b2 == 3) {
                            list = (List) this.E;
                            d26.N(obj);
                            objM3 = obj;
                            list2 = (List) objM3;
                            i4 = 0;
                            arrayListF1 = ql2.f1(list, list2);
                            linkedHashMap = new LinkedHashMap();
                            size = arrayListF1.size();
                            while (i4 < size) {
                                Object obj4 = arrayListF1.get(i4);
                                i4++;
                                num = new Integer((((Number) obj4).intValue() / 10) * 10);
                                V = linkedHashMap.get(num);
                                if (V == null) {
                                    V = cg5.v(linkedHashMap, num);
                                }
                                ((List) V).add(obj4);
                            }
                            arrayList = new ArrayList(linkedHashMap.size());
                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                arrayList.add(new cv3(bjb.j(((Number) entry.getKey()).intValue(), "s"), ((List) entry.getValue()).size()));
                            }
                            return ql2.n1(arrayList, new pk5((byte) 23));
                        }
                        if (b2 != 4) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        list = (List) this.E;
                        d26.N(obj);
                        objM2 = obj;
                        i4 = 0;
                        list2 = (List) objM2;
                        arrayListF1 = ql2.f1(list, list2);
                        linkedHashMap = new LinkedHashMap();
                        size = arrayListF1.size();
                        while (i4 < size) {
                            Object obj5 = arrayListF1.get(i4);
                            i4++;
                            num = new Integer((((Number) obj5).intValue() / 10) * 10);
                            V = linkedHashMap.get(num);
                            if (V == null) {
                                V = cg5.v(linkedHashMap, num);
                            }
                            ((List) V).add(obj5);
                        }
                        arrayList = new ArrayList(linkedHashMap.size());
                        while (r1.hasNext()) {
                            arrayList.add(new cv3(bjb.j(((Number) entry.getKey()).intValue(), "s"), ((List) entry.getValue()).size()));
                        }
                        return ql2.n1(arrayList, new pk5((byte) 23));
                    }
                    i2 = this.z;
                    String str14 = (String) this.y;
                    str2 = this.x;
                    d26.N(obj);
                    str = str14;
                    objM0 = obj;
                    List list6 = (List) objM0;
                    i3 = i2;
                    list = list6;
                }
                String str15 = str2;
                if (str15 == null || str == null) {
                    ate ateVar = w44Var.d;
                    this.x = str11;
                    this.y = str11;
                    this.E = list;
                    this.z = i3;
                    this.A = (byte) 4;
                    tgd tgdVar = ateVar.a;
                    xu9 xu9Var = new xu9(str15, str, i3, str11, (byte) 23);
                    i4 = 0;
                    objM2 = leg.M0(this, xu9Var, tgdVar, true, false);
                    if (objM2 == jc3Var) {
                        return jc3Var;
                    }
                    list2 = (List) objM2;
                    arrayListF1 = ql2.f1(list, list2);
                    linkedHashMap = new LinkedHashMap();
                    size = arrayListF1.size();
                    while (i4 < size) {
                        Object obj6 = arrayListF1.get(i4);
                        i4++;
                        num = new Integer((((Number) obj6).intValue() / 10) * 10);
                        V = linkedHashMap.get(num);
                        if (V == null) {
                            V = cg5.v(linkedHashMap, num);
                        }
                        ((List) V).add(obj6);
                    }
                    arrayList = new ArrayList(linkedHashMap.size());
                    while (r1.hasNext()) {
                        arrayList.add(new cv3(bjb.j(((Number) entry.getKey()).intValue(), "s"), ((List) entry.getValue()).size()));
                    }
                    return ql2.n1(arrayList, new pk5((byte) 23));
                }
                w1j w1jVar2 = w44Var.h;
                this.x = str11;
                this.y = str11;
                this.E = list;
                this.z = i3;
                this.A = (byte) 3;
                objM3 = leg.M0(this, new p1j(str15, str, i3, str11, (byte) 27), w1jVar2.a, true, false);
                if (objM3 == jc3Var) {
                    return jc3Var;
                }
                list2 = (List) objM3;
                i4 = 0;
                arrayListF1 = ql2.f1(list, list2);
                linkedHashMap = new LinkedHashMap();
                size = arrayListF1.size();
                while (i4 < size) {
                    Object obj7 = arrayListF1.get(i4);
                    i4++;
                    num = new Integer((((Number) obj7).intValue() / 10) * 10);
                    V = linkedHashMap.get(num);
                    if (V == null) {
                        V = cg5.v(linkedHashMap, num);
                    }
                    ((List) V).add(obj7);
                }
                arrayList = new ArrayList(linkedHashMap.size());
                while (r1.hasNext()) {
                    arrayList.add(new cv3(bjb.j(((Number) entry.getKey()).intValue(), "s"), ((List) entry.getValue()).size()));
                }
                return ql2.n1(arrayList, new pk5((byte) 23));
            case 1:
                w44 w44Var2 = (w44) obj3;
                byte b3 = this.A;
                ja3 ja3Var = null;
                if (b3 != 0) {
                    if (b3 == 1) {
                        i6 = this.z;
                        String str16 = (String) this.y;
                        String str17 = this.x;
                        d26.N(obj);
                        str5 = str16;
                        str3 = str17;
                        objM5 = obj;
                        Iterable<us9> iterable = (Iterable) objM5;
                        arrayList2 = new ArrayList(rl2.t0(iterable, 10));
                        for (us9 us9Var : iterable) {
                            String str18 = us9Var.a;
                            str6 = us9Var.c;
                            if (str6 == null) {
                                str7 = "";
                            } else {
                                str7 = str6;
                            }
                            arrayList2.add(new n9d(us9Var.f, 768, us9Var.b, str18, str7, us9Var.e, us9Var.d, true, o7g.j0(us9Var.i, us9Var.h), false));
                        }
                        w1j w1jVar3 = w44Var2.h;
                        this.x = ja3Var;
                        this.y = ja3Var;
                        this.E = arrayList2;
                        this.z = i6;
                        this.A = (byte) 2;
                        objM6 = leg.M0(this, new p1j(str3, str5, i6, ja3Var, (byte) 17), w1jVar3.a, true, false);
                        if (objM6 == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (b3 != 2) {
                            if (b3 == 3) {
                                i5 = this.z;
                                String str19 = (String) this.y;
                                String str20 = this.x;
                                d26.N(obj);
                                objM4 = obj;
                                str4 = str19;
                                str3 = str20;
                                Iterable<bi9> iterable2 = (Iterable) objM4;
                                arrayList4 = new ArrayList(rl2.t0(iterable2, 10));
                                for (bi9 bi9Var : iterable2) {
                                    arrayList4.add(new n9d(bi9Var.f, 768, bi9Var.b, bi9Var.a, bi9Var.c, bi9Var.d, bi9Var.e, true, o7g.j0(bi9Var.h, bi9Var.g), false));
                                }
                                ate ateVar2 = w44Var2.d;
                                this.x = ja3Var;
                                this.y = ja3Var;
                                this.E = arrayList4;
                                this.z = i5;
                                this.A = (byte) 4;
                                objM7 = leg.M0(this, new xu9(str3, str4, i5, null, (byte) 21), ateVar2.a, true, false);
                                if (objM7 == jc3Var) {
                                    return jc3Var;
                                }
                            } else {
                                if (b3 != 4) {
                                    ds.r("call to 'resume' before 'invoke' with coroutine");
                                    return null;
                                }
                                ArrayList arrayList6 = (ArrayList) this.E;
                                d26.N(obj);
                                arrayList4 = arrayList6;
                                objM7 = obj;
                            }
                            Iterable<bi9> iterable3 = (Iterable) objM7;
                            arrayList5 = new ArrayList(rl2.t0(iterable3, 10));
                            for (bi9 bi9Var2 : iterable3) {
                                String str21 = bi9Var2.a;
                                String str22 = bi9Var2.g;
                                arrayList5.add(new n9d(bi9Var2.f, 512, bi9Var2.b, str21, bi9Var2.c, bi9Var2.d, bi9Var2.e, false, o7g.j0(bi9Var2.h, str22), o7g.k0(str22)));
                            }
                            return ql2.n1(ql2.f1(arrayList4, arrayList5), new pk5((byte) 25));
                        }
                        ArrayList arrayList7 = (ArrayList) this.E;
                        d26.N(obj);
                        arrayList2 = arrayList7;
                        objM6 = obj;
                    }
                    Iterable<us9> iterable4 = (Iterable) objM6;
                    arrayList3 = new ArrayList(rl2.t0(iterable4, 10));
                    for (us9 us9Var2 : iterable4) {
                        String str23 = us9Var2.a;
                        String str24 = us9Var2.h;
                        str8 = us9Var2.c;
                        if (str8 == null) {
                            str9 = "";
                        } else {
                            str9 = str8;
                        }
                        arrayList3.add(new n9d(us9Var2.f, 512, us9Var2.b, str23, str9, us9Var2.e, us9Var2.d, false, o7g.j0(us9Var2.i, str24), o7g.k0(str24)));
                    }
                    return ql2.n1(ql2.f1(arrayList2, arrayList3), new pk5((byte) 24));
                }
                d26.N(obj);
                w44Var2.getClass();
                k3b k3bVarL2 = w44.l((y9h) obj2);
                str3 = (String) k3bVarL2.q;
                String str25 = (String) k3bVarL2.t;
                int i9 = this.D;
                if (str3 == null || str25 == null) {
                    mv9 mv9Var2 = w44Var2.b;
                    this.x = str3;
                    this.y = str25;
                    this.z = i9;
                    this.A = (byte) 3;
                    str4 = str25;
                    objM4 = leg.M0(this, new xu9(str3, str4, i9, null, (byte) 10), mv9Var2.a, true, false);
                    if (objM4 == jc3Var) {
                        return jc3Var;
                    }
                    i5 = i9;
                    Iterable<bi9> iterable5 = (Iterable) objM4;
                    arrayList4 = new ArrayList(rl2.t0(iterable5, 10));
                    while (r1.hasNext()) {
                        arrayList4.add(new n9d(bi9Var.f, 768, bi9Var.b, bi9Var.a, bi9Var.c, bi9Var.d, bi9Var.e, true, o7g.j0(bi9Var.h, bi9Var.g), false));
                    }
                    ate ateVar3 = w44Var2.d;
                    this.x = ja3Var;
                    this.y = ja3Var;
                    this.E = arrayList4;
                    this.z = i5;
                    this.A = (byte) 4;
                    objM7 = leg.M0(this, new xu9(str3, str4, i5, null, (byte) 21), ateVar3.a, true, false);
                    if (objM7 == jc3Var) {
                        return jc3Var;
                    }
                    Iterable<bi9> iterable6 = (Iterable) objM7;
                    arrayList5 = new ArrayList(rl2.t0(iterable6, 10));
                    while (r0.hasNext()) {
                        String str26 = bi9Var2.a;
                        String str27 = bi9Var2.g;
                        arrayList5.add(new n9d(bi9Var2.f, 512, bi9Var2.b, str26, bi9Var2.c, bi9Var2.d, bi9Var2.e, false, o7g.j0(bi9Var2.h, str27), o7g.k0(str27)));
                    }
                    return ql2.n1(ql2.f1(arrayList4, arrayList5), new pk5((byte) 25));
                }
                w1j w1jVar4 = w44Var2.h;
                this.x = str3;
                this.y = str25;
                this.z = i9;
                this.A = (byte) 1;
                tgd tgdVar2 = w1jVar4.a;
                p1j p1jVar = new p1j(str3, str25, i9, ja3Var, (byte) 16);
                i6 = i9;
                objM5 = leg.M0(this, p1jVar, tgdVar2, true, false);
                if (objM5 == jc3Var) {
                    return jc3Var;
                }
                str5 = str25;
                Iterable<us9> iterable7 = (Iterable) objM5;
                arrayList2 = new ArrayList(rl2.t0(iterable7, 10));
                while (r3.hasNext()) {
                    String str110 = us9Var.a;
                    str6 = us9Var.c;
                    if (str6 == null) {
                        str7 = "";
                    } else {
                        str7 = str6;
                    }
                    arrayList2.add(new n9d(us9Var.f, 768, us9Var.b, str110, str7, us9Var.e, us9Var.d, true, o7g.j0(us9Var.i, us9Var.h), false));
                }
                w1j w1jVar5 = w44Var2.h;
                this.x = ja3Var;
                this.y = ja3Var;
                this.E = arrayList2;
                this.z = i6;
                this.A = (byte) 2;
                objM6 = leg.M0(this, new p1j(str3, str5, i6, ja3Var, (byte) 17), w1jVar5.a, true, false);
                if (objM6 == jc3Var) {
                    return jc3Var;
                }
                Iterable<us9> iterable8 = (Iterable) objM6;
                arrayList3 = new ArrayList(rl2.t0(iterable8, 10));
                while (r0.hasNext()) {
                    String str28 = us9Var2.a;
                    String str29 = us9Var2.h;
                    str8 = us9Var2.c;
                    if (str8 == null) {
                        str9 = "";
                    } else {
                        str9 = str8;
                    }
                    arrayList3.add(new n9d(us9Var2.f, 512, us9Var2.b, str28, str9, us9Var2.e, us9Var2.d, false, o7g.j0(us9Var2.i, str29), o7g.k0(str29)));
                }
                return ql2.n1(ql2.f1(arrayList2, arrayList3), new pk5((byte) 24));
            default:
                byte b4 = this.A;
                if (b4 != 0) {
                    if (b4 == 1) {
                        d26.N(obj);
                    } else if (b4 == 2) {
                        int i10 = this.D;
                        int i11 = this.z;
                        String str30 = this.x;
                        yec yecVar2 = (yec) this.y;
                        d26.N(obj);
                        i7 = i10;
                        yecVar = yecVar2;
                        i8 = i11;
                        str10 = str30;
                        objC = obj;
                        zBooleanValue = ((Boolean) objC).booleanValue();
                        this.y = null;
                        this.x = null;
                        this.A = (byte) 3;
                        if (yecVar.q(str10, i8, i7, zBooleanValue, this) == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (b4 != 3) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return woi.a;
                }
                d26.N(obj);
                this.A = (byte) 1;
                if (bf3.p(500L, this) == jc3Var) {
                    return jc3Var;
                }
                yec yecVar3 = (yec) this.E;
                cbb cbbVar = (cbb) obj3;
                String str31 = cbbVar.a;
                int i12 = cbbVar.b;
                int i13 = cbbVar.c;
                this.y = yecVar3;
                this.x = str31;
                this.z = i12;
                this.D = i13;
                this.A = (byte) 2;
                objC = ((sv2) obj2).C(this);
                if (objC == jc3Var) {
                    return jc3Var;
                }
                i7 = i13;
                yecVar = yecVar3;
                i8 = i12;
                str10 = str31;
                zBooleanValue = ((Boolean) objC).booleanValue();
                this.y = null;
                this.x = null;
                this.A = (byte) 3;
                if (yecVar.q(str10, i8, i7, zBooleanValue, this) == jc3Var) {
                    return jc3Var;
                }
                return woi.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l44(yec yecVar, cbb cbbVar, sv2 sv2Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.E = yecVar;
        this.B = cbbVar;
        this.C = sv2Var;
    }
}
