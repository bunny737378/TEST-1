package defpackage;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class h47 extends z2 implements f67, RandomAccess, arb {
    public static final h47 v = new h47(new int[0], 0, false);
    public int[] t;
    public int u;

    public h47(int[] iArr, int i, boolean z) {
        super(z);
        this.t = iArr;
        this.u = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int iIntValue = ((Integer) obj).intValue();
        b();
        if (i < 0 || i > (i2 = this.u)) {
            vbd.j(this.u, lra.t(i, "Index:", ", Size:"));
            return;
        }
        int[] iArr = this.t;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.t, i, iArr2, i + 1, this.u - i);
            this.t = iArr2;
        }
        this.t[i] = iIntValue;
        this.u++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.z2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        Charset charset = k67.a;
        collection.getClass();
        if (!(collection instanceof h47)) {
            return super.addAll(collection);
        }
        h47 h47Var = (h47) collection;
        int i = h47Var.u;
        if (i == 0) {
            return false;
        }
        int i2 = this.u;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        int[] iArrCopyOf = this.t;
        if (i3 > iArrCopyOf.length) {
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i3);
            this.t = iArrCopyOf;
        }
        System.arraycopy(h47Var.t, 0, iArrCopyOf, this.u, h47Var.u);
        this.u = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // defpackage.h67
    public final h67 c(int i) {
        if (i >= this.u) {
            return new h47(Arrays.copyOf(this.t, i), this.u, true);
        }
        vbd.q();
        return null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i) {
        b();
        int i2 = this.u;
        int[] iArr = this.t;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.t = iArr2;
            iArr = iArr2;
        }
        int i3 = this.u;
        this.u = i3 + 1;
        iArr[i3] = i;
    }

    public final void e(int i) {
        if (i < 0 || i >= this.u) {
            vbd.j(this.u, lra.t(i, "Index:", ", Size:"));
        }
    }

    @Override // defpackage.z2, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h47)) {
            return super.equals(obj);
        }
        h47 h47Var = (h47) obj;
        if (this.u != h47Var.u) {
            return false;
        }
        int[] iArr = h47Var.t;
        for (int i = 0; i < this.u; i++) {
            if (this.t[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i) {
        e(i);
        return this.t[i];
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        return Integer.valueOf(f(i));
    }

    @Override // defpackage.z2, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.u; i2++) {
            i = (i * 31) + this.t[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int i = this.u;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.t[i2] == iIntValue) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.z2, java.util.AbstractList, java.util.List
    public final Object remove(int i) {
        b();
        e(i);
        int[] iArr = this.t;
        int i2 = iArr[i];
        int i3 = this.u;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.u--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            ds.l("toIndex < fromIndex");
            return;
        }
        int[] iArr = this.t;
        System.arraycopy(iArr, i2, iArr, i, this.u - i2);
        this.u -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        e(i);
        int[] iArr = this.t;
        int i2 = iArr[i];
        iArr[i] = iIntValue;
        return Integer.valueOf(i2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.u;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        d(((Integer) obj).intValue());
        return true;
    }
}
