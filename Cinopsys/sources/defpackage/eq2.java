package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eq2 {
    public final wh9 a;
    public final String b;

    public eq2(wh9 wh9Var, String str) {
        this.a = wh9Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eq2)) {
            return false;
        }
        eq2 eq2Var = (eq2) obj;
        return this.a == eq2Var.a && e77.i(this.b, eq2Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "CommentPosterArt(type=" + this.a + ", backendId=" + this.b + ")";
    }
}
