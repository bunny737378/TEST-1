package defpackage;

import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h9g {
    public static final float a = 8.0f;
    public static final z3g b = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
    public static final float c = 12.0f;
    public static final float d = 3.0f;
    public static final float e = 8.0f;
    public static final float f = 2.0f;
    public static final float g = 4.0f;
    public static final float h;
    public static final float i;
    public static final float j;

    static {
        Pattern.compile("%(\\d+)\\$s").getClass();
        h = 8.0f;
        i = 68.0f;
        j = 140.0f;
    }

    public static final void a(ff0 ff0Var, t8g t8gVar, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        int i3;
        boolean z;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1866787346);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.g(ff0Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var2.g(t8gVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var2.i(cz2Var) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            sr9 sr9VarW = v76.w(d26.f(0.6666667f, sr9Var, false), t8gVar.a, qt.e);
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
            int i4 = i3;
            String str = ff0Var.b;
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.o;
            long j2 = ((pl8) uu5Var2.k(zk4Var)).a.s;
            rg1 rg1Var = xe8.y;
            yn1 yn1Var = yn1.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF1 = leg.F0(yn1Var.a(pr9Var, rg1Var), 8.0f);
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new k0g((byte) 26);
                uu5Var2.t0(objT);
            }
            r4h.b(str, a8e.a(sr9VarF1, (gt5) objT), j2, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 3, 0, null, t5hVar, uu5Var, 0, 24960, 109560);
            uu5Var2 = uu5Var;
            qgl.a(ff0Var.a, ff0Var.c, yn1Var.b(pr9Var), s73.a, uu5Var2, 1572864, 1976);
            if (cz2Var == null) {
                uu5Var2.i0(2023879073);
                z = false;
            } else {
                z = false;
                uu5Var2.i0(-1735828896);
                cz2Var.g(yn1Var, uu5Var2, Integer.valueOf(6 | ((i4 >> 6) & 112)));
            }
            uu5Var2.r(z);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((Object) ff0Var, (Object) t8gVar, sr9Var, (Object) cz2Var, i2, (byte) 16);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0059  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:61:0x0123  */
    /* JADX WARN: Code duplicated, block: B:64:0x012d  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void b(String str, k9g k9gVar, sr9 sr9Var, String str2, uu5 uu5Var, int i2, int i3) {
        String str3;
        int i4;
        sr9 sr9Var2;
        boolean z;
        sr9 sr9Var3;
        f0d f0dVarW;
        sr9 sr9Var4;
        cn2 cn2Var;
        z30 z30Var;
        int i5;
        Object objT;
        int i6;
        int i7;
        str.getClass();
        k9gVar.getClass();
        t5h t5hVar = k9gVar.i;
        uu5Var.k0(-2080132701);
        if ((i2 & 6) == 0) {
            str3 = str;
            i4 = (uu5Var.g(str3) ? 4 : 2) | i2;
        } else {
            str3 = str;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(k9gVar) ? 32 : 16;
        }
        int i8 = i3 & 4;
        if (i8 == 0) {
            if ((i2 & 384) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (uu5Var.g(str2)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i4 |= i7;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i4 & 1, z)) {
                if (i8 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                z30Var = new z30();
                i5 = z30Var.i(f2g.a(t5hVar.a, cn2Var.q, 65534));
                try {
                    z30Var.d(x7g.a(str3));
                    z30Var.g(i5);
                    if (str2 != null) {
                        i6 = z30Var.i(f2g.a(k9gVar.j.a, cn2Var.s, 65534));
                        try {
                            z30Var.d(" · ");
                            z30Var.d(str2);
                            z30Var.g(i6);
                        } catch (Throwable th) {
                            z30Var.g(i6);
                            throw th;
                        }
                    }
                    b40 b40VarJ = z30Var.j();
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        objT = new k0g((byte) 27);
                        uu5Var.t0(objT);
                    }
                    r4h.c(b40VarJ, a8e.b(sr9Var4, false, (gt5) objT), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, t5hVar, uu5Var, 0, 0, 262140);
                    sr9Var3 = sr9Var4;
                } catch (Throwable th2) {
                    z30Var.g(i5);
                    throw th2;
                }
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qw(str, k9gVar, sr9Var3, str2, i2, i3, (byte) 4);
            }
        }
        i4 |= 384;
        sr9Var2 = sr9Var;
        if ((i2 & 3072) == 0) {
            if (uu5Var.g(str2)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i4 |= i7;
        }
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i4 & 1, z)) {
            if (i8 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            z30Var = new z30();
            i5 = z30Var.i(f2g.a(t5hVar.a, cn2Var.q, 65534));
            z30Var.d(x7g.a(str3));
            z30Var.g(i5);
            if (str2 != null) {
                i6 = z30Var.i(f2g.a(k9gVar.j.a, cn2Var.s, 65534));
                z30Var.d(" · ");
                z30Var.d(str2);
                z30Var.g(i6);
            }
            b40 b40VarJ2 = z30Var.j();
            objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new k0g((byte) 27);
                uu5Var.t0(objT);
            }
            r4h.c(b40VarJ2, a8e.b(sr9Var4, false, (gt5) objT), 0L, 0L, null, 0L, null, 0L, 0, false, 0, 0, null, null, t5hVar, uu5Var, 0, 0, 262140);
            sr9Var3 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qw(str, k9gVar, sr9Var3, str2, i2, i3, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:83:0x0114  */
    /* JADX WARN: Code duplicated, block: B:86:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void c(final String str, final String str2, final t8g t8gVar, final sr9 sr9Var, float f2, String str3, cz2 cz2Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        String str4;
        cz2 cz2Var2;
        int i5;
        boolean z;
        final String str5;
        final float f3;
        final cz2 cz2Var3;
        f0d f0dVarW;
        cz2 cz2Var4;
        String str6;
        int i6;
        float f4;
        str2.getClass();
        t8gVar.getClass();
        uu5Var.k0(1887492218);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.d(0.6666667f) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.g(t8gVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        int i7 = i4 | 196608;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                str4 = str3;
                int i8 = uu5Var.g(str4) ? 1048576 : 524288;
                i7 |= i8;
            } else {
                str4 = str3;
            }
            i7 |= i8;
        } else {
            str4 = str3;
        }
        int i9 = i3 & 128;
        if (i9 == 0) {
            if ((12582912 & i2) == 0) {
                cz2Var2 = cz2Var;
                i7 |= uu5Var.i(cz2Var2) ? 8388608 : 4194304;
            }
            i5 = i7 | 100663296;
            if ((38347923 & i5) != 38347922) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i5 & 1, z)) {
                uu5Var.d0();
                if ((i2 & 1) != 0 || uu5Var.D()) {
                    if ((i3 & 64) != 0) {
                        i5 &= -3670017;
                        str4 = str2;
                    }
                    if (i9 != 0) {
                        cz2Var4 = null;
                    } else {
                        cz2Var4 = cz2Var2;
                    }
                    str6 = str4;
                    i6 = i5;
                    f4 = a;
                    cz2Var2 = cz2Var4;
                } else {
                    uu5Var.b0();
                    if ((i3 & 64) != 0) {
                        i5 &= -3670017;
                    }
                    str6 = str4;
                    i6 = i5;
                    f4 = f2;
                }
                uu5Var.s();
                z3g z3gVar = new z3g(f4, f4, f4, f4);
                int i10 = i6;
                ff0 ff0Var = new ff0(str, str2, str6);
                uu5Var.i0(569288581);
                a(ff0Var, t8gVar, dtk.g(sr9Var, z3gVar), cz2Var2, uu5Var, ((i10 >> 12) & 7168) | ((i10 >> 6) & 112));
                uu5Var.r(false);
                f3 = f4;
                str5 = str6;
            } else {
                uu5Var.b0();
                str5 = str4;
                f3 = f2;
            }
            cz2Var3 = cz2Var2;
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: g9g
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        h9g.c(str, str2, t8gVar, sr9Var, f3, str5, cz2Var3, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i7 |= 12582912;
        cz2Var2 = cz2Var;
        i5 = i7 | 100663296;
        if ((38347923 & i5) != 38347922) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i5 & 1, z)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if ((i3 & 64) != 0) {
                    i5 &= -3670017;
                    str4 = str2;
                }
                if (i9 != 0) {
                    cz2Var4 = null;
                } else {
                    cz2Var4 = cz2Var2;
                }
                str6 = str4;
                i6 = i5;
                f4 = a;
                cz2Var2 = cz2Var4;
            } else {
                if ((i3 & 64) != 0) {
                    i5 &= -3670017;
                    str4 = str2;
                }
                if (i9 != 0) {
                    cz2Var4 = null;
                } else {
                    cz2Var4 = cz2Var2;
                }
                str6 = str4;
                i6 = i5;
                f4 = a;
                cz2Var2 = cz2Var4;
            }
            uu5Var.s();
            z3g z3gVar2 = new z3g(f4, f4, f4, f4);
            int i11 = i6;
            ff0 ff0Var2 = new ff0(str, str2, str6);
            uu5Var.i0(569288581);
            a(ff0Var2, t8gVar, dtk.g(sr9Var, z3gVar2), cz2Var2, uu5Var, ((i11 >> 12) & 7168) | ((i11 >> 6) & 112));
            uu5Var.r(false);
            f3 = f4;
            str5 = str6;
        } else {
            uu5Var.b0();
            str5 = str4;
            f3 = f2;
        }
        cz2Var3 = cz2Var2;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: g9g
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    h9g.c(str, str2, t8gVar, sr9Var, f3, str5, cz2Var3, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void d(String str, t8g t8gVar, sr9 sr9Var, jw6 jw6Var, uu5 uu5Var, int i2, int i3) {
        jw6 jw6Var2;
        int i4;
        jw6 jw6Var3;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        t8gVar.getClass();
        sr9Var.getClass();
        uu5Var2.k0(1435178953);
        int i5 = i2 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(t8gVar) ? 32 : 16) | (uu5Var2.g(sr9Var) ? 256 : 128);
        int i6 = i3 & 8;
        if (i6 != 0) {
            i4 = i5 | 3072;
            jw6Var2 = jw6Var;
        } else {
            jw6Var2 = jw6Var;
            i4 = i5 | (uu5Var2.g(jw6Var2) ? 2048 : 1024);
        }
        int i7 = i4 | 24576;
        if (uu5Var2.Y(i7 & 1, (i7 & 9363) != 9362)) {
            jw6 jw6Var4 = i6 != 0 ? null : jw6Var2;
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new k0g((byte) 28);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(v76.w(a8e.a(sr9Var, (gt5) objT), t8gVar.t, khd.b(4.0f)), 6.0f, 2.0f);
            xhd xhdVarA = uhd.a(new ee0(d, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            uu5Var2.i0(240758031);
            t5h t5hVar = ((pl8) uu5Var2.k(sl8.a)).b.o;
            uu5Var2.r(false);
            if (jw6Var4 == null) {
                uu5Var2.i0(-1126408567);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1126408566);
                rs6.a(jw6Var4, null, ttf.p(pr9.q, c), -4294967296L, uu5Var2, 432, 0);
                uu5Var2.r(false);
            }
            r4h.b(str, null, -4294967296L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5h.a(t5hVar, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777147), uu5Var, i7 & 14, 24576, 114682);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            jw6Var3 = jw6Var4;
        } else {
            uu5Var2.b0();
            jw6Var3 = jw6Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new cj9(str, t8gVar, sr9Var, jw6Var3, i2, i3);
        }
    }

    public static final void e(String str, k9g k9gVar, sr9 sr9Var, uu5 uu5Var, int i2, int i3) {
        sr9 sr9Var2;
        int i4;
        sr9 sr9Var3;
        str.getClass();
        k9gVar.getClass();
        uu5Var.k0(-757837414);
        int i5 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(k9gVar) ? 32 : 16);
        int i6 = i3 & 4;
        if (i6 != 0) {
            i4 = i5 | 384;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i4 = i5 | (uu5Var.g(sr9Var2) ? 256 : 128);
        }
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            sr9 sr9Var4 = i6 != 0 ? pr9.q : sr9Var2;
            r4h.b(str, sr9Var4, ((pl8) uu5Var.k(sl8.a)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, k9gVar.m, uu5Var, (i4 & 14) | ((i4 >> 3) & 112), 0, 131064);
            sr9Var3 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zs0(str, k9gVar, sr9Var3, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0060  */
    /* JADX WARN: Code duplicated, block: B:38:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    public static final void f(int i2, int i3, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, sr9 sr9Var, String str) {
        int i4;
        cz2 cz2Var3;
        Object obj;
        boolean z;
        cz2 cz2Var4;
        f0d f0dVarW;
        cz2 cz2Var5;
        int i5;
        str.getClass();
        uu5Var.k0(-961377921);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i6 = i4 | 3456;
        int i7 = i3 & 16;
        if (i7 == 0) {
            if ((i2 & 24576) == 0) {
                cz2Var3 = cz2Var;
                i6 |= uu5Var.i(cz2Var3) ? 16384 : 8192;
            }
            if ((196608 & i2) == 0) {
                obj = cz2Var2;
                if (uu5Var.i(obj)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i6 |= i5;
            } else {
                obj = cz2Var2;
            }
            if ((74899 & i6) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                if (i7 != 0) {
                    cz2Var5 = null;
                } else {
                    cz2Var5 = cz2Var3;
                }
                cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
                k9g k9gVarB = w8g.b(uu5Var);
                uu5Var.i0(-466200207);
                uu5Var.i0(-1567334939);
                uu5Var.r(false);
                String strR0 = ql2.R0(ze0.M0(new String[]{str, null}), ". ", null, null, null, 62);
                uu5Var.r(false);
                g(sr9Var, null, null, ul8.N(123236960, new mi9(obj, (Object) k9gVarB, (Object) cn2Var, (Object) strR0, (Object) str, (Object) cz2Var5, (byte) 12), uu5Var), uu5Var, ((i6 >> 3) & 14) | 24576, 14);
                cz2Var4 = cz2Var5;
            } else {
                uu5Var.b0();
                cz2Var4 = cz2Var3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qw(i2, i3, cz2Var4, cz2Var2, sr9Var, str);
            }
        }
        i6 = i4 | 28032;
        cz2Var3 = cz2Var;
        if ((196608 & i2) == 0) {
            obj = cz2Var2;
            if (uu5Var.i(obj)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i6 |= i5;
        } else {
            obj = cz2Var2;
        }
        if ((74899 & i6) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i6 & 1, z)) {
            if (i7 != 0) {
                cz2Var5 = null;
            } else {
                cz2Var5 = cz2Var3;
            }
            cn2 cn2Var2 = ((pl8) uu5Var.k(sl8.a)).a;
            k9g k9gVarB2 = w8g.b(uu5Var);
            uu5Var.i0(-466200207);
            uu5Var.i0(-1567334939);
            uu5Var.r(false);
            String strR1 = ql2.R0(ze0.M0(new String[]{str, null}), ". ", null, null, null, 62);
            uu5Var.r(false);
            g(sr9Var, null, null, ul8.N(123236960, new mi9(obj, (Object) k9gVarB2, (Object) cn2Var2, (Object) strR1, (Object) str, (Object) cz2Var5, (byte) 12), uu5Var), uu5Var, ((i6 >> 3) & 14) | 24576, 14);
            cz2Var4 = cz2Var5;
        } else {
            uu5Var.b0();
            cz2Var4 = cz2Var3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qw(i2, i3, cz2Var4, cz2Var2, sr9Var, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0066  */
    /* JADX WARN: Code duplicated, block: B:39:0x006c  */
    /* JADX WARN: Code duplicated, block: B:40:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0089  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x0097  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:69:0x013d  */
    /* JADX WARN: Code duplicated, block: B:70:0x0143  */
    /* JADX WARN: Code duplicated, block: B:72:0x0179  */
    /* JADX WARN: Code duplicated, block: B:75:0x0185  */
    /* JADX WARN: Code duplicated, block: B:77:? A[RETURN, SYNTHETIC] */
    public static final void g(sr9 sr9Var, et5 et5Var, String str, cz2 cz2Var, uu5 uu5Var, int i2, int i3) {
        sr9 sr9Var2;
        int i4;
        et5 et5Var2;
        int i5;
        String str2;
        int i6;
        int i7;
        boolean z;
        sr9 sr9Var3;
        et5 et5Var3;
        String str3;
        f0d f0dVarW;
        sr9 sr9Var4;
        et5 et5Var4;
        String str4;
        boolean z2;
        z3g z3gVar;
        sr9 sr9VarD;
        sr9 sr9VarQ;
        int i8;
        uu5Var.k0(-655235995);
        int i9 = i3 & 1;
        if (i9 != 0) {
            i4 = i2 | 6;
            sr9Var2 = sr9Var;
        } else if ((i2 & 6) == 0) {
            sr9Var2 = sr9Var;
            i4 = (uu5Var.g(sr9Var2) ? 4 : 2) | i2;
        } else {
            sr9Var2 = sr9Var;
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 == 0) {
            if ((i2 & 48) == 0) {
                et5Var2 = et5Var;
                i4 |= uu5Var.i(et5Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    str2 = str;
                    if (uu5Var.g(str2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                i7 = i4 | 3072;
                if ((i2 & 24576) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i7 |= i8;
                }
                if ((i7 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i7 & 1, z)) {
                    sr9Var4 = pr9.q;
                    if (i9 != 0) {
                        sr9Var2 = sr9Var4;
                    }
                    if (i10 != 0) {
                        et5Var4 = null;
                    } else {
                        et5Var4 = et5Var2;
                    }
                    if (i5 != 0) {
                        str4 = null;
                    } else {
                        str4 = str2;
                    }
                    z2 = ((ey5) uu5Var.k(dy5.a)).a;
                    z3gVar = b;
                    if (z2) {
                        uu5Var.i0(491122724);
                        sr9VarD = ual.d(sr9Var4, 1.0f, wl2.c(0.24f, ((pl8) uu5Var.k(sl8.a)).a.q), z3gVar);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(491245701);
                        uu5Var.r(false);
                        sr9VarD = sr9Var4;
                    }
                    sr9 sr9VarK = v76.w(dtk.g(ttf.f(sr9Var2, 1.0f), z3gVar), ((t8g) uu5Var.k(w8g.a)).n, qt.e).K(sr9VarD);
                    if (et5Var4 != null && (sr9VarQ = ayc.q(sr9Var4, false, str4, null, et5Var4, 13)) != null) {
                        sr9Var4 = sr9VarQ;
                    }
                    sr9 sr9VarJ0 = leg.J0(sr9VarK.K(sr9Var4), 0.0f, 16.0f, 0.0f, 16.0f, 5);
                    int i11 = (i7 >> 3) & 7168;
                    bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    cz2Var.g(do2.a, uu5Var, Integer.valueOf(((i11 >> 6) & 112) | 6));
                    uu5Var.r(true);
                    sr9Var3 = sr9Var2;
                    str3 = str4;
                    et5Var3 = et5Var4;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    et5Var3 = et5Var2;
                    str3 = str2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new qw(sr9Var3, et5Var3, str3, cz2Var, i2, i3, (byte) 6);
                }
            }
            i4 |= 384;
            str2 = str;
            i7 = i4 | 3072;
            if ((i2 & 24576) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i7 |= i8;
            }
            if ((i7 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i7 & 1, z)) {
                sr9Var4 = pr9.q;
                if (i9 != 0) {
                    sr9Var2 = sr9Var4;
                }
                if (i10 != 0) {
                    et5Var4 = null;
                } else {
                    et5Var4 = et5Var2;
                }
                if (i5 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                z2 = ((ey5) uu5Var.k(dy5.a)).a;
                z3gVar = b;
                if (z2) {
                    uu5Var.i0(491122724);
                    sr9VarD = ual.d(sr9Var4, 1.0f, wl2.c(0.24f, ((pl8) uu5Var.k(sl8.a)).a.q), z3gVar);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(491245701);
                    uu5Var.r(false);
                    sr9VarD = sr9Var4;
                }
                sr9 sr9VarK2 = v76.w(dtk.g(ttf.f(sr9Var2, 1.0f), z3gVar), ((t8g) uu5Var.k(w8g.a)).n, qt.e).K(sr9VarD);
                if (et5Var4 != null) {
                    sr9Var4 = sr9VarQ;
                }
                sr9 sr9VarJ1 = leg.J0(sr9VarK2.K(sr9Var4), 0.0f, 16.0f, 0.0f, 16.0f, 5);
                int i12 = (i7 >> 3) & 7168;
                bo2 bo2VarA2 = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 0);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarJ1);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, bo2VarA2);
                tl8.P(akd.x, uu5Var, scbVarM2);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF1);
                cz2Var.g(do2.a, uu5Var, Integer.valueOf(((i12 >> 6) & 112) | 6));
                uu5Var.r(true);
                sr9Var3 = sr9Var2;
                str3 = str4;
                et5Var3 = et5Var4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                et5Var3 = et5Var2;
                str3 = str2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qw(sr9Var3, et5Var3, str3, cz2Var, i2, i3, (byte) 6);
            }
        }
        i4 |= 48;
        et5Var2 = et5Var;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                str2 = str;
                if (uu5Var.g(str2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            i7 = i4 | 3072;
            if ((i2 & 24576) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i7 |= i8;
            }
            if ((i7 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i7 & 1, z)) {
                sr9Var4 = pr9.q;
                if (i9 != 0) {
                    sr9Var2 = sr9Var4;
                }
                if (i10 != 0) {
                    et5Var4 = null;
                } else {
                    et5Var4 = et5Var2;
                }
                if (i5 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                z2 = ((ey5) uu5Var.k(dy5.a)).a;
                z3gVar = b;
                if (z2) {
                    uu5Var.i0(491122724);
                    sr9VarD = ual.d(sr9Var4, 1.0f, wl2.c(0.24f, ((pl8) uu5Var.k(sl8.a)).a.q), z3gVar);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(491245701);
                    uu5Var.r(false);
                    sr9VarD = sr9Var4;
                }
                sr9 sr9VarK3 = v76.w(dtk.g(ttf.f(sr9Var2, 1.0f), z3gVar), ((t8g) uu5Var.k(w8g.a)).n, qt.e).K(sr9VarD);
                if (et5Var4 != null) {
                    sr9Var4 = sr9VarQ;
                }
                sr9 sr9VarJ2 = leg.J0(sr9VarK3.K(sr9Var4), 0.0f, 16.0f, 0.0f, 16.0f, 5);
                int i13 = (i7 >> 3) & 7168;
                bo2 bo2VarA3 = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 0);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarJ2);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(ci7.l0);
                } else {
                    uu5Var.w0();
                }
                tl8.P(akd.y, uu5Var, bo2VarA3);
                tl8.P(akd.x, uu5Var, scbVarM3);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode3));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF2);
                cz2Var.g(do2.a, uu5Var, Integer.valueOf(((i13 >> 6) & 112) | 6));
                uu5Var.r(true);
                sr9Var3 = sr9Var2;
                str3 = str4;
                et5Var3 = et5Var4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                et5Var3 = et5Var2;
                str3 = str2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qw(sr9Var3, et5Var3, str3, cz2Var, i2, i3, (byte) 6);
            }
        }
        i4 |= 384;
        str2 = str;
        i7 = i4 | 3072;
        if ((i2 & 24576) == 0) {
            if (uu5Var.i(cz2Var)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i7 |= i8;
        }
        if ((i7 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i7 & 1, z)) {
            sr9Var4 = pr9.q;
            if (i9 != 0) {
                sr9Var2 = sr9Var4;
            }
            if (i10 != 0) {
                et5Var4 = null;
            } else {
                et5Var4 = et5Var2;
            }
            if (i5 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            z2 = ((ey5) uu5Var.k(dy5.a)).a;
            z3gVar = b;
            if (z2) {
                uu5Var.i0(491122724);
                sr9VarD = ual.d(sr9Var4, 1.0f, wl2.c(0.24f, ((pl8) uu5Var.k(sl8.a)).a.q), z3gVar);
                uu5Var.r(false);
            } else {
                uu5Var.i0(491245701);
                uu5Var.r(false);
                sr9VarD = sr9Var4;
            }
            sr9 sr9VarK4 = v76.w(dtk.g(ttf.f(sr9Var2, 1.0f), z3gVar), ((t8g) uu5Var.k(w8g.a)).n, qt.e).K(sr9VarD);
            if (et5Var4 != null) {
                sr9Var4 = sr9VarQ;
            }
            sr9 sr9VarJ3 = leg.J0(sr9VarK4.K(sr9Var4), 0.0f, 16.0f, 0.0f, 16.0f, 5);
            int i14 = (i7 >> 3) & 7168;
            bo2 bo2VarA4 = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 0);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarJ3);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA4);
            tl8.P(akd.x, uu5Var, scbVarM4);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode4));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF3);
            cz2Var.g(do2.a, uu5Var, Integer.valueOf(((i14 >> 6) & 112) | 6));
            uu5Var.r(true);
            sr9Var3 = sr9Var2;
            str3 = str4;
            et5Var3 = et5Var4;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            et5Var3 = et5Var2;
            str3 = str2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qw(sr9Var3, et5Var3, str3, cz2Var, i2, i3, (byte) 6);
        }
    }

    public static final void h(mx6 mx6Var, gt5 gt5Var, sr9 sr9Var, float f2, Integer num, cz2 cz2Var, uu5 uu5Var, int i2) {
        int i3;
        Object obj;
        mx6Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(1445210752);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? uu5Var.g(mx6Var) : uu5Var.i(mx6Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.d(f2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            obj = num;
            i3 |= uu5Var.g(obj) ? 16384 : 8192;
        } else {
            obj = num;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new anf((byte) 29);
                uu5Var.t0(objT);
            }
            qt.a(leg.H0(bv3.e(ttf.f(sr9Var, 1.0f), ayc.e0(1.0f, 400.0f, null, 4), 2), 16.0f, 0.0f, 2), null, ul8.N(668518870, new ry9(f2, obj, mx6Var, (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48), gt5Var, cz2Var, (byte) 2), uu5Var), uu5Var, 3072, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lj6(mx6Var, gt5Var, sr9Var, f2, num, cz2Var, i2);
        }
    }

    public static final void i(int i2, int i3, et5 et5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        sr9 sr9Var2;
        String strE0;
        et5Var.getClass();
        uu5Var.k0(-2032524475);
        int i4 = (uu5Var.h(z) ? 4 : 2) | i3 | (uu5Var.e(i2) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | 3072;
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            if (z) {
                strE0 = cg5.l(uu5Var, 954104263, R.string.show_less, uu5Var, false);
            } else {
                uu5Var.i0(954105558);
                strE0 = ual.e0(R.string.stats_more_count, new Object[]{Integer.valueOf(i2)}, uu5Var);
                uu5Var.r(false);
            }
            int i5 = (i4 >> 3) & 1008;
            String str = strE0;
            pr9 pr9Var = pr9.q;
            m(str, et5Var, pr9Var, null, null, uu5Var, i5, 24);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ud(z, i2, et5Var, sr9Var2, i3);
        }
    }

    public static final void j(t8g t8gVar, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i2) {
        t8gVar.getClass();
        uu5Var.k0(-1599306353);
        int i3 = (uu5Var.g(t8gVar) ? 4 : 2) | i2 | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            z3g z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
            boolean z = ((ey5) uu5Var.k(dy5.a)).a;
            sr9 sr9VarD = pr9.q;
            if (z) {
                uu5Var.i0(-863100034);
                sr9VarD = ual.d(sr9VarD, 1.0f, wl2.c(0.24f, ((pl8) uu5Var.k(sl8.a)).a.q), z3gVar);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-862980901);
                uu5Var.r(false);
            }
            sr9 sr9VarF0 = leg.F0(v76.w(ttf.f(sr9Var, 1.0f), t8gVar.m, z3gVar).K(sr9VarD), 16.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            cz2Var.g(do2.a, uu5Var, 54);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) t8gVar, (Object) sr9Var, (Object) cz2Var, i2, (byte) 28);
        }
    }

    public static final void k(mx6 mx6Var, t8g t8gVar, gt5 gt5Var, sr9 sr9Var, Integer num, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        mx6Var.getClass();
        t8gVar.getClass();
        gt5Var.getClass();
        uu5Var.k0(-541676584);
        int i3 = i2 | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(t8gVar) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | 3072;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new k0g((byte) 29);
                uu5Var.t0(objT);
            }
            gt5 gt5Var2 = (gt5) objT;
            float f2 = n(uu5Var) ? j : i;
            pr9 pr9Var = pr9.q;
            h(mx6Var, gt5Var2, pr9Var, f2, num, ul8.N(197279812, new b6(t8gVar, gt5Var, (byte) 13), uu5Var), uu5Var, (i3 & 14) | 221616);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Object) mx6Var, (Object) t8gVar, (qt5) gt5Var, sr9Var2, (Object) num, i2, (byte) 20);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:102:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:105:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x009b  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:56:0x00be  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x0114  */
    /* JADX WARN: Code duplicated, block: B:73:0x014b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0156  */
    /* JADX WARN: Code duplicated, block: B:77:0x0159  */
    /* JADX WARN: Code duplicated, block: B:80:0x0191  */
    /* JADX WARN: Code duplicated, block: B:81:0x0195  */
    /* JADX WARN: Code duplicated, block: B:84:0x01de  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:88:0x0200  */
    /* JADX WARN: Code duplicated, block: B:91:0x0243  */
    /* JADX WARN: Code duplicated, block: B:93:0x026f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0279  */
    /* JADX WARN: Code duplicated, block: B:97:0x0299  */
    /* JADX WARN: Code duplicated, block: B:98:0x029d  */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x0200, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void l(e9g e9gVar, t8g t8gVar, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        sr9 sr9Var2;
        boolean z;
        sr9 sr9Var3;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        wh9 wh9Var;
        jy1 jy1Var;
        char c2;
        char c3;
        boolean z2;
        Object objT;
        et5 et5Var;
        kpe kpeVarA;
        boolean zI;
        Object objT2;
        k3b k3bVar;
        Integer num;
        String str;
        String strD0;
        sr9 sr9VarJ0;
        rg1 rg1Var;
        boolean z3;
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        boolean z4;
        Object objT3;
        boolean z5;
        uu5 uu5Var2 = uu5Var;
        e9gVar.getClass();
        t8gVar.getClass();
        uu5Var2.k0(103206569);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var2.g(e9gVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var2.g(t8gVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var2.i(gt5Var) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 == 0) {
            if ((i2 & 3072) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var2.g(sr9Var2) ? 2048 : 1024;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i4 & 1, z)) {
                pr9Var = pr9.q;
                if (i5 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (e9gVar.c || e9gVar.d) {
                    wh9Var = wh9.u;
                } else {
                    wh9Var = wh9.t;
                }
                String strR = e77.R(wh9Var, e9gVar.e, e9gVar.f, e9gVar.a, uu5Var2, 0);
                jy1Var = a13.a;
                if (gt5Var == null) {
                    uu5Var2.i0(-569300843);
                    uu5Var2.r(false);
                    k3bVar = new k3b(pr9Var, pr9Var);
                } else {
                    uu5Var2.i0(-569257102);
                    String str2 = e9gVar.a;
                    float f2 = a;
                    z3g z3gVar = new z3g(f2, f2, f2, f2);
                    if ((i4 & 896) == 256) {
                        c2 = true;
                    } else {
                        c2 = false;
                    }
                    if ((i4 & 14) == 4) {
                        c3 = true;
                    } else {
                        c3 = false;
                    }
                    z2 = c2 | c3;
                    objT = uu5Var2.T();
                    if (z2 || objT == jy1Var) {
                        objT = new ghe((Object) gt5Var, (Object) e9gVar, (byte) 18);
                        uu5Var2.t0(objT);
                    }
                    et5Var = (et5) objT;
                    str2.getClass();
                    et5Var.getClass();
                    k3b k3bVarD0 = qgl.d0(0, 1, uu5Var2);
                    c3a c3aVar = (c3a) k3bVarD0.q;
                    sr9 sr9Var5 = (sr9) k3bVarD0.t;
                    kpeVarA = fpe.a(str2, z3gVar, uu5Var2, 0, 0);
                    sr9 sr9VarG = dtk.g(pr9Var, z3gVar);
                    tz6 tz6Var = (tz6) uu5Var2.k(pz6.a);
                    zI = uu5Var2.i(kpeVarA) | uu5Var2.g(et5Var);
                    objT2 = uu5Var2.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new mk4(kpeVarA, et5Var, (byte) 13);
                        uu5Var2.t0(objT2);
                    }
                    k3b k3bVar2 = new k3b(kpeVarA.a.K(sr9Var5), ayc.p(sr9VarG, c3aVar, tz6Var, false, null, null, (et5) objT2, 28));
                    uu5Var2.r(false);
                    k3bVar = k3bVar2;
                }
                sr9 sr9Var6 = (sr9) k3bVar.q;
                sr9 sr9Var7 = (sr9) k3bVar.t;
                num = e9gVar.h;
                str = e9gVar.i;
                if (str == null) {
                    str = e9gVar.b;
                }
                strD0 = ual.d0(R.string.stats_list_separator, uu5Var2);
                if (num == null) {
                    sr9VarJ0 = sr9Var4;
                } else {
                    sr9VarJ0 = leg.J0(sr9Var4, 0.0f, g, 0.0f, 0.0f, 13);
                }
                rg1Var = xe8.u;
                int i6 = i4;
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                u03.d.getClass();
                uu5Var2.m0();
                z3 = uu5Var2.T;
                za7Var = ci7.l0;
                if (z3) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                e00Var = akd.y;
                tl8.P(e00Var, uu5Var2, wa9VarC);
                e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var2, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var2, numValueOf);
                tl8.K(uu5Var2);
                e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var2, sr9VarF0);
                sr9 sr9VarK = ttf.f(pr9Var, 1.0f).K(sr9Var6);
                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarK);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC2);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                String str3 = e9gVar.b;
                sr9 sr9VarK2 = ttf.f(pr9Var, 1.0f).K(sr9Var7);
                if (num != null) {
                    str = str + strD0 + num.intValue();
                }
                uu5Var2.i0(-1449122143);
                uu5Var2.r(false);
                c(strR, str3, t8gVar, sr9VarK2, 0.0f, str, null, uu5Var, ((i6 << 6) & 7168) | 384, 288);
                uu5Var2 = uu5Var;
                if (num != null) {
                    uu5Var2.i0(-1448277951);
                    sr9 sr9VarG2 = tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, e, 0.0f, 11), 0.0f, (-f) + 0.0f, 1);
                    objT3 = uu5Var2.T();
                    if (objT3 == jy1Var) {
                        z5 = false;
                        objT3 = new f9g(0 == true ? 1 : 0);
                        uu5Var2.t0(objT3);
                    } else {
                        z5 = false;
                    }
                    sr9 sr9VarA = a8e.a(sr9VarG2, (gt5) objT3);
                    wa9 wa9VarC3 = tn1.c(rg1Var, z5);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarA);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC3);
                    tl8.P(e00Var2, uu5Var2, scbVarM3);
                    tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF2);
                    float f3 = r9g.a;
                    r9g.e(-60739689493037056L, String.valueOf(num.intValue()), 0.0f, uu5Var2, 0, 4);
                    z4 = true;
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else {
                    z4 = true;
                    uu5Var2.i0(-1447897395);
                    uu5Var2.r(false);
                }
                uu5Var2.r(z4);
                uu5Var2.r(z4);
                sr9Var3 = sr9Var4;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qw(e9gVar, t8gVar, gt5Var, sr9Var3, i2, i3, (byte) 5);
            }
        }
        i4 |= 3072;
        sr9Var2 = sr9Var;
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i4 & 1, z)) {
            pr9Var = pr9.q;
            if (i5 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (e9gVar.c) {
                wh9Var = wh9.u;
            } else {
                wh9Var = wh9.u;
            }
            String strR2 = e77.R(wh9Var, e9gVar.e, e9gVar.f, e9gVar.a, uu5Var2, 0);
            jy1Var = a13.a;
            if (gt5Var == null) {
                uu5Var2.i0(-569300843);
                uu5Var2.r(false);
                k3bVar = new k3b(pr9Var, pr9Var);
            } else {
                uu5Var2.i0(-569257102);
                String str4 = e9gVar.a;
                float f4 = a;
                z3g z3gVar2 = new z3g(f4, f4, f4, f4);
                if ((i4 & 896) == 256) {
                    c2 = true;
                } else {
                    c2 = false;
                }
                if ((i4 & 14) == 4) {
                    c3 = true;
                } else {
                    c3 = false;
                }
                z2 = c2 | c3;
                objT = uu5Var2.T();
                if (z2) {
                    objT = new ghe((Object) gt5Var, (Object) e9gVar, (byte) 18);
                    uu5Var2.t0(objT);
                } else {
                    objT = new ghe((Object) gt5Var, (Object) e9gVar, (byte) 18);
                    uu5Var2.t0(objT);
                }
                et5Var = (et5) objT;
                str4.getClass();
                et5Var.getClass();
                k3b k3bVarD1 = qgl.d0(0, 1, uu5Var2);
                c3a c3aVar2 = (c3a) k3bVarD1.q;
                sr9 sr9Var8 = (sr9) k3bVarD1.t;
                kpeVarA = fpe.a(str4, z3gVar2, uu5Var2, 0, 0);
                sr9 sr9VarG3 = dtk.g(pr9Var, z3gVar2);
                tz6 tz6Var2 = (tz6) uu5Var2.k(pz6.a);
                zI = uu5Var2.i(kpeVarA) | uu5Var2.g(et5Var);
                objT2 = uu5Var2.T();
                if (zI) {
                    objT2 = new mk4(kpeVarA, et5Var, (byte) 13);
                    uu5Var2.t0(objT2);
                } else {
                    objT2 = new mk4(kpeVarA, et5Var, (byte) 13);
                    uu5Var2.t0(objT2);
                }
                k3b k3bVar3 = new k3b(kpeVarA.a.K(sr9Var8), ayc.p(sr9VarG3, c3aVar2, tz6Var2, false, null, null, (et5) objT2, 28));
                uu5Var2.r(false);
                k3bVar = k3bVar3;
            }
            sr9 sr9Var9 = (sr9) k3bVar.q;
            sr9 sr9Var10 = (sr9) k3bVar.t;
            num = e9gVar.h;
            str = e9gVar.i;
            if (str == null) {
                str = e9gVar.b;
            }
            strD0 = ual.d0(R.string.stats_list_separator, uu5Var2);
            if (num == null) {
                sr9VarJ0 = sr9Var4;
            } else {
                sr9VarJ0 = leg.J0(sr9Var4, 0.0f, g, 0.0f, 0.0f, 13);
            }
            rg1Var = xe8.u;
            int i7 = i4;
            wa9 wa9VarC4 = tn1.c(rg1Var, false);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            z3 = uu5Var2.T;
            za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC4);
            e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            sr9 sr9VarK3 = ttf.f(pr9Var, 1.0f).K(sr9Var9);
            wa9 wa9VarC5 = tn1.c(rg1Var, false);
            int iHashCode5 = Long.hashCode(uu5Var2.U);
            scb scbVarM5 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarK3);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC5);
            tl8.P(e00Var2, uu5Var2, scbVarM5);
            tb2.x(iHashCode5, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            String str5 = e9gVar.b;
            sr9 sr9VarK4 = ttf.f(pr9Var, 1.0f).K(sr9Var10);
            if (num != null) {
                str = str + strD0 + num.intValue();
            }
            uu5Var2.i0(-1449122143);
            uu5Var2.r(false);
            c(strR2, str5, t8gVar, sr9VarK4, 0.0f, str, null, uu5Var, ((i7 << 6) & 7168) | 384, 288);
            uu5Var2 = uu5Var;
            if (num != null) {
                uu5Var2.i0(-1448277951);
                sr9 sr9VarG4 = tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, e, 0.0f, 11), 0.0f, (-f) + 0.0f, 1);
                objT3 = uu5Var2.T();
                if (objT3 == jy1Var) {
                    z5 = false;
                    objT3 = new f9g(0 == true ? 1 : 0);
                    uu5Var2.t0(objT3);
                } else {
                    z5 = false;
                }
                sr9 sr9VarA2 = a8e.a(sr9VarG4, (gt5) objT3);
                wa9 wa9VarC6 = tn1.c(rg1Var, z5);
                int iHashCode6 = Long.hashCode(uu5Var2.U);
                scb scbVarM6 = uu5Var2.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarA2);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC6);
                tl8.P(e00Var2, uu5Var2, scbVarM6);
                tb2.x(iHashCode6, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF5);
                float f5 = r9g.a;
                r9g.e(-60739689493037056L, String.valueOf(num.intValue()), 0.0f, uu5Var2, 0, 4);
                z4 = true;
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                z4 = true;
                uu5Var2.i0(-1447897395);
                uu5Var2.r(false);
            }
            uu5Var2.r(z4);
            uu5Var2.r(z4);
            sr9Var3 = sr9Var4;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qw(e9gVar, t8gVar, gt5Var, sr9Var3, i2, i3, (byte) 5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005c  */
    /* JADX WARN: Code duplicated, block: B:36:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:46:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:76:0x0150  */
    /* JADX WARN: Code duplicated, block: B:77:0x0156  */
    /* JADX WARN: Code duplicated, block: B:80:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:84:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:87:0x020a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0216  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    public static final void m(String str, et5 et5Var, sr9 sr9Var, String str2, t5h t5hVar, uu5 uu5Var, int i2, int i3) {
        int i4;
        sr9 sr9Var2;
        int i5;
        String str3;
        int i6;
        t5h t5hVar2;
        boolean z;
        sr9 sr9Var3;
        String str4;
        t5h t5hVar3;
        f0d f0dVarW;
        int i7;
        pr9 pr9Var;
        String str5;
        String str6;
        sr9 sr9Var4;
        t5h t5hVarA;
        long j2;
        int i8;
        Object objT;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        et5Var.getClass();
        uu5Var2.k0(-178707950);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 384) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var2.g(sr9Var2) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    str3 = str2;
                    if (uu5Var2.g(str3)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        t5hVar2 = t5hVar;
                        int i10 = uu5Var2.g(t5hVar2) ? 16384 : 8192;
                        i4 |= i10;
                    } else {
                        t5hVar2 = t5hVar;
                    }
                    i4 |= i10;
                } else {
                    t5hVar2 = t5hVar;
                }
                if ((i4 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var2.Y(i4 & 1, z)) {
                    uu5Var2.d0();
                    i7 = i2 & 1;
                    pr9Var = pr9.q;
                    if (i7 != 0 || uu5Var2.D()) {
                        if (i9 != 0) {
                            sr9Var2 = pr9Var;
                        }
                        if (i5 != 0) {
                            str5 = null;
                        } else {
                            str5 = str3;
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            str6 = str5;
                            sr9Var4 = sr9Var2;
                            t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                        } else {
                            str6 = str5;
                            sr9Var4 = sr9Var2;
                        }
                        uu5Var2.s();
                        j2 = ((t8g) uu5Var2.k(w8g.a)).l;
                        sr9 sr9Var5 = sr9Var4;
                        sr9 sr9VarQ = ayc.q(ttf.s(sr9Var4, 48.0f, 48.0f, 0.0f, 0.0f, 12), false, null, new hgd(0), et5Var, 11);
                        xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 48);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarQ);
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
                        i8 = (i4 << 9) & 29360128;
                        r4h.b(str, null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, i4 & 14, i8, 131066);
                        uu5Var2 = uu5Var2;
                        if (str6 == null) {
                            uu5Var2.i0(1727688568);
                            uu5Var2.r(false);
                            str4 = str6;
                        } else {
                            uu5Var2.i0(1727688569);
                            objT = uu5Var2.T();
                            if (objT == a13.a) {
                                objT = new k0g((byte) 25);
                                uu5Var2.t0(objT);
                            }
                            String str7 = str6;
                            r4h.b(str7, a8e.a(pr9Var, (gt5) objT), j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, 0, i8, 131064);
                            str4 = str7;
                            uu5Var2 = uu5Var2;
                            uu5Var2.r(false);
                        }
                        uu5Var2.r(true);
                        t5hVar3 = t5hVarA;
                        sr9Var3 = sr9Var5;
                    } else {
                        uu5Var2.b0();
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                        }
                        sr9Var4 = sr9Var2;
                        str6 = str3;
                    }
                    t5hVarA = t5hVar2;
                    uu5Var2.s();
                    j2 = ((t8g) uu5Var2.k(w8g.a)).l;
                    sr9 sr9Var6 = sr9Var4;
                    sr9 sr9VarQ2 = ayc.q(ttf.s(sr9Var4, 48.0f, 48.0f, 0.0f, 0.0f, 12), false, null, new hgd(0), et5Var, 11);
                    xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 48);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarQ2);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(ci7.l0);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, xhdVarA2);
                    tl8.P(akd.x, uu5Var2, scbVarM2);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF1);
                    i8 = (i4 << 9) & 29360128;
                    r4h.b(str, null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, i4 & 14, i8, 131066);
                    uu5Var2 = uu5Var2;
                    if (str6 == null) {
                        uu5Var2.i0(1727688568);
                        uu5Var2.r(false);
                        str4 = str6;
                    } else {
                        uu5Var2.i0(1727688569);
                        objT = uu5Var2.T();
                        if (objT == a13.a) {
                            objT = new k0g((byte) 25);
                            uu5Var2.t0(objT);
                        }
                        String str8 = str6;
                        r4h.b(str8, a8e.a(pr9Var, (gt5) objT), j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, 0, i8, 131064);
                        str4 = str8;
                        uu5Var2 = uu5Var2;
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                    t5hVar3 = t5hVarA;
                    sr9Var3 = sr9Var6;
                } else {
                    uu5Var2.b0();
                    sr9Var3 = sr9Var2;
                    str4 = str3;
                    t5hVar3 = t5hVar2;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new fv6(str, et5Var, sr9Var3, str4, t5hVar3, i2, i3);
                }
            }
            i4 |= 3072;
            str3 = str2;
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    t5hVar2 = t5hVar;
                    if (uu5Var2.g(t5hVar2)) {
                    }
                    i4 |= i10;
                } else {
                    t5hVar2 = t5hVar;
                }
                i4 |= i10;
            } else {
                t5hVar2 = t5hVar;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i4 & 1, z)) {
                uu5Var2.d0();
                i7 = i2 & 1;
                pr9Var = pr9.q;
                if (i7 != 0) {
                    if (i9 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i5 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        str6 = str5;
                        sr9Var4 = sr9Var2;
                        t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                    } else {
                        str6 = str5;
                        sr9Var4 = sr9Var2;
                        t5hVarA = t5hVar2;
                    }
                } else {
                    if (i9 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i5 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        str6 = str5;
                        sr9Var4 = sr9Var2;
                        t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                    } else {
                        str6 = str5;
                        sr9Var4 = sr9Var2;
                        t5hVarA = t5hVar2;
                    }
                }
                uu5Var2.s();
                j2 = ((t8g) uu5Var2.k(w8g.a)).l;
                sr9 sr9Var7 = sr9Var4;
                sr9 sr9VarQ3 = ayc.q(ttf.s(sr9Var4, 48.0f, 48.0f, 0.0f, 0.0f, 12), false, null, new hgd(0), et5Var, 11);
                xhd xhdVarA3 = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 48);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarQ3);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, xhdVarA3);
                tl8.P(akd.x, uu5Var2, scbVarM3);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode3));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF2);
                i8 = (i4 << 9) & 29360128;
                r4h.b(str, null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, i4 & 14, i8, 131066);
                uu5Var2 = uu5Var2;
                if (str6 == null) {
                    uu5Var2.i0(1727688568);
                    uu5Var2.r(false);
                    str4 = str6;
                } else {
                    uu5Var2.i0(1727688569);
                    objT = uu5Var2.T();
                    if (objT == a13.a) {
                        objT = new k0g((byte) 25);
                        uu5Var2.t0(objT);
                    }
                    String str9 = str6;
                    r4h.b(str9, a8e.a(pr9Var, (gt5) objT), j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, 0, i8, 131064);
                    str4 = str9;
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                t5hVar3 = t5hVarA;
                sr9Var3 = sr9Var7;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                str4 = str3;
                t5hVar3 = t5hVar2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new fv6(str, et5Var, sr9Var3, str4, t5hVar3, i2, i3);
            }
        }
        i4 |= 384;
        sr9Var2 = sr9Var;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                str3 = str2;
                if (uu5Var2.g(str3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    t5hVar2 = t5hVar;
                    if (uu5Var2.g(t5hVar2)) {
                    }
                    i4 |= i10;
                } else {
                    t5hVar2 = t5hVar;
                }
                i4 |= i10;
            } else {
                t5hVar2 = t5hVar;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i4 & 1, z)) {
                uu5Var2.d0();
                i7 = i2 & 1;
                pr9Var = pr9.q;
                if (i7 != 0) {
                    if (i9 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i5 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        str6 = str5;
                        sr9Var4 = sr9Var2;
                        t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                    } else {
                        str6 = str5;
                        sr9Var4 = sr9Var2;
                        t5hVarA = t5hVar2;
                    }
                } else {
                    if (i9 != 0) {
                        sr9Var2 = pr9Var;
                    }
                    if (i5 != 0) {
                        str5 = null;
                    } else {
                        str5 = str3;
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        str6 = str5;
                        sr9Var4 = sr9Var2;
                        t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                    } else {
                        str6 = str5;
                        sr9Var4 = sr9Var2;
                        t5hVarA = t5hVar2;
                    }
                }
                uu5Var2.s();
                j2 = ((t8g) uu5Var2.k(w8g.a)).l;
                sr9 sr9Var8 = sr9Var4;
                sr9 sr9VarQ4 = ayc.q(ttf.s(sr9Var4, 48.0f, 48.0f, 0.0f, 0.0f, 12), false, null, new hgd(0), et5Var, 11);
                xhd xhdVarA4 = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 48);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarQ4);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, xhdVarA4);
                tl8.P(akd.x, uu5Var2, scbVarM4);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode4));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF3);
                i8 = (i4 << 9) & 29360128;
                r4h.b(str, null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, i4 & 14, i8, 131066);
                uu5Var2 = uu5Var2;
                if (str6 == null) {
                    uu5Var2.i0(1727688568);
                    uu5Var2.r(false);
                    str4 = str6;
                } else {
                    uu5Var2.i0(1727688569);
                    objT = uu5Var2.T();
                    if (objT == a13.a) {
                        objT = new k0g((byte) 25);
                        uu5Var2.t0(objT);
                    }
                    String str10 = str6;
                    r4h.b(str10, a8e.a(pr9Var, (gt5) objT), j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, 0, i8, 131064);
                    str4 = str10;
                    uu5Var2 = uu5Var2;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                t5hVar3 = t5hVarA;
                sr9Var3 = sr9Var8;
            } else {
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                str4 = str3;
                t5hVar3 = t5hVar2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new fv6(str, et5Var, sr9Var3, str4, t5hVar3, i2, i3);
            }
        }
        i4 |= 3072;
        str3 = str2;
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                t5hVar2 = t5hVar;
                if (uu5Var2.g(t5hVar2)) {
                }
                i4 |= i10;
            } else {
                t5hVar2 = t5hVar;
            }
            i4 |= i10;
        } else {
            t5hVar2 = t5hVar;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i4 & 1, z)) {
            uu5Var2.d0();
            i7 = i2 & 1;
            pr9Var = pr9.q;
            if (i7 != 0) {
                if (i9 != 0) {
                    sr9Var2 = pr9Var;
                }
                if (i5 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    str6 = str5;
                    sr9Var4 = sr9Var2;
                    t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                } else {
                    str6 = str5;
                    sr9Var4 = sr9Var2;
                    t5hVarA = t5hVar2;
                }
            } else {
                if (i9 != 0) {
                    sr9Var2 = pr9Var;
                }
                if (i5 != 0) {
                    str5 = null;
                } else {
                    str5 = str3;
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    str6 = str5;
                    sr9Var4 = sr9Var2;
                    t5hVarA = t5h.a(((pl8) uu5Var2.k(sl8.a)).b.m, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211);
                } else {
                    str6 = str5;
                    sr9Var4 = sr9Var2;
                    t5hVarA = t5hVar2;
                }
            }
            uu5Var2.s();
            j2 = ((t8g) uu5Var2.k(w8g.a)).l;
            sr9 sr9Var9 = sr9Var4;
            sr9 sr9VarQ5 = ayc.q(ttf.s(sr9Var4, 48.0f, 48.0f, 0.0f, 0.0f, 12), false, null, new hgd(0), et5Var, 11);
            xhd xhdVarA5 = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 48);
            int iHashCode5 = Long.hashCode(uu5Var2.U);
            scb scbVarM5 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarQ5);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA5);
            tl8.P(akd.x, uu5Var2, scbVarM5);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode5));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF4);
            i8 = (i4 << 9) & 29360128;
            r4h.b(str, null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, i4 & 14, i8, 131066);
            uu5Var2 = uu5Var2;
            if (str6 == null) {
                uu5Var2.i0(1727688568);
                uu5Var2.r(false);
                str4 = str6;
            } else {
                uu5Var2.i0(1727688569);
                objT = uu5Var2.T();
                if (objT == a13.a) {
                    objT = new k0g((byte) 25);
                    uu5Var2.t0(objT);
                }
                String str11 = str6;
                r4h.b(str11, a8e.a(pr9Var, (gt5) objT), j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var2, 0, i8, 131064);
                str4 = str11;
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            t5hVar3 = t5hVarA;
            sr9Var3 = sr9Var9;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
            str4 = str3;
            t5hVar3 = t5hVar2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fv6(str, et5Var, sr9Var3, str4, t5hVar3, i2, i3);
        }
    }

    public static final boolean n(uu5 uu5Var) {
        return ((w04) uu5Var.k(x13.e)).r0() >= 1.5f;
    }

    public static final void o(l8g l8gVar, a6a a6aVar, e9g e9gVar, boolean z) {
        l8gVar.getClass();
        a6aVar.getClass();
        p(l8gVar, a6aVar, e9gVar.a, e9gVar.b, e9gVar.c, e9gVar.d, z, e9gVar.e, e9gVar.f, e9gVar.g);
    }

    public static final void p(l8g l8gVar, a6a a6aVar, String str, String str2, boolean z, boolean z2, boolean z3, Integer num, String str3, String str4) {
        l8gVar.getClass();
        a6aVar.getClass();
        str.getClass();
        str2.getClass();
        boolean z4 = z || z2;
        rh9.a(a6aVar, str, z4 ? wh9.t : wh9.u, str2, z2, null, str3, str4, null, null, null, null, null, null, null, null, num, null, null, z3, 229264);
        if (z4) {
            l8gVar.c.p(str, z2 ? Boolean.TRUE : null);
        } else {
            l8gVar.d.p(str, null);
        }
    }

    public static final String r(int i2, uu5 uu5Var) {
        return ual.V(R.plurals.stats_plays_plural, i2, new Object[]{x7g.d(i2)}, uu5Var);
    }

    public static final gt5 s(uu5 uu5Var) {
        Resources resources = (Resources) uu5Var.k(st.c);
        boolean zG = uu5Var.g(resources) | uu5Var.e(2);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            objT = new y6g(resources, (byte) 1);
            uu5Var.t0(objT);
        }
        return (gt5) objT;
    }

    public static final String t(int i2, uu5 uu5Var) {
        return ual.V(R.plurals.stats_titles_plural, i2, new Object[]{x7g.d(i2)}, uu5Var);
    }
}
