package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class re0 implements Iterator, Map.Entry {
    public int q;
    public int t = -1;
    public boolean u;
    public final /* synthetic */ ve0 v;

    public re0(ve0 ve0Var) {
        this.v = ve0Var;
        this.q = ve0Var.u - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.u) {
            ds.r("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.t;
            ve0 ve0Var = this.v;
            if (e77.i(key, ve0Var.f(i)) && e77.i(entry.getValue(), ve0Var.j(this.t))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.u) {
            return this.v.f(this.t);
        }
        ds.r("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.u) {
            return this.v.j(this.t);
        }
        ds.r("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t < this.q;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.u) {
            ds.r("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.t;
        ve0 ve0Var = this.v;
        Object objF = ve0Var.f(i);
        Object objJ = ve0Var.j(this.t);
        return (objF == null ? 0 : objF.hashCode()) ^ (objJ != null ? objJ.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        this.t++;
        this.u = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.u) {
            w46.q();
            return;
        }
        this.v.g(this.t);
        this.t--;
        this.q--;
        this.u = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.u) {
            return this.v.h(this.t, obj);
        }
        ds.r("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return lra.p(String.valueOf(getKey()), "=", String.valueOf(getValue()));
    }
}
