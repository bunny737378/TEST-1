package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e85 {
    public final g85 a;
    public final g66 b;
    public final c85 c;
    public final boolean d;

    public e85(g85 g85Var, g66 g66Var, c85 c85Var, int i) {
        c85Var = (i & 4) != 0 ? c85.q : c85Var;
        boolean z = (i & 16) != 0;
        g85Var.getClass();
        c85Var.getClass();
        this.a = g85Var;
        this.b = g66Var;
        this.c = c85Var;
        this.d = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e85)) {
            return false;
        }
        e85 e85Var = (e85) obj;
        return this.a == e85Var.a && this.b == e85Var.b && this.c == e85Var.c && this.d == e85Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + ((((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31) + 1231) * 31);
    }

    public final String toString() {
        return "FeatureGuide(feature=" + this.a + ", group=" + this.b + ", action=" + this.c + ", android=true, ios=" + this.d + ")";
    }
}
