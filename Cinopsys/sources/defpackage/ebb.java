package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ebb {
    public final wh9 a;
    public final String b;

    public ebb(wh9 wh9Var, String str) {
        wh9Var.getClass();
        str.getClass();
        this.a = wh9Var;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final wh9 b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ebb)) {
            return false;
        }
        ebb ebbVar = (ebb) obj;
        return this.a == ebbVar.a && e77.i(this.b, ebbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "PendingItemKey(mediaType=" + this.a + ", backendId=" + this.b + ")";
    }
}
