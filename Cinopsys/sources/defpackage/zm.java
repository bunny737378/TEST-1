package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zm {
    public final yk6 a;

    public zm(yk6 yk6Var) {
        this.a = yk6Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof zm) && e77.i(this.a, ((zm) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Value(alignmentLine=" + this.a + ")";
    }
}
