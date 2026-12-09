package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kw6 {
    public final jw6 a;
    public final int b;

    public kw6(jw6 jw6Var, int i) {
        this.a = jw6Var;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kw6)) {
            return false;
        }
        kw6 kw6Var = (kw6) obj;
        return this.a.equals(kw6Var.a) && this.b == kw6Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ImageVectorEntry(imageVector=" + this.a + ", configFlags=" + this.b + ")";
    }
}
