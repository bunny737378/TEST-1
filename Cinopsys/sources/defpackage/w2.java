package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class w2 extends j2 implements List, Collection, zc7, j$.util.Collection {
    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.k0, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public abstract w2 d(int i, Object obj);

    public abstract w2 f(Object obj);

    @Override // defpackage.j2, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public w2 l(Collection collection) {
        meb mebVarM = m();
        mebVarM.addAll(collection);
        return mebVarM.f();
    }

    @Override // defpackage.j2, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    public abstract meb m();

    public abstract w2 o(u2 u2Var);

    public abstract w2 p(int i);

    public abstract w2 q(int i, Object obj);

    @Override // defpackage.j2, java.util.List
    public final List subList(int i, int i2) {
        return new kx6(this, i, i2);
    }
}
