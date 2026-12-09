package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r85 {
    public final f4 a;
    public final f4 b;

    public r85(f4 f4Var, f4 f4Var2) {
        this.a = f4Var;
        this.b = f4Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r85)) {
            return false;
        }
        r85 r85Var = (r85) obj;
        return this.a.equals(r85Var.a) && this.b.equals(r85Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "FestiveAccent(dark=" + this.a + ", light=" + this.b + ")";
    }
}
