package defpackage;

import android.content.Context;
import android.provider.Settings;

/* JADX INFO: loaded from: classes.dex */
public abstract class g06 {
    public static final jhd a = khd.b(22.0f);
    public static final float b = 420.0f;

    /* JADX WARN: Code duplicated, block: B:101:0x0146  */
    /* JADX WARN: Code duplicated, block: B:102:0x0149  */
    /* JADX WARN: Code duplicated, block: B:104:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0150  */
    /* JADX WARN: Code duplicated, block: B:107:0x0153  */
    /* JADX WARN: Code duplicated, block: B:108:0x0155  */
    /* JADX WARN: Code duplicated, block: B:111:0x015a  */
    /* JADX WARN: Code duplicated, block: B:112:0x015c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0160  */
    /* JADX WARN: Code duplicated, block: B:115:0x0164  */
    /* JADX WARN: Code duplicated, block: B:118:0x0172  */
    /* JADX WARN: Code duplicated, block: B:119:0x0175  */
    /* JADX WARN: Code duplicated, block: B:121:0x0178  */
    /* JADX WARN: Code duplicated, block: B:122:0x018f  */
    /* JADX WARN: Code duplicated, block: B:125:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:127:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:130:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:132:0x020f  */
    /* JADX WARN: Code duplicated, block: B:135:0x0227  */
    /* JADX WARN: Code duplicated, block: B:139:0x0232  */
    /* JADX WARN: Code duplicated, block: B:141:0x0236 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x0238  */
    /* JADX WARN: Code duplicated, block: B:143:0x023b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0241  */
    /* JADX WARN: Code duplicated, block: B:147:0x0298  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:76:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:79:0x0100  */
    /* JADX WARN: Code duplicated, block: B:80:0x0105  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0112  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0137  */
    /* JADX WARN: Code duplicated, block: B:95:0x013b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0141  */
    public static final void a(final jw6 jw6Var, final String str, final String str2, sr9 sr9Var, et5 et5Var, final String str3, final et5 et5Var2, String str4, et5 et5Var3, boolean z, boolean z2, boolean z3, uu5 uu5Var, final int i, final int i2, final int i3) {
        sr9 sr9Var2;
        int i4;
        et5 et5Var4;
        int i5;
        int i6;
        et5 et5Var5;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z4;
        final String str5;
        final boolean z5;
        final et5 et5Var6;
        final sr9 sr9Var3;
        final et5 et5Var7;
        final boolean z6;
        final boolean z7;
        f0d f0dVarW;
        sr9 sr9VarJ;
        String str6;
        et5 et5Var8;
        boolean z8;
        boolean z9;
        boolean z10;
        ea6 ea6Var;
        ea6 ea6Var2;
        boolean z11;
        cn2 cn2Var;
        long jU;
        long j;
        float f;
        uu5 uu5Var2;
        float f2;
        jw6Var.getClass();
        str.getClass();
        str2.getClass();
        uu5Var.k0(147721376);
        int i15 = i | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128);
        int i16 = i3 & 8;
        if (i16 != 0) {
            i4 = i15 | 3072;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i4 = i15 | (uu5Var.g(sr9Var2) ? 2048 : 1024);
        }
        int i17 = i3 & 16;
        if (i17 != 0) {
            i5 = i4 | 24576;
            et5Var4 = et5Var;
        } else {
            et5Var4 = et5Var;
            i5 = i4 | (uu5Var.i(et5Var4) ? 16384 : 8192);
        }
        int i18 = i5 | (uu5Var.g(str3) ? 131072 : 65536) | (uu5Var.i(et5Var2) ? 1048576 : 524288);
        int i19 = i3 & 128;
        if (i19 != 0) {
            i6 = i18 | 12582912;
        } else {
            i6 = i18 | (uu5Var.g(str4) ? 8388608 : 4194304);
        }
        int i20 = i3 & 256;
        if (i20 != 0) {
            i7 = i6 | 100663296;
            et5Var5 = et5Var3;
        } else {
            et5Var5 = et5Var3;
            i7 = i6 | (uu5Var.i(et5Var5) ? 67108864 : 33554432);
        }
        int i21 = i3 & 512;
        if (i21 == 0) {
            if ((i & 805306368) == 0) {
                i8 = i7 | (uu5Var.h(z) ? 536870912 : 268435456);
            }
            i9 = i3 & 1024;
            if (i9 != 0) {
                i10 = 6;
            } else if ((i2 & 6) == 0) {
                if (uu5Var.h(z2)) {
                    i11 = 4;
                } else {
                    i11 = 2;
                }
                i10 = i2 | i11;
            } else {
                i10 = i2;
            }
            i12 = i3 & 2048;
            if (i12 != 0) {
                i14 = i10 | 48;
            } else {
                if (uu5Var.h(z3)) {
                    i13 = 32;
                } else {
                    i13 = 16;
                }
                i14 = i10 | i13;
            }
            if ((i8 & 306783379) == 306783378 || (i14 & 19) != 18) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i8 & 1, z4)) {
                sr9VarJ = pr9.q;
                if (i16 != 0) {
                    sr9Var2 = sr9VarJ;
                }
                if (i17 != 0) {
                    et5Var4 = null;
                }
                if (i19 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                if (i20 != 0) {
                    et5Var8 = null;
                } else {
                    et5Var8 = et5Var5;
                }
                if (i21 != 0) {
                    z8 = true;
                } else {
                    z8 = z;
                }
                boolean z12 = z8;
                if (i9 != 0) {
                    z9 = false;
                } else {
                    z9 = z2;
                }
                if (i12 != 0) {
                    z10 = false;
                } else {
                    z10 = z3;
                }
                ea6Var = (ea6) uu5Var.k(n86.f);
                if (z9) {
                    ea6Var2 = null;
                } else {
                    ea6Var2 = ea6Var;
                }
                if (ea6Var2 != null) {
                    uu5Var.i0(226346457);
                    boolean z13 = !((ey5) uu5Var.k(dy5.a)).a;
                    uu5Var.r(false);
                    z11 = z13;
                } else {
                    uu5Var.i0(-1573193188);
                    uu5Var.r(false);
                    z11 = false;
                }
                cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                if (z9) {
                    jU = rn3.u(wl2.c(0.08f, cn2Var.a), cn2Var.G);
                } else {
                    jU = cn2Var.H;
                }
                j = jU;
                sr9 sr9VarF = ttf.f(ttf.v(sr9Var2, 0.0f, b, 1), 1.0f);
                if (z11) {
                    uu5Var.i0(-1572785874);
                    long jC = wl2.c(0.16f, -72057594037927936L);
                    long jC2 = wl2.c(0.16f, -72057594037927936L);
                    jhd jhdVar = a;
                    f = 0.0f;
                    sr9VarJ = n86.j(dtk.g(q6e.T(sr9VarJ, 18.0f, jhdVar, jC, jC2, 4), jhdVar), ea6Var2, jhdVar, uu5Var, 390, 0);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    f = 0.0f;
                    uu5Var2 = uu5Var;
                    uu5Var2.i0(-1572482446);
                    uu5Var2.r(false);
                }
                sr9 sr9VarK = sr9VarF.K(sr9VarJ);
                if (z11) {
                    j = 0;
                }
                if (!z11 || z9) {
                    f2 = f;
                } else {
                    f2 = 3.0f;
                }
                if (!z11) {
                    if (z9) {
                        f = 1.0f;
                    } else {
                        f = 10.0f;
                    }
                }
                String str7 = str6;
                float f3 = f2;
                long j2 = j;
                gjg.a(sr9VarK, a, j2, 0L, f3, f, z9 ? h8e.c(1.0f, wl2.c(0.6f, cn2Var.B)) : null, ul8.N(1194264251, new zz5(jw6Var, str, str2, et5Var4, str3, et5Var2, str7, et5Var8, z12, z9, z10), uu5Var2), uu5Var2, 12582960, 8);
                sr9Var3 = sr9Var2;
                str5 = str7;
                et5Var7 = et5Var4;
                et5Var6 = et5Var8;
                z6 = z12;
                z5 = z9;
                z7 = z10;
            } else {
                uu5Var.b0();
                str5 = str4;
                z5 = z2;
                et5Var6 = et5Var5;
                sr9Var3 = sr9Var2;
                et5Var7 = et5Var4;
                z6 = z;
                z7 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: b06
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        g06.a(jw6Var, str, str2, sr9Var3, et5Var7, str3, et5Var2, str5, et5Var6, z6, z5, z7, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i7 |= 805306368;
        i8 = i7;
        i9 = i3 & 1024;
        if (i9 != 0) {
            i10 = 6;
        } else if ((i2 & 6) == 0) {
            if (uu5Var.h(z2)) {
                i11 = 4;
            } else {
                i11 = 2;
            }
            i10 = i2 | i11;
        } else {
            i10 = i2;
        }
        i12 = i3 & 2048;
        if (i12 != 0) {
            i14 = i10 | 48;
        } else {
            if (uu5Var.h(z3)) {
                i13 = 32;
            } else {
                i13 = 16;
            }
            i14 = i10 | i13;
        }
        if ((i8 & 306783379) == 306783378) {
            z4 = true;
        } else {
            z4 = true;
        }
        if (uu5Var.Y(i8 & 1, z4)) {
            sr9VarJ = pr9.q;
            if (i16 != 0) {
                sr9Var2 = sr9VarJ;
            }
            if (i17 != 0) {
                et5Var4 = null;
            }
            if (i19 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            if (i20 != 0) {
                et5Var8 = null;
            } else {
                et5Var8 = et5Var5;
            }
            if (i21 != 0) {
                z8 = true;
            } else {
                z8 = z;
            }
            boolean z14 = z8;
            if (i9 != 0) {
                z9 = false;
            } else {
                z9 = z2;
            }
            if (i12 != 0) {
                z10 = false;
            } else {
                z10 = z3;
            }
            ea6Var = (ea6) uu5Var.k(n86.f);
            if (z9) {
                ea6Var2 = null;
            } else {
                ea6Var2 = ea6Var;
            }
            if (ea6Var2 != null) {
                uu5Var.i0(226346457);
                boolean z15 = !((ey5) uu5Var.k(dy5.a)).a;
                uu5Var.r(false);
                z11 = z15;
            } else {
                uu5Var.i0(-1573193188);
                uu5Var.r(false);
                z11 = false;
            }
            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            if (z9) {
                jU = rn3.u(wl2.c(0.08f, cn2Var.a), cn2Var.G);
            } else {
                jU = cn2Var.H;
            }
            j = jU;
            sr9 sr9VarF2 = ttf.f(ttf.v(sr9Var2, 0.0f, b, 1), 1.0f);
            if (z11) {
                uu5Var.i0(-1572785874);
                long jC3 = wl2.c(0.16f, -72057594037927936L);
                long jC4 = wl2.c(0.16f, -72057594037927936L);
                jhd jhdVar2 = a;
                f = 0.0f;
                sr9VarJ = n86.j(dtk.g(q6e.T(sr9VarJ, 18.0f, jhdVar2, jC3, jC4, 4), jhdVar2), ea6Var2, jhdVar2, uu5Var, 390, 0);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                f = 0.0f;
                uu5Var2 = uu5Var;
                uu5Var2.i0(-1572482446);
                uu5Var2.r(false);
            }
            sr9 sr9VarK2 = sr9VarF2.K(sr9VarJ);
            if (z11) {
                j = 0;
            }
            if (z11) {
                f2 = f;
            } else {
                f2 = f;
            }
            if (!z11) {
                if (z9) {
                    f = 1.0f;
                } else {
                    f = 10.0f;
                }
            }
            if (z9) {
            }
            String str8 = str6;
            float f4 = f2;
            long j3 = j;
            gjg.a(sr9VarK2, a, j3, 0L, f4, f, z9 ? h8e.c(1.0f, wl2.c(0.6f, cn2Var.B)) : null, ul8.N(1194264251, new zz5(jw6Var, str, str2, et5Var4, str3, et5Var2, str8, et5Var8, z14, z9, z10), uu5Var2), uu5Var2, 12582960, 8);
            sr9Var3 = sr9Var2;
            str5 = str8;
            et5Var7 = et5Var4;
            et5Var6 = et5Var8;
            z6 = z14;
            z5 = z9;
            z7 = z10;
        } else {
            uu5Var.b0();
            str5 = str4;
            z5 = z2;
            et5Var6 = et5Var5;
            sr9Var3 = sr9Var2;
            et5Var7 = et5Var4;
            z6 = z;
            z7 = z3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: b06
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    g06.a(jw6Var, str, str2, sr9Var3, et5Var7, str3, et5Var2, str5, et5Var6, z6, z5, z7, (uu5) obj, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(boolean z, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5Var.k0(1148358841);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i | 48;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            w04 w04Var = (w04) uu5Var.k(x13.e);
            int iN0 = w04Var.N0(16.0f);
            int iN1 = w04Var.N0(8.0f);
            x3g x3gVarE0 = ayc.e0(1.0f, 400.0f, null, 4);
            wr4 wr4VarF = qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2);
            x3g x3gVarE1 = ayc.e0(1.0f, 400.0f, null, 4);
            boolean zE = uu5Var.e(iN0);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zE || objT == jy1Var) {
                objT = new c06(iN0);
                uu5Var.t0(objT);
            }
            wr4 wr4VarA = wr4VarF.a(qr4.n(x3gVarE1, (gt5) objT)).a(qr4.h(x3gVarE0, 0.96f, 4));
            sh3 sh3Var = ol4.c;
            h15 h15VarG = qr4.g(ayc.o0(220, 0, sh3Var, 2), 0.0f, 2);
            tji tjiVarO0 = ayc.o0(220, 0, sh3Var, 2);
            boolean zE2 = uu5Var.e(iN1);
            Object objT2 = uu5Var.T();
            if (zE2 || objT2 == jy1Var) {
                objT2 = new c06(iN1);
                uu5Var.t0(objT2);
            }
            h15 h15VarA = h15VarG.a(qr4.q(tjiVarO0, (gt5) objT2)).a(qr4.i(ayc.o0(220, 0, sh3Var, 2), 0.98f, 4));
            cz2 cz2VarN = ul8.N(-81589359, new fqe(cz2Var, (byte) 1), uu5Var);
            int i3 = (i2 & 14) | 196656;
            sr9Var2 = pr9.q;
            ul8.d(z, sr9Var2, wr4VarA, h15VarA, null, cz2VarN, uu5Var, i3, 16);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wz5(z, sr9Var2, cz2Var, i);
        }
    }

    public static final void c(int i, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(-179222123);
        int i2 = (uu5Var.i(cz2Var) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            int iN0 = ((w04) uu5Var.k(x13.e)).N0(8.0f);
            boolean zE = uu5Var.e(iN0);
            Object objT = uu5Var.T();
            if (zE || objT == a13.a) {
                objT = new e06(iN0);
                uu5Var.t0(objT);
            }
            wa9 wa9Var = (wa9) objT;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9Var);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            cz2Var2.p(uu5Var, 6);
            if (cz2Var == null) {
                uu5Var.i0(1879280909);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-770662028);
                fk2.t(i2 & 14, cz2Var, uu5Var, false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new u81(cz2Var, cz2Var2, sr9Var, i, (byte) 1);
        }
    }

    public static final void d(jw6 jw6Var, String str, String str2, et5 et5Var, String str3, et5 et5Var2, String str4, et5 et5Var3, boolean z, boolean z2, boolean z3, uu5 uu5Var, int i) {
        String str5;
        et5 et5Var4;
        String str6;
        et5 et5Var5;
        boolean z4;
        float f;
        cz2 cz2VarN;
        uu5Var.k0(-1641007247);
        int i2 = i | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.g(str3) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536) | (uu5Var.g(str4) ? 1048576 : 524288) | (uu5Var.i(et5Var3) ? 8388608 : 4194304) | (uu5Var.h(z) ? 67108864 : 33554432) | (uu5Var.h(z2) ? 536870912 : 268435456);
        int i3 = uu5Var.h(z3) ? 4 : 2;
        if (uu5Var.Y(i2 & 1, ((306783379 & i2) == 306783378 && (i3 & 3) == 2) ? false : true)) {
            zk4 zk4Var = sl8.a;
            boolean z5 = rn3.I(((pl8) uu5Var.k(zk4Var)).a.p) < 0.5f;
            float f2 = et5Var != null ? 0.0f : 12.0f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarI0 = leg.I0(16.0f, 12.0f, f2, 12.0f, pr9Var);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarI0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z6 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z6) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            e(jw6Var, z5, z3, uu5Var, (i2 & 14) | ((i3 << 6) & 896));
            sr9 sr9VarJ0 = leg.J0(new xj7(1.0f, true), 12.0f, 2.0f, 0.0f, 0.0f, 12);
            boolean z7 = (i2 & 234881024) == 67108864;
            Object objT = uu5Var.T();
            if (z7 || objT == a13.a) {
                objT = new q21((byte) 3, z);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9VarJ0, true, (gt5) objT);
            byte b2 = 0;
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarB);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.i, uu5Var, ((i2 >> 3) & 14) | 1572864, 24960, 110522);
            ayc.k(uu5Var, ttf.h(pr9Var, 2.0f));
            r4h.b(str2, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, (i2 >> 6) & 14, 0, 131066);
            uu5Var.r(true);
            if (et5Var != null) {
                uu5Var.i0(-481620952);
                f = 0.0f;
                z4 = true;
                ick.g(et5Var, tl8.G(ttf.p(pr9Var, 48.0f), 0.0f, -4.0f, 1), false, null, null, null, ihk.u, uu5Var, 1572912 | ((i2 >> 9) & 14), 60);
                uu5Var.r(false);
            } else {
                z4 = true;
                f = 0.0f;
                uu5Var.i0(-481083753);
                uu5Var.r(false);
            }
            uu5Var.r(z4);
            if (str3 == null || et5Var2 == null) {
                str5 = str3;
                et5Var4 = et5Var2;
                str6 = str4;
                et5Var5 = et5Var3;
                uu5Var.i0(-1619815909);
                uu5Var.r(false);
            } else {
                bvc.p(4.0f, -1621384261, uu5Var, uu5Var, r2);
                if (str4 == null || et5Var3 == null) {
                    str6 = str4;
                    et5Var5 = et5Var3;
                    uu5Var.i0(-1621030737);
                    uu5Var.r(false);
                    cz2VarN = null;
                } else {
                    uu5Var.i0(-1621278303);
                    str6 = str4;
                    et5Var5 = et5Var3;
                    cz2VarN = ul8.N(-1964152171, new xz5(b2, et5Var5, str6), uu5Var);
                    uu5Var.r(false);
                }
                str5 = str3;
                et5Var4 = et5Var2;
                c(48, cz2VarN, ul8.N(-1745051665, new yz5(et5Var4, z2, z5, str5), uu5Var), uu5Var, leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 0.0f, et5Var != null ? 12.0f : f, 0.0f, 11));
                uu5Var.r(false);
            }
            uu5Var.r(z4);
        } else {
            str5 = str3;
            et5Var4 = et5Var2;
            str6 = str4;
            et5Var5 = et5Var3;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zz5(jw6Var, str, str2, et5Var, str5, et5Var4, str6, et5Var5, z, z2, z3, i);
        }
    }

    public static final void e(jw6 jw6Var, boolean z, boolean z2, uu5 uu5Var, int i) {
        uu5Var.k0(-117282734);
        byte b2 = 4;
        int i2 = (uu5Var.g(jw6Var) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128);
        byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            long j = ((pl8) uu5Var.k(sl8.a)).a.a;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = bf3.a(0.0f);
                uu5Var.t0(objT);
            }
            yz yzVar = (yz) objT;
            Boolean boolValueOf = Boolean.valueOf(z2);
            boolean zI = ((i2 & 896) == 256) | uu5Var.i(yzVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new f06(z2, yzVar, (ja3) null, b3);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, 40.0f);
            boolean zI2 = uu5Var.i(yzVar) | uu5Var.f(j);
            Object objT3 = uu5Var.T();
            if (zI2 || objT3 == obj) {
                objT3 = new a06(yzVar, j, b3);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarR = bv3.r(sr9VarP, (gt5) objT3);
            boolean zI3 = uu5Var.i(yzVar);
            Object objT4 = uu5Var.T();
            if (zI3 || objT4 == obj) {
                objT4 = new gb0(yzVar, b2);
                uu5Var.t0(objT4);
            }
            sr9 sr9VarW = v76.w(dtk.g(ick.Z(sr9VarR, (gt5) objT4), khd.a), wl2.c(z ? 0.22f : 0.14f, j), qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            rs6.a(jw6Var, null, ttf.p(pr9Var, 18.0f), j, uu5Var, (i2 & 14) | 432, 0);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wt2(jw6Var, z, z2, i);
        }
    }

    public static final boolean f(uu5 uu5Var) {
        Context context = (Context) uu5Var.k(st.b);
        boolean zG = uu5Var.g(null);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = Boolean.valueOf(Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f) == 0.0f);
            uu5Var.t0(objT);
        }
        return ((Boolean) objT).booleanValue();
    }
}
