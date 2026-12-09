package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class u1g implements n13, Iterable, zc7 {
    public final zuf q;
    public final int t;
    public final m2d u;

    public u1g(zuf zufVar, int i, wu5 wu5Var, m2d m2dVar) {
        this.q = zufVar;
        this.t = i;
        this.u = m2dVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u1g)) {
            return false;
        }
        u1g u1gVar = (u1g) obj;
        return u1gVar.t == this.t && u1gVar.q == this.q && u1gVar.u.equals(this.u);
    }

    public final int hashCode() {
        return this.u.hashCode() + ((this.q.hashCode() + (this.t * 31)) * 31);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new t1g(this.q, this.t, null, this.u);
    }
}
