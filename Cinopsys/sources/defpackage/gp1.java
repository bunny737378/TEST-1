package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gp1 extends k2 {
    public final Object[] v;

    public gp1(Object[] objArr, int i, int i2) {
        super(i, i2, (byte) 1);
        this.v = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        int i = this.t;
        this.t = i + 1;
        return this.v[i];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            w46.b();
            return null;
        }
        int i = this.t - 1;
        this.t = i;
        return this.v[i];
    }
}
