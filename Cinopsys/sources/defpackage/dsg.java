package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class dsg implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;

    public /* synthetic */ dsg(sg5 sg5Var, byte b) {
        this.q = b;
        this.t = sg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x0220  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:176:0x032f  */
    /* JADX WARN: Code duplicated, block: B:199:0x039a  */
    /* JADX WARN: Code duplicated, block: B:218:0x03df  */
    /* JADX WARN: Code duplicated, block: B:243:0x0453  */
    /* JADX WARN: Code duplicated, block: B:258:0x0492  */
    /* JADX WARN: Code duplicated, block: B:273:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:28:0x0079  */
    /* JADX WARN: Code duplicated, block: B:292:0x051d  */
    /* JADX WARN: Code duplicated, block: B:311:0x0569  */
    /* JADX WARN: Code duplicated, block: B:330:0x05b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:70:0x0129  */
    /* JADX WARN: Code duplicated, block: B:93:0x0195  */
    /* JADX WARN: Code duplicated, block: B:9:0x002b  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        csg csgVar;
        rsg rsgVar;
        tsg tsgVar;
        vsg vsgVar;
        i7h i7hVar;
        k7h k7hVar;
        quh quhVar;
        b5j b5jVar;
        e5j e5jVar;
        g5j g5jVar;
        i5j i5jVar;
        k5j k5jVar;
        int i;
        m5j m5jVar;
        kxj kxjVar;
        int i2;
        h0k h0kVar;
        t7k t7kVar;
        byte b = this.q;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        Object obj2 = jc3.q;
        Object fn3Var = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof csg) {
                    csgVar = (csg) ja3Var;
                    int i6 = csgVar.w;
                    if ((i6 & Integer.MIN_VALUE) != 0) {
                        csgVar.w = i6 - Integer.MIN_VALUE;
                    } else {
                        csgVar = new csg(this, ja3Var);
                    }
                } else {
                    csgVar = new csg(this, ja3Var);
                }
                Object obj3 = csgVar.v;
                int i7 = csgVar.w;
                if (i7 != 0) {
                    if (i7 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                Boolean bool = (Boolean) ((t3a) obj).c(zsg.C);
                Object objValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                csgVar.w = 1;
                return sg5Var.m(objValueOf, csgVar) == obj2 ? obj2 : woiVar;
            case 1:
                if (ja3Var instanceof rsg) {
                    rsgVar = (rsg) ja3Var;
                    int i8 = rsgVar.w;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        rsgVar.w = i8 - Integer.MIN_VALUE;
                    } else {
                        rsgVar = new rsg(this, ja3Var);
                    }
                } else {
                    rsgVar = new rsg(this, ja3Var);
                }
                Object obj4 = rsgVar.v;
                int i9 = rsgVar.w;
                if (i9 != 0) {
                    if (i9 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                Boolean bool2 = (Boolean) ((t3a) obj).c(zsg.u);
                Object objValueOf2 = Boolean.valueOf(bool2 != null ? bool2.booleanValue() : false);
                rsgVar.w = 1;
                return sg5Var.m(objValueOf2, rsgVar) == obj2 ? obj2 : woiVar;
            case 2:
                if (ja3Var instanceof tsg) {
                    tsgVar = (tsg) ja3Var;
                    int i10 = tsgVar.w;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        tsgVar.w = i10 - Integer.MIN_VALUE;
                    } else {
                        tsgVar = new tsg(this, ja3Var);
                    }
                } else {
                    tsgVar = new tsg(this, ja3Var);
                }
                Object obj5 = tsgVar.v;
                int i11 = tsgVar.w;
                if (i11 != 0) {
                    if (i11 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                Boolean bool3 = (Boolean) ((t3a) obj).c(zsg.x);
                Object objValueOf3 = Boolean.valueOf(bool3 != null ? bool3.booleanValue() : false);
                tsgVar.w = 1;
                return sg5Var.m(objValueOf3, tsgVar) == obj2 ? obj2 : woiVar;
            case 3:
                if (ja3Var instanceof vsg) {
                    vsgVar = (vsg) ja3Var;
                    int i12 = vsgVar.w;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        vsgVar.w = i12 - Integer.MIN_VALUE;
                    } else {
                        vsgVar = new vsg(this, ja3Var);
                    }
                } else {
                    vsgVar = new vsg(this, ja3Var);
                }
                Object obj6 = vsgVar.v;
                int i13 = vsgVar.w;
                if (i13 != 0) {
                    if (i13 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                Boolean bool4 = (Boolean) ((t3a) obj).c(zsg.w);
                Object objValueOf4 = Boolean.valueOf(bool4 != null ? bool4.booleanValue() : false);
                vsgVar.w = 1;
                return sg5Var.m(objValueOf4, vsgVar) == obj2 ? obj2 : woiVar;
            case 4:
                if (ja3Var instanceof i7h) {
                    i7hVar = (i7h) ja3Var;
                    int i14 = i7hVar.w;
                    if ((i14 & Integer.MIN_VALUE) != 0) {
                        i7hVar.w = i14 - Integer.MIN_VALUE;
                    } else {
                        i7hVar = new i7h(this, ja3Var);
                    }
                } else {
                    i7hVar = new i7h(this, ja3Var);
                }
                Object obj7 = i7hVar.v;
                int i15 = i7hVar.w;
                if (i15 == 0) {
                    d26.N(obj7);
                    Object objValueOf5 = Boolean.valueOf(((m7h) obj).f);
                    i7hVar.w = 1;
                    return sg5Var.m(objValueOf5, i7hVar) == obj2 ? obj2 : woiVar;
                }
                if (i15 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof k7h) {
                    k7hVar = (k7h) ja3Var;
                    int i16 = k7hVar.w;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        k7hVar.w = i16 - Integer.MIN_VALUE;
                    } else {
                        k7hVar = new k7h(this, ja3Var);
                    }
                } else {
                    k7hVar = new k7h(this, ja3Var);
                }
                Object obj8 = k7hVar.v;
                int i17 = k7hVar.w;
                if (i17 == 0) {
                    d26.N(obj8);
                    Object objC = ((t3a) obj).c(l7h.m);
                    k7hVar.w = 1;
                    return sg5Var.m(objC, k7hVar) == obj2 ? obj2 : woiVar;
                }
                if (i17 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof quh) {
                    quhVar = (quh) ja3Var;
                    int i18 = quhVar.w;
                    if ((i18 & Integer.MIN_VALUE) != 0) {
                        quhVar.w = i18 - Integer.MIN_VALUE;
                    } else {
                        quhVar = new quh(this, ja3Var);
                    }
                } else {
                    quhVar = new quh(this, ja3Var);
                }
                Object obj9 = quhVar.v;
                int i19 = quhVar.w;
                if (i19 != 0) {
                    if (i19 == 1) {
                        d26.N(obj9);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj9);
                ArrayList arrayList = new ArrayList();
                for (kq2 kq2Var : (List) obj) {
                    String str = kq2Var.b;
                    iyc.t.getClass();
                    iyc iycVarL = okb.l(str);
                    k3b k3bVar = iycVarL != null ? new k3b(new Long(kq2Var.a), iycVarL) : null;
                    if (k3bVar != null) {
                        arrayList.add(k3bVar);
                    }
                }
                Object objB0 = jk8.b0(arrayList);
                quhVar.w = 1;
                return sg5Var.m(objB0, quhVar) == obj2 ? obj2 : woiVar;
            case 7:
                if (ja3Var instanceof b5j) {
                    b5jVar = (b5j) ja3Var;
                    int i20 = b5jVar.w;
                    if ((i20 & Integer.MIN_VALUE) != 0) {
                        b5jVar.w = i20 - Integer.MIN_VALUE;
                    } else {
                        b5jVar = new b5j(this, ja3Var);
                    }
                } else {
                    b5jVar = new b5j(this, ja3Var);
                }
                Object obj10 = b5jVar.v;
                int i21 = b5jVar.w;
                if (i21 != 0) {
                    if (i21 == 1) {
                        d26.N(obj10);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj10);
                Integer num = (Integer) obj;
                Object num2 = new Integer(num != null ? num.intValue() : 0);
                b5jVar.w = 1;
                return sg5Var.m(num2, b5jVar) == obj2 ? obj2 : woiVar;
            case 8:
                if (ja3Var instanceof e5j) {
                    e5jVar = (e5j) ja3Var;
                    int i22 = e5jVar.w;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        e5jVar.w = i22 - Integer.MIN_VALUE;
                    } else {
                        e5jVar = new e5j(this, ja3Var);
                    }
                } else {
                    e5jVar = new e5j(this, ja3Var);
                }
                Object obj11 = e5jVar.v;
                int i23 = e5jVar.w;
                if (i23 != 0) {
                    if (i23 == 1) {
                        d26.N(obj11);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj11);
                List<wx4> list = (List) obj;
                int iQ = kk8.Q(rl2.t0(list, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                for (wx4 wx4Var : list) {
                    linkedHashMap.put(new Integer(wx4Var.a), Boolean.valueOf(wx4Var.b));
                }
                e5jVar.w = 1;
                return sg5Var.m(linkedHashMap, e5jVar) == obj2 ? obj2 : woiVar;
            case 9:
                if (ja3Var instanceof g5j) {
                    g5jVar = (g5j) ja3Var;
                    int i24 = g5jVar.w;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        g5jVar.w = i24 - Integer.MIN_VALUE;
                    } else {
                        g5jVar = new g5j(this, ja3Var);
                    }
                } else {
                    g5jVar = new g5j(this, ja3Var);
                }
                Object obj12 = g5jVar.v;
                int i25 = g5jVar.w;
                if (i25 != 0) {
                    if (i25 == 1) {
                        d26.N(obj12);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj12);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj13 : (List) obj) {
                    if (((xx4) obj13).b != null) {
                        arrayList2.add(obj13);
                    }
                }
                int iQ2 = kk8.Q(rl2.t0(arrayList2, 10));
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
                int size = arrayList2.size();
                while (i5 < size) {
                    Object obj14 = arrayList2.get(i5);
                    i5++;
                    xx4 xx4Var = (xx4) obj14;
                    Integer num3 = new Integer(xx4Var.a);
                    String str2 = xx4Var.b;
                    str2.getClass();
                    linkedHashMap2.put(num3, str2);
                }
                g5jVar.w = 1;
                return sg5Var.m(linkedHashMap2, g5jVar) == obj2 ? obj2 : woiVar;
            case 10:
                if (ja3Var instanceof i5j) {
                    i5jVar = (i5j) ja3Var;
                    int i26 = i5jVar.w;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        i5jVar.w = i26 - Integer.MIN_VALUE;
                    } else {
                        i5jVar = new i5j(this, ja3Var);
                    }
                } else {
                    i5jVar = new i5j(this, ja3Var);
                }
                Object obj15 = i5jVar.v;
                int i27 = i5jVar.w;
                if (i27 != 0) {
                    if (i27 == 1) {
                        d26.N(obj15);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj15);
                ArrayList arrayList3 = new ArrayList();
                for (Object obj16 : (List) obj) {
                    c1f c1fVar = (c1f) obj16;
                    int i28 = c1fVar.c;
                    if (i28 > 0 && c1fVar.d >= i28) {
                        arrayList3.add(obj16);
                    }
                }
                ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                int size2 = arrayList3.size();
                while (i4 < size2) {
                    Object obj17 = arrayList3.get(i4);
                    i4++;
                    c1f c1fVar2 = (c1f) obj17;
                    arrayList4.add(new k3b(c1fVar2.a, new Integer(c1fVar2.b)));
                }
                Object objD1 = ql2.D1(arrayList4);
                i5jVar.w = 1;
                return sg5Var.m(objD1, i5jVar) == obj2 ? obj2 : woiVar;
            case 11:
                if (ja3Var instanceof k5j) {
                    k5jVar = (k5j) ja3Var;
                    int i29 = k5jVar.w;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        k5jVar.w = i29 - Integer.MIN_VALUE;
                    } else {
                        k5jVar = new k5j(this, ja3Var);
                    }
                } else {
                    k5jVar = new k5j(this, ja3Var);
                }
                Object obj18 = k5jVar.v;
                int i30 = k5jVar.w;
                if (i30 != 0) {
                    if (i30 == 1) {
                        d26.N(obj18);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj18);
                ArrayList arrayList5 = new ArrayList();
                for (Object obj19 : (List) obj) {
                    c1f c1fVar3 = (c1f) obj19;
                    int i31 = c1fVar3.d;
                    if (i31 > 0 && ((i = c1fVar3.c) <= 0 || i31 < i)) {
                        arrayList5.add(obj19);
                    }
                }
                ArrayList arrayList6 = new ArrayList(rl2.t0(arrayList5, 10));
                int size3 = arrayList5.size();
                while (i3 < size3) {
                    Object obj20 = arrayList5.get(i3);
                    i3++;
                    c1f c1fVar4 = (c1f) obj20;
                    arrayList6.add(new k3b(c1fVar4.a, new Integer(c1fVar4.b)));
                }
                Object objD2 = ql2.D1(arrayList6);
                k5jVar.w = 1;
                return sg5Var.m(objD2, k5jVar) == obj2 ? obj2 : woiVar;
            case 12:
                if (ja3Var instanceof m5j) {
                    m5jVar = (m5j) ja3Var;
                    int i32 = m5jVar.w;
                    if ((i32 & Integer.MIN_VALUE) != 0) {
                        m5jVar.w = i32 - Integer.MIN_VALUE;
                    } else {
                        m5jVar = new m5j(this, ja3Var);
                    }
                } else {
                    m5jVar = new m5j(this, ja3Var);
                }
                Object obj21 = m5jVar.v;
                int i33 = m5jVar.w;
                if (i33 != 0) {
                    if (i33 == 1) {
                        d26.N(obj21);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj21);
                List<wv4> list2 = (List) obj;
                int iQ3 = kk8.Q(rl2.t0(list2, 10));
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ3 >= 16 ? iQ3 : 16);
                for (wv4 wv4Var : list2) {
                    linkedHashMap3.put(new Integer(wv4Var.a), new Integer(wv4Var.b));
                }
                m5jVar.w = 1;
                return sg5Var.m(linkedHashMap3, m5jVar) == obj2 ? obj2 : woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof kxj) {
                    kxjVar = (kxj) ja3Var;
                    int i34 = kxjVar.w;
                    if ((i34 & Integer.MIN_VALUE) != 0) {
                        kxjVar.w = i34 - Integer.MIN_VALUE;
                    } else {
                        kxjVar = new kxj(this, ja3Var);
                    }
                } else {
                    kxjVar = new kxj(this, ja3Var);
                }
                Object obj22 = kxjVar.v;
                int i35 = kxjVar.w;
                if (i35 != 0) {
                    if (i35 == 1) {
                        d26.N(obj22);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj22);
                mxj mxjVar = (mxj) obj;
                if (mxjVar != null) {
                    int iU = zsk.u(mxjVar.a, 0, mxjVar.b);
                    int i36 = mxjVar.b;
                    fn3Var = new fn3(i36 - iU, i36, mxjVar.c, iU == 0 ? dn3.u : ((double) iU) < ((double) i36) * 0.1d ? dn3.t : dn3.q, null);
                    i2 = 1;
                } else {
                    i2 = 1;
                }
                kxjVar.w = i2;
                return sg5Var.m(fn3Var, kxjVar) == obj2 ? obj2 : woiVar;
            case 14:
                if (ja3Var instanceof h0k) {
                    h0kVar = (h0k) ja3Var;
                    int i37 = h0kVar.w;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        h0kVar.w = i37 - Integer.MIN_VALUE;
                    } else {
                        h0kVar = new h0k(this, ja3Var);
                    }
                } else {
                    h0kVar = new h0k(this, ja3Var);
                }
                Object obj23 = h0kVar.v;
                int i38 = h0kVar.w;
                if (i38 == 0) {
                    d26.N(obj23);
                    Object objD3 = ql2.D1((List) obj);
                    h0kVar.w = 1;
                    return sg5Var.m(objD3, h0kVar) == obj2 ? obj2 : woiVar;
                }
                if (i38 == 1) {
                    d26.N(obj23);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof t7k) {
                    t7kVar = (t7k) ja3Var;
                    int i39 = t7kVar.w;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        t7kVar.w = i39 - Integer.MIN_VALUE;
                    } else {
                        t7kVar = new t7k(this, ja3Var);
                    }
                } else {
                    t7kVar = new t7k(this, ja3Var);
                }
                Object obj24 = t7kVar.v;
                int i40 = t7kVar.w;
                if (i40 != 0) {
                    if (i40 == 1) {
                        d26.N(obj24);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj24);
                Integer num4 = (Integer) tb2.j((t3a) obj, "widget_global_opacity");
                Object num5 = new Integer(num4 != null ? num4.intValue() : 75);
                t7kVar.w = 1;
                return sg5Var.m(num5, t7kVar) == obj2 ? obj2 : woiVar;
        }
    }
}
