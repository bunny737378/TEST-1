package defpackage;

import com.cinopsys.movieshows.core.database.db.CinopsysDatabase;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j4e {
    public static final a4e e = new a4e();
    public final zsg a;
    public final Map b;
    public final v4a c;
    public final LinkedHashSet d;

    public j4e(zsg zsgVar, Map map) {
        zsgVar.getClass();
        map.getClass();
        this.a = zsgVar;
        this.b = map;
        this.c = new v4a();
        this.d = new LinkedHashSet();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:50:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Serializable a(wv0 wv0Var, la3 la3Var) {
        b4e b4eVar;
        Set set;
        long jLongValue;
        long jA;
        Set set2;
        Set set3;
        LinkedHashSet linkedHashSet;
        String str;
        if (la3Var instanceof b4e) {
            b4eVar = (b4e) la3Var;
            int i = b4eVar.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                b4eVar.z = i - Integer.MIN_VALUE;
            } else {
                b4eVar = new b4e(this, la3Var);
            }
        } else {
            b4eVar = new b4e(this, la3Var);
        }
        b4e b4eVar2 = b4eVar;
        Object objV = b4eVar2.x;
        int i2 = b4eVar2.z;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            b4eVar2.v = wv0Var;
            b4eVar2.z = 1;
            if (e(wv0Var, b4eVar2) != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    set2 = b4eVar2.w;
                    d26.N(objV);
                    HashSet hashSetW1 = ql2.w1((Iterable) objV);
                    hashSetW1.addAll(set2);
                    return hashSetW1;
                }
                set3 = b4eVar2.w;
                d26.N(objV);
                linkedHashSet = new LinkedHashSet();
                for (Object obj : set3) {
                    str = (String) obj;
                    str.getClass();
                    if (edg.E0(str, "WETRAKR_UNPARK_EPOCH:", false)) {
                        linkedHashSet.add(obj);
                    }
                }
                return linkedHashSet;
            }
            wv0Var = b4eVar2.v;
            d26.N(objV);
            k3b k3bVar = (k3b) objV;
            set = (Set) k3bVar.q;
            jLongValue = ((Number) k3bVar.t).longValue();
            if (jLongValue != 0 && set.isEmpty()) {
                return tp4.q;
            }
            gu3 gu3Var = gu3.a;
            jA = gu3.A();
            if (jA - jLongValue >= 86400000) {
                b4eVar2.v = null;
                b4eVar2.w = set;
                b4eVar2.z = 3;
                if (b(wv0Var, jA, true, b4eVar2) != jc3Var) {
                    set3 = set;
                    linkedHashSet = new LinkedHashSet();
                    while (r13.hasNext()) {
                        str = (String) obj;
                        str.getClass();
                        if (edg.E0(str, "WETRAKR_UNPARK_EPOCH:", false)) {
                            linkedHashSet.add(obj);
                        }
                    }
                    return linkedHashSet;
                }
            } else {
                l4e l4eVarC = c(wv0Var);
                b4eVar2.v = null;
                b4eVar2.w = set;
                b4eVar2.z = 4;
                objV = leg.M0(b4eVar2, new fv9(ja3Var, (byte) 26), l4eVarC.a, true, false);
                if (objV != jc3Var) {
                    set2 = set;
                    HashSet hashSetW2 = ql2.w1((Iterable) objV);
                    hashSetW2.addAll(set2);
                    return hashSetW2;
                }
            }
            return jc3Var;
        }
        wv0Var = b4eVar2.v;
        d26.N(objV);
        b4eVar2.v = wv0Var;
        b4eVar2.z = 2;
        zsg zsgVar = this.a;
        objV = bf3.v(new jog(zsgVar.a.b(), zsgVar, wv0Var, (byte) 4), b4eVar2);
        if (objV != jc3Var) {
            k3b k3bVar2 = (k3b) objV;
            set = (Set) k3bVar2.q;
            jLongValue = ((Number) k3bVar2.t).longValue();
            if (jLongValue != 0) {
            }
            gu3 gu3Var2 = gu3.a;
            jA = gu3.A();
            if (jA - jLongValue >= 86400000) {
                b4eVar2.v = null;
                b4eVar2.w = set;
                b4eVar2.z = 3;
                if (b(wv0Var, jA, true, b4eVar2) != jc3Var) {
                    set3 = set;
                    linkedHashSet = new LinkedHashSet();
                    while (r13.hasNext()) {
                        str = (String) obj;
                        str.getClass();
                        if (edg.E0(str, "WETRAKR_UNPARK_EPOCH:", false)) {
                            linkedHashSet.add(obj);
                        }
                    }
                    return linkedHashSet;
                }
            } else {
                l4e l4eVarC2 = c(wv0Var);
                b4eVar2.v = null;
                b4eVar2.w = set;
                b4eVar2.z = 4;
                objV = leg.M0(b4eVar2, new fv9(ja3Var, (byte) 26), l4eVarC2.a, true, false);
                if (objV != jc3Var) {
                    set2 = set;
                    HashSet hashSetW3 = ql2.w1((Iterable) objV);
                    hashSetW3.addAll(set2);
                    return hashSetW3;
                }
            }
        }
        return jc3Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(wv0 wv0Var, long j, boolean z, la3 la3Var) {
        c4e c4eVar;
        wv0 wv0Var2;
        boolean z2;
        q21 q21Var;
        if (la3Var instanceof c4e) {
            c4eVar = (c4e) la3Var;
            int i = c4eVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4eVar.A = i - Integer.MIN_VALUE;
            } else {
                c4eVar = new c4e(this, la3Var);
            }
        } else {
            c4eVar = new c4e(this, la3Var);
        }
        c4e c4eVar2 = c4eVar;
        Object obj = c4eVar2.y;
        int i2 = c4eVar2.A;
        Object obj2 = woi.a;
        ja3 ja3Var = null;
        Object obj3 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            c4eVar2.v = wv0Var;
            c4eVar2.w = j;
            c4eVar2.x = z;
            c4eVar2.A = 1;
            if (e(wv0Var, c4eVar2) != obj3) {
            }
            return obj3;
        }
        if (i2 == 1) {
            z = c4eVar2.x;
            j = c4eVar2.w;
            wv0Var = c4eVar2.v;
            d26.N(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = c4eVar2.x;
            j = c4eVar2.w;
            wv0Var2 = c4eVar2.v;
            d26.N(obj);
        }
        q21Var = new q21((byte) 9, z2);
        c4eVar2.v = null;
        c4eVar2.w = j;
        c4eVar2.x = z2;
        c4eVar2.A = 3;
        if (this.a.i(wv0Var2, j, q21Var, c4eVar2) != obj3) {
            return obj3;
        }
        return obj2;
        l4e l4eVarC = c(wv0Var);
        c4eVar2.v = wv0Var;
        c4eVar2.w = j;
        c4eVar2.x = z;
        c4eVar2.A = 2;
        Object objM0 = leg.M0(c4eVar2, new fv9(ja3Var, (byte) 25), l4eVarC.a, false, true);
        if (objM0 != obj3) {
            objM0 = obj2;
        }
        if (objM0 != obj3) {
            boolean z3 = z;
            wv0Var2 = wv0Var;
            z2 = z3;
            q21Var = new q21((byte) 9, z2);
            c4eVar2.v = null;
            c4eVar2.w = j;
            c4eVar2.x = z2;
            c4eVar2.A = 3;
            if (this.a.i(wv0Var2, j, q21Var, c4eVar2) != obj3) {
                return obj2;
            }
        }
        return obj3;
    }

    public final l4e c(wv0 wv0Var) {
        return ((CinopsysDatabase) jk8.R(wv0Var, this.b)).J();
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00c0, code lost:
    
        if (b(r1, r2, true, r5) != r10) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.wv0 r17, java.lang.String r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j4e.d(wv0, java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x010e A[Catch: all -> 0x018e, LOOP:0: B:50:0x0108->B:52:0x010e, LOOP_END, TryCatch #5 {all -> 0x018e, blocks: (B:44:0x00d2, B:46:0x00e5, B:49:0x00f1, B:50:0x0108, B:52:0x010e, B:53:0x011e, B:54:0x0129, B:56:0x012f, B:58:0x0141, B:61:0x0153, B:63:0x0159), top: B:100:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x012f A[Catch: all -> 0x018e, TryCatch #5 {all -> 0x018e, blocks: (B:44:0x00d2, B:46:0x00e5, B:49:0x00f1, B:50:0x0108, B:52:0x010e, B:53:0x011e, B:54:0x0129, B:56:0x012f, B:58:0x0141, B:61:0x0153, B:63:0x0159), top: B:100:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0141 A[Catch: all -> 0x018e, TryCatch #5 {all -> 0x018e, blocks: (B:44:0x00d2, B:46:0x00e5, B:49:0x00f1, B:50:0x0108, B:52:0x010e, B:53:0x011e, B:54:0x0129, B:56:0x012f, B:58:0x0141, B:61:0x0153, B:63:0x0159), top: B:100:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x0150  */
    /* JADX WARN: Code duplicated, block: B:61:0x0153 A[Catch: all -> 0x018e, TryCatch #5 {all -> 0x018e, blocks: (B:44:0x00d2, B:46:0x00e5, B:49:0x00f1, B:50:0x0108, B:52:0x010e, B:53:0x011e, B:54:0x0129, B:56:0x012f, B:58:0x0141, B:61:0x0153, B:63:0x0159), top: B:100:0x00d2 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0188  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v4, types: [t4a] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    public final Object e(wv0 wv0Var, ja3 ja3Var) throws Throwable {
        e4e e4eVar;
        Object obj;
        ?? r2;
        wv0 wv0Var2;
        v4a v4aVar;
        wv0 wv0Var3;
        jc3 jc3Var;
        v4a v4aVar2;
        Object objV;
        v4a v4aVar3;
        Set set;
        Set<String> set2;
        long jA;
        ArrayList arrayList;
        int i;
        Iterator it;
        ArrayList arrayList2;
        ArrayList arrayListF1;
        l4e l4eVarC;
        Long lI0;
        m4e m4eVar;
        v4a v4aVar4;
        v4a v4aVar5;
        v4a v4aVar6;
        wfb wfbVar;
        wv0 wv0Var4;
        v4a v4aVar7;
        a4e a4eVar = e;
        if (ja3Var instanceof e4e) {
            e4eVar = (e4e) ja3Var;
            int i2 = e4eVar.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e4eVar.A = i2 - Integer.MIN_VALUE;
            } else {
                e4eVar = new e4e(this, ja3Var);
            }
        } else {
            e4eVar = new e4e(this, ja3Var);
        }
        e4e e4eVar2 = e4eVar;
        Object obj2 = e4eVar2.y;
        int i3 = e4eVar2.A;
        zsg zsgVar = this.a;
        LinkedHashSet linkedHashSet = this.d;
        jc3 jc3Var2 = jc3.q;
        try {
            if (i3 != 0) {
                if (i3 == 1) {
                    v4a v4aVar8 = e4eVar2.w;
                    wv0 wv0Var5 = e4eVar2.v;
                    d26.N(obj2);
                    wv0Var2 = wv0Var5;
                    v4aVar = v4aVar8;
                } else if (i3 == 2) {
                    v4a v4aVar9 = e4eVar2.w;
                    wv0 wv0Var6 = e4eVar2.v;
                    d26.N(obj2);
                    v4aVar3 = v4aVar9;
                    jc3Var = jc3Var2;
                    objV = obj2;
                    wv0Var3 = wv0Var6;
                    try {
                        k3b k3bVar = (k3b) objV;
                        set = (Set) k3bVar.q;
                        set2 = (Set) k3bVar.t;
                        if (set.isEmpty() || !set2.isEmpty()) {
                            gu3 gu3Var = gu3.a;
                            jA = gu3.A();
                            Set set3 = set;
                            i = 10;
                            arrayList = new ArrayList(rl2.t0(set3, 10));
                            it = set3.iterator();
                            while (it.hasNext()) {
                                arrayList.add(new m4e(jA, (String) it.next(), false));
                            }
                            arrayList2 = new ArrayList();
                            for (String str : set2) {
                                lI0 = edg.I0(i, xcg.t1(str, '|'));
                                if (lI0 != null) {
                                    m4eVar = new m4e(lI0.longValue(), xcg.q1('|', str, str), true);
                                } else {
                                    m4eVar = null;
                                }
                                if (m4eVar != null) {
                                    arrayList2.add(m4eVar);
                                }
                                i = 10;
                            }
                            arrayListF1 = ql2.f1(arrayList, arrayList2);
                            l4eVarC = c(wv0Var3);
                            e4eVar2.v = wv0Var3;
                            e4eVar2.w = v4aVar3;
                            e4eVar2.x = jA;
                            e4eVar2.A = 3;
                            v4aVar5 = v4aVar3;
                            if (l4eVarC.a(arrayListF1, e4eVar2) == jc3Var) {
                                return jc3Var;
                            }
                            v4aVar6 = v4aVar5;
                            wfbVar = new wfb();
                            e4eVar2.v = wv0Var3;
                            e4eVar2.w = v4aVar6;
                            e4eVar2.x = jA;
                            e4eVar2.A = 4;
                            if (zsgVar.o(wv0Var3, wfbVar, e4eVar2) == jc3Var) {
                                return jc3Var;
                            }
                            wv0Var4 = wv0Var3;
                            v4aVar7 = v4aVar6;
                        } else {
                            v4aVar4 = v4aVar3;
                        }
                        linkedHashSet.add(wv0Var3);
                        v4aVar = v4aVar4;
                        woi woiVar = woi.a;
                        v4aVar.g(null);
                        return woiVar;
                    } catch (Throwable th) {
                        th = th;
                        v4aVar = v4aVar3;
                    }
                } else if (i3 == 3) {
                    long j = e4eVar2.x;
                    v4a v4aVar10 = e4eVar2.w;
                    wv0 wv0Var7 = e4eVar2.v;
                    try {
                        d26.N(obj2);
                        linkedHashSet = linkedHashSet;
                        jA = j;
                        wv0Var3 = wv0Var7;
                        jc3Var = jc3Var2;
                        v4aVar5 = v4aVar10;
                        v4aVar6 = v4aVar5;
                        wfbVar = new wfb();
                        e4eVar2.v = wv0Var3;
                        e4eVar2.w = v4aVar6;
                        e4eVar2.x = jA;
                        e4eVar2.A = 4;
                        if (zsgVar.o(wv0Var3, wfbVar, e4eVar2) == jc3Var) {
                            return jc3Var;
                        }
                        wv0Var4 = wv0Var3;
                        v4aVar7 = v4aVar6;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = null;
                        r2 = v4aVar10;
                    }
                } else {
                    if (i3 != 4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    v4a v4aVar11 = e4eVar2.w;
                    wv0Var4 = e4eVar2.v;
                    d26.N(obj2);
                    linkedHashSet = linkedHashSet;
                    v4aVar7 = v4aVar11;
                }
                wv0Var3 = wv0Var4;
                v4aVar4 = v4aVar7;
                linkedHashSet.add(wv0Var3);
                v4aVar = v4aVar4;
                woi woiVar2 = woi.a;
                v4aVar.g(null);
                return woiVar2;
            }
            d26.N(obj2);
            wv0Var2 = wv0Var;
            e4eVar2.v = wv0Var2;
            v4a v4aVar12 = this.c;
            e4eVar2.w = v4aVar12;
            e4eVar2.A = 1;
            Object objC = v4aVar12.c(e4eVar2);
            v4aVar = v4aVar12;
            if (objC == jc3Var2) {
                return jc3Var2;
            }
            v4aVar = v4aVar;
            if (linkedHashSet.contains(wv0Var2)) {
                woi woiVar3 = woi.a;
                v4aVar.g(null);
                return woiVar3;
            }
            try {
                v4a v4aVar13 = v4aVar;
                wv0Var3 = wv0Var2;
                jc3Var = jc3Var2;
                try {
                    b0 b0Var = new b0(1, a4eVar, a4e.class, "isUnparkEpoch", "isUnparkEpoch(Ljava/lang/String;)Z", 0, (byte) 13);
                    e4eVar2.v = wv0Var3;
                    e4eVar2.w = v4aVar13;
                    e4eVar2.A = 2;
                    v4a v4aVar14 = v4aVar13;
                    try {
                        objV = bf3.v(new g83(zsgVar.a.b(), zsgVar, wv0Var3, b0Var, (byte) 1), e4eVar2);
                        if (objV == jc3Var) {
                            return jc3Var;
                        }
                        v4aVar3 = v4aVar14;
                        k3b k3bVar2 = (k3b) objV;
                        set = (Set) k3bVar2.q;
                        set2 = (Set) k3bVar2.t;
                        if (set.isEmpty()) {
                        }
                        gu3 gu3Var2 = gu3.a;
                        jA = gu3.A();
                        Set set4 = set;
                        i = 10;
                        arrayList = new ArrayList(rl2.t0(set4, 10));
                        it = set4.iterator();
                        while (it.hasNext()) {
                            arrayList.add(new m4e(jA, (String) it.next(), false));
                        }
                        arrayList2 = new ArrayList();
                        while (r2.hasNext()) {
                            lI0 = edg.I0(i, xcg.t1(str, '|'));
                            if (lI0 != null) {
                                m4eVar = new m4e(lI0.longValue(), xcg.q1('|', str, str), true);
                            } else {
                                m4eVar = null;
                            }
                            if (m4eVar != null) {
                                arrayList2.add(m4eVar);
                            }
                            i = 10;
                        }
                        arrayListF1 = ql2.f1(arrayList, arrayList2);
                        l4eVarC = c(wv0Var3);
                        e4eVar2.v = wv0Var3;
                        e4eVar2.w = v4aVar3;
                        e4eVar2.x = jA;
                        e4eVar2.A = 3;
                        v4aVar5 = v4aVar3;
                        if (l4eVarC.a(arrayListF1, e4eVar2) == jc3Var) {
                            return jc3Var;
                        }
                        v4aVar6 = v4aVar5;
                        wfbVar = new wfb();
                        e4eVar2.v = wv0Var3;
                        e4eVar2.w = v4aVar6;
                        e4eVar2.x = jA;
                        e4eVar2.A = 4;
                        if (zsgVar.o(wv0Var3, wfbVar, e4eVar2) == jc3Var) {
                            return jc3Var;
                        }
                        wv0Var4 = wv0Var3;
                        v4aVar7 = v4aVar6;
                        wv0Var3 = wv0Var4;
                        v4aVar4 = v4aVar7;
                        linkedHashSet.add(wv0Var3);
                        v4aVar = v4aVar4;
                        woi woiVar4 = woi.a;
                        v4aVar.g(null);
                        return woiVar4;
                    } catch (Throwable th3) {
                        th = th3;
                        v4aVar2 = v4aVar14;
                        v4aVar = v4aVar2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    v4aVar2 = v4aVar13;
                }
            } catch (Throwable th5) {
                th = th5;
            }
            th = th5;
            obj = null;
            r2 = v4aVar;
        } catch (Throwable th6) {
            th = th6;
            obj = null;
            r2 = i3;
        }
        r2.g(obj);
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00d7 A[LOOP:0: B:36:0x00d1->B:38:0x00d7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public final Object f(wv0 wv0Var, List list, la3 la3Var) {
        f4e f4eVar;
        wv0 wv0Var2;
        List list2;
        List list3;
        long j;
        l4e l4eVarC;
        ArrayList arrayList;
        Iterator it;
        if (la3Var instanceof f4e) {
            f4eVar = (f4e) la3Var;
            int i = f4eVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                f4eVar.B = i - Integer.MIN_VALUE;
            } else {
                f4eVar = new f4e(this, la3Var);
            }
        } else {
            f4eVar = new f4e(this, la3Var);
        }
        f4e f4eVar2 = f4eVar;
        Object obj = f4eVar2.z;
        int i2 = f4eVar2.B;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            if (!list.isEmpty()) {
                f4eVar2.v = wv0Var;
                f4eVar2.w = list;
                f4eVar2.B = 1;
                if (e(wv0Var, f4eVar2) != obj2) {
                    wv0Var2 = wv0Var;
                    list2 = list;
                }
                return obj2;
            }
            return woiVar;
        }
        if (i2 == 1) {
            list2 = f4eVar2.w;
            wv0 wv0Var3 = f4eVar2.v;
            d26.N(obj);
            wv0Var2 = wv0Var3;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = f4eVar2.y;
            list3 = f4eVar2.x;
            wv0Var2 = f4eVar2.v;
            d26.N(obj);
        }
        l4eVarC = c(wv0Var2);
        arrayList = new ArrayList(rl2.t0(list3, 10));
        it = list3.iterator();
        while (it.hasNext()) {
            arrayList.add(new m4e(j, (String) it.next(), false));
        }
        f4eVar2.v = null;
        f4eVar2.w = null;
        f4eVar2.x = null;
        f4eVar2.y = j;
        f4eVar2.B = 3;
        if (l4eVarC.a(arrayList, f4eVar2) != obj2) {
            return obj2;
        }
        return woiVar;
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        Set setD1 = ql2.D1(list2);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : setD1) {
            String str = (String) obj3;
            str.getClass();
            if (edg.E0(str, "WETRAKR_UNPARK_EPOCH:", false)) {
                arrayList2.add(obj3);
            } else {
                arrayList3.add(obj3);
            }
        }
        Set setD2 = ql2.D1(arrayList2);
        f4eVar2.v = wv0Var2;
        f4eVar2.w = null;
        f4eVar2.x = arrayList3;
        f4eVar2.y = jA;
        f4eVar2.B = 2;
        if (this.a.a(wv0Var2, setD2, jA, f4eVar2) != obj2) {
            list3 = arrayList3;
            j = jA;
            l4eVarC = c(wv0Var2);
            arrayList = new ArrayList(rl2.t0(list3, 10));
            it = list3.iterator();
            while (it.hasNext()) {
                arrayList.add(new m4e(j, (String) it.next(), false));
            }
            f4eVar2.v = null;
            f4eVar2.w = null;
            f4eVar2.x = null;
            f4eVar2.y = j;
            f4eVar2.B = 3;
            if (l4eVarC.a(arrayList, f4eVar2) != obj2) {
                return woiVar;
            }
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00ab A[LOOP:0: B:29:0x00a5->B:31:0x00ab, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(wv0 wv0Var, AbstractList abstractList, ja3 ja3Var) {
        g4e g4eVar;
        wv0 wv0Var2;
        AbstractList abstractList2;
        long j;
        l4e l4eVarC;
        ArrayList arrayList;
        Iterator it;
        if (ja3Var instanceof g4e) {
            g4eVar = (g4e) ja3Var;
            int i = g4eVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                g4eVar.A = i - Integer.MIN_VALUE;
            } else {
                g4eVar = new g4e(this, ja3Var);
            }
        } else {
            g4eVar = new g4e(this, ja3Var);
        }
        Object obj = g4eVar.y;
        int i2 = g4eVar.A;
        ja3 ja3Var2 = null;
        Object obj2 = woi.a;
        Object obj3 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            if (!abstractList.isEmpty()) {
                g4eVar.v = wv0Var;
                g4eVar.w = abstractList;
                g4eVar.A = 1;
                if (e(wv0Var, g4eVar) != obj3) {
                }
                return obj3;
            }
            return obj2;
        }
        if (i2 == 1) {
            abstractList = g4eVar.w;
            wv0Var = g4eVar.v;
            d26.N(obj);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(obj);
                    return obj2;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = g4eVar.x;
            abstractList2 = g4eVar.w;
            wv0Var2 = g4eVar.v;
            d26.N(obj);
        }
        l4eVarC = c(wv0Var2);
        Set setD1 = ql2.D1(abstractList2);
        arrayList = new ArrayList(rl2.t0(setD1, 10));
        it = setD1.iterator();
        while (it.hasNext()) {
            arrayList.add(new m4e(j, (String) it.next(), true));
        }
        g4eVar.v = null;
        g4eVar.w = null;
        g4eVar.x = j;
        g4eVar.A = 3;
        if (l4eVarC.a(arrayList, g4eVar) != obj3) {
            return obj3;
        }
        return obj2;
        gu3 gu3Var = gu3.a;
        long jA = gu3.A();
        l4e l4eVarC2 = c(wv0Var);
        g4eVar.v = wv0Var;
        g4eVar.w = abstractList;
        g4eVar.x = jA;
        g4eVar.A = 2;
        Object objM0 = leg.M0(g4eVar, new w41(jA - 2592000000L, ja3Var2, (byte) 15), l4eVarC2.a, false, true);
        if (objM0 != obj3) {
            objM0 = obj2;
        }
        if (objM0 != obj3) {
            wv0Var2 = wv0Var;
            abstractList2 = abstractList;
            j = jA;
            l4eVarC = c(wv0Var2);
            Set setD2 = ql2.D1(abstractList2);
            arrayList = new ArrayList(rl2.t0(setD2, 10));
            it = setD2.iterator();
            while (it.hasNext()) {
                arrayList.add(new m4e(j, (String) it.next(), true));
            }
            g4eVar.v = null;
            g4eVar.w = null;
            g4eVar.x = j;
            g4eVar.A = 3;
            if (l4eVarC.a(arrayList, g4eVar) != obj3) {
                return obj2;
            }
        }
        return obj3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0064, code lost:
    
        if (r10 == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable h(defpackage.wv0 r9, defpackage.la3 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.h4e
            if (r0 == 0) goto L13
            r0 = r10
            h4e r0 = (defpackage.h4e) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            h4e r0 = new h4e
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r10)
            goto L67
        L2b:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r2
        L31:
            wv0 r9 = r0.v
            defpackage.d26.N(r10)
            goto L44
        L37:
            defpackage.d26.N(r10)
            r0.v = r9
            r0.y = r4
            java.lang.Object r10 = r8.e(r9, r0)
            if (r10 == r5) goto L66
        L44:
            l4e r8 = r8.c(r9)
            gu3 r9 = defpackage.gu3.a
            long r9 = defpackage.gu3.A()
            r6 = 2592000000(0x9a7ec800, double:1.280618154E-314)
            long r9 = r9 - r6
            r0.v = r2
            r0.y = r3
            tgd r8 = r8.a
            k4e r1 = new k4e
            r1.<init>(r9, r2)
            r9 = 0
            java.lang.Object r10 = defpackage.leg.M0(r0, r1, r8, r4, r9)
            if (r10 != r5) goto L67
        L66:
            return r5
        L67:
            java.lang.Iterable r10 = (java.lang.Iterable) r10
            java.util.HashSet r8 = defpackage.ql2.w1(r10)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j4e.h(wv0, la3):java.io.Serializable");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        if (r8 == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.Serializable i(defpackage.wv0 r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.i4e
            if (r0 == 0) goto L13
            r0 = r8
            i4e r0 = (defpackage.i4e) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            i4e r0 = new i4e
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r8)
            goto L5d
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            wv0 r7 = r0.v
            defpackage.d26.N(r8)
            goto L44
        L37:
            defpackage.d26.N(r8)
            r0.v = r7
            r0.y = r4
            java.lang.Object r8 = r6.e(r7, r0)
            if (r8 == r5) goto L5c
        L44:
            r0.v = r2
            r0.y = r3
            zsg r6 = r6.a
            eo3 r8 = r6.a
            rg5 r8 = r8.b()
            jog r1 = new jog
            r2 = 4
            r1.<init>(r8, r6, r7, r2)
            java.lang.Object r8 = defpackage.bf3.v(r1, r0)
            if (r8 != r5) goto L5d
        L5c:
            return r5
        L5d:
            k3b r8 = (defpackage.k3b) r8
            java.lang.Object r6 = r8.q
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.LinkedHashSet r7 = new java.util.LinkedHashSet
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L6c:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L89
            java.lang.Object r8 = r6.next()
            r0 = r8
            java.lang.String r0 = (java.lang.String) r0
            r0.getClass()
            java.lang.String r1 = "WETRAKR_UNPARK_EPOCH:"
            r2 = 0
            boolean r0 = defpackage.edg.E0(r0, r1, r2)
            if (r0 == 0) goto L6c
            r7.add(r8)
            goto L6c
        L89:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j4e.i(wv0, la3):java.io.Serializable");
    }
}
