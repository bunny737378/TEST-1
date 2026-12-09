package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cu9 {
    public final String a;
    public final int b;

    public cu9(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cu9)) {
            return false;
        }
        cu9 cu9Var = (cu9) obj;
        return e77.i(this.a, cu9Var.a) && this.b == cu9Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("LongestMovie(title=", this.a, ", runtime=", this.b, ")");
    }
}
