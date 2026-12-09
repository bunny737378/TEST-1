package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class w7 {
    public static final Set o = ql2.D1(u8.x);
    public static final o7 p = new o7(mp4.q, tp4.q);
    public final t8 a;
    public final da3 b;
    public final mpi c;
    public final ce5 d;
    public final csb e;
    public final ef8 f;
    public final n5g g;
    public final oyc h;
    public final v4a i;
    public final AtomicReference j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public final AtomicReference m;
    public final AtomicReference n;

    public w7(t8 t8Var, l0f l0fVar, da3 da3Var, mpi mpiVar, ce5 ce5Var, csb csbVar) {
        t8Var.getClass();
        l0fVar.getClass();
        da3Var.getClass();
        mpiVar.getClass();
        ce5Var.getClass();
        csbVar.getClass();
        this.a = t8Var;
        this.b = da3Var;
        this.c = mpiVar;
        this.d = ce5Var;
        this.e = csbVar;
        this.f = new ef8("AchievementEngine");
        ja3 ja3Var = null;
        n5g n5gVarA = o5g.a(null);
        this.g = n5gVarA;
        this.h = rn3.s(n5gVarA);
        this.i = new v4a();
        this.j = new AtomicReference(p);
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        this.m = new AtomicReference(new n7(0, np4.q));
        this.n = new AtomicReference(null);
        i53.A(da3Var, null, null, new k6((Object) this, ja3Var, (byte) 1), 3);
        i53.A(da3Var, null, null, new a0((byte) 2, ja3Var, (Object) l0fVar, (Object) this), 3);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0099  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Serializable a(s6 s6Var, la3 la3Var) {
        q7 q7Var;
        List list;
        Map map;
        int i;
        int iIntValue;
        ArrayList arrayList;
        int i2;
        pq7 pq7Var;
        Integer num;
        if (la3Var instanceof q7) {
            q7Var = (q7) la3Var;
            int i3 = q7Var.y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                q7Var.y = i3 - Integer.MIN_VALUE;
            } else {
                q7Var = new q7(this, la3Var);
            }
        } else {
            q7Var = new q7(this, la3Var);
        }
        Object objI = q7Var.w;
        int i4 = q7Var.y;
        if (i4 == 0) {
            d26.N(objI);
            n7 n7Var = (n7) this.m.get();
            list = (List) n7Var.b.get(s6Var);
            if (list == null) {
                int i5 = n7Var.a;
                q7Var.v = s6Var;
                q7Var.y = 1;
                objI = i(s6Var, i5, q7Var);
                jc3 jc3Var = jc3.q;
                if (objI == jc3Var) {
                    return jc3Var;
                }
            }
            map = (Map) this.g.getValue();
            i = 0;
            if (map != null || (num = (Integer) map.get(s6Var)) == null) {
                iIntValue = 0;
            } else {
                iIntValue = num.intValue();
            }
            arrayList = new ArrayList(rl2.t0(list, 10));
            for (Object obj : list) {
                i2 = i + 1;
                if (i >= 0) {
                    bn1.b0();
                    throw null;
                }
                pq7Var = (pq7) obj;
                if (iIntValue < ((Number) s6Var.q.get(i)).intValue()) {
                    pq7Var = new pq7(null, null);
                }
                arrayList.add(pq7Var);
                i = i2;
            }
            return arrayList;
        }
        if (i4 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        s6Var = q7Var.v;
        d26.N(objI);
        list = (List) objI;
        if (list == null) {
            List list2 = s6Var.q;
            ArrayList arrayList2 = new ArrayList(rl2.t0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                ((Number) it.next()).intValue();
                arrayList2.add(new pq7(null, null));
            }
            return arrayList2;
        }
        map = (Map) this.g.getValue();
        i = 0;
        if (map != null) {
            iIntValue = 0;
        } else {
            iIntValue = 0;
        }
        arrayList = new ArrayList(rl2.t0(list, 10));
        while (r1.hasNext()) {
            i2 = i + 1;
            if (i >= 0) {
                bn1.b0();
                throw null;
            }
            pq7Var = (pq7) obj;
            if (iIntValue < ((Number) s6Var.q.get(i)).intValue()) {
                pq7Var = new pq7(null, null);
            }
            arrayList.add(pq7Var);
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01bf A[DONT_INVERT, PHI: r3 r5 r9 r13 r17 r19
      0x01bf: PHI (r3v16 java.util.Map) = (r3v11 java.util.Map), (r3v17 java.util.Map) binds: [B:95:0x01a5, B:99:0x01bd] A[DONT_GENERATE, DONT_INLINE]
      0x01bf: PHI (r5v10 o1d) = (r5v7 o1d), (r5v11 o1d) binds: [B:95:0x01a5, B:99:0x01bd] A[DONT_GENERATE, DONT_INLINE]
      0x01bf: PHI (r9v13 dd3) = (r9v12 dd3), (r9v14 dd3) binds: [B:95:0x01a5, B:99:0x01bd] A[DONT_GENERATE, DONT_INLINE]
      0x01bf: PHI (r13v25 o7) = (r13v22 o7), (r13v26 o7) binds: [B:95:0x01a5, B:99:0x01bd] A[DONT_GENERATE, DONT_INLINE]
      0x01bf: PHI (r17v4 woi) = (r17v3 woi), (r17v5 woi) binds: [B:95:0x01a5, B:99:0x01bd] A[DONT_GENERATE, DONT_INLINE]
      0x01bf: PHI (r19v11 mpi) = (r19v8 mpi), (r19v12 mpi) binds: [B:95:0x01a5, B:99:0x01bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:101:0x01c1 A[Catch: all -> 0x01e9, TryCatch #7 {all -> 0x01e9, blocks: (B:101:0x01c1, B:103:0x01c9, B:82:0x016e, B:88:0x018c, B:96:0x01a7), top: B:167:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:167:0x016e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0171  */
    /* JADX WARN: Code duplicated, block: B:87:0x018a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x018c A[Catch: CancellationException -> 0x018f, all -> 0x01e9, Exception -> 0x0204, TRY_ENTER, TRY_LEAVE, TryCatch #7 {all -> 0x01e9, blocks: (B:101:0x01c1, B:103:0x01c9, B:82:0x016e, B:88:0x018c, B:96:0x01a7), top: B:167:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0195  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a7 A[Catch: all -> 0x01e9, TRY_ENTER, TryCatch #7 {all -> 0x01e9, blocks: (B:101:0x01c1, B:103:0x01c9, B:82:0x016e, B:88:0x018c, B:96:0x01a7), top: B:167:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:98:0x01bb  */
    public final Object b(o7 o7Var, la3 la3Var) throws Throwable {
        r7 r7Var;
        o1d o1dVar;
        mpi mpiVar;
        m9 m9Var;
        o7 o7Var2;
        o1d o1dVar2;
        dd3 dd3Var;
        woi woiVar;
        mpi mpiVar2;
        mpi mpiVar3;
        mpi mpiVar4;
        Map map;
        Set set;
        Map map2;
        dd3 dd3Var2;
        dd3 dd3Var3;
        Map map3;
        List list;
        dd3 dd3Var4;
        o7 o7Var3;
        m9 m9Var2;
        AtomicReference atomicReference = this.m;
        if (la3Var instanceof r7) {
            r7Var = (r7) la3Var;
            int i = r7Var.C;
            if ((i & Integer.MIN_VALUE) != 0) {
                r7Var.C = i - Integer.MIN_VALUE;
            } else {
                r7Var = new r7(this, la3Var);
            }
        } else {
            r7Var = new r7(this, la3Var);
        }
        Object objD = r7Var.A;
        int i2 = r7Var.C;
        Set set2 = o;
        n5g n5gVar = this.g;
        woi woiVar2 = woi.a;
        AtomicReference atomicReference2 = this.n;
        mpi mpiVar5 = this.c;
        int i3 = 1;
        Object obj = jc3.q;
        if (i2 != 0) {
            try {
                if (i2 == 1) {
                    set = r7Var.y;
                    map = r7Var.x;
                    o1dVar = r7Var.w;
                    o7Var2 = r7Var.v;
                    try {
                        d26.N(objD);
                        woiVar = woiVar2;
                        mpiVar2 = mpiVar5;
                        try {
                            try {
                                try {
                                    dd3 dd3Var5 = (dd3) objD;
                                    if (map == null) {
                                        try {
                                            try {
                                                map2 = np4.q;
                                            } catch (Throwable th) {
                                                th = th;
                                                o1dVar2 = o1dVar;
                                                mpiVar = mpiVar2;
                                                m9Var = null;
                                                mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                                                throw th;
                                            }
                                        } catch (CancellationException e) {
                                            e = e;
                                            o1dVar2 = o1dVar;
                                            mpiVar4 = mpiVar2;
                                            try {
                                                throw e;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                mpiVar = mpiVar4;
                                                m9Var = null;
                                                mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                                                throw th;
                                            }
                                        }
                                    } else {
                                        map2 = map;
                                    }
                                    o1dVar.q = jk8.W(map2, dd3Var5.a);
                                    dd3Var2 = (dd3) atomicReference2.get();
                                    map3 = (Map) o1dVar.q;
                                    list = dd3Var5.b;
                                    if (list == null) {
                                        if (dd3Var2 != null) {
                                            list = dd3Var2.b;
                                        } else {
                                            list = null;
                                        }
                                    }
                                    dd3Var3 = new dd3(list, map3);
                                    atomicReference2.set(dd3Var3);
                                    n5gVar.j(o1dVar.q);
                                    if (e77.i(set, set2)) {
                                        if (map == null) {
                                        }
                                        m9Var2 = null;
                                        mpiVar2.a(o7Var2.b.size(), m9Var2, (Map) o1dVar.q);
                                        return woiVar;
                                    }
                                    r7Var.v = o7Var2;
                                    r7Var.w = o1dVar;
                                    r7Var.x = map;
                                    r7Var.y = null;
                                    r7Var.z = dd3Var3;
                                    r7Var.C = 2;
                                    if (j(map3, r7Var) != obj) {
                                        dd3Var4 = dd3Var3;
                                        o7Var3 = o7Var2;
                                        dd3Var3 = dd3Var4;
                                        o7Var2 = o7Var3;
                                        if (map == null) {
                                        }
                                        m9Var2 = null;
                                        mpiVar2.a(o7Var2.b.size(), m9Var2, (Map) o1dVar.q);
                                        return woiVar;
                                    }
                                    return obj;
                                } catch (CancellationException e2) {
                                    e = e2;
                                    mpiVar4 = mpiVar2;
                                    o1dVar2 = o1dVar;
                                    throw e;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                mpiVar3 = mpiVar2;
                                try {
                                    leg.X0(this.f.a, null, "Could not count the achievements: " + e.getMessage(), false);
                                    mpiVar3.a(o7Var2.b.size(), null, (Map) o1dVar.q);
                                    return woiVar;
                                } catch (Throwable th3) {
                                    th = th3;
                                    mpiVar = mpiVar3;
                                    o1dVar2 = o1dVar;
                                    m9Var = null;
                                    mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                                    throw th;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            mpiVar3 = mpiVar2;
                            mpiVar = mpiVar3;
                            o1dVar2 = o1dVar;
                            m9Var = null;
                            mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                            throw th;
                        }
                    } catch (CancellationException e4) {
                        e = e4;
                        o1dVar2 = o1dVar;
                        mpiVar4 = mpiVar5;
                        throw e;
                    } catch (Exception e5) {
                        e = e5;
                        woiVar = woiVar2;
                        mpiVar3 = mpiVar5;
                        leg.X0(this.f.a, null, "Could not count the achievements: " + e.getMessage(), false);
                        mpiVar3.a(o7Var2.b.size(), null, (Map) o1dVar.q);
                        return woiVar;
                    } catch (Throwable th5) {
                        th = th5;
                        o1dVar2 = o1dVar;
                        mpiVar = mpiVar5;
                        m9Var = null;
                        mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                        throw th;
                    }
                }
                if (i2 == 2) {
                    dd3Var4 = r7Var.z;
                    Set set3 = r7Var.y;
                    map = r7Var.x;
                    o1dVar = r7Var.w;
                    o7Var3 = r7Var.v;
                    try {
                        d26.N(objD);
                        woiVar = woiVar2;
                        mpiVar2 = mpiVar5;
                        dd3Var3 = dd3Var4;
                        o7Var2 = o7Var3;
                        if (map == null && !o7Var2.b.isEmpty()) {
                            List list2 = o7Var2.b;
                            r7Var.v = o7Var2;
                            r7Var.w = o1dVar;
                            r7Var.x = null;
                            r7Var.y = null;
                            r7Var.z = null;
                            r7Var.C = 3;
                            objD = d(map, dd3Var3, list2, r7Var);
                            if (objD != obj) {
                                o1dVar2 = o1dVar;
                            }
                            return obj;
                        }
                        m9Var2 = null;
                        mpiVar2.a(o7Var2.b.size(), m9Var2, (Map) o1dVar.q);
                        return woiVar;
                    } catch (Throwable th6) {
                        th = th6;
                        o1dVar2 = o1dVar;
                        o7Var2 = o7Var3;
                    }
                } else {
                    if (i2 != 3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    Set set4 = r7Var.y;
                    o1dVar2 = r7Var.w;
                    o7 o7Var4 = r7Var.v;
                    try {
                        d26.N(objD);
                        o7Var2 = o7Var4;
                        woiVar = woiVar2;
                        mpiVar2 = mpiVar5;
                    } catch (Throwable th7) {
                        th = th7;
                        o7Var2 = o7Var4;
                    }
                }
                mpiVar = mpiVar5;
                m9Var = null;
                m9Var2 = (m9) objD;
                o1dVar = o1dVar2;
                mpiVar2.a(o7Var2.b.size(), m9Var2, (Map) o1dVar.q);
                return woiVar;
            } catch (Throwable th8) {
                th = th8;
                mpiVar = mpiVar2;
                m9Var = null;
                mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                throw th;
            }
        }
        d26.N(objD);
        o1dVar = new o1d();
        try {
            if (!o7Var.a.isEmpty()) {
                try {
                    if (this.l.get()) {
                        Map map4 = (Map) n5gVar.getValue();
                        Set set5 = map4 == null ? set2 : o7Var.a;
                        if (set5.contains(u8.t)) {
                            try {
                                dd3 dd3Var6 = (dd3) atomicReference2.get();
                                if (dd3Var6 != null) {
                                    Map map5 = dd3Var6.a;
                                    map5.getClass();
                                    dd3Var = new dd3(null, map5);
                                } else {
                                    dd3Var = null;
                                }
                                atomicReference2.set(dd3Var);
                            } catch (Throwable th9) {
                                th = th9;
                                o7Var2 = o7Var;
                                o1dVar2 = o1dVar;
                                mpiVar = mpiVar5;
                                m9Var = null;
                                mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                                throw th;
                            }
                        } else {
                            i3 = 1;
                        }
                        loop0: while (true) {
                            n7 n7Var = (n7) atomicReference.get();
                            int i4 = n7Var.a + 1;
                            Map map6 = n7Var.b;
                            woiVar = woiVar2;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator it = map6.entrySet().iterator();
                            while (it.hasNext()) {
                                try {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    Iterator it2 = it;
                                    if (!set5.contains(((s6) entry.getKey()).t)) {
                                        mpiVar2 = mpiVar5;
                                        try {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                            mpiVar5 = mpiVar2;
                                        } catch (Throwable th10) {
                                            th = th10;
                                            o7Var2 = o7Var;
                                            o1dVar2 = o1dVar;
                                            mpiVar = mpiVar2;
                                            m9Var = null;
                                            mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                                            throw th;
                                        }
                                    }
                                    it = it2;
                                } catch (Throwable th11) {
                                    th = th11;
                                    mpiVar2 = mpiVar5;
                                }
                            }
                            mpiVar2 = mpiVar5;
                            try {
                                n7 n7Var2 = new n7(i4, linkedHashMap);
                                while (true) {
                                    if (atomicReference.compareAndSet(n7Var, n7Var2)) {
                                        try {
                                            break loop0;
                                        } catch (CancellationException e6) {
                                            e = e6;
                                            mpiVar4 = mpiVar2;
                                            o7Var2 = o7Var;
                                            o1dVar2 = o1dVar;
                                            throw e;
                                        } catch (Exception e7) {
                                            e = e7;
                                            mpiVar3 = mpiVar2;
                                            o7Var2 = o7Var;
                                            leg.X0(this.f.a, null, "Could not count the achievements: " + e.getMessage(), false);
                                            mpiVar3.a(o7Var2.b.size(), null, (Map) o1dVar.q);
                                            return woiVar;
                                        } catch (Throwable th12) {
                                            th = th12;
                                            mpiVar3 = mpiVar2;
                                            o7Var2 = o7Var;
                                            mpiVar = mpiVar3;
                                            o1dVar2 = o1dVar;
                                            m9Var = null;
                                            mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                                            throw th;
                                        }
                                    }
                                    mpiVar = mpiVar2;
                                    try {
                                        if (atomicReference.get() != n7Var) {
                                            mpiVar5 = mpiVar;
                                            woiVar2 = woiVar;
                                            i3 = 1;
                                        } else {
                                            mpiVar2 = mpiVar;
                                            i3 = 1;
                                        }
                                    } catch (Throwable th13) {
                                        th = th13;
                                        o7Var2 = o7Var;
                                        o1dVar2 = o1dVar;
                                        m9Var = null;
                                        mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
                                        throw th;
                                    }
                                }
                            } catch (Throwable th14) {
                                th = th14;
                                mpiVar = mpiVar2;
                            }
                        }
                        t8 t8Var = this.a;
                        r7Var.v = o7Var;
                        r7Var.w = o1dVar;
                        r7Var.x = map4;
                        r7Var.y = set5;
                        r7Var.C = i3;
                        Object objT = i53.T(t8Var.g, new q8(t8Var, set5, null), r7Var);
                        if (objT != obj) {
                            map = map4;
                            objD = objT;
                            o7Var2 = o7Var;
                            set = set5;
                            dd3 dd3Var7 = (dd3) objD;
                            if (map == null) {
                                map2 = np4.q;
                            } else {
                                map2 = map;
                            }
                            o1dVar.q = jk8.W(map2, dd3Var7.a);
                            dd3Var2 = (dd3) atomicReference2.get();
                            map3 = (Map) o1dVar.q;
                            list = dd3Var7.b;
                            if (list == null) {
                                if (dd3Var2 != null) {
                                    list = dd3Var2.b;
                                } else {
                                    list = null;
                                }
                            }
                            dd3Var3 = new dd3(list, map3);
                            atomicReference2.set(dd3Var3);
                            n5gVar.j(o1dVar.q);
                            if (e77.i(set, set2)) {
                                if (map == null) {
                                }
                                m9Var2 = null;
                                mpiVar2.a(o7Var2.b.size(), m9Var2, (Map) o1dVar.q);
                                return woiVar;
                            }
                            r7Var.v = o7Var2;
                            r7Var.w = o1dVar;
                            r7Var.x = map;
                            r7Var.y = null;
                            r7Var.z = dd3Var3;
                            r7Var.C = 2;
                            if (j(map3, r7Var) != obj) {
                                dd3Var4 = dd3Var3;
                                o7Var3 = o7Var2;
                                dd3Var3 = dd3Var4;
                                o7Var2 = o7Var3;
                                if (map == null) {
                                }
                                m9Var2 = null;
                                mpiVar2.a(o7Var2.b.size(), m9Var2, (Map) o1dVar.q);
                                return woiVar;
                            }
                        }
                        return obj;
                    }
                } catch (Throwable th15) {
                    th = th15;
                    mpiVar = mpiVar5;
                }
            }
            mpiVar5.a(o7Var.b.size(), null, (Map) o1dVar.q);
            return woiVar2;
        } catch (Throwable th16) {
            th = th16;
            mpiVar = mpiVar5;
            m9Var = null;
            o7Var2 = o7Var;
            o1dVar2 = o1dVar;
        }
        mpiVar.a(o7Var2.b.size(), m9Var, (Map) o1dVar2.q);
        throw th;
    }

    public final void c(Set set, p7 p7Var) {
        loop0: while (true) {
            AtomicReference atomicReference = this.j;
            o7 o7Var = (o7) atomicReference.get();
            LinkedHashSet linkedHashSetN0 = cce.n0(o7Var.a, set);
            List listG1 = o7Var.b;
            if (p7Var != null) {
                listG1 = ql2.g1(listG1, p7Var);
            }
            o7 o7Var2 = new o7(listG1, linkedHashSetN0);
            do {
                if (atomicReference.compareAndSet(o7Var, o7Var2)) {
                    break loop0;
                }
            } while (atomicReference.get() == o7Var);
        }
        byte b = 1;
        if (this.k.compareAndSet(false, true)) {
            i53.A(this.b, null, null, new l6(this, null, b), 3).W(new j0((Object) this, (byte) 2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:52:0x0105 -> B:53:0x010e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object d(java.util.Map r20, defpackage.dd3 r21, java.util.List r22, defpackage.la3 r23) {
        /*
            Method dump skipped, instruction units count: 781
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w7.d(java.util.Map, dd3, java.util.List, la3):java.lang.Object");
    }

    public final Object e() {
        mpi mpiVar = this.c;
        if (((Boolean) mpiVar.b.q.getValue()).booleanValue()) {
            return ql2.T0((List) mpiVar.e.get());
        }
        return null;
    }

    public final void f() {
        c(o, null);
    }

    public final void g(k9 k9Var, l9 l9Var, Set set, z8 z8Var, Object obj) {
        Object value;
        k9Var.getClass();
        p7 p7Var = (z8Var == null || obj == null || k9Var != k9.q || l9Var != l9.q) ? null : new p7(z8Var, obj);
        if (p7Var != null) {
            n5g n5gVar = this.c.f;
            do {
                value = n5gVar.getValue();
            } while (!n5gVar.i(value, Integer.valueOf(((Number) value).intValue() + 1)));
        }
        c(set, p7Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(s6 s6Var, int i, la3 la3Var) {
        u7 u7Var;
        Map mapSingletonMap;
        if (la3Var instanceof u7) {
            u7Var = (u7) la3Var;
            int i2 = u7Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u7Var.z = i2 - Integer.MIN_VALUE;
            } else {
                u7Var = new u7(this, la3Var);
            }
        } else {
            u7Var = new u7(this, la3Var);
        }
        Object objT = u7Var.x;
        int i3 = u7Var.z;
        try {
            if (i3 == 0) {
                d26.N(objT);
                t8 t8Var = this.a;
                u7Var.v = s6Var;
                u7Var.w = i;
                u7Var.z = 1;
                objT = i53.T(t8Var.g, new n8(t8Var, s6Var, null), u7Var);
                jc3 jc3Var = jc3.q;
                if (objT == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = u7Var.w;
                s6Var = u7Var.v;
                d26.N(objT);
            }
            List list = (List) objT;
            loop0: while (true) {
                AtomicReference atomicReference = this.m;
                n7 n7Var = (n7) atomicReference.get();
                int i4 = n7Var.a;
                if (i4 != i) {
                    break;
                }
                Map map = n7Var.b;
                if (map.isEmpty()) {
                    mapSingletonMap = Collections.singletonMap(s6Var, list);
                    mapSingletonMap.getClass();
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                    linkedHashMap.put(s6Var, list);
                    mapSingletonMap = linkedHashMap;
                }
                n7 n7Var2 = new n7(i4, mapSingletonMap);
                while (!atomicReference.compareAndSet(n7Var, n7Var2)) {
                    if (atomicReference.get() != n7Var) {
                    }
                }
                break loop0;
            }
            return list;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.f.a, null, cg5.n("Could not date ", s6Var.name(), ": ", e2.getMessage()), false);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(Map map, la3 la3Var) {
        v7 v7Var;
        if (la3Var instanceof v7) {
            v7Var = (v7) la3Var;
            int i = v7Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                v7Var.y = i - Integer.MIN_VALUE;
            } else {
                v7Var = new v7(this, la3Var);
            }
        } else {
            v7Var = new v7(this, la3Var);
        }
        Object objV = v7Var.w;
        int i2 = v7Var.y;
        try {
            if (i2 == 0) {
                d26.N(objV);
                xrb xrbVar = this.e.c;
                v7Var.v = map;
                v7Var.y = 1;
                objV = bf3.v(xrbVar, v7Var);
                jc3 jc3Var = jc3.q;
                if (objV == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                map = v7Var.v;
                d26.N(objV);
            }
            if (((Boolean) objV).booleanValue()) {
                ce5 ce5Var = this.d;
                String strE = rpe.E(map);
                ce5Var.getClass();
                ce5Var.b.a("badge_bands", strE);
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(this.f.a, null, bjb.p("Could not set badge_bands: ", e2.getMessage()), false);
        }
        return woi.a;
    }
}
