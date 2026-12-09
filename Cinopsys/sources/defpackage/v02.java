package defpackage;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v02 implements Map, dd7 {
    public static final String[] A = new String[0];
    public static final Object[] B = new Object[0];
    public static final int[] C = new int[0];
    public int u;
    public int w;
    public r02 x;
    public r02 y;
    public u02 z;
    public String[] q = A;
    public Object[] t = B;
    public int[] v = C;

    public final int a(String str) {
        if (this.u == 0) {
            return -1;
        }
        int iF = i53.f(str);
        int length = this.q.length;
        while (true) {
            int i = iF & (length - 1);
            String str2 = this.q[i];
            if (str2 == null) {
                return -1;
            }
            if (str2.equalsIgnoreCase(str)) {
                return i;
            }
            iF = i + 1;
            length = this.q.length;
        }
    }

    @Override // java.util.Map
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final Object put(String str, Object obj) {
        int i;
        int[] iArr;
        String str2;
        str.getClass();
        obj.getClass();
        int i2 = 0;
        if (this.q == A) {
            this.q = new String[8];
            this.t = new Object[8];
            int[] iArr2 = new int[8];
            for (int i3 = 0; i3 < 8; i3++) {
                iArr2[i3] = -1;
            }
            this.v = iArr2;
        }
        int iF = i53.f(str);
        int length = (this.q.length - 1) & iF;
        while (true) {
            String[] strArr = this.q;
            String str3 = strArr[length];
            if (str3 == null) {
                if ((this.u << 2) >= strArr.length * 3) {
                    int length2 = strArr.length << 1;
                    Object[] objArr = this.t;
                    int[] iArr3 = this.v;
                    int i4 = this.w;
                    this.q = new String[length2];
                    this.t = new Object[length2];
                    int[] iArr4 = new int[length2];
                    for (int i5 = 0; i5 < length2; i5++) {
                        iArr4[i5] = -1;
                    }
                    this.v = iArr4;
                    this.u = 0;
                    this.w = 0;
                    for (int i6 = 0; i6 < i4; i6++) {
                        int i7 = iArr3[i6];
                        if (i7 >= 0 && (str2 = strArr[i7]) != null) {
                            Object obj2 = objArr[i7];
                            obj2.getClass();
                            put(str2, obj2);
                        }
                    }
                }
                int length3 = this.q.length;
                while (true) {
                    i = iF & (length3 - 1);
                    String[] strArr2 = this.q;
                    if (strArr2[i] == null) {
                        break;
                    }
                    iF = i + 1;
                    length3 = strArr2.length;
                }
                int i8 = this.w;
                if (i8 == this.v.length && i8 != 0) {
                    int i9 = 0;
                    while (true) {
                        iArr = this.v;
                        if (i2 >= i8) {
                            break;
                        }
                        int i10 = iArr[i2];
                        if (i10 >= 0 && this.q[i10] != null) {
                            iArr[i9] = i10;
                            i9++;
                        }
                        i2++;
                    }
                    int length4 = iArr.length;
                    for (int i11 = i9; i11 < length4; i11++) {
                        this.v[i11] = -1;
                    }
                    this.w = i9;
                    i8 = i9;
                }
                this.q[i] = str;
                this.t[i] = obj;
                int[] iArr5 = this.v;
                this.w = i8 + 1;
                iArr5[i8] = i;
                this.u++;
                return null;
            }
            if (str3.equalsIgnoreCase(str)) {
                Object[] objArr2 = this.t;
                Object obj3 = objArr2[length];
                objArr2[length] = obj;
                return obj3;
            }
            length = (length + 1) & (this.q.length - 1);
        }
    }

    @Override // java.util.Map
    public final void clear() {
        if (this.u > 0) {
            String[] strArr = this.q;
            ze0.H0(0, strArr.length, null, strArr);
            Object[] objArr = this.t;
            ze0.H0(0, objArr.length, null, objArr);
            ze0.I0(-1, 0, 6, this.v);
            this.u = 0;
            this.w = 0;
        }
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return (obj instanceof String) && a((String) obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        if (obj != null && this.u != 0) {
            int length = this.t.length;
            for (int i = 0; i < length; i++) {
                if (this.q[i] != null && e77.i(this.t[i], obj)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        r02 r02Var = this.y;
        if (r02Var != null) {
            return r02Var;
        }
        r02 r02Var2 = new r02(this, (byte) 0);
        this.y = r02Var2;
        return r02Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof v02) {
            v02 v02Var = (v02) obj;
            if (v02Var.u == this.u) {
                int length = this.q.length;
                for (int i = 0; i < length; i++) {
                    String str = this.q[i];
                    if (str != null) {
                        if (!e77.i(v02Var.get(str), this.t[i])) {
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int iA;
        if (!(obj instanceof String) || (iA = a((String) obj)) < 0) {
            return null;
        }
        return this.t[iA];
    }

    @Override // java.util.Map
    public final int hashCode() {
        int length = this.q.length;
        int iHashCode = 0;
        for (int i = 0; i < length; i++) {
            String str = this.q[i];
            if (str != null) {
                int iF = i53.f(str);
                Object obj = this.t[i];
                iHashCode += iF ^ (obj != null ? obj.hashCode() : 0);
            }
        }
        return iHashCode;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.u == 0;
    }

    @Override // java.util.Map
    public final Set keySet() {
        r02 r02Var = this.x;
        if (r02Var != null) {
            return r02Var;
        }
        r02 r02Var2 = new r02(this, (byte) 1);
        this.x = r02Var2;
        return r02Var2;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        for (Map.Entry entry : map.entrySet()) {
            put((String) entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        int iA;
        int i;
        if (!(obj instanceof String) || (iA = a((String) obj)) < 0) {
            return null;
        }
        Object obj2 = this.t[iA];
        int i2 = this.w;
        for (int i3 = 0; i3 < i2; i3++) {
            int[] iArr = this.v;
            if (iArr[i3] == iA) {
                iArr[i3] = -1;
                break;
            }
        }
        String[] strArr = this.q;
        strArr[iA] = null;
        this.t[iA] = null;
        this.u--;
        int i4 = iA + 1;
        int length = strArr.length;
        while (true) {
            int i5 = i4 & (length - 1);
            String[] strArr2 = this.q;
            String str = strArr2[i5];
            if (str == null) {
                return obj2;
            }
            Object[] objArr = this.t;
            Object obj3 = objArr[i5];
            strArr2[i5] = null;
            objArr[i5] = null;
            this.u--;
            obj3.getClass();
            int iF = i53.f(str);
            int length2 = this.q.length;
            while (true) {
                i = iF & (length2 - 1);
                String[] strArr3 = this.q;
                String str2 = strArr3[i];
                if (str2 == null) {
                    strArr3[i] = str;
                    this.t[i] = obj3;
                    this.u++;
                    break;
                }
                if (str2.equalsIgnoreCase(str)) {
                    this.t[i] = obj3;
                    break;
                }
                iF = i + 1;
                length2 = this.q.length;
            }
            int i6 = this.w;
            for (int i7 = 0; i7 < i6; i7++) {
                int[] iArr2 = this.v;
                if (iArr2[i7] == i5) {
                    iArr2[i7] = i;
                    break;
                }
            }
            i4 = i5 + 1;
            length = this.q.length;
        }
    }

    @Override // java.util.Map
    public final int size() {
        return this.u;
    }

    @Override // java.util.Map
    public final Collection values() {
        u02 u02Var = this.z;
        if (u02Var != null) {
            return u02Var;
        }
        u02 u02Var2 = new u02(this);
        this.z = u02Var2;
        return u02Var2;
    }
}
