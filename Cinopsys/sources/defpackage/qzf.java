package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Collection;
import java.util.Iterator;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class qzf implements Parcelable, w5g, Set, RandomAccess, ed7 {
    public static final Parcelable.Creator<qzf> CREATOR = new e4b(1);
    public a6g q;

    public qzf() {
        eeb eebVar = eeb.v;
        a6g a6gVar = new a6g(xyf.h().g(), eebVar);
        if (xyf.b.get() != null) {
            a6gVar.b = new a6g(1L, eebVar);
        }
        this.q = a6gVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        int i;
        eeb eebVar;
        syf syfVarH;
        boolean zM;
        do {
            synchronized (ayc.t) {
                a6g a6gVar = (a6g) xyf.g(this.q, this);
                i = a6gVar.d;
                eebVar = a6gVar.c;
            }
            eebVar.getClass();
            eeb eebVarD = eebVar.d(obj);
            if (eebVarD.equals(eebVar)) {
                return false;
            }
            a6g a6gVar2 = this.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zM = ayc.m((a6g) xyf.w(a6gVar2, this, syfVarH), i, eebVarD);
            }
            xyf.l(syfVarH, this);
        } while (!zM);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        int i;
        eeb eebVar;
        syf syfVarH;
        boolean zM;
        do {
            synchronized (ayc.t) {
                a6g a6gVar = (a6g) xyf.g(this.q, this);
                i = a6gVar.d;
                eebVar = a6gVar.c;
            }
            eebVar.getClass();
            geb gebVar = new geb(eebVar);
            gebVar.addAll(collection);
            eeb eebVarD = gebVar.d();
            if (eebVarD.equals(eebVar)) {
                return false;
            }
            a6g a6gVar2 = this.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zM = ayc.m((a6g) xyf.w(a6gVar2, this, syfVarH), i, eebVarD);
            }
            xyf.l(syfVarH, this);
        } while (!zM);
        return true;
    }

    @Override // defpackage.w5g
    public final y5g b() {
        return this.q;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        syf syfVarH;
        a6g a6gVar = this.q;
        synchronized (xyf.d) {
            syfVarH = xyf.h();
            a6g a6gVar2 = (a6g) xyf.w(a6gVar, this, syfVarH);
            synchronized (ayc.t) {
                a6gVar2.c = eeb.v;
                a6gVar2.d++;
            }
        }
        xyf.l(syfVarH, this);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return ((a6g) xyf.s(this.q, this)).c.u.containsKey(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return ((a6g) xyf.s(this.q, this)).c.containsAll(collection);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.w5g
    public final void f(y5g y5gVar) {
        y5gVar.b = this.q;
        this.q = (a6g) y5gVar;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return ((a6g) xyf.s(this.q, this)).c.isEmpty();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new z5g(this, ((a6g) xyf.s(this.q, this)).c.iterator());
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        int i;
        eeb eebVar;
        syf syfVarH;
        boolean zM;
        do {
            synchronized (ayc.t) {
                a6g a6gVar = (a6g) xyf.g(this.q, this);
                i = a6gVar.d;
                eebVar = a6gVar.c;
            }
            eebVar.getClass();
            eeb eebVarF = eebVar.f(obj);
            if (eebVarF.equals(eebVar)) {
                return false;
            }
            a6g a6gVar2 = this.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zM = ayc.m((a6g) xyf.w(a6gVar2, this, syfVarH), i, eebVarF);
            }
            xyf.l(syfVarH, this);
        } while (!zM);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int i;
        eeb eebVar;
        syf syfVarH;
        boolean zM;
        do {
            synchronized (ayc.t) {
                a6g a6gVar = (a6g) xyf.g(this.q, this);
                i = a6gVar.d;
                eebVar = a6gVar.c;
            }
            eebVar.getClass();
            geb gebVar = new geb(eebVar);
            gebVar.removeAll(collection);
            eeb eebVarD = gebVar.d();
            if (eebVarD.equals(eebVar)) {
                return false;
            }
            a6g a6gVar2 = this.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zM = ayc.m((a6g) xyf.w(a6gVar2, this, syfVarH), i, eebVarD);
            }
            xyf.l(syfVarH, this);
        } while (!zM);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        int i;
        eeb eebVar;
        Object objJ;
        syf syfVarH;
        boolean zM;
        u2 u2Var = new u2(collection, (byte) 4);
        do {
            synchronized (ayc.t) {
                a6g a6gVar = (a6g) xyf.g(this.q, this);
                i = a6gVar.d;
                eebVar = a6gVar.c;
            }
            if (eebVar == null) {
                ds.r("No set to mutate");
                return false;
            }
            geb gebVar = new geb(eebVar);
            objJ = u2Var.j(gebVar);
            eeb eebVarD = gebVar.d();
            if (eebVarD.equals(eebVar)) {
                break;
            }
            a6g a6gVar2 = this.q;
            synchronized (xyf.d) {
                syfVarH = xyf.h();
                zM = ayc.m((a6g) xyf.w(a6gVar2, this, syfVarH), i, eebVarD);
            }
            xyf.l(syfVarH, this);
        } while (!zM);
        return ((Boolean) objJ).booleanValue();
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return ((a6g) xyf.s(this.q, this)).c.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return bki.b0(this);
    }

    public final String toString() {
        return "SnapshotStateSet(value=" + ((a6g) xyf.g(this.q, this)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        eeb eebVar = ((a6g) xyf.s(this.q, this)).c;
        parcel.writeInt(eebVar.b());
        Iterator it = eebVar.iterator();
        while (true) {
            ceb cebVar = (ceb) it;
            if (!cebVar.hasNext()) {
                return;
            } else {
                parcel.writeValue(cebVar.next());
            }
        }
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return bki.c0(this, objArr);
    }
}
