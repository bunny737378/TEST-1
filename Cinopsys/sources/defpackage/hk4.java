package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hk4 implements qnb {
    public final int q;
    public final w04 t;
    public final int u;
    public final int v;
    public final qj3 w;
    public final f4b x;

    public hk4(long j, w04 w04Var) {
        int i = ik9.a;
        int iN0 = w04Var.N0(48.0f);
        qj3 qj3Var = new qj3((byte) 4);
        this.q = (int) j;
        this.t = w04Var;
        this.u = iN0;
        this.v = 0;
        this.w = qj3Var;
        this.x = tl8.B(new yfi(v7h.I(0.5f, 0.5f)));
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00bb A[LOOP:1: B:30:0x00bb->B:42:0x00f5, LOOP_START, PHI: r4
      0x00bb: PHI (r4v13 int) = (r4v1 int), (r4v14 int) binds: [B:29:0x00b9, B:42:0x00f5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:35:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e2 A[EDGE_INSN: B:39:0x00e2->B:44:0x00f9 BREAK  A[LOOP:1: B:30:0x00bb->B:42:0x00f5]] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ec A[EDGE_INSN: B:40:0x00ec->B:44:0x00f9 BREAK  A[LOOP:1: B:30:0x00bb->B:42:0x00f5]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00f3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00f5 A[LOOP:1: B:30:0x00bb->B:42:0x00f5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x00f8 A[EDGE_INSN: B:43:0x00f8->B:44:0x00f9 BREAK  A[LOOP:1: B:30:0x00bb->B:42:0x00f5]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0119 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x011b  */
    /* JADX WARN: Code duplicated, block: B:48:0x011d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0123  */
    /* JADX WARN: Code duplicated, block: B:51:0x0126  */
    /* JADX WARN: Code duplicated, block: B:53:0x013d  */
    /* JADX WARN: Code duplicated, block: B:54:0x013f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0145  */
    /* JADX WARN: Code duplicated, block: B:57:0x0148  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00f8 A[SYNTHETIC] */
    @Override // defpackage.qnb
    public final long d(long j, long j2, w47 w47Var, eh7 eh7Var) {
        float f;
        int i;
        int i2;
        int i3;
        int iU;
        w47 w47VarG;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        float fMin;
        int iC;
        int i12;
        int i13;
        int i14;
        int iU2;
        rk9 rk9Var = new rk9(j, j2, w47Var, eh7Var);
        oj8 oj8Var = oj8.v;
        z2a z2aVar = (z2a) ((md9) oj8Var.t).j(rk9Var);
        z2a z2aVar2 = (z2a) ((md9) oj8Var.u).j(rk9Var);
        long j3 = this.q;
        float fA = ef4.a(j3);
        w04 w04Var = this.t;
        int iN0 = w04Var.N0(fA);
        eh7 eh7Var2 = eh7.q;
        int i15 = iN0 * (eh7Var == eh7Var2 ? 1 : -1);
        int iN1 = w04Var.N0(ef4.b(j3));
        u47 u47VarB0 = zsk.b0(0, z2aVar.b);
        int i16 = u47VarB0.q;
        int i17 = u47VarB0.t;
        float fMin2 = 1.0f;
        if (i16 <= i17) {
            while (true) {
                int iC2 = z2aVar.c(i16) + i15;
                f = 2.0f;
                int i18 = this.v;
                if (iC2 >= i18 && iC2 + ((int) (j2 >> 32)) <= ((int) (j >> 32)) - i18) {
                    i = iC2;
                    break;
                }
                if (i16 == z2aVar.b - 1) {
                    int i19 = (int) (j2 >> 32);
                    int i20 = (int) (j >> 32);
                    if (i19 >= i20 - (i18 << 1)) {
                        iU2 = lra.d(1.0f, eh7Var == eh7Var2 ? 0.0f : -0.0f, (i20 - i19) / 2.0f);
                    } else {
                        iU2 = zsk.u(iC2, i18, (i20 - i18) - i19);
                    }
                    i = iU2;
                    break;
                }
                if (i16 != i17) {
                    i16++;
                }
            }
            u47 u47VarB1 = zsk.b0(0, z2aVar2.b);
            i2 = u47VarB1.q;
            i3 = u47VarB1.t;
            if (i2 <= i3) {
                iU = 0;
                break;
            }
            while (true) {
                iC = z2aVar2.c(i2) + iN1;
                i12 = this.u;
                if (iC >= i12 && ((int) (j2 & 4294967295L)) + iC <= ((int) (j & 4294967295L)) - i12) {
                    iU = iC;
                    break;
                }
                if (i2 != z2aVar2.b - 1) {
                    if (i2 == i3) {
                        iU = 0;
                        break;
                    }
                    i2++;
                } else {
                    i13 = (int) (j2 & 4294967295L);
                    i14 = (int) (j & 4294967295L);
                    if (i13 < i14 - (i12 << 1)) {
                        iU = zsk.u(iC, i12, (i14 - i12) - i13);
                        break;
                    }
                    iU = Math.round(((i14 - i13) / f) * 1.0f);
                    break;
                }
            }
            long j4 = (((long) i) << 32) | (((long) iU) & 4294967295L);
            w47VarG = jn4.g(j4, j2);
            int i21 = ik9.a;
            i4 = w47VarG.a;
            i5 = w47VarG.d;
            i6 = w47VarG.c;
            i7 = w47VarG.b;
            i8 = w47Var.c;
            i9 = w47Var.b;
            i10 = w47Var.d;
            i11 = w47Var.a;
            if (i4 >= i8) {
                fMin = 0.0f;
            } else if (i6 <= i11) {
                fMin = 1.0f;
            } else if (w47VarG.e() == 0) {
                fMin = 0.0f;
            } else {
                fMin = (((Math.min(w47Var.c, i6) + Math.max(i11, i4)) / 2) - i4) / w47VarG.e();
            }
            if (i7 >= i10) {
                fMin2 = 0.0f;
            } else if (i5 > i9) {
                if (w47VarG.b() == 0) {
                    fMin2 = 0.0f;
                } else {
                    fMin2 = (((Math.min(i10, i5) + Math.max(i9, i7)) / 2) - i7) / w47VarG.b();
                }
            }
            this.x.setValue(new yfi(v7h.I(fMin, fMin2)));
            return j4;
        }
        f = 2.0f;
        i = 0;
        u47 u47VarB2 = zsk.b0(0, z2aVar2.b);
        i2 = u47VarB2.q;
        i3 = u47VarB2.t;
        if (i2 <= i3) {
            iU = 0;
            break;
        }
        while (true) {
            iC = z2aVar2.c(i2) + iN1;
            i12 = this.u;
            if (iC >= i12) {
                if (i2 != z2aVar2.b - 1) {
                    if (i2 == i3) {
                        iU = 0;
                        break;
                    }
                    i2++;
                } else {
                    i13 = (int) (j2 & 4294967295L);
                    i14 = (int) (j & 4294967295L);
                    if (i13 < i14 - (i12 << 1)) {
                        iU = zsk.u(iC, i12, (i14 - i12) - i13);
                        break;
                    }
                    iU = Math.round(((i14 - i13) / f) * 1.0f);
                    break;
                }
            } else if (i2 != z2aVar2.b - 1) {
                if (i2 == i3) {
                    iU = 0;
                    break;
                }
                i2++;
            } else {
                i13 = (int) (j2 & 4294967295L);
                i14 = (int) (j & 4294967295L);
                if (i13 < i14 - (i12 << 1)) {
                    iU = zsk.u(iC, i12, (i14 - i12) - i13);
                    break;
                }
                iU = Math.round(((i14 - i13) / f) * 1.0f);
                break;
            }
        }
        long j5 = (((long) i) << 32) | (((long) iU) & 4294967295L);
        w47VarG = jn4.g(j5, j2);
        int i22 = ik9.a;
        i4 = w47VarG.a;
        i5 = w47VarG.d;
        i6 = w47VarG.c;
        i7 = w47VarG.b;
        i8 = w47Var.c;
        i9 = w47Var.b;
        i10 = w47Var.d;
        i11 = w47Var.a;
        if (i4 >= i8) {
            fMin = 0.0f;
        } else if (i6 <= i11) {
            fMin = 1.0f;
        } else if (w47VarG.e() == 0) {
            fMin = 0.0f;
        } else {
            fMin = (((Math.min(w47Var.c, i6) + Math.max(i11, i4)) / 2) - i4) / w47VarG.e();
        }
        if (i7 >= i10) {
            fMin2 = 0.0f;
        } else if (i5 > i9) {
            if (w47VarG.b() == 0) {
                fMin2 = 0.0f;
            } else {
                fMin2 = (((Math.min(i10, i5) + Math.max(i9, i7)) / 2) - i7) / w47VarG.b();
            }
        }
        this.x.setValue(new yfi(v7h.I(fMin, fMin2)));
        return j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hk4) {
            hk4 hk4Var = (hk4) obj;
            return ((long) this.q) == ((long) hk4Var.q) && e77.i(this.t, hk4Var.t) && this.u == hk4Var.u && this.v == hk4Var.v && this.w == hk4Var.w;
        }
        return false;
    }

    public final int hashCode() {
        return this.w.hashCode() + bjb.b(this.v, bjb.b(this.u, (oj8.v.hashCode() + ((this.t.hashCode() + (Long.hashCode(this.q) * 31)) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "DropdownMenuPositionProvider(contentOffset=" + ef4.c(this.q) + ", density=" + this.t + ", dropdownMenuAnchorPosition=" + oj8.v + ", verticalMargin=" + this.u + ", horizontalMargin=" + this.v + ", onPositionCalculated=" + this.w + ")";
    }
}
