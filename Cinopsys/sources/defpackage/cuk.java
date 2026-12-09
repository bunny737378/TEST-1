package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cuk extends quk {
    public final transient int u;
    public final transient int v;
    public final /* synthetic */ quk w;

    public cuk(quk qukVar, int i, int i2) {
        this.w = qukVar;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.auk
    public final int d() {
        return this.w.e() + this.u + this.v;
    }

    @Override // defpackage.auk
    public final int e() {
        return this.w.e() + this.u;
    }

    @Override // java.util.List
    public final Object get(int i) {
        tl8.W(i, this.v);
        return this.w.get(i + this.u);
    }

    @Override // defpackage.auk
    public final boolean i() {
        return true;
    }

    @Override // defpackage.auk
    public final Object[] k() {
        return this.w.k();
    }

    @Override // defpackage.quk, java.util.List
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public final quk subList(int i, int i2) {
        tl8.a0(i, i2, this.v);
        int i3 = this.u;
        return this.w.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.v;
    }
}
