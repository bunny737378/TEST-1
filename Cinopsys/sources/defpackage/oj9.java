package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oj9 implements pj9 {
    public final ne6 a;

    public oj9(ne6 ne6Var) {
        ne6Var.getClass();
        this.a = ne6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oj9) && e77.i(this.a, ((oj9) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Single(play=" + this.a + ")";
    }
}
