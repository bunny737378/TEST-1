package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hqh {
    public static final s1b a = new s1b(8.0f, 4.0f, 8.0f, 4.0f);

    /* JADX WARN: Code duplicated, block: B:100:0x0105  */
    /* JADX WARN: Code duplicated, block: B:102:0x010b  */
    /* JADX WARN: Code duplicated, block: B:103:0x010e  */
    /* JADX WARN: Code duplicated, block: B:107:0x011b  */
    /* JADX WARN: Code duplicated, block: B:108:0x011d  */
    /* JADX WARN: Code duplicated, block: B:111:0x0126  */
    /* JADX WARN: Code duplicated, block: B:113:0x0136  */
    /* JADX WARN: Code duplicated, block: B:125:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0158  */
    /* JADX WARN: Code duplicated, block: B:128:0x015d  */
    /* JADX WARN: Code duplicated, block: B:131:0x0164  */
    /* JADX WARN: Code duplicated, block: B:134:0x0170  */
    /* JADX WARN: Code duplicated, block: B:137:0x017b  */
    /* JADX WARN: Code duplicated, block: B:140:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:143:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:31:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:42:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:58:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:85:0x00df  */
    /* JADX WARN: Code duplicated, block: B:86:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:96:0x00fd  */
    public static final void a(final kqh kqhVar, sr9 sr9Var, float f, fje fjeVar, long j, long j2, final cz2 cz2Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        int i5;
        float f2;
        int i6;
        fje fjeVarB;
        long jE;
        long jE2;
        int i7;
        int i8;
        boolean z;
        final sr9 sr9Var3;
        final float f3;
        final long j3;
        final long j4;
        final fje fjeVar2;
        f0d f0dVarW;
        int i9;
        uu5Var.k0(-343758958);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var.g(kqhVar) : uu5Var.i(kqhVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 1;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            if ((i2 & 2) != 0) {
                i3 |= 384;
            } else if ((i & 384) == 0) {
                if (uu5Var.g(null)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            i5 = i2 & 4;
            if (i5 != 0) {
                if ((i & 3072) == 0) {
                    f2 = f;
                    if (uu5Var.d(f2)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i3 |= i6;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 8) == 0) {
                        fjeVarB = fjeVar;
                        int i11 = uu5Var.g(fjeVarB) ? 16384 : 8192;
                        i3 |= i11;
                    } else {
                        fjeVarB = fjeVar;
                    }
                    i3 |= i11;
                } else {
                    fjeVarB = fjeVar;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 16) == 0) {
                        jE = j;
                        int i12 = uu5Var.f(jE) ? 131072 : 65536;
                        i3 |= i12;
                    } else {
                        jE = j;
                    }
                    i3 |= i12;
                } else {
                    jE = j;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        jE2 = j2;
                        int i13 = uu5Var.f(jE2) ? 1048576 : 524288;
                        i3 |= i13;
                    } else {
                        jE2 = j2;
                    }
                    i3 |= i13;
                } else {
                    jE2 = j2;
                }
                if ((i2 & 64) != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (uu5Var.d(0.0f)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i3 |= i7;
                }
                if ((i2 & 128) != 0) {
                    i3 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (uu5Var.d(0.0f)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i3 |= i8;
                }
                if ((805306368 & i) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i9 = 536870912;
                    } else {
                        i9 = 268435456;
                    }
                    i3 |= i9;
                }
                if ((306783379 & i3) != 306783378) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i3 & 1, z)) {
                    uu5Var.d0();
                    if ((i & 1) != 0 || uu5Var.D()) {
                        if (i10 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            f2 = a7e.g;
                        }
                        if ((i2 & 8) != 0) {
                            i3 &= -57345;
                            fjeVarB = kje.b(4, uu5Var);
                        }
                        if ((i2 & 16) != 0) {
                            jE = dn2.e(3, uu5Var);
                            i3 &= -458753;
                        }
                        if ((i2 & 32) != 0) {
                            jE2 = dn2.e(5, uu5Var);
                            i3 &= -3670017;
                        }
                    } else {
                        uu5Var.b0();
                        if ((i2 & 8) != 0) {
                            i3 &= -57345;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -458753;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -3670017;
                        }
                    }
                    int i14 = i3;
                    final float f4 = f2;
                    final long j5 = jE;
                    long j6 = jE2;
                    sr9 sr9Var4 = sr9Var2;
                    uu5Var.s();
                    uu5Var.i0(-1719845879);
                    uu5Var.r(false);
                    int i15 = ((i14 >> 12) & 896) | 12582912;
                    int i16 = i14 >> 9;
                    gjg.a(sr9Var4, fjeVarB, j6, 0L, 0.0f, 0.0f, null, ul8.N(-1573998995, new ut5() { // from class: cqh
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            uu5 uu5Var2 = (uu5) obj;
                            int iIntValue = ((Integer) obj2).intValue();
                            if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                sr9 sr9VarE0 = leg.E0(ttf.s(pr9.q, 40.0f, 24.0f, f4, 0.0f, 8), hqh.a);
                                wa9 wa9VarC = tn1.c(xe8.u, false);
                                int iHashCode = Long.hashCode(uu5Var2.U);
                                scb scbVarM = uu5Var2.m();
                                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarE0);
                                u03.d.getClass();
                                uu5Var2.m0();
                                if (uu5Var2.T) {
                                    uu5Var2.l(ci7.l0);
                                } else {
                                    uu5Var2.w0();
                                }
                                tl8.P(akd.y, uu5Var2, wa9VarC);
                                tl8.P(akd.x, uu5Var2, scbVarM);
                                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                                tl8.K(uu5Var2);
                                tl8.P(akd.w, uu5Var2, sr9VarF0);
                                ick.d(new ggc[]{lra.j(j5, a73.a), r4h.a.a(wki.a(2, uu5Var2))}, cz2Var, uu5Var2, 0);
                                uu5Var2.r(true);
                            } else {
                                uu5Var2.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, i15 | (57344 & i16) | (i16 & 458752), 72);
                    f3 = f4;
                    j3 = j5;
                    sr9Var3 = sr9Var4;
                    j4 = j6;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    f3 = f2;
                    j3 = jE;
                    j4 = jE2;
                }
                fjeVar2 = fjeVarB;
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: dqh
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            hqh.a(kqhVar, sr9Var3, f3, fjeVar2, j3, j4, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            f2 = f;
            if ((i & 24576) == 0) {
                if ((i2 & 8) == 0) {
                    fjeVarB = fjeVar;
                    if (uu5Var.g(fjeVarB)) {
                    }
                    i3 |= i11;
                } else {
                    fjeVarB = fjeVar;
                }
                i3 |= i11;
            } else {
                fjeVarB = fjeVar;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 16) == 0) {
                    jE = j;
                    if (uu5Var.f(jE)) {
                    }
                    i3 |= i12;
                } else {
                    jE = j;
                }
                i3 |= i12;
            } else {
                jE = j;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 32) == 0) {
                    jE2 = j2;
                    if (uu5Var.f(jE2)) {
                    }
                    i3 |= i13;
                } else {
                    jE2 = j2;
                }
                i3 |= i13;
            } else {
                jE2 = j2;
            }
            if ((i2 & 64) != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (uu5Var.d(0.0f)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            if ((i2 & 128) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (uu5Var.d(0.0f)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i3 |= i8;
            }
            if ((805306368 & i) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((306783379 & i3) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        f2 = a7e.g;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -57345;
                        fjeVarB = kje.b(4, uu5Var);
                    }
                    if ((i2 & 16) != 0) {
                        jE = dn2.e(3, uu5Var);
                        i3 &= -458753;
                    }
                    if ((i2 & 32) != 0) {
                        jE2 = dn2.e(5, uu5Var);
                        i3 &= -3670017;
                    }
                } else {
                    if (i10 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        f2 = a7e.g;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -57345;
                        fjeVarB = kje.b(4, uu5Var);
                    }
                    if ((i2 & 16) != 0) {
                        jE = dn2.e(3, uu5Var);
                        i3 &= -458753;
                    }
                    if ((i2 & 32) != 0) {
                        jE2 = dn2.e(5, uu5Var);
                        i3 &= -3670017;
                    }
                }
                int i17 = i3;
                final float f5 = f2;
                final long j7 = jE;
                long j8 = jE2;
                sr9 sr9Var5 = sr9Var2;
                uu5Var.s();
                uu5Var.i0(-1719845879);
                uu5Var.r(false);
                int i18 = ((i17 >> 12) & 896) | 12582912;
                int i19 = i17 >> 9;
                gjg.a(sr9Var5, fjeVarB, j8, 0L, 0.0f, 0.0f, null, ul8.N(-1573998995, new ut5() { // from class: cqh
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        uu5 uu5Var2 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            sr9 sr9VarE0 = leg.E0(ttf.s(pr9.q, 40.0f, 24.0f, f5, 0.0f, 8), hqh.a);
                            wa9 wa9VarC = tn1.c(xe8.u, false);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarE0);
                            u03.d.getClass();
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(ci7.l0);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(akd.y, uu5Var2, wa9VarC);
                            tl8.P(akd.x, uu5Var2, scbVarM);
                            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                            tl8.K(uu5Var2);
                            tl8.P(akd.w, uu5Var2, sr9VarF0);
                            ick.d(new ggc[]{lra.j(j7, a73.a), r4h.a.a(wki.a(2, uu5Var2))}, cz2Var, uu5Var2, 0);
                            uu5Var2.r(true);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, i18 | (57344 & i19) | (i19 & 458752), 72);
                f3 = f5;
                j3 = j7;
                sr9Var3 = sr9Var5;
                j4 = j8;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                f3 = f2;
                j3 = jE;
                j4 = jE2;
            }
            fjeVar2 = fjeVarB;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dqh
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        hqh.a(kqhVar, sr9Var3, f3, fjeVar2, j3, j4, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 48;
        sr9Var2 = sr9Var;
        if ((i2 & 2) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            if (uu5Var.g(null)) {
                i4 = 256;
            } else {
                i4 = 128;
            }
            i3 |= i4;
        }
        i5 = i2 & 4;
        if (i5 != 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                if (uu5Var.d(f2)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 8) == 0) {
                    fjeVarB = fjeVar;
                    if (uu5Var.g(fjeVarB)) {
                    }
                    i3 |= i11;
                } else {
                    fjeVarB = fjeVar;
                }
                i3 |= i11;
            } else {
                fjeVarB = fjeVar;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 16) == 0) {
                    jE = j;
                    if (uu5Var.f(jE)) {
                    }
                    i3 |= i12;
                } else {
                    jE = j;
                }
                i3 |= i12;
            } else {
                jE = j;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 32) == 0) {
                    jE2 = j2;
                    if (uu5Var.f(jE2)) {
                    }
                    i3 |= i13;
                } else {
                    jE2 = j2;
                }
                i3 |= i13;
            } else {
                jE2 = j2;
            }
            if ((i2 & 64) != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (uu5Var.d(0.0f)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i3 |= i7;
            }
            if ((i2 & 128) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (uu5Var.d(0.0f)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i3 |= i8;
            }
            if ((805306368 & i) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i9 = 536870912;
                } else {
                    i9 = 268435456;
                }
                i3 |= i9;
            }
            if ((306783379 & i3) != 306783378) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        f2 = a7e.g;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -57345;
                        fjeVarB = kje.b(4, uu5Var);
                    }
                    if ((i2 & 16) != 0) {
                        jE = dn2.e(3, uu5Var);
                        i3 &= -458753;
                    }
                    if ((i2 & 32) != 0) {
                        jE2 = dn2.e(5, uu5Var);
                        i3 &= -3670017;
                    }
                } else {
                    if (i10 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        f2 = a7e.g;
                    }
                    if ((i2 & 8) != 0) {
                        i3 &= -57345;
                        fjeVarB = kje.b(4, uu5Var);
                    }
                    if ((i2 & 16) != 0) {
                        jE = dn2.e(3, uu5Var);
                        i3 &= -458753;
                    }
                    if ((i2 & 32) != 0) {
                        jE2 = dn2.e(5, uu5Var);
                        i3 &= -3670017;
                    }
                }
                int i110 = i3;
                final float f6 = f2;
                final long j9 = jE;
                long j10 = jE2;
                sr9 sr9Var6 = sr9Var2;
                uu5Var.s();
                uu5Var.i0(-1719845879);
                uu5Var.r(false);
                int i111 = ((i110 >> 12) & 896) | 12582912;
                int i112 = i110 >> 9;
                gjg.a(sr9Var6, fjeVarB, j10, 0L, 0.0f, 0.0f, null, ul8.N(-1573998995, new ut5() { // from class: cqh
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        uu5 uu5Var2 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            sr9 sr9VarE0 = leg.E0(ttf.s(pr9.q, 40.0f, 24.0f, f6, 0.0f, 8), hqh.a);
                            wa9 wa9VarC = tn1.c(xe8.u, false);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarE0);
                            u03.d.getClass();
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(ci7.l0);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(akd.y, uu5Var2, wa9VarC);
                            tl8.P(akd.x, uu5Var2, scbVarM);
                            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                            tl8.K(uu5Var2);
                            tl8.P(akd.w, uu5Var2, sr9VarF0);
                            ick.d(new ggc[]{lra.j(j9, a73.a), r4h.a.a(wki.a(2, uu5Var2))}, cz2Var, uu5Var2, 0);
                            uu5Var2.r(true);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, i111 | (57344 & i112) | (i112 & 458752), 72);
                f3 = f6;
                j3 = j9;
                sr9Var3 = sr9Var6;
                j4 = j10;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                f3 = f2;
                j3 = jE;
                j4 = jE2;
            }
            fjeVar2 = fjeVarB;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dqh
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        hqh.a(kqhVar, sr9Var3, f3, fjeVar2, j3, j4, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 3072;
        f2 = f;
        if ((i & 24576) == 0) {
            if ((i2 & 8) == 0) {
                fjeVarB = fjeVar;
                if (uu5Var.g(fjeVarB)) {
                }
                i3 |= i11;
            } else {
                fjeVarB = fjeVar;
            }
            i3 |= i11;
        } else {
            fjeVarB = fjeVar;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 16) == 0) {
                jE = j;
                if (uu5Var.f(jE)) {
                }
                i3 |= i12;
            } else {
                jE = j;
            }
            i3 |= i12;
        } else {
            jE = j;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 32) == 0) {
                jE2 = j2;
                if (uu5Var.f(jE2)) {
                }
                i3 |= i13;
            } else {
                jE2 = j2;
            }
            i3 |= i13;
        } else {
            jE2 = j2;
        }
        if ((i2 & 64) != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (uu5Var.d(0.0f)) {
                i7 = 8388608;
            } else {
                i7 = 4194304;
            }
            i3 |= i7;
        }
        if ((i2 & 128) != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (uu5Var.d(0.0f)) {
                i8 = 67108864;
            } else {
                i8 = 33554432;
            }
            i3 |= i8;
        }
        if ((805306368 & i) == 0) {
            if (uu5Var.i(cz2Var)) {
                i9 = 536870912;
            } else {
                i9 = 268435456;
            }
            i3 |= i9;
        }
        if ((306783379 & i3) != 306783378) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i5 != 0) {
                    f2 = a7e.g;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -57345;
                    fjeVarB = kje.b(4, uu5Var);
                }
                if ((i2 & 16) != 0) {
                    jE = dn2.e(3, uu5Var);
                    i3 &= -458753;
                }
                if ((i2 & 32) != 0) {
                    jE2 = dn2.e(5, uu5Var);
                    i3 &= -3670017;
                }
            } else {
                if (i10 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i5 != 0) {
                    f2 = a7e.g;
                }
                if ((i2 & 8) != 0) {
                    i3 &= -57345;
                    fjeVarB = kje.b(4, uu5Var);
                }
                if ((i2 & 16) != 0) {
                    jE = dn2.e(3, uu5Var);
                    i3 &= -458753;
                }
                if ((i2 & 32) != 0) {
                    jE2 = dn2.e(5, uu5Var);
                    i3 &= -3670017;
                }
            }
            int i113 = i3;
            final float f7 = f2;
            final long j11 = jE;
            long j12 = jE2;
            sr9 sr9Var7 = sr9Var2;
            uu5Var.s();
            uu5Var.i0(-1719845879);
            uu5Var.r(false);
            int i114 = ((i113 >> 12) & 896) | 12582912;
            int i115 = i113 >> 9;
            gjg.a(sr9Var7, fjeVarB, j12, 0L, 0.0f, 0.0f, null, ul8.N(-1573998995, new ut5() { // from class: cqh
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        sr9 sr9VarE0 = leg.E0(ttf.s(pr9.q, 40.0f, 24.0f, f7, 0.0f, 8), hqh.a);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarE0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(ci7.l0);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, wa9VarC);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        ick.d(new ggc[]{lra.j(j11, a73.a), r4h.a.a(wki.a(2, uu5Var2))}, cz2Var, uu5Var2, 0);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, i114 | (57344 & i115) | (i115 & 458752), 72);
            f3 = f7;
            j3 = j11;
            sr9Var3 = sr9Var7;
            j4 = j12;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            f3 = f2;
            j3 = jE;
            j4 = jE2;
        }
        fjeVar2 = fjeVarB;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: dqh
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hqh.a(kqhVar, sr9Var3, f3, fjeVar2, j3, j4, cz2Var, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(final kqh kqhVar, final String str, sr9 sr9Var, float f, fje fjeVar, long j, long j2, final cz2 cz2Var, uu5 uu5Var, final int i) {
        int i2;
        final sr9 sr9Var2;
        final float f2;
        final fje fjeVar2;
        final long j3;
        final long j4;
        float f3;
        fje fjeVar3;
        int i3;
        long j5;
        long j6;
        sr9 sr9Var3;
        uu5Var.k0(1931523930);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? uu5Var.g(kqhVar) : uu5Var.i(kqhVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str) ? 32 : 16;
        }
        int i4 = i2 | 28032;
        if ((i & 196608) == 0) {
            i4 = 93568 | i2;
        }
        if ((i & 1572864) == 0) {
            i4 |= 524288;
        }
        if ((i & 12582912) == 0) {
            i4 |= 4194304;
        }
        int i5 = i4 | 905969664;
        if (uu5Var.Y(i5 & 1, (306783379 & i5) != 306783378)) {
            uu5Var.d0();
            int i6 = i & 1;
            pr9 pr9Var = pr9.q;
            if (i6 == 0 || uu5Var.D()) {
                fje fjeVarB = kje.b(4, uu5Var);
                long jE = dn2.e(3, uu5Var);
                long jE2 = dn2.e(5, uu5Var);
                int i7 = i5 & (-33488897);
                f3 = a7e.g;
                fjeVar3 = fjeVarB;
                i3 = i7;
                j5 = jE2;
                j6 = jE;
                sr9Var3 = pr9Var;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                f3 = f;
                j6 = j;
                j5 = j2;
                i3 = i5 & (-33488897);
                fjeVar3 = fjeVar;
            }
            uu5Var.s();
            boolean z = (i3 & 112) == 32;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new b5f(str, (byte) 27);
                uu5Var.t0(objT);
            }
            sr9 sr9VarK = a8e.b(pr9Var, false, (gt5) objT).K(sr9Var3);
            int i8 = i3 & 14;
            int i9 = i3 >> 3;
            long j7 = j6;
            long j8 = j5;
            a(kqhVar, sr9VarK, f3, fjeVar3, j7, j8, cz2Var, uu5Var, i8 | (i9 & 896) | (i9 & 7168) | (29360128 & i9) | (i9 & 234881024) | 805306368, 0);
            j4 = j8;
            j3 = j7;
            f2 = f3;
            fjeVar2 = fjeVar3;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            f2 = f;
            fjeVar2 = fjeVar;
            j3 = j;
            j4 = j2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: gqh
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hqh.b(kqhVar, str, sr9Var2, f2, fjeVar2, j3, j4, cz2Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x019b  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:108:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:114:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:117:0x0223  */
    /* JADX WARN: Code duplicated, block: B:119:0x0230  */
    /* JADX WARN: Code duplicated, block: B:122:0x0236  */
    /* JADX WARN: Code duplicated, block: B:125:0x023e  */
    /* JADX WARN: Code duplicated, block: B:133:0x025e  */
    /* JADX WARN: Code duplicated, block: B:136:0x027c  */
    /* JADX WARN: Code duplicated, block: B:137:0x027f  */
    /* JADX WARN: Code duplicated, block: B:140:0x0291 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x0293  */
    /* JADX WARN: Code duplicated, block: B:144:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:147:0x02c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x032d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0338  */
    /* JADX WARN: Code duplicated, block: B:159:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:75:0x0104  */
    /* JADX WARN: Code duplicated, block: B:78:0x0113  */
    /* JADX WARN: Code duplicated, block: B:81:0x0140  */
    /* JADX WARN: Code duplicated, block: B:83:0x014d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x0151  */
    /* JADX WARN: Code duplicated, block: B:87:0x0157  */
    /* JADX WARN: Code duplicated, block: B:88:0x015e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0179  */
    /* JADX WARN: Code duplicated, block: B:99:0x0197  */
    public static final void c(final jqh jqhVar, final cz2 cz2Var, final lqh lqhVar, sr9 sr9Var, boolean z, final cz2 cz2Var2, uu5 uu5Var, final int i, final int i2) {
        int i3;
        cz2 cz2Var3;
        sr9 sr9Var2;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        boolean z3;
        final boolean z4;
        final sr9 sr9Var3;
        f0d f0dVarW;
        qgi qgiVarV;
        Object objT;
        Object obj;
        e4a e4aVar;
        Object objT2;
        Object objT3;
        e4a e4aVar2;
        Object objT4;
        boolean zH;
        znk znkVar;
        Object objQ;
        boolean zBooleanValue;
        float f;
        boolean zG;
        Object objT5;
        boolean zBooleanValue2;
        float f2;
        boolean zG2;
        Object objT6;
        Object obj2;
        boolean z5;
        Object objQ2;
        boolean zBooleanValue3;
        float f3;
        boolean zG3;
        Object objT7;
        boolean zG4;
        Object objT8;
        boolean zG5;
        syf syfVarR;
        gt5 gt5VarE;
        syf syfVarU;
        boolean zG6;
        syf syfVarR2;
        gt5 gt5VarE2;
        syf syfVarU2;
        int i8;
        uu5Var.k0(-293753984);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(jqhVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            cz2Var3 = cz2Var;
            i3 |= uu5Var.i(cz2Var3) ? 32 : 16;
        } else {
            cz2Var3 = cz2Var;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? uu5Var.g(lqhVar) : uu5Var.i(lqhVar) ? 256 : 128;
        }
        int i9 = i2 & 8;
        if (i9 == 0) {
            if ((i & 3072) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 2048 : 1024;
            }
            i4 = 221184 | i3;
            i5 = i2 & 64;
            if (i5 != 0) {
                if ((1572864 & i) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 12582912;
                if ((100663296 & i) == 0) {
                    if (uu5Var.i(cz2Var2)) {
                        i8 = 67108864;
                    } else {
                        i8 = 33554432;
                    }
                    i7 |= i8;
                }
                if ((38347923 & i7) != 38347922) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i7 & 1, z3)) {
                    if (i9 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    qgiVarV = bki.V(lqhVar.c, "tooltip transition", uu5Var, 48, 0);
                    objT = uu5Var.T();
                    obj = a13.a;
                    if (objT == obj) {
                        objT = tl8.B(null);
                        uu5Var.t0(objT);
                    }
                    e4aVar = (e4a) objT;
                    objT2 = uu5Var.T();
                    if (objT2 == obj) {
                        new t7g(e4aVar, (byte) 9);
                        objT2 = new kqh();
                        uu5Var.t0(objT2);
                    }
                    kqh kqhVar = (kqh) objT2;
                    cz2 cz2VarN = ul8.N(-23901870, new d9h(e4aVar, cz2Var2, (byte) 3), uu5Var);
                    objT3 = uu5Var.T();
                    if (objT3 == obj) {
                        objT3 = tl8.B(null);
                        uu5Var.t0(objT3);
                    }
                    e4aVar2 = (e4a) objT3;
                    objT4 = uu5Var.T();
                    if (objT4 == obj) {
                        objT4 = gzf.a(new nl1(e4aVar, e4aVar2, (byte) 12));
                        uu5Var.t0(objT4);
                    }
                    d5g d5gVar = (d5g) objT4;
                    id5 id5VarI0 = jn4.i0(1, uu5Var);
                    id5 id5VarI1 = jn4.i0(4, uu5Var);
                    zji zjiVar = ick.i;
                    zH = qgiVarV.h();
                    znkVar = qgiVarV.a;
                    if (zH) {
                        uu5Var.i0(1666827533);
                        uu5Var.r(false);
                        objQ = znkVar.q();
                    } else {
                        uu5Var.i0(1666573488);
                        zG6 = uu5Var.g(qgiVarV);
                        objQ = uu5Var.T();
                        if (zG6 || objQ == obj) {
                            syfVarR2 = xw2.r();
                            if (syfVarR2 != null) {
                                gt5VarE2 = syfVarR2.e();
                            } else {
                                gt5VarE2 = null;
                            }
                            syfVarU2 = xw2.u(syfVarR2);
                            try {
                                Object objQ3 = znkVar.q();
                                xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                                uu5Var.t0(objQ3);
                                objQ = objQ3;
                            } catch (Throwable th) {
                                xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                                throw th;
                            }
                        }
                        uu5Var.r(false);
                    }
                    zBooleanValue = ((Boolean) objQ).booleanValue();
                    uu5Var.i0(838300572);
                    if (zBooleanValue) {
                        f = 1.0f;
                    } else {
                        f = 0.8f;
                    }
                    uu5Var.r(false);
                    Float fValueOf = Float.valueOf(f);
                    zG = uu5Var.g(qgiVarV);
                    objT5 = uu5Var.T();
                    if (zG || objT5 == obj) {
                        objT5 = gzf.a(new hk9(qgiVarV, (byte) 4));
                        uu5Var.t0(objT5);
                    }
                    zBooleanValue2 = ((Boolean) ((d5g) objT5).getValue()).booleanValue();
                    uu5Var.i0(838300572);
                    if (zBooleanValue2) {
                        f2 = 1.0f;
                    } else {
                        f2 = 0.8f;
                    }
                    uu5Var.r(false);
                    Float fValueOf2 = Float.valueOf(f2);
                    zG2 = uu5Var.g(qgiVarV);
                    objT6 = uu5Var.T();
                    if (zG2 || objT6 == obj) {
                        objT6 = gzf.a(new hk9(qgiVarV, (byte) 5));
                        uu5Var.t0(objT6);
                    }
                    uu5Var.i0(-1664496585);
                    uu5Var.r(false);
                    int i10 = i7;
                    ngi ngiVarO = bki.o(qgiVarV, fValueOf, fValueOf2, id5VarI0, zjiVar, uu5Var, 196608);
                    if (qgiVarV.h()) {
                        obj2 = obj;
                        z5 = false;
                        uu5Var.i0(1666827533);
                        uu5Var.r(false);
                        objQ2 = znkVar.q();
                    } else {
                        uu5Var.i0(1666573488);
                        zG5 = uu5Var.g(qgiVarV);
                        objQ2 = uu5Var.T();
                        try {
                            if (zG5) {
                                obj2 = obj;
                            } else {
                                obj2 = obj;
                                if (objQ2 == obj2) {
                                }
                                uu5Var.r(false);
                                z5 = false;
                            }
                            Object objQ4 = znkVar.q();
                            xw2.x(syfVarR, syfVarU, gt5VarE);
                            uu5Var.t0(objQ4);
                            objQ2 = objQ4;
                            uu5Var.r(false);
                            z5 = false;
                        } catch (Throwable th2) {
                            xw2.x(syfVarR, syfVarU, gt5VarE);
                            throw th2;
                        }
                        syfVarR = xw2.r();
                        gt5VarE = syfVarR != null ? syfVarR.e() : null;
                        syfVarU = xw2.u(syfVarR);
                    }
                    zBooleanValue3 = ((Boolean) objQ2).booleanValue();
                    uu5Var.i0(-1903393104);
                    if (zBooleanValue3) {
                        f3 = 1.0f;
                    } else {
                        f3 = 0.0f;
                    }
                    uu5Var.r(z5);
                    Float fValueOf3 = Float.valueOf(f3);
                    zG3 = uu5Var.g(qgiVarV);
                    objT7 = uu5Var.T();
                    if (zG3 || objT7 == obj2) {
                        objT7 = gzf.a(new hk9(qgiVarV, (byte) 6));
                        uu5Var.t0(objT7);
                    }
                    boolean zBooleanValue4 = ((Boolean) ((d5g) objT7).getValue()).booleanValue();
                    uu5Var.i0(-1903393104);
                    float f4 = zBooleanValue4 ? 1.0f : 0.0f;
                    uu5Var.r(z5);
                    Float fValueOf4 = Float.valueOf(f4);
                    zG4 = uu5Var.g(qgiVarV);
                    objT8 = uu5Var.T();
                    if (zG4 || objT8 == obj2) {
                        objT8 = gzf.a(new hk9(qgiVarV, (byte) 7));
                        uu5Var.t0(objT8);
                    }
                    uu5Var.i0(-111222965);
                    uu5Var.r(z5);
                    sr9 sr9Var4 = sr9Var2;
                    u6e.d(jqhVar, ul8.N(-527401546, new eqh(e4aVar2, ngiVarO, bki.o(qgiVarV, fValueOf3, fValueOf4, id5VarI1, zjiVar, uu5Var, 196608), d5gVar, cz2Var3, kqhVar), uu5Var), lqhVar, sr9Var4, z2, cz2VarN, uu5Var, (i10 & 14) | 100663344 | (i10 & 896) | (i10 & 7168) | (57344 & i10) | (458752 & i10) | (3670016 & i10) | (i10 & 29360128));
                    z4 = z2;
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var.b0();
                    z4 = z2;
                    sr9Var3 = sr9Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: fqh
                        @Override // defpackage.ut5
                        public final Object p(Object obj3, Object obj4) {
                            ((Integer) obj4).getClass();
                            hqh.c(jqhVar, cz2Var, lqhVar, sr9Var3, z4, cz2Var2, (uu5) obj3, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i4 = 1794048 | i3;
            z2 = z;
            i7 = i4 | 12582912;
            if ((100663296 & i) == 0) {
                if (uu5Var.i(cz2Var2)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i7 |= i8;
            }
            if ((38347923 & i7) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i7 & 1, z3)) {
                if (i9 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i5 != 0) {
                    z2 = true;
                }
                qgiVarV = bki.V(lqhVar.c, "tooltip transition", uu5Var, 48, 0);
                objT = uu5Var.T();
                obj = a13.a;
                if (objT == obj) {
                    objT = tl8.B(null);
                    uu5Var.t0(objT);
                }
                e4aVar = (e4a) objT;
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    new t7g(e4aVar, (byte) 9);
                    objT2 = new kqh();
                    uu5Var.t0(objT2);
                }
                kqh kqhVar2 = (kqh) objT2;
                cz2 cz2VarN2 = ul8.N(-23901870, new d9h(e4aVar, cz2Var2, (byte) 3), uu5Var);
                objT3 = uu5Var.T();
                if (objT3 == obj) {
                    objT3 = tl8.B(null);
                    uu5Var.t0(objT3);
                }
                e4aVar2 = (e4a) objT3;
                objT4 = uu5Var.T();
                if (objT4 == obj) {
                    objT4 = gzf.a(new nl1(e4aVar, e4aVar2, (byte) 12));
                    uu5Var.t0(objT4);
                }
                d5g d5gVar2 = (d5g) objT4;
                id5 id5VarI2 = jn4.i0(1, uu5Var);
                id5 id5VarI3 = jn4.i0(4, uu5Var);
                zji zjiVar2 = ick.i;
                zH = qgiVarV.h();
                znkVar = qgiVarV.a;
                if (zH) {
                    uu5Var.i0(1666573488);
                    zG6 = uu5Var.g(qgiVarV);
                    objQ = uu5Var.T();
                    if (zG6) {
                        syfVarR2 = xw2.r();
                        if (syfVarR2 != null) {
                            gt5VarE2 = syfVarR2.e();
                        } else {
                            gt5VarE2 = null;
                        }
                        syfVarU2 = xw2.u(syfVarR2);
                        Object objQ5 = znkVar.q();
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        uu5Var.t0(objQ5);
                        objQ = objQ5;
                    } else {
                        syfVarR2 = xw2.r();
                        if (syfVarR2 != null) {
                            gt5VarE2 = syfVarR2.e();
                        } else {
                            gt5VarE2 = null;
                        }
                        syfVarU2 = xw2.u(syfVarR2);
                        Object objQ6 = znkVar.q();
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        uu5Var.t0(objQ6);
                        objQ = objQ6;
                    }
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1666827533);
                    uu5Var.r(false);
                    objQ = znkVar.q();
                }
                zBooleanValue = ((Boolean) objQ).booleanValue();
                uu5Var.i0(838300572);
                if (zBooleanValue) {
                    f = 1.0f;
                } else {
                    f = 0.8f;
                }
                uu5Var.r(false);
                Float fValueOf5 = Float.valueOf(f);
                zG = uu5Var.g(qgiVarV);
                objT5 = uu5Var.T();
                if (zG) {
                    objT5 = gzf.a(new hk9(qgiVarV, (byte) 4));
                    uu5Var.t0(objT5);
                } else {
                    objT5 = gzf.a(new hk9(qgiVarV, (byte) 4));
                    uu5Var.t0(objT5);
                }
                zBooleanValue2 = ((Boolean) ((d5g) objT5).getValue()).booleanValue();
                uu5Var.i0(838300572);
                if (zBooleanValue2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.8f;
                }
                uu5Var.r(false);
                Float fValueOf6 = Float.valueOf(f2);
                zG2 = uu5Var.g(qgiVarV);
                objT6 = uu5Var.T();
                if (zG2) {
                    objT6 = gzf.a(new hk9(qgiVarV, (byte) 5));
                    uu5Var.t0(objT6);
                } else {
                    objT6 = gzf.a(new hk9(qgiVarV, (byte) 5));
                    uu5Var.t0(objT6);
                }
                uu5Var.i0(-1664496585);
                uu5Var.r(false);
                int i11 = i7;
                ngi ngiVarO2 = bki.o(qgiVarV, fValueOf5, fValueOf6, id5VarI2, zjiVar2, uu5Var, 196608);
                if (qgiVarV.h()) {
                    uu5Var.i0(1666573488);
                    zG5 = uu5Var.g(qgiVarV);
                    objQ2 = uu5Var.T();
                    if (zG5) {
                        obj2 = obj;
                        if (objQ2 == obj2) {
                        }
                        uu5Var.r(false);
                        z5 = false;
                    } else {
                        obj2 = obj;
                    }
                    syfVarR = xw2.r();
                    gt5VarE = syfVarR != null ? syfVarR.e() : null;
                    syfVarU = xw2.u(syfVarR);
                    Object objQ7 = znkVar.q();
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    uu5Var.t0(objQ7);
                    objQ2 = objQ7;
                    uu5Var.r(false);
                    z5 = false;
                } else {
                    obj2 = obj;
                    z5 = false;
                    uu5Var.i0(1666827533);
                    uu5Var.r(false);
                    objQ2 = znkVar.q();
                }
                zBooleanValue3 = ((Boolean) objQ2).booleanValue();
                uu5Var.i0(-1903393104);
                if (zBooleanValue3) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                uu5Var.r(z5);
                Float fValueOf7 = Float.valueOf(f3);
                zG3 = uu5Var.g(qgiVarV);
                objT7 = uu5Var.T();
                if (zG3) {
                    objT7 = gzf.a(new hk9(qgiVarV, (byte) 6));
                    uu5Var.t0(objT7);
                } else {
                    objT7 = gzf.a(new hk9(qgiVarV, (byte) 6));
                    uu5Var.t0(objT7);
                }
                boolean zBooleanValue5 = ((Boolean) ((d5g) objT7).getValue()).booleanValue();
                uu5Var.i0(-1903393104);
                if (zBooleanValue5) {
                }
                uu5Var.r(z5);
                Float fValueOf8 = Float.valueOf(f4);
                zG4 = uu5Var.g(qgiVarV);
                objT8 = uu5Var.T();
                if (zG4) {
                    objT8 = gzf.a(new hk9(qgiVarV, (byte) 7));
                    uu5Var.t0(objT8);
                } else {
                    objT8 = gzf.a(new hk9(qgiVarV, (byte) 7));
                    uu5Var.t0(objT8);
                }
                uu5Var.i0(-111222965);
                uu5Var.r(z5);
                sr9 sr9Var5 = sr9Var2;
                u6e.d(jqhVar, ul8.N(-527401546, new eqh(e4aVar2, ngiVarO2, bki.o(qgiVarV, fValueOf7, fValueOf8, id5VarI3, zjiVar2, uu5Var, 196608), d5gVar2, cz2Var3, kqhVar2), uu5Var), lqhVar, sr9Var5, z2, cz2VarN2, uu5Var, (i11 & 14) | 100663344 | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (458752 & i11) | (3670016 & i11) | (i11 & 29360128));
                z4 = z2;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                z4 = z2;
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: fqh
                    @Override // defpackage.ut5
                    public final Object p(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        hqh.c(jqhVar, cz2Var, lqhVar, sr9Var3, z4, cz2Var2, (uu5) obj3, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 3072;
        sr9Var2 = sr9Var;
        i4 = 221184 | i3;
        i5 = i2 & 64;
        if (i5 != 0) {
            if ((1572864 & i) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            i7 = i4 | 12582912;
            if ((100663296 & i) == 0) {
                if (uu5Var.i(cz2Var2)) {
                    i8 = 67108864;
                } else {
                    i8 = 33554432;
                }
                i7 |= i8;
            }
            if ((38347923 & i7) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i7 & 1, z3)) {
                if (i9 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i5 != 0) {
                    z2 = true;
                }
                qgiVarV = bki.V(lqhVar.c, "tooltip transition", uu5Var, 48, 0);
                objT = uu5Var.T();
                obj = a13.a;
                if (objT == obj) {
                    objT = tl8.B(null);
                    uu5Var.t0(objT);
                }
                e4aVar = (e4a) objT;
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    new t7g(e4aVar, (byte) 9);
                    objT2 = new kqh();
                    uu5Var.t0(objT2);
                }
                kqh kqhVar3 = (kqh) objT2;
                cz2 cz2VarN3 = ul8.N(-23901870, new d9h(e4aVar, cz2Var2, (byte) 3), uu5Var);
                objT3 = uu5Var.T();
                if (objT3 == obj) {
                    objT3 = tl8.B(null);
                    uu5Var.t0(objT3);
                }
                e4aVar2 = (e4a) objT3;
                objT4 = uu5Var.T();
                if (objT4 == obj) {
                    objT4 = gzf.a(new nl1(e4aVar, e4aVar2, (byte) 12));
                    uu5Var.t0(objT4);
                }
                d5g d5gVar3 = (d5g) objT4;
                id5 id5VarI4 = jn4.i0(1, uu5Var);
                id5 id5VarI5 = jn4.i0(4, uu5Var);
                zji zjiVar3 = ick.i;
                zH = qgiVarV.h();
                znkVar = qgiVarV.a;
                if (zH) {
                    uu5Var.i0(1666573488);
                    zG6 = uu5Var.g(qgiVarV);
                    objQ = uu5Var.T();
                    if (zG6) {
                        syfVarR2 = xw2.r();
                        if (syfVarR2 != null) {
                            gt5VarE2 = syfVarR2.e();
                        } else {
                            gt5VarE2 = null;
                        }
                        syfVarU2 = xw2.u(syfVarR2);
                        Object objQ8 = znkVar.q();
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        uu5Var.t0(objQ8);
                        objQ = objQ8;
                    } else {
                        syfVarR2 = xw2.r();
                        if (syfVarR2 != null) {
                            gt5VarE2 = syfVarR2.e();
                        } else {
                            gt5VarE2 = null;
                        }
                        syfVarU2 = xw2.u(syfVarR2);
                        Object objQ9 = znkVar.q();
                        xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                        uu5Var.t0(objQ9);
                        objQ = objQ9;
                    }
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1666827533);
                    uu5Var.r(false);
                    objQ = znkVar.q();
                }
                zBooleanValue = ((Boolean) objQ).booleanValue();
                uu5Var.i0(838300572);
                if (zBooleanValue) {
                    f = 1.0f;
                } else {
                    f = 0.8f;
                }
                uu5Var.r(false);
                Float fValueOf9 = Float.valueOf(f);
                zG = uu5Var.g(qgiVarV);
                objT5 = uu5Var.T();
                if (zG) {
                    objT5 = gzf.a(new hk9(qgiVarV, (byte) 4));
                    uu5Var.t0(objT5);
                } else {
                    objT5 = gzf.a(new hk9(qgiVarV, (byte) 4));
                    uu5Var.t0(objT5);
                }
                zBooleanValue2 = ((Boolean) ((d5g) objT5).getValue()).booleanValue();
                uu5Var.i0(838300572);
                if (zBooleanValue2) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.8f;
                }
                uu5Var.r(false);
                Float fValueOf10 = Float.valueOf(f2);
                zG2 = uu5Var.g(qgiVarV);
                objT6 = uu5Var.T();
                if (zG2) {
                    objT6 = gzf.a(new hk9(qgiVarV, (byte) 5));
                    uu5Var.t0(objT6);
                } else {
                    objT6 = gzf.a(new hk9(qgiVarV, (byte) 5));
                    uu5Var.t0(objT6);
                }
                uu5Var.i0(-1664496585);
                uu5Var.r(false);
                int i12 = i7;
                ngi ngiVarO3 = bki.o(qgiVarV, fValueOf9, fValueOf10, id5VarI4, zjiVar3, uu5Var, 196608);
                if (qgiVarV.h()) {
                    uu5Var.i0(1666573488);
                    zG5 = uu5Var.g(qgiVarV);
                    objQ2 = uu5Var.T();
                    if (zG5) {
                        obj2 = obj;
                        if (objQ2 == obj2) {
                        }
                        uu5Var.r(false);
                        z5 = false;
                    } else {
                        obj2 = obj;
                    }
                    syfVarR = xw2.r();
                    gt5VarE = syfVarR != null ? syfVarR.e() : null;
                    syfVarU = xw2.u(syfVarR);
                    Object objQ10 = znkVar.q();
                    xw2.x(syfVarR, syfVarU, gt5VarE);
                    uu5Var.t0(objQ10);
                    objQ2 = objQ10;
                    uu5Var.r(false);
                    z5 = false;
                } else {
                    obj2 = obj;
                    z5 = false;
                    uu5Var.i0(1666827533);
                    uu5Var.r(false);
                    objQ2 = znkVar.q();
                }
                zBooleanValue3 = ((Boolean) objQ2).booleanValue();
                uu5Var.i0(-1903393104);
                if (zBooleanValue3) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                uu5Var.r(z5);
                Float fValueOf11 = Float.valueOf(f3);
                zG3 = uu5Var.g(qgiVarV);
                objT7 = uu5Var.T();
                if (zG3) {
                    objT7 = gzf.a(new hk9(qgiVarV, (byte) 6));
                    uu5Var.t0(objT7);
                } else {
                    objT7 = gzf.a(new hk9(qgiVarV, (byte) 6));
                    uu5Var.t0(objT7);
                }
                boolean zBooleanValue6 = ((Boolean) ((d5g) objT7).getValue()).booleanValue();
                uu5Var.i0(-1903393104);
                if (zBooleanValue6) {
                }
                uu5Var.r(z5);
                Float fValueOf12 = Float.valueOf(f4);
                zG4 = uu5Var.g(qgiVarV);
                objT8 = uu5Var.T();
                if (zG4) {
                    objT8 = gzf.a(new hk9(qgiVarV, (byte) 7));
                    uu5Var.t0(objT8);
                } else {
                    objT8 = gzf.a(new hk9(qgiVarV, (byte) 7));
                    uu5Var.t0(objT8);
                }
                uu5Var.i0(-111222965);
                uu5Var.r(z5);
                sr9 sr9Var6 = sr9Var2;
                u6e.d(jqhVar, ul8.N(-527401546, new eqh(e4aVar2, ngiVarO3, bki.o(qgiVarV, fValueOf11, fValueOf12, id5VarI5, zjiVar3, uu5Var, 196608), d5gVar3, cz2Var3, kqhVar3), uu5Var), lqhVar, sr9Var6, z2, cz2VarN3, uu5Var, (i12 & 14) | 100663344 | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128));
                z4 = z2;
                sr9Var3 = sr9Var6;
            } else {
                uu5Var.b0();
                z4 = z2;
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: fqh
                    @Override // defpackage.ut5
                    public final Object p(Object obj3, Object obj4) {
                        ((Integer) obj4).getClass();
                        hqh.c(jqhVar, cz2Var, lqhVar, sr9Var3, z4, cz2Var2, (uu5) obj3, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i4 = 1794048 | i3;
        z2 = z;
        i7 = i4 | 12582912;
        if ((100663296 & i) == 0) {
            if (uu5Var.i(cz2Var2)) {
                i8 = 67108864;
            } else {
                i8 = 33554432;
            }
            i7 |= i8;
        }
        if ((38347923 & i7) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i7 & 1, z3)) {
            if (i9 != 0) {
                sr9Var2 = pr9.q;
            }
            if (i5 != 0) {
                z2 = true;
            }
            qgiVarV = bki.V(lqhVar.c, "tooltip transition", uu5Var, 48, 0);
            objT = uu5Var.T();
            obj = a13.a;
            if (objT == obj) {
                objT = tl8.B(null);
                uu5Var.t0(objT);
            }
            e4aVar = (e4a) objT;
            objT2 = uu5Var.T();
            if (objT2 == obj) {
                new t7g(e4aVar, (byte) 9);
                objT2 = new kqh();
                uu5Var.t0(objT2);
            }
            kqh kqhVar4 = (kqh) objT2;
            cz2 cz2VarN4 = ul8.N(-23901870, new d9h(e4aVar, cz2Var2, (byte) 3), uu5Var);
            objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = tl8.B(null);
                uu5Var.t0(objT3);
            }
            e4aVar2 = (e4a) objT3;
            objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = gzf.a(new nl1(e4aVar, e4aVar2, (byte) 12));
                uu5Var.t0(objT4);
            }
            d5g d5gVar4 = (d5g) objT4;
            id5 id5VarI6 = jn4.i0(1, uu5Var);
            id5 id5VarI7 = jn4.i0(4, uu5Var);
            zji zjiVar4 = ick.i;
            zH = qgiVarV.h();
            znkVar = qgiVarV.a;
            if (zH) {
                uu5Var.i0(1666573488);
                zG6 = uu5Var.g(qgiVarV);
                objQ = uu5Var.T();
                if (zG6) {
                    syfVarR2 = xw2.r();
                    if (syfVarR2 != null) {
                        gt5VarE2 = syfVarR2.e();
                    } else {
                        gt5VarE2 = null;
                    }
                    syfVarU2 = xw2.u(syfVarR2);
                    Object objQ11 = znkVar.q();
                    xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                    uu5Var.t0(objQ11);
                    objQ = objQ11;
                } else {
                    syfVarR2 = xw2.r();
                    if (syfVarR2 != null) {
                        gt5VarE2 = syfVarR2.e();
                    } else {
                        gt5VarE2 = null;
                    }
                    syfVarU2 = xw2.u(syfVarR2);
                    Object objQ12 = znkVar.q();
                    xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                    uu5Var.t0(objQ12);
                    objQ = objQ12;
                }
                uu5Var.r(false);
            } else {
                uu5Var.i0(1666827533);
                uu5Var.r(false);
                objQ = znkVar.q();
            }
            zBooleanValue = ((Boolean) objQ).booleanValue();
            uu5Var.i0(838300572);
            if (zBooleanValue) {
                f = 1.0f;
            } else {
                f = 0.8f;
            }
            uu5Var.r(false);
            Float fValueOf13 = Float.valueOf(f);
            zG = uu5Var.g(qgiVarV);
            objT5 = uu5Var.T();
            if (zG) {
                objT5 = gzf.a(new hk9(qgiVarV, (byte) 4));
                uu5Var.t0(objT5);
            } else {
                objT5 = gzf.a(new hk9(qgiVarV, (byte) 4));
                uu5Var.t0(objT5);
            }
            zBooleanValue2 = ((Boolean) ((d5g) objT5).getValue()).booleanValue();
            uu5Var.i0(838300572);
            if (zBooleanValue2) {
                f2 = 1.0f;
            } else {
                f2 = 0.8f;
            }
            uu5Var.r(false);
            Float fValueOf14 = Float.valueOf(f2);
            zG2 = uu5Var.g(qgiVarV);
            objT6 = uu5Var.T();
            if (zG2) {
                objT6 = gzf.a(new hk9(qgiVarV, (byte) 5));
                uu5Var.t0(objT6);
            } else {
                objT6 = gzf.a(new hk9(qgiVarV, (byte) 5));
                uu5Var.t0(objT6);
            }
            uu5Var.i0(-1664496585);
            uu5Var.r(false);
            int i13 = i7;
            ngi ngiVarO4 = bki.o(qgiVarV, fValueOf13, fValueOf14, id5VarI6, zjiVar4, uu5Var, 196608);
            if (qgiVarV.h()) {
                uu5Var.i0(1666573488);
                zG5 = uu5Var.g(qgiVarV);
                objQ2 = uu5Var.T();
                if (zG5) {
                    obj2 = obj;
                    if (objQ2 == obj2) {
                    }
                    uu5Var.r(false);
                    z5 = false;
                } else {
                    obj2 = obj;
                }
                syfVarR = xw2.r();
                gt5VarE = syfVarR != null ? syfVarR.e() : null;
                syfVarU = xw2.u(syfVarR);
                Object objQ13 = znkVar.q();
                xw2.x(syfVarR, syfVarU, gt5VarE);
                uu5Var.t0(objQ13);
                objQ2 = objQ13;
                uu5Var.r(false);
                z5 = false;
            } else {
                obj2 = obj;
                z5 = false;
                uu5Var.i0(1666827533);
                uu5Var.r(false);
                objQ2 = znkVar.q();
            }
            zBooleanValue3 = ((Boolean) objQ2).booleanValue();
            uu5Var.i0(-1903393104);
            if (zBooleanValue3) {
                f3 = 1.0f;
            } else {
                f3 = 0.0f;
            }
            uu5Var.r(z5);
            Float fValueOf15 = Float.valueOf(f3);
            zG3 = uu5Var.g(qgiVarV);
            objT7 = uu5Var.T();
            if (zG3) {
                objT7 = gzf.a(new hk9(qgiVarV, (byte) 6));
                uu5Var.t0(objT7);
            } else {
                objT7 = gzf.a(new hk9(qgiVarV, (byte) 6));
                uu5Var.t0(objT7);
            }
            boolean zBooleanValue7 = ((Boolean) ((d5g) objT7).getValue()).booleanValue();
            uu5Var.i0(-1903393104);
            if (zBooleanValue7) {
            }
            uu5Var.r(z5);
            Float fValueOf16 = Float.valueOf(f4);
            zG4 = uu5Var.g(qgiVarV);
            objT8 = uu5Var.T();
            if (zG4) {
                objT8 = gzf.a(new hk9(qgiVarV, (byte) 7));
                uu5Var.t0(objT8);
            } else {
                objT8 = gzf.a(new hk9(qgiVarV, (byte) 7));
                uu5Var.t0(objT8);
            }
            uu5Var.i0(-111222965);
            uu5Var.r(z5);
            sr9 sr9Var7 = sr9Var2;
            u6e.d(jqhVar, ul8.N(-527401546, new eqh(e4aVar2, ngiVarO4, bki.o(qgiVarV, fValueOf15, fValueOf16, id5VarI7, zjiVar4, uu5Var, 196608), d5gVar4, cz2Var3, kqhVar4), uu5Var), lqhVar, sr9Var7, z2, cz2VarN4, uu5Var, (i13 & 14) | 100663344 | (i13 & 896) | (i13 & 7168) | (57344 & i13) | (458752 & i13) | (3670016 & i13) | (i13 & 29360128));
            z4 = z2;
            sr9Var3 = sr9Var7;
        } else {
            uu5Var.b0();
            z4 = z2;
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: fqh
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    hqh.c(jqhVar, cz2Var, lqhVar, sr9Var3, z4, cz2Var2, (uu5) obj3, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final lqh d(int i, int i2, uu5 uu5Var) {
        boolean z = true;
        boolean z2 = (i2 & 2) == 0;
        r4a r4aVar = pf1.a;
        if ((((i & 112) ^ 48) <= 32 || !uu5Var.h(z2)) && (i & 48) != 32) {
            z = false;
        }
        boolean zG = z | uu5Var.g(r4aVar);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new lqh(z2, r4aVar);
            uu5Var.t0(objT);
        }
        return (lqh) objT;
    }
}
