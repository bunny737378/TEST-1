package defpackage;

import java.util.Arrays;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class rrf {
    public int[] q;
    public Object[] t;
    public int u;

    public rrf(int i) {
        this.q = i == 0 ? qt.b : new int[i];
        this.t = i == 0 ? qt.d : new Object[i << 1];
    }

    public final int a(Object obj) {
        int i = this.u << 1;
        Object[] objArr = this.t;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i, Object obj) {
        int i2 = this.u;
        if (i2 == 0) {
            return -1;
        }
        int iC = qt.c(i2, i, this.q);
        if (iC < 0 || e77.i(obj, this.t[iC << 1])) {
            return iC;
        }
        int i3 = iC + 1;
        while (i3 < i2 && this.q[i3] == i) {
            if (e77.i(obj, this.t[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iC - 1; i4 >= 0 && this.q[i4] == i; i4--) {
            if (e77.i(obj, this.t[i4 << 1])) {
                return i4;
            }
        }
        return ~i3;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        int i = this.u;
        if (i > 0) {
            this.q = qt.b;
            this.t = qt.d;
            i = 0;
            this.u = 0;
        }
        if (i <= 0) {
            return;
        }
        ds.f();
    }

    public final boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public final boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i = this.u;
        if (i == 0) {
            return -1;
        }
        int iC = qt.c(i, 0, this.q);
        if (iC < 0 || this.t[iC << 1] == null) {
            return iC;
        }
        int i2 = iC + 1;
        while (i2 < i && this.q[i2] == 0) {
            if (this.t[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        for (int i3 = iC - 1; i3 >= 0 && this.q[i3] == 0; i3--) {
            if (this.t[i3 << 1] == null) {
                return i3;
            }
        }
        return ~i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof rrf) {
                int i = this.u;
                if (i != ((rrf) obj).u) {
                    return false;
                }
                rrf rrfVar = (rrf) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object objF = f(i2);
                    Object objJ = j(i2);
                    Object obj2 = rrfVar.get(objF);
                    if (objJ == null) {
                        if (obj2 != null || !rrfVar.containsKey(objF)) {
                            return false;
                        }
                    } else if (!objJ.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.u != ((Map) obj).size()) {
                return false;
            }
            int i3 = this.u;
            for (int i4 = 0; i4 < i3; i4++) {
                Object objF2 = f(i4);
                Object objJ2 = j(i4);
                Object obj3 = ((Map) obj).get(objF2);
                if (objJ2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objF2)) {
                        return false;
                    }
                } else if (!objJ2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        if (i >= 0 && i < this.u) {
            return this.t[i << 1];
        }
        p7b.n0("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public final Object g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.u)) {
            p7b.n0("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        Object[] objArr = this.t;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.q;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                ze0.y0(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.t;
                ze0.z0(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.t;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.q = Arrays.copyOf(iArr, i7);
            this.t = Arrays.copyOf(this.t, i7 << 1);
            if (i2 != this.u) {
                ds.f();
                return null;
            }
            if (i > 0) {
                ze0.y0(0, 0, i, iArr, this.q);
                ze0.z0(0, 0, i3, objArr, this.t);
            }
            if (i < i4) {
                int i8 = i + 1;
                ze0.y0(i, i8, i2, iArr, this.q);
                ze0.z0(i3, i8 << 1, i2 << 1, objArr, this.t);
            }
        }
        if (i2 == this.u) {
            this.u = i4;
            return obj;
        }
        ds.f();
        return null;
    }

    public final Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.t[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.t[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i, Object obj) {
        if (i < 0 || i >= this.u) {
            p7b.n0("Expected index to be within 0..size()-1, but was " + i);
            throw null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.t;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.q;
        Object[] objArr = this.t;
        int i = this.u;
        int i2 = 1;
        int i3 = 0;
        int iHashCode = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            iHashCode += iArr[i3] ^ (obj != null ? obj.hashCode() : 0);
            i3++;
            i2 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.u <= 0;
    }

    public final Object j(int i) {
        if (i >= 0 && i < this.u) {
            return this.t[(i << 1) + 1];
        }
        p7b.n0("Expected index to be within 0..size()-1, but was " + i);
        throw null;
    }

    public final Object put(Object obj, Object obj2) {
        int iD;
        int iHashCode;
        int i = this.u;
        if (obj != null) {
            iHashCode = obj.hashCode();
            iD = b(iHashCode, obj);
        } else {
            iD = d();
            iHashCode = 0;
        }
        if (iD >= 0) {
            int i2 = (iD << 1) + 1;
            Object[] objArr = this.t;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~iD;
        int[] iArr = this.q;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.q = Arrays.copyOf(iArr, i4);
            this.t = Arrays.copyOf(this.t, i4 << 1);
            if (i != this.u) {
                ds.f();
                return null;
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.q;
            int i5 = i3 + 1;
            ze0.y0(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.t;
            ze0.z0(i5 << 1, i3 << 1, this.u << 1, objArr2, objArr2);
        }
        int i6 = this.u;
        if (i == i6) {
            int[] iArr3 = this.q;
            if (i3 < iArr3.length) {
                iArr3[i3] = iHashCode;
                Object[] objArr3 = this.t;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.u = i6 + 1;
                return null;
            }
        }
        ds.f();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !e77.i(obj2, j(iC))) {
            return false;
        }
        g(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !e77.i(obj2, j(iC))) {
            return false;
        }
        h(iC, obj3);
        return true;
    }

    public final int size() {
        return this.u;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.u * 28);
        sb.append('{');
        int i = this.u;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object objF = f(i2);
            if (objF != sb) {
                sb.append(objF);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objJ = j(i2);
            if (objJ != sb) {
                sb.append(objJ);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return g(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return h(iC, obj2);
        }
        return null;
    }

    public rrf() {
        this(0);
    }
}
