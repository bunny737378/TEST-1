package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class pdg implements List, bd7 {
    public final kzf q;
    public final int t;
    public int u;
    public int v;

    public pdg(kzf kzfVar, int i, int i2) {
        this.q = kzfVar;
        this.t = i;
        this.u = tl8.r(kzfVar);
        this.v = i2 - i;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        b();
        int i = this.t + this.v;
        kzf kzfVar = this.q;
        kzfVar.add(i, obj);
        this.v++;
        this.u = tl8.r(kzfVar);
        return true;
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        b();
        int i2 = i + this.t;
        kzf kzfVar = this.q;
        boolean zAddAll = kzfVar.addAll(i2, collection);
        if (zAddAll) {
            this.v = collection.size() + this.v;
            this.u = tl8.r(kzfVar);
        }
        return zAddAll;
    }

    public final void b() {
        if (tl8.r(this.q) == this.u) {
            return;
        }
        ds.f();
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        int i;
        w2 w2Var;
        syf syfVarH;
        boolean zG;
        kzf kzfVar = this.q;
        if (this.v > 0) {
            b();
            int i2 = this.t;
            int i3 = this.v + i2;
            do {
                synchronized (tl8.c) {
                    s5g s5gVar = kzfVar.q;
                    s5gVar.getClass();
                    s5g s5gVar2 = (s5g) xyf.g(s5gVar, kzfVar);
                    i = s5gVar2.d;
                    w2Var = s5gVar2.c;
                }
                w2Var.getClass();
                meb mebVarM = w2Var.m();
                mebVarM.subList(i2, i3).clear();
                w2 w2VarF = mebVarM.f();
                if (e77.i(w2VarF, w2Var)) {
                    break;
                }
                s5g s5gVar3 = kzfVar.q;
                s5gVar3.getClass();
                synchronized (xyf.d) {
                    syfVarH = xyf.h();
                    zG = tl8.g((s5g) xyf.w(s5gVar3, kzfVar, syfVarH), i, w2VarF, true);
                }
                xyf.l(syfVarH, kzfVar);
            } while (!zG);
            this.v = 0;
            this.u = tl8.r(kzfVar);
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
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

    @Override // java.util.List
    public final Object get(int i) {
        b();
        tl8.V(i, this.v);
        return this.q.get(this.t + i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        int iNextInt;
        b();
        int i = this.v;
        int i2 = this.t;
        Iterator it = zsk.b0(i2, i + i2).iterator();
        do {
            t47 t47Var = (t47) it;
            if (!t47Var.u) {
                return -1;
            }
            iNextInt = t47Var.nextInt();
        } while (!e77.i(obj, this.q.get(iNextInt)));
        return iNextInt - i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.v == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        b();
        int i = this.v;
        int i2 = this.t;
        for (int i3 = (i + i2) - 1; i3 >= i2; i3--) {
            if (e77.i(obj, this.q.get(i3))) {
                return i3 - i2;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        b();
        m1d m1dVar = new m1d();
        m1dVar.q = i - 1;
        return new qdd(m1dVar, this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        b();
        int i2 = this.t + i;
        kzf kzfVar = this.q;
        Object objRemove = kzfVar.remove(i2);
        this.v--;
        this.u = tl8.r(kzfVar);
        return objRemove;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        w2 w2Var;
        syf syfVarH;
        boolean zG;
        b();
        kzf kzfVar = this.q;
        int i2 = this.t;
        int i3 = this.v + i2;
        int size = kzfVar.size();
        do {
            synchronized (tl8.c) {
                s5g s5gVar = kzfVar.q;
                s5gVar.getClass();
                s5g s5gVar2 = (s5g) xyf.g(s5gVar, kzfVar);
                i = s5gVar2.d;
                w2Var = s5gVar2.c;
            }
            w2Var.getClass();
            meb mebVarM = w2Var.m();
            mebVarM.subList(i2, i3).retainAll(collection);
            w2 w2VarF = mebVarM.f();
            if (e77.i(w2VarF, w2Var)) {
                break;
            }
            s5g s5gVar3 = kzfVar.q;
            s5gVar3.getClass();
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zG = tl8.g((s5g) xyf.w(s5gVar3, kzfVar, syfVarH), i, w2VarF, true);
            }
            xyf.l(syfVarH, kzfVar);
        } while (!zG);
        int size2 = size - kzfVar.size();
        if (size2 <= 0) {
            return false;
        }
        this.u = tl8.r(this.q);
        this.v -= size2;
        return true;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        tl8.V(i, this.v);
        b();
        int i2 = i + this.t;
        kzf kzfVar = this.q;
        Object obj2 = kzfVar.set(i2, obj);
        this.u = tl8.r(kzfVar);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.v;
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (i < 0 || i > i2 || i2 > this.v) {
            gpb.a("fromIndex or toIndex are out of bounds");
        }
        b();
        int i3 = this.t;
        return new pdg(this.q, i + i3, i2 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return bki.c0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        b();
        int i2 = this.t + i;
        kzf kzfVar = this.q;
        kzfVar.add(i2, obj);
        this.v++;
        this.u = tl8.r(kzfVar);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.v, collection);
    }
}
