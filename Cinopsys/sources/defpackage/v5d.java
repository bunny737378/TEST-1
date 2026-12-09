package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class v5d {
    public final u86 a;
    public final float b;
    public final long c;
    public final long d;
    public final float e;
    public final long f;

    public v5d(u86 u86Var, float f, long j, long j2, float f2, long j3) {
        this.a = u86Var;
        this.b = f;
        this.c = j;
        this.d = j2;
        this.e = f2;
        this.f = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v5d)) {
            return false;
        }
        v5d v5dVar = (v5d) obj;
        return e77.i(this.a, v5dVar.a) && Float.compare(this.b, v5dVar.b) == 0 && ysf.a(this.c, v5dVar.c) && rma.c(this.d, v5dVar.d) && Float.compare(this.e, v5dVar.e) == 0 && ili.a(this.f, v5dVar.f);
    }

    public final int hashCode() {
        u86 u86Var = this.a;
        return Long.hashCode(this.f) + fk2.b(this.e, bjb.d(bjb.d(fk2.b(this.b, (u86Var == null ? 0 : u86Var.hashCode()) * 31, 31), 31, this.c), 31, this.d), 31);
    }

    public final String toString() {
        String strE = ysf.e(this.c);
        String strK = rma.k(this.d);
        String strI = wl2.i(this.f);
        StringBuilder sb = new StringBuilder("InputCaptureKey(inputSnapshot=");
        sb.append(this.a);
        sb.append(", scaleFactor=");
        sb.append(this.b);
        sb.append(", layerSize=");
        tb2.A(sb, strE, ", layerOffset=", strK, ", blurRadiusPx=");
        sb.append(this.e);
        sb.append(", backgroundColor=");
        sb.append(strI);
        sb.append(")");
        return sb.toString();
    }
}
