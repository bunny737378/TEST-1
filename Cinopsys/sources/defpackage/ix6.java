package defpackage;

import java.util.Iterator;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class ix6 extends lx6 {
    public final transient int u;
    public final transient int v;
    public final /* synthetic */ lx6 w;

    public ix6(lx6 lx6Var, int i, int i2) {
        this.w = lx6Var;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.bx6
    public final Object[] d() {
        return this.w.d();
    }

    @Override // defpackage.bx6
    public final int e() {
        return this.w.f() + this.u + this.v;
    }

    @Override // defpackage.bx6
    public final int f() {
        return this.w.f() + this.u;
    }

    @Override // java.util.List
    public final Object get(int i) {
        p7b.I(i, this.v);
        return this.w.get(i + this.u);
    }

    @Override // defpackage.lx6, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // defpackage.lx6, java.util.List
    /* JADX INFO: renamed from: k */
    public final lx6 subList(int i, int i2) {
        p7b.J(i, i2, this.v);
        int i3 = this.u;
        return this.w.subList(i + i3, i2 + i3);
    }

    @Override // defpackage.lx6, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.v;
    }

    @Override // defpackage.lx6, java.util.List
    public final /* bridge */ /* synthetic */ ListIterator listIterator(int i) {
        return listIterator(i);
    }
}
