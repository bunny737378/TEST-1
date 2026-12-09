package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class dna extends wr9 {
    public final gt5 q;

    public dna(gt5 gt5Var) {
        this.q = gt5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        ena enaVar = new ena();
        enaVar.G = this.q;
        enaVar.H = true;
        return enaVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ena enaVar = (ena) rr9Var;
        gt5 gt5Var = enaVar.G;
        gt5 gt5Var2 = this.q;
        if (gt5Var != gt5Var2 || !enaVar.H) {
            rn3.S(enaVar).Y(false);
        }
        enaVar.G = gt5Var2;
        enaVar.H = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        dna dnaVar = obj instanceof dna ? (dna) obj : null;
        return dnaVar != null && this.q == dnaVar.q;
    }

    public final int hashCode() {
        return (this.q.hashCode() * 31) + 1231;
    }

    public final String toString() {
        return "OffsetPxModifier(offset=" + this.q + ", rtlAware=true)";
    }
}
