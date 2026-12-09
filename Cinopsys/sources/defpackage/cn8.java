package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cn8 {
    public final String a;
    public final String b;

    public cn8(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cn8)) {
            return false;
        }
        cn8 cn8Var = (cn8) obj;
        return this.a.equals(cn8Var.a) && this.b.equals(cn8Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("DiscussionPath(type=", this.a, ", id=", this.b, ")");
    }
}
