package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c1d {
    public final a3a a;
    public final gt b;
    public final px6 c;
    public final i8h d;
    public final p3a e;
    public boolean f;
    public boolean g;
    public boolean h;
    public n0 i;
    public long j;
    public final qs7 k;
    public final w3a l;

    public c1d(a3a a3aVar, gt gtVar) {
        this.a = a3aVar;
        this.b = gtVar;
        px6 px6Var = new px6((byte) 3);
        px6Var.c = new long[192];
        px6Var.d = new long[192];
        this.c = px6Var;
        this.d = new i8h();
        this.e = new p3a();
        this.j = -1L;
        this.k = new qs7(this, (byte) 16);
        this.l = new w3a();
    }

    public static boolean c(gca gcaVar) {
        s0b s0bVar = gcaVar.n0;
        return (s0bVar == null || ual.N(((m56) s0bVar).b())) ? false : true;
    }

    public static long f(ci7 ci7Var) {
        aca acaVar = ci7Var.Y;
        gca gcaVar = (gca) acaVar.e;
        long jD = 0;
        for (gca gcaVar2 = (b27) acaVar.d; gcaVar2 != null && gcaVar2 != gcaVar; gcaVar2 = gcaVar2.Q) {
            if (c(gcaVar2)) {
                return 9223372034707292159L;
            }
            jD = r47.d(jD, gcaVar2.Z);
        }
        return jD;
    }

    public static void i(ci7 ci7Var) {
        if (!ci7Var.u || c((gca) ci7Var.Y.e)) {
            return;
        }
        ci7Var.u = false;
        if (ci7Var.w) {
            ci7Var.v = f(ci7Var);
            ci7Var.w = false;
        }
        if (r47.b(ci7Var.v, 9223372034707292159L)) {
            return;
        }
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i = h4aVarA.u;
        for (int i2 = 0; i2 < i; i2++) {
            i((ci7) objArr[i2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x024c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x024e A[LOOP:9: B:90:0x021d->B:102:0x024e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:105:0x0255 A[ADDED_TO_REGION, LOOP:12: B:105:0x0255->B:106:0x0257, LOOP_START, PHI: r1
      0x0255: PHI (r1v8 h8h) = (r1v7 h8h), (r1v9 h8h) binds: [B:104:0x0253, B:106:0x0257] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:106:0x0257 A[LOOP:12: B:105:0x0255->B:106:0x0257, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x0262  */
    /* JADX WARN: Code duplicated, block: B:131:0x0200 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x0251 A[EDGE_INSN: B:132:0x0251->B:103:0x0251 BREAK  A[LOOP:9: B:90:0x021d->B:102:0x024e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0251 A[EDGE_INSN: B:133:0x0251->B:103:0x0251 BREAK  A[LOOP:9: B:90:0x021d->B:102:0x024e], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0246 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0176  */
    /* JADX WARN: Code duplicated, block: B:69:0x0180 A[ADDED_TO_REGION, LOOP:7: B:69:0x0180->B:70:0x0182, LOOP_START, PHI: r3
      0x0180: PHI (r3v6 h8h) = (r3v5 h8h), (r3v7 h8h) binds: [B:68:0x017e, B:70:0x0182] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0182 A[LOOP:7: B:69:0x0180->B:70:0x0182, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:84:0x020a  */
    /* JADX WARN: Code duplicated, block: B:87:0x0211  */
    /* JADX WARN: Code duplicated, block: B:89:0x021c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0229  */
    /* JADX WARN: Code duplicated, block: B:94:0x0234  */
    /* JADX WARN: Code duplicated, block: B:96:0x023a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0243 A[LOOP:11: B:97:0x0241->B:98:0x0243, LOOP_END] */
    public final void a() {
        boolean z;
        long j;
        int i;
        long j2;
        long j3;
        int i2;
        long j4;
        Object[] objArr;
        long[] jArr;
        int length;
        h8h h8hVar;
        int i3;
        long j5;
        int i4;
        long j6;
        int i5;
        h8h h8hVar2;
        long[] jArr2;
        long[] jArr3;
        int i6;
        int i7;
        int i8;
        long j7;
        long j8;
        float[] fArr;
        h8h h8hVar3;
        long[] jArr4;
        long j9;
        long j10;
        n0 n0Var = this.i;
        if (n0Var != null) {
            this.b.removeCallbacks(n0Var);
            this.i = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.f;
        boolean z3 = z2 || this.g;
        px6 px6Var = this.c;
        boolean z4 = true;
        i8h i8hVar = this.d;
        if (z2) {
            this.f = false;
            p3a p3aVar = this.e;
            Object[] objArr2 = p3aVar.a;
            int i9 = p3aVar.b;
            for (int i10 = 0; i10 < i9; i10++) {
                ((et5) objArr2[i10]).b();
            }
            long[] jArr5 = (long[]) px6Var.c;
            int i11 = px6Var.b;
            int i12 = 0;
            while (i12 < jArr5.length - 2 && i12 < i11) {
                long j11 = jArr5[i12 + 2];
                boolean z5 = z4;
                int i13 = i11;
                if ((((int) (j11 >> 60)) & 1) != 0) {
                    long j12 = jArr5[i12];
                    long j13 = jArr5[i12 + 1];
                    h8h h8hVar4 = (h8h) i8hVar.a.b(((int) j11) & 33554431);
                    while (h8hVar4 != null) {
                        h8h h8hVar5 = h8hVar4.d;
                        boolean z6 = z3;
                        long j14 = h8hVar4.g;
                        boolean z7 = (jCurrentTimeMillis - j14 >= 0 || j14 == Long.MIN_VALUE) ? z5 : false;
                        h8hVar4.e = j12;
                        h8hVar4.f = j13;
                        if (z7) {
                            h8hVar4.g = jCurrentTimeMillis;
                            j9 = j12;
                            j10 = j13;
                            h8hVar4.a(j9, j10, i8hVar.d, i8hVar.e, i8hVar.g);
                        } else {
                            j9 = j12;
                            j10 = j13;
                        }
                        h8hVar4 = h8hVar5;
                        j12 = j9;
                        j13 = j10;
                        z3 = z6;
                    }
                }
                i12 += 3;
                z4 = z5;
                i11 = i13;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr6 = (long[]) px6Var.c;
            int i14 = px6Var.b;
            for (int i15 = 0; i15 < jArr6.length - 2 && i15 < i14; i15 += 3) {
                int i16 = i15 + 2;
                jArr6[i16] = jArr6[i16] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.g) {
            this.g = false;
            long j15 = i8hVar.d;
            long j16 = i8hVar.e;
            float[] fArr2 = i8hVar.g;
            a3a a3aVar = i8hVar.a;
            j2 = 128;
            Object[] objArr3 = a3aVar.c;
            long[] jArr7 = a3aVar.a;
            int length2 = jArr7.length - 2;
            if (length2 >= 0) {
                int i17 = 0;
                int i18 = 8;
                j3 = 255;
                while (true) {
                    long j17 = j15;
                    long j18 = jArr7[i17];
                    int i19 = i18;
                    px6Var = px6Var;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i20 = 8 - ((~(i17 - length2)) >>> 31);
                        long j19 = j18;
                        int i21 = 0;
                        while (i21 < i20) {
                            if ((j19 & 255) < 128) {
                                h8h h8hVar6 = (h8h) objArr3[(i17 << 3) + i21];
                                while (h8hVar6 != null) {
                                    i8hVar.a(h8hVar6, j17, j16, fArr2, jCurrentTimeMillis);
                                    h8hVar6 = h8hVar6.d;
                                    i19 = i19;
                                    jArr7 = jArr7;
                                }
                            }
                            long[] jArr8 = jArr7;
                            int i22 = i19;
                            j19 >>= i22;
                            i21++;
                            j17 = j17;
                            i19 = i22;
                            jArr7 = jArr8;
                        }
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                        if (i20 != i) {
                            break;
                        }
                    } else {
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                    }
                    if (i17 == length2) {
                        break;
                    }
                    i17++;
                    i18 = i;
                    px6Var = px6Var;
                    jArr7 = jArr4;
                }
            } else {
                i = 8;
            }
            if (z) {
                j7 = i8hVar.d;
                j8 = i8hVar.e;
                fArr = i8hVar.g;
                h8hVar3 = i8hVar.b;
                if (h8hVar3 != null) {
                    while (h8hVar3 != null) {
                        ci7 ci7VarS = rn3.S(h8hVar3.b);
                        long jB = ((gt) fi7.a(ci7VarS)).getRectManager().b(ci7VarS);
                        h8hVar3.e = jB;
                        va9 va9Var = ci7VarS.Z.p;
                        h8hVar3.f = (((long) (va9Var.q + ((int) (jB >> 32)))) << 32) | (((long) (va9Var.t + ((int) (jB & 4294967295L)))) & 4294967295L);
                        i8hVar.a(h8hVar3, j7, j8, fArr, jCurrentTimeMillis);
                        h8hVar3 = h8hVar3.d;
                    }
                }
            }
            if (this.h) {
                i2 = 0;
                this.h = false;
                px6 px6Var2 = px6Var;
                jArr2 = (long[]) px6Var2.c;
                int i23 = px6Var2.b;
                jArr3 = (long[]) px6Var2.d;
                i7 = 0;
                for (i6 = 0; i6 < jArr2.length - 2 && i7 < jArr3.length - 2 && i6 < i23; i6 += 3) {
                    i8 = i6 + 2;
                    if (jArr2[i8] != 1125899906842623L) {
                        jArr3[i7] = jArr2[i6];
                        jArr3[i7 + 1] = jArr2[i6 + 1];
                        jArr3[i7 + 2] = jArr2[i8];
                        i7 += 3;
                    }
                }
                px6Var2.b = i7;
                px6Var2.c = jArr3;
                px6Var2.d = jArr2;
            } else {
                i2 = 0;
            }
            j4 = i8hVar.c;
            if (j4 <= jCurrentTimeMillis) {
                a3a a3aVar2 = i8hVar.a;
                objArr = a3aVar2.c;
                jArr = a3aVar2.a;
                length = jArr.length - 2;
                if (length >= 0) {
                    i3 = i2;
                    while (true) {
                        j5 = jArr[i3];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            i4 = 8 - ((~(i3 - length)) >>> 31);
                            j6 = j5;
                            for (i5 = i2; i5 < i4; i5++) {
                                if ((j6 & j3) < j2) {
                                    for (h8hVar2 = (h8h) objArr[(i3 << 3) + i5]; h8hVar2 != null; h8hVar2 = h8hVar2.d) {
                                    }
                                }
                                j6 >>= i;
                            }
                            if (i4 == i) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                h8hVar = i8hVar.b;
                if (h8hVar != null) {
                    while (h8hVar != null) {
                        h8hVar = h8hVar.d;
                    }
                }
                j4 = -1;
                i8hVar.c = -1L;
            }
            if (j4 > j) {
                j();
            }
        }
        i = 8;
        j2 = 128;
        j3 = 255;
        if (z) {
            j7 = i8hVar.d;
            j8 = i8hVar.e;
            fArr = i8hVar.g;
            h8hVar3 = i8hVar.b;
            if (h8hVar3 != null) {
                while (h8hVar3 != null) {
                    ci7 ci7VarS2 = rn3.S(h8hVar3.b);
                    long jB2 = ((gt) fi7.a(ci7VarS2)).getRectManager().b(ci7VarS2);
                    h8hVar3.e = jB2;
                    va9 va9Var2 = ci7VarS2.Z.p;
                    h8hVar3.f = (((long) (va9Var2.q + ((int) (jB2 >> 32)))) << 32) | (((long) (va9Var2.t + ((int) (jB2 & 4294967295L)))) & 4294967295L);
                    i8hVar.a(h8hVar3, j7, j8, fArr, jCurrentTimeMillis);
                    h8hVar3 = h8hVar3.d;
                }
            }
        }
        if (this.h) {
            i2 = 0;
            this.h = false;
            px6 px6Var3 = px6Var;
            jArr2 = (long[]) px6Var3.c;
            int i24 = px6Var3.b;
            jArr3 = (long[]) px6Var3.d;
            i7 = 0;
            while (i6 < jArr2.length - 2) {
                i8 = i6 + 2;
                if (jArr2[i8] != 1125899906842623L) {
                    jArr3[i7] = jArr2[i6];
                    jArr3[i7 + 1] = jArr2[i6 + 1];
                    jArr3[i7 + 2] = jArr2[i8];
                    i7 += 3;
                }
            }
            px6Var3.b = i7;
            px6Var3.c = jArr3;
            px6Var3.d = jArr2;
        } else {
            i2 = 0;
        }
        j4 = i8hVar.c;
        if (j4 <= jCurrentTimeMillis) {
            a3a a3aVar3 = i8hVar.a;
            objArr = a3aVar3.c;
            jArr = a3aVar3.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i3 = i2;
                while (true) {
                    j5 = jArr[i3];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        i4 = 8 - ((~(i3 - length)) >>> 31);
                        j6 = j5;
                        while (i5 < i4) {
                            if ((j6 & j3) < j2) {
                                while (h8hVar2 != null) {
                                }
                            }
                            j6 >>= i;
                        }
                        if (i4 == i) {
                            break;
                            break;
                        } else {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
            h8hVar = i8hVar.b;
            if (h8hVar != null) {
                while (h8hVar != null) {
                    h8hVar = h8hVar.d;
                }
            }
            j4 = -1;
            i8hVar.c = -1L;
        }
        if (j4 > j) {
            j();
        }
    }

    public final long b(ci7 ci7Var) {
        if (ci7Var.y == -4) {
            return 9223372034707292159L;
        }
        long j = ((long[]) this.c.c)[d(ci7Var)];
        return (((long) ((int) (j >> 32))) << 32) | (((long) ((int) j)) & 4294967295L);
    }

    public final int d(ci7 ci7Var) {
        int i = ci7Var.y;
        if (i == -4) {
            i = -4;
            break;
        }
        int i2 = ci7Var.t;
        px6 px6Var = this.c;
        long[] jArr = (long[]) px6Var.c;
        if (i < 0 || i >= px6Var.b - 2 || (((int) jArr[i + 2]) & 33554431) != (i2 & 33554431)) {
            int i3 = i2 & 33554431;
            int i4 = px6Var.b;
            i = 0;
            while (true) {
                if (i >= i4 - 2) {
                    i = -4;
                    break;
                }
                if ((((int) jArr[i + 2]) & 33554431) == i3) {
                    break;
                }
                i += 3;
            }
        }
        if (i == -4) {
            j17.a("LayoutNode " + ci7Var.t + " not found in RectList");
        }
        ci7Var.y = i;
        return i;
    }

    public final void e(ci7 ci7Var) {
        int i;
        ci7Var.u = true;
        aca acaVar = ci7Var.Y;
        va9 va9Var = ci7Var.Z.p;
        int iI0 = va9Var.i0();
        float fG0 = va9Var.g0();
        w3a w3aVar = this.l;
        w3aVar.a = 0.0f;
        w3aVar.b = 0.0f;
        w3aVar.c = iI0;
        w3aVar.d = fG0;
        for (gca gcaVar = (gca) acaVar.e; gcaVar != null; gcaVar = gcaVar.Q) {
            ci7 ci7Var2 = gcaVar.M;
            if (gcaVar == ((gca) ci7Var2.Y.e) && !ci7Var2.u) {
                long jB = b(ci7Var2);
                if (!r47.b(jB, 9223372034707292159L)) {
                    w3aVar.c((((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            s0b s0bVar = gcaVar.n0;
            if (s0bVar != null) {
                float[] fArrB = ((m56) s0bVar).b();
                if (!ual.N(fArrB)) {
                    vl8.d(fArrB, w3aVar);
                }
            }
            long j = gcaVar.Z;
            w3aVar.c((((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L));
        }
        int i2 = (int) w3aVar.a;
        int i3 = (int) w3aVar.b;
        int i4 = (int) w3aVar.c;
        int i5 = (int) w3aVar.d;
        int i6 = ci7Var.t;
        int i7 = ci7Var.y;
        px6 px6Var = this.c;
        int iD = -4;
        if (i7 != -4) {
            int iD2 = d(ci7Var);
            long[] jArr = (long[]) px6Var.c;
            jArr[iD2] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
            jArr[iD2 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
            int i8 = iD2 + 2;
            long j2 = jArr[i8];
            jArr[i8] = j2 | (((j2 >> 63) & 1) << 60);
        } else {
            ci7 ci7VarV = ci7Var.v();
            if (ci7VarV != null) {
                i = ci7VarV.t;
                iD = d(ci7VarV);
            } else {
                i = -1;
            }
            ci7Var.y = px6Var.f(i6, i2, i3, i4, i5, i, iD, acaVar.d(1024), acaVar.d(16), this.d.a.a(i6));
        }
        ci7Var.x = false;
        this.f = true;
        h4a h4aVarA = ci7Var.A();
        Object[] objArr = h4aVarA.q;
        int i9 = h4aVarA.u;
        for (int i10 = 0; i10 < i9; i10++) {
            ci7 ci7Var3 = (ci7) objArr[i10];
            if (ci7Var3.K()) {
                e(ci7Var3);
            }
        }
    }

    public final void g(ci7 ci7Var) {
        long j;
        boolean zK = ci7Var.K();
        aca acaVar = ci7Var.Y;
        if (zK && ci7Var.x) {
            ci7 ci7VarV = ci7Var.v();
            if (ci7VarV == null) {
                j = 0;
            } else if (ci7VarV.u) {
                j = 9223372034707292159L;
            } else {
                if (ci7VarV.w) {
                    ci7VarV.w = false;
                    ci7VarV.v = f(ci7VarV);
                }
                j = ci7VarV.v;
            }
            gca gcaVar = (gca) acaVar.e;
            if (r47.b(j, 9223372034707292159L) || c(gcaVar)) {
                e(ci7Var);
            } else if (ci7Var.u) {
                e(ci7Var);
                i(ci7Var);
            } else {
                long jD = r47.d(j, gcaVar.Z);
                va9 va9Var = ci7Var.Z.p;
                int iI0 = va9Var.i0();
                int iG0 = va9Var.g0();
                int i = ci7Var.y;
                px6 px6Var = this.c;
                if (i != -4) {
                    int iD = d(ci7Var);
                    if (ci7VarV != null) {
                        int iD2 = d(ci7VarV);
                        long[] jArr = (long[]) px6Var.c;
                        long j2 = jArr[iD2];
                        int i2 = ((int) (j2 >> 32)) + ((int) (jD >> 32));
                        int i3 = ((int) j2) + ((int) (jD & 4294967295L));
                        long j3 = jArr[iD];
                        int i4 = i2 - ((int) (j3 >> 32));
                        int i5 = i3 - ((int) j3);
                        int i6 = iD + 2;
                        long j4 = jArr[i6];
                        jArr[iD] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
                        jArr[iD + 1] = (((long) (iI0 + i2)) << 32) | (((long) (iG0 + i3)) & 4294967295L);
                        jArr[i6] = j4 | (((j4 >> 63) & 1) << 60);
                        if (i4 != 0 || i5 != 0) {
                            px6Var.i(iD, i4, i5, j4);
                        }
                    } else {
                        int iD3 = d(ci7Var);
                        int i7 = (int) (jD >> 32);
                        int i8 = (int) (jD & 4294967295L);
                        long[] jArr2 = (long[]) px6Var.c;
                        long j5 = jArr2[iD3];
                        jArr2[iD3] = (((long) i7) << 32) | (((long) i8) & 4294967295L);
                        jArr2[iD3 + 1] = (((long) (iI0 + i7)) << 32) | (((long) (iG0 + i8)) & 4294967295L);
                        int i9 = iD3 + 2;
                        long j6 = jArr2[i9];
                        jArr2[i9] = (((j6 >> 63) & 1) << 60) | j6;
                        int i10 = i7 - ((int) (j5 >> 32));
                        int i11 = i8 - ((int) j5);
                        if (i10 != 0 || i11 != 0) {
                            px6Var.i(iD3, i10, i11, j6);
                        }
                    }
                } else {
                    int i12 = ci7Var.t;
                    boolean zD = acaVar.d(1024);
                    boolean zD2 = acaVar.d(16);
                    boolean zA = this.d.a.a(i12);
                    if (ci7VarV != null) {
                        int i13 = ci7VarV.t;
                        int iD4 = d(ci7VarV);
                        int i14 = (int) (jD >> 32);
                        int i15 = (int) (jD & 4294967295L);
                        int i16 = i12 & 33554431;
                        long[] jArr3 = (long[]) px6Var.c;
                        if ((((int) jArr3[iD4 + 2]) & 33554431) != (33554431 & i13)) {
                            j17.a("Inserted child " + i16 + " without valid parent index or parent " + i13 + " not found");
                        }
                        long j7 = jArr3[iD4];
                        int i17 = ((int) (j7 >> 32)) + i14;
                        int i18 = ((int) j7) + i15;
                        ci7Var.y = px6Var.f(i16, i17, i18, i17 + iI0, i18 + iG0, i13, iD4, zD, zD2, zA);
                    } else {
                        int i19 = (int) (jD >> 32);
                        int i20 = (int) (jD & 4294967295L);
                        ci7Var.y = px6Var.f(i12, i19, i20, i19 + iI0, i20 + iG0, -1, -4, zD, zD2, zA);
                    }
                }
            }
            ci7Var.x = false;
            this.f = true;
            j();
        }
    }

    public final void h(ci7 ci7Var) {
        if (ci7Var.y != -4) {
            int iD = d(ci7Var);
            long[] jArr = (long[]) this.c.c;
            jArr[iD] = -1;
            jArr[iD + 1] = -1;
            jArr[iD + 2] = 1125899906842623L;
            ci7Var.y = -4;
            ci7Var.x = true;
            this.f = true;
            this.h = true;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void j() {
        n0 n0Var = this.i;
        byte b = 1;
        boolean z = n0Var != null;
        long j = this.d.c;
        if (j >= 0 || !z) {
            if (this.j == j && z) {
                return;
            }
            gt gtVar = this.b;
            if (n0Var != null) {
                gtVar.removeCallbacks(n0Var);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.j = jMax;
            n0 n0Var2 = new n0(this.k, b);
            gtVar.postDelayed(n0Var2, jMax - jCurrentTimeMillis);
            this.i = n0Var2;
        }
    }
}
