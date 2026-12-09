package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class b3a {
    public long[] a;
    public int[] b;
    public int c;
    public int d;
    public int e;

    public b3a(int i) {
        this.a = cod.a;
        this.b = z47.a;
        if (i >= 0) {
            e(cod.d(i));
        } else {
            p7b.n0("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(int i) {
        long j;
        boolean z;
        long j2;
        long j3;
        int iNumberOfTrailingZeros;
        long[] jArr;
        long j4;
        int[] iArr;
        int i2;
        int i3 = this.d;
        int iHashCode = Integer.hashCode(i);
        int i4 = -862048943;
        int i5 = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
        int i6 = i5 ^ (i5 >>> 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.c;
        int i10 = i7 & i9;
        int i11 = 0;
        loop0: while (true) {
            long[] jArr2 = this.a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j5 = (jArr2[i12] >>> i13) | ((jArr2[i12 + 1] << (64 - i13)) & ((-i13) >> 63));
            long j6 = i8;
            int i14 = i11;
            boolean z2 = false;
            long j7 = j5 ^ (j6 * 72340172838076673L);
            long j8 = (j7 - 72340172838076673L) & (~j7) & (-9187201950435737472L);
            while (j8 != 0) {
                iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j8) >> 3)) & i9;
                int i15 = i4;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    z = false;
                    break loop0;
                }
                j8 &= j8 - 1;
                i4 = i15;
            }
            int i16 = i4;
            if ((j5 & ((~j5) << 6) & (-9187201950435737472L)) != 0) {
                int iD = d(i7);
                long j9 = 255;
                if (this.e != 0 || ((this.a[iD >> 3] >> ((iD & 7) << 3)) & 255) == 254) {
                    j = j6;
                    z = false;
                    j2 = 255;
                    j3 = 128;
                } else {
                    int i17 = this.c;
                    if (i17 > 8) {
                        j3 = 128;
                        if (Long.compare((((long) this.d) << 5) ^ Long.MIN_VALUE, (((long) i17) * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr3 = this.a;
                            int i18 = this.c;
                            int[] iArr2 = this.b;
                            int i19 = (i18 + 7) >> 3;
                            int i20 = 0;
                            while (i20 < i19) {
                                long j10 = jArr3[i20] & (-9187201950435737472L);
                                jArr3[i20] = ((~j10) + (j10 >>> 7)) & (-72340172838076674L);
                                i20++;
                                z2 = z2;
                                j6 = j6;
                            }
                            j = j6;
                            z = z2;
                            int iQ0 = ze0.Q0(jArr3);
                            int i21 = iQ0 - 1;
                            long j11 = 72057594037927935L;
                            jArr3[i21] = (jArr3[i21] & 72057594037927935L) | (-72057594037927936L);
                            jArr3[iQ0] = jArr3[z ? 1 : 0];
                            int i22 = z ? 1 : 0;
                            while (i22 != i18) {
                                int i23 = i22 >> 3;
                                int i24 = (i22 & 7) << 3;
                                long j12 = (jArr3[i23] >> i24) & j9;
                                if (j12 == 128 || j12 != 254) {
                                    i22++;
                                } else {
                                    int iHashCode2 = Integer.hashCode(iArr2[i22]);
                                    int i25 = (iHashCode2 ^ (iHashCode2 >>> 16)) * i16;
                                    int i26 = i25 ^ (i25 >>> 16);
                                    int i27 = i26 >>> 7;
                                    int iD2 = d(i27);
                                    int i28 = i27 & i18;
                                    long j13 = j11;
                                    if (((iD2 - i28) & i18) / 8 == ((i22 - i28) & i18) / 8) {
                                        j4 = j9;
                                        jArr3[i23] = (jArr3[i23] & (~(j4 << i24))) | (((long) (i26 & 127)) << i24);
                                        jArr3[jArr3.length - 1] = (jArr3[z ? 1 : 0] & j13) | Long.MIN_VALUE;
                                        i22++;
                                    } else {
                                        j4 = j9;
                                        int i29 = iD2 >> 3;
                                        long j14 = jArr3[i29];
                                        int i30 = (iD2 & 7) << 3;
                                        if (((j14 >> i30) & j4) == 128) {
                                            iArr = iArr2;
                                            int i31 = i22;
                                            jArr3[i29] = (j14 & (~(j4 << i30))) | (((long) (i26 & 127)) << i30);
                                            jArr3[i23] = (jArr3[i23] & (~(j4 << i24))) | (128 << i24);
                                            iArr[iD2] = iArr[i31 == true ? 1 : 0];
                                            iArr[i31 == true ? 1 : 0] = z ? 1 : 0;
                                            i2 = i31 == true ? 1 : 0;
                                        } else {
                                            iArr = iArr2;
                                            int i32 = i22;
                                            jArr3[i29] = (j14 & (~(j4 << i30))) | (((long) (i26 & 127)) << i30);
                                            int i33 = iArr[iD2];
                                            iArr[iD2] = iArr[i32 == true ? 1 : 0];
                                            iArr[i32 == true ? 1 : 0] = i33;
                                            i2 = (i32 == true ? 1 : 0) - 1;
                                        }
                                        jArr3[jArr3.length - 1] = (jArr3[z ? 1 : 0] & j13) | Long.MIN_VALUE;
                                        i22 = i2 + 1;
                                        iArr2 = iArr;
                                    }
                                    j11 = j13;
                                    j9 = j4;
                                }
                            }
                            j2 = j9;
                            this.e = cod.a(this.c) - this.d;
                        }
                        iD = d(i7);
                    } else {
                        j3 = 128;
                    }
                    j = j6;
                    z = false;
                    j2 = 255;
                    int iB = cod.b(this.c);
                    long[] jArr4 = this.a;
                    int[] iArr3 = this.b;
                    int i34 = this.c;
                    e(iB);
                    long[] jArr5 = this.a;
                    int[] iArr4 = this.b;
                    int i35 = this.c;
                    int i36 = 0;
                    while (i36 < i34) {
                        if (((jArr4[i36 >> 3] >> ((i36 & 7) << 3)) & 255) < j3) {
                            int i37 = iArr3[i36];
                            int iHashCode3 = Integer.hashCode(i37);
                            int i38 = (iHashCode3 ^ (iHashCode3 >>> 16)) * i16;
                            int i39 = i38 ^ (i38 >>> 16);
                            int iD3 = d(i39 >>> 7);
                            jArr = jArr5;
                            long j15 = i39 & 127;
                            int i40 = iD3 >> 3;
                            int i41 = (iD3 & 7) << 3;
                            long j16 = (jArr[i40] & (~(255 << i41))) | (j15 << i41);
                            jArr[i40] = j16;
                            jArr[(((iD3 - 7) & i35) + (i35 & 7)) >> 3] = j16;
                            iArr4[iD3] = i37;
                        } else {
                            jArr = jArr5;
                        }
                        i36++;
                        jArr4 = jArr4;
                        jArr5 = jArr;
                    }
                    iD = d(i7);
                }
                this.d++;
                int i42 = this.e;
                long[] jArr6 = this.a;
                int i43 = iD >> 3;
                long j17 = jArr6[i43];
                int i44 = (iD & 7) << 3;
                this.e = i42 - (((j17 >> i44) & j2) == j3 ? 1 : z ? 1 : 0);
                int i45 = this.c;
                long j18 = (j17 & (~(j2 << i44))) | (j << i44);
                jArr6[i43] = j18;
                jArr6[(((iD - 7) & i45) + (i45 & 7)) >> 3] = j18;
                iNumberOfTrailingZeros = iD;
                break;
            }
            i11 = i14 + 8;
            i10 = (i10 + i11) & i9;
            i4 = i16;
        }
        this.b[iNumberOfTrailingZeros] = i;
        if (this.d != i3) {
            return true;
        }
        return z;
    }

    public final void b() {
        this.d = 0;
        long[] jArr = this.a;
        if (jArr != cod.a) {
            ze0.K0(jArr, -9187201950435737472L);
            long[] jArr2 = this.a;
            int i = this.c;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        this.e = cod.a(this.c) - this.d;
    }

    public final boolean c(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i);
        int i2 = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
        int i3 = i2 ^ (i2 >>> 16);
        int i4 = i3 & 127;
        int i5 = this.c;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j = (jArr[i8] >>> i9) | ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63));
            long j2 = (((long) i4) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i5;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int d(int i) {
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

    public final void e(int i) {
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
        this.b = new int[iMax];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0056 A[LOOP:0: B:14:0x001d->B:26:0x0056, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0059 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b3a)) {
            return false;
        }
        b3a b3aVar = (b3a) obj;
        if (b3aVar.d != this.d) {
            return false;
        }
        int[] iArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128 && !b3aVar.c(iArr[(i << 3) + i3])) {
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

    public final boolean f(int i) {
        int iNumberOfTrailingZeros;
        int iHashCode = Integer.hashCode(i);
        int i2 = (iHashCode ^ (iHashCode >>> 16)) * (-862048943);
        int i3 = i2 ^ (i2 >>> 16);
        int i4 = i3 & 127;
        int i5 = this.c;
        int i6 = (i3 >>> 7) & i5;
        int i7 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i8 = i6 >> 3;
            int i9 = (i6 & 7) << 3;
            long j = (jArr[i8] >>> i9) | ((jArr[i8 + 1] << (64 - i9)) & ((-i9) >> 63));
            long j2 = (((long) i4) * 72340172838076673L) ^ j;
            for (long j3 = (j2 - 72340172838076673L) & (~j2) & (-9187201950435737472L); j3 != 0; j3 &= j3 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i6) & i5;
                if (this.b[iNumberOfTrailingZeros] == i) {
                    break loop0;
                }
            }
            if ((j & ((~j) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i7 += 8;
            i6 = (i6 + i7) & i5;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            g(iNumberOfTrailingZeros);
        }
        return z;
    }

    public final void g(int i) {
        this.d--;
        long[] jArr = this.a;
        int i2 = this.c;
        int i3 = i >> 3;
        int i4 = (i & 7) << 3;
        long j = (jArr[i3] & (~(255 << i4))) | (254 << i4);
        jArr[i3] = j;
        jArr[(((i - 7) & i2) + (i2 & 7)) >> 3] = j;
    }

    public final int hashCode() {
        int[] iArr = this.b;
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
                        iHashCode = Integer.hashCode(iArr[(i << 3) + i3]) + iHashCode;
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
        int[] iArr = this.b;
        long[] jArr = this.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            int i2 = 0;
            loop0: while (true) {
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
                            int i5 = iArr[(i << 3) + i4];
                            if (i2 != 0) {
                                sb.append((CharSequence) ", ");
                            }
                            if (i2 == -1) {
                                sb.append((CharSequence) "...");
                                break loop0;
                            }
                            sb.append(i5);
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

    public /* synthetic */ b3a() {
        this(6);
    }
}
