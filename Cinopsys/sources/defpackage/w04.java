package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface w04 {
    default float N(long j) {
        if (!f6h.a(e6h.b(j), 4294967296L)) {
            l17.b("Only Sp can convert to Px");
        }
        float[] fArr = ao5.a;
        if (r0() < 1.03f) {
            return r0() * e6h.c(j);
        }
        zn5 zn5VarA = ao5.a(r0());
        if (zn5VarA != null) {
            return zn5VarA.b(e6h.c(j));
        }
        return r0() * e6h.c(j);
    }

    default int N0(float f) {
        float fY0 = y0(f);
        if (Float.isInfinite(fY0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fY0);
    }

    default long T0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fY0 = y0(ff4.b(j));
        float fY1 = y0(ff4.a(j));
        return (((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L);
    }

    default float W0(long j) {
        if (!f6h.a(e6h.b(j), 4294967296L)) {
            l17.b("Only Sp can convert to Px");
        }
        return y0(N(j));
    }

    default long Z(int i) {
        return y(h0(i));
    }

    float b();

    default long b0(float f) {
        return y(k0(f));
    }

    default float h0(int i) {
        return (i / b()) + 0.0f;
    }

    default float k0(float f) {
        return (f / b()) + 0.0f;
    }

    float r0();

    default long y(float f) {
        float[] fArr = ao5.a;
        if (r0() < 1.03f) {
            return qt.M(f / r0(), 4294967296L);
        }
        zn5 zn5VarA = ao5.a(r0());
        return qt.M(zn5VarA != null ? zn5VarA.a(f) : f / r0(), 4294967296L);
    }

    default float y0(float f) {
        return b() * f;
    }

    default long z(long j) {
        if (j != 9205357640488583168L) {
            return ayc.g(k0(Float.intBitsToFloat((int) (j >> 32))), k0(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }
}
