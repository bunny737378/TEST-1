package defpackage;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes2.dex */
public final class dk8 extends AbstractMap implements ConcurrentMap, Serializable {
    public static final /* synthetic */ int B = 0;
    public transient qj8 A;
    public final transient int q;
    public final transient int t;
    public final transient sj8[] u;
    public final byte v = 4;
    public final cs4 w;
    public final transient g x;
    public transient qj8 y;
    public transient zj8 z;

    public dk8(oj8 oj8Var, g gVar) {
        sj8 yj8Var;
        cs4 cs4Var = (cs4) oj8Var.u;
        vj8 vj8Var = (uj8) oj8Var.t;
        this.w = cs4Var == null ? (vj8Var == null ? vj8.q : vj8Var).a() : cs4Var;
        this.x = gVar;
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        int i4 = 1;
        while (i4 < this.v) {
            i3++;
            i4 <<= 1;
        }
        this.t = 32 - i3;
        this.q = i4 - 1;
        this.u = new sj8[i4];
        int i5 = 16 / i4;
        while (i2 < (i4 * i5 < 16 ? i5 + 1 : i5)) {
            i2 <<= 1;
        }
        while (true) {
            sj8[] sj8VarArr = this.u;
            if (i >= sj8VarArr.length) {
                return;
            }
            switch (this.x.q) {
                case 21:
                    yj8Var = new yj8(this, i2);
                    break;
                default:
                    yj8Var = new ck8(this, i2);
                    break;
            }
            sj8VarArr[i] = yj8Var;
            i++;
        }
    }

    public final int a(Object obj) {
        int iA = this.w.A(obj);
        int i = iA + ((iA << 15) ^ (-12931));
        int i2 = i ^ (i >>> 10);
        int i3 = i2 + (i2 << 3);
        int i4 = i3 ^ (i3 >>> 6);
        int i5 = (i4 << 2) + (i4 << 14) + i4;
        return i5 ^ (i5 >>> 16);
    }

