package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d45 {
    public final String a;
    public final wh9 b;

    public d45(wh9 wh9Var, String str) {
        str.getClass();
        wh9Var.getClass();
        this.a = str;
        this.b = wh9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d45)) {
            return false;
        }
        d45 d45Var = (d45) obj;
        return e77.i(this.a, d45Var.a) && this.b == d45Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FavouritedOnDay(backendId=" + this.a + ", mediaType=" + this.b + ")";
    }
}
