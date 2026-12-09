package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class hok extends jnk implements RandomAccess, nok, ipk {
    public static final int[] v;
    public static final hok w;
    public int[] t;
    public int u;

    static {
        int[] iArr = new int[0];
        v = iArr;
        w = new hok(iArr, 0, false);
    }

    public hok(int[] iArr, int i, boolean z) {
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
            ds.l(ie0.a((byte) 13, this.u, i, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        int[] iArr = this.t;
        int length = iArr.length;
        if (i2 < length) {
            System.arraycopy(iArr, i, iArr, i3, i2 - i);
        } else {
            int[] iArr2 = new int[bjb.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.t, 0, iArr2, 0, i);
            System.arraycopy(this.t, i, iArr2, i3, this.u - i);
            this.t = iArr2;
        }
        this.t[i] = iIntValue;
        this.u++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.jnk, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof hok)) {
            return super.addAll(collection);
        }
        hok hokVar = (hok) collection;
        int i = hokVar.u;
        if (i == 0) {
            return false;
        }
        int i2 = this.u;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i + i2;
        int[] iArrCopyOf = this.t;
        int length = iArrCopyOf.length;
        if (i3 > length) {
            if (i2 == 0) {
                iArrCopyOf = new int[i3];
                this.t = iArrCopyOf;
            } else {
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, Math.max(i3, bjb.c(length, 3, 2, 1, 10)));
                this.t = iArrCopyOf;
            }
        }
        System.arraycopy(hokVar.t, 0, iArrCopyOf, this.u, hokVar.u);
        this.u = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.sok
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final hok n(int i) {
        if (i >= this.u) {
            return new hok(i == 0 ? v : Arrays.copyOf(this.t, i), this.u, true);
        }
        vbd.q();
        return null;
    }

    public final int e(int i) {
        i(i);
        return this.t[i];
    }

    @Override // defpackage.jnk, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hok)) {
            return super.equals(obj);
        }
        hok hokVar = (hok) obj;
        if (this.u != hokVar.u) {
            return false;
        }
        int[] iArr = hokVar.t;
        for (int i = 0; i < this.u; i++) {
            if (this.t[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void f(int i) {
        b();
        int i2 = this.u;
        int[] iArr = this.t;
        int length = iArr.length;
        if (i2 == length) {
            iArr = new int[bjb.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.t, 0, iArr, 0, this.u);
            this.t = iArr;
        }
        int i3 = this.u;
        this.u = i3 + 1;
        iArr[i3] = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        i(i);
        return Integer.valueOf(this.t[i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.u; i2++) {
            i = (i * 31) + this.t[i2];
        }
        return i;
    }

    public final void i(int i) {
        if (i < 0 || i >= this.u) {
            ds.l(ie0.a((byte) 13, this.u, i, "Index:", ", Size:"));
        }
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

    @Override // defpackage.jnk, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        b();
        i(i);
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
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        b();
        i(i);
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
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Integer) obj).intValue());
        return true;
    }
}
