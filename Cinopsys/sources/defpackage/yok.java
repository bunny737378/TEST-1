package defpackage;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes2.dex */
public final class yok extends jnk implements RandomAccess, rok, ipk {
    public static final long[] v;
    public static final yok w;
    public long[] t;
    public int u;

    static {
        long[] jArr = new long[0];
        v = jArr;
        w = new yok(jArr, 0, false);
    }

    public yok(long[] jArr, int i, boolean z) {
        super(z);
        this.t = jArr;
        this.u = i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        long jLongValue = ((Long) obj).longValue();
        b();
        if (i < 0 || i > (i2 = this.u)) {
            ds.l(ie0.a((byte) 13, this.u, i, "Index:", ", Size:"));
            return;
        }
        int i3 = i + 1;
        long[] jArr = this.t;
        int length = jArr.length;
        if (i2 < length) {
            System.arraycopy(jArr, i, jArr, i3, i2 - i);
        } else {
            long[] jArr2 = new long[bjb.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.t, 0, jArr2, 0, i);
            System.arraycopy(this.t, i, jArr2, i3, this.u - i);
            this.t = jArr2;
        }
        this.t[i] = jLongValue;
        this.u++;
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.jnk, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        b();
        collection.getClass();
        if (!(collection instanceof yok)) {
            return super.addAll(collection);
        }
        yok yokVar = (yok) collection;
        int i = yokVar.u;
        if (i == 0) {
            return false;
        }
        int i2 = this.u;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i + i2;
        long[] jArrCopyOf = this.t;
        int length = jArrCopyOf.length;
        if (i3 > length) {
            if (i2 == 0) {
                jArrCopyOf = new long[i3];
                this.t = jArrCopyOf;
            } else {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i3, bjb.c(length, 3, 2, 1, 10)));
                this.t = jArrCopyOf;
            }
        }
        System.arraycopy(yokVar.t, 0, jArrCopyOf, this.u, yokVar.u);
        this.u = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final long d(int i) {
        k(i);
        return this.t[i];
    }

    @Override // defpackage.sok
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public final yok n(int i) {
        if (i >= this.u) {
            return new yok(i == 0 ? v : Arrays.copyOf(this.t, i), this.u, true);
        }
        vbd.q();
        return null;
    }

    @Override // defpackage.jnk, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yok)) {
            return super.equals(obj);
        }
        yok yokVar = (yok) obj;
        if (this.u != yokVar.u) {
            return false;
        }
        long[] jArr = yokVar.t;
        for (int i = 0; i < this.u; i++) {
            if (this.t[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final void f(long j) {
        b();
        int i = this.u;
        long[] jArr = this.t;
        int length = jArr.length;
        if (i == length) {
            jArr = new long[bjb.c(length, 3, 2, 1, 10)];
            System.arraycopy(this.t, 0, jArr, 0, this.u);
            this.t = jArr;
        }
        int i2 = this.u;
        this.u = i2 + 1;
        jArr[i2] = j;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i) {
        k(i);
        return Long.valueOf(this.t[i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.u; i2++) {
            long j = this.t[i2];
            byte[] bArr = qok.a;
            i = (i * 31) + ((int) (j ^ (j >>> 32)));
        }
        return i;
    }

    public final void i(int i) {
        int length = this.t.length;
        if (i <= length) {
            return;
        }
        if (length == 0) {
            this.t = new long[Math.max(i, 10)];
            return;
        }
        while (length < i) {
            length = bjb.c(length, 3, 2, 1, 10);
        }
        this.t = Arrays.copyOf(this.t, length);
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i = this.u;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.t[i2] == jLongValue) {
                return i2;
            }
        }
        return -1;
    }

    public final void k(int i) {
        if (i < 0 || i >= this.u) {
            ds.l(ie0.a((byte) 13, this.u, i, "Index:", ", Size:"));
        }
    }

    @Override // defpackage.jnk, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        b();
        k(i);
        long[] jArr = this.t;
        long j = jArr[i];
        int i2 = this.u;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.u--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        b();
        if (i2 < i) {
            ds.l("toIndex < fromIndex");
            return;
        }
        long[] jArr = this.t;
        System.arraycopy(jArr, i2, jArr, i, this.u - i2);
        this.u -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        b();
        k(i);
        long[] jArr = this.t;
        long j = jArr[i];
        jArr[i] = jLongValue;
        return Long.valueOf(j);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.u;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        f(((Long) obj).longValue());
        return true;
    }
}
