package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zuk extends qvk {
    public final Object q;
    public boolean t;

    public zuk(Object obj) {
        this.q = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.t;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.t) {
            w46.b();
            return null;
        }
        this.t = true;
        return this.q;
    }
}
