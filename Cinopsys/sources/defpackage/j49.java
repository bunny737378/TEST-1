package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class j49 {
    public final ef8 a = new ef8("MdblistRequestBuilder");

    public static List b(List list) {
        int i;
        int iIntValue;
        int iIntValue2;
        Integer numA;
        Integer numB;
        list.getClass();
        if (list.isEmpty()) {
            return mp4.q;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((u09) obj).b().j() == wh9.t) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : list) {
            if (((u09) obj2).b().j() != wh9.t) {
                arrayList2.add(obj2);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            String strB = ((u09) obj3).b().b();
            Object objU = linkedHashMap.get(strB);
            if (objU == null) {
                objU = cg5.u(strB, linkedHashMap);
            }
            ((List) objU).add(obj3);
        }
        ArrayList arrayList3 = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (true) {
            Object obj4 = null;
            if (!it.hasNext()) {
                break;
            }
            List<u09> list2 = (List) ((Map.Entry) it.next()).getValue();
            for (Object obj5 : list2) {
                if (((u09) obj5).b().j() == wh9.u) {
                    obj4 = obj5;
                    break;
                }
            }
            u09 u09Var = (u09) obj4;
            if (u09Var != null) {
                cze czeVarF = u09Var.f();
                iIntValue = (czeVarF == null || (numB = czeVarF.b()) == null) ? 2000 : numB.intValue();
            } else {
                int i4 = 0;
                for (u09 u09Var2 : list2) {
                    if (u09Var2.b().j() == wh9.v) {
                        xzd xzdVarE = u09Var2.e();
                        iIntValue2 = (xzdVarE == null || (numA = xzdVarE.a()) == null) ? 100 : numA.intValue();
                    } else {
                        iIntValue2 = 1;
                    }
                    i4 += iIntValue2;
                }
                iIntValue = i4;
            }
            arrayList3.add(new k3b(list2, Integer.valueOf(iIntValue)));
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i7 < size2) {
            Object obj6 = arrayList3.get(i7);
            i7++;
            k3b k3bVar = (k3b) obj6;
            List list3 = (List) k3bVar.q;
            int iIntValue3 = ((Number) k3bVar.t).intValue();
            List list4 = (List) ql2.T0(arrayList4);
            if (list4 == null || (i = i5 + 1) > 200 || ((i6 = i6 + iIntValue3) >= 10000 && i5 != 0)) {
                arrayList4.add(ql2.A1(list3));
                i5 = 1;
                i6 = iIntValue3;
            } else {
                list4.addAll(list3);
                i5 = i;
            }
        }
        ArrayList arrayListD0 = ql2.D0(arrayList, 200);
        int size3 = arrayListD0.size();
        int i8 = 0;
        while (i8 < size3) {
            Object obj7 = arrayListD0.get(i8);
            i8++;
            int i9 = i2 + 1;
            if (i2 < 0) {
                bn1.b0();
                throw null;
            }
            List list5 = (List) obj7;
            List list6 = (List) ql2.N0(i2, arrayList4);
            if (list6 != null) {
                list6.addAll(list5);
            } else {
                arrayList4.add(ql2.A1(list5));
            }
            i2 = i9;
        }
        return arrayList4;
    }

    public static Integer c(u09 u09Var) {
        Integer numZ = null;
        if (u09Var.b().j() == wh9.t) {
            n0a n0aVarD = u09Var.d();
            if (n0aVarD != null) {
                numZ = n0aVarD.c;
            }
        } else {
            cze czeVarF = u09Var.f();
            if (czeVarF != null) {
                numZ = czeVarF.z();
            }
        }
        return numZ == null ? edg.H0(u09Var.b().b()) : numZ;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x01de  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:92:0x019a  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a9 A[PHI: r4 r5 r17
      0x01a9: PHI (r4v6 int) = (r4v5 int), (r4v1 int) binds: [B:95:0x01a7, B:71:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01a9: PHI (r5v3 int) = (r5v1 int), (r5v4 int) binds: [B:95:0x01a7, B:71:0x014e] A[DONT_GENERATE, DONT_INLINE]
      0x01a9: PHI (r17v4 java.util.Iterator) = (r17v3 java.util.Iterator), (r17v5 java.util.Iterator) binds: [B:95:0x01a7, B:71:0x014e] A[DONT_GENERATE, DONT_INLINE]] */
    public final m99 a(List list, boolean z, boolean z2) {
        Iterator it;
        String str;
        Double dValueOf;
        Double dValueOf2;
        Integer numQ;
        Double dM;
        Integer numQ2;
        Integer numE;
        Double dValueOf3;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = list.iterator();
        boolean z3 = false;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z4 = false;
        while (it2.hasNext()) {
            u09 u09Var = (u09) it2.next();
            vtg vtgVarB = u09Var.b();
            int iOrdinal = vtgVarB.j().ordinal();
            if (iOrdinal == 0) {
                it = it2;
                Integer numC = c(u09Var);
                if (numC != null) {
                    ca9 ca9Var = new ca9(numC);
                    String strR = vtgVarB.r();
                    str = e77.i(strR, "unknown") ? "1970-01-01T00:00:01Z" : strR;
                    if (!z) {
                        str = null;
                    }
                    n0a n0aVarD = u09Var.d();
                    if (n0aVarD != null) {
                        Integer num = n0aVarD.i;
                        dValueOf = n0aVarD.j;
                        if (dValueOf == null) {
                            if (num != null) {
                                dValueOf = Double.valueOf(num.intValue());
                            } else {
                                dValueOf = null;
                            }
                        }
                    } else {
                        dValueOf = null;
                    }
                    if (!z2) {
                        dValueOf = null;
                    }
                    arrayList.add(new fa9(ca9Var, str, dValueOf, z2 ? vtgVarB.o() : null));
                }
            } else if (iOrdinal == 1) {
                it = it2;
                Integer numC2 = c(u09Var);
                if (numC2 != null) {
                    Object i49Var = linkedHashMap.get(numC2);
                    if (i49Var == null) {
                        i49Var = new i49();
                        linkedHashMap.put(numC2, i49Var);
                    }
                    i49 i49Var2 = (i49) i49Var;
                    String strR2 = vtgVarB.r();
                    str = e77.i(strR2, "unknown") ? "1970-01-01T00:00:01Z" : strR2;
                    if (!z) {
                        str = null;
                    }
                    i49Var2.g(str);
                    if (z2) {
                        cze czeVarF = u09Var.f();
                        if (czeVarF != null) {
                            Integer numC3 = czeVarF.C();
                            Double D = czeVarF.D();
                            if (D != null) {
                                dValueOf2 = D;
                            } else if (numC3 != null) {
                                dValueOf2 = Double.valueOf(numC3.intValue());
                            } else {
                                dValueOf2 = null;
                            }
                        } else {
                            dValueOf2 = null;
                        }
                        i49Var2.f(dValueOf2);
                        i49Var2.e(vtgVarB.o());
                    }
                    i++;
                    if (z) {
                        z4 = true;
                    }
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    leg.X0(this.a.a, null, "Unsupported mediaType=" + vtgVarB.j() + " in an MDBList write body", z3);
                } else {
                    Integer numC4 = c(u09Var);
                    if (numC4 != null && (numQ2 = vtgVarB.q()) != null && (numE = vtgVarB.e()) != null) {
                        int iIntValue = numE.intValue();
                        Object obj = linkedHashMap.get(numC4);
                        it = it2;
                        if (obj == null) {
                            i49 i49Var3 = new i49();
                            linkedHashMap.put(numC4, i49Var3);
                            obj = i49Var3;
                        }
                        LinkedHashMap linkedHashMapC = ((i49) obj).c();
                        Object h49Var = linkedHashMapC.get(numQ2);
                        if (h49Var == null) {
                            h49Var = new h49();
                            linkedHashMapC.put(numQ2, h49Var);
                        }
                        LinkedHashMap linkedHashMapA = ((h49) h49Var).a();
                        String strR3 = vtgVarB.r();
                        str = e77.i(strR3, "unknown") ? "1970-01-01T00:00:01Z" : strR3;
                        if (!z) {
                            str = null;
                        }
                        lv4 lv4VarC = u09Var.c();
                        if (lv4VarC != null) {
                            Integer num2 = lv4VarC.l;
                            dValueOf3 = lv4VarC.m;
                            if (dValueOf3 == null) {
                                if (num2 != null) {
                                    dValueOf3 = Double.valueOf(num2.intValue());
                                } else {
                                    dValueOf3 = null;
                                }
                            }
                        } else {
                            dValueOf3 = null;
                        }
                        if (!z2) {
                            dValueOf3 = null;
                        }
                        String strO = vtgVarB.o();
                        if (!z2) {
                            strO = null;
                        }
                        linkedHashMapA.put(numE, new v99(iIntValue, str, dValueOf3, strO));
                        i3++;
                    }
                }
                it = it2;
            } else {
                it = it2;
                Integer numC5 = c(u09Var);
                if (numC5 != null && (numQ = vtgVarB.q()) != null) {
                    Object i49Var4 = linkedHashMap.get(numC5);
                    if (i49Var4 == null) {
                        i49Var4 = new i49();
                        linkedHashMap.put(numC5, i49Var4);
                    }
                    LinkedHashMap linkedHashMapC2 = ((i49) i49Var4).c();
                    Object h49Var2 = linkedHashMapC2.get(numQ);
                    if (h49Var2 == null) {
                        h49Var2 = new h49();
                        linkedHashMapC2.put(numQ, h49Var2);
                    }
                    h49 h49Var3 = (h49) h49Var2;
                    String strR4 = vtgVarB.r();
                    str = e77.i(strR4, "unknown") ? "1970-01-01T00:00:01Z" : strR4;
                    if (!z) {
                        str = null;
                    }
                    h49Var3.g(str);
                    if (z2) {
                        xzd xzdVarE = u09Var.e();
                        if (xzdVarE != null) {
                            Integer numL = xzdVarE.l();
                            dM = xzdVarE.m();
                            if (dM == null) {
                                if (numL != null) {
                                    dM = Double.valueOf(numL.intValue());
                                } else {
                                    dM = null;
                                }
                            }
                        } else {
                            dM = null;
                        }
                        h49Var3.f(dM);
                        h49Var3.e(vtgVarB.o());
                    }
                    i2++;
                    if (z) {
                        z4 = true;
                    }
                }
            }
            it2 = it;
            z3 = false;
        }
        ArrayList arrayList2 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            int iIntValue2 = ((Number) entry.getKey()).intValue();
            i49 i49Var5 = (i49) entry.getValue();
            ca9 ca9Var2 = new ca9(Integer.valueOf(iIntValue2));
            LinkedHashMap linkedHashMapC3 = i49Var5.c();
            ArrayList arrayList3 = new ArrayList(linkedHashMapC3.size());
            for (Map.Entry entry2 : linkedHashMapC3.entrySet()) {
                int iIntValue3 = ((Number) entry2.getKey()).intValue();
                h49 h49Var4 = (h49) entry2.getValue();
                Collection collectionValues = h49Var4.a().values();
                collectionValues.getClass();
                List listY1 = ql2.y1(collectionValues);
                arrayList3.add(new oa9(iIntValue3, !listY1.isEmpty() ? listY1 : null, h49Var4.d(), h49Var4.c(), h49Var4.b()));
            }
            arrayList2.add(new ra9(ca9Var2, !arrayList3.isEmpty() ? arrayList3 : null, i49Var5.d(), i49Var5.b(), i49Var5.a()));
        }
        ArrayList arrayList4 = !arrayList.isEmpty() ? arrayList : null;
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        la9 la9Var = new la9(arrayList4, arrayList2);
        Integer numValueOf = Integer.valueOf(arrayList.size());
        Integer numValueOf2 = Integer.valueOf(i);
        if (z) {
            numValueOf2 = null;
        }
        Integer numValueOf3 = Integer.valueOf(i2);
        if (z) {
            numValueOf3 = null;
        }
        return new m99(la9Var, new z99(numValueOf, numValueOf2, numValueOf3, !z4 ? Integer.valueOf(i3) : null));
    }
}
