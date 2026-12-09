package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class og8 extends lib implements ft9, u0b, ab9 {
    public static final mn6 K = new mn6(17);
    public static final mn6 L = new mn6(18);
    public gt5 A;
    public mib B;
    public y3a C;
    public boolean D;
    public y3a E;
    public boolean F;
    public boolean G;
    public final pg8 H = new pg8(this, 0);
    public cid I;
    public y3a J;
    public lg8 x;
    public gt5 y;
    public ut5 z;

    public static void R0(gca gcaVar) {
        di7 di7Var;
        gca gcaVar2 = gcaVar.P;
        ci7 ci7Var = gcaVar.M;
        if (!e77.i(gcaVar2 != null ? gcaVar2.M : null, ci7Var)) {
            ci7Var.Z.p.Q.f();
            return;
        }
        an anVarP = ci7Var.Z.p.p();
        if (anVarP == null || (di7Var = ((va9) anVarP).Q) == null) {
            return;
        }
        di7Var.f();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0108  */
    /* JADX WARN: Code duplicated, block: B:65:0x015c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x015e A[LOOP:4: B:53:0x011c->B:66:0x015e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x0161 A[EDGE_INSN: B:87:0x0161->B:67:0x0161 BREAK  A[LOOP:4: B:53:0x011c->B:66:0x015e], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void A0(ci7 ci7Var, bl6 bl6Var) {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        long j6;
        int i2;
        int i3;
        int i4;
        y3a y3aVar = this.J;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (y3aVar != null) {
            Object[] objArr = y3aVar.c;
            long[] jArr3 = y3aVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                z3a z3aVar = (z3a) objArr[(i6 << 3) + i8];
                                j5 = j7;
                                Object[] objArr2 = z3aVar.b;
                                long[] jArr4 = z3aVar.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    j6 = j8;
                                    int i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        int i11 = length2;
                                        long j10 = jArr4[i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i12 = 8 - ((~(i9 - i11)) >>> 31);
                                            int i13 = 0;
                                            while (i13 < i12) {
                                                if ((j10 & 255) < j6) {
                                                    int i14 = (i9 << 3) + i13;
                                                    ci7 ci7Var2 = (ci7) ((j8j) objArr2[i14]).get();
                                                    i3 = i13;
                                                    if (ci7Var2 != null) {
                                                        boolean zJ = ci7Var2.J();
                                                        i4 = i8;
                                                        if (zJ) {
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                    }
                                                    z3aVar.m(i14);
                                                } else {
                                                    i3 = i13;
                                                    i4 = i8;
                                                }
                                                j10 >>= i10;
                                                i13 = i3 + 1;
                                                i8 = i4;
                                            }
                                            i = i8;
                                            if (i12 != i10) {
                                                break;
                                            }
                                        } else {
                                            i = i8;
                                        }
                                        length2 = i11;
                                        if (i9 == length2) {
                                            break;
                                        }
                                        i9++;
                                        jArr3 = jArr2;
                                        j9 = j4;
                                        i8 = i;
                                        i10 = 8;
                                    }
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = i8;
                                    j6 = j8;
                                }
                                i2 = 8;
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = i8;
                                c2 = c3;
                                j5 = j7;
                                j6 = j8;
                                i2 = i5;
                            }
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    jArr3 = jArr;
                    i5 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 255;
                j3 = 128;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 255;
            j3 = 128;
        }
        y3a y3aVar2 = this.J;
        if (y3aVar2 != null) {
            long[] jArr5 = y3aVar2.a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i15 = 0;
                while (true) {
                    long j11 = jArr5[i15];
                    if ((((~j11) << c) & j11 & j) == j) {
                        if (i15 != length3) {
                            break;
                            break;
                        }
                        i15++;
                    } else {
                        int i16 = 8 - ((~(i15 - length3)) >>> 31);
                        for (int i17 = 0; i17 < i16; i17++) {
                            if ((j11 & j2) < j3) {
                                int i18 = (i15 << 3) + i17;
                                if (((z3a) y3aVar2.c[i18]).g()) {
                                    y3aVar2.l(i18);
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i16 != 8) {
                            break;
                        } else if (i15 != length3) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
            }
        }
        y3a y3aVar3 = this.J;
        if (y3aVar3 == null) {
            y3aVar3 = new y3a();
            this.J = y3aVar3;
        }
        Object objG = y3aVar3.g(bl6Var);
        if (objG == null) {
            objG = new z3a();
            y3aVar3.m(bl6Var, objG);
        }
        ((z3a) objG).k(new j8j(ci7Var));
    }

    @Override // defpackage.ab9
    public final xa9 B(int i, int i2, xs xsVar, m0 m0Var, p0 p0Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            j17.c("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new ng8(i, i2, xsVar, m0Var, p0Var, this);
    }

    public abstract int B0(vm vmVar);

    /* JADX WARN: Code duplicated, block: B:114:0x01a4 A[EDGE_INSN: B:114:0x01a4->B:92:0x01a4 BREAK  A[LOOP:6: B:75:0x015e->B:91:0x01a1], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x019f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x01a1 A[LOOP:6: B:75:0x015e->B:91:0x01a1, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public final void D0(final mib mibVar, final long j, final long j2) {
        boolean z;
        char c;
        long j3;
        long j4;
        long j5;
        ci7 ci7Var;
        boolean z2;
        int i;
        char c2;
        long j6;
        v0b snapshotObserver;
        y3a y3aVar = this.J;
        cid cidVar = this.I;
        if (cidVar == null) {
            cidVar = new cid();
            this.I = cidVar;
        }
        cid cidVar2 = cidVar;
        gt gtVar = K0().G;
        if (gtVar != null && (snapshotObserver = gtVar.getSnapshotObserver()) != null) {
            snapshotObserver.a.d(mibVar, K, new et5() { // from class: kg8
                @Override // defpackage.et5
                public final Object b() {
                    og8 og8Var = this.q;
                    og8Var.P0().t = false;
                    og8Var.P0().u = j;
                    og8Var.P0().v = j2;
                    gt5 gt5VarG = mibVar.q.g();
                    if (gt5VarG != null) {
                        gt5VarG.j(og8Var.P0());
                    }
                    return woi.a;
                }
            });
        }
        boolean zU0 = u0();
        z3a z3aVar = cidVar2.e;
        z3a z3aVar2 = cidVar2.f;
        int i2 = cidVar2.a;
        for (int i3 = 0; i3 < i2; i3++) {
            byte b = cidVar2.d[i3];
            if (b == 3) {
                bl6 bl6Var = cidVar2.b[i3];
                bl6Var.getClass();
                z3aVar2.k(bl6Var);
            } else if (b != 0 && y3aVar != null) {
                bl6 bl6Var2 = cidVar2.b[i3];
                bl6Var2.getClass();
                z3a z3aVar3 = (z3a) y3aVar.k(bl6Var2);
                if (z3aVar3 != null) {
                    z3aVar.j(z3aVar3);
                }
            }
        }
        int i4 = cidVar2.a;
        int i5 = 0;
        for (int i6 = 0; i6 < i4; i6++) {
            byte[] bArr = cidVar2.d;
            if (bArr[i6] == 2) {
                i5++;
            } else if (i5 > 0) {
                bl6[] bl6VarArr = cidVar2.b;
                bl6VarArr[i6 - i5] = bl6VarArr[i6];
            }
            bArr[i6] = 2;
        }
        int i7 = cidVar2.a;
        for (int i8 = i7 - i5; i8 < i7; i8++) {
            cidVar2.b[i8] = null;
        }
        cidVar2.a -= i5;
        og8 og8VarM0 = M0();
        Object[] objArr = z3aVar2.b;
        long[] jArr = z3aVar2.a;
        int length = jArr.length - 2;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i9 = 8;
        if (length >= 0) {
            j4 = 128;
            int i10 = 0;
            while (true) {
                long j8 = jArr[i10];
                j5 = 255;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j8 & 255) < 128) {
                            c2 = c3;
                            bl6 bl6Var3 = (bl6) objArr[(i10 << 3) + i12];
                            j6 = j7;
                            og8 og8Var = og8VarM0 == null ? this : og8VarM0;
                            i = i9;
                            og8 og8Var2 = og8Var;
                            while (true) {
                                cid cidVar3 = og8Var2.I;
                                if (cidVar3 != null) {
                                    z2 = zU0;
                                    if (ze0.v0(cidVar3.b, bl6Var3)) {
                                        break;
                                    } else {
                                        break;
                                    }
                                }
                                z2 = zU0;
                                og8 og8VarM1 = og8Var2.M0();
                                if (og8VarM1 == null) {
                                    break;
                                }
                                og8Var2 = og8VarM1;
                                zU0 = z2;
                            }
                            y3a y3aVar2 = og8Var2.J;
                            z3a z3aVar4 = y3aVar2 != null ? (z3a) y3aVar2.k(bl6Var3) : null;
                            if (z3aVar4 != null) {
                                og8Var.V0(z3aVar4);
                            }
                        } else {
                            z2 = zU0;
                            i = i9;
                            c2 = c3;
                            j6 = j7;
                        }
                        j8 >>= i;
                        i12++;
                        c3 = c2;
                        j7 = j6;
                        i9 = i;
                        zU0 = z2;
                    }
                    z = zU0;
                    c = c3;
                    j3 = j7;
                    if (i11 != i9) {
                        break;
                    }
                } else {
                    z = zU0;
                    c = c3;
                    j3 = j7;
                }
                if (i10 == length) {
                    break;
                }
                i10++;
                c3 = c;
                j7 = j3;
                zU0 = z;
                i9 = 8;
            }
        } else {
            z = zU0;
            c = 7;
            j3 = -9187201950435737472L;
            j4 = 128;
            j5 = 255;
        }
        z3aVar2.b();
        Object[] objArr2 = z3aVar.b;
        long[] jArr2 = z3aVar.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i13 = 0;
            while (true) {
                long j9 = jArr2[i13];
                if ((((~j9) << c) & j9 & j3) == j3) {
                    if (i13 != length2) {
                        break;
                        break;
                    }
                    i13++;
                } else {
                    int i14 = 8 - ((~(i13 - length2)) >>> 31);
                    for (int i15 = 0; i15 < i14; i15++) {
                        if ((j9 & j5) < j4 && (ci7Var = (ci7) ((j8j) objArr2[(i13 << 3) + i15]).get()) != null) {
                            if (z) {
                                ci7Var.W(false);
                            } else {
                                ci7Var.Y(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i14 != 8) {
                        break;
                    } else if (i13 != length2) {
                        break;
                    } else {
                        i13++;
                    }
                }
            }
        }
        z3aVar.b();
    }

    public boolean E() {
        return K0().J();
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x01c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00db  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x0108  */
    /* JADX WARN: Code duplicated, block: B:62:0x0115  */
    /* JADX WARN: Code duplicated, block: B:63:0x0119  */
    /* JADX WARN: Code duplicated, block: B:68:0x0134  */
    /* JADX WARN: Code duplicated, block: B:70:0x013b A[LOOP:2: B:45:0x00be->B:70:0x013b, LOOP_END] */
    public final void F0(xa9 xa9Var) {
        char c;
        long j;
        long j2;
        long J;
        long jA;
        y3a y3aVar;
        Object[] objArr;
        Object[] objArr2;
        long[] jArr;
        int length;
        int i;
        long j3;
        int i2;
        long[] jArr2;
        Object[] objArr3;
        Object[] objArr4;
        int i3;
        int i4;
        long[] jArr3;
        Object[] objArr5;
        Object[] objArr6;
        int i5;
        lg8 lg8Var;
        bl6 bl6Var;
        boolean z;
        long j4;
        if (this.G) {
            return;
        }
        gt5 gt5VarG = xa9Var.g();
        ut5 ut5VarF = xa9Var.f();
        gt5 gt5VarE = xa9Var.e();
        long jA2 = 0;
        lg8 lg8Var2 = null;
        if (ut5VarF == null) {
            long J2 = 9223372034707292159L;
            if (gt5VarG == null) {
                Z0();
                this.y = null;
                this.z = null;
                this.A = null;
                lg8 lg8Var3 = this.x;
                if (lg8Var3 != null) {
                    lg8Var3.t = false;
                    lg8Var3.u = 9223372034707292159L;
                    return;
                }
                return;
            }
            this.z = null;
            this.A = null;
            boolean z2 = this.y != gt5VarG;
            if (!z2 && P0().t) {
                dh7 dh7VarI0 = I0();
                J2 = bv3.J(dh7VarI0.F(0L));
                jA2 = dh7VarI0.a();
                z2 = (r47.b(J2, P0().u) && a57.b(jA2, P0().v)) ? false : true;
            }
            if (z2) {
                mib mibVar = this.B;
                if (mibVar != null) {
                    mibVar.q = xa9Var;
                } else {
                    mibVar = new mib(xa9Var, this, null);
                    this.B = mibVar;
                }
                D0(mibVar, J2, jA2);
                this.y = xa9Var.g();
                return;
            }
            return;
        }
        if (ut5VarF != this.z || gt5VarE != this.A) {
            this.z = ut5VarF;
            this.A = gt5VarE;
            Z0();
            return;
        }
        y3a y3aVar2 = this.E;
        long j5 = -9187201950435737472L;
        int i6 = 8;
        if (y3aVar2 != null) {
            Object[] objArr7 = y3aVar2.c;
            long[] jArr4 = y3aVar2.a;
            j = 128;
            int length2 = jArr4.length - 2;
            if (length2 >= 0) {
                c = 7;
                int i7 = 0;
                while (true) {
                    long j6 = jArr4[i7];
                    j2 = 255;
                    if ((((~j6) << 7) & j6 & j5) != j5) {
                        int i8 = 8 - ((~(i7 - length2)) >>> 31);
                        int i9 = 0;
                        while (i9 < i8) {
                            if ((j6 & 255) < 128) {
                                j4 = j5;
                                lg8 lg8Var4 = (lg8) objArr7[(i7 << 3) + i9];
                                if (lg8Var4.t) {
                                    lg8Var2 = lg8Var4;
                                }
                            } else {
                                j4 = j5;
                            }
                            j6 >>= 8;
                            i9++;
                            j5 = j4;
                        }
                        j5 = j5;
                        if (i8 != 8) {
                            break;
                        }
                    } else {
                        j5 = j5;
                    }
                    if (i7 == length2) {
                        break;
                    }
                    i7++;
                    j5 = j5;
                }
            } else {
                c = 7;
            }
            if (lg8Var2 != null) {
                return;
            }
            dh7 dh7VarI1 = I0();
            J = bv3.J(dh7VarI1.F(0L));
            jA = dh7VarI1.a();
            if ((!r47.b(J, lg8Var2.u) && a57.b(jA, lg8Var2.v)) || (y3aVar = this.E) == null) {
                return;
            }
            objArr = y3aVar.b;
            objArr2 = y3aVar.c;
            jArr = y3aVar.a;
            length = jArr.length - 2;
            if (length >= 0) {
                return;
            }
            i = 0;
            while (true) {
                j3 = jArr[i];
                i2 = i6;
                if ((((~j3) << c) & j3 & j5) != j5) {
                    i3 = 8 - ((~(i - length)) >>> 31);
                    i4 = 0;
                    while (i4 < i3) {
                        if ((j3 & j2) < j) {
                            int i10 = (i << 3) + i4;
                            Object obj = objArr[i10];
                            i5 = i2;
                            lg8Var = (lg8) objArr2[i10];
                            bl6Var = (bl6) obj;
                            jArr3 = jArr;
                            if (lg8Var.t) {
                                objArr5 = objArr;
                                objArr6 = objArr2;
                                z = a57.b(lg8Var.v, jA) || !r47.b(lg8Var.u, J);
                                lg8Var.v = jA;
                                lg8Var.u = J;
                                lg8Var.t = false;
                                if (z) {
                                    a1(bl6Var);
                                }
                            } else {
                                objArr5 = objArr;
                                objArr6 = objArr2;
                            }
                            lg8Var.v = jA;
                            lg8Var.u = J;
                            lg8Var.t = false;
                            if (z) {
                                a1(bl6Var);
                            }
                        } else {
                            jArr3 = jArr;
                            objArr5 = objArr;
                            objArr6 = objArr2;
                            i5 = i2;
                        }
                        j3 >>= i5;
                        i4++;
                        objArr = objArr5;
                        jArr = jArr3;
                        i2 = i5;
                        objArr2 = objArr6;
                    }
                    jArr2 = jArr;
                    objArr3 = objArr;
                    objArr4 = objArr2;
                    if (i3 != i2) {
                        return;
                    }
                } else {
                    jArr2 = jArr;
                    objArr3 = objArr;
                    objArr4 = objArr2;
                }
                if (i != length) {
                    return;
                }
                i++;
                objArr = objArr3;
                i6 = i2;
                jArr = jArr2;
                objArr2 = objArr4;
            }
        } else {
            c = 7;
            j = 128;
        }
        j2 = 255;
        if (lg8Var2 != null) {
            return;
        }
        dh7 dh7VarI2 = I0();
        J = bv3.J(dh7VarI2.F(0L));
        jA = dh7VarI2.a();
        if (!r47.b(J, lg8Var2.u)) {
        }
        objArr = y3aVar.b;
        objArr2 = y3aVar.c;
        jArr = y3aVar.a;
        length = jArr.length - 2;
        if (length >= 0) {
            return;
        }
        i = 0;
        while (true) {
            j3 = jArr[i];
            i2 = i6;
            if ((((~j3) << c) & j3 & j5) != j5) {
                i3 = 8 - ((~(i - length)) >>> 31);
                i4 = 0;
                while (i4 < i3) {
                    if ((j3 & j2) < j) {
                        int i11 = (i << 3) + i4;
                        Object obj2 = objArr[i11];
                        i5 = i2;
                        lg8Var = (lg8) objArr2[i11];
                        bl6Var = (bl6) obj2;
                        jArr3 = jArr;
                        if (lg8Var.t) {
                            objArr5 = objArr;
                            objArr6 = objArr2;
                            if (a57.b(lg8Var.v, jA)) {
                            }
                            lg8Var.v = jA;
                            lg8Var.u = J;
                            lg8Var.t = false;
                            if (z) {
                                a1(bl6Var);
                            }
                        } else {
                            objArr5 = objArr;
                            objArr6 = objArr2;
                        }
                        lg8Var.v = jA;
                        lg8Var.u = J;
                        lg8Var.t = false;
                        if (z) {
                            a1(bl6Var);
                        }
                    } else {
                        jArr3 = jArr;
                        objArr5 = objArr;
                        objArr6 = objArr2;
                        i5 = i2;
                    }
                    j3 >>= i5;
                    i4++;
                    objArr = objArr5;
                    jArr = jArr3;
                    i2 = i5;
                    objArr2 = objArr6;
                }
                jArr2 = jArr;
                objArr3 = objArr;
                objArr4 = objArr2;
                if (i3 != i2) {
                    return;
                }
            } else {
                jArr2 = jArr;
                objArr3 = objArr;
                objArr4 = objArr2;
            }
            if (i != length) {
                return;
            }
            i++;
            objArr = objArr3;
            i6 = i2;
            jArr = jArr2;
            objArr2 = objArr4;
        }
    }

    public abstract og8 G0();

    public abstract dh7 I0();

    public abstract boolean J0();

    public abstract ci7 K0();

    public abstract xa9 L0();

    public abstract og8 M0();

    public abstract long O0();

    public final lg8 P0() {
        lg8 lg8Var = this.x;
        if (lg8Var != null) {
            return lg8Var;
        }
        lg8 lg8Var2 = new lg8(this, null);
        this.x = lg8Var2;
        return lg8Var2;
    }

    @Override // defpackage.ft9
    public final void Q(boolean z) {
        og8 og8VarM0 = M0();
        ci7 ci7VarK0 = og8VarM0 != null ? og8VarM0.K0() : null;
        if (e77.i(ci7VarK0, K0())) {
            this.D = z;
            return;
        }
        if ((ci7VarK0 != null ? ci7VarK0.Z.d : null) != yh7.u) {
            if ((ci7VarK0 != null ? ci7VarK0.Z.d : null) != yh7.v) {
                return;
            }
        }
        this.D = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void V0(z3a z3aVar) {
        ci7 ci7Var;
        Object[] objArr = z3aVar.b;
        long[] jArr = z3aVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128 && (ci7Var = (ci7) ((j8j) objArr[(i << 3) + i3]).get()) != null) {
                        if (u0()) {
                            ci7Var.W(false);
                        } else {
                            ci7Var.Y(false);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.ab9
    public final xa9 X(int i, int i2, Map map, p60 p60Var, gt5 gt5Var) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            j17.c("Size(" + i + " x " + i2 + ") is out of range. Each dimension must be between 0 and 16777215.");
        }
        return new mg8(i, i2, map, p60Var, gt5Var, this);
    }

    public abstract void Y0();

    /* JADX WARN: Code duplicated, block: B:24:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x006a A[LOOP:1: B:13:0x0038->B:25:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00af A[LOOP:3: B:33:0x007e->B:43:0x00af, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x006f A[EDGE_INSN: B:48:0x006f->B:27:0x006f BREAK  A[LOOP:1: B:13:0x0038->B:25:0x006a], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4 A[EDGE_INSN: B:54:0x00b4->B:44:0x00b4 BREAK  A[LOOP:3: B:33:0x007e->B:43:0x00af], SYNTHETIC] */
    public final void Z0() {
        long j;
        p3a p3aVar;
        cid cidVar = this.I;
        if (cidVar != null) {
            int i = cidVar.a;
            for (int i2 = 0; i2 < i; i2++) {
                cidVar.b[i2] = null;
                cidVar.c[i2] = Float.NaN;
                cidVar.d[i2] = 0;
            }
            cidVar.a = 0;
        }
        y3a y3aVar = this.E;
        long j2 = 255;
        if (y3aVar != null) {
            Object[] objArr = y3aVar.c;
            long[] jArr = y3aVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i3 = 0;
                while (true) {
                    long j3 = jArr[i3];
                    j = 128;
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        int i4 = 8 - ((~(i3 - length)) >>> 31);
                        for (int i5 = 0; i5 < i4; i5++) {
                            if ((j3 & 255) < 128 && (p3aVar = ((lg8) objArr[(i3 << 3) + i5]).w) != null) {
                                p3aVar.e();
                            }
                            j3 >>= 8;
                        }
                        if (i4 != 8) {
                            break;
                        } else if (i3 != length) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                }
            } else {
                j = 128;
            }
        } else {
            j = 128;
        }
        y3a y3aVar2 = this.J;
        if (y3aVar2 == null) {
            return;
        }
        Object[] objArr2 = y3aVar2.c;
        long[] jArr2 = y3aVar2.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i6 = 0;
            while (true) {
                long j4 = jArr2[i6];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8 - ((~(i6 - length2)) >>> 31);
                    int i8 = 0;
                    while (i8 < i7) {
                        if ((j4 & j2) < j) {
                            V0((z3a) objArr2[(i6 << 3) + i8]);
                        }
                        j4 >>= 8;
                        i8++;
                        j2 = 255;
                    }
                    if (i7 != 8) {
                        break;
                    }
                    if (i6 != length2) {
                        break;
                    }
                    i6++;
                    j2 = 255;
                } else if (i6 != length2) {
                    break;
                    break;
                } else {
                    i6++;
                    j2 = 255;
                }
            }
        }
        y3aVar2.a();
    }

    public final void a1(bl6 bl6Var) {
        int iT0;
        cid cidVar = this.I;
        if (cidVar != null && (iT0 = ze0.T0(cidVar.b, bl6Var)) >= 0) {
            bl6[] bl6VarArr = cidVar.b;
            int i = iT0 + 1;
            ze0.z0(iT0, i, cidVar.a, bl6VarArr, bl6VarArr);
            bl6[] bl6VarArr2 = cidVar.b;
            int i2 = cidVar.a;
            bl6VarArr2[i2 - 1] = null;
            float[] fArr = cidVar.c;
            System.arraycopy(fArr, i, fArr, iT0, i2 - i);
            byte[] bArr = cidVar.d;
            ze0.x0(iT0, i, cidVar.a, bArr, bArr);
            cidVar.a--;
        }
        y3a y3aVar = this.J;
        z3a z3aVar = y3aVar != null ? (z3a) y3aVar.g(bl6Var) : null;
        if (z3aVar != null) {
            V0(z3aVar);
            z3aVar.b();
        }
        y3a y3aVar2 = this.E;
        lg8 lg8Var = y3aVar2 != null ? (lg8) y3aVar2.g(bl6Var) : null;
        p3a p3aVar = lg8Var != null ? lg8Var.w : null;
        if (p3aVar != null) {
            while (p3aVar.k()) {
                a1((bl6) p3aVar.m(p3aVar.b - 1));
            }
        }
    }

    @Override // defpackage.lib
    public final int f0(vm vmVar) {
        int iB0;
        if (!J0() || (iB0 = B0(vmVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = vmVar instanceof gyi;
        long j = this.w;
        return iB0 + ((int) (z ? j >> 32 : j & 4294967295L));
    }

    @Override // defpackage.w67
    public boolean u0() {
        return false;
    }
}
