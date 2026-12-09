package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class kzf implements Parcelable, w5g, List, RandomAccess, bd7 {
    public static final Parcelable.Creator<kzf> CREATOR = new jzf();
    public s5g q;

    public kzf(w2 w2Var) {
        syf syfVarH = xyf.h();
        s5g s5gVar = new s5g(syfVarH.g(), w2Var);
        if (!(syfVarH instanceof u26)) {
            s5gVar.b = new s5g(1L, w2Var);
        }
        this.q = s5gVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        w2 w2Var;
        syf syfVarH;
        boolean zG;
        do {
            synchronized (tl8.c) {
                s5g s5gVar = this.q;
                s5gVar.getClass();
                s5g s5gVar2 = (s5g) xyf.g(s5gVar, this);
                i = s5gVar2.d;
                w2Var = s5gVar2.c;
            }
            w2Var.getClass();
            w2 w2VarF = w2Var.f(obj);
            if (w2VarF.equals(w2Var)) {
                return false;
            }
            s5g s5gVar3 = this.q;
            s5gVar3.getClass();
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zG = tl8.g((s5g) xyf.w(s5gVar3, this, syfVarH), i, w2VarF, true);
            }
            xyf.l(syfVarH, this);
        } while (!zG);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        w2 w2Var;
        syf syfVarH;
        boolean zG;
        do {
            synchronized (tl8.c) {
                s5g s5gVar = this.q;
                s5gVar.getClass();
                s5g s5gVar2 = (s5g) xyf.g(s5gVar, this);
                i = s5gVar2.d;
                w2Var = s5gVar2.c;
            }
            w2Var.getClass();
            w2 w2VarL = w2Var.l(collection);
            if (e77.i(w2VarL, w2Var)) {
                return false;
            }
            s5g s5gVar3 = this.q;
            s5gVar3.getClass();
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zG = tl8.g((s5g) xyf.w(s5gVar3, this, syfVarH), i, w2VarL, true);
            }
            xyf.l(syfVarH, this);
        } while (!zG);
        return true;
    }

    @Override // defpackage.w5g
    public final y5g b() {
        return this.q;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        syf syfVarH;
        s5g s5gVar = this.q;
        s5gVar.getClass();
        synchronized (xyf.d) {
            syfVarH = xyf.h();
            s5g s5gVar2 = (s5g) xyf.w(s5gVar, this, syfVarH);
            synchronized (tl8.c) {
                s5gVar2.c = evf.t;
                s5gVar2.d++;
                s5gVar2.e++;
            }
        }
        xyf.l(syfVarH, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return tl8.q(this).c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return tl8.q(this).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.w5g
    public final void f(y5g y5gVar) {
        y5gVar.b = this.q;
        this.q = (s5g) y5gVar;
    }

    @Override // java.util.List
    public final Object get(int i) {
        return tl8.q(this).c.get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return tl8.q(this).c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return tl8.q(this).c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return tl8.q(this).c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new r5g(this, 0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        w2 w2Var;
        syf syfVarH;
        boolean zG;
        do {
            synchronized (tl8.c) {
                s5g s5gVar = this.q;
                s5gVar.getClass();
                s5g s5gVar2 = (s5g) xyf.g(s5gVar, this);
                i = s5gVar2.d;
                w2Var = s5gVar2.c;
            }
            w2Var.getClass();
            int iIndexOf = w2Var.indexOf(obj);
            w2 w2VarP = iIndexOf != -1 ? w2Var.p(iIndexOf) : w2Var;
            if (w2VarP.equals(w2Var)) {
                return false;
            }
            s5g s5gVar3 = this.q;
            s5gVar3.getClass();
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zG = tl8.g((s5g) xyf.w(s5gVar3, this, syfVarH), i, w2VarP, true);
            }
            xyf.l(syfVarH, this);
        } while (!zG);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        w2 w2Var;
        syf syfVarH;
        boolean zG;
        do {
            synchronized (tl8.c) {
                s5g s5gVar = this.q;
                s5gVar.getClass();
                s5g s5gVar2 = (s5g) xyf.g(s5gVar, this);
                i = s5gVar2.d;
                w2Var = s5gVar2.c;
            }
            w2Var.getClass();
            w2 w2VarO = w2Var.o(new u2(collection, (byte) 0));
            if (e77.i(w2VarO, w2Var)) {
                return false;
            }
            s5g s5gVar3 = this.q;
            s5gVar3.getClass();
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zG = tl8.g((s5g) xyf.w(s5gVar3, this, syfVarH), i, w2VarO, true);
            }
            xyf.l(syfVarH, this);
        } while (!zG);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return tl8.C(this, new u2(collection, (byte) 3));
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        int i2;
        w2 w2Var;
        syf syfVarH;
        boolean zG;
        Object obj2 = get(i);
        do {
            synchronized (tl8.c) {
                s5g s5gVar = this.q;
                s5gVar.getClass();
                s5g s5gVar2 = (s5g) xyf.g(s5gVar, this);
                i2 = s5gVar2.d;
                w2Var = s5gVar2.c;
            }
            w2Var.getClass();
            w2 w2VarQ = w2Var.q(i, obj);
            if (w2VarQ.equals(w2Var)) {
                break;
            }
            s5g s5gVar3 = this.q;
            s5gVar3.getClass();
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zG = tl8.g((s5g) xyf.w(s5gVar3, this, syfVarH), i2, w2VarQ, false);
            }
            xyf.l(syfVarH, this);
        } while (!zG);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return tl8.q(this).c.b();
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        if (!(i >= 0 && i <= i2 && i2 <= size())) {
            gpb.a("fromIndex or toIndex are out of bounds");
        }
        return new pdg(this, i, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }

    public final String toString() {
        s5g s5gVar = this.q;
        s5gVar.getClass();
        return "SnapshotStateList(value=" + ((s5g) xyf.g(s5gVar, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        w2 w2Var = tl8.q(this).c;
        int iB = w2Var.b();
        parcel.writeInt(iB);
        for (int i2 = 0; i2 < iB; i2++) {
            parcel.writeValue(w2Var.get(i2));
        }
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return bki.c0(this, objArr);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        return new r5g(this, i);
    }

    public kzf() {
        this(evf.t);
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        int i2;
        w2 w2Var;
        syf syfVarH;
        boolean zG;
        do {
            synchronized (tl8.c) {
                s5g s5gVar = this.q;
                s5gVar.getClass();
                s5g s5gVar2 = (s5g) xyf.g(s5gVar, this);
                i2 = s5gVar2.d;
                w2Var = s5gVar2.c;
            }
            w2Var.getClass();
            w2 w2VarD = w2Var.d(i, obj);
            if (w2VarD.equals(w2Var)) {
                return;
            }
            s5g s5gVar3 = this.q;
            s5gVar3.getClass();
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zG = tl8.g((s5g) xyf.w(s5gVar3, this, syfVarH), i2, w2VarD, true);
            }
            xyf.l(syfVarH, this);
        } while (!zG);
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        return tl8.C(this, new ra(i, (Object) collection, (byte) 9));
    }

    @Override // java.util.List
    public final Object remove(int i) {
        int i2;
        w2 w2Var;
        syf syfVarH;
        boolean zG;
        Object obj = get(i);
        do {
            synchronized (tl8.c) {
                s5g s5gVar = this.q;
                s5gVar.getClass();
                s5g s5gVar2 = (s5g) xyf.g(s5gVar, this);
                i2 = s5gVar2.d;
                w2Var = s5gVar2.c;
            }
            w2Var.getClass();
            w2 w2VarP = w2Var.p(i);
            if (w2VarP.equals(w2Var)) {
                break;
            }
            s5g s5gVar3 = this.q;
            s5gVar3.getClass();
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zG = tl8.g((s5g) xyf.w(s5gVar3, this, syfVarH), i2, w2VarP, true);
            }
            xyf.l(syfVarH, this);
        } while (!zG);
        return obj;
    }
}
