package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class nqk implements Iterator {
    public final /* synthetic */ Iterator q;

    public nqk(Iterator it) {
        this.q = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new lsk((String) this.q.next());
    }
}
