package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class mo0 extends xh2 {
    public final jo0 a;

    public mo0(jo0 jo0Var) {
        this.a = jo0Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof xh2)) {
            return false;
        }
        xh2 xh2Var = (xh2) obj;
        Object obj2 = wh2.q;
        if (obj2.equals(obj2)) {
            return this.a.equals(((mo0) xh2Var).a);
        }
        return false;
    }

    public final int hashCode() {
        return ((wh2.q.hashCode() ^ 1000003) * 1000003) ^ this.a.hashCode();
    }

    public final String toString() {
        return "ClientInfo{clientType=" + wh2.q + ", androidClientInfo=" + this.a + "}";
    }
}
