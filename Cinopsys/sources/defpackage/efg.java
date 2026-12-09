package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes3.dex */
public final class efg implements List, zc7 {
    public final List q;

    public efg(List list) {
        this.q = list;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final dfg b() {
        Object next;
        Iterator it = this.q.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((dfg) next).d().size() == 1) {
                return (dfg) next;
            }
        }
        next = null;
        return (dfg) next;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof dfg)) {
            return false;
        }
        return this.q.contains((dfg) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        return this.q.containsAll(collection);
    }

    public final dfg d() {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        Object next5;
        k3b k3bVar;
        List list = this.q;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((dfg) next).d().size() != 1);
        dfg dfgVar = (dfg) next;
        if (dfgVar == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((dfg) obj).d().size() != 1) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            if (!((dfg) obj2).a().contains("rc-ignore-offer")) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            if (!((dfg) obj3).a().contains("rc-customer-center")) {
                arrayList3.add(obj3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj4 = arrayList3.get(i4);
            i4++;
            dfg dfgVar2 = (dfg) obj4;
            Iterator it2 = ql2.H0(dfgVar2.d()).iterator();
            do {
                if (!it2.hasNext()) {
                    next5 = null;
                    break;
                }
                next5 = it2.next();
            } while (((uqb) next5).v.t != 0);
            uqb uqbVar = (uqb) next5;
            if (uqbVar != null) {
                xbb xbbVar = uqbVar.q;
                xbbVar.getClass();
                Integer num = (Integer) ffg.a.get(xbbVar.t);
                k3bVar = new k3b(dfgVar2, Integer.valueOf(xbbVar.q * (num != null ? num.intValue() : 0)));
            } else {
                k3bVar = null;
            }
            if (k3bVar != null) {
                arrayList4.add(k3bVar);
            }
        }
        Iterator it3 = arrayList4.iterator();
        if (it3.hasNext()) {
            next2 = it3.next();
            if (it3.hasNext()) {
                int iIntValue = ((Number) ((k3b) next2).t).intValue();
                do {
                    Object next6 = it3.next();
                    int iIntValue2 = ((Number) ((k3b) next6).t).intValue();
                    if (iIntValue < iIntValue2) {
                        next2 = next6;
                        iIntValue = iIntValue2;
                    }
                } while (it3.hasNext());
            }
        } else {
            next2 = null;
        }
        k3b k3bVar2 = (k3b) next2;
        dfg dfgVar3 = k3bVar2 != null ? (dfg) k3bVar2.q : null;
        if (dfgVar3 != null) {
            return dfgVar3;
        }
        ArrayList arrayList5 = new ArrayList();
        int size4 = arrayList3.size();
        while (i < size4) {
            Object obj5 = arrayList3.get(i);
            i++;
            dfg dfgVar4 = (dfg) obj5;
            Iterator it4 = ql2.H0(dfgVar4.d()).iterator();
            do {
                if (!it4.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it4.next();
            } while (((uqb) next4).v.t <= 0);
            uqb uqbVar2 = (uqb) next4;
            k3b k3bVar3 = uqbVar2 != null ? new k3b(dfgVar4, Long.valueOf(uqbVar2.v.t)) : null;
            if (k3bVar3 != null) {
                arrayList5.add(k3bVar3);
            }
        }
        Iterator it5 = arrayList5.iterator();
        if (it5.hasNext()) {
            next3 = it5.next();
            if (it5.hasNext()) {
                long jLongValue = ((Number) ((k3b) next3).t).longValue();
                do {
                    Object next7 = it5.next();
                    long jLongValue2 = ((Number) ((k3b) next7).t).longValue();
                    if (jLongValue > jLongValue2) {
                        next3 = next7;
                        jLongValue = jLongValue2;
                    }
                } while (it5.hasNext());
            }
        } else {
            next3 = null;
        }
        k3b k3bVar4 = (k3b) next3;
        dfg dfgVar5 = k3bVar4 != null ? (dfg) k3bVar4.q : null;
        return dfgVar5 == null ? dfgVar : dfgVar5;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (efg.class.equals(obj != null ? obj.getClass() : null)) {
            return (obj instanceof efg ? (efg) obj : null) != null && bn1.N(this.q).equals(bn1.N(((efg) obj).q));
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return (dfg) this.q.get(i);
    }

    @Override // java.util.List, java.util.Collection
    public final int hashCode() {
        return bn1.N(this.q).hashCode();
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof dfg)) {
            return -1;
        }
        return this.q.indexOf((dfg) obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.q.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.q.iterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof dfg)) {
            return -1;
        }
        return this.q.lastIndexOf((dfg) obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return this.q.listIterator();
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.q.size();
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        return this.q.subList(i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        return bki.c0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return this.q.listIterator(i);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }
}
