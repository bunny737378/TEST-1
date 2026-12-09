package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i16 {
    public final float a;
    public final long b;
    public final long c;
    public final u86 d;
    public final long e;
    public final j16 f = new j16(true, this);

    public i16(float f, long j, long j2, u86 u86Var, long j3) {
        this.a = f;
        this.b = j;
        this.c = j2;
        this.d = u86Var;
        this.e = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i16)) {
            return false;
        }
        i16 i16Var = (i16) obj;
        return Float.compare(this.a, i16Var.a) == 0 && ysf.a(this.b, i16Var.b) && rma.c(this.c, i16Var.c) && this.d.equals(i16Var.d) && ili.a(this.e, i16Var.e);
    }

    public final int hashCode() {
        return bjb.d((this.d.hashCode() + bjb.d(bjb.d(Float.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31, 31, this.e);
    }

    public final String toString() {
        String strE = ysf.e(this.b);
        String strK = rma.k(this.c);
        String strI = wl2.i(this.e);
        StringBuilder sb = new StringBuilder("GlassRuntimeSourceSnapshot(captureScale=");
        sb.append(this.a);
        sb.append(", layerSize=");
        sb.append(strE);
        sb.append(", layerOffset=");
        sb.append(strK);
        sb.append(", inputSnapshot=");
        sb.append(this.d);
        sb.append(", backgroundColor=");
        return tb2.q(sb, strI, ", mergedBackground=null)");
    }
}
