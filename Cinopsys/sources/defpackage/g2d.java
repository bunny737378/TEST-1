package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class g2d extends rx6 {
    public final transient i2d v;
    public final transient h2d w;

    public g2d(i2d i2dVar, h2d h2dVar) {
        this.v = i2dVar;
        this.w = h2dVar;
    }

    @Override // defpackage.rx6, defpackage.cx6
    public final nx6 b() {
        return this.w;
    }

    @Override // defpackage.cx6, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.v.get(obj) != null;
    }

    @Override // defpackage.cx6
    public final int d(Object[] objArr) {
        return this.w.d(objArr);
    }

    @Override // defpackage.cx6
    public final boolean k() {
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: l */
    public final npi iterator() {
        return this.w.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.v.v;
    }
}