    public final sj8 b(int i) {
        return this.u[(i >>> this.t) & this.q];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        for (sj8 sj8Var : this.u) {
            if (sj8Var.t != 0) {
                sj8Var.lock();
                try {
                    AtomicReferenceArray atomicReferenceArray = sj8Var.w;
                    for (int i = 0; i < atomicReferenceArray.length(); i++) {
                        atomicReferenceArray.set(i, null);
                    }
                    sj8Var.c();
                    sj8Var.x.set(0);
                    sj8Var.u++;
                    sj8Var.t = 0;
                    sj8Var.unlock();
                } catch (Throwable th) {
                    sj8Var.unlock();
                    throw th;
                }
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        boolean z = false;
        if (obj == null) {
            return false;
        }
        int iA = a(obj);
        sj8 sj8VarB = b(iA);
        sj8VarB.getClass();
        try {
            if (sj8VarB.t != 0 && sj8VarB.b(iA, obj) != null) {
                z = true;
            }
            return z;
        } finally {
            sj8VarB.e();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        nj8 nj8Var;
        if (obj != null) {
            sj8[] sj8VarArr = this.u;
            long j = -1;
            int i = 0;
            while (i < 3) {
                long j2 = 0;
                for (sj8 sj8Var : sj8VarArr) {
                    int i2 = sj8Var.t;
                    AtomicReferenceArray atomicReferenceArray = sj8Var.w;
                    for (int i3 = 0; i3 < atomicReferenceArray.length(); i3++) {
                        for (rj8 rj8VarA = (rj8) atomicReferenceArray.get(i3); rj8VarA != null; rj8VarA = rj8VarA.a()) {
                            if (rj8VarA.getKey() == null) {
                                sj8Var.k();
                                nj8Var = null;
                            } else {
                                nj8Var = nj8.q;
                            }
                            if (nj8Var != null) {
                                this.x.getClass();
                                if (obj == nj8Var ? true : obj.equals(nj8Var)) {
                                    return true;
                                }
                            }
                        }
                    }
                    j2 += (long) sj8Var.u;
                }
                if (j2 == j) {
                    return false;
                }
                i++;
                j = j2;
            }
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        qj8 qj8Var = this.A;
        if (qj8Var != null) {
            return qj8Var;
        }
        qj8 qj8Var2 = new qj8(this, (byte) 0);
        this.A = qj8Var2;
        return qj8Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        sj8 sj8VarB = b(iA);
        sj8VarB.getClass();
        try {
            if (sj8VarB.b(iA, obj) == null) {
                return null;
            }
            return nj8.q;
        } finally {
            sj8VarB.e();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        sj8[] sj8VarArr = this.u;
        long j = 0;
        for (int i = 0; i < sj8VarArr.length; i++) {
            if (sj8VarArr[i].t != 0) {
                return false;
            }
            j += (long) sj8VarArr[i].u;
        }
        if (j == 0) {
            return true;
        }
        for (int i2 = 0; i2 < sj8VarArr.length; i2++) {
            if (sj8VarArr[i2].t != 0) {
                return false;
            }
            j -= (long) sj8VarArr[i2].u;
        }
        return j == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        qj8 qj8Var = this.y;
        if (qj8Var != null) {
            return qj8Var;
        }
        qj8 qj8Var2 = new qj8(this, (byte) 1);
        this.y = qj8Var2;
        return qj8Var2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        return b(iA).f(iA, obj, obj2, false);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object putIfAbsent(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        return b(iA).f(iA, obj, obj2, true);
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean remove(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        int iA = a(obj);
        sj8 sj8VarB = b(iA);
        sj8VarB.lock();
        try {
            sj8VarB.h();
            AtomicReferenceArray atomicReferenceArray = sj8VarB.w;
            int length = (atomicReferenceArray.length() - 1) & iA;
            rj8 rj8Var = (rj8) atomicReferenceArray.get(length);
            for (rj8 rj8VarA = rj8Var; rj8VarA != null; rj8VarA = rj8VarA.a()) {
                Object key = rj8VarA.getKey();
                if (rj8VarA.b() == iA && key != null && sj8VarB.q.w.C(obj, key)) {
                    nj8 nj8Var = nj8.q;
                    sj8VarB.q.x.getClass();
                    if (!(obj2 == nj8Var ? true : obj2.equals(nj8Var))) {
                        break;
                    }
                    sj8VarB.u++;
                    rj8 rj8VarG = sj8VarB.g(rj8Var, rj8VarA);
                    int i = sj8VarB.t - 1;
                    atomicReferenceArray.set(length, rj8VarG);
                    sj8VarB.t = i;
                    return true;
                }
            }
            return false;
        } finally {
            sj8VarB.unlock();
        }
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final boolean replace(Object obj, Object obj2, Object obj3) {
        obj.getClass();
        obj3.getClass();
        if (obj2 == null) {
            return false;
        }
        int iA = a(obj);
        sj8 sj8VarB = b(iA);
        sj8VarB.lock();
        try {
            sj8VarB.h();
            AtomicReferenceArray atomicReferenceArray = sj8VarB.w;
            for (rj8 rj8VarA = (rj8) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & iA); rj8VarA != null; rj8VarA = rj8VarA.a()) {
                Object key = rj8VarA.getKey();
                if (rj8VarA.b() == iA && key != null && sj8VarB.q.w.C(obj, key)) {
                    nj8 nj8Var = nj8.q;
                    sj8VarB.q.x.getClass();
                    if (!(obj2 == nj8Var ? true : obj2.equals(nj8Var))) {
                        break;
                    }
                    sj8VarB.u++;
                    sj8VarB.j(rj8VarA, obj3);
                    return true;
                }
            }
            return false;
        } finally {
            sj8VarB.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        long j = 0;
        for (sj8 sj8Var : this.u) {
            j += (long) sj8Var.t;
        }
        if (j > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        zj8 zj8Var = this.z;
        if (zj8Var != null) {
            return zj8Var;
        }
        zj8 zj8Var2 = new zj8(this);
        this.z = zj8Var2;
        return zj8Var2;
    }

    @Override // java.util.Map, java.util.concurrent.ConcurrentMap
    public final Object replace(Object obj, Object obj2) {
        obj.getClass();
        obj2.getClass();
        int iA = a(obj);
        sj8 sj8VarB = b(iA);
        sj8VarB.lock();
        try {
            sj8VarB.h();
            AtomicReferenceArray atomicReferenceArray = sj8VarB.w;
            for (rj8 rj8VarA = (rj8) atomicReferenceArray.get((atomicReferenceArray.length() - 1) & iA); rj8VarA != null; rj8VarA = rj8VarA.a()) {
                Object key = rj8VarA.getKey();
                if (rj8VarA.b() == iA && key != null && sj8VarB.q.w.C(obj, key)) {
                    nj8 nj8Var = nj8.q;
                    sj8VarB.u++;
                    sj8VarB.j(rj8VarA, obj2);
                    return nj8Var;
                }
            }
            return null;
        } finally {
            sj8VarB.unlock();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int iA = a(obj);
        sj8 sj8VarB = b(iA);
        sj8VarB.lock();
        try {
            sj8VarB.h();
            AtomicReferenceArray atomicReferenceArray = sj8VarB.w;
            int length = (atomicReferenceArray.length() - 1) & iA;
            rj8 rj8Var = (rj8) atomicReferenceArray.get(length);
            for (rj8 rj8VarA = rj8Var; rj8VarA != null; rj8VarA = rj8VarA.a()) {
                Object key = rj8VarA.getKey();
                if (rj8VarA.b() == iA && key != null && sj8VarB.q.w.C(obj, key)) {
                    nj8 nj8Var = nj8.q;
                    sj8VarB.u++;
                    rj8 rj8VarG = sj8VarB.g(rj8Var, rj8VarA);
                    int i = sj8VarB.t - 1;
                    atomicReferenceArray.set(length, rj8VarG);
                    sj8VarB.t = i;
                    return nj8Var;
                }
            }
            return null;
        } finally {
            sj8VarB.unlock();
        }
    }
}
