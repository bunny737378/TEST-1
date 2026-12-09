package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gu9 {
    public final String a;
    public final String b;

    public gu9(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gu9)) {
            return false;
        }
        gu9 gu9Var = (gu9) obj;
        return e77.i(this.a, gu9Var.a) && e77.i(this.b, gu9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("MovieWatchedAt(backendId=", this.a, ", watchedAt=", this.b, ")");
    }
}
