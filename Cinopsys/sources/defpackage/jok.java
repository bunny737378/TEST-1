package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jok extends bpk {
    public final transient int u;
    public final transient int v;
    public final /* synthetic */ bpk w;

    public jok(bpk bpkVar, int i, int i2) {
        this.w = bpkVar;
        this.u = i;
        this.v = i2;
    }

    @Override // defpackage.slk
    public final Object[] b() {
        return this.w.b();
    }

    @Override // defpackage.slk
    public final int d() {
        return this.w.d() + this.u;
    }

    @Override // defpackage.slk
    public final int e() {
        return this.w.d() + this.u + this.v;
    }

    @Override // java.util.List
    public final Object get(int i) {
        nal.L(i, this.v);
        return this.w.get(i + this.u);
    }

    @Override // defpackage.bpk, java.util.List
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final bpk subList(int i, int i2) {
        nal.N(i, i2, this.v);
        int i3 = this.u;
        return this.w.subList(i + i3, i2 + i3);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.v;
    }
}
