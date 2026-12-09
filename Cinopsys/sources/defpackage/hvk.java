package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class hvk extends quk {
    public final transient Object[] u;
    public final transient boolean v;
    public final transient int w;

    /* JADX WARN: Multi-variable type inference failed */
    public hvk(Object[] objArr, int i, int i2) {
        this.u = objArr;
        this.v = i;
        this.w = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tl8.W(i, this.w);
        Object obj = this.u[(i << 1) + (this.v ? 1 : 0)];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // defpackage.auk
    public final boolean i() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.w;
    }
}
