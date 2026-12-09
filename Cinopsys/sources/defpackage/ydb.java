package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class ydb implements Iterator, zc7 {
    public Object q;
    public final wdb t;
    public Object u;
    public boolean v;
    public int w;
    public int x;

    public ydb(Object obj, wdb wdbVar) {
        wdbVar.getClass();
        this.q = obj;
        this.t = wdbVar;
        this.u = akd.D;
        this.w = wdbVar.v.x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final bw7 next() {
        wdb wdbVar = this.t;
        if (wdbVar.v.x != this.w) {
            ds.f();
            return null;
        }
        if (!hasNext()) {
            w46.b();
            return null;
        }
        Object obj = this.q;
        this.u = obj;
        this.v = true;
        this.x++;
        V v = wdbVar.v.get(obj);
        if (v != 0) {
            bw7 bw7Var = (bw7) v;
            this.q = bw7Var.c;
            return bw7Var;
        }
        throw new ConcurrentModificationException("Hash code of a key (" + this.q + ") has changed after it was added to the persistent map.");
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.x < this.t.c();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.v) {
            w46.q();
            return;
        }
        Object obj = this.u;
        wdb wdbVar = this.t;
        bki.g(wdbVar).remove(obj);
        this.u = null;
        this.v = false;
        this.w = wdbVar.v.x;
        this.x--;
    }
}
