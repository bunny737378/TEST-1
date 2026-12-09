package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class avk extends quk {
    public static final avk w = new avk(0, new Object[0]);
    public final transient Object[] u;
    public final transient int v;

    public avk(int i, Object[] objArr) {
        this.u = objArr;
        this.v = i;
    }

    @Override // defpackage.quk, defpackage.auk
    public final int b(Object[] objArr) {
        Object[] objArr2 = this.u;
        int i = this.v;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // defpackage.auk
    public final int d() {
        return this.v;
    }

    @Override // defpackage.auk
    public final int e() {
        return 0;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tl8.W(i, this.v);
        Object obj = this.u[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.auk
    public final boolean i() {
        return false;
    }

    @Override // defpackage.auk
    public final Object[] k() {
        return this.u;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.v;
    }
}
