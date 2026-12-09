package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes3.dex */
public final class nfd extends j2 implements RandomAccess {
    public final Object[] q;
    public final int t;
    public int u;
    public int v;

    public nfd(int i, Object[] objArr) {
        this.q = objArr;
        if (i < 0) {
            ds.g(bjb.C(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.t = objArr.length;
            this.v = i;
        } else {
            StringBuilder sbT = lra.t(i, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            sbT.append(objArr.length);
            throw new IllegalArgumentException(sbT.toString().toString());
        }
    }

    @Override // defpackage.k0
    public final int b() {
        return this.v;
    }

    public final void d(int i) {
        if (i < 0) {
            ds.g(bjb.C(i, "n shouldn't be negative but it is "));
            return;
        }
        if (i > this.v) {
            StringBuilder sbT = lra.t(i, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            sbT.append(this.v);
            throw new IllegalArgumentException(sbT.toString().toString());
        }
        if (i > 0) {
            int i2 = this.u;
            int i3 = this.t;
            int i4 = (i2 + i) % i3;
            Object[] objArr = this.q;
            if (i2 > i4) {
                Arrays.fill(objArr, i2, i3, (Object) null);
                Arrays.fill(objArr, 0, i4, (Object) null);
            } else {
                Arrays.fill(objArr, i2, i4, (Object) null);
            }
            this.u = i4;
            this.v -= i;
        }
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.v;
        if (i < 0 || i >= i2) {
            ds.l(bjb.i(i, i2, "index: ", ", size: "));
            return null;
        }
        return this.q[(this.u + i) % this.t];
    }

    @Override // defpackage.j2, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new mfd(this);
    }

    @Override // defpackage.k0, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.v;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.v;
        int i3 = this.u;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.q;
            if (i5 >= i2 || i3 >= this.t) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // defpackage.k0, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }
}
