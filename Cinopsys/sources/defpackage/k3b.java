package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class k3b implements Serializable {
    public final Object q;
    public final Object t;

    public k3b(Object obj, Object obj2) {
        this.q = obj;
        this.t = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k3b)) {
            return false;
        }
        k3b k3bVar = (k3b) obj;
        return e77.i(this.q, k3bVar.q) && e77.i(this.t, k3bVar.t);
    }

    public final int hashCode() {
        Object obj = this.q;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.t;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.q + ", " + this.t + ')';
    }
}
