package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class qu3 extends j5a {
    public final su3 d;

    public qu3(su3 su3Var) {
        super(nq3.b, su3Var.a, "dayOfWeekName");
        this.d = su3Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof qu3) && this.d.a.equals(((qu3) obj).d.a);
    }

    public final int hashCode() {
        return this.d.a.hashCode();
    }
}
