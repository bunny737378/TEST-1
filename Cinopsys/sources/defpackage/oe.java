package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oe {
    public final ne a;
    public final Object b;

    public oe(ne neVar, Object obj) {
        this.a = neVar;
        this.b = obj;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof oe)) {
            return false;
        }
        oe oeVar = (oe) obj;
        return this.a.equals(oeVar.a) && e77.i(this.b, oeVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + this.a.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a.a + ", " + this.b + ')';
    }
}
