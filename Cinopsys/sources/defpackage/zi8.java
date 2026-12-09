package defpackage;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zi8 implements Map, Serializable, dd7 {
    public static final zi8 F;
    public int A;
    public aj8 B;
    public bj8 C;
    public r02 D;
    public boolean E;
    public Object[] q;
    public Object[] t;
    public int[] u;
    public int[] v;
    public int w;
    public int x;
    public int y;
    public int z;

    static {
        zi8 zi8Var = new zi8(0);
        zi8Var.E = true;
        F = zi8Var;
    }

    public zi8(int i) {
        if (i < 0) {
            ds.i("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int iHighestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.q = objArr;
        this.t = null;
        this.u = iArr;
        this.v = new int[iHighestOneBit];
        this.w = 2;
        this.x = 0;
        this.y = Integer.numberOfLeadingZeros(iHighestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int iL = l(obj);
            int i = this.w << 1;
            int length = this.v.length / 2;
            if (i > length) {
                i = length;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = this.v;
                int i3 = iArr[iL];
                if (i3 == 0) {
                    int i4 = this.x;
                    Object[] objArr = this.q;
                    if (i4 >= objArr.length) {
                        g(1);
                        break;
                    }
                    int i5 = i4 + 1;
                    this.x = i5;
                    objArr[i4] = obj;
                    this.u[i4] = iL;
                    iArr[iL] = i5;
                    this.A++;
                    this.z++;
                    if (i2 > this.w) {
                        this.w = i2;
                    }
                    return i4;
                }
                if (e77.i(this.q[i3 - 1], obj)) {
                    return -i3;
                }
                i2++;
                if (i2 > i) {
                    m(this.v.length << 1);
                    break;
                }
                iL = iL == 0 ? this.v.length - 1 : iL - 1;
            }
        }
    }

    public final zi8 b() {
        c();
        this.E = true;
        if (this.A > 0) {
            return this;
        }
        zi8 zi8Var = F;
        zi8Var.getClass();
        return zi8Var;
    }

    public final void c() {
        if (this.E) {
            vbd.i();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.x - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.u;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.v[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        bn1.V(this.q, 0, this.x);
        Object[] objArr = this.t;
        if (objArr != null) {
            bn1.V(objArr, 0, this.x);
        }
        this.A = 0;
        this.x = 0;
        this.z++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return j(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.t;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.x;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.u;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.q;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.v[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        bn1.V(this.q, i3, i);
        if (objArr != null) {
            bn1.V(objArr, i3, this.x);
        }
        this.x = i3;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        r02 r02Var = this.D;
        if (r02Var != null) {
            return r02Var;
        }
        r02 r02Var2 = new r02(this);
        this.D = r02Var2;
        return r02Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.A == map.size() && f(map.entrySet());
    }

    public final boolean f(Collection collection) {
        boolean zI;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int iH = h(entry.getKey());
                    if (iH < 0) {
                        zI = false;
                    } else {
                        Object[] objArr = this.t;
                        objArr.getClass();
                        zI = e77.i(objArr[iH], entry.getValue());
                    }
                    if (!zI) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    public final void g(int i) {
        Object[] objArr = this.q;
        int length = objArr.length;
        int i2 = this.x;
        int i3 = length - i2;
        int i4 = i2 - this.A;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            this.q = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.t;
            this.t = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.u = Arrays.copyOf(this.u, i6);
            int iHighestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (iHighestOneBit > this.v.length) {
                m(iHighestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.t;
        objArr.getClass();
        return objArr[iH];
    }

    public final int h(Object obj) {
        int iL = l(obj);
        int i = this.w;
        while (true) {
            int i2 = this.v[iL];
            if (i2 == 0) {
                return -1;
            }
            int i3 = i2 - 1;
            if (e77.i(this.q[i3], obj)) {
                return i3;
            }
            i--;
            if (i < 0) {
                return -1;
            }
            iL = iL == 0 ? this.v.length - 1 : iL - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        wi8 wi8Var = new wi8(this, (byte) 0);
        int i = 0;
        while (wi8Var.hasNext()) {
            int i2 = wi8Var.q;
            zi8 zi8Var = (zi8) wi8Var.v;
            if (i2 >= zi8Var.x) {
                w46.b();
                return 0;
            }
            wi8Var.q = i2 + 1;
            wi8Var.t = i2;
            Object obj = zi8Var.q[i2];
            int iHashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = zi8Var.t;
            objArr.getClass();
            Object obj2 = objArr[wi8Var.t];
            int iHashCode2 = obj2 != null ? obj2.hashCode() : 0;
            wi8Var.c();
            i += iHashCode ^ iHashCode2;
        }
        return i;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.A == 0;
    }

    public final int j(Object obj) {
        int i = this.x;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.u[i] >= 0) {
                Object[] objArr = this.t;
                objArr.getClass();
                if (e77.i(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final Set keySet() {
        aj8 aj8Var = this.B;
        if (aj8Var != null) {
            return aj8Var;
        }
        aj8 aj8Var2 = new aj8(this, (byte) 0);
        this.B = aj8Var2;
        return aj8Var2;
    }

    public final int l(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.y;
    }

    public final void m(int i) {
        int[] iArr;
        this.z++;
        int i2 = 0;
        if (this.x > this.A) {
            d(false);
        }
        this.v = new int[i];
        this.y = Integer.numberOfLeadingZeros(i) + 1;
        while (i2 < this.x) {
            int i3 = i2 + 1;
            int iL = l(this.q[i2]);
            int i4 = this.w;
            while (true) {
                iArr = this.v;
                if (iArr[iL] == 0) {
                    break;
                }
                i4--;
                if (i4 < 0) {
                    ds.r("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
                    return;
                }
                iL = iL == 0 ? iArr.length - 1 : iL - 1;
            }
            iArr[iL] = i3;
            this.u[i2] = iL;
            i2 = i3;
        }
    }

    public final void n(int i) {
        int i2;
        int i3;
        int iL;
        int[] iArr;
        Object[] objArr = this.q;
        objArr.getClass();
        objArr[i] = null;
        Object[] objArr2 = this.t;
        if (objArr2 != null) {
            objArr2[i] = null;
        }
        int length = this.u[i];
        loop0: while (true) {
            int i4 = length;
            int i5 = 0;
            do {
                length = length == 0 ? this.v.length - 1 : length - 1;
                int[] iArr2 = this.v;
                i2 = iArr2[length];
                i5++;
                if (i5 > this.w) {
                    iArr2[i4] = 0;
                    break loop0;
                } else if (i2 == 0) {
                    iArr2[i4] = 0;
                    break loop0;
                } else {
                    i3 = i2 - 1;
                    iL = l(this.q[i3]) - length;
                    iArr = this.v;
                }
            } while ((iL & (iArr.length - 1)) < i5);
            iArr[i4] = i2;
            this.u[i3] = i4;
        }
        this.u[i] = -1;
        this.A--;
        this.z++;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int iA = a(obj);
        Object[] objArr = this.t;
        if (objArr == null) {
            int length = this.q.length;
            if (length < 0) {
                ds.i("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.t = objArr;
        }
        if (iA >= 0) {
            objArr[iA] = obj2;
            return null;
        }
        int i = (-iA) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> setEntrySet = map.entrySet();
        if (setEntrySet.isEmpty()) {
            return;
        }
        g(setEntrySet.size());
        for (Map.Entry entry : setEntrySet) {
            int iA = a(entry.getKey());
            Object[] objArr = this.t;
            if (objArr == null) {
                int length = this.q.length;
                if (length < 0) {
                    ds.i("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.t = objArr;
                }
            }
            if (iA >= 0) {
                objArr[iA] = entry.getValue();
            } else {
                int i = (-iA) - 1;
                if (!e77.i(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int iH = h(obj);
        if (iH < 0) {
            return null;
        }
        Object[] objArr = this.t;
        objArr.getClass();
        Object obj2 = objArr[iH];
        n(iH);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.A;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.A * 3) + 2);
        sb.append("{");
        int i = 0;
        wi8 wi8Var = new wi8(this, (byte) 0);
        while (wi8Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = wi8Var.q;
            zi8 zi8Var = (zi8) wi8Var.v;
            if (i2 >= zi8Var.x) {
                w46.b();
                return null;
            }
            wi8Var.q = i2 + 1;
            wi8Var.t = i2;
            Object obj = zi8Var.q[i2];
            if (obj == zi8Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = zi8Var.t;
            objArr.getClass();
            Object obj2 = objArr[wi8Var.t];
            if (obj2 == zi8Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            wi8Var.c();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        bj8 bj8Var = this.C;
        if (bj8Var != null) {
            return bj8Var;
        }
        bj8 bj8Var2 = new bj8(this);
        this.C = bj8Var2;
        return bj8Var2;
    }

    public zi8() {
        this(8);
    }
}
