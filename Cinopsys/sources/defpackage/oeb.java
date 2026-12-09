package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oeb extends k2 {
    public final Object[] v;
    public final dii w;

    public oeb(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2, (byte) 1);
        this.v = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.w = new dii(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        dii diiVar = this.w;
        if (diiVar.hasNext()) {
            this.t++;
            return diiVar.next();
        }
        int i = this.t;
        this.t = i + 1;
        return this.v[i - diiVar.u];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            w46.b();
            return null;
        }
        int i = this.t;
        dii diiVar = this.w;
        int i2 = diiVar.u;
        if (i <= i2) {
            this.t = i - 1;
            return diiVar.previous();
        }
        int i3 = i - 1;
        this.t = i3;
        return this.v[i3 - i2];
    }
}
