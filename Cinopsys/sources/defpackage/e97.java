package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e97 extends npi {
    public final Object t;
    public boolean u;

    public e97(Object obj) {
        super((byte) 0);
        this.t = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.u;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.u) {
            w46.b();
            return null;
        }
        this.u = true;
        return this.t;
    }
}
