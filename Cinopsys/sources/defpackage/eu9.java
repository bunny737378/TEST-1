package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class eu9 {
    public final String a;
    public final int b;

    public eu9(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eu9)) {
            return false;
        }
        eu9 eu9Var = (eu9) obj;
        return e77.i(this.a, eu9Var.a) && this.b == eu9Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("MoviePlays(backendId=", this.a, ", plays=", this.b, ")");
    }
}
