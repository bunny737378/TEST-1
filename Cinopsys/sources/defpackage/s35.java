package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class s35 implements Map.Entry, zc7 {
    public final ms7 q;
    public final rs7 t;
    public s35 u;
    public s35 v;
    public boolean w;

    public s35(ms7 ms7Var, rs7 rs7Var) {
        this.q = ms7Var;
        this.t = rs7Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s35) {
            s35 s35Var = (s35) obj;
            return this.q.equals(s35Var.q) && this.t == s35Var.t;
        }
        return false;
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
        return this.t.hashCode() + (this.q.hashCode() * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.q + ", value=" + this.t + ")";
    }
}
