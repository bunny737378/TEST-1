package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class k3a {
    public long[] a = cod.a;
    public Object[] b = qt.d;
    public float[] c = ng5.a;
    public int d;
    public int e;
    public int f;

    public k3a(int i) {
        if (i >= 0) {
            d(cod.d(i));
        } else {
            p7b.n0("Capacity must be a positive value.");
            throw null;
        }
    }

    public final int a(int i) {
        int i2 = this.d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = (jArr[i5] >>> i6) | ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63));
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    public final int b(Object obj) {
        int i = 0;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int i2 = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
        int i3 = i2 ^ (i2 >>> 16);
        int i4 = i3 & 127;
        int i5 = this.d;
        int i6 = i3 >>> 7;
        while (true) {
            int i7 = i6 & i5;
            long[] jArr = this.a;
            int i8 = i7 >> 3;
            int i9 = (i7 & 7) << 3;
            long j = (jArr[i8] >>> i9) | ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63));
            long j2 = (((long) i4) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i7) & i5;
                if (e77.i(this.b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                return -1;
            }
            i += 8;
            i6 = i7 + i;
        }
    }

    public final float c(Object obj) {
        int iB = b(obj);
        if (iB >= 0) {
            return this.c[iB];
        }
        p7b.q0("There is no key " + obj + " in the map");
        throw null;
    }

    public final void d(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, cod.c(i)) : 0;
        this.d = iMax;
        if (iMax == 0) {
            jArr = cod.a;
        } else {
            int i2 = ((iMax + 15) & (-8)) >> 3;
            long[] jArr2 = new long[i2];
            Arrays.fill(jArr2, 0, i2, -9187201950435737472L);
            jArr = jArr2;
        }
        this.a = jArr;
        int i3 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j)) | j;
        this.f = cod.a(this.d) - this.e;
        this.b = new Object[iMax];
        this.c = new float[iMax];
    }

    public final void e(e10 e10Var, float f) {
        int i;
        long j;
        int i2;
        long j2;
        int i3;
        long[] jArr;
        Object[] objArr;
        float[] fArr;
        e10 e10Var2 = e10Var;
        int iHashCode = e10Var2.hashCode();
        int i4 = -862048943;
        int i5 = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
        int i6 = i5 ^ (i5 >>> 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.d;
        int i10 = i7 & i9;
        int i11 = 0;
        loop0: while (true) {
            long[] jArr2 = this.a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            int i14 = 1;
            long j3 = (jArr2[i12] >>> i13) | ((jArr2[i12 + 1] << (64 - i13)) & ((-i13) >> 63));
            long j4 = i8;
            int i15 = i11;
            int i16 = 0;
            long j5 = j3 ^ (j4 * 72340172838076673L);
            long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
            while (j6 != 0) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j6) >> 3)) & i9;
                int i17 = i4;
                if (e77.i(this.b[iNumberOfTrailingZeros], e10Var2)) {
                    i3 = iNumberOfTrailingZeros;
                    break loop0;
                } else {
                    j6 &= j6 - 1;
                    i4 = i17;
                }
            }
            int i18 = i4;
            long j7 = -9187201950435737472L;
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                int iA = a(i7);
                long j8 = 255;
                if (this.f != 0 || ((this.a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    i = 0;
                    j = 255;
                    i2 = 1;
                    j2 = 128;
                } else {
                    int i19 = this.d;
                    if (i19 > 8) {
                        j2 = 128;
                        if (Long.compare((((long) this.e) << 5) ^ Long.MIN_VALUE, (((long) i19) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.a;
                            int i20 = this.d;
                            Object[] objArr2 = this.b;
                            float[] fArr2 = this.c;
                            int i21 = (i20 + 7) >> 3;
                            int i22 = 0;
                            while (i22 < i21) {
                                int i23 = i16;
                                long j9 = jArr3[i22] & j7;
                                jArr3[i22] = ((~j9) + (j9 >>> 7)) & (-72340172838076674L);
                                i22++;
                                i14 = i14;
                                i16 = i23;
                                j8 = j8;
                                j7 = -9187201950435737472L;
                            }
                            i = i16;
                            j = j8;
                            int i24 = i14;
                            int iQ0 = ze0.Q0(jArr3);
                            int i25 = iQ0 - 1;
                            long j10 = 72057594037927935L;
                            jArr3[i25] = (jArr3[i25] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iQ0] = jArr3[i];
                            int i26 = i;
                            while (i26 != i20) {
                                int i27 = i26 >> 3;
                                int i28 = (i26 & 7) << 3;
                                long j11 = (jArr3[i27] >> i28) & j;
                                if (j11 == 128 || j11 != 254) {
                                    i26++;
                                } else {
                                    Object obj = objArr2[i26];
                                    int iHashCode2 = obj != null ? obj.hashCode() : i;
                                    int i29 = (iHashCode2 ^ (iHashCode2 >>> 16)) * i18;
                                    int i30 = i29 ^ (i29 >>> 16);
                                    int i31 = i30 >>> 7;
                                    int iA2 = a(i31);
                                    int i32 = i31 & i20;
                                    int i33 = i24;
                                    if (((iA2 - i32) & i20) / 8 == ((i26 - i32) & i20) / 8) {
                                        long j12 = j10;
                                        jArr3[i27] = (jArr3[i27] & (~(j << i28))) | (((long) (i30 & 127)) << i28);
                                        jArr3[jArr3.length - 1] = (jArr3[i] & j12) | Long.MIN_VALUE;
                                        i26++;
                                        i24 = i33;
                                        j10 = j12;
                                    } else {
                                        long j13 = j10;
                                        int i34 = iA2 >> 3;
                                        long j14 = jArr3[i34];
                                        int i35 = (iA2 & 7) << 3;
                                        if (((j14 >> i35) & j) == 128) {
                                            objArr = objArr2;
                                            fArr = fArr2;
                                            jArr3[i34] = (j14 & (~(j << i35))) | (((long) (i30 & 127)) << i35);
                                            jArr3[i27] = (jArr3[i27] & (~(j << i28))) | (128 << i28);
                                            objArr[iA2] = objArr[i26];
                                            objArr[i26] = null;
                                            fArr[iA2] = fArr[i26];
                                            fArr[i26] = 0.0f;
                                        } else {
                                            objArr = objArr2;
                                            fArr = fArr2;
                                            jArr3[i34] = (j14 & (~(j << i35))) | (((long) (i30 & 127)) << i35);
                                            Object obj2 = objArr[iA2];
                                            objArr[iA2] = objArr[i26];
                                            objArr[i26] = obj2;
                                            float f2 = fArr[iA2];
                                            fArr[iA2] = fArr[i26];
                                            fArr[i26] = f2;
                                            i26--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i] & j13) | Long.MIN_VALUE;
                                        i26++;
                                        objArr2 = objArr;
                                        i24 = i33;
                                        j10 = j13;
                                        fArr2 = fArr;
                                    }
                                }
                            }
                            i2 = i24;
                            this.f = cod.a(this.d) - this.e;
                        }
                        iA = a(i7);
                    } else {
                        j2 = 128;
                    }
                    i = 0;
                    j = 255;
                    i2 = 1;
                    int iB = cod.b(this.d);
                    long[] jArr4 = this.a;
                    Object[] objArr3 = this.b;
                    float[] fArr3 = this.c;
                    int i36 = this.d;
                    d(iB);
                    long[] jArr5 = this.a;
                    Object[] objArr4 = this.b;
                    float[] fArr4 = this.c;
                    int i37 = this.d;
                    int i38 = 0;
                    while (i38 < i36) {
                        if (((jArr4[i38 >> 3] >> ((i38 & 7) << 3)) & 255) < j2) {
                            Object obj3 = objArr3[i38];
                            int iHashCode3 = obj3 != null ? obj3.hashCode() : 0;
                            int i39 = (iHashCode3 ^ (iHashCode3 >>> 16)) * i18;
                            int i40 = i39 ^ (i39 >>> 16);
                            int iA3 = a(i40 >>> 7);
                            jArr = jArr5;
                            long j15 = i40 & 127;
                            int i41 = iA3 >> 3;
                            int i42 = (iA3 & 7) << 3;
                            long j16 = (jArr[i41] & (~(255 << i42))) | (j15 << i42);
                            jArr[i41] = j16;
                            jArr[(((iA3 - 7) & i37) + (i37 & 7)) >> 3] = j16;
                            objArr4[iA3] = obj3;
                            fArr4[iA3] = fArr3[i38];
                        } else {
                            jArr = jArr5;
                        }
                        i38++;
                        jArr5 = jArr;
                    }
                    iA = a(i7);
                }
                this.e++;
                int i43 = this.f;
                long[] jArr6 = this.a;
                int i44 = iA >> 3;
                long j17 = jArr6[i44];
                int i45 = (iA & 7) << 3;
                if (((j17 >> i45) & j) != j2) {
                    i2 = i;
                }
                this.f = i43 - i2;
                int i46 = this.d;
                long j18 = (j17 & (~(j << i45))) | (j4 << i45);
                jArr6[i44] = j18;
                jArr6[(((iA - 7) & i46) + (i46 & 7)) >> 3] = j18;
                i3 = ~iA;
                break;
            }
            i11 = i15 + 8;
            i10 = (i10 + i11) & i9;
            e10Var2 = e10Var;
            i4 = i18;
        }
        if (i3 < 0) {
            i3 = ~i3;
        }
        this.b[i3] = e10Var;
        this.c[i3] = f;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x0066 A[LOOP:0: B:14:0x0023->B:28:0x0066, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:33:0x0069 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k3a)) {
            return false;
        }
        k3a k3aVar = (k3a) obj;
        if (k3aVar.e != this.e) {
            return false;
        }
        Object[] objArr = this.b;
        float[] fArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            loop0: while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj2 = objArr[i4];
                            float f = fArr[i4];
                            int iB = k3aVar.b(obj2);
                            if (iB < 0 || f != k3aVar.c[iB]) {
                                break loop0;
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 == 8) {
                        if (i != length) {
                            i++;
                        }
                    }
                } else if (i != length) {
                    i++;
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        Object[] objArr = this.b;
        float[] fArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        iHashCode += (obj != null ? obj.hashCode() : 0) ^ Float.hashCode(fArr[i4]);
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return iHashCode;
                }
            }
            if (i == length) {
                return iHashCode;
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006a A[DONT_INVERT, PHI: r8
      0x006a: PHI (r8v2 int) = (r8v1 int), (r8v3 int) binds: [B:10:0x002c, B:22:0x0068] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c A[LOOP:0: B:9:0x001e->B:24:0x006c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[EDGE_INSN: B:28:0x006f->B:25:0x006f BREAK  A[LOOP:0: B:9:0x001e->B:24:0x006c], SYNTHETIC] */
    public final String toString() {
        if (this.e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        Object[] objArr = this.b;
        float[] fArr = this.c;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i3 = 8 - ((~(i - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = (i << 3) + i4;
                            Object obj = objArr[i5];
                            float f = fArr[i5];
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            sb.append("=");
                            sb.append(f);
                            i2++;
                            if (i2 < this.e) {
                                sb.append(", ");
                            }
                        }
                        j >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
