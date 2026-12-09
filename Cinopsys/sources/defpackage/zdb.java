package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class zdb extends q3 implements sx6 {
    public final vdb q;

    public zdb(vdb vdbVar) {
        this.q = vdbVar;
    }

    @Override // defpackage.k0
    public final int b() {
        return this.q.u.c();
    }

    @Override // defpackage.k0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        return yg7.C(this.q, (Map.Entry) obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new aeb(this.q);
    }
}
