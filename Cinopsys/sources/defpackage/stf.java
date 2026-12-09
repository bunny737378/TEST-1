package defpackage;

/* JADX INFO: loaded from: classes.dex */
final class stf extends wr9 {
    public final float q;
    public final float t;
    public final float u;
    public final float v;
    public final boolean w;

    public /* synthetic */ stf(float f, float f2, float f3, float f4, boolean z, int i) {
        this((i & 1) != 0 ? Float.NaN : f, (i & 2) != 0 ? Float.NaN : f2, (i & 4) != 0 ? Float.NaN : f3, (i & 8) != 0 ? Float.NaN : f4, z);
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        xtf xtfVar = new xtf();
        xtfVar.G = this.q;
        xtfVar.H = this.t;
        xtfVar.I = this.u;
        xtfVar.J = this.v;
        xtfVar.K = this.w;
        return xtfVar;
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        xtf xtfVar = (xtf) rr9Var;
        xtfVar.G = this.q;
        xtfVar.H = this.t;
        xtfVar.I = this.u;
        xtfVar.J = this.v;
        xtfVar.K = this.w;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof stf)) {
            return false;
        }
        stf stfVar = (stf) obj;
        return cf4.c(this.q, stfVar.q) && cf4.c(this.t, stfVar.t) && cf4.c(this.u, stfVar.u) && cf4.c(this.v, stfVar.v) && this.w == stfVar.w;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.w) + fk2.b(this.v, fk2.b(this.u, fk2.b(this.t, Float.hashCode(this.q) * 31, 31), 31), 31);
    }

    public stf(float f, float f2, float f3, float f4, boolean z) {
        this.q = f;
        this.t = f2;
        this.u = f3;
        this.v = f4;
        this.w = z;
    }
}
