package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class qs4 implements Set, zc7 {
    public final /* synthetic */ byte q;
    public final Object t;

    public /* synthetic */ qs4(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        byte b = this.q;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                return e77.i(((y3a) obj2).g(entry.getKey()), entry.getValue());
            case 1:
                return ((y3a) obj2).c(obj);
            default:
                return obj2.equals(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        byte b = this.q;
        Object obj = this.t;
        collection.getClass();
        switch (b) {
            case 0:
                Collection<Map.Entry> collection2 = collection;
                if (!collection2.isEmpty()) {
                    for (Map.Entry entry : collection2) {
                        if (!e77.i(((y3a) obj).g(entry.getKey()), entry.getValue())) {
                            return false;
                        }
                    }
                }
                return true;
            case 1:
                Collection collection3 = collection;
                if (!collection3.isEmpty()) {
                    Iterator it = collection3.iterator();
                    while (it.hasNext()) {
                        if (!((y3a) obj).c(it.next())) {
                            return false;
                        }
                    }
                }
                return true;
            default:
                int size = collection.size();
                if (size == 0) {
                    return true;
                }
                if (size == 1) {
                    return e77.i(ql2.J0(collection), obj);
                }
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean equals(Object obj) {
        int size;
        switch (this.q) {
            case 2:
                if (obj == this) {
                    return true;
                }
                if ((obj instanceof Set) && (size = ((Set) obj).size()) != 0 && size == 1) {
                    return e77.i(ql2.J0((Iterable) obj), this.t);
                }
                return false;
            default:
                return super.equals(obj);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int hashCode() {
        switch (this.q) {
            case 2:
                return this.t.hashCode();
            default:
                return super.hashCode();
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((y3a) obj).i();
            case 1:
                return ((y3a) obj).i();
            default:
                return false;
        }
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        ja3 ja3Var = null;
        byte b = 1;
        switch (this.q) {
            case 0:
                return e9e.v(new ps4(this, ja3Var, (byte) 0));
            case 1:
                return e9e.v(new ps4(this, ja3Var, b));
            default:
                return new f9e(this.t, (byte) 1);
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((y3a) obj).e;
            case 1:
                return ((y3a) obj).e;
            default:
                return 1;
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        switch (this.q) {
            case 0:
                objArr.getClass();
                break;
            case 1:
                objArr.getClass();
                break;
            default:
                objArr.getClass();
                break;
        }
        return bki.c0(this, objArr);
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                return ql2.R0(this, null, "[", "]", null, 57);
            case 1:
                return ql2.R0(this, null, "[", "]", null, 57);
            default:
                return bjb.m(this.t, "[", "]");
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        switch (this.q) {
            case 0:
                break;
            case 1:
                break;
        }
        return bki.b0(this);
    }
}
