package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class fdb extends t2 {
    public final /* synthetic */ byte q;
    public final s2 t;

    public /* synthetic */ fdb(s2 s2Var, byte b) {
        this.q = b;
        this.t = s2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        switch (this.q) {
            case 0:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
            default:
                ((Map.Entry) obj).getClass();
                throw new UnsupportedOperationException();
        }
    }

    @Override // defpackage.t2
    public final int b() {
        switch (this.q) {
            case 0:
                return ((bdb) this.t).c();
            default:
                return ((wdb) this.t).c();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        switch (this.q) {
            case 0:
                ((bdb) this.t).clear();
                break;
            default:
                ((wdb) this.t).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        byte b = this.q;
        s2 s2Var = this.t;
        switch (b) {
            case 0:
                return yg7.C((bdb) s2Var, entry);
            default:
                return yg7.C((wdb) s2Var, entry);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        switch (this.q) {
            case 0:
                return new hdb((bdb) this.t);
            default:
                return new xdb((wdb) this.t, (byte) 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        byte b = this.q;
        s2 s2Var = this.t;
        switch (b) {
            case 0:
                return ((bdb) s2Var).remove(entry.getKey(), entry.getValue());
            default:
                return ((wdb) s2Var).remove(entry.getKey(), entry.getValue());
        }
    }
}
