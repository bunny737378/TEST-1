package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class v2 extends j2 implements mx6, Collection, zc7, j$.util.Collection {
    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.k0, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Collection collection2 = collection;
        if (collection2.isEmpty()) {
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

    public v2 d(Collection collection) {
        if (((ArrayList) collection).isEmpty()) {
            return this;
        }
        leb lebVarF = f();
        lebVarF.addAll(collection);
        return lebVarF.f();
    }

    public abstract leb f();

    @Override // defpackage.j2, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public abstract v2 l(gt5 gt5Var);

    @Override // defpackage.j2, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.j2, java.util.List
    public final jx6 subList(int i, int i2) {
        return gq4.j0(this, i, i2);
    }

    @Override // defpackage.j2, java.util.List
    public final List subList(int i, int i2) {
        return gq4.j0(this, i, i2);
    }
}
