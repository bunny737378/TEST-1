package defpackage;

import j$.util.Collection;
import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zj8 extends AbstractCollection implements Collection {
    public final /* synthetic */ dk8 q;

    public zj8(dk8 dk8Var) {
        this.q = dk8Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.q.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.q.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        return this.q.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new pj8(this.q, (byte) 2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.q.size();
    }
}
