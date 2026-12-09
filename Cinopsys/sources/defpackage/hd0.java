package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hd0 {
    public final ed0 a;
    public final String b;
    public final mx6 c;

    public hd0(ed0 ed0Var, String str, mx6 mx6Var) {
        mx6Var.getClass();
        this.a = ed0Var;
        this.b = str;
        this.c = mx6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd0)) {
            return false;
        }
        hd0 hd0Var = (hd0) obj;
        return this.a == hd0Var.a && e77.i(this.b, hd0Var.b) && e77.i(this.c, hd0Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "ApplyPrompt(kind=" + this.a + ", image=" + this.b + ", rows=" + this.c + ")";
    }
}
