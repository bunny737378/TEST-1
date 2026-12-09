package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tx9 implements uc2 {
    public static final sx9 Companion = new sx9();
    public final String a;
    public final Boolean b;

    public /* synthetic */ tx9(int i, Boolean bool, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, rx9.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tx9)) {
            return false;
        }
        tx9 tx9Var = (tx9) obj;
        return e77.i(this.a, tx9Var.a) && e77.i(this.b, tx9Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        return iHashCode + (bool == null ? 0 : bool.hashCode());
    }

    public final String toString() {
        return "MovieDetailKey(backendId=" + this.a + ", isAnime=" + this.b + ")";
    }

    public tx9(String str, Boolean bool) {
        str.getClass();
        this.a = str;
        this.b = bool;
    }
}
