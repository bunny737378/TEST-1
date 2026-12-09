package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nhc extends wr9 {
    public final boolean q;
    public final et5 t;
    public final boolean u;
    public final whc v;
    public final float w;

    public nhc(boolean z, et5 et5Var, boolean z2, whc whcVar, float f) {
        this.q = z;
        this.t = et5Var;
        this.u = z2;
        this.v = whcVar;
        this.w = f;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new thc(this.q, this.t, this.u, this.v, this.w);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        thc thcVar = (thc) rr9Var;
        thcVar.J = this.t;
        thcVar.K = this.u;
        thcVar.L = this.v;
        thcVar.M = this.w;
        boolean z = thcVar.I;
        boolean z2 = this.q;
        if (z != z2) {
            thcVar.I = z2;
            i53.A(thcVar.h1(), null, null, new k62(thcVar, null, (byte) 10), 3);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nhc)) {
            return false;
        }
        nhc nhcVar = (nhc) obj;
        return this.q == nhcVar.q && this.u == nhcVar.u && this.t == nhcVar.t && e77.i(this.v, nhcVar.v) && cf4.c(this.w, nhcVar.w);
    }

    public final int hashCode() {
        return Float.hashCode(this.w) + ((this.v.hashCode() + fk2.c(tb2.d(Boolean.hashCode(this.q) * 31, 31, this.u), 31, this.t)) * 31);
    }
}
