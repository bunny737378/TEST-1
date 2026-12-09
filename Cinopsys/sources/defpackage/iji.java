package defpackage;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public final class iji implements Serializable {
    public final Object q;
    public final Object t;
    public final Object u;

    public iji(Object obj, Object obj2, Object obj3) {
        this.q = obj;
        this.t = obj2;
        this.u = obj3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iji)) {
            return false;
        }
        iji ijiVar = (iji) obj;
        return e77.i(this.q, ijiVar.q) && e77.i(this.t, ijiVar.t) && e77.i(this.u, ijiVar.u);
    }

    public final int hashCode() {
        Object obj = this.q;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.t;
        int iHashCode2 = (iHashCode + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Object obj3 = this.u;
        return iHashCode2 + (obj3 != null ? obj3.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.q + ", " + this.t + ", " + this.u + ')';
    }
}
