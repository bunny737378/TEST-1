package defpackage;

import java.util.AbstractMap;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class ue0 extends AbstractMap implements Cloneable {
    public int q;
    public Object[] t;

    public static ue0 b() {
        return new ue0();
    }

    @Override // java.util.AbstractMap
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ue0 clone() {
        try {
            ue0 ue0Var = (ue0) super.clone();
            Object[] objArr = this.t;
            if (objArr != null) {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                ue0Var.t = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
            }
            return ue0Var;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final int c(Object obj) {
        int i = this.q << 1;
        Object[] objArr = this.t;
        for (int i2 = 0; i2 < i; i2 += 2) {
            Object obj2 = objArr[i2];
            if (obj == null) {
                if (obj2 == null) {
                    return i2;
                }
            } else {
                if (obj.equals(obj2)) {
                    return i2;
                }
            }
        }
        return -2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.q = 0;
        this.t = null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        return -2 != c(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        int i = this.q << 1;
        Object[] objArr = this.t;
        for (int i2 = 1; i2 < i; i2 += 2) {
            Object obj2 = objArr[i2];
            if (obj == null) {
                if (obj2 == null) {
                    return true;
                }
            } else {
                if (obj.equals(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final Object d(int i) {
        int i2 = this.q << 1;
        if (i < 0 || i >= i2) {
            return null;
        }
        int i3 = i + 1;
        Object obj = i3 < 0 ? null : this.t[i3];
        Object[] objArr = this.t;
        int i4 = (i2 - i) - 2;
        if (i4 != 0) {
            System.arraycopy(objArr, i + 2, objArr, i, i4);
        }
        this.q--;
        Object[] objArr2 = this.t;
        objArr2[i2 - 2] = null;
        objArr2[i2 - 1] = null;
        return obj;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return new oe0(this, (byte) 0);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        int iC = c(obj) + 1;
        if (iC < 0) {
            return null;
        }
        return this.t[iC];
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int iC = c(obj) >> 1;
        if (iC == -1) {
            iC = this.q;
        }
        if (iC < 0) {
            throw new IndexOutOfBoundsException();
        }
        int i = iC + 1;
        if (i < 0) {
            throw new IndexOutOfBoundsException();
        }
        Object[] objArr = this.t;
        int i2 = i << 1;
        int length = objArr == null ? 0 : objArr.length;
        if (i2 > length) {
            int i3 = (length / 2) * 3;
            int i4 = i3 + 1;
            if (i4 % 2 != 0) {
                i4 = i3 + 2;
            }
            if (i4 >= i2) {
                i2 = i4;
            }
            if (i2 == 0) {
                this.t = null;
            } else {
                int i5 = this.q;
                if (i5 == 0 || i2 != objArr.length) {
                    Object[] objArr2 = new Object[i2];
                    this.t = objArr2;
                    if (i5 != 0) {
                        System.arraycopy(objArr, 0, objArr2, 0, i5 << 1);
                    }
                }
            }
        }
        int i6 = iC << 1;
        int i7 = i6 + 1;
        Object obj3 = i7 >= 0 ? this.t[i7] : null;
        Object[] objArr3 = this.t;
        objArr3[i6] = obj;
        objArr3[i7] = obj2;
        if (i > this.q) {
            this.q = i;
        }
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        return d(c(obj));
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.q;
    }
}
