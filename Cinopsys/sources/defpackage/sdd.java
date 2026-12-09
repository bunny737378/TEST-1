package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class sdd extends j2 {
    public final List q;

    public sdd(List list) {
        list.getClass();
        this.q = list;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.q.size();
    }

    @Override // java.util.List
    public final Object get(int i) {
        return this.q.get(ql2.h1(i, this));
    }

    @Override // defpackage.j2, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new qdd(this, 0);
    }

    @Override // defpackage.j2, java.util.List
    public final ListIterator listIterator() {
        return new qdd(this, 0);
    }

    @Override // defpackage.j2, java.util.List
    public final ListIterator listIterator(int i) {
        return new qdd(this, i);
    }
}
