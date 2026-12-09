package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class twc implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ List u;

    public /* synthetic */ twc(sg5 sg5Var, List list, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = list;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0299  */
    /* JADX WARN: Code duplicated, block: B:49:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:95:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:9:0x002f  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        swc swcVar;
        String str;
        String str2;
        String str3;
        wwc wwcVar;
        orc orcVar;
        String str4;
        String str5;
        ywc ywcVar;
        prc prcVar;
        String str6;
        String str7;
        Integer num;
        String str8;
        axc axcVar;
        qrc qrcVar;
        String str9;
        String str10;
        byte b = this.q;
        woi woiVar = woi.a;
        List<zv4> list = this.u;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        int i = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof swc) {
                    swcVar = (swc) ja3Var;
                    int i2 = swcVar.w;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        swcVar.w = i2 - Integer.MIN_VALUE;
                    } else {
                        swcVar = new swc(this, ja3Var);
                    }
                } else {
                    swcVar = new swc(this, ja3Var);
                }
                Object obj2 = swcVar.v;
                int i3 = swcVar.w;
                if (i3 != 0) {
                    if (i3 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                List list2 = (List) obj;
                int iQ = kk8.Q(rl2.t0(list2, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ >= 16 ? iQ : 16);
                for (Object obj3 : list2) {
                    linkedHashMap.put(((rb9) obj3).b, obj3);
                }
                ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
                for (zv4 zv4Var : list) {
                    rb9 rb9Var = (rb9) linkedHashMap.get(zv4Var.a);
                    int i4 = zv4Var.d;
                    Double d = zv4Var.e;
                    String str11 = zv4Var.f;
                    String str12 = str11 == null ? "" : str11;
                    String str13 = zv4Var.a;
                    int i5 = zv4Var.b;
                    LinkedHashMap linkedHashMap2 = linkedHashMap;
                    int i6 = zv4Var.c;
                    String str14 = zv4Var.g;
                    String str15 = (rb9Var == null || (str3 = rb9Var.g) == null) ? "Unknown Show" : str3;
                    if (rb9Var != null) {
                        String str16 = rb9Var.m;
                        str2 = rb9Var.n;
                        str = str16;
                    } else {
                        str = null;
                        str2 = null;
                    }
                    arrayList.add(new nrc(i4, str12, str13, i5, i6, str14, str15, str, str2, (String) null, zv4Var.h, rb9Var != null ? rb9Var.c : null, d, 4096));
                    linkedHashMap = linkedHashMap2;
                }
                swcVar.w = 1;
                return sg5Var.m(arrayList, swcVar) == jc3Var ? jc3Var : woiVar;
            case 1:
                if (ja3Var instanceof wwc) {
                    wwcVar = (wwc) ja3Var;
                    int i7 = wwcVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        wwcVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        wwcVar = new wwc(this, ja3Var);
                    }
                } else {
                    wwcVar = new wwc(this, ja3Var);
                }
                Object obj4 = wwcVar.v;
                int i8 = wwcVar.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                List list3 = (List) obj;
                int iQ2 = kk8.Q(rl2.t0(list3, 10));
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iQ2 >= 16 ? iQ2 : 16);
                for (Object obj5 : list3) {
                    linkedHashMap3.put(((rb9) obj5).b, obj5);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    n0a n0aVar = (n0a) it.next();
                    Integer num2 = n0aVar.i;
                    if (num2 != null) {
                        int iIntValue = num2.intValue();
                        rb9 rb9Var2 = (rb9) linkedHashMap3.get(n0aVar.b);
                        Double d2 = n0aVar.j;
                        String str17 = n0aVar.m;
                        String str18 = str17 == null ? "" : str17;
                        String str19 = n0aVar.b;
                        String str20 = n0aVar.f;
                        Integer num3 = n0aVar.g;
                        if (rb9Var2 != null) {
                            str4 = rb9Var2.m;
                            str5 = rb9Var2.n;
                        } else {
                            str4 = null;
                            str5 = null;
                        }
                        orcVar = new orc(iIntValue, str18, str19, str20, num3, str4, str5, n0aVar.p, n0aVar.c, d2, 512);
                    } else {
                        orcVar = null;
                    }
                    if (orcVar != null) {
                        arrayList2.add(orcVar);
                    }
                    linkedHashMap3 = linkedHashMap3;
                }
                wwcVar.w = 1;
                return sg5Var.m(arrayList2, wwcVar) == jc3Var ? jc3Var : woiVar;
            case 2:
                if (ja3Var instanceof ywc) {
                    ywcVar = (ywc) ja3Var;
                    int i9 = ywcVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        ywcVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        ywcVar = new ywc(this, ja3Var);
                    }
                } else {
                    ywcVar = new ywc(this, ja3Var);
                }
                Object obj6 = ywcVar.v;
                int i10 = ywcVar.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                List list4 = (List) obj;
                int iQ3 = kk8.Q(rl2.t0(list4, 10));
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(iQ3 >= 16 ? iQ3 : 16);
                for (Object obj7 : list4) {
                    linkedHashMap4.put(((rb9) obj7).b, obj7);
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    xzd xzdVar = (xzd) it2.next();
                    rb9 rb9Var3 = (rb9) linkedHashMap4.get(xzdVar.b);
                    Integer num4 = xzdVar.k;
                    if (num4 != null) {
                        int iIntValue2 = num4.intValue();
                        Double d3 = xzdVar.l;
                        String str21 = xzdVar.m;
                        String str22 = str21 == null ? "" : str21;
                        String str23 = xzdVar.b;
                        int i11 = xzdVar.c;
                        String str24 = (rb9Var3 == null || (str8 = rb9Var3.g) == null) ? "Unknown Show" : str8;
                        if (rb9Var3 != null) {
                            String str25 = rb9Var3.m;
                            str7 = rb9Var3.n;
                            num = rb9Var3.c;
                            str6 = str25;
                        } else {
                            str6 = null;
                            str7 = null;
                            num = null;
                        }
                        prcVar = new prc(iIntValue2, str22, str23, i11, str24, str6, str7, (Double) null, num, d3, 512);
                    } else {
                        linkedHashMap4 = linkedHashMap4;
                        prcVar = null;
                    }
                    if (prcVar != null) {
                        arrayList3.add(prcVar);
                    }
                    linkedHashMap4 = linkedHashMap4;
                }
                ywcVar.w = 1;
                return sg5Var.m(arrayList3, ywcVar) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof axc) {
                    axcVar = (axc) ja3Var;
                    int i12 = axcVar.w;
                    if ((i12 & Integer.MIN_VALUE) != 0) {
                        axcVar.w = i12 - Integer.MIN_VALUE;
                    } else {
                        axcVar = new axc(this, ja3Var);
                    }
                } else {
                    axcVar = new axc(this, ja3Var);
                }
                Object obj8 = axcVar.v;
                int i13 = axcVar.w;
                if (i13 != 0) {
                    if (i13 == 1) {
                        d26.N(obj8);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj8);
                List list5 = (List) obj;
                int iQ4 = kk8.Q(rl2.t0(list5, 10));
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(iQ4 >= 16 ? iQ4 : 16);
                for (Object obj9 : list5) {
                    linkedHashMap5.put(((rb9) obj9).b, obj9);
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    cze czeVar = (cze) it3.next();
                    Integer num5 = czeVar.p;
                    if (num5 != null) {
                        int iIntValue3 = num5.intValue();
                        rb9 rb9Var4 = (rb9) linkedHashMap5.get(czeVar.b);
                        Double d4 = czeVar.q;
                        String str26 = czeVar.w;
                        String str27 = str26 == null ? "" : str26;
                        String str28 = czeVar.b;
                        String str29 = czeVar.g;
                        Integer num6 = czeVar.i;
                        if (rb9Var4 != null) {
                            String str30 = rb9Var4.m;
                            str10 = rb9Var4.n;
                            str9 = str30;
                        } else {
                            str9 = null;
                            str10 = null;
                        }
                        qrcVar = new qrc(iIntValue3, str27, str28, str29, num6, str9, str10, czeVar.B, czeVar.c, d4, o7g.j0(czeVar.r, czeVar.E), 512);
                    } else {
                        qrcVar = null;
                    }
                    if (qrcVar != null) {
                        arrayList4.add(qrcVar);
                    }
                    i = 1;
                }
                axcVar.w = i;
                return sg5Var.m(arrayList4, axcVar) == jc3Var ? jc3Var : woiVar;
        }
    }
}
