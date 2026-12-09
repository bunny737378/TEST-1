package defpackage;

import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ivf extends AbstractMap {
    public static final /* synthetic */ int x = 0;
    public volatile oe0 v;
    public boolean u = false;
    public Object[] q = null;
    public int t = 0;
    public volatile boolean w = true;

    public final void a() {
        int i = this.t - 1;
        if (i < 0) {
            return;
        }
        lra.z(this.q[i >>> 1]);
        throw null;
    }

    public final void b() {
        if (this.u) {
            vbd.i();
        }
    }

    public final void c(int i) {
        Object[] objArr = this.q;
        if (objArr == null || objArr.length == 0) {
            this.q = new Object[Math.max(16, i)];
            return;
        }
        if (i > objArr.length) {
            if (!this.w) {
                d();
                if (i <= this.q.length) {
                    return;
                }
            }
            Object[] objArr2 = this.q;
            int length = objArr2.length;
            int i2 = length + (length >> 1);
            if (i2 - i >= 0) {
                i = i2;
            }
            if (i - 2147483639 > 0) {
                i = 2147483639;
            }
            this.q = Arrays.copyOf(objArr2, i);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        b();
        if (this.t != 0) {
            this.q = null;
            this.t = 0;
            this.w = true;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        lra.z(obj);
        d();
        a();
        return false;
    }

    public final void d() {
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
    public final Set entrySet() {
        d();
        if (this.v == null) {
            this.v = new oe0(this, (byte) 4);
        }
        return this.v;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ivf)) {
            return super.equals(obj);
        }
        ivf ivfVar = (ivf) obj;
        d();
        int i = this.t;
        ivfVar.d();
        if (i != ivfVar.t) {
            return false;
        }
        Object[] objArr = this.q;
        Object[] objArr2 = ivfVar.q;
        for (int i2 = 0; i2 < i; i2++) {
            if (!objArr[i2].equals(objArr2[i2])) {
                return false;
            }
        }
        return true;
    }

    public final fvf f() {
        d();
        if (this.t <= 0) {
            throw new ArrayIndexOutOfBoundsException(0);
        }
        lra.z(this.q[0]);
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        lra.z(obj);
        d();
        a();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int hashCode() {
        d();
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
        lra.z(obj);
        b();
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void putAll(Map map) {
        b();
        boolean z = map instanceof ivf;
        int i = this.t;
        if (z) {
            ivf ivfVar = (ivf) map;
            c(i + ivfVar.t);
            int i2 = this.t;
            if (i2 < ivfVar.t + i2) {
                lra.z(ivfVar.q[0]);
                throw null;
            }
            return;
        }
        c(map.size() + i);
        Iterator it = map.entrySet().iterator();
        if (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            lra.z(entry.getKey());
            entry.getValue();
            b();
            throw null;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        b();
        d();
        lra.z(obj);
        a();
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        d();
        return this.t;
    }
}
