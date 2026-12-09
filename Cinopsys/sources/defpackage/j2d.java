package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j2d extends rx6 {
    public static final Object[] A;
    public static final j2d B;
    public final transient Object[] v;
    public final transient int w;
    public final transient Object[] x;
    public final transient int y;
    public final transient int z;

    static {
        Object[] objArr = new Object[0];
        A = objArr;
        B = new j2d(0, 0, 0, objArr, objArr);
    }

    public j2d(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        this.v = objArr;
        this.w = i;
        this.x = objArr2;
        this.y = i2;
        this.z = i3;
    }

    @Override // defpackage.cx6, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (obj != null) {
            Object[] objArr = this.x;
            if (objArr.length != 0) {
                int iF0 = bf3.f0(obj.hashCode());
                while (true) {
                    int i = iF0 & this.y;
                    Object obj2 = objArr[i];
                    if (obj2 == null) {
                        return false;
                    }
                    if (obj2.equals(obj)) {
                        return true;
                    }
                    iF0 = i + 1;
                }
            }
        }
        return false;
    }

    @Override // defpackage.cx6
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.v;
        int i = this.z;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.cx6
    public final Object[] e() {
        return this.v;
    }

    @Override // defpackage.cx6
    public final int f() {
        return this.z;
    }

    @Override // defpackage.rx6, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.w;
    }

    @Override // defpackage.cx6
    public final int i() {
        return 0;
    }

    @Override // defpackage.cx6
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final npi iterator() {
        return b().listIterator(0);
    }

    @Override // defpackage.rx6
    public final nx6 p() {
        return nx6.m(this.z, this.v);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.z;
    }
}
