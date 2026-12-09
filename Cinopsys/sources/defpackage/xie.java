package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xie extends wr9 {
    public final float q;
    public final fje t;
    public final boolean u;
    public final long v;
    public final long w;

    public xie(float f, fje fjeVar, boolean z, long j, long j2) {
        this.q = f;
        this.t = fjeVar;
        this.u = z;
        this.v = j;
        this.w = j2;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new dj1(new njc(this, (byte) 17));
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        dj1 dj1Var = (dj1) rr9Var;
        njc njcVar = new njc(this, (byte) 17);
        dj1Var.G = njcVar;
        bf3.h0(dj1Var, njcVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xie)) {
            return false;
        }
        xie xieVar = (xie) obj;
        return cf4.c(this.q, xieVar.q) && e77.i(this.t, xieVar.t) && this.u == xieVar.u && ili.a(this.v, xieVar.v) && ili.a(this.w, xieVar.w);
    }

    public final int hashCode() {
        return Long.hashCode(this.w) + bjb.d(tb2.d((this.t.hashCode() + (Float.hashCode(this.q) * 31)) * 31, 31, this.u), 31, this.v);
    }

    public final String toString() {
        String strD = cf4.d(this.q);
        String strI = wl2.i(this.v);
        String strI2 = wl2.i(this.w);
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append(strD);
        sb.append(", shape=");
        sb.append(this.t);
        sb.append(", clip=");
        bjb.A(", ambientColor=", strI, ", spotColor=", sb, this.u);
        return tb2.q(sb, strI2, ")");
    }
}
