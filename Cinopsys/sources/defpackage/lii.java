package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class lii extends gii {
    public final hdb v;

    public lii(hdb hdbVar) {
        this.v = hdbVar;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.u;
        this.u = i + 2;
        Object[] objArr = this.q;
        return new h3a(this.v, objArr[i], objArr[i + 1]);
    }
}
