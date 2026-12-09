package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class m5d {
    public final u86 a;
    public final float b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public m5d(u86 u86Var, float f, long j, long j2, long j3, long j4) {
        this.a = u86Var;
        this.b = f;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m5d)) {
            return false;
        }
        m5d m5dVar = (m5d) obj;
        return e77.i(this.a, m5dVar.a) && Float.compare(this.b, m5dVar.b) == 0 && ysf.a(this.c, m5dVar.c) && this.d == m5dVar.d && rma.c(this.e, m5dVar.e) && ili.a(this.f, m5dVar.f);
    }

    public final int hashCode() {
        u86 u86Var = this.a;
        return Long.hashCode(this.f) + bjb.d(bjb.d(bjb.d(fk2.b(this.b, (u86Var == null ? 0 : u86Var.hashCode()) * 31, 31), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        String strE = ysf.e(this.c);
        String strA = ynd.a(this.d);
        String strK = rma.k(this.e);
        String strI = wl2.i(this.f);
        StringBuilder sb = new StringBuilder("InputCaptureKey(inputSnapshot=");
        sb.append(this.a);
        sb.append(", scaleFactor=");
        sb.append(this.b);
        sb.append(", scaledLayerSize=");
        tb2.A(sb, strE, ", captureScale=", strA, ", layerOffset=");
        return cg5.r(sb, strK, ", backgroundColor=", strI, ")");
    }
}
