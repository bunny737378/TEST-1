package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ki6 {
    public final x9i a;
    public final hhi b;
    public final pq6 c;
    public final pq6 d;
    public final pq6 e;

    public ki6(x9i x9iVar, hhi hhiVar) {
        x9iVar.getClass();
        hhiVar.getClass();
        this.a = x9iVar;
        this.b = hhiVar;
        this.c = new pq6((byte) 7);
        this.d = new pq6((byte) 7);
        this.e = new pq6((byte) 7);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x007c  */
    public static ArrayList a(List list, ArrayList arrayList, gt5 gt5Var, gt5 gt5Var2) {
        k3b k3bVar;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                bn1.b0();
                throw null;
            }
            if (linkedHashSet.add(gt5Var.j(obj))) {
                arrayList2.add(obj);
            }
            if (i2 != 0 && i2 % 6 == 0 && !arrayList.isEmpty()) {
                Object objRemove = arrayList.remove(0);
                if (linkedHashSet.add(gt5Var.j(objRemove))) {
                    arrayList2.add(objRemove);
                }
            }
            i2 = i3;
        }
        gu3 gu3Var = gu3.a;
        ea8 ea8VarO = gu3.O();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        while (i < size) {
            Object obj2 = arrayList2.get(i);
            i++;
            String str = (String) gt5Var2.j(obj2);
            if (str != null) {
                gu3 gu3Var2 = gu3.a;
                ea8 ea8VarF = gu3.F(str);
                if (ea8VarF == null || ea8VarF.compareTo(ea8VarO) > 0) {
                    k3bVar = null;
                } else {
                    k3bVar = new k3b(obj2, ea8VarF);
                }
            } else {
                k3bVar = null;
            }
            if (k3bVar != null) {
                arrayList3.add(k3bVar);
            }
        }
        List listN1 = ql2.n1(arrayList3, new n75((byte) 20));
        ArrayList arrayList4 = new ArrayList(rl2.t0(listN1, 10));
        Iterator it = listN1.iterator();
        while (it.hasNext()) {
            arrayList4.add(((k3b) it.next()).q);
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x006c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:33:0x0093  */
    /* JADX WARN: Code duplicated, block: B:38:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) throws Throwable {
        zh6 zh6Var;
        List<ha4> list;
        Map map;
        ArrayList arrayList;
        String str;
        if (la3Var instanceof zh6) {
            zh6Var = (zh6) la3Var;
            int i = zh6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                zh6Var.y = i - Integer.MIN_VALUE;
            } else {
                zh6Var = new zh6(this, la3Var);
            }
        } else {
            zh6Var = new zh6(this, la3Var);
        }
        Object objY = zh6Var.w;
        int i2 = zh6Var.y;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objY);
            ai6 ai6Var = new ai6(this, ja3Var, (byte) 0);
            zh6Var.y = 1;
            objY = this.d.y(ai6Var, zh6Var);
            if (objY != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objY);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = zh6Var.v;
            d26.N(objY);
        }
        map = (Map) objY;
        if (map.isEmpty()) {
            return list;
        }
        arrayList = new ArrayList(rl2.t0(list, 10));
        for (ha4 ha4VarA : list) {
            str = (String) map.get(ha4VarA.b());
            if (str != null) {
                ha4VarA = ha4.a(ha4VarA, str);
            }
            arrayList.add(ha4VarA);
        }
        return arrayList;
        List list2 = (List) objY;
        hhi hhiVar = this.b;
        if (!hhiVar.i()) {
            return list2;
        }
        zh6Var.v = list2;
        zh6Var.y = 2;
        Object objH = hhiVar.h(zh6Var);
        if (objH != jc3Var) {
            objY = objH;
            list = list2;
            map = (Map) objY;
            if (map.isEmpty()) {
                return list;
            }
            arrayList = new ArrayList(rl2.t0(list, 10));
            while (r7.hasNext()) {
                str = (String) map.get(ha4VarA.b());
                if (str != null) {
                    ha4VarA = ha4.a(ha4VarA, str);
                }
                arrayList.add(ha4VarA);
            }
            return arrayList;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:28:0x006b  */
    /* JADX WARN: Code duplicated, block: B:31:0x0080  */
    /* JADX WARN: Code duplicated, block: B:33:0x0092  */
    /* JADX WARN: Code duplicated, block: B:38:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) throws Throwable {
        bi6 bi6Var;
        List<ha4> list;
        Map map;
        ArrayList arrayList;
        String str;
        if (la3Var instanceof bi6) {
            bi6Var = (bi6) la3Var;
            int i = bi6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                bi6Var.y = i - Integer.MIN_VALUE;
            } else {
                bi6Var = new bi6(this, la3Var);
            }
        } else {
            bi6Var = new bi6(this, la3Var);
        }
        Object objY = bi6Var.w;
        int i2 = bi6Var.y;
        byte b = 2;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objY);
            ai6 ai6Var = new ai6(this, ja3Var, b);
            bi6Var.y = 1;
            objY = this.e.y(ai6Var, bi6Var);
            if (objY != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objY);
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = bi6Var.v;
            d26.N(objY);
        }
        map = (Map) objY;
        if (map.isEmpty()) {
            return list;
        }
        arrayList = new ArrayList(rl2.t0(list, 10));
        for (ha4 ha4VarA : list) {
            str = (String) map.get(ha4VarA.b());
            if (str != null) {
                ha4VarA = ha4.a(ha4VarA, str);
            }
            arrayList.add(ha4VarA);
        }
        return arrayList;
        List list2 = (List) objY;
        hhi hhiVar = this.b;
        if (!hhiVar.i()) {
            return list2;
        }
        bi6Var.v = list2;
        bi6Var.y = 2;
        Object objJ = hhiVar.j(bi6Var);
        if (objJ != jc3Var) {
            objY = objJ;
            list = list2;
            map = (Map) objY;
            if (map.isEmpty()) {
                return list;
            }
            arrayList = new ArrayList(rl2.t0(list, 10));
            while (r7.hasNext()) {
                str = (String) map.get(ha4VarA.b());
                if (str != null) {
                    ha4VarA = ha4.a(ha4VarA, str);
                }
                arrayList.add(ha4VarA);
            }
            return arrayList;
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0073, code lost:
    
        if (r0 != r8) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r0 != r8) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b8, code lost:
    
        if (r0 != r8) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d8, code lost:
    
        if (r0 == r8) goto L43;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.n0i r10, defpackage.uzh r11, int r12, boolean r13, defpackage.la3 r14) {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki6.d(n0i, uzh, int, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d0, code lost:
    
        if (r1 != r13) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0137, code lost:
    
        if (r1 != r13) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0184, code lost:
    
        if (r1 != r13) goto L73;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object e(defpackage.g2i r26, int r27, java.util.List r28, defpackage.rc5 r29, boolean r30, defpackage.la3 r31) {
        /*
            Method dump skipped, instruction units count: 469
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki6.e(g2i, int, java.util.List, rc5, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0155, code lost:
    
        if (r1 != r15) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01c7, code lost:
    
        if (r1 != r15) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x021f, code lost:
    
        if (r1 != r15) goto L82;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.tbi r31, int r32, java.util.List r33, java.util.List r34, defpackage.rc5 r35, boolean r36, defpackage.la3 r37) {
        /*
            Method dump skipped, instruction units count: 633
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki6.f(tbi, int, java.util.List, java.util.List, rc5, boolean, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(String str, la3 la3Var) {
        fi6 fi6Var;
        if (la3Var instanceof fi6) {
            fi6Var = (fi6) la3Var;
            int i = fi6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fi6Var.x = i - Integer.MIN_VALUE;
            } else {
                fi6Var = new fi6(this, la3Var);
            }
        } else {
            fi6Var = new fi6(this, la3Var);
        }
        fi6 fi6Var2 = fi6Var;
        Object objE = fi6Var2.v;
        int i2 = fi6Var2.x;
        if (i2 == 0) {
            d26.N(objE);
            int iC0 = ul8.c0(str);
            fi6Var2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.f, "recommendations/movies/{id}", new r0f(iC0, (byte) 9), new w9i(bm2Var, (byte) 2), fi6Var2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a()) {
            return woi.a;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(String str, la3 la3Var) {
        gi6 gi6Var;
        if (la3Var instanceof gi6) {
            gi6Var = (gi6) la3Var;
            int i = gi6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                gi6Var.x = i - Integer.MIN_VALUE;
            } else {
                gi6Var = new gi6(this, la3Var);
            }
        } else {
            gi6Var = new gi6(this, la3Var);
        }
        gi6 gi6Var2 = gi6Var;
        Object objE = gi6Var2.v;
        int i2 = gi6Var2.x;
        if (i2 == 0) {
            d26.N(objE);
            int iC0 = ul8.c0(str);
            gi6Var2.x = 1;
            bm2 bm2Var = this.a.a;
            objE = bm2Var.e(qo6.f, "recommendations/shows/{id}", new r0f(iC0, (byte) 10), new w9i(bm2Var, (byte) 3), gi6Var2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objE);
        }
        pbd pbdVar = (pbd) objE;
        if (pbdVar.a()) {
            return woi.a;
        }
        w46.g(pbdVar);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable i(List list, la3 la3Var) {
        ji6 ji6Var;
        Object acdVar;
        if (la3Var instanceof ji6) {
            ji6Var = (ji6) la3Var;
            int i = ji6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ji6Var.y = i - Integer.MIN_VALUE;
            } else {
                ji6Var = new ji6(this, la3Var);
            }
        } else {
            ji6Var = new ji6(this, la3Var);
        }
        Object objY = ji6Var.w;
        int i2 = ji6Var.y;
        byte b = 1;
        ja3 ja3Var = null;
        try {
            if (i2 == 0) {
                d26.N(objY);
                if (!list.isEmpty()) {
                    ji6Var.v = list;
                    ji6Var.y = 1;
                    objY = this.c.y(new ai6(this, ja3Var, b), ji6Var);
                    jc3 jc3Var = jc3.q;
                    if (objY == jc3Var) {
                        return jc3Var;
                    }
                }
                return mp4.q;
            }
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            list = ji6Var.v;
            d26.N(objY);
            acdVar = (List) objY;
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        if (acdVar instanceof acd) {
            acdVar = null;
        }
        List list2 = (List) acdVar;
        if (list2 != null) {
            int iQ = kk8.Q(rl2.t0(list2, 10));
            if (iQ < 16) {
                iQ = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
            for (Object obj : list2) {
                linkedHashMap.put(new Integer(((oa4) obj).a()), obj);
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                oa4 oa4Var = (oa4) cg5.i(((Number) it.next()).intValue(), linkedHashMap);
                String strB = oa4Var != null ? oa4Var.b() : null;
                if (strB != null) {
                    arrayList.add(strB);
                }
            }
            return arrayList;
        }
        return mp4.q;
    }
}
