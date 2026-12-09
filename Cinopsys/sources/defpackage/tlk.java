package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class tlk implements Iterator {
    public final /* synthetic */ Iterator q;
    public final /* synthetic */ Iterator t;

    public tlk(fnk fnkVar, Iterator it, Iterator it2) {
        this.q = it;
        this.t = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.q.hasNext()) {
            return true;
        }
        return this.t.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Iterator it = this.q;
        if (it.hasNext()) {
            return new lsk(((Integer) it.next()).toString());
        }
        Iterator it2 = this.t;
        if (it2.hasNext()) {
            return new lsk((String) it2.next());
        }
        w46.b();
        return null;
    }
}
