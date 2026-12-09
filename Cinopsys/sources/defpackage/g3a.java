package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g3a {
    public long[] a = cod.a;
    public long[] b = ig8.a;
    public int c;
    public int d;
    public int e;

    public g3a(int i) {
        if (i >= 0) {
            c(cod.d(i));
        } else {
            p7b.n0("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(long j) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j);
        int i = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
        int i2 = i ^ (i >>> 16);
        int i3 = i2 & 127;
        int i4 = this.c;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j3 = (((long) i3) * 72340172838076673L) ^ j2;
            for (long j4 = (j3 - 72340172838076673L) & (~j3) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int b(int i) {
        int i2 = this.c;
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

    public final void c(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, cod.c(i)) : 0;
        this.c = iMax;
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
        this.e = cod.a(this.c) - this.d;
        this.b = new long[iMax];
    }

    public final void d(long j) {
        long j2;
        int i;
        int i2;
        long j3;
        long j4;
        int iNumberOfTrailingZeros;
        long[] jArr;
        long j5;
        int iHashCode = Long.hashCode(j);
        int i3 = -862048943;
        int i4 = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
        int i5 = i4 ^ (i4 >>> 16);
        int i6 = i5 >>> 7;
        int i7 = i5 & 127;
        int i8 = this.c;
        int i9 = i6 & i8;
        int i10 = 0;
        loop0: while (true) {
            long[] jArr2 = this.a;
            int i11 = i9 >> 3;
            int i12 = (i9 & 7) << 3;
            int i13 = 1;
            long j6 = (jArr2[i11] >>> i12) | ((jArr2[i11 + 1] << (64 - i12)) & ((-i12) >> 63));
            long j7 = i7;
            int i14 = i10;
            int i15 = 0;
            long j8 = j6 ^ (j7 * 72340172838076673L);
            long j9 = (j8 - 72340172838076673L) & (~j8) & (-9187201950435737472L);
            while (j9 != 0) {
                iNumberOfTrailingZeros = (i9 + (Long.numberOfTrailingZeros(j9) >> 3)) & i8;
                int i16 = i3;
                if (this.b[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
                j9 &= j9 - 1;
                i3 = i16;
            }
            int i17 = i3;
            long j10 = j6 & ((~j6) << 6) & (-9187201950435737472L);
            char c = '\b';
            if (j10 != 0) {
                int iB = b(i6);
                long j11 = 255;
                char c2 = 7;
                if (this.e != 0 || ((this.a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                    j2 = j7;
                    i = 0;
                    i2 = 1;
                    j3 = 255;
                    j4 = 128;
                } else {
                    int i18 = this.c;
                    if (i18 > 8) {
                        j4 = 128;
                        if (Long.compare((((long) this.d) << 5) ^ Long.MIN_VALUE, (((long) i18) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.a;
                            int i19 = this.c;
                            long[] jArr4 = this.b;
                            int i20 = (i19 + 7) >> 3;
                            int i21 = 0;
                            while (i21 < i20) {
                                int i22 = i15;
                                long j12 = jArr3[i21] & (-9187201950435737472L);
                                jArr3[i21] = ((~j12) + (j12 >>> 7)) & (-72340172838076674L);
                                i21++;
                                i15 = i22;
                                j7 = j7;
                                c = c;
                            }
                            j2 = j7;
                            int i23 = i15;
                            int iQ0 = ze0.Q0(jArr3);
                            int i24 = iQ0 - 1;
                            long j13 = 72057594037927935L;
                            jArr3[i24] = (jArr3[i24] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iQ0] = jArr3[i23];
                            int i25 = i23;
                            while (i25 != i19) {
                                int i26 = i25 >> 3;
                                int i27 = (i25 & 7) << 3;
                                long j14 = (jArr3[i26] >> i27) & j11;
                                if (j14 == 128 || j14 != 254) {
                                    i25++;
                                } else {
                                    int iHashCode2 = Long.hashCode(jArr4[i25]);
                                    int i28 = (iHashCode2 ^ (iHashCode2 >>> 16)) * i17;
                                    int i29 = i28 ^ (i28 >>> 16);
                                    int i30 = i29 >>> 7;
                                    int iB2 = b(i30);
                                    int i31 = i30 & i19;
                                    int i32 = i23;
                                    if (((iB2 - i31) & i19) / 8 == ((i25 - i31) & i19) / 8) {
                                        long j15 = j13;
                                        jArr3[i26] = (jArr3[i26] & (~(j11 << i27))) | (((long) (i29 & 127)) << i27);
                                        jArr3[jArr3.length - i13] = (jArr3[i32] & j15) | Long.MIN_VALUE;
                                        i25++;
                                        i23 = i32;
                                        j13 = j15;
                                    } else {
                                        long j16 = j13;
                                        int i33 = iB2 >> 3;
                                        long j17 = jArr3[i33];
                                        int i34 = (iB2 & 7) << 3;
                                        if (((j17 >> i34) & j11) == 128) {
                                            j5 = j11;
                                            jArr3[i33] = (j17 & (~(j5 << i34))) | (((long) (i29 & 127)) << i34);
                                            jArr3[i26] = (jArr3[i26] & (~(j5 << i27))) | (128 << i27);
                                            jArr4[iB2] = jArr4[i25];
                                            jArr4[i25] = 0;
                                        } else {
                                            j5 = j11;
                                            jArr3[i33] = (j17 & (~(j5 << i34))) | (((long) (i29 & 127)) << i34);
                                            long j18 = jArr4[iB2];
                                            jArr4[iB2] = jArr4[i25];
                                            jArr4[i25] = j18;
                                            i25--;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[i32] & j16) | Long.MIN_VALUE;
                                        i25++;
                                        i13 = i13;
                                        i23 = i32;
                                        j13 = j16;
                                        c2 = c2;
                                        j11 = j5;
                                    }
                                }
                            }
                            i = i23;
                            i2 = i13;
                            j3 = j11;
                            this.e = cod.a(this.c) - this.d;
                        }
                        iB = b(i6);
                    } else {
                        j4 = 128;
                    }
                    j2 = j7;
                    i = 0;
                    i2 = 1;
                    j3 = 255;
                    int iB3 = cod.b(this.c);
                    long[] jArr5 = this.a;
                    long[] jArr6 = this.b;
                    int i35 = this.c;
                    c(iB3);
                    long[] jArr7 = this.a;
                    long[] jArr8 = this.b;
                    int i36 = this.c;
                    int i37 = 0;
                    while (i37 < i35) {
                        if (((jArr5[i37 >> 3] >> ((i37 & 7) << 3)) & 255) < j4) {
                            long j19 = jArr6[i37];
                            int iHashCode3 = Long.hashCode(j19);
                            int i38 = (iHashCode3 ^ (iHashCode3 >>> 16)) * i17;
                            int i39 = i38 ^ (i38 >>> 16);
                            int iB4 = b(i39 >>> 7);
                            long j20 = i39 & 127;
                            int i40 = iB4 >> 3;
                            int i41 = (iB4 & 7) << 3;
                            jArr = jArr7;
                            long j21 = (jArr7[i40] & (~(255 << i41))) | (j20 << i41);
                            jArr[i40] = j21;
                            jArr[(((iB4 - 7) & i36) + (i36 & 7)) >> 3] = j21;
                            jArr8[iB4] = j19;
                        } else {
                            jArr = jArr7;
                        }
                        i37++;
                        jArr5 = jArr5;
                        jArr7 = jArr;
                    }
                    iB = b(i6);
                }
                iNumberOfTrailingZeros = iB;
                this.d++;
                int i42 = this.e;
                long[] jArr9 = this.a;
                int i43 = iNumberOfTrailingZeros >> 3;
                long j22 = jArr9[i43];
                int i44 = (iNumberOfTrailingZeros & 7) << 3;
                if (((j22 >> i44) & j3) == j4) {
                    i = i2;
                }
                this.e = i42 - i;
                int i45 = this.c;
                long j23 = (j22 & (~(j3 << i44))) | (j2 << i44);
                jArr9[i43] = j23;
                jArr9[(((iNumberOfTrailingZeros - 7) & i45) + (i45 & 7)) >> 3] = j23;
                break;
            }
            i10 = i14 + 8;
            i9 = (i9 + i10) & i8;
            i3 = i17;
        }
        this.b[iNumberOfTrailingZeros] = j;
    }

    public final void e(long j) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j);
        int i = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
        int i2 = i ^ (i >>> 16);
        int i3 = i2 & 127;
        int i4 = this.c;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j2 = (jArr[i7] >>> i8) | ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63));
            long j3 = (((long) i3) * 72340172838076673L) ^ j2;
            for (long j4 = (j3 - 72340172838076673L) & (~j3) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i5) & i4;
                if (this.b[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
            }
            if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            } else {
                i6 += 8;
                i5 = (i5 + i6) & i4;
            }
        }
        if (iNumberOfTrailingZeros >= 0) {
            this.d--;
            long[] jArr2 = this.a;
            int i9 = this.c;
            int i10 = iNumberOfTrailingZeros >> 3;
            int i11 = (iNumberOfTrailingZeros & 7) << 3;
            long j5 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
            jArr2[i10] = j5;
            jArr2[(((iNumberOfTrailingZeros - 7) & i9) + (i9 & 7)) >> 3] = j5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:14:0x001d->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g3a)) {
            return false;
        }
        g3a g3aVar = (g3a) obj;
        if (g3aVar.d != this.d) {
            return false;
        }
        long[] jArr = this.b;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr2[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !g3aVar.a(jArr[(i << 3) + i3])) {
                            return false;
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
        }
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.b;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        if (length < 0) {
            return 0;
        }
        int i = 0;
        int iHashCode = 0;
        while (true) {
            long j = jArr2[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        iHashCode = Long.hashCode(jArr[(i << 3) + i3]) + iHashCode;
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

    /* JADX WARN: Code duplicated, block: B:20:0x0058 A[DONT_INVERT, PHI: r5
      0x0058: PHI (r5v2 int) = (r5v1 int), (r5v3 int) binds: [B:6:0x0021, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:21:0x005a A[LOOP:0: B:5:0x0013->B:21:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x005d A[EDGE_INSN: B:26:0x005d->B:22:0x005d BREAK  A[LOOP:0: B:5:0x0013->B:21:0x005a], SYNTHETIC] */
    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        long[] jArr = this.b;
        long[] jArr2 = this.a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
                long j = jArr2[i];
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
                            long j2 = jArr[(i << 3) + i4];
                            if (i2 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            if (i2 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            sb.append(j2);
                            i2++;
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
        sb.append((CharSequence) "]");
        return sb.toString();
    }
}
