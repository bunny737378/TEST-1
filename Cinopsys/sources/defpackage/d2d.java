package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class d2d extends nx6 {
    public static final d2d w = new d2d(0, new Object[0]);
    public final transient Object[] u;
    public final transient int v;

    public d2d(int i, Object[] objArr) {
        this.u = objArr;
        this.v = i;
    }

    @Override // defpackage.nx6, defpackage.cx6
    public final int d(Object[] objArr) {
        Object[] objArr2 = this.u;
        int i = this.v;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.cx6
    public final Object[] e() {
        return this.u;
    }

    @Override // defpackage.cx6
    public final int f() {
        return this.v;
    }

    @Override // java.util.List
    public final Object get(int i) {
        qgl.u(i, this.v);
        Object obj = this.u[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.cx6
    public final int i() {
        return 0;
    }

    @Override // defpackage.cx6
    public final boolean k() {
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.v;
    }
}
