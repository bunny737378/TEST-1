package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fbb {
    public final String a;
    public final String b;

    public fbb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fbb)) {
            return false;
        }
        fbb fbbVar = (fbb) obj;
        return this.a.equals(fbbVar.a) && this.b.equals(fbbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("Pending(state=", this.a, ", verifier=", this.b, ")");
    }
}
