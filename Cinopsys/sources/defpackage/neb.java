package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class neb extends k2 {
    public final Object[] v;
    public final cii w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public neb(int i, int i2, int i3, Object[] objArr, Object[] objArr2) {
        super(i, i2, (byte) 0);
        objArr.getClass();
        objArr2.getClass();
        this.v = objArr2;
        int i4 = (i2 - 1) & (-32);
        this.w = new cii(objArr, i > i4 ? i4 : i, i4, i3);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        cii ciiVar = this.w;
        if (ciiVar.hasNext()) {
            this.t++;
            return ciiVar.next();
        }
        int i = this.t;
        this.t = i + 1;
        return this.v[i - ciiVar.u];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            w46.b();
            return null;
        }
        int i = this.t;
        cii ciiVar = this.w;
        int i2 = ciiVar.u;
        if (i <= i2) {
            this.t = i - 1;
            return ciiVar.previous();
        }
        int i3 = i - 1;
        this.t = i3;
        return this.v[i3 - i2];
    }
}
