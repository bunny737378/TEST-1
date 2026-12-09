package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class yyf implements Set, ed7 {
    public final mzf q;
    public final /* synthetic */ byte t;

    public yyf(mzf mzfVar, byte b) {
        this.t = b;
        this.q = mzfVar;
    }

    private final boolean b(Collection collection) {
        udb udbVar;
        int i;
        syf syfVarH;
        boolean zA;
        Set setD1 = ql2.D1(collection);
        mzf mzfVar = this.q;
        boolean z = false;
        do {
            synchronized (ul8.d) {
                lzf lzfVar = (lzf) xyf.g(mzfVar.q, mzfVar);
                udbVar = lzfVar.c;
                i = lzfVar.d;
            }
            udbVar.getClass();
            cdb cdbVarF = udbVar.f();
            Object it = mzfVar.t.iterator();
            while (((b2) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((u5g) it).next();
                if (!setD1.contains(entry.getKey())) {
                    cdbVarF.remove(entry.getKey());
                    z = true;
                }
            }
            udb udbVarG = cdbVarF.g();
            if (e77.i(udbVarG, udbVar)) {
                break;
            }
            lzf lzfVar2 = mzfVar.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zA = mzf.a((lzf) xyf.w(lzfVar2, mzfVar, syfVarH), i, udbVarG);
            }
            xyf.l(syfVarH, mzfVar);
        } while (!zA);
        return z;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.t) {
            case 0:
                ul8.e0();
                throw null;
            case 1:
                ul8.e0();
                throw null;
            default:
                ul8.e0();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.t) {
            case 0:
                ul8.e0();
                throw null;
            case 1:
                ul8.e0();
                throw null;
            default:
                ul8.e0();
                throw null;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.q.clear();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.t;
        mzf mzfVar = this.q;
        switch (b) {
            case 0:
                if (!bki.L(obj)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return e77.i(mzfVar.get(entry.getKey()), entry.getValue());
            case 1:
                return mzfVar.containsKey(obj);
            default:
                return mzfVar.containsValue(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.t;
        mzf mzfVar = this.q;
        switch (b) {
            case 0:
                Collection collection2 = collection;
                if (!(collection2 instanceof Collection) || !collection2.isEmpty()) {
                    Iterator it = collection2.iterator();
                    while (it.hasNext()) {
                        if (!contains((Map.Entry) it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if (!(collection3 instanceof Collection) || !collection3.isEmpty()) {
                    Iterator it2 = collection3.iterator();
                    while (it2.hasNext()) {
                        if (!mzfVar.containsKey(it2.next())) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                Collection collection4 = collection;
                if (!(collection4 instanceof Collection) || !collection4.isEmpty()) {
                    Iterator it3 = collection4.iterator();
                    while (it3.hasNext()) {
                        if (!mzfVar.containsValue(it3.next())) {
                            return false;
                        }
                    }
                }
                return true;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.q.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        byte b = this.t;
        mzf mzfVar = this.q;
        switch (b) {
            case 0:
                return new u5g(mzfVar, ((tx6) ((l2) mzfVar.c().c).a()).iterator(), (byte) 0);
            case 1:
                return new u5g(mzfVar, ((tx6) ((l2) mzfVar.c().c).a()).iterator(), (byte) 1);
            default:
                return new v5g(mzfVar, ((tx6) ((l2) mzfVar.c().c).a()).iterator());
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0032  */
    /* JADX WARN: Code duplicated, block: B:28:? A[RETURN, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v8 java.lang.Object, still in use, count: 2, list:
          (r3v8 java.lang.Object) from 0x002e: PHI (r3 I:??) = (r3v3 java.lang.Object), (r3v8 java.lang.Object) binds: [B:10:0x002d, B:26:0x002e] A[DONT_GENERATE, DONT_INLINE]
          (r3v8 java.lang.Object) from 0x0020: CHECK_CAST (java.util.Map$Entry) (r3v8 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // java.util.Set, java.util.Collection
    public final boolean remove(java.lang.Object r6) {
        /*
            r5 = this;
            byte r0 = r5.t
            r1 = 0
            r2 = 1
            mzf r5 = r5.q
            switch(r0) {
                case 0: goto L43;
                case 1: goto L3b;
                default: goto L9;
            }
        L9:
            yyf r0 = r5.t
            java.util.Iterator r0 = r0.iterator()
        Lf:
            r3 = r0
            b2 r3 = (defpackage.b2) r3
            boolean r3 = r3.hasNext()
            if (r3 == 0) goto L2d
            r3 = r0
            u5g r3 = (defpackage.u5g) r3
            java.lang.Object r3 = r3.next()
            r4 = r3
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            java.lang.Object r4 = r4.getValue()
            boolean r4 = defpackage.e77.i(r4, r6)
            if (r4 == 0) goto Lf
            goto L2e
        L2d:
            r3 = 0
        L2e:
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            if (r3 == 0) goto L3a
            java.lang.Object r6 = r3.getKey()
            r5.remove(r6)
            r1 = r2
        L3a:
            return r1
        L3b:
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L42
            r1 = r2
        L42:
            return r1
        L43:
            boolean r0 = defpackage.bki.L(r6)
            if (r0 == 0) goto L56
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getKey()
            java.lang.Object r5 = r5.remove(r6)
            if (r5 == 0) goto L56
            r1 = r2
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yyf.remove(java.lang.Object):boolean");
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        udb udbVar;
        int i;
        syf syfVarH;
        boolean zA;
        boolean z = false;
        switch (this.t) {
            case 0:
                Iterator it = collection.iterator();
                while (true) {
                    boolean z2 = false;
                    while (it.hasNext()) {
                        if (this.q.remove(((Map.Entry) it.next()).getKey()) != null || z2) {
                            z2 = true;
                        }
                    }
                    return z2;
                }
            case 1:
                Iterator it2 = collection.iterator();
                while (true) {
                    boolean z3 = false;
                    while (it2.hasNext()) {
                        if (this.q.remove(it2.next()) != null || z3) {
                            z3 = true;
                        }
                    }
                    return z3;
                }
            default:
                Set setD1 = ql2.D1(collection);
                mzf mzfVar = this.q;
                do {
                    synchronized (ul8.d) {
                        lzf lzfVar = (lzf) xyf.g(mzfVar.q, mzfVar);
                        udbVar = lzfVar.c;
                        i = lzfVar.d;
                    }
                    udbVar.getClass();
                    cdb cdbVarF = udbVar.f();
                    Object it3 = mzfVar.t.iterator();
                    while (((b2) it3).hasNext()) {
                        Map.Entry entry = (Map.Entry) ((u5g) it3).next();
                        if (setD1.contains(entry.getValue())) {
                            cdbVarF.remove(entry.getKey());
                            z = true;
                        }
                    }
                    udb udbVarG = cdbVarF.g();
                    if (!e77.i(udbVarG, udbVar)) {
                        lzf lzfVar2 = mzfVar.q;
                        synchronized (xyf.d) {
                            syfVarH = xyf.h();
                            zA = mzf.a((lzf) xyf.w(lzfVar2, mzfVar, syfVarH), i, udbVarG);
                        }
                        xyf.l(syfVarH, mzfVar);
                    }
                    return z;
                } while (!zA);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        udb udbVar;
        int i;
        syf syfVarH;
        boolean zA;
        udb udbVar2;
        int i2;
        syf syfVarH2;
        boolean zA2;
        boolean z = false;
        switch (this.t) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                int iQ = kk8.Q(rl2.t0(collection2, 10));
                if (iQ < 16) {
                    iQ = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                for (Map.Entry entry : collection2) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
                mzf mzfVar = this.q;
                do {
                    synchronized (ul8.d) {
                        lzf lzfVar = (lzf) xyf.g(mzfVar.q, mzfVar);
                        udbVar = lzfVar.c;
                        i = lzfVar.d;
                    }
                    udbVar.getClass();
                    cdb cdbVarF = udbVar.f();
                    Object it = mzfVar.t.iterator();
                    while (((b2) it).hasNext()) {
                        Map.Entry entry2 = (Map.Entry) ((u5g) it).next();
                        if (!linkedHashMap.containsKey(entry2.getKey()) || !e77.i(linkedHashMap.get(entry2.getKey()), entry2.getValue())) {
                            cdbVarF.remove(entry2.getKey());
                            z = true;
                        }
                    }
                    udb udbVarG = cdbVarF.g();
                    if (!e77.i(udbVarG, udbVar)) {
                        lzf lzfVar2 = mzfVar.q;
                        synchronized (xyf.d) {
                            syfVarH = xyf.h();
                            zA = mzf.a((lzf) xyf.w(lzfVar2, mzfVar, syfVarH), i, udbVarG);
                        }
                        xyf.l(syfVarH, mzfVar);
                    }
                    return z;
                } while (!zA);
                return z;
            case 1:
                return b(collection);
            default:
                Set setD1 = ql2.D1(collection);
                mzf mzfVar2 = this.q;
                do {
                    synchronized (ul8.d) {
                        lzf lzfVar3 = (lzf) xyf.g(mzfVar2.q, mzfVar2);
                        udbVar2 = lzfVar3.c;
                        i2 = lzfVar3.d;
                    }
                    udbVar2.getClass();
                    cdb cdbVarF2 = udbVar2.f();
                    Object it2 = mzfVar2.t.iterator();
                    while (((b2) it2).hasNext()) {
                        Map.Entry entry3 = (Map.Entry) ((u5g) it2).next();
                        if (!setD1.contains(entry3.getValue())) {
                            cdbVarF2.remove(entry3.getKey());
                            z = true;
                        }
                    }
                    udb udbVarG2 = cdbVarF2.g();
                    if (!e77.i(udbVarG2, udbVar2)) {
                        lzf lzfVar4 = mzfVar2.q;
                        synchronized (xyf.d) {
                            syfVarH2 = xyf.h();
                            zA2 = mzf.a((lzf) xyf.w(lzfVar4, mzfVar2, syfVarH2), i2, udbVarG2);
                        }
                        xyf.l(syfVarH2, mzfVar2);
                    }
                    return z;
                } while (!zA2);
                return z;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.q.size();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return bki.c0(this, objArr);
    }
}
