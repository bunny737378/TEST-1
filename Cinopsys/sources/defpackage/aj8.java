package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class aj8 extends t2 {
    public final /* synthetic */ byte q;
    public final Object t;

    public /* synthetic */ aj8(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.q) {
            case 0:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // defpackage.t2
    public final int b() {
        switch (this.q) {
            case 0:
                return ((zi8) this.t).A;
            case 1:
                return ((bdb) this.t).c();
            default:
                return ((wdb) this.t).c();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.q) {
            case 0:
                ((zi8) this.t).clear();
                break;
            case 1:
                ((bdb) this.t).clear();
                break;
            default:
                ((wdb) this.t).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        switch (this.q) {
            case 0:
                return ((zi8) this.t).containsKey(obj);
            case 1:
                return ((bdb) this.t).containsKey(obj);
            default:
                return ((wdb) this.t).v.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.q) {
            case 0:
                return ((zi8) this.t).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                zi8 zi8Var = (zi8) obj;
                zi8Var.getClass();
                return new wi8(zi8Var, (byte) 1);
            case 1:
                bdb bdbVar = (bdb) obj;
                bdbVar.getClass();
                gii[] giiVarArr = new gii[8];
                for (int i = 0; i < 8; i++) {
                    giiVarArr[i] = new iii((byte) 1);
                }
                return new idb(bdbVar, giiVarArr);
            default:
                return new xdb((wdb) obj, (byte) 1);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.q;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                zi8 zi8Var = (zi8) obj2;
                zi8Var.c();
                int iH = zi8Var.h(obj);
                if (iH < 0) {
                    return false;
                }
                zi8Var.n(iH);
                return true;
            case 1:
                bdb bdbVar = (bdb) obj2;
                if (!bdbVar.containsKey(obj)) {
                    return false;
                }
                bdbVar.remove(obj);
                return true;
            default:
                wdb wdbVar = (wdb) obj2;
                if (!wdbVar.v.containsKey(obj)) {
                    return false;
                }
                wdbVar.remove(obj);
                return true;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.q) {
            case 0:
                collection.getClass();
                ((zi8) this.t).c();
                return super.removeAll(collection);
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        switch (this.q) {
            case 0:
                collection.getClass();
                ((zi8) this.t).c();
                break;
        }
        return super.retainAll(collection);
    }
}
