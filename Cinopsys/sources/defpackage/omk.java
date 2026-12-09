package defpackage;

import j$.util.Collection;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class omk extends AbstractSet implements Collection {
    public final int q;
    public final /* synthetic */ pmk t;

    public omk(pmk pmkVar, int i) {
        this.t = pmkVar;
        this.q = i;
    }

    public final int b() {
        int i = this.q;
        if (i == -1) {
            return 0;
        }
        return this.t.t[i];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return Arrays.binarySearch(this.t.q, b(), d(), obj, this.q == -1 ? pmk.x : qmk.b) >= 0;
    }

    public final int d() {
        return this.t.t[this.q + 1];
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new olk(this, (byte) 1);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return d() - b();
    }
}
