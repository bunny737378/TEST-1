package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class qsf extends rx6 {
    public final transient Object v;

    public qsf(Object obj) {
        obj.getClass();
        this.v = obj;
    }

    @Override // defpackage.rx6, defpackage.cx6
    public final nx6 b() {
        fx6 fx6Var = nx6.t;
        Object[] objArr = {this.v};
        zsk.p(1, objArr);
        return nx6.m(1, objArr);
    }

    @Override // defpackage.cx6, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.v.equals(obj);
    }

    @Override // defpackage.cx6
    public final int d(Object[] objArr) {
        objArr[0] = this.v;
        return 1;
    }

    @Override // defpackage.rx6, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.v.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return lt4.M(this.v);
    }

    @Override // defpackage.cx6
    public final boolean k() {
        return false;
    }

    @Override // defpackage.cx6
    /* JADX INFO: renamed from: l */
    public final npi iterator() {
        return lt4.M(this.v);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return "[" + this.v.toString() + ']';
    }
}
