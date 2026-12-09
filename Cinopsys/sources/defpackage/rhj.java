package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class rhj implements y84 {
    public final rcj a;
    public final wgj b;
    public final List c;
    public final ArrayList d;
    public final ArrayList e;

    public rhj(rcj rcjVar, wgj wgjVar) {
        rcjVar.getClass();
        wgjVar.getClass();
        this.a = rcjVar;
        this.b = wgjVar;
        this.c = bn1.O(tv1.q, tv1.u);
        this.d = ql2.d1(ew1.x, ew1.v);
        this.e = ql2.d1(bx1.w, bx1.u);
    }

    public static zi8 l(rc5 rc5Var, boolean z) {
        Set set = thj.a;
        return thj.b(new ga4(rc5Var.a, null, z ? rc5.a(rc5Var, null, null, null, null, null, null, null, null, null, null, null, 2039) : rc5Var, null, 10), z);
    }

    @Override // defpackage.y84
    public final List a() {
        return this.e;
    }

    @Override // defpackage.y84
    public final Object b(ja3 ja3Var) {
        return mp4.q;
    }

    @Override // defpackage.y84
    public final Object c(ii iiVar) {
        return this.b.f(x73.t, iiVar);
    }

    /* JADX WARN: Code duplicated, block: B:76:0x0147  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:84:0x015f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0185  */
    @Override // defpackage.y84
    public final Object d(ew1 ew1Var, String str, int i, rc5 rc5Var, la3 la3Var) {
        qhj qhjVar;
        ew1 ew1Var2;
        cw1 cw1Var;
        String strConcat;
        String strConcat2;
        String str2;
        if (la3Var instanceof qhj) {
            qhjVar = (qhj) la3Var;
            int i2 = qhjVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qhjVar.y = i2 - Integer.MIN_VALUE;
            } else {
                qhjVar = new qhj(this, la3Var);
            }
        } else {
            qhjVar = new qhj(this, la3Var);
        }
        Object objQ = qhjVar.w;
        int i3 = qhjVar.y;
        byte b = 2;
        int i4 = 0;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(objQ);
            rq rqVar = new rq(b, ja3Var, this, l(rc5Var, false));
            ew1Var2 = ew1Var;
            qhjVar.v = ew1Var2;
            qhjVar.y = 1;
            objQ = bv3.q(qhjVar, new kg0(str, i, rqVar, (ja3) null));
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ew1Var2 = qhjVar.v;
            d26.N(objQ);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) objQ).iterator();
        while (it.hasNext()) {
            Map map = ((jcj) it.next()).a;
            if (map == null) {
                map = np4.q;
            }
            vl2.x0(arrayList, rl2.u0(map.values()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            Set set = dcj.a;
            Integer num = ((gcj) obj).g;
            ew1Var2.getClass();
            int iOrdinal = ew1Var2.ordinal();
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (num == null || dcj.a.contains(num)) {
                        arrayList2.add(obj);
                    }
                } else if (num != null && num.intValue() == 5) {
                    arrayList2.add(obj);
                }
            } else if (num != null && num.intValue() == 4) {
                arrayList2.add(obj);
            }
        }
        Set set2 = dcj.a;
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i6 = 0;
        while (i6 < size2) {
            Object obj2 = arrayList2.get(i6);
            i6++;
            gcj gcjVar = (gcj) obj2;
            gcjVar.getClass();
            Long l = gcjVar.a;
            if (l != null) {
                long jLongValue = l.longValue();
                String str3 = gcjVar.f;
                if (str3 == null) {
                    cw1Var = null;
                } else {
                    if (str3.length() < 10) {
                        str3 = null;
                    }
                    String strX1 = str3 != null ? xcg.x1(10, str3) : null;
                    if (strX1 != null) {
                        String strValueOf = String.valueOf(jLongValue);
                        vkj vkjVar = gcjVar.b;
                        Integer num2 = vkjVar != null ? vkjVar.a : null;
                        String str4 = (vkjVar == null || (str2 = vkjVar.b) == null || xcg.X0(str2)) ? null : str2;
                        String str5 = gcjVar.c;
                        if (str5 == null) {
                            str5 = "";
                        }
                        String str6 = str5;
                        Integer numG0 = edg.G0(10, xcg.x1(4, strX1));
                        String str7 = gcjVar.d;
                        if (str7 == null) {
                            strConcat = null;
                        } else {
                            if (xcg.X0(str7)) {
                                str7 = null;
                            }
                            if (str7 != null) {
                                strConcat = "https://image.tmdb.org/t/p/w500".concat(str7);
                            } else {
                                strConcat = null;
                            }
                        }
                        String str8 = gcjVar.e;
                        if (str8 == null) {
                            strConcat2 = null;
                        } else {
                            if (xcg.X0(str8)) {
                                str8 = null;
                            }
                            if (str8 != null) {
                                strConcat2 = "https://image.tmdb.org/t/p/w780".concat(str8);
                            } else {
                                strConcat2 = null;
                            }
                        }
                        String strZ = cz1.Z(strX1);
                        cw1Var = new cw1(strValueOf, num2, str6, numG0, str4, strConcat, strConcat2, (String) null, strX1, strZ == null ? strX1 : strZ, (Double) null, (Integer) null, gcjVar.h, (List) null, (List) null, 56320);
                    } else {
                        cw1Var = null;
                    }
                }
            } else {
                cw1Var = null;
            }
            if (cw1Var != null) {
                arrayList3.add(cw1Var);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        while (i4 < size3) {
            Object obj3 = arrayList3.get(i4);
            i4++;
            cw1 cw1Var2 = (cw1) obj3;
            if (hashSet.add(new k3b(cw1Var2.a, cw1Var2.i))) {
                arrayList4.add(obj3);
            }
        }
        return ql2.n1(arrayList4, new i7j((byte) 7));
    }

    @Override // defpackage.y84
    public final Object e(ii iiVar) {
        return this.b.f(x73.q, iiVar);
    }

    @Override // defpackage.y84
    public final List f() {
        return this.c;
    }

    @Override // defpackage.y84
    public final List g() {
        return this.d;
    }

    @Override // defpackage.y84
    public final int h() {
        return 180;
    }

    @Override // defpackage.y84
    public final int j() {
        return 180;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x012b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0143  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:96:0x0192  */
    @Override // defpackage.y84
    public final Object k(tv1 tv1Var, bx1 bx1Var, String str, int i, rc5 rc5Var, la3 la3Var) {
        phj phjVar;
        String str2;
        Map mapB0;
        ev1 ev1Var;
        Long l;
        Integer num;
        String strConcat;
        String strConcat2;
        if (la3Var instanceof phj) {
            phjVar = (phj) la3Var;
            int i2 = phjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                phjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                phjVar = new phj(this, la3Var);
            }
        } else {
            phjVar = new phj(this, la3Var);
        }
        Object objQ = phjVar.v;
        int i3 = phjVar.x;
        byte b = 1;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(objQ);
            zi8 zi8VarL = l(rc5Var, true);
            Set set = dcj.a;
            bx1Var.getClass();
            int iOrdinal = bx1Var.ordinal();
            if (iOrdinal == 1) {
                str2 = "series_premiere";
            } else if (iOrdinal != 2) {
                str2 = iOrdinal != 3 ? null : "season_finale,series_finale";
            } else {
                str2 = "season_premiere";
            }
            List listP = bn1.P(str2 != null ? new k3b("milestone_in", str2) : null);
            if (zi8VarL.isEmpty()) {
                mapB0 = jk8.b0(listP);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap(zi8VarL);
                jk8.X(linkedHashMap, listP);
                mapB0 = linkedHashMap;
            }
            rq rqVar = new rq(b, ja3Var, this, mapB0);
            phjVar.x = 1;
            objQ = bv3.q(phjVar, new kg0(str, i, rqVar, (ja3) null));
            jc3 jc3Var = jc3.q;
            if (objQ == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objQ);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((Iterable) objQ).iterator();
        while (it.hasNext()) {
            Map map = ((mcj) it.next()).a;
            if (map == null) {
                map = np4.q;
            }
            vl2.x0(arrayList, rl2.u0(map.values()));
        }
        Set set2 = dcj.a;
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            ccj ccjVar = (ccj) obj;
            ccjVar.getClass();
            szj szjVar = ccjVar.h;
            if (szjVar == null || (l = ccjVar.b) == null) {
                ev1Var = null;
            } else {
                long jLongValue = l.longValue();
                String str3 = ccjVar.c;
                if (str3 == null || (num = ccjVar.d) == null) {
                    ev1Var = null;
                } else {
                    int iIntValue = num.intValue();
                    Integer num2 = ccjVar.e;
                    if (num2 != null) {
                        int iIntValue2 = num2.intValue();
                        String strValueOf = String.valueOf(jLongValue);
                        vkj vkjVar = szjVar.a;
                        Integer num3 = vkjVar != null ? vkjVar.a : null;
                        String str4 = szjVar.b;
                        if (str4 == null) {
                            str4 = "";
                        }
                        String str5 = str4;
                        String str6 = vkjVar != null ? vkjVar.b : null;
                        String str7 = szjVar.c;
                        if (str7 == null) {
                            strConcat = null;
                        } else {
                            if (xcg.X0(str7)) {
                                str7 = null;
                            }
                            if (str7 != null) {
                                strConcat = "https://image.tmdb.org/t/p/w500".concat(str7);
                            } else {
                                strConcat = null;
                            }
                        }
                        String str8 = szjVar.d;
                        if (str8 == null) {
                            strConcat2 = null;
                        } else {
                            if (xcg.X0(str8)) {
                                str8 = null;
                            }
                            if (str8 != null) {
                                strConcat2 = "https://image.tmdb.org/t/p/w780".concat(str8);
                            } else {
                                strConcat2 = null;
                            }
                        }
                        Long l2 = ccjVar.a;
                        String strValueOf2 = l2 != null ? String.valueOf(l2.longValue()) : null;
                        String strA0 = cz1.a0(str3);
                        String str9 = strA0 == null ? str3 : strA0;
                        vw1 vw1VarB0 = cz1.b0(str3);
                        htj htjVar = ccjVar.i;
                        String str10 = htjVar != null ? htjVar.b : null;
                        String str11 = ccjVar.f;
                        if (str11 == null) {
                            str11 = ccjVar.g;
                        }
                        ev1Var = new ev1(strValueOf, num3, str5, (Integer) null, str6, strConcat, strConcat2, (String) null, iIntValue, iIntValue2, (String) null, strValueOf2, str3, str9, (Double) null, vw1VarB0, (Integer) null, (String) null, (List) null, (Integer) null, str10, (List) null, dcj.a(str11), 6209544);
                    } else {
                        ev1Var = null;
                    }
                }
            }
            if (ev1Var != null) {
                arrayList2.add(ev1Var);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            ev1 ev1Var2 = (ev1) obj2;
            String strN = ev1Var2.l;
            if (strN == null) {
                strN = lra.n(ev1Var2.i, ev1Var2.j, ev1Var2.a, ":", ":");
            }
            if (hashSet.add(strN)) {
                arrayList3.add(obj2);
            }
        }
        return ql2.n1(arrayList3, new i7j((byte) 6));
    }
}
