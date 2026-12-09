package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ghd {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    static {
        ayc.j(0.0f, 0.0f, 0.0f, 0.0f, 0L);
    }

    public ghd(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ghd)) {
            return false;
        }
        ghd ghdVar = (ghd) obj;
        return Float.compare(this.a, ghdVar.a) == 0 && Float.compare(this.b, ghdVar.b) == 0 && Float.compare(this.c, ghdVar.c) == 0 && Float.compare(this.d, ghdVar.d) == 0 && bn1.B(this.e, ghdVar.e) && bn1.B(this.f, ghdVar.f) && bn1.B(this.g, ghdVar.g) && bn1.B(this.h, ghdVar.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + bjb.d(bjb.d(bjb.d(fk2.b(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String strF0 = as4.f0(this.a);
        String strF1 = as4.f0(this.b);
        String strF2 = as4.f0(this.c);
        String strF3 = as4.f0(this.d);
        StringBuilder sb = new StringBuilder();
        sb.append(strF0);
        sb.append(", ");
        sb.append(strF1);
        sb.append(", ");
        sb.append(strF2);
        String strQ = tb2.q(sb, ", ", strF3);
        long j = this.e;
        long j2 = this.f;
        boolean zB = bn1.B(j, j2);
        long j3 = this.g;
        long j4 = this.h;
        if (zB && bn1.B(j2, j3) && bn1.B(j3, j4)) {
            int i = (int) (j >> 32);
            int i2 = (int) (j & 4294967295L);
            if (Float.intBitsToFloat(i) == Float.intBitsToFloat(i2)) {
                return bjb.q("RoundRect(rect=", strQ, ", radius=", as4.f0(Float.intBitsToFloat(i)), ")");
            }
            String strF4 = as4.f0(Float.intBitsToFloat(i));
            return tb2.q(tb2.t("RoundRect(rect=", strQ, ", x=", strF4, ", y="), as4.f0(Float.intBitsToFloat(i2)), ")");
        }
        String strC0 = bn1.c0(j);
        String strC1 = bn1.c0(j2);
        String strC2 = bn1.c0(j3);
        String strC3 = bn1.c0(j4);
        StringBuilder sbT = tb2.t("RoundRect(rect=", strQ, ", topLeft=", strC0, ", topRight=");
        tb2.A(sbT, strC1, ", bottomRight=", strC2, ", bottomLeft=");
        return tb2.q(sbT, strC3, ")");
    }
}
