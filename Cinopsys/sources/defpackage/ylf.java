package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class ylf {
    public final sc6 a;
    public final ef8 b;

    public ylf(sc6 sc6Var) {
        sc6Var.getClass();
        this.a = sc6Var;
        this.b = new ef8("SimklRequestBuilder");
    }

    /* JADX WARN: Code duplicated, block: B:151:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:153:0x0193 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0128  */
    /* JADX WARN: Code duplicated, block: B:59:0x0140  */
    /* JADX WARN: Code duplicated, block: B:64:0x0161  */
    /* JADX WARN: Code duplicated, block: B:67:0x0181  */
    /* JADX WARN: Code duplicated, block: B:73:0x0198  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:78:0x01af  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:84:0x0203  */
    /* JADX WARN: Code duplicated, block: B:87:0x020e  */
    /* JADX WARN: Code duplicated, block: B:89:0x0213  */
    public static uaf a(List list) {
        boolean z;
        LinkedHashMap linkedHashMap;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        List<fmc> list2;
        Iterator it2;
        Object next;
        fmc fmcVar;
        String strK;
        ArrayList arrayList3;
        lv4 lv4VarB;
        krf krfVar;
        Boolean bool;
        Integer numQ;
        Object objV;
        Iterator it3;
        raf rafVar;
        ArrayList arrayListW = tb2.w(list);
        for (Object obj : list) {
            fmc fmcVar2 = (fmc) obj;
            if (fmcVar2.a().j() == wh9.u || fmcVar2.a().j() == wh9.w || fmcVar2.a().j() == wh9.v) {
                arrayListW.add(obj);
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        int size = arrayListW.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayListW.get(i);
            i++;
            String strB = ((fmc) obj2).a().b();
            Object objU = linkedHashMap2.get(strB);
            if (objU == null) {
                objU = cg5.u(strB, linkedHashMap2);
            }
            ((List) objU).add(obj2);
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it4 = linkedHashMap2.entrySet().iterator();
        while (it4.hasNext()) {
            List list3 = (List) ((Map.Entry) it4.next()).getValue();
            cze czeVarD = ((fmc) ql2.K0(list3)).d();
            if (czeVarD == null) {
                it3 = it4;
                rafVar = null;
            } else {
                if (list3.isEmpty()) {
                    z = false;
                    break;
                }
                Iterator it5 = list3.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        z = false;
                        break;
                    }
                    fmc fmcVar3 = (fmc) it5.next();
                    if (fmcVar3.a().j() == wh9.u && fmcVar3.a().s()) {
                        z = true;
                        break;
                    }
                }
                String strY = czeVarD.y();
                krf krfVarJ = j(czeVarD);
                Boolean bool2 = (czeVarD.H() && edg.J0(czeVarD.g()) == null && (czeVarD.A() != null || czeVarD.z() != null)) ? Boolean.TRUE : null;
                if (list3.isEmpty()) {
                    linkedHashMap = new LinkedHashMap();
                    for (Object obj3 : list3) {
                        numQ = ((fmc) obj3).a().q();
                        numQ.getClass();
                        objV = linkedHashMap.get(numQ);
                        if (objV == null) {
                            objV = cg5.v(linkedHashMap, numQ);
                        }
                        ((List) objV).add(obj3);
                    }
                    arrayList = new ArrayList(linkedHashMap.size());
                    it = linkedHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        int iIntValue = ((Number) entry.getKey()).intValue();
                        list2 = (List) entry.getValue();
                        it2 = list2.iterator();
                        do {
                            if (it2.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it2.next();
                        } while (((fmc) next).a().e() != null);
                        fmcVar = (fmc) next;
                        if (fmcVar != null) {
                            strK = k(fmcVar.a().r());
                        } else {
                            strK = null;
                        }
                        if (fmcVar != null) {
                            arrayList3 = null;
                        } else {
                            arrayList3 = new ArrayList(rl2.t0(list2, 10));
                            for (fmc fmcVar4 : list2) {
                                Integer numE = fmcVar4.a().e();
                                numE.getClass();
                                int iIntValue2 = numE.intValue();
                                String strK2 = k(fmcVar4.a().r());
                                Iterator it6 = it4;
                                lv4VarB = fmcVar4.b();
                                if (lv4VarB != null) {
                                    krfVar = new krf(111, null, null, null, null, lv4VarB.s);
                                } else {
                                    krfVar = null;
                                }
                                if (fmcVar4.a().s()) {
                                    bool = Boolean.TRUE;
                                } else {
                                    bool = null;
                                }
                                Iterator it7 = it;
                                arrayList3.add(new haf(iIntValue2, strK2, krfVar, bool));
                                it = it7;
                                it4 = it6;
                            }
                        }
                        Iterator it8 = it4;
                        Iterator it9 = it;
                        arrayList.add(new oaf(iIntValue, strK, arrayList3));
                        it = it9;
                        it4 = it8;
                    }
                    arrayList2 = arrayList;
                } else {
                    Iterator it10 = list3.iterator();
                    while (true) {
                        if (!it10.hasNext()) {
                            linkedHashMap = new LinkedHashMap();
                            while (r2.hasNext()) {
                                numQ = ((fmc) obj3).a().q();
                                numQ.getClass();
                                objV = linkedHashMap.get(numQ);
                                if (objV == null) {
                                    objV = cg5.v(linkedHashMap, numQ);
                                }
                                ((List) objV).add(obj3);
                            }
                            arrayList = new ArrayList(linkedHashMap.size());
                            it = linkedHashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                Map.Entry entry2 = (Map.Entry) it.next();
                                int iIntValue3 = ((Number) entry2.getKey()).intValue();
                                list2 = (List) entry2.getValue();
                                it2 = list2.iterator();
                                do {
                                    if (it2.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it2.next();
                                } while (((fmc) next).a().e() != null);
                                fmcVar = (fmc) next;
                                if (fmcVar != null) {
                                    strK = k(fmcVar.a().r());
                                } else {
                                    strK = null;
                                }
                                if (fmcVar != null) {
                                    arrayList3 = null;
                                } else {
                                    arrayList3 = new ArrayList(rl2.t0(list2, 10));
                                    while (r11.hasNext()) {
                                        Integer numE2 = fmcVar4.a().e();
                                        numE2.getClass();
                                        int iIntValue4 = numE2.intValue();
                                        String strK3 = k(fmcVar4.a().r());
                                        Iterator it11 = it4;
                                        lv4VarB = fmcVar4.b();
                                        if (lv4VarB != null) {
                                            krfVar = new krf(111, null, null, null, null, lv4VarB.s);
                                        } else {
                                            krfVar = null;
                                        }
                                        if (fmcVar4.a().s()) {
                                            bool = Boolean.TRUE;
                                        } else {
                                            bool = null;
                                        }
                                        Iterator it12 = it;
                                        arrayList3.add(new haf(iIntValue4, strK3, krfVar, bool));
                                        it = it12;
                                        it4 = it11;
                                    }
                                }
                                Iterator it13 = it4;
                                Iterator it14 = it;
                                arrayList.add(new oaf(iIntValue3, strK, arrayList3));
                                it = it14;
                                it4 = it13;
                            }
                            arrayList2 = arrayList;
                        } else if (((fmc) it10.next()).a().q() == null) {
                            arrayList2 = null;
                        }
                    }
                }
                it3 = it4;
                rafVar = new raf(strY, krfVarJ, bool2, arrayList2, (iff) null, (String) null, z ? Boolean.TRUE : null, (Long) null, 176);
            }
            if (rafVar != null) {
                arrayList4.add(rafVar);
            }
            it4 = it3;
        }
        ArrayList arrayList5 = new ArrayList();
        for (Object obj4 : list) {
            if (((fmc) obj4).a().j() == wh9.t) {
                arrayList5.add(obj4);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList5.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj5 = arrayList5.get(i2);
            i2++;
            fmc fmcVar5 = (fmc) obj5;
            n0a n0aVarC = fmcVar5.c();
            laf lafVar = n0aVarC == null ? null : new laf(n0aVarC.f, i(n0aVarC), k(fmcVar5.a().r()), (iff) null, (String) null, fmcVar5.a().s() ? Boolean.TRUE : null, (Long) null, 88);
            if (lafVar != null) {
                arrayList6.add(lafVar);
            }
        }
        if (arrayList4.isEmpty()) {
            arrayList4 = null;
        }
        return new uaf(arrayList4, !arrayList6.isEmpty() ? arrayList6 : null);
    }

    public static l3f b(String str, List list) {
        str.getClass();
        list.getClass();
        if (str.equals("watching")) {
            ds.i("Never POST to:watching (§3.4)");
            return null;
        }
        boolean zEquals = str.equals("completed");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((fmc) obj).a().j() == wh9.u) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            fmc fmcVar = (fmc) obj2;
            cze czeVarD = fmcVar.d();
            zef zefVar = czeVarD == null ? null : new zef(str, czeVarD.y(), j(czeVarD), zEquals ? k(fmcVar.a().r()) : null);
            if (zefVar != null) {
                arrayList2.add(zefVar);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((fmc) obj3).a().j() == wh9.t) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj4 = arrayList3.get(i);
            i++;
            fmc fmcVar2 = (fmc) obj4;
            n0a n0aVarC = fmcVar2.c();
            tef tefVar = n0aVarC == null ? null : new tef(str, n0aVarC.f, i(n0aVarC), zEquals ? k(fmcVar2.a().r()) : null);
            if (tefVar != null) {
                arrayList4.add(tefVar);
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        return new l3f(arrayList2, arrayList4.isEmpty() ? null : arrayList4);
    }

    public static ilf d(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((fmc) obj).a().j() == wh9.u) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            Object obj2 = arrayList.get(i2);
            i2++;
            cze czeVarD = ((fmc) obj2).d();
            flf flfVar = czeVarD != null ? new flf(czeVarD.y(), j(czeVarD), null, null, 28) : null;
            if (flfVar != null) {
                arrayList2.add(flfVar);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (((fmc) obj3).a().j() == wh9.t) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj4 = arrayList3.get(i);
            i++;
            n0a n0aVarC = ((fmc) obj4).c();
            clf clfVar = n0aVarC == null ? null : new clf(n0aVarC.f, i(n0aVarC), null, null, 28);
            if (clfVar != null) {
                arrayList4.add(clfVar);
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2 = null;
        }
        return new ilf(arrayList2, arrayList4.isEmpty() ? null : arrayList4);
    }

    public static String f(String str) {
        String string = xcg.y1(str).toString();
        Pattern patternCompile = Pattern.compile("\n{3,}");
        patternCompile.getClass();
        string.getClass();
        String strReplaceAll = patternCompile.matcher(string).replaceAll("\n\n");
        strReplaceAll.getClass();
        ArrayList arrayList = new ArrayList(strReplaceAll.length());
        int i = 0;
        for (int i2 = 0; i2 < strReplaceAll.length(); i2++) {
            char cCharAt = strReplaceAll.charAt(i2);
            if (cCharAt == '\n' && (i = i + 1) > 5) {
                cCharAt = ' ';
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        return ql2.R0(arrayList, "", null, null, null, 62);
    }

    public static krf i(n0a n0aVar) {
        Long lJ0 = edg.J0(n0aVar.b);
        String str = n0aVar.e;
        String str2 = n0aVar.d;
        Integer num = n0aVar.c;
        return new krf(112, lJ0, str, str2, num != null ? String.valueOf(num.intValue()) : null, null);
    }

    public static krf j(cze czeVar) {
        Long lJ0 = edg.J0(czeVar.g());
        String strV = czeVar.v();
        String strN = czeVar.n();
        Integer numZ = czeVar.z();
        String strValueOf = numZ != null ? String.valueOf(numZ.intValue()) : null;
        Integer numA = czeVar.A();
        return new krf(96, lJ0, strV, strN, strValueOf, numA != null ? String.valueOf(numA.intValue()) : null);
    }

    public static String k(String str) {
        return e77.i(str, "unknown") ? "1970-01-01T00:00:01Z" : str;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x016b  */
    /* JADX WARN: Code duplicated, block: B:58:0x017a  */
    /* JADX WARN: Code duplicated, block: B:59:0x017d  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x01db  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00af -> B:42:0x00fd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ca -> B:32:0x00d4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x017a -> B:66:0x019f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x0193 -> B:62:0x0196). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:78:0x01ce
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(java.util.List r28, boolean r29, defpackage.la3 r30) {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ylf.c(java.util.List, boolean, la3):java.lang.Object");
    }

    public final uaf e(List list) {
        raf rafVar;
        ArrayList arrayList;
        raf rafVar2;
        ol8 ol8VarA;
        ol8 ol8VarA2;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fmc fmcVar = (fmc) it.next();
            String strN = fmcVar.a().n();
            if (strN != null) {
                ol8VarA = iaf.c().a(0, strN);
                ol8VarA2 = iaf.b().a(0, strN);
            } else {
                ol8VarA = null;
                ol8VarA2 = null;
            }
            n0a n0aVarC = fmcVar.c();
            cze czeVarD = fmcVar.d();
            Integer numQ = fmcVar.a().q();
            Integer numE = fmcVar.a().e();
            if (ol8VarA != null) {
                if (n0aVarC != null) {
                    arrayList2.add(new laf((String) null, i(n0aVarC), (String) null, (iff) null, (String) null, (Boolean) null, Long.valueOf(Long.parseLong((String) ((ml8) ol8VarA.a()).get(1))), 61));
                } else if (czeVarD != null) {
                    arrayList3.add(new raf((String) null, j(czeVarD), (Boolean) null, (ArrayList) null, (iff) null, (String) null, Boolean.TRUE, Long.valueOf(Long.parseLong((String) ((ml8) ol8VarA.a()).get(1))), 61));
                }
            }
            if (ol8VarA2 != null && czeVarD != null) {
                vlf vlfVar = new vlf(czeVarD.g(), Long.parseLong((String) ((ml8) ol8VarA2.a()).get(1)));
                Object arrayList4 = linkedHashMap.get(vlfVar);
                if (arrayList4 == null) {
                    arrayList4 = new ArrayList();
                    linkedHashMap.put(vlfVar, arrayList4);
                }
                ((List) arrayList4).add(new k3b(Integer.valueOf(Integer.parseInt((String) ((ml8) ol8VarA2.a()).get(2))), Integer.valueOf(Integer.parseInt((String) ((ml8) ol8VarA2.a()).get(3)))));
                linkedHashMap2.put(vlfVar, czeVarD);
            } else if (strN != null && iaf.h(strN) && n0aVarC != null) {
                arrayList2.add(new laf((String) null, i(n0aVarC), (String) null, (iff) null, (String) null, (Boolean) null, (Long) null, 125));
            } else if (strN == null || !iaf.h(strN) || czeVarD == null || numQ == null || numE == null) {
                leg.X0(this.b.a, null, bjb.p("Skipping non-surgical REMOVE_HISTORY_ENTRY payload=", fmcVar.a().n()), false);
            } else {
                String strG = czeVarD.g();
                Object objU = linkedHashMap3.get(strG);
                if (objU == null) {
                    objU = cg5.u(strG, linkedHashMap3);
                }
                ((List) objU).add(new k3b(numQ, numE));
                linkedHashMap4.put(czeVarD.g(), czeVarD);
            }
        }
        raf rafVar3 = null;
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (true) {
            int i = 10;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            vlf vlfVar2 = (vlf) entry.getKey();
            List list2 = (List) entry.getValue();
            cze czeVar = (cze) linkedHashMap2.get(vlfVar2);
            if (czeVar == null) {
                arrayList = arrayList2;
                rafVar2 = rafVar3;
            } else {
                krf krfVarJ = j(czeVar);
                long jA = vlfVar2.a();
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                for (Object obj : list2) {
                    Integer numValueOf = Integer.valueOf(((Number) ((k3b) obj).q).intValue());
                    Object objV = linkedHashMap5.get(numValueOf);
                    if (objV == null) {
                        objV = cg5.v(linkedHashMap5, numValueOf);
                    }
                    ((List) objV).add(obj);
                }
                ArrayList arrayList6 = new ArrayList(linkedHashMap5.size());
                for (Map.Entry entry2 : linkedHashMap5.entrySet()) {
                    int iIntValue = ((Number) entry2.getKey()).intValue();
                    List list3 = (List) entry2.getValue();
                    ArrayList arrayList7 = arrayList2;
                    ArrayList arrayList8 = new ArrayList(rl2.t0(list3, i));
                    Iterator it3 = list3.iterator();
                    while (it3.hasNext()) {
                        arrayList8.add(new haf(((Number) ((k3b) it3.next()).t).intValue()));
                    }
                    arrayList6.add(new oaf(iIntValue, arrayList8));
                    arrayList2 = arrayList7;
                    i = 10;
                }
                arrayList = arrayList2;
                rafVar2 = new raf((String) null, krfVarJ, (Boolean) null, arrayList6, (iff) null, (String) null, Boolean.TRUE, Long.valueOf(jA), 53);
            }
            if (rafVar2 != null) {
                arrayList5.add(rafVar2);
            }
            arrayList2 = arrayList;
            rafVar3 = null;
        }
        ArrayList arrayList9 = arrayList2;
        ArrayList arrayList10 = new ArrayList();
        for (Map.Entry entry3 : linkedHashMap3.entrySet()) {
            String str = (String) entry3.getKey();
            List list4 = (List) entry3.getValue();
            cze czeVar2 = (cze) linkedHashMap4.get(str);
            if (czeVar2 == null) {
                rafVar = null;
            } else {
                krf krfVarJ2 = j(czeVar2);
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                for (Object obj2 : list4) {
                    Integer numValueOf2 = Integer.valueOf(((Number) ((k3b) obj2).q).intValue());
                    Object objV2 = linkedHashMap6.get(numValueOf2);
                    if (objV2 == null) {
                        objV2 = cg5.v(linkedHashMap6, numValueOf2);
                    }
                    ((List) objV2).add(obj2);
                }
                ArrayList arrayList11 = new ArrayList(linkedHashMap6.size());
                for (Map.Entry entry4 : linkedHashMap6.entrySet()) {
                    int iIntValue2 = ((Number) entry4.getKey()).intValue();
                    List list5 = (List) entry4.getValue();
                    ArrayList arrayList12 = new ArrayList(rl2.t0(list5, 10));
                    Iterator it4 = list5.iterator();
                    while (it4.hasNext()) {
                        arrayList12.add(new haf(((Number) ((k3b) it4.next()).t).intValue()));
                    }
                    arrayList11.add(new oaf(iIntValue2, arrayList12));
                }
                rafVar = new raf((String) null, krfVarJ2, (Boolean) null, arrayList11, (iff) null, (String) null, (Boolean) null, (Long) null, 245);
            }
            if (rafVar != null) {
                arrayList10.add(rafVar);
            }
        }
        ArrayList arrayListF1 = ql2.f1(ql2.f1(arrayList3, arrayList5), arrayList10);
        if (arrayListF1.isEmpty()) {
            arrayListF1 = null;
        }
        return new uaf(arrayListF1, !arrayList9.isEmpty() ? arrayList9 : null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Enum g(String str, la3 la3Var) {
        wlf wlfVar;
        if (la3Var instanceof wlf) {
            wlfVar = (wlf) la3Var;
            int i = wlfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wlfVar.x = i - Integer.MIN_VALUE;
            } else {
                wlfVar = new wlf(this, la3Var);
            }
        } else {
            wlfVar = new wlf(this, la3Var);
        }
        Object objI = wlfVar.v;
        int i2 = wlfVar.x;
        de6 de6Var = de6.t;
        if (i2 == 0) {
            d26.N(objI);
            wh9 wh9Var = wh9.t;
            wlfVar.x = 1;
            objI = sc6.i(this.a, de6Var, wh9Var, str, wlfVar);
            jc3 jc3Var = jc3.q;
            if (objI == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objI);
        }
        if (((Boolean) objI).booleanValue()) {
            return de6Var;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005f, code lost:
    
        if (r10 == r7) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum h(java.lang.String r9, defpackage.la3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.xlf
            if (r0 == 0) goto L13
            r0 = r10
            xlf r0 = (defpackage.xlf) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            xlf r0 = new xlf
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.w
            int r1 = r0.y
            de6 r2 = defpackage.de6.v
            de6 r3 = defpackage.de6.u
            sc6 r8 = r8.a
            r4 = 0
            r5 = 2
            r6 = 1
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L3d
            if (r1 == r6) goto L37
            if (r1 != r5) goto L31
            defpackage.d26.N(r10)
            goto L62
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r4
        L37:
            java.lang.String r9 = r0.v
            defpackage.d26.N(r10)
            goto L4c
        L3d:
            defpackage.d26.N(r10)
            wh9 r10 = defpackage.wh9.u
            r0.v = r9
            r0.y = r6
            java.lang.Object r10 = defpackage.sc6.i(r8, r3, r10, r9, r0)
            if (r10 == r7) goto L61
        L4c:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L55
            return r3
        L55:
            wh9 r10 = defpackage.wh9.u
            r0.v = r4
            r0.y = r5
            java.lang.Object r10 = defpackage.sc6.i(r8, r2, r10, r9, r0)
            if (r10 != r7) goto L62
        L61:
            return r7
        L62:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r8 = r10.booleanValue()
            if (r8 == 0) goto L6b
            return r2
        L6b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ylf.h(java.lang.String, la3):java.lang.Enum");
    }
}
