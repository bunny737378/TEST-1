package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class e9 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;

    public e9(sg5 sg5Var, i29 i29Var) {
        this.q = (byte) 23;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object b(ja3 ja3Var, Object obj) {
        xg9 xg9Var;
        if (ja3Var instanceof xg9) {
            xg9Var = (xg9) ja3Var;
            int i = xg9Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                xg9Var.w = i - Integer.MIN_VALUE;
            } else {
                xg9Var = new xg9(this, ja3Var);
            }
        } else {
            xg9Var = new xg9(this, ja3Var);
        }
        Object obj2 = xg9Var.v;
        int i2 = xg9Var.w;
        if (i2 == 0) {
            d26.N(obj2);
            List<apb> list = (List) obj;
            int iQ = kk8.Q(rl2.t0(list, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            for (apb apbVar : list) {
                linkedHashMap.put(apbVar.a, new Double(apbVar.b));
            }
            tdb tdbVarL0 = ayc.l0(linkedHashMap);
            xg9Var.w = 1;
            Object objM = this.t.m(tdbVarL0, xg9Var);
            jc3 jc3Var = jc3.q;
            if (objM == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj2);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    private final Object c(ja3 ja3Var, Object obj) {
        zg9 zg9Var;
        if (ja3Var instanceof zg9) {
            zg9Var = (zg9) ja3Var;
            int i = zg9Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                zg9Var.w = i - Integer.MIN_VALUE;
            } else {
                zg9Var = new zg9(this, ja3Var);
            }
        } else {
            zg9Var = new zg9(this, ja3Var);
        }
        Object obj2 = zg9Var.v;
        int i2 = zg9Var.w;
        if (i2 == 0) {
            d26.N(obj2);
            List<cw4> list = (List) obj;
            int iQ = kk8.Q(rl2.t0(list, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            for (cw4 cw4Var : list) {
                String str = cw4Var.a;
                int i3 = cw4Var.d;
                String strJ0 = qgl.j0(cw4Var.b, cw4Var.c, str);
                Integer num = new Integer(i3);
                Double dValueOf = cw4Var.e;
                if (dValueOf == null) {
                    dValueOf = Double.valueOf(num.intValue());
                }
                linkedHashMap.put(strJ0, new Double(dValueOf.doubleValue()));
            }
            tdb tdbVarL0 = ayc.l0(linkedHashMap);
            zg9Var.w = 1;
            Object objM = this.t.m(tdbVarL0, zg9Var);
            jc3 jc3Var = jc3.q;
            if (objM == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj2);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(rg5 rg5Var, ja3 ja3Var) {
        bi5 bi5Var;
        if (ja3Var instanceof bi5) {
            bi5Var = (bi5) ja3Var;
            int i = bi5Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bi5Var.x = i - Integer.MIN_VALUE;
            } else {
                bi5Var = new bi5(this, ja3Var);
            }
        } else {
            bi5Var = new bi5(this, ja3Var);
        }
        Object obj = bi5Var.v;
        int i2 = bi5Var.x;
        if (i2 == 0) {
            d26.N(obj);
            bi5Var.x = 1;
            Object objY = ual.y(this.t, rg5Var, bi5Var);
            jc3 jc3Var = jc3.q;
            if (objY == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:109:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:156:0x0276  */
    /* JADX WARN: Code duplicated, block: B:171:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:186:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:206:0x0332  */
    /* JADX WARN: Code duplicated, block: B:225:0x0380  */
    /* JADX WARN: Code duplicated, block: B:240:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:269:0x042a  */
    /* JADX WARN: Code duplicated, block: B:288:0x046b  */
    /* JADX WARN: Code duplicated, block: B:303:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:31:0x0085  */
    /* JADX WARN: Code duplicated, block: B:320:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:336:0x052c  */
    /* JADX WARN: Code duplicated, block: B:346:0x054a  */
    /* JADX WARN: Code duplicated, block: B:361:0x0588  */
    /* JADX WARN: Code duplicated, block: B:379:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:479:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:497:0x0811  */
    /* JADX WARN: Code duplicated, block: B:49:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:515:0x0854  */
    /* JADX WARN: Code duplicated, block: B:532:0x0892  */
    /* JADX WARN: Code duplicated, block: B:551:0x08de  */
    /* JADX WARN: Code duplicated, block: B:566:0x0926  */
    /* JADX WARN: Code duplicated, block: B:598:0x0a0d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:599:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:600:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:601:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:603:0x0a22  */
    /* JADX WARN: Code duplicated, block: B:604:0x0a27  */
    /* JADX WARN: Code duplicated, block: B:606:0x0a37  */
    /* JADX WARN: Code duplicated, block: B:611:0x0a75  */
    /* JADX WARN: Code duplicated, block: B:615:0x0a95  */
    /* JADX WARN: Code duplicated, block: B:64:0x0103  */
    /* JADX WARN: Code duplicated, block: B:681:0x0a44 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:683:0x0a35 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:767:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x013f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0031  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        char c;
        d9 d9Var;
        char c2;
        Object obj2;
        int i;
        Map map;
        ArrayList arrayListB;
        ArrayList arrayList;
        int size;
        int i2;
        List listN1;
        cqc cqcVar;
        Object obj3;
        i9 i9Var;
        cre creVar;
        mj mjVar;
        xj xjVar;
        l41 l41Var;
        o41 o41Var;
        s51 s51Var;
        sw1 sw1Var;
        List list;
        List list2;
        List list3;
        List list4;
        List list5;
        qj2 qj2Var;
        hq2 hq2Var;
        er2 er2Var;
        br2 br2Var;
        a63 a63Var;
        ud3 ud3Var;
        ba4 ba4Var;
        s4c s4cVarValueOf;
        dm5 dm5Var;
        bx5 bx5Var;
        vh6 vh6Var;
        i87 i87Var;
        x18 x18Var;
        o28 o28Var;
        u28 u28Var;
        c38 c38Var;
        h29 h29Var;
        le9 le9Var;
        ne9 ne9Var;
        te9 te9Var;
        vq9 vq9Var;
        byte b = this.q;
        z8h z8hVar = z8h.q;
        byte b2 = 6;
        byte b3 = 10;
        int i3 = 0;
        z = false;
        boolean z = false;
        int i4 = 0;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        Object obj4 = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof d9) {
                    d9Var = (d9) ja3Var;
                    char c3 = 2;
                    int i5 = d9Var.w;
                    c = c3;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        d9Var.w = i5 - Integer.MIN_VALUE;
                        c2 = c3;
                    }
                    obj2 = d9Var.v;
                    i = d9Var.w;
                    if (i != 0) {
                        if (i == 1) {
                            d26.N(obj2);
                            return woiVar;
                        }
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj2);
                    map = (Map) obj;
                    if (map == null) {
                        int i6 = g9.a;
                        cqcVar = cqc.d;
                    } else {
                        arrayListB = g9.b(map);
                        arrayList = new ArrayList();
                        size = arrayListB.size();
                        i2 = 0;
                        while (i2 < size) {
                            obj3 = arrayListB.get(i2);
                            i2++;
                            if (((qb1) obj3).c == z8hVar) {
                                arrayList.add(obj3);
                            }
                        }
                        k5 k5Var = new k5((byte) 8);
                        k5 k5Var2 = new k5((byte) 9);
                        k5 k5Var3 = new k5(b3);
                        gt5[] gt5VarArr = new gt5[3];
                        gt5VarArr[0] = k5Var;
                        gt5VarArr[1] = k5Var2;
                        gt5VarArr[c2] = k5Var3;
                        listN1 = ql2.n1(arrayList, v76.y(gt5VarArr));
                        int size2 = listN1.size();
                        if (listN1.isEmpty()) {
                            listN1 = ql2.q1(ql2.n1(arrayListB, new pk5(b2)), 5);
                        }
                        cqcVar = new cqc(size2, ayc.k0(listN1), true);
                    }
                    d9Var.w = 1;
                    if (sg5Var.m(cqcVar, d9Var) == jc3Var) {
                        return jc3Var;
                    }
                    return woiVar;
                }
                c = 2;
                d9Var = new d9(this, ja3Var);
                c2 = c;
                obj2 = d9Var.v;
                i = d9Var.w;
                if (i != 0) {
                    if (i == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                map = (Map) obj;
                if (map == null) {
                    int i7 = g9.a;
                    cqcVar = cqc.d;
                } else {
                    arrayListB = g9.b(map);
                    arrayList = new ArrayList();
                    size = arrayListB.size();
                    i2 = 0;
                    while (i2 < size) {
                        obj3 = arrayListB.get(i2);
                        i2++;
                        if (((qb1) obj3).c == z8hVar) {
                            arrayList.add(obj3);
                        }
                    }
                    k5 k5Var4 = new k5((byte) 8);
                    k5 k5Var5 = new k5((byte) 9);
                    k5 k5Var6 = new k5(b3);
                    gt5[] gt5VarArr2 = new gt5[3];
                    gt5VarArr2[0] = k5Var4;
                    gt5VarArr2[1] = k5Var5;
                    gt5VarArr2[c2] = k5Var6;
                    listN1 = ql2.n1(arrayList, v76.y(gt5VarArr2));
                    int size3 = listN1.size();
                    if (listN1.isEmpty()) {
                        listN1 = ql2.q1(ql2.n1(arrayListB, new pk5(b2)), 5);
                    }
                    cqcVar = new cqc(size3, ayc.k0(listN1), true);
                }
                d9Var.w = 1;
                if (sg5Var.m(cqcVar, d9Var) == jc3Var) {
                    return jc3Var;
                }
                return woiVar;
            case 1:
                if (ja3Var instanceof i9) {
                    i9Var = (i9) ja3Var;
                    int i8 = i9Var.w;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        i9Var.w = i8 - Integer.MIN_VALUE;
                    } else {
                        i9Var = new i9(this, ja3Var);
                    }
                } else {
                    i9Var = new i9(this, ja3Var);
                }
                Object obj5 = i9Var.v;
                int i9 = i9Var.w;
                if (i9 != 0) {
                    if (i9 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                Map map2 = (Map) obj;
                if (map2 == null) {
                    int i10 = g9.a;
                    creVar = cre.f;
                } else {
                    ArrayList arrayListB2 = g9.b(map2);
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    int size4 = arrayListB2.size();
                    int i11 = 0;
                    while (i11 < size4) {
                        Object obj6 = arrayListB2.get(i11);
                        i11++;
                        if (((qb1) obj6).c == z8hVar) {
                            arrayList2.add(obj6);
                        } else {
                            arrayList3.add(obj6);
                        }
                    }
                    int size5 = arrayList2.size();
                    int size6 = arrayList2.size();
                    int i12 = 0;
                    int i13 = 0;
                    while (i12 < size6) {
                        Object obj7 = arrayList2.get(i12);
                        i12++;
                        i13 += ((qb1) obj7).b;
                    }
                    creVar = new cre(size5, i13, ayc.k0(ql2.n1(arrayList2, v76.y(new k5((byte) 11), new k5((byte) 12), new k5((byte) 13)))), ayc.k0(ql2.n1(arrayList3, v76.y(new k5((byte) 14), new k5((byte) 15)))), true);
                }
                i9Var.w = 1;
                return sg5Var.m(creVar, i9Var) == jc3Var ? jc3Var : woiVar;
            case 2:
                if (ja3Var instanceof mj) {
                    mjVar = (mj) ja3Var;
                    int i14 = mjVar.w;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        mjVar.w = i14 - Integer.MIN_VALUE;
                    } else {
                        mjVar = new mj(this, ja3Var);
                    }
                } else {
                    mjVar = new mj(this, ja3Var);
                }
                Object obj8 = mjVar.v;
                int i15 = mjVar.w;
                if (i15 == 0) {
                    d26.N(obj8);
                    Boolean boolValueOf = Boolean.valueOf(e77.i(((t3a) obj).c(zj.h), Boolean.TRUE));
                    mjVar.w = 1;
                    return sg5Var.m(boolValueOf, mjVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i15 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof xj) {
                    xjVar = (xj) ja3Var;
                    int i16 = xjVar.w;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        xjVar.w = i16 - Integer.MIN_VALUE;
                    } else {
                        xjVar = new xj(this, ja3Var);
                    }
                } else {
                    xjVar = new xj(this, ja3Var);
                }
                Object obj9 = xjVar.v;
                int i17 = xjVar.w;
                if (i17 != 0) {
                    if (i17 == 1) {
                        d26.N(obj9);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj9);
                Boolean bool = (Boolean) ((t3a) obj).c(zj.m);
                Boolean boolValueOf2 = Boolean.valueOf(bool != null ? bool.booleanValue() : true);
                xjVar.w = 1;
                return sg5Var.m(boolValueOf2, xjVar) == jc3Var ? jc3Var : woiVar;
            case 4:
                if (ja3Var instanceof l41) {
                    l41Var = (l41) ja3Var;
                    int i18 = l41Var.w;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        l41Var.w = i18 - Integer.MIN_VALUE;
                    } else {
                        l41Var = new l41(this, ja3Var);
                    }
                } else {
                    l41Var = new l41(this, ja3Var);
                }
                Object obj10 = l41Var.v;
                int i19 = l41Var.w;
                if (i19 != 0) {
                    if (i19 == 1) {
                        d26.N(obj10);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj10);
                if (!((Boolean) obj).booleanValue()) {
                    return woiVar;
                }
                l41Var.w = 1;
                return sg5Var.m(obj, l41Var) == jc3Var ? jc3Var : woiVar;
            case 5:
                if (ja3Var instanceof o41) {
                    o41Var = (o41) ja3Var;
                    int i20 = o41Var.w;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        o41Var.w = i20 - Integer.MIN_VALUE;
                    } else {
                        o41Var = new o41(this, ja3Var);
                    }
                } else {
                    o41Var = new o41(this, ja3Var);
                }
                Object obj11 = o41Var.v;
                int i21 = o41Var.w;
                if (i21 == 0) {
                    d26.N(obj11);
                    Boolean boolValueOf3 = Boolean.valueOf(((Number) obj).intValue() > 0);
                    o41Var.w = 1;
                    return sg5Var.m(boolValueOf3, o41Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i21 == 1) {
                    d26.N(obj11);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof s51) {
                    s51Var = (s51) ja3Var;
                    int i22 = s51Var.w;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        s51Var.w = i22 - Integer.MIN_VALUE;
                    } else {
                        s51Var = new s51(this, ja3Var);
                    }
                } else {
                    s51Var = new s51(this, ja3Var);
                }
                Object obj12 = s51Var.v;
                int i23 = s51Var.w;
                if (i23 != 0) {
                    if (i23 == 1) {
                        d26.N(obj12);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj12);
                Boolean bool2 = (Boolean) ((t3a) obj).c(n61.F);
                Boolean boolValueOf4 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                s51Var.w = 1;
                return sg5Var.m(boolValueOf4, s51Var) == jc3Var ? jc3Var : woiVar;
            case 7:
                if (ja3Var instanceof sw1) {
                    sw1Var = (sw1) ja3Var;
                    int i24 = sw1Var.w;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        sw1Var.w = i24 - Integer.MIN_VALUE;
                    } else {
                        sw1Var = new sw1(this, ja3Var);
                    }
                } else {
                    sw1Var = new sw1(this, ja3Var);
                }
                Object obj13 = sw1Var.v;
                int i25 = sw1Var.w;
                if (i25 != 0) {
                    if (i25 == 1) {
                        d26.N(obj13);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj13);
                t3a t3aVar = (t3a) obj;
                String str = (String) t3aVar.c(tw1.c);
                if (str == null) {
                    str = "SHOWS";
                }
                String str2 = str;
                String str3 = (String) t3aVar.c(tw1.d);
                String str4 = str3 == null ? "ALL_SHOWS" : str3;
                String str5 = (String) t3aVar.c(tw1.e);
                String str6 = str5 == null ? "ALL_SHOWS" : str5;
                String str7 = (String) t3aVar.c(tw1.f);
                if (str7 == null) {
                    str7 = "ALL_RELEASES";
                }
                String str8 = str7;
                String str9 = (String) t3aVar.c(tw1.g);
                if (str9 == null) {
                    str9 = "UPCOMING";
                }
                String str10 = str9;
                String str11 = (String) t3aVar.c(tw1.h);
                mp4 mp4Var = mp4.q;
                if (str11 != null) {
                    List listM1 = xcg.m1(str11, new String[]{","}, 6);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj14 : listM1) {
                        if (!xcg.X0((String) obj14)) {
                            arrayList4.add(obj14);
                        }
                    }
                    list = arrayList4;
                } else {
                    list = mp4Var;
                }
                String str12 = (String) t3aVar.c(tw1.i);
                if (str12 != null) {
                    List listM2 = xcg.m1(str12, new String[]{","}, 6);
                    ArrayList arrayList5 = new ArrayList();
                    for (Object obj15 : listM2) {
                        if (!xcg.X0((String) obj15)) {
                            arrayList5.add(obj15);
                        }
                    }
                    list2 = arrayList5;
                } else {
                    list2 = mp4Var;
                }
                String str13 = (String) t3aVar.c(tw1.j);
                if (str13 != null) {
                    List listM3 = xcg.m1(str13, new String[]{","}, 6);
                    ArrayList arrayList6 = new ArrayList();
                    for (Object obj16 : listM3) {
                        if (!xcg.X0((String) obj16)) {
                            arrayList6.add(obj16);
                        }
                    }
                    list3 = arrayList6;
                } else {
                    list3 = mp4Var;
                }
                String str14 = (String) t3aVar.c(tw1.k);
                if (str14 != null) {
                    List listM4 = xcg.m1(str14, new String[]{","}, 6);
                    ArrayList arrayList7 = new ArrayList();
                    for (Object obj17 : listM4) {
                        if (!xcg.X0((String) obj17)) {
                            arrayList7.add(obj17);
                        }
                    }
                    ArrayList arrayList8 = new ArrayList();
                    int size7 = arrayList7.size();
                    int i26 = 0;
                    while (i26 < size7) {
                        Object obj18 = arrayList7.get(i26);
                        i26++;
                        Integer numH0 = edg.H0((String) obj18);
                        if (numH0 != null) {
                            arrayList8.add(numH0);
                        }
                    }
                    list4 = arrayList8;
                } else {
                    list4 = mp4Var;
                }
                String str15 = (String) t3aVar.c(tw1.l);
                if (str15 != null) {
                    List listM5 = xcg.m1(str15, new String[]{","}, 6);
                    ArrayList arrayList9 = new ArrayList();
                    for (Object obj19 : listM5) {
                        if (!xcg.X0((String) obj19)) {
                            arrayList9.add(obj19);
                        }
                    }
                    ArrayList arrayList10 = new ArrayList();
                    int size8 = arrayList9.size();
                    while (i4 < size8) {
                        Object obj20 = arrayList9.get(i4);
                        i4++;
                        Integer numH1 = edg.H0((String) obj20);
                        if (numH1 != null) {
                            arrayList10.add(numH1);
                        }
                    }
                    list5 = arrayList10;
                } else {
                    list5 = mp4Var;
                }
                String str16 = (String) t3aVar.c(tw1.m);
                String str17 = str16 == null ? "" : str16;
                String str18 = (String) t3aVar.c(tw1.n);
                gw1 gw1Var = new gw1(str2, str4, str6, str8, str10, list, list2, list3, list4, list5, str17, str18 == null ? "" : str18);
                sw1Var.w = 1;
                return sg5Var.m(gw1Var, sw1Var) == jc3Var ? jc3Var : woiVar;
            case 8:
                if (ja3Var instanceof qj2) {
                    qj2Var = (qj2) ja3Var;
                    int i27 = qj2Var.w;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        qj2Var.w = i27 - Integer.MIN_VALUE;
                    } else {
                        qj2Var = new qj2(this, ja3Var);
                    }
                } else {
                    qj2Var = new qj2(this, ja3Var);
                }
                Object obj21 = qj2Var.v;
                int i28 = qj2Var.w;
                if (i28 != 0) {
                    if (i28 == 1) {
                        d26.N(obj21);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj21);
                Object obj22 = (Set) ((t3a) obj).c(rj2.c);
                if (obj22 == null) {
                    obj22 = tp4.q;
                }
                qj2Var.w = 1;
                return sg5Var.m(obj22, qj2Var) == jc3Var ? jc3Var : woiVar;
            case 9:
                if (ja3Var instanceof hq2) {
                    hq2Var = (hq2) ja3Var;
                    int i29 = hq2Var.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        hq2Var.w = i29 - Integer.MIN_VALUE;
                    } else {
                        hq2Var = new hq2(this, ja3Var);
                    }
                } else {
                    hq2Var = new hq2(this, ja3Var);
                }
                Object obj23 = hq2Var.v;
                int i30 = hq2Var.w;
                if (i30 == 0) {
                    d26.N(obj23);
                    Object objC = ((t3a) obj).c(iq2.c);
                    hq2Var.w = 1;
                    return sg5Var.m(objC, hq2Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i30 == 1) {
                    d26.N(obj23);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 10:
                if (ja3Var instanceof er2) {
                    er2Var = (er2) ja3Var;
                    int i31 = er2Var.w;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        er2Var.w = i31 - Integer.MIN_VALUE;
                    } else {
                        er2Var = new er2(this, ja3Var);
                    }
                } else {
                    er2Var = new er2(this, ja3Var);
                }
                Object obj24 = er2Var.v;
                int i32 = er2Var.w;
                if (i32 != 0) {
                    if (i32 == 1) {
                        d26.N(obj24);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj24);
                String str19 = (String) ((t3a) obj).c(fr2.c);
                if (str19 != null) {
                    ws4 ws4Var = br2.w;
                    g2 g2VarE = tb2.e(ws4Var, ws4Var);
                    while (g2VarE.hasNext()) {
                        Object next = g2VarE.next();
                        if (e77.i(((br2) next).name(), str19)) {
                            obj4 = next;
                            br2Var = (br2) obj4;
                            if (br2Var == null) {
                                br2Var = br2.q;
                            }
                        }
                    }
                    br2Var = (br2) obj4;
                    if (br2Var == null) {
                        br2Var = br2.q;
                    }
                } else {
                    br2Var = br2.q;
                }
                er2Var.w = 1;
                return sg5Var.m(br2Var, er2Var) == jc3Var ? jc3Var : woiVar;
            case 11:
                if (ja3Var instanceof a63) {
                    a63Var = (a63) ja3Var;
                    int i33 = a63Var.w;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        a63Var.w = i33 - Integer.MIN_VALUE;
                    } else {
                        a63Var = new a63(this, ja3Var);
                    }
                } else {
                    a63Var = new a63(this, ja3Var);
                }
                Object obj25 = a63Var.v;
                int i34 = a63Var.w;
                if (i34 != 0) {
                    if (i34 == 1) {
                        d26.N(obj25);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj25);
                if (!(obj instanceof l63)) {
                    return woiVar;
                }
                a63Var.w = 1;
                return sg5Var.m(obj, a63Var) == jc3Var ? jc3Var : woiVar;
            case 12:
                if (ja3Var instanceof ud3) {
                    ud3Var = (ud3) ja3Var;
                    int i35 = ud3Var.w;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        ud3Var.w = i35 - Integer.MIN_VALUE;
                    } else {
                        ud3Var = new ud3(this, ja3Var);
                    }
                } else {
                    ud3Var = new ud3(this, ja3Var);
                }
                Object obj26 = ud3Var.v;
                int i36 = ud3Var.w;
                if (i36 == 0) {
                    d26.N(obj26);
                    String string = xcg.y1((String) obj).toString();
                    ud3Var.w = 1;
                    return sg5Var.m(string, ud3Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i36 == 1) {
                    d26.N(obj26);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof ba4) {
                    ba4Var = (ba4) ja3Var;
                    int i37 = ba4Var.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        ba4Var.w = i37 - Integer.MIN_VALUE;
                    } else {
                        ba4Var = new ba4(this, ja3Var);
                    }
                } else {
                    ba4Var = new ba4(this, ja3Var);
                }
                Object obj27 = ba4Var.v;
                int i38 = ba4Var.w;
                if (i38 != 0) {
                    if (i38 == 1) {
                        d26.N(obj27);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj27);
                try {
                    s4cVarValueOf = s4c.valueOf(((w4c) obj).Z);
                    break;
                } catch (Exception unused) {
                    s4cVarValueOf = s4c.q;
                }
                ba4Var.w = 1;
                return sg5Var.m(s4cVarValueOf, ba4Var) == jc3Var ? jc3Var : woiVar;
            case 14:
                return a((rg5) obj, ja3Var);
            case 15:
                if (ja3Var instanceof dm5) {
                    dm5Var = (dm5) ja3Var;
                    int i39 = dm5Var.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        dm5Var.w = i39 - Integer.MIN_VALUE;
                    } else {
                        dm5Var = new dm5(this, ja3Var);
                    }
                } else {
                    dm5Var = new dm5(this, ja3Var);
                }
                Object obj28 = dm5Var.v;
                int i40 = dm5Var.w;
                if (i40 != 0) {
                    if (i40 == 1) {
                        d26.N(obj28);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj28);
                List<eck> list6 = (List) obj;
                if (list6 == null || !list6.isEmpty()) {
                    for (eck eckVar : list6) {
                        if (!eckVar.b.a() && eckVar.b != dck.x) {
                            z = true;
                        }
                    }
                }
                Boolean boolValueOf5 = Boolean.valueOf(z);
                dm5Var.w = 1;
                return sg5Var.m(boolValueOf5, dm5Var) == jc3Var ? jc3Var : woiVar;
            case 16:
                if (ja3Var instanceof bx5) {
                    bx5Var = (bx5) ja3Var;
                    int i41 = bx5Var.w;
                    if ((i41 & Integer.MIN_VALUE) != 0) {
                        bx5Var.w = i41 - Integer.MIN_VALUE;
                    } else {
                        bx5Var = new bx5(this, ja3Var);
                    }
                } else {
                    bx5Var = new bx5(this, ja3Var);
                }
                Object obj29 = bx5Var.v;
                int i42 = bx5Var.w;
                if (i42 == 0) {
                    d26.N(obj29);
                    String string2 = xcg.y1((String) obj).toString();
                    bx5Var.w = 1;
                    return sg5Var.m(string2, bx5Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i42 == 1) {
                    d26.N(obj29);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 17:
                if (ja3Var instanceof vh6) {
                    vh6Var = (vh6) ja3Var;
                    int i43 = vh6Var.w;
                    if ((i43 & Integer.MIN_VALUE) != 0) {
                        vh6Var.w = i43 - Integer.MIN_VALUE;
                    } else {
                        vh6Var = new vh6(this, ja3Var);
                    }
                } else {
                    vh6Var = new vh6(this, ja3Var);
                }
                Object obj30 = vh6Var.v;
                int i44 = vh6Var.w;
                if (i44 != 0) {
                    if (i44 == 1) {
                        d26.N(obj30);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj30);
                Long l = (Long) ((t3a) obj).c(yh6.t);
                Long l2 = new Long(l != null ? l.longValue() : 0L);
                vh6Var.w = 1;
                return sg5Var.m(l2, vh6Var) == jc3Var ? jc3Var : woiVar;
            case 18:
                if (ja3Var instanceof i87) {
                    i87Var = (i87) ja3Var;
                    int i45 = i87Var.w;
                    if ((i45 & Integer.MIN_VALUE) != 0) {
                        i87Var.w = i45 - Integer.MIN_VALUE;
                    } else {
                        i87Var = new i87(this, ja3Var);
                    }
                } else {
                    i87Var = new i87(this, ja3Var);
                }
                Object obj31 = i87Var.v;
                int i46 = i87Var.w;
                if (i46 != 0) {
                    if (i46 == 1) {
                        d26.N(obj31);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj31);
                String str20 = (String) obj;
                Boolean boolValueOf6 = Boolean.valueOf(!(str20 == null || xcg.X0(str20)));
                i87Var.w = 1;
                return sg5Var.m(boolValueOf6, i87Var) == jc3Var ? jc3Var : woiVar;
            case 19:
                if (ja3Var instanceof x18) {
                    x18Var = (x18) ja3Var;
                    int i47 = x18Var.w;
                    if ((i47 & Integer.MIN_VALUE) != 0) {
                        x18Var.w = i47 - Integer.MIN_VALUE;
                    } else {
                        x18Var = new x18(this, ja3Var);
                    }
                } else {
                    x18Var = new x18(this, ja3Var);
                }
                Object obj32 = x18Var.v;
                int i48 = x18Var.w;
                if (i48 == 0) {
                    d26.N(obj32);
                    mx6 mx6Var = ((d18) obj).b;
                    x18Var.w = 1;
                    return sg5Var.m(mx6Var, x18Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i48 == 1) {
                    d26.N(obj32);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 20:
                if (ja3Var instanceof o28) {
                    o28Var = (o28) ja3Var;
                    int i49 = o28Var.w;
                    if ((i49 & Integer.MIN_VALUE) != 0) {
                        o28Var.w = i49 - Integer.MIN_VALUE;
                    } else {
                        o28Var = new o28(this, ja3Var);
                    }
                } else {
                    o28Var = new o28(this, ja3Var);
                }
                Object obj33 = o28Var.v;
                int i50 = o28Var.w;
                if (i50 == 0) {
                    d26.N(obj33);
                    Set setD1 = ql2.D1((List) obj);
                    o28Var.w = 1;
                    return sg5Var.m(setD1, o28Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i50 == 1) {
                    d26.N(obj33);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 21:
                if (ja3Var instanceof u28) {
                    u28Var = (u28) ja3Var;
                    int i51 = u28Var.w;
                    if ((i51 & Integer.MIN_VALUE) != 0) {
                        u28Var.w = i51 - Integer.MIN_VALUE;
                    } else {
                        u28Var = new u28(this, ja3Var);
                    }
                } else {
                    u28Var = new u28(this, ja3Var);
                }
                Object obj34 = u28Var.v;
                int i52 = u28Var.w;
                if (i52 != 0) {
                    if (i52 == 1) {
                        d26.N(obj34);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj34);
                ArrayList arrayList11 = new ArrayList();
                for (Object obj35 : (List) obj) {
                    wh9 wh9Var = ((pb8) obj35).c;
                    if (wh9Var == wh9.t || wh9Var == wh9.u || wh9Var == wh9.v || wh9Var == wh9.w || wh9Var == wh9.z) {
                        arrayList11.add(obj35);
                    }
                }
                ArrayList arrayList12 = new ArrayList(rl2.t0(arrayList11, 10));
                int size9 = arrayList11.size();
                while (i3 < size9) {
                    Object obj36 = arrayList11.get(i3);
                    i3++;
                    arrayList12.add(gk7.K((pb8) obj36));
                }
                u28Var.w = 1;
                return sg5Var.m(arrayList12, u28Var) == jc3Var ? jc3Var : woiVar;
            case 22:
                if (ja3Var instanceof c38) {
                    c38Var = (c38) ja3Var;
                    int i53 = c38Var.w;
                    if ((i53 & Integer.MIN_VALUE) != 0) {
                        c38Var.w = i53 - Integer.MIN_VALUE;
                    } else {
                        c38Var = new c38(this, ja3Var);
                    }
                } else {
                    c38Var = new c38(this, ja3Var);
                }
                Object obj37 = c38Var.v;
                int i54 = c38Var.w;
                if (i54 == 0) {
                    d26.N(obj37);
                    Set setD2 = ql2.D1((List) obj);
                    c38Var.w = 1;
                    return sg5Var.m(setD2, c38Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i54 == 1) {
                    d26.N(obj37);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 23:
                if (ja3Var instanceof h29) {
                    h29Var = (h29) ja3Var;
                    int i55 = h29Var.w;
                    if ((i55 & Integer.MIN_VALUE) != 0) {
                        h29Var.w = i55 - Integer.MIN_VALUE;
                    } else {
                        h29Var = new h29(this, ja3Var);
                    }
                } else {
                    h29Var = new h29(this, ja3Var);
                }
                Object obj38 = h29Var.v;
                int i56 = h29Var.w;
                if (i56 != 0) {
                    if (i56 == 1) {
                        d26.N(obj38);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj38);
                n29 n29Var = (n29) obj;
                int i57 = n29Var.a;
                int i58 = n29Var.b;
                if (i58 < 0) {
                    i58 = 0;
                }
                int iU = zsk.u(i57, 0, i58);
                int i59 = n29Var.b;
                int i60 = i59 - iU;
                fn3 fn3Var = new fn3(i60 < 0 ? 0 : i60, i59, n29Var.c, iU == 0 ? dn3.u : ((double) iU) < ((double) i59) * 0.1d ? dn3.t : dn3.q, en3.q);
                h29Var.w = 1;
                return sg5Var.m(fn3Var, h29Var) == jc3Var ? jc3Var : woiVar;
            case 24:
                if (ja3Var instanceof le9) {
                    le9Var = (le9) ja3Var;
                    int i61 = le9Var.w;
                    if ((i61 & Integer.MIN_VALUE) != 0) {
                        le9Var.w = i61 - Integer.MIN_VALUE;
                    } else {
                        le9Var = new le9(this, ja3Var);
                    }
                } else {
                    le9Var = new le9(this, ja3Var);
                }
                Object obj39 = le9Var.v;
                int i62 = le9Var.w;
                if (i62 == 0) {
                    d26.N(obj39);
                    Set setD3 = ql2.D1((List) obj);
                    le9Var.w = 1;
                    return sg5Var.m(setD3, le9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i62 == 1) {
                    d26.N(obj39);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 25:
                if (ja3Var instanceof ne9) {
                    ne9Var = (ne9) ja3Var;
                    int i63 = ne9Var.w;
                    if ((i63 & Integer.MIN_VALUE) != 0) {
                        ne9Var.w = i63 - Integer.MIN_VALUE;
                    } else {
                        ne9Var = new ne9(this, ja3Var);
                    }
                } else {
                    ne9Var = new ne9(this, ja3Var);
                }
                Object obj40 = ne9Var.v;
                int i64 = ne9Var.w;
                if (i64 == 0) {
                    d26.N(obj40);
                    Set setD4 = ql2.D1((List) obj);
                    ne9Var.w = 1;
                    return sg5Var.m(setD4, ne9Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i64 == 1) {
                    d26.N(obj40);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 26:
                if (ja3Var instanceof te9) {
                    te9Var = (te9) ja3Var;
                    int i65 = te9Var.w;
                    if ((i65 & Integer.MIN_VALUE) != 0) {
                        te9Var.w = i65 - Integer.MIN_VALUE;
                    } else {
                        te9Var = new te9(this, ja3Var);
                    }
                } else {
                    te9Var = new te9(this, ja3Var);
                }
                Object obj41 = te9Var.v;
                int i66 = te9Var.w;
                if (i66 != 0) {
                    if (i66 == 1) {
                        d26.N(obj41);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj41);
                Boolean bool3 = (Boolean) obj;
                Boolean boolValueOf7 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
                te9Var.w = 1;
                return sg5Var.m(boolValueOf7, te9Var) == jc3Var ? jc3Var : woiVar;
            case 27:
                return b(ja3Var, obj);
            case 28:
                return c(ja3Var, obj);
            default:
                if (ja3Var instanceof vq9) {
                    vq9Var = (vq9) ja3Var;
                    int i67 = vq9Var.w;
                    if ((i67 & Integer.MIN_VALUE) != 0) {
                        vq9Var.w = i67 - Integer.MIN_VALUE;
                    } else {
                        vq9Var = new vq9(this, ja3Var);
                    }
                } else {
                    vq9Var = new vq9(this, ja3Var);
                }
                Object obj42 = vq9Var.v;
                int i68 = vq9Var.w;
                if (i68 != 0) {
                    if (i68 == 1) {
                        d26.N(obj42);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj42);
                Boolean bool4 = (Boolean) ((t3a) obj).c(zq9.d);
                Boolean boolValueOf8 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false);
                vq9Var.w = 1;
                return sg5Var.m(boolValueOf8, vq9Var) == jc3Var ? jc3Var : woiVar;
        }
    }

    public /* synthetic */ e9(sg5 sg5Var, byte b) {
        this.q = b;
        this.t = sg5Var;
    }
}
