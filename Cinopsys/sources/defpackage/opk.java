package defpackage;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class opk extends AbstractMap {
    public volatile oe0 v;
    public boolean u = false;
    public Object[] q = null;
    public int t = 0;
    public volatile boolean w = true;

    public final npk a() {
        c();
        if (this.t <= 0) {
            throw new ArrayIndexOutOfBoundsException(0);
        }
        lra.z(this.q[0]);
        return null;
    }

    public final void b(int i) {
        int length;
        Object[] objArr = this.q;
        if (objArr == null || (length = objArr.length) == 0) {
            this.q = new Object[Math.max(16, i)];
            return;
        }
        if (i > length) {
            if (!this.w) {
                c();
                if (i <= this.q.length) {
                    return;
                }
            }
            Object[] objArr2 = this.q;
            int length2 = objArr2.length;
            int i2 = length2 + (length2 >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if ((-2147483639) + i > 0) {
                i = 2147483639;
            }
            this.q = Arrays.copyOf(objArr2, i);
        }
    }

    public final void c() {
        if (this.u || this.w) {
            return;
        }
        synchronized (this) {
            if (this.w) {
                return;
            }
            int i = this.t;
            if (i <= 1) {
                return;
            }
            int i2 = 0;
            Arrays.sort(this.q, 0, i);
            int i3 = 0;
            while (true) {
                int i4 = this.t;
                if (i2 >= i4) {
                    if (i3 < i4) {
                        this.t = i3;
                        Object[] objArr = this.q;
                        Arrays.fill(objArr, i3, objArr.length, (Object) null);
                    }
                    this.w = true;
                    return;
                }
                Object[] objArr2 = this.q;
                lra.z(objArr2[i2]);
                if (i3 > 0) {
                    lra.z(objArr2[i3 - 1]);
                    throw null;
                }
                objArr2[i3] = null;
                i3++;
                i2++;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        f();
        if (this.t != 0) {
            this.q = null;
            this.t = 0;
            this.w = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj != null) {
            w46.o();
            return false;
        }
        c();
        d();
        return false;
    }

    public final void d() {
        int i = this.t - 1;
        if (i < 0) {
            return;
        }
        lra.z(this.q[i >>> 1]);
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        c();
        if (this.v == null) {
            this.v = new oe0(this, (byte) 6);
        }
        return this.v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof opk)) {
            return super.equals(obj);
        }
        opk opkVar = (opk) obj;
        c();
        int i = this.t;
        opkVar.c();
        if (i != opkVar.t) {
            return false;
        }
        Object[] objArr = this.q;
        Object[] objArr2 = opkVar.q;
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    public final void f() {
        if (this.u) {
            vbd.i();
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj != null) {
            w46.o();
            return null;
        }
        c();
        d();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        c();
        int i = this.t;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += this.q[i2].hashCode();
        }
        return iHashCode;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return this.t == 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj != null) {
            throw new ClassCastException();
        }
        f();
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        f();
        boolean z = map instanceof opk;
        int i = this.t;
        if (z) {
            opk opkVar = (opk) map;
            b(i + opkVar.t);
            int i2 = this.t;
            if (i2 < opkVar.t + i2) {
                throw lra.k(opkVar.q[0]);
            }
            return;
        }
        b(map.size() + i);
        Iterator it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (entry.getKey() != null) {
                w46.o();
            } else {
                entry.getValue();
                f();
                throw null;
            }
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        f();
        c();
        if (obj == null) {
            d();
            return null;
        }
        w46.o();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        c();
        return this.t;
    }
}
