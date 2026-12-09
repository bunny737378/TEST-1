package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class mqk extends bpk {
    public static final mqk w = new mqk(0, new Object[0]);
    public final transient Object[] u;
    public final transient int v;

    public mqk(int i, Object[] objArr) {
        this.u = objArr;
        this.v = i;
    }

    @Override // defpackage.slk
    public final Object[] b() {
        return this.u;
    }

    @Override // defpackage.slk
    public final int d() {
        return 0;
    }

    @Override // defpackage.slk
    public final int e() {
        return this.v;
    }

    @Override // defpackage.bpk, defpackage.slk
    public final int f(Object[] objArr) {
        Object[] objArr2 = this.u;
        int i = this.v;
        System.arraycopy(objArr2, 0, objArr, 0, i);
        return i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nal.L(i, this.v);
        Object obj = this.u[i];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.v;
    }
}
