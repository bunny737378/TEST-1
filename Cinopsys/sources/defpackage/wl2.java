package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class wl2 {
    public final long a;

    public /* synthetic */ wl2(long j) {
        this.a = j;
    }

    public static final /* synthetic */ wl2 a(long j) {
        return new wl2(j);
    }

    public static final long b(long j, en2 en2Var) {
        l53 l53VarC;
        en2 en2VarF = f(j);
        int i = en2VarF.c;
        int i2 = en2Var.c;
        if ((i | i2) < 0) {
            l53VarC = jn4.C(en2VarF, en2Var);
        } else {
            a3a a3aVar = m53.a;
            int i3 = i | (i2 << 6);
            Object objB = a3aVar.b(i3);
            if (objB == null) {
                objB = jn4.C(en2VarF, en2Var);
                a3aVar.j(i3, objB);
            }
            l53VarC = (l53) objB;
        }
        return l53VarC.a(j);
    }

    public static long c(float f, long j) {
        return rn3.e(h(j), g(j), e(j), f, f(j));
    }

    public static final float d(long j) {
        float fG0;
        float f;
        if ((63 & j) == 0) {
            fG0 = (float) v76.g0((j >>> 56) & 255);
            f = 255.0f;
        } else {
            fG0 = (float) v76.g0((j >>> 6) & 1023);
            f = 1023.0f;
        }
        return fG0 / f;
    }

    public static final float e(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) v76.g0((j >>> 32) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 16) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    public static final en2 f(long j) {
        float[] fArr = in2.a;
        return in2.y[(int) (j & 63)];
    }

    public static final float g(long j) {
        int i;
        int i2;
        int i3;
        if ((63 & j) == 0) {
            return ((float) v76.g0((j >>> 40) & 255)) / 255.0f;
        }
        short s = (short) ((j >>> 32) & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    public static final float h(long j) {
        int i;
        int i2;
        int i3;
        long j2 = 63 & j;
        long j3 = j >>> 48;
        if (j2 == 0) {
            return ((float) v76.g0(j3 & 255)) / 255.0f;
        }
        short s = (short) (j3 & 65535);
        int i4 = Short.MIN_VALUE & s;
        int i5 = ((65535 & s) >>> 10) & 31;
        int i6 = s & 1023;
        if (i5 != 0) {
            int i7 = i6 << 13;
            if (i5 == 31) {
                i = 255;
                if (i7 != 0) {
                    i7 |= 4194304;
                }
            } else {
                i = i5 + 112;
            }
            int i8 = i;
            i2 = i7;
            i3 = i8;
        } else {
            if (i6 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i6 + 1056964608) - 0.5f;
                return i4 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i3 = 0;
            i2 = 0;
        }
        return Float.intBitsToFloat((i4 << 16) | (i3 << 23) | i2);
    }

    public static String i(long j) {
        float fH = h(j);
        float fG = g(j);
        float fE = e(j);
        float fD = d(j);
        String str = f(j).a;
        StringBuilder sbT = cg5.t("Color(", fH, ", ", fG, ", ");
        tb2.z(sbT, fE, ", ", fD, ", ");
        return tb2.q(sbT, str, ")");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof wl2) {
            return this.a == ((wl2) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return i(this.a);
    }
}
