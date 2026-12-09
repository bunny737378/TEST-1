package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class nvk extends wuk {
    public final transient Object v;

    public nvk(Object obj) {
        this.v = obj;
    }

    @Override // defpackage.auk
    public final int b(Object[] objArr) {
        objArr[0] = this.v;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.v.equals(obj);
    }

    @Override // defpackage.wuk, defpackage.auk
    public final quk f() {
        return quk.q(this.v);
    }

    @Override // defpackage.wuk, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.v.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new zuk(this.v);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return lra.p("[", this.v.toString(), "]");
    }
}
