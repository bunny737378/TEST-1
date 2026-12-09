package defpackage;

import j$.util.Collection;
import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class wv5 extends AbstractSet implements Collection {
    public final oe0 q;
    public final /* synthetic */ yv5 t;

    public wv5(yv5 yv5Var) {
        this.t = yv5Var;
        this.q = new oe0(new wn3(yv5Var, yv5Var.u.a), (byte) 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.t.t.clear();
        this.q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new vv5(this.t, this.q);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.q.size() + this.t.t.size();
    }
}
