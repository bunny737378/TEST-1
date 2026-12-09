package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class hx6 extends nx6 {
    public final transient int u;
    public final transient int v;
    public final /* synthetic */ nx6 w;

    public hx6(nx6 nx6Var, int i, int i2) {
        this.w = nx6Var;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.cx6
    public final Object[] e() {
        return this.w.e();
    }

    @Override // defpackage.cx6
    public final int f() {
        return this.w.i() + this.u + this.v;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qgl.u(i, this.v);
        return this.w.get(i + this.u);
    }

    @Override // defpackage.cx6
    public final int i() {
        return this.w.i() + this.u;
    }

    @Override // defpackage.nx6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.nx6, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // defpackage.nx6, java.util.List
    /* JADX INFO: renamed from: r */
    public final nx6 subList(int i, int i2) {
        qgl.A(i, i2, this.v);
        int i3 = this.u;
        return this.w.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.v;
    }

    @Override // defpackage.nx6, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
