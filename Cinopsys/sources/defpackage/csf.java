package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class csf extends k2 {
    public final Object v;

    public csf(int i, Object obj) {
        super(i, 1, (byte) 0);
        this.v = obj;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (hasNext()) {
            this.t++;
            return this.v;
        }
        w46.b();
        return null;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (hasPrevious()) {
            this.t--;
            return this.v;
        }
        w46.b();
        return null;
    }
}
