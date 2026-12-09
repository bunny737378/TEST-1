package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class r02 extends t2 {
    public final /* synthetic */ byte q;
    public final Object t;

    public r02(zi8 zi8Var) {
        this.q = (byte) 2;
        this.t = zi8Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.q) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.entries does not support add");
            case 1:
                ((String) obj).getClass();
                throw new UnsupportedOperationException("CaseInsensitiveMap.keys does not support add");
            default:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        switch (this.q) {
            case 2:
                collection.getClass();
                throw new UnsupportedOperationException();
            default:
                return super.addAll(collection);
        }
    }

    @Override // defpackage.t2
    public final int b() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((v02) obj).u;
            case 1:
                return ((v02) obj).u;
            default:
                return ((zi8) obj).A;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.q) {
            case 2:
                ((zi8) this.t).clear();
                break;
            default:
                super.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        byte b = this.q;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                if (bki.L(obj)) {
                    return super.contains((Map.Entry) obj);
                }
                return false;
            case 1:
                if (!(obj instanceof String)) {
                    return false;
                }
                return ((v02) obj2).containsKey((String) obj);
            default:
                if (!(obj instanceof Map.Entry)) {
                    return false;
                }
                Map.Entry entry = (Map.Entry) obj;
                zi8 zi8Var = (zi8) obj2;
                zi8Var.getClass();
                int iH = zi8Var.h(entry.getKey());
                if (iH < 0) {
                    return false;
                }
                Object[] objArr = zi8Var.t;
                objArr.getClass();
                return e77.i(objArr[iH], entry.getValue());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        switch (this.q) {
            case 2:
                collection.getClass();
                return ((zi8) this.t).f(collection);
            default:
                return super.containsAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        switch (this.q) {
            case 2:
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
                return new q02((v02) obj, (byte) 0);
            case 1:
                return new q02((v02) obj, (byte) 1);
            default:
                zi8 zi8Var = (zi8) obj;
                zi8Var.getClass();
                return new wi8(zi8Var, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        byte b = this.q;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                if (bki.L(obj)) {
                    return super.remove((Map.Entry) obj);
                }
                return false;
            case 1:
                if (obj instanceof String) {
                    if (((v02) obj2).remove((String) obj) != null) {
                        return true;
                    }
                }
                return false;
            default:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    zi8 zi8Var = (zi8) obj2;
                    zi8Var.getClass();
                    zi8Var.c();
                    int iH = zi8Var.h(entry.getKey());
                    if (iH >= 0) {
                        Object[] objArr = zi8Var.t;
                        objArr.getClass();
                        if (e77.i(objArr[iH], entry.getValue())) {
                            zi8Var.n(iH);
                            return true;
                        }
                    }
                }
                return false;
        }
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        switch (this.q) {
            case 2:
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
            case 2:
                collection.getClass();
                ((zi8) this.t).c();
                break;
        }
        return super.retainAll(collection);
    }

    public /* synthetic */ r02(v02 v02Var, byte b) {
        this.q = b;
        this.t = v02Var;
    }
}
