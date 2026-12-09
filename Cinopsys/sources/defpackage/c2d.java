package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class c2d extends lx6 {
    public static final c2d v = new c2d(new Object[0]);
    public final transient Object[] u;

    public c2d(Object[] objArr) {
        this.u = objArr;
    }

    @Override // defpackage.lx6, defpackage.bx6
    public final int b(Object[] objArr) {
        System.arraycopy(this.u, 0, objArr, 0, 0);
        return 0;
    }

    @Override // defpackage.bx6
    public final Object[] d() {
        return this.u;
    }

    @Override // java.util.List
    public final Object get(int i) {
        p7b.I(i, 0);
        Object obj = this.u[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return 0;
    }
}
