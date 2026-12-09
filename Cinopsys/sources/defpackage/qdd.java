package defpackage;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes3.dex */
public final class qdd implements ListIterator, zc7 {
    public final /* synthetic */ byte q = 2;
    public final Object t;
    public final /* synthetic */ Object u;

    public qdd(sdd sddVar, int i) {
        this.u = sddVar;
        this.t = sddVar.q.listIterator(ql2.i1(i, sddVar));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.q) {
            case 0:
                ListIterator listIterator = (ListIterator) this.t;
                listIterator.add(obj);
                listIterator.previous();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasPrevious();
            case 1:
                return ((ListIterator) obj).hasPrevious();
            default:
                return ((m1d) obj).q < ((pdg) this.u).v - 1;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((ListIterator) obj).hasNext();
            case 1:
                return ((ListIterator) obj).hasNext();
            default:
                return ((m1d) obj).q >= 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((ListIterator) obj).previous();
            case 1:
                return ((ListIterator) obj).previous();
            default:
                m1d m1dVar = (m1d) obj;
                int i = m1dVar.q + 1;
                pdg pdgVar = (pdg) this.u;
                tl8.V(i, pdgVar.v);
                m1dVar.q = i;
                return pdgVar.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int size;
        byte b = this.q;
        Object obj = this.u;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((rdd) obj).size();
                break;
            case 1:
                iPreviousIndex = ((ListIterator) obj2).previousIndex();
                size = ((sdd) obj).size();
                break;
            default:
                return ((m1d) obj2).q + 1;
        }
        return (size - 1) - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                return ((ListIterator) obj).next();
            case 1:
                return ((ListIterator) obj).next();
            default:
                m1d m1dVar = (m1d) obj;
                int i = m1dVar.q;
                pdg pdgVar = (pdg) this.u;
                tl8.V(i, pdgVar.v);
                m1dVar.q = i - 1;
                return pdgVar.get(i);
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int size;
        byte b = this.q;
        Object obj = this.u;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((rdd) obj).size();
                break;
            case 1:
                iNextIndex = ((ListIterator) obj2).nextIndex();
                size = ((sdd) obj).size();
                break;
            default:
                return ((m1d) obj2).q;
        }
        return (size - 1) - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.q) {
            case 0:
                ((ListIterator) this.t).remove();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.q) {
            case 0:
                ((ListIterator) this.t).set(obj);
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
        }
    }

    public qdd(rdd rddVar, int i) {
        this.u = rddVar;
        this.t = rddVar.q.listIterator(ql2.i1(i, rddVar));
    }

    public qdd(m1d m1dVar, pdg pdgVar) {
        this.t = m1dVar;
        this.u = pdgVar;
    }
}
