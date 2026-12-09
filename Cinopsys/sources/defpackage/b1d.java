package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b1d {
    public static final b1d e = new b1d(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public b1d(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public static b1d b(b1d b1dVar, float f, float f2, int i) {
        if ((i & 1) != 0) {
            f = b1dVar.a;
        }
        float f3 = (i & 2) != 0 ? b1dVar.b : Float.NEGATIVE_INFINITY;
        if ((i & 4) != 0) {
            f2 = b1dVar.c;
        }
        return new b1d(f, f3, f2, (i & 8) != 0 ? b1dVar.d : Float.POSITIVE_INFINITY);
    }

    public final boolean a(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return (fIntBitsToFloat >= this.a) & (fIntBitsToFloat < this.c) & (fIntBitsToFloat2 >= this.b) & (fIntBitsToFloat2 < this.d);
    }

    public final long c() {
        float f = this.c;
        float f2 = this.a;
        return (((long) Float.floatToRawIntBits(((f - f2) / 2.0f) + f2)) << 32) | (((long) Float.floatToRawIntBits(this.d)) & 4294967295L);
    }

    public final long d() {
        float f = this.c;
        float f2 = this.a;
        float f3 = ((f - f2) / 2.0f) + f2;
        float f4 = this.d;
        float f5 = this.b;
        float f6 = ((f4 - f5) / 2.0f) + f5;
        return (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
    }

    public final float e() {
        return Math.min(Math.abs(this.c - this.a), Math.abs(this.d - this.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1d)) {
            return false;
        }
        b1d b1dVar = (b1d) obj;
        return Float.compare(this.a, b1dVar.a) == 0 && Float.compare(this.b, b1dVar.b) == 0 && Float.compare(this.c, b1dVar.c) == 0 && Float.compare(this.d, b1dVar.d) == 0;
    }

    public final long f() {
        float f = this.c - this.a;
        float f2 = this.d - this.b;
        return (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L);
    }

    public final long g() {
        return (((long) Float.floatToRawIntBits(this.a)) << 32) | (((long) Float.floatToRawIntBits(this.b)) & 4294967295L);
    }

    public final b1d h(float f) {
        return new b1d(this.a - f, this.b - f, this.c + f, this.d + f);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final b1d i(b1d b1dVar) {
        return new b1d(Math.max(this.a, b1dVar.a), Math.max(this.b, b1dVar.b), Math.min(this.c, b1dVar.c), Math.min(this.d, b1dVar.d));
    }

    public final boolean j() {
        return (this.a >= this.c) | (this.b >= this.d);
    }

    public final boolean k(b1d b1dVar) {
        return (this.a < b1dVar.c) & (b1dVar.a < this.c) & (this.b < b1dVar.d) & (b1dVar.b < this.d);
    }

    public final b1d l(float f, float f2) {
        return new b1d(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final b1d m(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new b1d(Float.intBitsToFloat(i) + this.a, Float.intBitsToFloat(i2) + this.b, Float.intBitsToFloat(i) + this.c, Float.intBitsToFloat(i2) + this.d);
    }

    public final String toString() {
        String strF0 = as4.f0(this.a);
        String strF1 = as4.f0(this.b);
        return cg5.r(tb2.t("Rect.fromLTRB(", strF0, ", ", strF1, ", "), as4.f0(this.c), ", ", as4.f0(this.d), ")");
    }
}
