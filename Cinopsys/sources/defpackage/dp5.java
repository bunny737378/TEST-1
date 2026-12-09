package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dp5 implements ep5 {
    public final yo5 a;

    public dp5(yo5 yo5Var) {
        yo5Var.getClass();
        this.a = yo5Var;
    }

    @Override // defpackage.ep5
    public final yo5 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dp5) && e77.i(this.a, ((dp5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "SeedAnyway(ran=" + this.a + ")";
    }
}
