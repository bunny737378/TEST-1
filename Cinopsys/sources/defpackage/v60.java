package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v60 {
    public static final float a;

    static {
        new sh3(0.8f, 0.0f, 0.8f, 0.15f);
        a = 12.0f;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:133:0x01da  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:139:0x0215  */
    /* JADX WARN: Code duplicated, block: B:140:0x021b  */
    /* JADX WARN: Code duplicated, block: B:143:0x0245  */
    /* JADX WARN: Code duplicated, block: B:144:0x0248  */
    /* JADX WARN: Code duplicated, block: B:148:0x0252  */
    /* JADX WARN: Code duplicated, block: B:151:0x0271  */
    public static final void a(final sr9 sr9Var, final cz2 cz2Var, final t5h t5hVar, final t5h t5hVar2, final cz2 cz2Var2, final cz2 cz2Var3, final float f, final s1b s1bVar, final du7 du7Var, final mqh mqhVar, uu5 uu5Var, final int i, final int i2) {
        int i3;
        cz2 cz2Var4;
        t5h t5hVar3;
        cz2 cz2Var5;
        int i4;
        Object objA;
        jy1 jy1Var;
        Object objT;
        boolean z;
        Object objT2;
        boolean z2;
        Object objT3;
        Object objT4;
        uu5 uu5Var2 = uu5Var;
        pg1 pg1Var = xe8.G;
        uu5Var2.k0(703932376);
        if ((i & 6) == 0) {
            i3 = (uu5Var2.g(sr9Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            cz2Var4 = cz2Var;
            i3 |= uu5Var2.i(cz2Var4) ? 32 : 16;
        } else {
            cz2Var4 = cz2Var;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var2.g(t5hVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var2.i(null) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            t5hVar3 = t5hVar2;
            i3 |= uu5Var2.g(t5hVar3) ? 16384 : 8192;
        } else {
            t5hVar3 = t5hVar2;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var2.g(pg1Var) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            cz2Var5 = cz2Var2;
            i3 |= uu5Var2.i(cz2Var5) ? 1048576 : 524288;
        } else {
            cz2Var5 = cz2Var2;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var2.i(cz2Var3) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= uu5Var2.d(f) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= uu5Var2.g(s1bVar) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var2.g(du7Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var2.g(mqhVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var2.g(null) ? 256 : 128;
        }
        int i5 = i4;
        if (!uu5Var2.Y(i3 & 1, ((306783379 & i3) == 306783378 && (i5 & 147) == 146) ? false : true)) {
            uu5Var2.b0();
        } else {
            if (Float.isNaN(f) || (Float.floatToRawIntBits(f) & Integer.MAX_VALUE) >= 2139095040) {
                ds.i("The expandedHeight is expected to be specified and finite");
                return;
            }
            boolean z3 = (i5 & 112) == 32;
            int i6 = i5 & 896;
            boolean z4 = z3 | (i6 == 256);
            Object objT5 = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (z4 || objT5 == jy1Var2) {
                objA = gzf.a(new u60(mqhVar, (byte) 0));
                uu5Var2.t0(objA);
            } else {
                objA = objT5;
            }
            zz zzVarA = lsf.a(((wl2) ((d5g) objA).getValue()).a, jn4.i0(3, uu5Var2), null, uu5Var2, 0, 12);
            cz2 cz2VarN = ul8.N(1222546095, new gm(cz2Var3, (byte) 3), uu5Var2);
            uu5Var2.i0(-1473335574);
            uu5Var2.r(false);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarK = sr9Var.K(pr9Var);
            boolean zG = uu5Var2.g(zzVarA);
            Object objT6 = uu5Var2.T();
            if (zG) {
                jy1Var = jy1Var2;
            } else {
                jy1Var = jy1Var2;
                if (objT6 == jy1Var) {
                }
                sr9 sr9VarR = bv3.r(sr9VarK, (gt5) objT6);
                objT = uu5Var2.T();
                if (objT == jy1Var) {
                    z = false;
                    objT = new p60((byte) 0);
                    uu5Var2.t0(objT);
                } else {
                    z = false;
                }
                sr9 sr9VarB = a8e.b(sr9VarR, z, (gt5) objT);
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = t60.t;
                    uu5Var2.t0(objT2);
                }
                sr9 sr9VarB2 = rjg.b(sr9VarB, woi.a, (PointerInputEventHandler) objT2);
                wa9 wa9VarC = tn1.c(xe8.u, z);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarB2);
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
                sr9 sr9VarH = dtk.h(h8e.A0(pr9Var, du7Var));
                if (i6 == 256) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                objT3 = uu5Var2.T();
                if (z2 || objT3 == jy1Var) {
                    objT3 = new q60();
                    uu5Var2.t0(objT3);
                }
                lg5 lg5Var = (lg5) objT3;
                long j = mqhVar.c;
                long j2 = mqhVar.d;
                long j3 = mqhVar.e;
                long j4 = mqhVar.f;
                objT4 = uu5Var2.T();
                if (objT4 == jy1Var) {
                    objT4 = new q10((byte) 6);
                    uu5Var2.t0(objT4);
                }
                et5 et5Var = (et5) objT4;
                int i7 = (i3 << 15) & 2146959360;
                int i8 = ((i3 >> 9) & 896) | 1600566;
                int i9 = i3 >> 3;
                cz2 cz2Var6 = cz2Var4;
                c(sr9VarH, lg5Var, j, j2, j4, j3, cz2Var6, t5hVar, t5hVar3, et5Var, cz2Var5, cz2VarN, f, s1bVar, uu5Var2, i7, i8 | (458752 & i9) | (29360128 & i9) | (i9 & 234881024));
                uu5Var2 = uu5Var2;
                uu5Var2.r(true);
            }
            objT6 = new cb(zzVarA, (byte) 5);
            uu5Var2.t0(objT6);
            sr9 sr9VarR2 = bv3.r(sr9VarK, (gt5) objT6);
            objT = uu5Var2.T();
            if (objT == jy1Var) {
                z = false;
                objT = new p60((byte) 0);
                uu5Var2.t0(objT);
            } else {
                z = false;
            }
            sr9 sr9VarB3 = a8e.b(sr9VarR2, z, (gt5) objT);
            objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = t60.t;
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarB4 = rjg.b(sr9VarB3, woi.a, (PointerInputEventHandler) objT2);
            wa9 wa9VarC2 = tn1.c(xe8.u, z);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarB4);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC2);
            tl8.P(akd.x, uu5Var2, scbVarM2);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            sr9 sr9VarH2 = dtk.h(h8e.A0(pr9Var, du7Var));
            if (i6 == 256) {
                z2 = true;
            } else {
                z2 = false;
            }
            objT3 = uu5Var2.T();
            if (z2) {
                objT3 = new q60();
                uu5Var2.t0(objT3);
            } else {
                objT3 = new q60();
                uu5Var2.t0(objT3);
            }
            lg5 lg5Var2 = (lg5) objT3;
            long j5 = mqhVar.c;
            long j6 = mqhVar.d;
            long j7 = mqhVar.e;
            long j8 = mqhVar.f;
            objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = new q10((byte) 6);
                uu5Var2.t0(objT4);
            }
            et5 et5Var2 = (et5) objT4;
            int i10 = (i3 << 15) & 2146959360;
            int i11 = ((i3 >> 9) & 896) | 1600566;
            int i12 = i3 >> 3;
            cz2 cz2Var7 = cz2Var4;
            c(sr9VarH2, lg5Var2, j5, j6, j8, j7, cz2Var7, t5hVar, t5hVar3, et5Var2, cz2Var5, cz2VarN, f, s1bVar, uu5Var2, i10, i11 | (458752 & i12) | (29360128 & i12) | (i12 & 234881024));
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: r60
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v60.a(sr9Var, cz2Var, t5hVar, t5hVar2, cz2Var2, cz2Var3, f, s1bVar, du7Var, mqhVar, (uu5) obj, nal.K(i | 1), nal.K(i2));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX WARN: Code duplicated, block: B:23:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0071  */
    /* JADX WARN: Code duplicated, block: B:30:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:44:? A[RETURN, SYNTHETIC] */
    public static final void b(final cz2 cz2Var, sr9 sr9Var, final cz2 cz2Var2, cz2 cz2Var3, float f, du7 du7Var, final mqh mqhVar, s1b s1bVar, uu5 uu5Var, final int i, final int i2) {
        cz2 cz2Var4;
        int i3;
        int i4;
        boolean z;
        final float f2;
        final du7 du7Var2;
        final s1b s1bVar2;
        final cz2 cz2Var5;
        final sr9 sr9Var2;
        f0d f0dVarW;
        cz2 cz2Var6;
        int i5;
        sr9 sr9Var3;
        cz2 cz2Var7;
        float f3;
        du7 du7Var3;
        s1b s1bVar3;
        float f4;
        uu5Var.k0(660588393);
        int i6 = i | 48;
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 3072) == 0) {
                cz2Var4 = cz2Var3;
                i6 |= uu5Var.i(cz2Var4) ? 2048 : 1024;
            }
            int i8 = i6 | 90112;
            if (uu5Var.g(mqhVar)) {
                i3 = 1048576;
            } else {
                i3 = 524288;
            }
            i4 = i8 | i3 | 113246208;
            if ((38347923 & i4) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i4 & 1, z)) {
                uu5Var.d0();
                if ((i & 1) != 0 || uu5Var.D()) {
                    if (i7 != 0) {
                        cz2Var6 = wpa.d;
                    } else {
                        cz2Var6 = cz2Var4;
                    }
                    float f5 = nqh.b;
                    WeakHashMap weakHashMap = mak.w;
                    du7 du7Var4 = new du7(new toi(e9e.j(uu5Var).g, e9e.j(uu5Var).b), 31);
                    s1b s1bVar4 = nqh.a;
                    cz2 cz2Var8 = cz2Var6;
                    i5 = i4 & (-458753);
                    sr9Var3 = pr9.q;
                    cz2Var7 = cz2Var8;
                    f3 = f5;
                    du7Var3 = du7Var4;
                    s1bVar3 = s1bVar4;
                } else {
                    uu5Var.b0();
                    f3 = f;
                    du7Var3 = du7Var;
                    s1bVar3 = s1bVar;
                    i5 = i4 & (-458753);
                    cz2Var7 = cz2Var4;
                    sr9Var3 = sr9Var;
                }
                uu5Var.s();
                t5h t5hVarA = wki.a(12, uu5Var);
                t5h t5hVar = t5h.d;
                if (!cf4.c(f3, Float.NaN) || cf4.c(f3, Float.POSITIVE_INFINITY)) {
                    f4 = nqh.b;
                } else {
                    f4 = f3;
                }
                a(sr9Var3, cz2Var, t5hVarA, t5hVar, cz2Var2, cz2Var7, f4, s1bVar3, du7Var3, mqhVar, uu5Var, ((i5 << 12) & 29360128) | 807103542, (i5 >> 15) & 1022);
                sr9Var2 = sr9Var3;
                cz2Var5 = cz2Var7;
                du7Var2 = du7Var3;
                f2 = f3;
                s1bVar2 = s1bVar3;
            } else {
                uu5Var.b0();
                f2 = f;
                du7Var2 = du7Var;
                s1bVar2 = s1bVar;
                cz2Var5 = cz2Var4;
                sr9Var2 = sr9Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: o60
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        v60.b(cz2Var, sr9Var2, cz2Var2, cz2Var5, f2, du7Var2, mqhVar, s1bVar2, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i6 = i | 3120;
        cz2Var4 = cz2Var3;
        int i9 = i6 | 90112;
        if (uu5Var.g(mqhVar)) {
            i3 = 1048576;
        } else {
            i3 = 524288;
        }
        i4 = i9 | i3 | 113246208;
        if ((38347923 & i4) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i4 & 1, z)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                if (i7 != 0) {
                    cz2Var6 = wpa.d;
                } else {
                    cz2Var6 = cz2Var4;
                }
                float f6 = nqh.b;
                WeakHashMap weakHashMap2 = mak.w;
                du7 du7Var5 = new du7(new toi(e9e.j(uu5Var).g, e9e.j(uu5Var).b), 31);
                s1b s1bVar5 = nqh.a;
                cz2 cz2Var9 = cz2Var6;
                i5 = i4 & (-458753);
                sr9Var3 = pr9.q;
                cz2Var7 = cz2Var9;
                f3 = f6;
                du7Var3 = du7Var5;
                s1bVar3 = s1bVar5;
            } else {
                if (i7 != 0) {
                    cz2Var6 = wpa.d;
                } else {
                    cz2Var6 = cz2Var4;
                }
                float f7 = nqh.b;
                WeakHashMap weakHashMap3 = mak.w;
                du7 du7Var6 = new du7(new toi(e9e.j(uu5Var).g, e9e.j(uu5Var).b), 31);
                s1b s1bVar6 = nqh.a;
                cz2 cz2Var10 = cz2Var6;
                i5 = i4 & (-458753);
                sr9Var3 = pr9.q;
                cz2Var7 = cz2Var10;
                f3 = f7;
                du7Var3 = du7Var6;
                s1bVar3 = s1bVar6;
            }
            uu5Var.s();
            t5h t5hVarA2 = wki.a(12, uu5Var);
            t5h t5hVar2 = t5h.d;
            if (cf4.c(f3, Float.NaN)) {
                f4 = nqh.b;
            } else {
                f4 = nqh.b;
            }
            a(sr9Var3, cz2Var, t5hVarA2, t5hVar2, cz2Var2, cz2Var7, f4, s1bVar3, du7Var3, mqhVar, uu5Var, ((i5 << 12) & 29360128) | 807103542, (i5 >> 15) & 1022);
            sr9Var2 = sr9Var3;
            cz2Var5 = cz2Var7;
            du7Var2 = du7Var3;
            f2 = f3;
            s1bVar2 = s1bVar3;
        } else {
            uu5Var.b0();
            f2 = f;
            du7Var2 = du7Var;
            s1bVar2 = s1bVar;
            cz2Var5 = cz2Var4;
            sr9Var2 = sr9Var;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: o60
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    v60.b(cz2Var, sr9Var2, cz2Var2, cz2Var5, f2, du7Var2, mqhVar, s1bVar2, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void c(final sr9 sr9Var, final lg5 lg5Var, final long j, final long j2, final long j3, long j4, final cz2 cz2Var, final t5h t5hVar, final t5h t5hVar2, final et5 et5Var, final cz2 cz2Var2, cz2 cz2Var3, final float f, final s1b s1bVar, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        s1b s1bVar2;
        cz2 cz2Var4;
        final long j5 = j4;
        pp6 pp6Var = jn4.e;
        pg1 pg1Var = xe8.G;
        uu5Var.k0(239553141);
        if ((i & 6) == 0) {
            i3 = i | (uu5Var.g(sr9Var) ? 4 : 2);
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? uu5Var.g(lg5Var) : uu5Var.i(lg5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.f(j) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.f(j2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.f(j3) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var.f(j5) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var.g(t5hVar) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= uu5Var.i(null) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= uu5Var.g(t5hVar2) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.i(et5Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(pp6Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.g(pg1Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.e(0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.h(false) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= uu5Var.i(cz2Var2) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= uu5Var.i(cz2Var3) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= uu5Var.d(f) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            s1bVar2 = s1bVar;
            i4 |= uu5Var.g(s1bVar2) ? 67108864 : 33554432;
        } else {
            s1bVar2 = s1bVar;
        }
        int i5 = i4;
        if (uu5Var.Y(i3 & 1, ((i3 & 306783379) == 306783378 && (38347923 & i5) == 38347922) ? false : true)) {
            boolean z = ((i3 & 112) == 32 || ((i3 & 64) != 0 && uu5Var.g(lg5Var))) | ((i5 & 112) == 32) | ((i5 & 896) == 256) | ((i5 & 7168) == 2048) | ((29360128 & i5) == 8388608);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new pqh(lg5Var, f, s1bVar2);
                uu5Var.t0(objT);
            }
            pqh pqhVar = (pqh) objT;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, pqhVar);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(f81.m(pr9Var, "navigationIcon"), 4.0f, 0.0f, 0.0f, 0.0f, 14);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            zk4 zk4Var = a73.a;
            ick.c(lra.j(j, zk4Var), cz2Var2, uu5Var, 8 | ((i5 >> 12) & 112));
            uu5Var.r(true);
            uu5Var.i0(408669108);
            sr9 sr9VarH0 = leg.H0(f81.m(pr9Var, "title"), 4.0f, 0.0f, 2);
            uu5Var.i0(-402447002);
            uu5Var.r(false);
            sr9 sr9VarK = sr9VarH0.K(pr9Var);
            boolean z3 = (i5 & 14) == 4;
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == jy1Var) {
                objT2 = new qf(et5Var, (byte) 6);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarZ = ick.Z(sr9VarK, (gt5) objT2);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarZ);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            fcb.m(j2, t5hVar, cz2Var, uu5Var, ((i3 >> 9) & 14) | ((i3 >> 18) & 112) | ((i3 >> 12) & 896));
            uu5Var.r(true);
            uu5Var.r(false);
            sr9 sr9VarJ1 = leg.J0(f81.m(pr9Var, "actionIcons"), 0.0f, 0.0f, 4.0f, 0.0f, 11);
            wa9 wa9VarC3 = tn1.c(rg1Var, false);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarJ1);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC3);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            j5 = j4;
            cz2Var4 = cz2Var3;
            ick.c(zk4Var.a(new wl2(j5)), cz2Var4, uu5Var, 8 | ((i5 >> 15) & 112));
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            cz2Var4 = cz2Var3;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final cz2 cz2Var5 = cz2Var4;
            f0dVarW.d = new ut5() { // from class: s60
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    v60.c(sr9Var, lg5Var, j, j2, j3, j5, cz2Var, t5hVar, t5hVar2, et5Var, cz2Var2, cz2Var5, f, s1bVar, (uu5) obj, iK, iK2);
                    return woi.a;
                }
            };
        }
    }
}
