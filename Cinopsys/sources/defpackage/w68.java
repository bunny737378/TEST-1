package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w68 {
    public final int a;
    public final wh9 b;

    public w68(int i, wh9 wh9Var) {
        wh9Var.getClass();
        this.a = i;
        this.b = wh9Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w68)) {
            return false;
        }
        w68 w68Var = (w68) obj;
        return this.a == w68Var.a && this.b == w68Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "ListTitleRef(tmdbId=" + this.a + ", mediaType=" + this.b + ")";
    }
}
