package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class gx6 extends nx6 {
    public final transient nx6 u;

    public gx6(nx6 nx6Var) {
        this.u = nx6Var;
    }

    @Override // defpackage.nx6, defpackage.cx6, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.u.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        nx6 nx6Var = this.u;
        qgl.u(i, nx6Var.size());
        return nx6Var.get((nx6Var.size() - 1) - i);
    }

    @Override // defpackage.nx6, java.util.List
    public final int indexOf(Object obj) {
        nx6 nx6Var = this.u;
        int iLastIndexOf = nx6Var.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return (nx6Var.size() - 1) - iLastIndexOf;
        }
        return -1;
    }

    @Override // defpackage.nx6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.cx6
    public final boolean k() {
        return this.u.k();
    }

    @Override // defpackage.nx6, java.util.List
    public final int lastIndexOf(Object obj) {
        nx6 nx6Var = this.u;
        int iIndexOf = nx6Var.indexOf(obj);
        if (iIndexOf >= 0) {
            return (nx6Var.size() - 1) - iIndexOf;
        }
        return -1;
    }

    @Override // defpackage.nx6, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.nx6
    public final nx6 q() {
        return this.u;
    }

    @Override // defpackage.nx6, java.util.List
    /* JADX INFO: renamed from: r */
    public final nx6 subList(int i, int i2) {
        nx6 nx6Var = this.u;
        qgl.A(i, i2, nx6Var.size());
        return nx6Var.subList(nx6Var.size() - i2, nx6Var.size() - i).q();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.u.size();
    }

    @Override // defpackage.nx6, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
