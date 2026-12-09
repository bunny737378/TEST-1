package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ap5 implements ep5 {
    public final yo5 a;

    public ap5(yo5 yo5Var) {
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
        return (obj instanceof ap5) && e77.i(this.a, ((ap5) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Done(ran=" + this.a + ")";
    }
}
