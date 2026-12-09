package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a23 implements nwi {
    public final gt5 a;

    public a23(gt5 gt5Var) {
        this.a = gt5Var;
    }

    @Override // defpackage.nwi
    public final Object a(scb scbVar) {
        return this.a.j(scbVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a23) && e77.i(this.a, ((a23) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + this.a + ")";
    }
}
