package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class xqj {
    public static final List j = bn1.O(new k3b("planning", "movies"), new k3b("planning", "shows"), new k3b("dropped", "movies"), new k3b("dropped", "shows"), new k3b("paused", "shows"));
    public final n2k a;
    public final v2k b;
    public final yy0 c;
    public final ate d;
    public final rud e;
    public final wu4 f;
    public final mv9 g;
    public final sc6 h;
    public final aea i;

    public xqj(n2k n2kVar, v2k v2kVar, yy0 yy0Var, ate ateVar, rud rudVar, wu4 wu4Var, mv9 mv9Var, sc6 sc6Var, aea aeaVar) {
        n2kVar.getClass();
        v2kVar.getClass();
        yy0Var.getClass();
        ateVar.getClass();
        rudVar.getClass();
        wu4Var.getClass();
        mv9Var.getClass();
        sc6Var.getClass();
        aeaVar.getClass();
        this.a = n2kVar;
        this.b = v2kVar;
        this.c = yy0Var;
        this.d = ateVar;
        this.e = rudVar;
        this.f = wu4Var;
        this.g = mv9Var;
        this.h = sc6Var;
        this.i = aeaVar;
        new ef8("WetrakrListPuller");
    }

    public static ArrayList b(de6 de6Var, wh9 wh9Var, ArrayList arrayList) {
        arrayList.getClass();
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            gfj gfjVar = (gfj) obj;
            String strValueOf = String.valueOf(gfjVar.a());
            String strJ = gfjVar.j();
            if (strJ == null) {
                gu3 gu3Var = gu3.a;
                strJ = gu3.B();
            }
            arrayList2.add(new tc6(de6Var, wh9Var, strValueOf, 0, strJ, (Double) null, true, 104));
        }
        return arrayList2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static rtj f(otj otjVar) {
        String strG = otjVar.g();
        if (strG == null) {
            return null;
        }
        switch (strG.hashCode()) {
            case -1544438277:
                if (strG.equals("episode")) {
                    return otjVar.a();
                }
                return null;
            case -991716523:
                if (strG.equals("person")) {
                    return otjVar.c();
                }
                return null;
            case -906335517:
                if (strG.equals("season")) {
                    return otjVar.d();
                }
                return null;
            case 3529469:
                if (strG.equals("show")) {
                    return otjVar.e();
                }
                return null;
            case 104087344:
                if (strG.equals("movie")) {
                    return otjVar.b();
                }
                return null;
            default:
                return null;
        }
    }

    public static Long g(hqj hqjVar) {
        int iOrdinal = hqjVar.b().ordinal();
        if (iOrdinal == 1) {
            return hqjVar.a().a();
        }
        if (iOrdinal == 2 || iOrdinal == 3) {
            return hqjVar.a().b();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, la3 la3Var) {
        jqj jqjVar;
        Iterator it;
        String str;
        Long lA;
        if (la3Var instanceof jqj) {
            jqjVar = (jqj) la3Var;
            int i = jqjVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                jqjVar.y = i - Integer.MIN_VALUE;
            } else {
                jqjVar = new jqj(this, la3Var);
            }
        } else {
            jqjVar = new jqj(this, la3Var);
        }
        Object obj = jqjVar.w;
        int i2 = jqjVar.y;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            for (Object obj2 : list) {
                if (e77.i(((otj) obj2).f(), "removed")) {
                    arrayListV.add(obj2);
                }
            }
            ArrayList arrayList = new ArrayList();
            int size = arrayListV.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayListV.get(i3);
                i3++;
                otj otjVar = (otj) obj3;
                rtj rtjVarF = f(otjVar);
                if (rtjVarF == null || (lA = rtjVarF.a()) == null) {
                    str = null;
                } else {
                    long jLongValue = lA.longValue();
                    str = otjVar.g() + ":" + jLongValue;
                }
                if (str != null) {
                    arrayList.add(str);
                }
            }
            it = ql2.D0(arrayList, 900).iterator();
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = jqjVar.v;
            d26.N(obj);
        }
        while (it.hasNext()) {
            List list2 = (List) it.next();
            jqjVar.v = it;
            jqjVar.y = 1;
            Object objB = this.i.b(list2, jqjVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:0x0158 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x015a  */
    /* JADX WARN: Code duplicated, block: B:67:0x016d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0170  */
    /* JADX WARN: Code duplicated, block: B:71:0x017e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0188  */
    /* JADX WARN: Code duplicated, block: B:79:0x019f  */
    /* JADX WARN: Code duplicated, block: B:81:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:92:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:97:0x020e  */
    public final Object c(List list, la3 la3Var) {
        kqj kqjVar;
        ArrayList arrayListV;
        int size;
        ArrayList arrayList;
        hqj hqjVar;
        String strH;
        wh9 wh9VarF;
        int i;
        s2k s2kVar;
        s2k s2kVar2;
        ArrayList arrayList2;
        int size2;
        int i2;
        ArrayList arrayList3;
        int i3;
        ArrayList arrayList4;
        Object obj;
        hqj hqjVar2;
        int iOrdinal;
        boolean zContainsKey;
        int iOrdinal2;
        Integer numD;
        if (la3Var instanceof kqj) {
            kqjVar = (kqj) la3Var;
            int i4 = kqjVar.C;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                kqjVar.C = i4 - Integer.MIN_VALUE;
            } else {
                kqjVar = new kqj(this, la3Var);
            }
        } else {
            kqjVar = new kqj(this, la3Var);
        }
        kqj kqjVar2 = kqjVar;
        Object objB = kqjVar2.A;
        int i5 = kqjVar2.C;
        v2k v2kVar = this.b;
        jc3 jc3Var = jc3.q;
        if (i5 == 0) {
            arrayListV = tb2.v(objB);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                otj otjVar = (otj) it.next();
                if (e77.i(otjVar.f(), "removed") || (strH = otjVar.h()) == null || xcg.X0(strH) || (wh9VarF = bgd.F(otjVar.g())) == null) {
                    hqjVar = null;
                } else {
                    rtj rtjVarF = f(otjVar);
                    if ((rtjVarF != null ? rtjVarF.a() : null) != null) {
                        hqjVar = new hqj(otjVar, wh9VarF, rtjVarF);
                    } else {
                        hqjVar = null;
                    }
                }
                if (hqjVar != null) {
                    arrayListV.add(hqjVar);
                }
            }
            size = list.size() - arrayListV.size();
            if (arrayListV.isEmpty()) {
                return new Integer(size);
            }
            ArrayList arrayList5 = new ArrayList();
            int size3 = arrayListV.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj2 = arrayListV.get(i6);
                i6++;
                if (((hqj) obj2).b() == wh9.t) {
                    arrayList5.add(obj2);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            int size4 = arrayList5.size();
            int i7 = 0;
            while (i7 < size4) {
                Object obj3 = arrayList5.get(i7);
                i7++;
                Long lA = ((hqj) obj3).a().a();
                if (lA != null) {
                    arrayList6.add(lA);
                }
            }
            arrayList = new ArrayList();
            int size5 = arrayListV.size();
            int i8 = 0;
            while (i8 < size5) {
                Object obj4 = arrayListV.get(i8);
                i8++;
                Long lG = g((hqj) obj4);
                if (lG != null) {
                    arrayList.add(lG);
                }
            }
            kqjVar2.v = arrayListV;
            kqjVar2.w = arrayList;
            kqjVar2.z = size;
            kqjVar2.C = 1;
            objB = v2kVar.b(kqjVar2, "movie", arrayList6);
            if (objB != jc3Var) {
            }
            return jc3Var;
        }
        if (i5 == 1) {
            size = kqjVar2.z;
            arrayList = kqjVar2.w;
            arrayListV = kqjVar2.v;
            d26.N(objB);
        } else {
            if (i5 == 2) {
                int i9 = kqjVar2.z;
                s2k s2kVar3 = kqjVar2.x;
                ArrayList arrayList7 = kqjVar2.v;
                d26.N(objB);
                arrayListV = arrayList7;
                i = i9;
                s2kVar = s2kVar3;
                s2kVar2 = (s2k) objB;
                arrayList2 = new ArrayList();
                size2 = arrayListV.size();
                i2 = 0;
                while (i2 < size2) {
                    obj = arrayListV.get(i2);
                    i2++;
                    hqjVar2 = (hqj) obj;
                    iOrdinal = hqjVar2.b().ordinal();
                    if (iOrdinal != 0) {
                        zContainsKey = s2kVar.a().containsKey(hqjVar2.a().a());
                    } else if (iOrdinal == 6) {
                        zContainsKey = true;
                    } else {
                        if (s2kVar2.a().containsKey(g(hqjVar2))) {
                            iOrdinal2 = hqjVar2.b().ordinal();
                            if (iOrdinal2 == 2) {
                                numD = hqjVar2.a().d();
                                if (numD == null) {
                                    numD = hqjVar2.a().c();
                                }
                                if (numD != null) {
                                    zContainsKey = true;
                                }
                            } else if (iOrdinal2 == 3 || (hqjVar2.a().d() != null && hqjVar2.a().c() != null)) {
                                zContainsKey = true;
                            }
                        }
                        zContainsKey = false;
                    }
                    if (zContainsKey) {
                        arrayList2.add(obj);
                    }
                }
                wv0 wv0Var = wv0.x;
                kl2 kl2Var = new kl2(s2kVar, this, s2kVar2, arrayList2, null, (byte) 7);
                kqjVar2.v = arrayListV;
                kqjVar2.w = null;
                kqjVar2.x = null;
                kqjVar2.y = arrayList2;
                kqjVar2.z = i;
                kqjVar2.C = 3;
                objB = this.c.b(wv0Var, kl2Var, kqjVar2);
                if (objB != jc3Var) {
                    arrayList3 = arrayList2;
                    i3 = i;
                    arrayList4 = arrayListV;
                }
                return jc3Var;
            }
            if (i5 != 3) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = kqjVar2.z;
            arrayList3 = kqjVar2.y;
            arrayList4 = kqjVar2.v;
            d26.N(objB);
        }
        if (((woi) objB) != null) {
            throw new xvj("Active backend changed mid-pull");
        }
        arrayList3.size();
        arrayList4.size();
        arrayList3.size();
        return new Integer((arrayList4.size() + i3) - arrayList3.size());
        s2k s2kVar4 = (s2k) objB;
        kqjVar2.v = arrayListV;
        kqjVar2.w = null;
        kqjVar2.x = s2kVar4;
        kqjVar2.z = size;
        kqjVar2.C = 2;
        Object objB2 = v2kVar.b(kqjVar2, "show", arrayList);
        if (objB2 != jc3Var) {
            i = size;
            s2kVar = s2kVar4;
            objB = objB2;
            s2kVar2 = (s2k) objB;
            arrayList2 = new ArrayList();
            size2 = arrayListV.size();
            i2 = 0;
            while (i2 < size2) {
                obj = arrayListV.get(i2);
                i2++;
                hqjVar2 = (hqj) obj;
                iOrdinal = hqjVar2.b().ordinal();
                if (iOrdinal != 0) {
                    zContainsKey = s2kVar.a().containsKey(hqjVar2.a().a());
                } else if (iOrdinal == 6) {
                    zContainsKey = true;
                } else {
                    if (s2kVar2.a().containsKey(g(hqjVar2))) {
                        iOrdinal2 = hqjVar2.b().ordinal();
                        if (iOrdinal2 == 2) {
                            if (iOrdinal2 == 3) {
                            }
                            zContainsKey = true;
                        } else {
                            numD = hqjVar2.a().d();
                            if (numD == null) {
                                numD = hqjVar2.a().c();
                            }
                            if (numD != null) {
                                zContainsKey = true;
                            }
                        }
                    }
                    zContainsKey = false;
                }
                if (zContainsKey) {
                    arrayList2.add(obj);
                }
            }
            wv0 wv0Var2 = wv0.x;
            kl2 kl2Var2 = new kl2(s2kVar, this, s2kVar2, arrayList2, null, (byte) 7);
            kqjVar2.v = arrayListV;
            kqjVar2.w = null;
            kqjVar2.x = null;
            kqjVar2.y = arrayList2;
            kqjVar2.z = i;
            kqjVar2.C = 3;
            objB = this.c.b(wv0Var2, kl2Var2, kqjVar2);
            if (objB != jc3Var) {
                arrayList3 = arrayList2;
                i3 = i;
                arrayList4 = arrayListV;
                if (((woi) objB) != null) {
                    throw new xvj("Active backend changed mid-pull");
                }
                arrayList3.size();
                arrayList4.size();
                arrayList3.size();
                return new Integer((arrayList4.size() + i3) - arrayList3.size());
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object d(List list, la3 la3Var) {
        lqj lqjVar;
        ArrayList arrayList;
        int i;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        if (la3Var instanceof lqj) {
            lqjVar = (lqj) la3Var;
            int i4 = lqjVar.B;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                lqjVar.B = i4 - Integer.MIN_VALUE;
            } else {
                lqjVar = new lqj(this, la3Var);
            }
        } else {
            lqjVar = new lqj(this, la3Var);
        }
        lqj lqjVar2 = lqjVar;
        Object objB = lqjVar2.z;
        int i5 = lqjVar2.B;
        Object obj = jc3.q;
        if (i5 != 0) {
            if (i5 == 1) {
                i = lqjVar2.y;
                ArrayList arrayList4 = lqjVar2.x;
                ArrayList arrayList5 = lqjVar2.w;
                arrayList = lqjVar2.v;
                d26.N(objB);
                arrayList2 = arrayList5;
                arrayList3 = arrayList4;
            } else {
                if (i5 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i3 = lqjVar2.y;
                d26.N(objB);
            }
            if (((woi) objB) != null) {
                return new Integer(i3);
            }
            throw new xvj("Active backend changed mid-pull");
        }
        ArrayList arrayListV = tb2.v(objB);
        for (Object obj2 : list) {
            gfj gfjVar = (gfj) obj2;
            if (gfjVar.a() != null && bgd.Z(gfjVar.f()) != null) {
                arrayListV.add(obj2);
            }
        }
        int size = list.size() - arrayListV.size();
        arrayList = new ArrayList();
        int size2 = arrayListV.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj3 = arrayListV.get(i6);
            i6++;
            if (e77.i(((gfj) obj3).k(), "movie")) {
                arrayList.add(obj3);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size3 = arrayListV.size();
        int i7 = 0;
        while (i7 < size3) {
            Object obj4 = arrayListV.get(i7);
            i7++;
            if (e77.i(((gfj) obj4).k(), "show")) {
                arrayList6.add(obj4);
            }
        }
        ArrayList arrayList7 = new ArrayList();
        int size4 = arrayListV.size();
        int i8 = 0;
        while (i8 < size4) {
            Object obj5 = arrayListV.get(i8);
            i8++;
            gfj gfjVar2 = (gfj) obj5;
            if (e77.i(gfjVar2.k(), "season") || e77.i(gfjVar2.k(), "episode")) {
                arrayList7.add(obj5);
            }
        }
        int size5 = (((arrayListV.size() - arrayList.size()) - arrayList6.size()) - arrayList7.size()) + size;
        ArrayList arrayList8 = new ArrayList();
        int size6 = arrayList7.size();
        int i9 = 0;
        while (i9 < size6) {
            Object obj6 = arrayList7.get(i9);
            i9++;
            gfj gfjVar3 = (gfj) obj6;
            if (gfjVar3.i() != null) {
                Integer numH = gfjVar3.h();
                if (numH == null) {
                    numH = gfjVar3.c();
                }
                if (numH != null) {
                    arrayList8.add(obj6);
                }
            }
        }
        int size7 = size5 + (arrayList7.size() - arrayList8.size());
        lqjVar2.v = arrayList;
        lqjVar2.w = arrayList6;
        lqjVar2.x = arrayList8;
        lqjVar2.y = size7;
        lqjVar2.B = 1;
        Object objH = h(arrayList8, lqjVar2);
        if (objH != obj) {
            i = size7;
            objB = objH;
            arrayList2 = arrayList6;
            arrayList3 = arrayList8;
        }
        return obj;
        iqj iqjVar = (iqj) objB;
        if (arrayList3 == null || !arrayList3.isEmpty()) {
            int size8 = arrayList3.size();
            i2 = 0;
            int i10 = 0;
            while (i10 < size8) {
                Object obj7 = arrayList3.get(i10);
                i10++;
                if (!iqjVar.a(((gfj) obj7).i()) && (i2 = i2 + 1) < 0) {
                    bn1.a0();
                    throw null;
                }
            }
        } else {
            i2 = 0;
        }
        int i11 = i2 + i;
        wv0 wv0Var = wv0.x;
        a09 a09Var = new a09(this, arrayList, arrayList2, iqjVar, arrayList3, (ja3) null);
        lqjVar2.v = null;
        lqjVar2.w = null;
        lqjVar2.x = null;
        lqjVar2.y = i11;
        lqjVar2.B = 2;
        objB = this.c.b(wv0Var, a09Var, lqjVar2);
        if (objB != obj) {
            i3 = i11;
            if (((woi) objB) != null) {
                return new Integer(i3);
            }
            throw new xvj("Active backend changed mid-pull");
        }
        return obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(la3 la3Var, String str, String str2, List list) throws xvj {
        mqj mqjVar;
        ArrayList arrayList;
        if (la3Var instanceof mqj) {
            mqjVar = (mqj) la3Var;
            int i = mqjVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                mqjVar.z = i - Integer.MIN_VALUE;
            } else {
                mqjVar = new mqj(this, la3Var);
            }
        } else {
            mqjVar = new mqj(this, la3Var);
        }
        Object objB = mqjVar.x;
        int i2 = mqjVar.z;
        if (i2 == 0) {
            d26.N(objB);
            String str3 = e77.i(str2, "movies") ? "movie" : "show";
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                gfj gfjVar = (gfj) obj;
                if (e77.i(gfjVar.k(), str3) && gfjVar.a() != null) {
                    arrayList2.add(obj);
                }
            }
            if (arrayList2.isEmpty()) {
                return new Integer(list.size());
            }
            wv0 wv0Var = wv0.x;
            kl2 kl2Var = new kl2(str3, this, str, arrayList2, (ja3) null);
            mqjVar.v = list;
            mqjVar.w = arrayList2;
            mqjVar.z = 1;
            objB = this.c.b(wv0Var, kl2Var, mqjVar);
            jc3 jc3Var = jc3.q;
            if (objB == jc3Var) {
                return jc3Var;
            }
            arrayList = arrayList2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            arrayList = mqjVar.w;
            list = mqjVar.v;
            d26.N(objB);
        }
        if (((woi) objB) != null) {
            return new Integer(list.size() - arrayList.size());
        }
        throw new xvj("Active backend changed mid-pull");
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00e7 -> B:35:0x00ea). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object h(java.util.ArrayList r14, defpackage.la3 r15) {
        /*
            Method dump skipped, instruction units count: 464
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xqj.h(java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:25:0x00be  */
    /* JADX WARN: Code duplicated, block: B:27:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:33:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:38:0x00f7 A[PHI: r2 r3 r10 r11 r12 r13 r14 r15
      0x00f7: PHI (r2v4 oqj) = (r2v5 oqj), (r2v5 oqj), (r2v2 oqj) binds: [B:35:0x00df, B:37:0x00f5, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r3v2 int) = (r3v9 int), (r3v9 int), (r3v16 int) binds: [B:35:0x00df, B:37:0x00f5, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r10v1 int) = (r10v3 int), (r10v3 int), (r10v10 int) binds: [B:35:0x00df, B:37:0x00f5, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r11v1 int) = (r11v3 int), (r11v3 int), (r11v12 int) binds: [B:35:0x00df, B:37:0x00f5, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r12v1 int) = (r12v2 int), (r12v2 int), (r12v10 int) binds: [B:35:0x00df, B:37:0x00f5, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r13v1 boolean) = (r13v2 boolean), (r13v2 boolean), (r13v12 boolean) binds: [B:35:0x00df, B:37:0x00f5, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r14v0 java.util.List) = (r14v1 java.util.List), (r14v1 java.util.List), (r14v5 java.util.List) binds: [B:35:0x00df, B:37:0x00f5, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r15v0 java.lang.String) = (r15v1 java.lang.String), (r15v1 java.lang.String), (r15v7 java.lang.String) binds: [B:35:0x00df, B:37:0x00f5, B:17:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0133  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0113, code lost:
    
        if (r1 == r9) goto L40;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0113 -> B:14:0x0040). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(defpackage.la3 r19, java.lang.String r20, boolean r21) throws defpackage.xvj {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xqj.i(la3, java.lang.String, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object j(la3 la3Var, String str, boolean z) throws dhj, xvj {
        pqj pqjVar;
        m1d m1dVar;
        m1d m1dVar2;
        HashSet hashSet;
        if (la3Var instanceof pqj) {
            pqjVar = (pqj) la3Var;
            int i = pqjVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                pqjVar.A = i - Integer.MIN_VALUE;
            } else {
                pqjVar = new pqj(this, la3Var);
            }
        } else {
            pqjVar = new pqj(this, la3Var);
        }
        Object objK = pqjVar.y;
        int i2 = pqjVar.A;
        Map mapSingletonMap = null;
        Object[] objArr = 0;
        if (i2 == 0) {
            d26.N(objK);
            m1d m1dVar3 = new m1d();
            m1d m1dVar4 = new m1d();
            HashSet hashSet2 = (z && str == null) ? new HashSet() : null;
            ttg ttgVar = new ttg((byte) 13, (ja3) (objArr == true ? 1 : 0), (Object) this, (Object) str);
            qqj qqjVar = new qqj(m1dVar4, this, m1dVar3, hashSet2, null);
            pqjVar.v = m1dVar3;
            pqjVar.w = m1dVar4;
            pqjVar.x = hashSet2;
            pqjVar.A = 1;
            objK = rqh.K(null, ttgVar, qqjVar, pqjVar);
            jc3 jc3Var = jc3.q;
            if (objK == jc3Var) {
                return jc3Var;
            }
            m1dVar = m1dVar4;
            m1dVar2 = m1dVar3;
            hashSet = hashSet2;
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hashSet = pqjVar.x;
            m1dVar = pqjVar.w;
            m1dVar2 = pqjVar.v;
            d26.N(objK);
        }
        f5k f5kVar = (f5k) objK;
        if (hashSet == null || !f5kVar.b()) {
            hashSet = null;
        }
        int i3 = m1dVar2.q;
        int i4 = m1dVar.q;
        if (hashSet != null) {
            mapSingletonMap = Collections.singletonMap("ratings", hashSet);
            mapSingletonMap.getClass();
        }
        if (mapSingletonMap == null) {
            mapSingletonMap = np4.q;
        }
        return new xbj(i3, i4, mapSingletonMap);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006a  */
    /* JADX WARN: Code duplicated, block: B:19:0x007c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0083  */
    /* JADX WARN: Code duplicated, block: B:23:0x00bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00bd -> B:25:0x00c5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object k(boolean r17, defpackage.la3 r18) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xqj.k(boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0160 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object l(gfj gfjVar, la3 la3Var) {
        tqj tqjVar;
        Double d;
        int iIntValue;
        gfj gfjVar2;
        int i;
        String str;
        int i2;
        if (la3Var instanceof tqj) {
            tqjVar = (tqj) la3Var;
            int i3 = tqjVar.D;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tqjVar.D = i3 - Integer.MIN_VALUE;
            } else {
                tqjVar = new tqj(this, la3Var);
            }
        } else {
            tqjVar = new tqj(this, la3Var);
        }
        Object obj = tqjVar.B;
        int i4 = tqjVar.D;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 == 2) {
                    iIntValue = tqjVar.A;
                    i = tqjVar.z;
                    i2 = tqjVar.y;
                    d = tqjVar.x;
                    String str2 = tqjVar.w;
                    gfj gfjVar3 = tqjVar.v;
                    d26.N(obj);
                    str = str2;
                    gfjVar2 = gfjVar3;
                } else if (i4 != 3) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
            }
            d26.N(obj);
            return woiVar;
        }
        d26.N(obj);
        String strValueOf = String.valueOf(gfjVar.i());
        Integer numZ = bgd.Z(gfjVar.f());
        if (numZ != null) {
            int iIntValue2 = numZ.intValue();
            Double dA0 = bgd.a0(gfjVar.f());
            boolean zI = e77.i(gfjVar.k(), "season");
            rud rudVar = this.e;
            if (zI) {
                Integer numH = gfjVar.h();
                if (numH != null || (numH = gfjVar.c()) != null) {
                    int iIntValue3 = numH.intValue();
                    String strE = gfjVar.e();
                    Long lA = gfjVar.a();
                    String strValueOf2 = lA != null ? String.valueOf(lA.longValue()) : null;
                    vkj vkjVarB = gfjVar.b();
                    Integer numB = vkjVarB != null ? vkjVarB.b() : null;
                    tqjVar.v = null;
                    tqjVar.w = null;
                    tqjVar.x = null;
                    tqjVar.y = iIntValue2;
                    tqjVar.D = 1;
                    Object objL0 = leg.L0(tqjVar, new pud(rudVar, strValueOf, iIntValue3, iIntValue2, strE, strValueOf2, numB, dA0, null), rudVar.a);
                    if (objL0 != jc3Var) {
                        objL0 = woiVar;
                    }
                    if (objL0 == jc3Var) {
                        return jc3Var;
                    }
                }
            } else {
                d = dA0;
                Integer numH2 = gfjVar.h();
                if (numH2 != null) {
                    int iIntValue4 = numH2.intValue();
                    Integer numC = gfjVar.c();
                    if (numC != null) {
                        iIntValue = numC.intValue();
                        List listN = bn1.N(bgd.Q(iIntValue4, gfjVar.g(), strValueOf));
                        gfjVar2 = gfjVar;
                        tqjVar.v = gfjVar2;
                        tqjVar.w = strValueOf;
                        tqjVar.x = d;
                        tqjVar.y = iIntValue2;
                        tqjVar.z = iIntValue4;
                        tqjVar.A = iIntValue;
                        tqjVar.D = 2;
                        if (rudVar.l(listN, tqjVar) != jc3Var) {
                            i = iIntValue4;
                            str = strValueOf;
                            i2 = iIntValue2;
                        }
                        return jc3Var;
                    }
                }
            }
        }
        return woiVar;
        Double d2 = d;
        String strE2 = gfjVar2.e();
        Long lA2 = gfjVar2.a();
        String strValueOf3 = lA2 != null ? String.valueOf(lA2.longValue()) : null;
        vkj vkjVarB2 = gfjVar2.b();
        Integer numB2 = vkjVarB2 != null ? vkjVarB2.b() : null;
        tqjVar.v = null;
        tqjVar.w = null;
        tqjVar.x = null;
        tqjVar.y = i2;
        tqjVar.z = i;
        tqjVar.A = iIntValue;
        tqjVar.D = 3;
        wu4 wu4Var = this.f;
        Object objL1 = leg.L0(tqjVar, new uu4(wu4Var, str, i, iIntValue, i2, strE2, strValueOf3, numB2, d2, null), wu4Var.a);
        if (objL1 != jc3Var) {
            objL1 = woiVar;
        }
        if (objL1 == jc3Var) {
            return jc3Var;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x010c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object m(la3 la3Var, String str, ArrayList arrayList) {
        uqj uqjVar;
        boolean zI;
        ArrayList arrayList2;
        String str2 = str;
        ArrayList arrayList3 = arrayList;
        if (la3Var instanceof uqj) {
            uqjVar = (uqj) la3Var;
            int i = uqjVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                uqjVar.B = i - Integer.MIN_VALUE;
            } else {
                uqjVar = new uqj(this, la3Var);
            }
        } else {
            uqjVar = new uqj(this, la3Var);
        }
        Object obj = uqjVar.z;
        int i2 = uqjVar.B;
        mv9 mv9Var = this.g;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            zI = e77.i(str2, "planning");
            arrayList2 = new ArrayList(rl2.t0(arrayList3, 10));
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList3.get(i3);
                i3++;
                gfj gfjVar = (gfj) obj2;
                Long lA = gfjVar.a();
                arrayList2.add(n0a.a(bgd.H(lA != null ? lA.longValue() : 0L, gfjVar.b(), null), null, null, null, null, null, null, zI ? gfjVar.j() : null, null, 0L, null, null, null, 0, false, false, 2095103));
            }
            uqjVar.v = str2;
            uqjVar.w = arrayList3;
            uqjVar.x = arrayList2;
            uqjVar.y = zI;
            uqjVar.B = 1;
            if (mv9Var.t(arrayList2, uqjVar) != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z = uqjVar.y;
        ArrayList arrayList4 = uqjVar.x;
        ArrayList arrayList5 = uqjVar.w;
        String str3 = uqjVar.v;
        d26.N(obj);
        arrayList2 = arrayList4;
        arrayList3 = arrayList5;
        zI = z;
        str2 = str3;
        if (e77.i(str2, "planning")) {
            uqjVar.v = null;
            uqjVar.w = null;
            uqjVar.x = null;
            uqjVar.y = zI;
            uqjVar.B = 2;
            if (mv9Var.z(arrayList2, uqjVar) == jc3Var) {
                return jc3Var;
            }
            return woiVar;
        }
        if (e77.i(str2, "dropped")) {
            ArrayList arrayListB = b(de6.t, wh9.t, arrayList3);
            uqjVar.v = null;
            uqjVar.w = null;
            uqjVar.x = null;
            uqjVar.y = zI;
            uqjVar.B = 3;
            if (this.h.p(arrayListB, uqjVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:41:0x0104  */
    /* JADX WARN: Code duplicated, block: B:43:0x0112  */
    /* JADX WARN: Code duplicated, block: B:44:0x0117  */
    /* JADX WARN: Code duplicated, block: B:48:0x016b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object n(ArrayList arrayList, ArrayList arrayList2, la3 la3Var) {
        vqj vqjVar;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        int size;
        int i;
        ArrayList arrayList7;
        Long lA;
        long jLongValue;
        if (la3Var instanceof vqj) {
            vqjVar = (vqj) la3Var;
            int i2 = vqjVar.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vqjVar.z = i2 - Integer.MIN_VALUE;
            } else {
                vqjVar = new vqj(this, la3Var);
            }
        } else {
            vqjVar = new vqj(this, la3Var);
        }
        Object obj = vqjVar.x;
        int i3 = vqjVar.z;
        woi woiVar = woi.a;
        ate ateVar = this.d;
        mv9 mv9Var = this.g;
        jc3 jc3Var = jc3.q;
        if (i3 != 0) {
            if (i3 == 1) {
                arrayList4 = vqjVar.w;
                arrayList5 = vqjVar.v;
                d26.N(obj);
                vqjVar.v = arrayList5;
                vqjVar.w = null;
                vqjVar.z = 2;
                if (mv9Var.v(arrayList4, vqjVar) != jc3Var) {
                    arrayList3 = arrayList5;
                    if (!arrayList3.isEmpty()) {
                        arrayList6 = new ArrayList(rl2.t0(arrayList3, 10));
                        size = arrayList3.size();
                        i = 0;
                        while (i < size) {
                            Object obj2 = arrayList3.get(i);
                            i++;
                            gfj gfjVar = (gfj) obj2;
                            lA = gfjVar.a();
                            if (lA != null) {
                                jLongValue = lA.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            arrayList6.add(cze.a(bgd.T(jLongValue, gfjVar.b()), null, null, null, null, null, null, false, bgd.Z(gfjVar.f()), bgd.a0(gfjVar.f()), null, null, null, gfjVar.e(), 0L, null, null, false, -4292609, 3));
                        }
                        vqjVar.v = null;
                        vqjVar.w = arrayList6;
                        vqjVar.z = 3;
                        if (ateVar.B(arrayList6, vqjVar) != jc3Var) {
                            arrayList7 = arrayList6;
                        }
                    }
                    return woiVar;
                }
            } else {
                if (i3 == 2) {
                    arrayList3 = vqjVar.v;
                    d26.N(obj);
                    if (!arrayList3.isEmpty()) {
                        arrayList6 = new ArrayList(rl2.t0(arrayList3, 10));
                        size = arrayList3.size();
                        i = 0;
                        while (i < size) {
                            Object obj3 = arrayList3.get(i);
                            i++;
                            gfj gfjVar2 = (gfj) obj3;
                            lA = gfjVar2.a();
                            if (lA != null) {
                                jLongValue = lA.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            arrayList6.add(cze.a(bgd.T(jLongValue, gfjVar2.b()), null, null, null, null, null, null, false, bgd.Z(gfjVar2.f()), bgd.a0(gfjVar2.f()), null, null, null, gfjVar2.e(), 0L, null, null, false, -4292609, 3));
                        }
                        vqjVar.v = null;
                        vqjVar.w = arrayList6;
                        vqjVar.z = 3;
                        if (ateVar.B(arrayList6, vqjVar) != jc3Var) {
                            arrayList7 = arrayList6;
                        }
                    }
                    return woiVar;
                }
                if (i3 != 3) {
                    if (i3 == 4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList7 = vqjVar.w;
                d26.N(obj);
            }
            vqjVar.v = null;
            vqjVar.w = null;
            vqjVar.z = 4;
            if (ateVar.D(arrayList7, vqjVar) != jc3Var) {
                return woiVar;
            }
        } else {
            d26.N(obj);
            if (arrayList.isEmpty()) {
                arrayList3 = arrayList2;
                if (!arrayList3.isEmpty()) {
                    arrayList6 = new ArrayList(rl2.t0(arrayList3, 10));
                    size = arrayList3.size();
                    i = 0;
                    while (i < size) {
                        Object obj4 = arrayList3.get(i);
                        i++;
                        gfj gfjVar3 = (gfj) obj4;
                        lA = gfjVar3.a();
                        if (lA != null) {
                            jLongValue = lA.longValue();
                        } else {
                            jLongValue = 0;
                        }
                        arrayList6.add(cze.a(bgd.T(jLongValue, gfjVar3.b()), null, null, null, null, null, null, false, bgd.Z(gfjVar3.f()), bgd.a0(gfjVar3.f()), null, null, null, gfjVar3.e(), 0L, null, null, false, -4292609, 3));
                    }
                    vqjVar.v = null;
                    vqjVar.w = arrayList6;
                    vqjVar.z = 3;
                    if (ateVar.B(arrayList6, vqjVar) != jc3Var) {
                        arrayList7 = arrayList6;
                        vqjVar.v = null;
                        vqjVar.w = null;
                        vqjVar.z = 4;
                        if (ateVar.D(arrayList7, vqjVar) != jc3Var) {
                        }
                    }
                }
                return woiVar;
            }
            ArrayList arrayList8 = new ArrayList(rl2.t0(arrayList, 10));
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj5 = arrayList.get(i4);
                i4++;
                gfj gfjVar4 = (gfj) obj5;
                Long lA2 = gfjVar4.a();
                arrayList8.add(n0a.a(bgd.H(lA2 != null ? lA2.longValue() : 0L, gfjVar4.b(), null), null, null, null, bgd.Z(gfjVar4.f()), bgd.a0(gfjVar4.f()), null, null, gfjVar4.e(), 0L, null, null, null, 0, false, false, 2092287));
            }
            vqjVar.v = arrayList2;
            vqjVar.w = arrayList8;
            vqjVar.z = 1;
            if (mv9Var.t(arrayList8, vqjVar) != jc3Var) {
                arrayList4 = arrayList8;
                arrayList5 = arrayList2;
                vqjVar.v = arrayList5;
                vqjVar.w = null;
                vqjVar.z = 2;
                if (mv9Var.v(arrayList4, vqjVar) != jc3Var) {
                    arrayList3 = arrayList5;
                    if (!arrayList3.isEmpty()) {
                        arrayList6 = new ArrayList(rl2.t0(arrayList3, 10));
                        size = arrayList3.size();
                        i = 0;
                        while (i < size) {
                            Object obj6 = arrayList3.get(i);
                            i++;
                            gfj gfjVar5 = (gfj) obj6;
                            lA = gfjVar5.a();
                            if (lA != null) {
                                jLongValue = lA.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            arrayList6.add(cze.a(bgd.T(jLongValue, gfjVar5.b()), null, null, null, null, null, null, false, bgd.Z(gfjVar5.f()), bgd.a0(gfjVar5.f()), null, null, null, gfjVar5.e(), 0L, null, null, false, -4292609, 3));
                        }
                        vqjVar.v = null;
                        vqjVar.w = arrayList6;
                        vqjVar.z = 3;
                        if (ateVar.B(arrayList6, vqjVar) != jc3Var) {
                            arrayList7 = arrayList6;
                            vqjVar.v = null;
                            vqjVar.w = null;
                            vqjVar.z = 4;
                            if (ateVar.D(arrayList7, vqjVar) != jc3Var) {
                            }
                        }
                    }
                    return woiVar;
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0148 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object o(la3 la3Var, String str, ArrayList arrayList) {
        wqj wqjVar;
        ArrayList arrayList2;
        boolean z;
        String str2 = str;
        ArrayList arrayList3 = arrayList;
        if (la3Var instanceof wqj) {
            wqjVar = (wqj) la3Var;
            int i = wqjVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                wqjVar.B = i - Integer.MIN_VALUE;
            } else {
                wqjVar = new wqj(this, la3Var);
            }
        } else {
            wqjVar = new wqj(this, la3Var);
        }
        Object obj = wqjVar.z;
        int i2 = wqjVar.B;
        ate ateVar = this.d;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            boolean zI = e77.i(str2, "planning");
            arrayList2 = new ArrayList(rl2.t0(arrayList3, 10));
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                int i4 = i3 + 1;
                gfj gfjVar = (gfj) arrayList3.get(i3);
                Long lA = gfjVar.a();
                arrayList2.add(cze.a(bgd.T(lA != null ? lA.longValue() : 0L, gfjVar.b()), null, null, null, null, null, null, zI, null, null, null, null, zI ? gfjVar.j() : null, null, 0L, null, null, false, -2105345, 3));
                i3 = i4;
            }
            z = zI;
            wqjVar.v = str2;
            wqjVar.w = arrayList3;
            wqjVar.x = arrayList2;
            wqjVar.y = z;
            wqjVar.B = 1;
            if (ateVar.B(arrayList2, wqjVar) != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3 || i2 == 4) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z2 = wqjVar.y;
        ArrayList arrayList4 = wqjVar.x;
        ArrayList arrayList5 = wqjVar.w;
        String str3 = wqjVar.v;
        d26.N(obj);
        z = z2;
        arrayList2 = arrayList4;
        arrayList3 = arrayList5;
        str2 = str3;
        int iHashCode = str2.hashCode();
        sc6 sc6Var = this.h;
        if (iHashCode == -995321554) {
            if (str2.equals("paused")) {
                ArrayList arrayListB = b(de6.u, wh9.u, arrayList3);
                wqjVar.v = null;
                wqjVar.w = null;
                wqjVar.x = null;
                wqjVar.y = z;
                wqjVar.B = 4;
                if (sc6Var.p(arrayListB, wqjVar) == jc3Var) {
                    return jc3Var;
                }
            }
            return woiVar;
        }
        if (iHashCode == 1869375325) {
            if (str2.equals("planning")) {
                wqjVar.v = null;
                wqjVar.w = null;
                wqjVar.x = null;
                wqjVar.y = z;
                wqjVar.B = 2;
                if (ateVar.F(arrayList2, wqjVar) == jc3Var) {
                    return jc3Var;
                }
            }
            return woiVar;
        }
        if (iHashCode == 1925736384 && str2.equals("dropped")) {
            ArrayList arrayListB2 = b(de6.v, wh9.u, arrayList3);
            wqjVar.v = null;
            wqjVar.w = null;
            wqjVar.x = null;
            wqjVar.y = z;
            wqjVar.B = 3;
            if (sc6Var.p(arrayListB2, wqjVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }
}
