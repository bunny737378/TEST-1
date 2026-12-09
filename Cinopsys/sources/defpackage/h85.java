package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h85 {
    public final jw6 a;
    public final int b;

    public h85(jw6 jw6Var, int i) {
        jw6Var.getClass();
        this.a = jw6Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h85)) {
            return false;
        }
        h85 h85Var = (h85) obj;
        return e77.i(this.a, h85Var.a) && this.b == h85Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FeatureItem(icon=" + this.a + ", label=" + this.b + ")";
    }
}
