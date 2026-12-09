package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class is0 {
    public static final ef8 j = new ef8("AvailabilityCheckStep");
    public final wv0 a;
    public final mv9 b;
    public final ate c;
    public final y2j d;
    public final vs0 e;
    public final yia f;
    public final l0f g;
    public final jhh h;
    public final gw0 i;

    public is0(wv0 wv0Var, mv9 mv9Var, ate ateVar, y2j y2jVar, vs0 vs0Var, yia yiaVar, l0f l0fVar, jhh jhhVar, gw0 gw0Var) {
        wv0Var.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        y2jVar.getClass();
        vs0Var.getClass();
        yiaVar.getClass();
        l0fVar.getClass();
        jhhVar.getClass();
        gw0Var.getClass();
        this.a = wv0Var;
        this.b = mv9Var;
        this.c = ateVar;
        this.d = y2jVar;
        this.e = vs0Var;
        this.f = yiaVar;
        this.g = l0fVar;
        this.h = jhhVar;
        this.i = gw0Var;
    }

    public static final bs0 b(is0 is0Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, v30 v30Var, String str, String str2, List list) {
        String str3;
        c8j c8jVar;
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d(linkedHashMap2, linkedHashMap, v30Var, (qs0) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (arrayList2.isEmpty()) {
            return null;
        }
        gw0 gw0Var = is0Var.i;
        wv0 wv0Var = is0Var.a;
        Set set = gw0.b;
        boolean zB = gw0Var.b(wv0Var, ty1.u0, null);
        Iterator it2 = list.iterator();
        int i3 = 0;
        int i4 = 0;
        while (it2.hasNext()) {
            qs0 qs0Var = (qs0) it2.next();
            if (e77.i(qs0Var.a(), "movie")) {
                i++;
            } else if (zB && (c8jVar = (c8j) linkedHashMap.get(Integer.valueOf(qs0Var.e()))) != null && c8jVar.e()) {
                i4++;
            } else {
                i3++;
            }
        }
        if (i < i3 || i < i4) {
            str3 = i3 >= i4 ? "shows" : "anime";
        } else {
            str3 = "movies";
        }
        return new bs0(str, str2, str3, arrayList2);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0097  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public static final Object c(is0 is0Var, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, v30 v30Var, qs0 qs0Var, String str, la3 la3Var) {
        fs0 fs0Var;
        String strD;
        String str2;
        n0a n0aVar;
        Object objM0;
        c8j c8jVar;
        String strA;
        LinkedHashMap linkedHashMap3 = linkedHashMap;
        qs0 qs0Var2 = qs0Var;
        if (la3Var instanceof fs0) {
            fs0Var = (fs0) la3Var;
            int i = fs0Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                fs0Var.A = i - Integer.MIN_VALUE;
            } else {
                fs0Var = new fs0(la3Var);
            }
        } else {
            fs0Var = new fs0(la3Var);
        }
        Object obj = fs0Var.z;
        int i2 = fs0Var.A;
        if (i2 == 0) {
            d26.N(obj);
            strD = d(linkedHashMap2, linkedHashMap3, v30Var, qs0Var2);
            if (strD.length() <= 0) {
                strD = null;
            }
            if (strD != null) {
                if (e77.i(qs0Var2.a(), "movie")) {
                    mv9 mv9Var = is0Var.b;
                    int iE = qs0Var2.e();
                    fs0Var.v = linkedHashMap3;
                    fs0Var.w = qs0Var2;
                    str2 = str;
                    fs0Var.x = str2;
                    fs0Var.y = strD;
                    fs0Var.A = 1;
                    objM0 = leg.M0(fs0Var, new b96(iE, mv9Var, null), mv9Var.a, true, false);
                    jc3 jc3Var = jc3.q;
                    if (objM0 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    str2 = str;
                    n0aVar = null;
                }
                String str3 = strD;
                String str4 = str2;
                if (n0aVar != null || (strA = n0aVar.b) == null) {
                    c8jVar = (c8j) linkedHashMap3.get(new Integer(qs0Var2.e()));
                    if (c8jVar != null) {
                        strA = c8jVar.a();
                    }
                }
                return new cs0(qs0Var2.a(), qs0Var2.e(), qs0Var2.c(), str4, str3, strA, n0aVar);
            }
            return null;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        String str5 = fs0Var.y;
        String str6 = fs0Var.x;
        qs0 qs0Var3 = fs0Var.w;
        LinkedHashMap linkedHashMap4 = fs0Var.v;
        d26.N(obj);
        strD = str5;
        linkedHashMap3 = linkedHashMap4;
        objM0 = obj;
        str2 = str6;
        qs0Var2 = qs0Var3;
        n0a n0aVar2 = (n0a) objM0;
        if (n0aVar2 != null) {
            n0aVar = n0aVar2;
            String str7 = strD;
            String str8 = str2;
            if (n0aVar != null) {
                c8jVar = (c8j) linkedHashMap3.get(new Integer(qs0Var2.e()));
                if (c8jVar != null) {
                    strA = c8jVar.a();
                }
            } else {
                c8jVar = (c8j) linkedHashMap3.get(new Integer(qs0Var2.e()));
                if (c8jVar != null) {
                    strA = c8jVar.a();
                }
            }
            return new cs0(qs0Var2.a(), qs0Var2.e(), qs0Var2.c(), str8, str7, strA, n0aVar);
        }
        return null;
    }

    public static final String d(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, v30 v30Var, qs0 qs0Var) {
        String strR;
        String strA;
        if (e77.i(qs0Var.a(), "movie")) {
            q7j q7jVar = (q7j) linkedHashMap.get(Integer.valueOf(qs0Var.e()));
            return (q7jVar == null || (strA = q7jVar.a()) == null) ? "" : strA;
        }
        c8j c8jVar = (c8j) linkedHashMap2.get(Integer.valueOf(qs0Var.e()));
        return (c8jVar == null || (strR = q6e.R(v30Var, c8jVar.c(), c8jVar.b())) == null) ? "" : strR;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0173  */
    /* JADX WARN: Code duplicated, block: B:57:0x0199  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:59:0x01bb -> B:60:0x01c4). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:61:0x01ce -> B:62:0x01e2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.io.Serializable a(java.util.List r18, java.util.List r19, java.util.List r20, defpackage.la3 r21) {
        /*
            Method dump skipped, instruction units count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is0.a(java.util.List, java.util.List, java.util.List, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:55:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[LOOP:0: B:53:0x019f->B:63:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object e(List list, List list2, List list3, la3 la3Var) {
        gs0 gs0Var;
        Iterator it;
        String str;
        List list4;
        Iterator it2;
        String str2;
        List list5;
        if (la3Var instanceof gs0) {
            gs0Var = (gs0) la3Var;
            int i = gs0Var.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                gs0Var.A = i - Integer.MIN_VALUE;
            } else {
                gs0Var = new gs0(this, la3Var);
            }
        } else {
            gs0Var = new gs0(this, la3Var);
        }
        Object obj = gs0Var.y;
        int i2 = gs0Var.A;
        vs0 vs0Var = this.e;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                it = gs0Var.x;
                list4 = gs0Var.w;
                str = gs0Var.v;
                d26.N(obj);
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                it2 = gs0Var.x;
                str2 = gs0Var.v;
                d26.N(obj);
            }
            while (it2.hasNext()) {
                list5 = (List) it2.next();
                gs0Var.v = str2;
                gs0Var.w = null;
                gs0Var.x = it2;
                gs0Var.A = 2;
                if (vs0Var.a(str2, "show", list5, gs0Var) == jc3Var) {
                    return jc3Var;
                }
            }
            return woi.a;
        }
        d26.N(obj);
        gu3 gu3Var = gu3.a;
        o37 o37VarE = q37.a.e();
        xw2 xw2Var = uk4.t;
        String string = o37VarE.b(bki.d0(180, yk4.DAYS)).toString();
        HashSet hashSet = new HashSet();
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            hashSet.add(new Integer(((q7j) it3.next()).b()));
        }
        HashSet hashSet2 = new HashSet();
        Iterator it4 = list3.iterator();
        while (it4.hasNext()) {
            hashSet2.add(new Integer(((c8j) it4.next()).d()));
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            ss0 ss0Var = (ss0) obj2;
            if (e77.i(ss0Var.a(), "movie") && !hashSet.contains(new Integer(ss0Var.b()))) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            arrayList2.add(new Integer(((ss0) obj3).b()));
        }
        List listY1 = ql2.y1(ql2.C1(arrayList2));
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : list) {
            ss0 ss0Var2 = (ss0) obj4;
            if (e77.i(ss0Var2.a(), "show") && !hashSet2.contains(new Integer(ss0Var2.b()))) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj5 = arrayList3.get(i4);
            i4++;
            arrayList4.add(new Integer(((ss0) obj5).b()));
        }
        List listY2 = ql2.y1(ql2.C1(arrayList4));
        it = ql2.D0(listY1, 999).iterator();
        str = string;
        list4 = listY2;
        while (it.hasNext()) {
            List list6 = (List) it.next();
            gs0Var.v = str;
            gs0Var.w = list4;
            gs0Var.x = it;
            gs0Var.A = 1;
            if (vs0Var.a(str, "movie", list6, gs0Var) == jc3Var) {
                return jc3Var;
            }
        }
        it2 = ql2.D0(list4, 999).iterator();
        str2 = str;
        while (it2.hasNext()) {
            list5 = (List) it2.next();
            gs0Var.v = str2;
            gs0Var.w = null;
            gs0Var.x = it2;
            gs0Var.A = 2;
            if (vs0Var.a(str2, "show", list5, gs0Var) == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0289  */
    /* JADX WARN: Code duplicated, block: B:60:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v12, types: [pw7] */
    /* JADX WARN: Type inference failed for: r14v32 */
    /* JADX WARN: Type inference failed for: r14v33 */
    /* JADX WARN: Type inference failed for: r14v44 */
    /* JADX WARN: Type inference failed for: r14v45 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15, types: [pw7] */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v9 */
    /* JADX WARN: Type inference failed for: r30v0, types: [is0] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9, types: [pw7] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x02b7 -> B:61:0x02bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0349 -> B:72:0x0351). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object f(defpackage.la3 r31) {
        /*
            Method dump skipped, instruction units count: 1472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.is0.f(la3):java.lang.Object");
    }
}
