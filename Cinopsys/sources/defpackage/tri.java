package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tri extends dsi {
    public final esi a;
    public final dc0 b;

    public tri(esi esiVar, dc0 dc0Var) {
        esiVar.getClass();
        dc0Var.getClass();
        this.a = esiVar;
        this.b = dc0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tri)) {
            return false;
        }
        tri triVar = (tri) obj;
        return this.a == triVar.a && e77.i(this.b, triVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Available(updateType=" + this.a + ", updateDetails=" + this.b + ")";
    }
}
