package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class sma extends wr9 {
    public final float q;
    public final float t;
    public final boolean u;

    public sma(float f, float f2, boolean z) {
        this.q = f;
        this.t = f2;
        this.u = z;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        bna bnaVar = new bna();
        bnaVar.G = this.q;
        bnaVar.H = this.t;
        bnaVar.I = this.u;
        return bnaVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        bna bnaVar = (bna) rr9Var;
        float f = bnaVar.G;
        float f2 = this.q;
        boolean zC = cf4.c(f, f2);
        float f3 = this.t;
        boolean z = this.u;
        if (!zC || !cf4.c(bnaVar.H, f3) || bnaVar.I != z) {
            rn3.S(bnaVar).Y(false);
        }
        bnaVar.G = f2;
        bnaVar.H = f3;
        bnaVar.I = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        sma smaVar = obj instanceof sma ? (sma) obj : null;
        return smaVar != null && cf4.c(this.q, smaVar.q) && cf4.c(this.t, smaVar.t) && this.u == smaVar.u;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.u) + fk2.b(this.t, Float.hashCode(this.q) * 31, 31);
    }

    public final String toString() {
        return lra.r(tb2.t("OffsetModifierElement(x=", cf4.d(this.q), ", y=", cf4.d(this.t), ", rtlAware="), this.u, ")");
    }
}
