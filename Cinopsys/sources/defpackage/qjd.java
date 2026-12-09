package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class qjd implements Map.Entry {
    public final cla q;
    public final c88 t;
    public qjd u;
    public qjd v;

    public qjd(cla claVar, c88 c88Var) {
        this.q = claVar;
        this.t = c88Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qjd)) {
            return false;
        }
        qjd qjdVar = (qjd) obj;
        return this.q.equals(qjdVar.q) && this.t.equals(qjdVar.t);
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.q;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.t;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        return this.q.hashCode() ^ this.t.hashCode();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("An entry modification is not supported");
    }

    public final String toString() {
        return this.q + "=" + this.t;
    }
}
