package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xq0 extends m9a {
    public final l9a a;
    public final k9a b;

    public xq0(l9a l9aVar, k9a k9aVar) {
        this.a = l9aVar;
        this.b = k9aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof m9a) {
            m9a m9aVar = (m9a) obj;
            l9a l9aVar = this.a;
            if (l9aVar != null ? l9aVar.equals(((xq0) m9aVar).a) : ((xq0) m9aVar).a == null) {
                k9a k9aVar = this.b;
                xq0 xq0Var = (xq0) m9aVar;
                if (k9aVar != null ? k9aVar.equals(xq0Var.b) : xq0Var.b == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        l9a l9aVar = this.a;
        int iHashCode = ((l9aVar == null ? 0 : l9aVar.hashCode()) ^ 1000003) * 1000003;
        k9a k9aVar = this.b;
        return iHashCode ^ (k9aVar != null ? k9aVar.hashCode() : 0);
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
