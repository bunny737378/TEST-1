package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class kvk extends wuk {
    public static final Object[] A;
    public static final kvk B;
    public final transient Object[] v;
    public final transient int w;
    public final transient Object[] x;
    public final transient int y;
    public final transient int z;

    static {
        Object[] objArr = new Object[0];
        A = objArr;
        B = new kvk(0, 0, 0, objArr, objArr);
    }

    public kvk(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.v = objArr;
        this.w = i;
        this.x = objArr2;
        this.y = i2;
        this.z = i3;
    }

    @Override // defpackage.auk
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.v;
        int i = this.z;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.x;
            if (objArr.length != 0) {
                int iR0 = ayc.r0(obj.hashCode());
                while (true) {
                    int i = iR0 & this.y;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iR0 = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.auk
    public final int d() {
        return this.z;
    }

    @Override // defpackage.auk
    public final int e() {
        return 0;
    }

    @Override // defpackage.wuk, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.w;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return f().listIterator(0);
    }

    @Override // defpackage.auk
    public final Object[] k() {
        return this.v;
    }

    @Override // defpackage.wuk
    public final quk m() {
        return quk.m(this.z, this.v);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.z;
    }
}
