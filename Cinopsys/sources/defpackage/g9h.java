package defpackage;

import com.cinopsys.movieshows.R;
import j$.util.Collection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g9h {
    public static final List a = bn1.O(new uub(15), new uub(14), new uub(12), new uub(8), new uub(0, true, true, true));
    public static final yu7 b;
    public static final float c;
    public static final float d;
    public static final float e;
    public static final float f;
    public static final float g;
    public static final float h;

    static {
        vu7.a(0.5f);
        b = new yu7(0.5f, 17, 0);
        c = 216.0f;
        d = 176.0f;
        e = 224.0f;
        f = 104.0f;
        g = 112.0f;
        h = 16.0f;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:33:0x0057  */
    /* JADX WARN: Code duplicated, block: B:35:0x005b  */
    /* JADX WARN: Code duplicated, block: B:37:0x0063  */
    /* JADX WARN: Code duplicated, block: B:38:0x0066  */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:58:0x013b  */
    /* JADX WARN: Code duplicated, block: B:60:0x0146  */
    /* JADX WARN: Code duplicated, block: B:62:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:65:0x0201  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void a(final pke pkeVar, final d17 d17Var, float f2, int i, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        float f3;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z;
        final float f4;
        final int i9;
        f0d f0dVarW;
        float f5;
        int i10;
        kn5 kn5Var;
        yk6 yk6Var;
        String str;
        pkeVar.getClass();
        uu5Var.k0(373355798);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(pkeVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(d17Var) ? 32 : 16;
        }
        int i11 = i3 & 4;
        if (i11 == 0) {
            if ((i2 & 384) == 0) {
                f3 = f2;
                i4 |= uu5Var.d(f3) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    i6 = i;
                    if (uu5Var.e(i6)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i4 |= i7;
                }
                i8 = i4;
                if ((i8 & 1171) != 1170) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i8 & 1, z)) {
                    if (i11 != 0) {
                        f5 = 36.0f;
                    } else {
                        f5 = f3;
                    }
                    if (i5 != 0) {
                        i10 = 2;
                    } else {
                        i10 = i6;
                    }
                    Set set = fke.a;
                    kn5Var = cki.a;
                    xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    float f6 = f5;
                    String str2 = pkeVar.a;
                    yk6Var = ym.a;
                    leg.I(str2, new rbk(yk6Var), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, fke.r(str2, -0.02d), 0L, 0, 0, 0L, null, null, 0, 16777054), 60.0f, 64.0f, po5.A), null, 0, false, 1, 0, null, uu5Var, 1769472, 920);
                    str = pkeVar.c;
                    if (str == null) {
                        uu5Var.i0(58059610);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(58059611);
                        leg.I(str, leg.J0(new rbk(yk6Var), 6.0f, 0.0f, 0.0f, 0.0f, 14), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 33.0f, 40.0f, po5.y), null, 0, false, 1, 0, null, uu5Var, 1572864, 952);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                    int i12 = i10;
                    leg.I(pkeVar.b, leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13), fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, ku7.c, 14680030), f6, 1.25f * f6, po5.y), null, 2, false, i12, 0, null, uu5Var, ((i8 << 9) & 3670016) | 24624, 936);
                    i9 = i12;
                    f4 = f6;
                } else {
                    uu5Var.b0();
                    f4 = f3;
                    i9 = i6;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: f9h
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            g9h.a(pkeVar, d17Var, f4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 3072;
            i6 = i;
            i8 = i4;
            if ((i8 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i8 & 1, z)) {
                if (i11 != 0) {
                    f5 = 36.0f;
                } else {
                    f5 = f3;
                }
                if (i5 != 0) {
                    i10 = 2;
                } else {
                    i10 = i6;
                }
                Set set2 = fke.a;
                kn5Var = cki.a;
                xhd xhdVarA2 = uhd.a(jn4.a, xe8.D, uu5Var, 0);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                pr9 pr9Var2 = pr9.q;
                sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var2);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA2);
                tl8.P(akd.x, uu5Var, scbVarM2);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1);
                float f7 = f5;
                String str3 = pkeVar.a;
                yk6Var = ym.a;
                leg.I(str3, new rbk(yk6Var), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, fke.r(str3, -0.02d), 0L, 0, 0, 0L, null, null, 0, 16777054), 60.0f, 64.0f, po5.A), null, 0, false, 1, 0, null, uu5Var, 1769472, 920);
                str = pkeVar.c;
                if (str == null) {
                    uu5Var.i0(58059610);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(58059611);
                    leg.I(str, leg.J0(new rbk(yk6Var), 6.0f, 0.0f, 0.0f, 0.0f, 14), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 33.0f, 40.0f, po5.y), null, 0, false, 1, 0, null, uu5Var, 1572864, 952);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                int i13 = i10;
                leg.I(pkeVar.b, leg.J0(pr9Var2, 0.0f, 12.0f, 0.0f, 0.0f, 13), fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, ku7.c, 14680030), f7, 1.25f * f7, po5.y), null, 2, false, i13, 0, null, uu5Var, ((i8 << 9) & 3670016) | 24624, 936);
                i9 = i13;
                f4 = f7;
            } else {
                uu5Var.b0();
                f4 = f3;
                i9 = i6;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: f9h
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        g9h.a(pkeVar, d17Var, f4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 384;
        f3 = f2;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                i6 = i;
                if (uu5Var.e(i6)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            i8 = i4;
            if ((i8 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i8 & 1, z)) {
                if (i11 != 0) {
                    f5 = 36.0f;
                } else {
                    f5 = f3;
                }
                if (i5 != 0) {
                    i10 = 2;
                } else {
                    i10 = i6;
                }
                Set set3 = fke.a;
                kn5Var = cki.a;
                xhd xhdVarA3 = uhd.a(jn4.a, xe8.D, uu5Var, 0);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                pr9 pr9Var3 = pr9.q;
                sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var3);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, xhdVarA3);
                tl8.P(akd.x, uu5Var, scbVarM3);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF2);
                float f8 = f5;
                String str4 = pkeVar.a;
                yk6Var = ym.a;
                leg.I(str4, new rbk(yk6Var), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, fke.r(str4, -0.02d), 0L, 0, 0, 0L, null, null, 0, 16777054), 60.0f, 64.0f, po5.A), null, 0, false, 1, 0, null, uu5Var, 1769472, 920);
                str = pkeVar.c;
                if (str == null) {
                    uu5Var.i0(58059610);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(58059611);
                    leg.I(str, leg.J0(new rbk(yk6Var), 6.0f, 0.0f, 0.0f, 0.0f, 14), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 33.0f, 40.0f, po5.y), null, 0, false, 1, 0, null, uu5Var, 1572864, 952);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                int i14 = i10;
                leg.I(pkeVar.b, leg.J0(pr9Var3, 0.0f, 12.0f, 0.0f, 0.0f, 13), fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, ku7.c, 14680030), f8, 1.25f * f8, po5.y), null, 2, false, i14, 0, null, uu5Var, ((i8 << 9) & 3670016) | 24624, 936);
                i9 = i14;
                f4 = f8;
            } else {
                uu5Var.b0();
                f4 = f3;
                i9 = i6;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: f9h
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        g9h.a(pkeVar, d17Var, f4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 3072;
        i6 = i;
        i8 = i4;
        if ((i8 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i8 & 1, z)) {
            if (i11 != 0) {
                f5 = 36.0f;
            } else {
                f5 = f3;
            }
            if (i5 != 0) {
                i10 = 2;
            } else {
                i10 = i6;
            }
            Set set4 = fke.a;
            kn5Var = cki.a;
            xhd xhdVarA4 = uhd.a(jn4.a, xe8.D, uu5Var, 0);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            pr9 pr9Var4 = pr9.q;
            sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var4);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA4);
            tl8.P(akd.x, uu5Var, scbVarM4);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF3);
            float f9 = f5;
            String str5 = pkeVar.a;
            yk6Var = ym.a;
            leg.I(str5, new rbk(yk6Var), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, fke.r(str5, -0.02d), 0L, 0, 0, 0L, null, null, 0, 16777054), 60.0f, 64.0f, po5.A), null, 0, false, 1, 0, null, uu5Var, 1769472, 920);
            str = pkeVar.c;
            if (str == null) {
                uu5Var.i0(58059610);
                uu5Var.r(false);
            } else {
                uu5Var.i0(58059611);
                leg.I(str, leg.J0(new rbk(yk6Var), 6.0f, 0.0f, 0.0f, 0.0f, 14), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 33.0f, 40.0f, po5.y), null, 0, false, 1, 0, null, uu5Var, 1572864, 952);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            int i15 = i10;
            leg.I(pkeVar.b, leg.J0(pr9Var4, 0.0f, 12.0f, 0.0f, 0.0f, 13), fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, ku7.c, 14680030), f9, 1.25f * f9, po5.y), null, 2, false, i15, 0, null, uu5Var, ((i8 << 9) & 3670016) | 24624, 936);
            i9 = i15;
            f4 = f9;
        } else {
            uu5Var.b0();
            f4 = f3;
            i9 = i6;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: f9h
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    g9h.a(pkeVar, d17Var, f4, i9, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1547451931);
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = ou.k;
                uu5Var.t0(objT);
            }
            wa9 wa9Var = (wa9) objT;
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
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
            fk2.t(6, cz2Var, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gm(cz2Var, i, (byte) 29);
        }
    }

    public static final void c(lke lkeVar, d17 d17Var, int i, uu5 uu5Var, int i2) {
        long j;
        float f2;
        lke lkeVar2 = lkeVar;
        d17 d17Var2 = d17Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        mx6 mx6Var = lkeVar2.r;
        uu5Var.k0(336156699);
        int i3 = i2 | (uu5Var.g(lkeVar2) ? 4 : 2) | (uu5Var.g(d17Var2) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            Set set = fke.a;
            kn5 kn5Var = cki.a;
            Iterator<E> it = mx6Var.iterator();
            if (!it.hasNext()) {
                w46.b();
                return;
            }
            float fMax = ((gke) it.next()).b;
            while (it.hasNext()) {
                fMax = Math.max(fMax, ((gke) it.next()).b);
            }
            Float fValueOf = Float.valueOf(fMax);
            if (fMax <= 0.0f) {
                fValueOf = null;
            }
            float fFloatValue = fValueOf != null ? fValueOf.floatValue() : 1.0f;
            if (lkeVar2.b == nz1.q) {
                j = -72057594037927936L;
                f2 = 0.07f;
            } else {
                j = -4294967296L;
                f2 = 0.1f;
            }
            long jC = wl2.c(f2, j);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            long j2 = jC;
            boolean z2 = true;
            leg.I(lkeVar2.q, null, fke.o(new t5h(d17Var2.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y), null, 0, false, 0, 0, null, uu5Var, 0, 1018);
            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 12.0f, 0.0f, 0.0f, 13);
            pr9 pr9Var2 = pr9Var;
            bo2 bo2VarA2 = zn2.a(new ee0(lkeVar2.a == bz1.t ? 24 : 20, true, new ds()), pg1Var, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var5 = e00Var4;
            tl8.P(e00Var5, uu5Var, bo2VarA2);
            e00 e00Var6 = e00Var3;
            tl8.P(e00Var6, uu5Var, scbVarM2);
            e00 e00Var7 = e00Var2;
            tb2.x(iHashCode2, uu5Var, e00Var7, uu5Var);
            e00 e00Var8 = e00Var;
            tl8.P(e00Var8, uu5Var, sr9VarF1);
            uu5Var.i0(1285405097);
            for (gke gkeVar : ql2.q1(mx6Var, i)) {
                xhd xhdVarA = uhd.a(new ee0(24.0f, z2, new ds()), xe8.E, uu5Var, 54);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var2);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var5, uu5Var, xhdVarA);
                tl8.P(e00Var6, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var7, uu5Var);
                tl8.P(e00Var8, uu5Var, sr9VarF2);
                e00 e00Var9 = e00Var7;
                e00 e00Var10 = e00Var5;
                pr9 pr9Var3 = pr9Var2;
                e00 e00Var11 = e00Var8;
                leg.I(gkeVar.a, ttf.t(pr9Var2, 228.0f), fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 42.0f, po5.z), null, 2, false, 1, 0, null, uu5Var, 1597488, 936);
                sr9 sr9VarG = dtk.g(ttf.h(new xj7(1.0f, true), 18.0f), khd.b(9.0f));
                dl6 dl6Var = qt.e;
                long j3 = j2;
                sr9 sr9VarW = v76.w(sr9VarG, j3, dl6Var);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarW);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var10, uu5Var, wa9VarC);
                tl8.P(e00Var6, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var9, uu5Var);
                tl8.P(e00Var11, uu5Var, sr9VarF3);
                tn1.a(0, uu5Var, v76.w(dtk.g(ttf.f(ttf.c(pr9Var3, 1.0f), gkeVar.b / fFloatValue), khd.b(9.0f)), lkeVar.C << 32, dl6Var));
                uu5Var.r(true);
                j2 = j3;
                lkeVar2 = lkeVar;
                leg.I(gkeVar.c, ttf.t(pr9Var3, 102.0f), fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 6, 0, 0L, null, null, 0, 16744414), 36.0f, 42.0f, po5.y), null, 0, false, 1, 0, null, uu5Var, 1572912, 952);
                uu5Var.r(true);
                e00Var5 = e00Var10;
                pr9Var2 = pr9Var3;
                e00Var7 = e00Var9;
                e00Var6 = e00Var6;
                z2 = true;
                e00Var8 = e00Var11;
            }
            d17Var2 = d17Var;
            boolean z3 = z2;
            lra.x(uu5Var, false, z3, z3);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40(lkeVar2, d17Var2, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x012a  */
    public static final void d(final lke lkeVar, final d17 d17Var, final float f2, final uub uubVar, uu5 uu5Var, final int i) {
        int i2;
        lke lkeVar2;
        d17 d17Var2;
        float f3;
        f0d f0dVarW;
        ut5 ut5Var;
        k3b k3bVar;
        boolean z;
        uu5Var.k0(-1773726816);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(lkeVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(d17Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.d(f2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(uubVar) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            String str = lkeVar.m;
            if (str == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 1;
                ut5Var = new ut5() { // from class: c9h
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        int i3 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i3 | 1);
                                g9h.d(lkeVar, d17Var, f2, uubVar, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i3 | 1);
                                g9h.d(lkeVar, d17Var, f2, uubVar, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                Set set = fke.a;
                kn5 kn5Var = cki.a;
                t5h t5hVarO = fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y);
                String str2 = lkeVar.o;
                bz1 bz1Var = lkeVar.a;
                Collection collection = lkeVar.s;
                String str3 = lkeVar.l;
                String strR1 = xcg.r1(lkeVar.k, " · ", "");
                int length = strR1.length();
                bz1 bz1Var2 = bz1.v;
                if (length <= 0 || ((k0) collection).b() >= 2 || bz1Var == bz1Var2) {
                    strR1 = null;
                }
                boolean z2 = uubVar.a || ((k0) collection).b() >= 2;
                if (uubVar.d) {
                    k3bVar = new k3b(str3, null);
                } else if (!z2) {
                    String strR0 = ql2.R0(ze0.M0(new String[]{str2, strR1}), " · ", null, null, null, 62);
                    k3bVar = new k3b(str3, strR0.length() > 0 ? strR0 : null);
                } else if (bz1Var != bz1Var2) {
                    k3bVar = new k3b(ql2.R0(ze0.M0(new String[]{str3, str2}), " · ", null, null, null, 62), null);
                } else {
                    k3bVar = new k3b(str3, null);
                }
                String str4 = (String) k3bVar.q;
                String str5 = (String) k3bVar.t;
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                pr9 pr9Var = pr9.q;
                sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                u03.d.getClass();
                uu5Var.m0();
                boolean z3 = uu5Var.T;
                za7 za7Var = ci7.l0;
                if (z3) {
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
                f3 = f2;
                leg.I(str4, null, t5hVarO, null, 0, false, 0, 0, null, uu5Var, 0, 1018);
                sr9 sr9VarH0 = leg.H0(pr9Var, 0.0f, 12.0f, 1);
                sr9VarH0.getClass();
                sr9 sr9VarJ = qt.J(sr9VarH0, new e9h(f3, str));
                xhd xhdVarA = uhd.a(new ee0(9.0f, true, new ds()), xe8.D, uu5Var, 6);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ);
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
                yk6 yk6Var = ym.a;
                d17Var2 = d17Var;
                leg.I(str, new rbk(yk6Var), m(new t5h(d17Var2.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), str, f3, -0.03d), null, 0, false, 0, 0, null, uu5Var, 0, 1016);
                lkeVar2 = lkeVar;
                String str6 = lkeVar2.n;
                if (str6 == null) {
                    uu5Var.i0(2101099957);
                    z = false;
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(2101099958);
                    leg.I(str6, new rbk(yk6Var), fke.o(new t5h(d17Var2.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 60.0f, 72.0f, po5.A), null, 0, false, 0, 0, null, uu5Var, 0, 1016);
                    z = false;
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                if (str5 == null) {
                    uu5Var.i0(-1919884477);
                } else {
                    uu5Var.i0(-1919884476);
                    leg.I(str5, null, t5hVarO, null, 0, false, 0, 0, null, uu5Var, 0, 1018);
                    z = false;
                }
                uu5Var.r(z);
                uu5Var.r(true);
            }
            f0dVarW.d = ut5Var;
        }
        lkeVar2 = lkeVar;
        d17Var2 = d17Var;
        f3 = f2;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 0;
            final float f4 = f3;
            final lke lkeVar3 = lkeVar2;
            final d17 d17Var3 = d17Var2;
            ut5Var = new ut5() { // from class: c9h
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    int i3 = i;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i3 | 1);
                            g9h.d(lkeVar3, d17Var3, f4, uubVar, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i3 | 1);
                            g9h.d(lkeVar3, d17Var3, f4, uubVar, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void e(vub vubVar, jq jqVar, boolean z, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        jq jqVar2;
        boolean z2;
        uu5Var.k0(617204059);
        byte b2 = 4;
        int i3 = (uu5Var.g(vubVar) ? 4 : 2) | i;
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.e(jqVar == null ? -1 : jqVar.ordinal()) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= uu5Var.h(z) ? 256 : 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            if (i4 != 0) {
                jqVar = jq.v;
            }
            jqVar2 = jqVar;
            boolean z3 = i5 != 0 ? true : z;
            int i6 = i3;
            ir5 ir5Var = new ir5(vubVar.a, vubVar.b, vubVar.c);
            int iG = bn1.G(a);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new j4h((byte) 12);
                uu5Var.t0(objT);
            }
            tz1.a(ir5Var, iG, jqVar2, 3, z3, (gt5) objT, null, ul8.N(-1488602455, new me1(cz2Var, b2), uu5Var), uu5Var, 14355456 | ((i6 << 3) & 896) | ((i6 << 6) & 57344));
            z2 = z3;
        } else {
            uu5Var.b0();
            jqVar2 = jqVar;
            z2 = z;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new upa(vubVar, jqVar2, z2, cz2Var, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:340:0x05d2  */
    /* JADX WARN: Code duplicated, block: B:343:0x05df  */
    /* JADX WARN: Code duplicated, block: B:492:0x05e7 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void f(mke mkeVar, float f2, uu5 uu5Var, int i) {
        Integer num;
        jlc jlcVar;
        p4 ilcVar;
        p4 ilcVar2;
        Object next;
        int i2;
        int i3;
        byte b2;
        wpc[] wpcVarArr;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean z;
        int i10;
        int[] iArr;
        int[] iArr2;
        Integer numValueOf;
        boolean z2;
        mke mkeVar2 = mkeVar;
        float f3 = f2;
        mkeVar2.getClass();
        String str = mkeVar2.b;
        uu5Var.k0(-1794059779);
        int i11 = (uu5Var.g(mkeVar2) ? 4 : 2) | i;
        int i12 = 0;
        int i13 = 1;
        if (uu5Var.Y(i11 & 1, (i11 & 19) != 18)) {
            boolean zG = uu5Var.g(str);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                Pattern patternCompile = Pattern.compile("^[0-9A-Z $%*+\\-./:]+$");
                patternCompile.getClass();
                boolean zMatches = patternCompile.matcher(str).matches();
                jlc jlcVar2 = jlc.v;
                num = null;
                jlc jlcVar3 = jlc.u;
                jlc jlcVar4 = jlc.t;
                if (zMatches) {
                    Pattern patternCompile2 = Pattern.compile("^\\d+$");
                    patternCompile2.getClass();
                    jlcVar = patternCompile2.matcher(str).matches() ? jlcVar4 : jlcVar3;
                } else {
                    jlcVar = jlcVar2;
                }
                int iOrdinal = jlcVar.ordinal();
                if (iOrdinal == 0) {
                    ilcVar = new ilc(jlcVar4, str, (byte) 1);
                } else if (iOrdinal == 1) {
                    ilcVar = new ilc(jlcVar3, str, (byte) 0);
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return;
                    }
                    ilcVar = new hlc(str);
                }
                jlc jlcVar5 = (jlc) ilcVar.b;
                Pattern patternCompile3 = Pattern.compile("^[0-9A-Z $%*+\\-./:]+$");
                patternCompile3.getClass();
                if (patternCompile3.matcher(str).matches()) {
                    Pattern patternCompile4 = Pattern.compile("^\\d+$");
                    patternCompile4.getClass();
                    jlcVar2 = patternCompile4.matcher(str).matches() ? jlcVar4 : jlcVar3;
                }
                int iOrdinal2 = jlcVar2.ordinal();
                if (iOrdinal2 == 0) {
                    ilcVar2 = new ilc(jlcVar4, str, (byte) 1);
                } else if (iOrdinal2 == 1) {
                    ilcVar2 = new ilc(jlcVar3, str, (byte) 0);
                } else {
                    if (iOrdinal2 != 2) {
                        qp3.c();
                        return;
                    }
                    ilcVar2 = new hlc(str);
                }
                int iN = ilcVar2.n();
                Iterator it = new u47(1, 25, 1).iterator();
                do {
                    t47 t47Var = (t47) it;
                    if (!t47Var.u) {
                        next = null;
                        break;
                    }
                    next = t47Var.next();
                } while (iN > wpa.G0[((Number) next).intValue() - 1][1][jlcVar2.ordinal()]);
                Integer num2 = (Integer) next;
                int iIntValue = num2 != null ? num2.intValue() : 40;
                int i14 = iIntValue << 2;
                int i15 = i14 + 17;
                Boolean[][] boolArr = new Boolean[i15][];
                int i16 = 0;
                int i17 = 8;
                while (i16 < i15) {
                    Boolean[] boolArr2 = new Boolean[i15];
                    int i18 = i13;
                    for (int i19 = 0; i19 < i15; i19++) {
                        boolArr2[i19] = null;
                    }
                    boolArr[i16] = boolArr2;
                    i16++;
                    i13 = i18;
                }
                int i20 = i13;
                int i21 = 6;
                aab.q0(0, 0, boolArr);
                int i22 = i14 + 10;
                aab.q0(i22, 0, boolArr);
                aab.q0(0, i22, boolArr);
                int i23 = iIntValue - 1;
                int[] iArr3 = wpa.F0[i23];
                int length = iArr3.length;
                while (i12 < length) {
                    int length2 = iArr3.length;
                    int i24 = i14;
                    int i25 = 0;
                    while (i25 < length2) {
                        int i26 = iArr3[i12];
                        int i27 = iArr3[i25];
                        if (boolArr[i26][i27] == null) {
                            int i28 = -2;
                            while (true) {
                                iArr2 = iArr3;
                                if (i28 >= 3) {
                                    break;
                                }
                                int i29 = -2;
                                for (int i30 = 3; i29 < i30; i30 = 3) {
                                    Boolean[][] boolArr3 = boolArr;
                                    boolArr[i26 + i28][i27 + i29] = Boolean.valueOf((i28 == -2 || i28 == 2 || i29 == -2 || i29 == 2 || (i28 == 0 && i29 == 0)) ? i20 : 0);
                                    i29++;
                                    boolArr = boolArr3;
                                }
                                i28++;
                                iArr3 = iArr2;
                            }
                        } else {
                            iArr2 = iArr3;
                        }
                        i25++;
                        boolArr = boolArr;
                        length2 = length2;
                        iArr3 = iArr2;
                    }
                    i12++;
                    i14 = i24;
                }
                int i31 = i14;
                Boolean[][] boolArr4 = boolArr;
                int i32 = i31 + 9;
                for (int i33 = 8; i33 < i32; i33++) {
                    Boolean[] boolArr5 = boolArr4[i33];
                    if (boolArr5[6] == null) {
                        boolArr5[6] = Boolean.valueOf(i33 % 2 == 0 ? i20 : 0);
                    }
                }
                for (int i34 = 8; i34 < i32; i34++) {
                    Boolean[] boolArr6 = boolArr4[6];
                    if (boolArr6[i34] == null) {
                        boolArr6[i34] = Boolean.valueOf(i34 % 2 == 0 ? i20 : 0);
                    }
                }
                int i35 = 0;
                while (true) {
                    int i36 = 0;
                    for (int i37 = i35; i37 != 0; i37 >>>= 1) {
                        i36++;
                    }
                    int i38 = 0;
                    for (int i39 = 1335; i39 != 0; i39 >>>= 1) {
                        i38++;
                    }
                    if (i36 - i38 < 0) {
                        break;
                    }
                    int i40 = 0;
                    for (int i41 = i35; i41 != 0; i41 >>>= 1) {
                        i40++;
                    }
                    int i42 = 0;
                    for (int i43 = 1335; i43 != 0; i43 >>>= 1) {
                        i42++;
                    }
                    i35 ^= 1335 << (i40 - i42);
                }
                int i44 = i35 ^ 21522;
                int i45 = 0;
                while (true) {
                    if (i45 >= 15) {
                        break;
                    }
                    boolean z3 = ((i44 >> i45) & 1) == i20;
                    if (i45 < i21) {
                        boolArr4[i45][i17] = Boolean.valueOf(z3);
                    } else {
                        int i46 = i17;
                        if (i45 < i46) {
                            boolArr4[i45 + 1][i46] = Boolean.valueOf(z3);
                        } else {
                            boolArr4[i31 + 2 + i45][i46] = Boolean.valueOf(z3);
                        }
                    }
                    i45++;
                    i17 = 8;
                    i21 = 6;
                    i20 = 1;
                }
                int i47 = 0;
                for (i2 = 15; i47 < i2; i2 = 15) {
                    boolean z4 = ((i44 >> i47) & 1) == 1;
                    if (i47 < 8) {
                        boolArr4[8][(i15 - i47) - 1] = Boolean.valueOf(z4);
                    } else if (i47 < 9) {
                        boolArr4[8][15 - i47] = Boolean.valueOf(z4);
                    } else {
                        boolArr4[8][14 - i47] = Boolean.valueOf(z4);
                    }
                    i47++;
                }
                boolArr4[i32][8] = Boolean.TRUE;
                if (iIntValue >= 7) {
                    int i48 = iIntValue << 12;
                    int i49 = i48;
                    while (true) {
                        int i50 = 0;
                        for (int i51 = i49; i51 != 0; i51 >>>= 1) {
                            i50++;
                        }
                        int i52 = 0;
                        for (int i53 = 7973; i53 != 0; i53 >>>= 1) {
                            i52++;
                        }
                        if (i50 - i52 < 0) {
                            break;
                        }
                        int i54 = 0;
                        for (int i55 = i49; i55 != 0; i55 >>>= 1) {
                            i54++;
                        }
                        int i56 = 0;
                        for (int i57 = 7973; i57 != 0; i57 >>>= 1) {
                            i56++;
                        }
                        i49 ^= 7973 << (i54 - i56);
                    }
                    int i58 = i48 | i49;
                    for (int i59 = 0; i59 < 18; i59++) {
                        boolArr4[i59 / 3][((i59 % 3) + i15) - 11] = Boolean.valueOf(((i58 >> i59) & 1) == 1);
                    }
                    i3 = 11;
                    for (int i60 = 0; i60 < 18; i60++) {
                        boolArr4[((i60 % 3) + i15) - 11][i60 / 3] = Boolean.valueOf(((i58 >> i60) & 1) == 1);
                    }
                } else {
                    i3 = 11;
                }
                int[] iArr4 = wpc.v[1 + (i23 << 2)];
                if (iArr4.length == 3) {
                    b2 = 0;
                    wpc wpcVar = new wpc(iArr4[1], iArr4[2], (byte) 0);
                    int i61 = iArr4[0];
                    wpcVarArr = new wpc[i61];
                    for (int i62 = 0; i62 < i61; i62++) {
                        wpcVarArr[i62] = wpcVar;
                    }
                } else {
                    b2 = 0;
                    int i63 = iArr4[0] + iArr4[3];
                    wpc wpcVar2 = new wpc(iArr4[1], iArr4[2], (byte) 0);
                    wpc wpcVar3 = new wpc(iArr4[4], iArr4[5], (byte) 0);
                    wpc[] wpcVarArr2 = new wpc[i63];
                    int i64 = 0;
                    while (i64 < i63) {
                        byte b3 = b2;
                        wpcVarArr2[i64] = i64 < iArr4[b3] ? wpcVar2 : wpcVar3;
                        i64++;
                        b2 = b3;
                    }
                    wpcVarArr = wpcVarArr2;
                }
                byte b4 = b2;
                ni1 ni1Var = new ni1(b4);
                ni1Var.b = new int[32];
                ni1Var.c = b4;
                ni1Var.c(jlcVar5.q, 4);
                int iN2 = ilcVar.n();
                if (1 <= iIntValue) {
                    if (iIntValue < 10) {
                        int iOrdinal3 = jlcVar5.ordinal();
                        if (iOrdinal3 == 0) {
                            i4 = 10;
                        } else if (iOrdinal3 == 1) {
                            i4 = 9;
                        } else {
                            if (iOrdinal3 != 2) {
                                qp3.c();
                                return;
                            }
                            i4 = 8;
                        }
                    } else if (iIntValue < 27) {
                        int iOrdinal4 = jlcVar5.ordinal();
                        if (iOrdinal4 == 0) {
                            i4 = 12;
                        } else if (iOrdinal4 != 1) {
                            if (iOrdinal4 != 2) {
                                qp3.c();
                                return;
                            }
                            i4 = 16;
                        } else {
                            i4 = i3;
                        }
                    } else if (iIntValue < 41) {
                        int iOrdinal5 = jlcVar5.ordinal();
                        if (iOrdinal5 == 0) {
                            i4 = 14;
                        } else if (iOrdinal5 != 1) {
                            if (iOrdinal5 != 2) {
                                qp3.c();
                                return;
                            }
                            i4 = 16;
                        } else {
                            i4 = 13;
                        }
                    }
                    ni1Var.c(iN2, i4);
                    ilcVar.u(ni1Var);
                    int i65 = 0;
                    for (wpc wpcVar4 : wpcVarArr) {
                        i65 += wpcVar4.u;
                    }
                    int i66 = i65 << 3;
                    int i67 = ni1Var.c;
                    if (i67 > i66) {
                        ds.i(cg5.j(i67, i66, "Code length overflow (", " > ", ")"));
                        return;
                    }
                    if (i67 + 4 <= i66) {
                        ni1Var.c(0, 4);
                    }
                    while (true) {
                        i5 = 8;
                        if (ni1Var.c % 8 == 0) {
                            break;
                        } else {
                            ni1Var.d(false);
                        }
                    }
                    while (ni1Var.c < i66) {
                        ni1Var.c(236, i5);
                        if (ni1Var.c >= i66) {
                            break;
                        }
                        ni1Var.c(17, 8);
                        mkeVar2 = mkeVar;
                        f3 = f2;
                        i5 = 8;
                    }
                    int length3 = wpcVarArr.length;
                    int[][] iArr5 = new int[length3][];
                    int i68 = 0;
                    while (true) {
                        i6 = 0;
                        if (i68 >= length3) {
                            break;
                        }
                        iArr5[i68] = new int[0];
                        i68++;
                    }
                    int length4 = wpcVarArr.length;
                    int[][] iArr6 = new int[length4][];
                    int i69 = 0;
                    while (i69 < length4) {
                        iArr6[i69] = new int[i6];
                        i69++;
                        i6 = 0;
                    }
                    int length5 = wpcVarArr.length;
                    int i70 = 0;
                    int i71 = 0;
                    int i72 = 0;
                    int i73 = 0;
                    int i74 = 0;
                    int i75 = 0;
                    while (i70 < length5) {
                        wpc wpcVar5 = wpcVarArr[i70];
                        int i76 = i74 + 1;
                        int i77 = length5;
                        int i78 = wpcVar5.u;
                        int i79 = wpcVar5.t;
                        int i80 = i79 - i78;
                        int i81 = i72 + i79;
                        if (i73 < i78) {
                            i73 = i78;
                        }
                        if (i71 < i80) {
                            i71 = i80;
                        }
                        int[][] iArr7 = iArr6;
                        int[] iArr8 = new int[i78];
                        int i82 = 0;
                        while (true) {
                            i10 = i78;
                            if (i82 >= i78) {
                                break;
                            }
                            iArr8[i82] = ni1Var.b[i82 + i75] & 255;
                            i82++;
                            i78 = i10;
                        }
                        iArr5[i74] = iArr8;
                        i75 += i10;
                        int i83 = 1;
                        int i84 = i70;
                        vmb vmbVar = new vmb(new int[]{1}, 0);
                        int i85 = 0;
                        while (true) {
                            iArr = (int[]) vmbVar.t;
                            if (i85 >= i80) {
                                break;
                            }
                            int i86 = i80;
                            int[] iArr9 = {i83, klc.a(i85)};
                            int i87 = i85;
                            int i88 = 0;
                            while (true) {
                                if (i88 >= 2) {
                                    i88 = -1;
                                    break;
                                } else if (iArr9[i88] != 0) {
                                    break;
                                } else {
                                    i88++;
                                }
                            }
                            if (i88 < 0) {
                                i88 = 0;
                            }
                            int i89 = 2 - i88;
                            int i90 = i71;
                            int[] iArr10 = new int[i89];
                            int i91 = i81;
                            int i92 = i73;
                            int i93 = 0;
                            ze0.y0(0, i88, 2, iArr9, iArr10);
                            int length6 = (iArr.length + i89) - 1;
                            int[] iArr11 = new int[length6];
                            int i94 = 0;
                            while (i94 < length6) {
                                iArr11[i94] = i93;
                                i94++;
                                i93 = 0;
                            }
                            int length7 = iArr.length;
                            for (int i95 = 0; i95 < length7; i95++) {
                                for (int i96 = 0; i96 < i89; i96++) {
                                    int i97 = i95 + i96;
                                    int i98 = iArr11[i97];
                                    int[] iArr12 = klc.a;
                                    int i99 = iArr[i95];
                                    int[] iArr13 = klc.b;
                                    iArr11[i97] = i98 ^ klc.a(iArr13[i99] + iArr13[iArr10[i96]]);
                                }
                            }
                            vmbVar = new vmb(iArr11, 0);
                            i85 = i87 + 1;
                            i80 = i86;
                            i71 = i90;
                            i81 = i91;
                            i73 = i92;
                            i83 = 1;
                        }
                        int i100 = i71;
                        int i101 = i81;
                        int i102 = i73;
                        vmb vmbVarO = new vmb(iArr5[i74], iArr.length - 1).o(vmbVar);
                        int length8 = iArr.length - 1;
                        int[] iArr14 = new int[length8];
                        for (int i103 = 0; i103 < length8; i103++) {
                            int[] iArr15 = (int[]) vmbVarO.t;
                            int length9 = (iArr15.length + i103) - length8;
                            iArr14[i103] = length9 >= 0 ? iArr15[length9] : 0;
                        }
                        iArr7[i74] = iArr14;
                        i70 = i84 + 1;
                        i74 = i76;
                        length5 = i77;
                        iArr6 = iArr7;
                        i71 = i100;
                        i72 = i101;
                        i73 = i102;
                    }
                    int[][] iArr16 = iArr6;
                    int[] iArr17 = new int[i72];
                    int i104 = 0;
                    for (int i105 = 0; i105 < i73; i105++) {
                        int length10 = wpcVarArr.length;
                        int i106 = 0;
                        while (i106 < length10) {
                            int[] iArr18 = iArr5[i106];
                            int[] iArr19 = iArr17;
                            if (i105 < iArr18.length) {
                                iArr19[i104] = iArr18[i105];
                                i104++;
                            }
                            i106++;
                            iArr17 = iArr19;
                        }
                    }
                    int[] iArr20 = iArr17;
                    for (int i107 = 0; i107 < i71; i107++) {
                        int length11 = wpcVarArr.length;
                        for (int i108 = 0; i108 < length11; i108++) {
                            int[] iArr21 = iArr16[i108];
                            if (i107 < iArr21.length) {
                                iArr20[i104] = iArr21[i107];
                                i104++;
                            }
                        }
                    }
                    int i109 = i31 + 16;
                    int i110 = i109;
                    int i111 = 0;
                    int i112 = -1;
                    int i113 = 7;
                    while (i109 > 0) {
                        if (i109 == 6) {
                            i109--;
                        }
                        while (true) {
                            int i114 = 0;
                            int i115 = 2;
                            while (i114 < i115) {
                                Boolean[] boolArr7 = boolArr4[i110];
                                int i116 = i109 - i114;
                                if (boolArr7[i116] == null) {
                                    if (i111 < i72) {
                                        i8 = i110;
                                        z = ((iArr20[i111] >>> i113) & 1) == 1;
                                        i9 = 2;
                                        if ((i8 + i116) % 2 == 0) {
                                            z = !z;
                                        }
                                        boolArr7[i116] = Boolean.valueOf(z);
                                        i113--;
                                        if (i113 == -1) {
                                            i111++;
                                            i113 = 7;
                                        }
                                    } else {
                                        i8 = i110;
                                    }
                                    i9 = 2;
                                    if ((i8 + i116) % 2 == 0) {
                                        z = !z;
                                    }
                                    boolArr7[i116] = Boolean.valueOf(z);
                                    i113--;
                                    if (i113 == -1) {
                                        i111++;
                                        i113 = 7;
                                    }
                                } else {
                                    i8 = i110;
                                    i9 = 2;
                                }
                                i114++;
                                i110 = i8;
                                i115 = i9;
                            }
                            i7 = i110 + i112;
                            if (i7 < 0 || i7 >= i15) {
                                break;
                            } else {
                                i110 = i7;
                            }
                        }
                        int i117 = i7 - i112;
                        i112 = -i112;
                        i109 -= 2;
                        i110 = i117;
                    }
                    int i118 = i15 * i15;
                    boolean[] zArr = new boolean[i118];
                    for (int i119 = 0; i119 < i15; i119++) {
                        for (int i120 = 0; i120 < i15; i120++) {
                            boolean zI = e77.i(boolArr4[i119][i120], Boolean.TRUE);
                            if (i120 < 0 || i120 >= i15 || i119 < 0 || i119 >= i15) {
                                StringBuilder sbS = cg5.s(i120, i119, "Coordinates (", ", ", ") out of bounds for matrix size ");
                                sbS.append(i15);
                                sbS.append("x");
                                sbS.append(i15);
                                throw new IllegalArgumentException(sbS.toString().toString());
                            }
                            zArr[(i119 * i15) + i120] = zI;
                        }
                    }
                    ArrayList arrayList = new ArrayList(i118);
                    for (int i121 = 0; i121 < i118; i121++) {
                        int i122 = i121 % i15;
                        int i123 = i121 / i15;
                        if (i122 < 0 || i122 >= i15 || i123 < 0 || i123 >= i15) {
                            StringBuilder sbS2 = cg5.s(i122, i123, "Coordinates (", ", ", ") out of bounds for matrix size ");
                            sbS2.append(i15);
                            sbS2.append("x");
                            sbS2.append(i15);
                            throw new IllegalArgumentException(sbS2.toString().toString());
                        }
                        arrayList.add(Boolean.valueOf(zArr[(i123 * i15) + i122]));
                    }
                    objT = new mlc(i15, arrayList);
                    uu5Var.t0(objT);
                }
                ds.i(bjb.C(iIntValue, "'type' must be greater than 0 and cannot be greater than 40: "));
                return;
            }
            num = null;
            mlc mlcVar = (mlc) objT;
            float f4 = (f3 / (mlcVar.a + 8)) + 0.0f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.p(pr9Var, f3), -4294967296L, new ma3(18.0f));
            rg1 rg1Var = xe8.y;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
            u03.d.getClass();
            uu5Var.m0();
            boolean z5 = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z5) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf2);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            boolean zI2 = uu5Var.i(mlcVar);
            Object objT2 = uu5Var.T();
            if (zI2 || objT2 == obj) {
                objT2 = new tof((Object) mlcVar, (byte) 22);
                uu5Var.t0(objT2);
            }
            bn1.a(sr9VarD, (gt5) objT2, uu5Var, 6);
            switch (mkeVar2.c) {
                case "SIMKL":
                    numValueOf = Integer.valueOf(R.drawable.ic_simkl_brand_square);
                    break;
                case "TRAKT":
                    numValueOf = Integer.valueOf(R.drawable.ic_trakt_icon_red);
                    break;
                case "MDBLIST":
                    numValueOf = Integer.valueOf(R.drawable.ic_mdblist_brand_square);
                    break;
                case "WETRAKR":
                    numValueOf = Integer.valueOf(R.drawable.ic_wetrakr_brand_square);
                    break;
                default:
                    numValueOf = num;
                    break;
            }
            if (numValueOf == null) {
                uu5Var.i0(722013422);
                uu5Var.r(false);
                z2 = true;
            } else {
                uu5Var.i0(722013423);
                int iIntValue2 = numValueOf.intValue();
                float f5 = (7.0f * f4) + 0.0f;
                float f6 = (f4 * 5.0f) + 0.0f;
                sr9 sr9VarW2 = v76.w(ttf.p(pr9Var, f5), -4294967296L, new ma3((f5 * 0.22f) + 0.0f));
                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarW2);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC2);
                tl8.P(e00Var2, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF1);
                dq4.d(ck7.O(iIntValue2, 0, uu5Var), null, dtk.g(ttf.p(pr9Var, f6), new ma3((f6 * 0.22f) + 0.0f)), null, null, 0.0f, null, uu5Var, 56, 120);
                z2 = true;
                uu5Var.r(true);
                uu5Var.r(false);
            }
            uu5Var.r(z2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new im(mkeVar, f2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(lke lkeVar, uu5 uu5Var, int i) {
        int i2;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        qg1 qg1Var = xe8.D;
        pg1 pg1Var = xe8.G;
        lkeVar.getClass();
        uu5Var.k0(-649561737);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(lkeVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            mx6 mx6Var = lkeVar.s;
            ee0 ee0Var = new ee0(h, true, new ds());
            int iB = ((k0) mx6Var).b();
            if (iB != 1) {
                pr9 pr9Var = pr9.q;
                za7 za7Var = ci7.l0;
                if (iB == 2) {
                    uu5Var.i0(-1458565055);
                    xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var, 6);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, xhdVarA);
                    tl8.P(e00Var3, uu5Var, scbVarM);
                    tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF0);
                    uu5Var.i0(-1584007653);
                    Iterator it = mx6Var.iterator();
                    while (it.hasNext()) {
                        f((mke) it.next(), d, uu5Var, 48);
                    }
                    lra.x(uu5Var, false, true, false);
                } else if (iB != 3) {
                    uu5Var.i0(-1458554371);
                    bo2 bo2VarA = zn2.a(ee0Var, pg1Var, uu5Var, 6);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    ee0 ee0Var2 = ee0Var;
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, bo2VarA);
                    tl8.P(e00Var3, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF1);
                    uu5Var.i0(462888169);
                    ArrayList arrayListD0 = ql2.D0(mx6Var, 2);
                    int size = arrayListD0.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayListD0.get(i3);
                        int i4 = i3 + 1;
                        List list = (List) obj;
                        ArrayList arrayList = arrayListD0;
                        ee0 ee0Var3 = ee0Var2;
                        xhd xhdVarA2 = uhd.a(ee0Var3, qg1Var, uu5Var, 6);
                        int i5 = size;
                        int iHashCode3 = Long.hashCode(uu5Var.U);
                        scb scbVarM3 = uu5Var.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(e00Var4, uu5Var, xhdVarA2);
                        tl8.P(e00Var3, uu5Var, scbVarM3);
                        tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
                        Iterator itP = b3.p(uu5Var, sr9VarF2, e00Var, 543150662, list);
                        while (itP.hasNext()) {
                            f((mke) itP.next(), g, uu5Var, 48);
                        }
                        uu5Var.r(false);
                        uu5Var.r(true);
                        arrayListD0 = arrayList;
                        i3 = i4;
                        size = i5;
                        ee0Var2 = ee0Var3;
                    }
                    lra.x(uu5Var, false, true, false);
                } else {
                    uu5Var.i0(-1458562087);
                    xhd xhdVarA3 = uhd.a(ee0Var, xe8.E, uu5Var, 54);
                    int iHashCode4 = Long.hashCode(uu5Var.U);
                    scb scbVarM4 = uu5Var.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, xhdVarA3);
                    tl8.P(e00Var3, uu5Var, scbVarM4);
                    tb2.x(iHashCode4, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF3);
                    f((mke) mx6Var.get(0), e, uu5Var, 48);
                    bo2 bo2VarA2 = zn2.a(ee0Var, pg1Var, uu5Var, 6);
                    int iHashCode5 = Long.hashCode(uu5Var.U);
                    scb scbVarM5 = uu5Var.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var, pr9Var);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, bo2VarA2);
                    tl8.P(e00Var3, uu5Var, scbVarM5);
                    tb2.x(iHashCode5, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF4);
                    uu5Var.i0(-202344079);
                    Iterator it2 = ql2.G0(mx6Var, 1).iterator();
                    while (it2.hasNext()) {
                        f((mke) it2.next(), f, uu5Var, 48);
                    }
                    uu5Var.r(false);
                    uu5Var.r(true);
                    uu5Var.r(true);
                    uu5Var.r(false);
                }
            } else {
                uu5Var.i0(-1458566352);
                f((mke) mx6Var.get(0), c, uu5Var, 48);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xk((Object) lkeVar, i, (byte) 8);
        }
    }

    public static final void h(lke lkeVar, d17 d17Var, int i, uub uubVar, uu5 uu5Var, int i2) {
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        pg1 pg1Var = xe8.G;
        uu5Var.k0(-1129226210);
        int i3 = (i2 & 6) == 0 ? (uu5Var.g(lkeVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(d17Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.e(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.g(uubVar) ? 2048 : 1024;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            bo2 bo2VarA = zn2.a(new ee0(24.0f, true, new ds()), pg1Var, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9Var);
            u03.d.getClass();
            uu5Var.m0();
            int i4 = i3;
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            uu5Var.i0(-1926900395);
            ArrayList arrayListD0 = ql2.D0(lkeVar.p, i);
            int size = arrayListD0.size();
            int i5 = 0;
            while (i5 < size) {
                int i6 = i5 + 1;
                List list = (List) arrayListD0.get(i5);
                sr9 sr9VarW = lyb.w(pr9Var, y67.t);
                ArrayList arrayList = arrayListD0;
                int i7 = size;
                xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), xe8.D, uu5Var, 6);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarW);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                Iterator itP = b3.p(uu5Var, sr9VarF1, e00Var, 22513438, list);
                while (itP.hasNext()) {
                    pke pkeVar = (pke) itP.next();
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    Iterator it = itP;
                    sr9 sr9VarG0 = leg.G0(p(ttf.c(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), lkeVar.b, new ma3(36.0f)), 28.0f, 24.0f);
                    bo2 bo2VarA2 = zn2.a(jn4.c, pg1Var, uu5Var, 0);
                    pr9 pr9Var2 = pr9Var;
                    int iHashCode3 = Long.hashCode(uu5Var.U);
                    scb scbVarM3 = uu5Var.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarG0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, bo2VarA2);
                    tl8.P(e00Var3, uu5Var, scbVarM3);
                    tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF2);
                    a(pkeVar, d17Var, 32.0f, uubVar.d ? 1 : 2, uu5Var, (i4 & 112) | 384, 0);
                    uu5Var.r(true);
                    list = list;
                    pr9Var = pr9Var2;
                    itP = it;
                    za7Var = za7Var;
                }
                za7 za7Var2 = za7Var;
                pr9 pr9Var3 = pr9Var;
                uu5Var.r(false);
                uu5Var.i0(22526886);
                int size2 = i - list.size();
                for (int i8 = 0; i8 < size2; i8++) {
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    tn1.a(0, uu5Var, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                }
                uu5Var.r(false);
                uu5Var.r(true);
                pr9Var = pr9Var3;
                za7Var = za7Var2;
                i5 = i6;
                arrayListD0 = arrayList;
                size = i7;
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new st0(lkeVar, d17Var, i, uubVar, i2);
        }
    }

    public static final void i(lke lkeVar, fz1 fz1Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        nz1 nz1Var = lkeVar.b;
        uu5Var2.k0(92130288);
        int i2 = (uu5Var2.g(lkeVar) ? 4 : 2) | i | (uu5Var2.g(fz1Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            d17 d17VarW = dq4.w(nz1Var);
            vub vubVarP = fke.p(lkeVar, fz1Var);
            boolean z = !lkeVar.s.isEmpty();
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), n(nz1Var), qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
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
            fke.f(lkeVar, fz1Var, vubVarP, 0L, uu5Var2, i2 & 126, 8);
            e(vubVarP, null, false, ul8.N(-1505152639, new sg1(lkeVar, fz1Var, d17VarW, z, (byte) 1), uu5Var2), uu5Var, 3072, 6);
            uu5Var2 = uu5Var;
            fke.d(lkeVar, vubVarP.c, d17VarW.b, null, uu5Var2, i2 & 14, 8);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tg1(lkeVar, fz1Var, i, (byte) 3);
        }
    }

    public static final void j(lke lkeVar, d17 d17Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(368928342);
        int i2 = i | (uu5Var2.g(lkeVar) ? 4 : 2) | (uu5Var2.g(d17Var) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            Set set = fke.a;
            kn5 kn5Var = cki.a;
            gke gkeVar = (gke) ql2.K0(lkeVar.r);
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            leg.I(lkeVar.q, null, fke.o(new t5h(d17Var.b, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.y), null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
            uu5Var2 = uu5Var;
            leg.I(cg5.m(gkeVar.a, " · ", gkeVar.c), null, fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, 0L, 0L, 0, 0, 0L, null, null, 0, 16777182), 36.0f, 45.0f, po5.z), null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d9h(lkeVar, d17Var, i, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0095  */
    /* JADX WARN: Code duplicated, block: B:55:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c7 A[PHI: r3 r4 r7
      0x00c7: PHI (r3v17 int) = (r3v12 int), (r3v10 int), (r3v19 int) binds: [B:76:0x00d8, B:68:0x00c3, B:69:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r4v12 java.lang.String) = (r4v6 java.lang.String), (r4v4 java.lang.String), (r4v4 java.lang.String) binds: [B:76:0x00d8, B:68:0x00c3, B:69:0x00c5] A[DONT_GENERATE, DONT_INLINE]
      0x00c7: PHI (r7v7 boolean) = (r7v4 boolean), (r7v2 boolean), (r7v2 boolean) binds: [B:76:0x00d8, B:68:0x00c3, B:69:0x00c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:77:0x00da  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:82:0x010a  */
    /* JADX WARN: Code duplicated, block: B:84:0x0133  */
    /* JADX WARN: Code duplicated, block: B:87:0x013e  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void k(lke lkeVar, fz1 fz1Var, d17 d17Var, String str, boolean z, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        String str2;
        boolean z2;
        int i4;
        cz2 cz2Var2;
        int i5;
        boolean z3;
        boolean z4;
        cz2 cz2Var3;
        f0d f0dVarW;
        int i6;
        String str3;
        boolean z5;
        cz2 cz2Var4;
        String strU1;
        lkeVar.getClass();
        fz1Var.getClass();
        d17Var.getClass();
        uu5Var.k0(632347738);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(lkeVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(fz1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.g(d17Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                str2 = str;
                int i7 = uu5Var.g(str2) ? 2048 : 1024;
                i3 |= i7;
            } else {
                str2 = str;
            }
            i3 |= i7;
        } else {
            str2 = str;
        }
        int i8 = i2 & 16;
        if (i8 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i3 |= uu5Var.h(z2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    cz2Var2 = cz2Var;
                    if (uu5Var.i(cz2Var2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                if ((74899 & i3) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i3 & 1, z3)) {
                    uu5Var.d0();
                    if ((i & 1) != 0 || uu5Var.D()) {
                        if ((i2 & 8) != 0) {
                            str2 = lkeVar.k;
                            i3 &= -7169;
                        }
                        if (i8 != 0) {
                            z2 = false;
                        }
                        if (i4 != 0) {
                            String str4 = str2;
                            i6 = i3;
                            str3 = str4;
                            z5 = z2;
                            cz2Var4 = null;
                        }
                        uu5Var.s();
                        String str5 = lkeVar.g;
                        int i9 = i6;
                        String str6 = lkeVar.h;
                        rt6 rt6Var = fz1Var.d;
                        boolean z6 = z5;
                        long j = lkeVar.C << 32;
                        jt6 jt6Var = ht6.a;
                        boolean z7 = lkeVar.E;
                        if (str3 != null) {
                            strU1 = xcg.u1(str3, " · ");
                            if (strU1.length() <= 0) {
                                strU1 = null;
                            }
                        } else {
                            strU1 = null;
                        }
                        int i10 = i9 << 9;
                        ht6.b(str5, str6, rt6Var, j, d17Var, jt6Var, z6, cz2Var4, z7, strU1, uu5Var, ((i9 << 6) & 57344) | (i10 & 29360128) | (i10 & 234881024), 64);
                        z4 = z6;
                        cz2Var3 = cz2Var4;
                        str2 = str3;
                    } else {
                        uu5Var.b0();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                    }
                    String str7 = str2;
                    i6 = i3;
                    str3 = str7;
                    cz2Var4 = cz2Var2;
                    z5 = z2;
                    uu5Var.s();
                    String str8 = lkeVar.g;
                    int i11 = i6;
                    String str9 = lkeVar.h;
                    rt6 rt6Var2 = fz1Var.d;
                    boolean z8 = z5;
                    long j2 = lkeVar.C << 32;
                    jt6 jt6Var2 = ht6.a;
                    boolean z9 = lkeVar.E;
                    if (str3 != null) {
                        strU1 = xcg.u1(str3, " · ");
                        if (strU1.length() <= 0) {
                            strU1 = null;
                        }
                    } else {
                        strU1 = null;
                    }
                    int i12 = i11 << 9;
                    ht6.b(str8, str9, rt6Var2, j2, d17Var, jt6Var2, z8, cz2Var4, z9, strU1, uu5Var, ((i11 << 6) & 57344) | (i12 & 29360128) | (i12 & 234881024), 64);
                    z4 = z8;
                    cz2Var3 = cz2Var4;
                    str2 = str3;
                } else {
                    uu5Var.b0();
                    z4 = z2;
                    cz2Var3 = cz2Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new bh2(lkeVar, fz1Var, d17Var, str2, z4, cz2Var3, i, i2);
                }
            }
            i3 |= 196608;
            cz2Var2 = cz2Var;
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        str2 = lkeVar.k;
                        i3 &= -7169;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        String str10 = str2;
                        i6 = i3;
                        str3 = str10;
                        z5 = z2;
                        cz2Var4 = null;
                    } else {
                        String str11 = str2;
                        i6 = i3;
                        str3 = str11;
                        cz2Var4 = cz2Var2;
                        z5 = z2;
                    }
                } else {
                    if ((i2 & 8) != 0) {
                        str2 = lkeVar.k;
                        i3 &= -7169;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        String str12 = str2;
                        i6 = i3;
                        str3 = str12;
                        z5 = z2;
                        cz2Var4 = null;
                    } else {
                        String str13 = str2;
                        i6 = i3;
                        str3 = str13;
                        cz2Var4 = cz2Var2;
                        z5 = z2;
                    }
                }
                uu5Var.s();
                String str14 = lkeVar.g;
                int i13 = i6;
                String str15 = lkeVar.h;
                rt6 rt6Var3 = fz1Var.d;
                boolean z10 = z5;
                long j3 = lkeVar.C << 32;
                jt6 jt6Var3 = ht6.a;
                boolean z11 = lkeVar.E;
                if (str3 != null) {
                    strU1 = xcg.u1(str3, " · ");
                    if (strU1.length() <= 0) {
                        strU1 = null;
                    }
                } else {
                    strU1 = null;
                }
                int i14 = i13 << 9;
                ht6.b(str14, str15, rt6Var3, j3, d17Var, jt6Var3, z10, cz2Var4, z11, strU1, uu5Var, ((i13 << 6) & 57344) | (i14 & 29360128) | (i14 & 234881024), 64);
                z4 = z10;
                cz2Var3 = cz2Var4;
                str2 = str3;
            } else {
                uu5Var.b0();
                z4 = z2;
                cz2Var3 = cz2Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new bh2(lkeVar, fz1Var, d17Var, str2, z4, cz2Var3, i, i2);
            }
        }
        i3 |= 24576;
        z2 = z;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                cz2Var2 = cz2Var;
                if (uu5Var.i(cz2Var2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((74899 & i3) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i3 & 1, z3)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        str2 = lkeVar.k;
                        i3 &= -7169;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        String str16 = str2;
                        i6 = i3;
                        str3 = str16;
                        z5 = z2;
                        cz2Var4 = null;
                    } else {
                        String str17 = str2;
                        i6 = i3;
                        str3 = str17;
                        cz2Var4 = cz2Var2;
                        z5 = z2;
                    }
                } else {
                    if ((i2 & 8) != 0) {
                        str2 = lkeVar.k;
                        i3 &= -7169;
                    }
                    if (i8 != 0) {
                        z2 = false;
                    }
                    if (i4 != 0) {
                        String str18 = str2;
                        i6 = i3;
                        str3 = str18;
                        z5 = z2;
                        cz2Var4 = null;
                    } else {
                        String str19 = str2;
                        i6 = i3;
                        str3 = str19;
                        cz2Var4 = cz2Var2;
                        z5 = z2;
                    }
                }
                uu5Var.s();
                String str110 = lkeVar.g;
                int i15 = i6;
                String str111 = lkeVar.h;
                rt6 rt6Var4 = fz1Var.d;
                boolean z12 = z5;
                long j4 = lkeVar.C << 32;
                jt6 jt6Var4 = ht6.a;
                boolean z13 = lkeVar.E;
                if (str3 != null) {
                    strU1 = xcg.u1(str3, " · ");
                    if (strU1.length() <= 0) {
                        strU1 = null;
                    }
                } else {
                    strU1 = null;
                }
                int i16 = i15 << 9;
                ht6.b(str110, str111, rt6Var4, j4, d17Var, jt6Var4, z12, cz2Var4, z13, strU1, uu5Var, ((i15 << 6) & 57344) | (i16 & 29360128) | (i16 & 234881024), 64);
                z4 = z12;
                cz2Var3 = cz2Var4;
                str2 = str3;
            } else {
                uu5Var.b0();
                z4 = z2;
                cz2Var3 = cz2Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new bh2(lkeVar, fz1Var, d17Var, str2, z4, cz2Var3, i, i2);
            }
        }
        i3 |= 196608;
        cz2Var2 = cz2Var;
        if ((74899 & i3) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i3 & 1, z3)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    str2 = lkeVar.k;
                    i3 &= -7169;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    String str112 = str2;
                    i6 = i3;
                    str3 = str112;
                    z5 = z2;
                    cz2Var4 = null;
                } else {
                    String str113 = str2;
                    i6 = i3;
                    str3 = str113;
                    cz2Var4 = cz2Var2;
                    z5 = z2;
                }
            } else {
                if ((i2 & 8) != 0) {
                    str2 = lkeVar.k;
                    i3 &= -7169;
                }
                if (i8 != 0) {
                    z2 = false;
                }
                if (i4 != 0) {
                    String str114 = str2;
                    i6 = i3;
                    str3 = str114;
                    z5 = z2;
                    cz2Var4 = null;
                } else {
                    String str115 = str2;
                    i6 = i3;
                    str3 = str115;
                    cz2Var4 = cz2Var2;
                    z5 = z2;
                }
            }
            uu5Var.s();
            String str116 = lkeVar.g;
            int i17 = i6;
            String str117 = lkeVar.h;
            rt6 rt6Var5 = fz1Var.d;
            boolean z14 = z5;
            long j5 = lkeVar.C << 32;
            jt6 jt6Var5 = ht6.a;
            boolean z15 = lkeVar.E;
            if (str3 != null) {
                strU1 = xcg.u1(str3, " · ");
                if (strU1.length() <= 0) {
                    strU1 = null;
                }
            } else {
                strU1 = null;
            }
            int i18 = i17 << 9;
            ht6.b(str116, str117, rt6Var5, j5, d17Var, jt6Var5, z14, cz2Var4, z15, strU1, uu5Var, ((i17 << 6) & 57344) | (i18 & 29360128) | (i18 & 234881024), 64);
            z4 = z14;
            cz2Var3 = cz2Var4;
            str2 = str3;
        } else {
            uu5Var.b0();
            z4 = z2;
            cz2Var3 = cz2Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bh2(lkeVar, fz1Var, d17Var, str2, z4, cz2Var3, i, i2);
        }
    }

    public static final int l(bz1 bz1Var, v3g v3gVar) {
        return (bz1Var == bz1.t ? 96 : 72) + v3gVar.b;
    }

    public static final t5h m(t5h t5hVar, String str, float f2, double d2) {
        str.getClass();
        return t5h.a(fke.o(t5h.a(t5hVar, 0L, 0L, null, null, fke.r(str, d2), null, 0L, null, null, 0, 16777023), f2, 0.95f * f2, po5.A), 0L, 0L, null, null, 0L, null, 0L, null, b, 0, 15728639);
    }

    public static final long n(nz1 nz1Var) {
        long j;
        int iOrdinal = nz1Var.ordinal();
        if (iOrdinal == 0) {
            j = 4294045932L;
        } else if (iOrdinal == 1) {
            j = 4279111184L;
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return 0L;
            }
            j = 4278190080L;
        }
        return j << 32;
    }

    public static final cz2 o(lke lkeVar) {
        lkeVar.getClass();
        if (((k0) lkeVar.s).isEmpty()) {
            return null;
        }
        return new cz2(-649319893, true, new f7e(lkeVar, (byte) 11));
    }

    public static final sr9 p(sr9 sr9Var, nz1 nz1Var, fje fjeVar) {
        long j;
        sr9Var.getClass();
        int iOrdinal = nz1Var.ordinal();
        if (iOrdinal == 0) {
            j = 4294967295L;
        } else if (iOrdinal == 1) {
            j = 4280229666L;
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
            j = 4279703322L;
        }
        return ual.d(v76.w(sr9Var, j << 32, fjeVar), 1.5f, nz1Var == nz1.q ? 1080863910568919040L : 1513209470501519360L, fjeVar);
    }
}
