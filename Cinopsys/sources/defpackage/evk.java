package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class evk extends wuk {
    public final transient i2d v;
    public final transient hvk w;

    public evk(i2d i2dVar, hvk hvkVar) {
        this.v = i2dVar;
        this.w = hvkVar;
    }

    @Override // defpackage.auk
    public final int b(Object[] objArr) {
        return this.w.b(objArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.v.get(obj) != null;
    }

    @Override // defpackage.wuk, defpackage.auk
    public final quk f() {
        return this.w;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return this.w.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.v.v;
    }
}
