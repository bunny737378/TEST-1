package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class daf {
    public static final List g = bn1.O(wh9.t, wh9.u);
    public final q0b a;
    public final mv9 b;
    public final ate c;
    public final m45 d;
    public final mmg e;
    public final ahd f;

    public daf(q0b q0bVar, mv9 mv9Var, ate ateVar, m45 m45Var, mmg mmgVar, ahd ahdVar) {
        q0bVar.getClass();
        mv9Var.getClass();
        ateVar.getClass();
        m45Var.getClass();
        mmgVar.getClass();
        ahdVar.getClass();
        this.a = q0bVar;
        this.b = mv9Var;
        this.c = ateVar;
        this.d = m45Var;
        this.e = mmgVar;
        this.f = ahdVar;
        new ef8("SimklFavorites");
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0084  */
    /* JADX WARN: Code duplicated, block: B:25:0x0099  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b4 A[LOOP:2: B:29:0x00b2->B:30:0x00b4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x00db  */
    /* JADX WARN: Code duplicated, block: B:51:0x0156  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f8, code lost:
    
        if (r1 != r9) goto L36;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x0122 -> B:45:0x0131). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.util.ArrayList r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.daf.a(java.util.ArrayList, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object b(ArrayList arrayList, la3 la3Var) {
        z9f z9fVar;
        ArrayList arrayList2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        if (la3Var instanceof z9f) {
            z9fVar = (z9f) la3Var;
            int i = z9fVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                z9fVar.y = i - Integer.MIN_VALUE;
            } else {
                z9fVar = new z9f(this, la3Var);
            }
        } else {
            z9fVar = new z9f(this, la3Var);
        }
        Object obj = z9fVar.w;
        int i2 = z9fVar.y;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            ArrayList arrayListV = tb2.v(obj);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (((x9f) obj2).a == wh9.t) {
                    arrayListV.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(rl2.t0(arrayListV, 10));
            int size2 = arrayListV.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size2) {
                    break;
                }
                Object obj3 = arrayListV.get(i4);
                i4++;
                x9f x9fVar = (x9f) obj3;
                String str6 = x9fVar.b;
                f8f f8fVar = x9fVar.c;
                String str7 = f8fVar.a;
                rbf rbfVar = f8fVar.e;
                String strA = wl6.a(str7 != null ? str7 : "");
                Integer num = f8fVar.b;
                Integer numG0 = (rbfVar == null || (str5 = rbfVar.d) == null) ? null : edg.G0(10, str5);
                if (rbfVar != null) {
                    String str8 = rbfVar.c;
                    str4 = rbfVar.b;
                    str3 = str8;
                } else {
                    str3 = null;
                    str4 = null;
                }
                arrayList3.add(new n0a(str6, numG0, str3, str4, strA, num, (d3j) null, (Integer) null, (Double) null, (String) null, (String) null, (String) null, 0L, (Integer) null, (Double) null, (String) null, (Long) null, 0, false, false, 2097025));
            }
            ArrayList arrayList4 = new ArrayList();
            int size3 = arrayList.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj4 = arrayList.get(i5);
                i5++;
                if (((x9f) obj4).a == wh9.u) {
                    arrayList4.add(obj4);
                }
            }
            arrayList2 = new ArrayList(rl2.t0(arrayList4, 10));
            int size4 = arrayList4.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj5 = arrayList4.get(i6);
                i6++;
                x9f x9fVar2 = (x9f) obj5;
                String str9 = x9fVar2.b;
                f8f f8fVar2 = x9fVar2.c;
                String str10 = f8fVar2.a;
                rbf rbfVar2 = f8fVar2.e;
                if (str10 == null) {
                    str10 = "";
                }
                arrayList2.add(new cze(str9, (rbfVar2 == null || (str2 = rbfVar2.d) == null) ? null : edg.G0(10, str2), rbfVar2 != null ? rbfVar2.c : null, (rbfVar2 == null || (str = rbfVar2.e) == null) ? null : edg.G0(10, str), rbfVar2 != null ? rbfVar2.b : null, wl6.a(str10), f8fVar2.b, null, false, e77.i(f8fVar2.c, "anime"), null, null, null, null, 0, null, null, null, null, 0L, null, null, null, 0, null, null, null, false, -16767, 3));
            }
            if (!arrayList3.isEmpty()) {
                z9fVar.v = arrayList2;
                z9fVar.y = 1;
                if (this.b.l(arrayList3, z9fVar) != jc3Var) {
                }
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList2 = z9fVar.v;
        d26.N(obj);
        if (!arrayList2.isEmpty()) {
            z9fVar.v = null;
            z9fVar.y = 2;
            if (this.c.u(arrayList2, z9fVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:? A[LOOP:0: B:30:0x00dc->B:40:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00aa, code lost:
    
        if (r0.e(r5, r6) != r13) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.wh9 r22, java.util.ArrayList r23, long r24, defpackage.la3 r26) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.daf.c(wh9, java.util.ArrayList, long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object d(List list, boolean z, boolean z2, la3 la3Var) {
        aaf aafVar;
        ArrayList arrayList;
        boolean z3;
        boolean z4;
        boolean z5;
        rbf rbfVar;
        Long l;
        ArrayList arrayList2;
        if (la3Var instanceof aaf) {
            aafVar = (aaf) la3Var;
            int i = aafVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                aafVar.A = i - Integer.MIN_VALUE;
            } else {
                aafVar = new aaf(this, la3Var);
            }
        } else {
            aafVar = new aaf(this, la3Var);
        }
        aaf aafVar2 = aafVar;
        Object obj = aafVar2.y;
        int i2 = aafVar2.A;
        jc3 jc3Var = jc3.q;
        if (i2 != 0) {
            if (i2 == 1) {
                boolean z6 = aafVar2.x;
                z3 = aafVar2.w;
                ArrayList arrayList3 = aafVar2.v;
                d26.N(obj);
                z5 = z6;
                z4 = true;
                arrayList = arrayList3;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                arrayList2 = aafVar2.v;
                d26.N(obj);
            }
            arrayList2.size();
            return woi.a;
        }
        ArrayList arrayListV = tb2.v(obj);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f8f f8fVar = (f8f) it.next();
            wh9 wh9VarJ = q6e.J(f8fVar);
            x9f x9fVar = (wh9VarJ == null || (rbfVar = f8fVar.e) == null || (l = rbfVar.a) == null) ? null : new x9f(wh9VarJ, String.valueOf(l.longValue()), f8fVar, 0);
            if (x9fVar != null) {
                arrayListV.add(x9fVar);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList4 = new ArrayList();
        int size = arrayListV.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayListV.get(i3);
            i3++;
            x9f x9fVar2 = (x9f) obj2;
            if (hashSet.add(new k3b(x9fVar2.a, x9fVar2.b))) {
                arrayList4.add(obj2);
            }
        }
        ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList4, 10));
        int size2 = arrayList4.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj3 = arrayList4.get(i5);
            i5++;
            int i6 = i4 + 1;
            if (i4 < 0) {
                bn1.b0();
                throw null;
            }
            x9f x9fVar3 = (x9f) obj3;
            int size3 = arrayList4.size() - i4;
            wh9 wh9Var = x9fVar3.a;
            String str = x9fVar3.b;
            f8f f8fVar2 = x9fVar3.c;
            str.getClass();
            arrayList5.add(new x9f(wh9Var, str, f8fVar2, size3));
            i4 = i6;
        }
        aafVar2.v = arrayList5;
        aafVar2.w = z;
        aafVar2.x = z2;
        aafVar2.A = 1;
        Object objB = this.e.b(skg.k0, aafVar2);
        if (objB != jc3Var) {
            arrayList = arrayList5;
            obj = objB;
            z3 = z;
            z4 = true;
            z5 = z2;
        }
        return jc3Var;
        if (obj != null) {
            z4 = false;
        }
        gu3 gu3Var = gu3.a;
        baf bafVar = new baf(z4, this, arrayList, z3, z5, gu3.A(), null);
        aafVar2.v = arrayList;
        aafVar2.w = z3;
        aafVar2.x = z5;
        aafVar2.A = 2;
        if (this.f.a(aafVar2, bafVar) != jc3Var) {
            arrayList2 = arrayList;
            arrayList2.size();
            return woi.a;
        }
        return jc3Var;
    }
}
