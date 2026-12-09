package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mii extends hii {
    public final hdb v;

    public mii(hdb hdbVar) {
        this.v = hdbVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.u;
        this.u = i + 2;
        Object[] objArr = this.q;
        return new j3a(this.v, objArr[i], objArr[i + 1]);
    }
}
