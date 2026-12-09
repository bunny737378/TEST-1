package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j96 {
    public final ea6 a;
    public final da6 b;
    public final aa6 c;

    public j96(ea6 ea6Var, da6 da6Var, int i) {
        da6Var = (i & 2) != 0 ? ca6.a : da6Var;
        ea6Var.getClass();
        da6Var.getClass();
        this.a = ea6Var;
        this.b = da6Var;
        this.c = z96.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j96)) {
            return false;
        }
        j96 j96Var = (j96) obj;
        return e77.i(this.a, j96Var.a) && this.b.equals(j96Var.b) && this.c.equals(j96Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Sources(state=" + this.a + ", selection=" + this.b + ", retention=" + this.c + ")";
    }
}
