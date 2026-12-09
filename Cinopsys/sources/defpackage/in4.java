package defpackage;

import android.content.res.Configuration;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class in4 {
    public static final z3g a = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
    public static final float b = 360.0f;

    public static final void a(int i, et5 et5Var, uu5 uu5Var, String str, boolean z) {
        uu5Var.k0(1202049803);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        int i3 = i2 | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            o7g.o(ul8.N(1254871771, new c11(str, z), uu5Var), et5Var, null, ul8.N(-194626338, new x10((byte) 7, z), uu5Var), null, false, null, null, uu5Var, ((i3 >> 3) & 112) | 3078, 500);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kx(i, et5Var, str, z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:40:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x0105  */
    /* JADX WARN: Code duplicated, block: B:63:0x0153  */
    /* JADX WARN: Code duplicated, block: B:65:0x017a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0184  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void b(String str, sr9 sr9Var, boolean z, boolean z2, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        boolean z3;
        byte b2;
        boolean z4;
        boolean z5;
        f0d f0dVarW;
        boolean z6;
        Object objT;
        jy1 jy1Var;
        e4a e4aVar;
        Object objT2;
        Object objT3;
        int i4;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(-1820506488);
        if ((i & 6) == 0) {
            i3 = (uu5Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var2.h(z) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                i3 |= uu5Var2.h(z3) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if (uu5Var2.i(cz2Var)) {
                    i4 = 16384;
                } else {
                    i4 = 8192;
                }
                i3 |= i4;
            }
            b2 = 1;
            if ((i3 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var2.Y(i3 & 1, z4)) {
                if (i5 != 0) {
                    z6 = true;
                } else {
                    z6 = z3;
                }
                objT = uu5Var2.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tl8.B(Boolean.FALSE);
                    uu5Var2.t0(objT);
                }
                e4aVar = (e4a) objT;
                int i6 = i3 >> 3;
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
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
                long jG = qf2.g(wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), uu5Var2);
                sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
                objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new l94(e4aVar, (byte) 10);
                    uu5Var2.t0(objT2);
                }
                gjg.c((et5) objT2, sr9VarF, z6, a, jG, 0L, 0.0f, 0.0f, null, null, ul8.N(528949017, new c11(b2, str, z), uu5Var2), uu5Var, (i6 & 896) | 3126, 992);
                boolean z7 = z6;
                uu5Var2 = uu5Var;
                boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                objT3 = uu5Var2.T();
                if (objT3 == jy1Var) {
                    objT3 = new l94(e4aVar, (byte) 11);
                    uu5Var2.t0(objT3);
                }
                cz1.e(zBooleanValue, (et5) objT3, null, 0L, ul8.N(-1291692189, new dn4(cz2Var, e4aVar, (byte) 0), uu5Var2), uu5Var2, 24624);
                uu5Var2.r(true);
                z5 = z7;
            } else {
                uu5Var2.b0();
                z5 = z3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new f24(str, sr9Var, z, z5, cz2Var, i, i2, (byte) 1);
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i & 24576) == 0) {
            if (uu5Var2.i(cz2Var)) {
                i4 = 16384;
            } else {
                i4 = 8192;
            }
            i3 |= i4;
        }
        b2 = 1;
        if ((i3 & 9363) != 9362) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var2.Y(i3 & 1, z4)) {
            if (i5 != 0) {
                z6 = true;
            } else {
                z6 = z3;
            }
            objT = uu5Var2.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT);
            }
            e4aVar = (e4a) objT;
            int i7 = i3 >> 3;
            wa9 wa9VarC2 = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9Var);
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
            long jG2 = qf2.g(wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), uu5Var2);
            sr9 sr9VarF2 = ttf.f(pr9.q, 1.0f);
            objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new l94(e4aVar, (byte) 10);
                uu5Var2.t0(objT2);
            }
            gjg.c((et5) objT2, sr9VarF2, z6, a, jG2, 0L, 0.0f, 0.0f, null, null, ul8.N(528949017, new c11(b2, str, z), uu5Var2), uu5Var, (i7 & 896) | 3126, 992);
            boolean z8 = z6;
            uu5Var2 = uu5Var;
            boolean zBooleanValue2 = ((Boolean) e4aVar.getValue()).booleanValue();
            objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = new l94(e4aVar, (byte) 11);
                uu5Var2.t0(objT3);
            }
            cz1.e(zBooleanValue2, (et5) objT3, null, 0L, ul8.N(-1291692189, new dn4(cz2Var, e4aVar, (byte) 0), uu5Var2), uu5Var2, 24624);
            uu5Var2.r(true);
            z5 = z8;
        } else {
            uu5Var2.b0();
            z5 = z3;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f24(str, sr9Var, z, z5, cz2Var, i, i2, (byte) 1);
        }
    }

    public static final void c(int i, cz2 cz2Var, uu5 uu5Var, sr9 sr9Var, String str) {
        cz2 cz2Var2;
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(860811634);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | 48;
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            bo2 bo2VarA = zn2.a(new ee0(8.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.i, uu5Var2, (i2 & 14) | 1572864, 0, 131002);
            cz2Var2 = cz2Var;
            uu5Var2 = uu5Var2;
            fk2.t(6, cz2Var2, uu5Var2, true);
            sr9Var2 = pr9Var;
        } else {
            cz2Var2 = cz2Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(str, sr9Var2, cz2Var2, i, (byte) 10);
        }
    }

    public static final void d(int i, int i2, et5 et5Var, uu5 uu5Var, sr9 sr9Var, String str, boolean z, boolean z2) {
        sr9 sr9Var2;
        str.getClass();
        et5Var.getClass();
        uu5Var.k0(727065656);
        int i3 = (uu5Var.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.h(z2) ? 256 : 128;
        }
        int i4 = i3 | (uu5Var.i(et5Var) ? 2048 : 1024);
        int i5 = i2 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        byte b2 = 1;
        if (uu5Var.Y(i4 & 1, (i4 & 9363) != 9362)) {
            sr9 sr9Var3 = i5 != 0 ? pr9.q : sr9Var;
            boolean z3 = z && !z2;
            sr9 sr9VarJ = ttf.j(ttf.f(sr9Var3, 1.0f), 48.0f, 0.0f, 2);
            z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
            s1b s1bVar = qr1.a;
            zk4 zk4Var = sl8.a;
            rpe.j(et5Var, sr9VarJ, z3, z3gVar, qr1.b(((pl8) uu5Var.k(zk4Var)).a.a, 0L, wl2.c(0.4f, ((pl8) uu5Var.k(zk4Var)).a.a), 0L, uu5Var, 10), null, null, null, null, ul8.N(2119689800, new k43(b2, str, z2), uu5Var), uu5Var, ((i4 >> 9) & 14) | 805306368, 480);
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ff(str, z, z2, et5Var, sr9Var2, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    /* JADX WARN: Code duplicated, block: B:16:0x0031  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:25:0x007a  */
    /* JADX WARN: Code duplicated, block: B:28:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:35:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:42:0x0103  */
    /* JADX WARN: Code duplicated, block: B:45:0x0123  */
    /* JADX WARN: Code duplicated, block: B:46:0x0127  */
    /* JADX WARN: Code duplicated, block: B:49:0x0138  */
    /* JADX WARN: Code duplicated, block: B:51:0x0144  */
    /* JADX WARN: Code duplicated, block: B:53:0x015d  */
    /* JADX WARN: Code duplicated, block: B:56:0x016a  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static final void e(sr9 sr9Var, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, int i, int i2) {
        cz2 cz2Var3;
        boolean z;
        cz2 cz2Var4;
        sr9 sr9Var2;
        f0d f0dVarW;
        cz2 cz2Var5;
        boolean z2;
        za7 za7Var;
        float f;
        uu5Var.k0(-708338392);
        int i3 = i | 6;
        int i4 = i2 & 4;
        if (i4 == 0) {
            if ((i & 384) == 0) {
                cz2Var3 = cz2Var2;
                i3 |= uu5Var.i(cz2Var3) ? 256 : 128;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                if (i4 != 0) {
                    cz2Var5 = null;
                } else {
                    cz2Var5 = cz2Var3;
                }
                pr9 pr9Var = pr9.q;
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
                u03.d.getClass();
                uu5Var.m0();
                z2 = uu5Var.T;
                za7Var = ci7.l0;
                if (z2) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var = akd.y;
                tl8.P(e00Var, uu5Var, xhdVarA);
                e00 e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00 e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var, numValueOf);
                tl8.K(uu5Var);
                e00 e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var, sr9VarF0);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                f = Float.MAX_VALUE;
                if (1.0f > Float.MAX_VALUE) {
                    f = 1.0f;
                }
                xj7 xj7Var = new xj7(f, true);
                rg1 rg1Var = xe8.u;
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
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
                cz2Var4 = cz2Var;
                fk2.t(6, cz2Var4, uu5Var, true);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                xj7 xj7Var2 = new xj7(1.0f > f ? Float.MAX_VALUE : 1.0f, true);
                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, xj7Var2);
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
                if (cz2Var5 == null) {
                    uu5Var.i0(-1991363598);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1726805521);
                    fk2.t((i3 >> 6) & 14, cz2Var5, uu5Var, false);
                }
                uu5Var.r(true);
                uu5Var.r(true);
                sr9Var2 = pr9Var;
                cz2Var3 = cz2Var5;
            } else {
                cz2Var4 = cz2Var;
                uu5Var.b0();
                sr9Var2 = sr9Var;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new en4(sr9Var2, cz2Var4, cz2Var3, i, i2);
            }
        }
        i3 = i | 390;
        cz2Var3 = cz2Var2;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            if (i4 != 0) {
                cz2Var5 = null;
            } else {
                cz2Var5 = cz2Var3;
            }
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF3 = ttf.f(pr9Var2, 1.0f);
            xhd xhdVarA2 = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarF3);
            u03.d.getClass();
            uu5Var.m0();
            z2 = uu5Var.T;
            za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var, xhdVarA2);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var, scbVarM4);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var, numValueOf2);
            tl8.K(uu5Var);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var, sr9VarF4);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            f = Float.MAX_VALUE;
            if (1.0f > Float.MAX_VALUE) {
                f = 1.0f;
            }
            xj7 xj7Var3 = new xj7(f, true);
            rg1 rg1Var2 = xe8.u;
            wa9 wa9VarC3 = tn1.c(rg1Var2, false);
            int iHashCode5 = Long.hashCode(uu5Var.U);
            scb scbVarM5 = uu5Var.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var, xj7Var3);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var5, uu5Var, wa9VarC3);
            tl8.P(e00Var6, uu5Var, scbVarM5);
            tb2.x(iHashCode5, uu5Var, e00Var7, uu5Var);
            tl8.P(e00Var8, uu5Var, sr9VarF5);
            cz2Var4 = cz2Var;
            fk2.t(6, cz2Var4, uu5Var, true);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var4 = new xj7(1.0f > f ? Float.MAX_VALUE : 1.0f, true);
            wa9 wa9VarC4 = tn1.c(rg1Var2, false);
            int iHashCode6 = Long.hashCode(uu5Var.U);
            scb scbVarM6 = uu5Var.m();
            sr9 sr9VarF6 = v7h.f0(uu5Var, xj7Var4);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var5, uu5Var, wa9VarC4);
            tl8.P(e00Var6, uu5Var, scbVarM6);
            tb2.x(iHashCode6, uu5Var, e00Var7, uu5Var);
            tl8.P(e00Var8, uu5Var, sr9VarF6);
            if (cz2Var5 == null) {
                uu5Var.i0(-1991363598);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1726805521);
                fk2.t((i3 >> 6) & 14, cz2Var5, uu5Var, false);
            }
            uu5Var.r(true);
            uu5Var.r(true);
            sr9Var2 = pr9Var2;
            cz2Var3 = cz2Var5;
        } else {
            cz2Var4 = cz2Var;
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new en4(sr9Var2, cz2Var4, cz2Var3, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:56:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bb A[PHI: r4 r8
      0x00bb: PHI (r4v17 int) = (r4v9 int), (r4v18 int) binds: [B:72:0x00c5, B:66:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x00bb: PHI (r8v8 sr9) = (r8v5 sr9), (r8v9 sr9) binds: [B:72:0x00c5, B:66:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:75:0x011e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0129  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void f(et5 et5Var, cz2 cz2Var, cz2 cz2Var2, sr9 sr9Var, xqe xqeVar, cz2 cz2Var3, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        xqe xqeVar2;
        boolean z;
        sr9 sr9Var3;
        xqe xqeVar3;
        f0d f0dVarW;
        sr9 sr9Var4;
        xqe xqeVarJ;
        int i4;
        et5Var.getClass();
        uu5Var.k0(-435431497);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(cz2Var2) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    xqeVar2 = xqeVar;
                    int i6 = uu5Var.g(xqeVar2) ? 16384 : 8192;
                    i3 |= i6;
                } else {
                    xqeVar2 = xqeVar;
                }
                i3 |= i6;
            } else {
                xqeVar2 = xqeVar;
            }
            if ((196608 & i) == 0) {
                if (uu5Var.i(cz2Var3)) {
                    i4 = 131072;
                } else {
                    i4 = 65536;
                }
                i3 |= i4;
            }
            if ((74899 & i3) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                uu5Var.d0();
                byte b2 = 6;
                if ((i & 1) != 0 || uu5Var.D()) {
                    if (i5 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                        xqeVarJ = i53.J(6, 2, null, uu5Var);
                    }
                    uu5Var.s();
                    float f = (((Configuration) uu5Var.k(st.a)).screenHeightDp * 0.9f) + 0.0f;
                    z3g z3gVarS = c6e.S(28.0f);
                    long j = ((pl8) uu5Var.k(sl8.a)).a.I;
                    qj3 qj3Var = new qj3(b2);
                    cz2 cz2VarN = ul8.N(109703440, new cn4(f, cz2Var3, cz2Var, cz2Var2), uu5Var);
                    int i7 = (i3 & 14) | 12582912;
                    int i8 = i3 >> 6;
                    qf2.a(et5Var, sr9Var4, xqeVarJ, j, z3gVarS, null, qj3Var, cz2VarN, uu5Var, i7 | (i8 & 112) | (i8 & 896), 32);
                    sr9Var3 = sr9Var4;
                    xqeVar3 = xqeVarJ;
                } else {
                    uu5Var.b0();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    sr9Var4 = sr9Var2;
                }
                xqeVarJ = xqeVar2;
                uu5Var.s();
                float f2 = (((Configuration) uu5Var.k(st.a)).screenHeightDp * 0.9f) + 0.0f;
                z3g z3gVarS2 = c6e.S(28.0f);
                long j2 = ((pl8) uu5Var.k(sl8.a)).a.I;
                qj3 qj3Var2 = new qj3(b2);
                cz2 cz2VarN2 = ul8.N(109703440, new cn4(f2, cz2Var3, cz2Var, cz2Var2), uu5Var);
                int i9 = (i3 & 14) | 12582912;
                int i10 = i3 >> 6;
                qf2.a(et5Var, sr9Var4, xqeVarJ, j2, z3gVarS2, null, qj3Var2, cz2VarN2, uu5Var, i9 | (i10 & 112) | (i10 & 896), 32);
                sr9Var3 = sr9Var4;
                xqeVar3 = xqeVarJ;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                xqeVar3 = xqeVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new t20(et5Var, cz2Var, cz2Var2, sr9Var3, xqeVar3, cz2Var3, i, i2);
            }
        }
        i3 |= 3072;
        sr9Var2 = sr9Var;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                xqeVar2 = xqeVar;
                if (uu5Var.g(xqeVar2)) {
                }
                i3 |= i6;
            } else {
                xqeVar2 = xqeVar;
            }
            i3 |= i6;
        } else {
            xqeVar2 = xqeVar;
        }
        if ((196608 & i) == 0) {
            if (uu5Var.i(cz2Var3)) {
                i4 = 131072;
            } else {
                i4 = 65536;
            }
            i3 |= i4;
        }
        if ((74899 & i3) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            uu5Var.d0();
            byte b3 = 6;
            if ((i & 1) != 0) {
                if (i5 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    xqeVarJ = i53.J(6, 2, null, uu5Var);
                } else {
                    xqeVarJ = xqeVar2;
                }
            } else {
                if (i5 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                    xqeVarJ = i53.J(6, 2, null, uu5Var);
                } else {
                    xqeVarJ = xqeVar2;
                }
            }
            uu5Var.s();
            float f3 = (((Configuration) uu5Var.k(st.a)).screenHeightDp * 0.9f) + 0.0f;
            z3g z3gVarS3 = c6e.S(28.0f);
            long j3 = ((pl8) uu5Var.k(sl8.a)).a.I;
            qj3 qj3Var3 = new qj3(b3);
            cz2 cz2VarN3 = ul8.N(109703440, new cn4(f3, cz2Var3, cz2Var, cz2Var2), uu5Var);
            int i11 = (i3 & 14) | 12582912;
            int i12 = i3 >> 6;
            qf2.a(et5Var, sr9Var4, xqeVarJ, j3, z3gVarS3, null, qj3Var3, cz2VarN3, uu5Var, i11 | (i12 & 112) | (i12 & 896), 32);
            sr9Var3 = sr9Var4;
            xqeVar3 = xqeVarJ;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            xqeVar3 = xqeVar2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t20(et5Var, cz2Var, cz2Var2, sr9Var3, xqeVar3, cz2Var3, i, i2);
        }
    }

    public static final void g(String str, String str2, ym4 ym4Var, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        Object obj;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        str2.getClass();
        gt5Var.getClass();
        uu5Var2.k0(-991722823);
        int i2 = (uu5Var2.g(str) ? 4 : 2) | i | (uu5Var2.g(str2) ? 32 : 16);
        if ((i & 384) == 0) {
            i2 |= uu5Var2.e(ym4Var == null ? -1 : ym4Var.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.i(gt5Var) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 4.0f, 0.0f, 16.0f, 5);
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            xj7 xj7VarH = bvc.h(uu5Var2, sr9VarF0, e00Var4, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.f, uu5Var2, (i3 & 14) | 1572864, 0, 131002);
            ayc.k(uu5Var2, ttf.p(pr9Var, 4.0f));
            r4h.b(str2, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var2, (i3 >> 3) & 14, 0, 131066);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
            if (ym4Var != null) {
                b3.r(12.0f, -1961080797, uu5Var2, uu5Var2, pr9Var);
                ym4 ym4Var2 = ym4.q;
                if (ym4Var == ym4Var2) {
                    ym4Var2 = ym4.t;
                }
                boolean zE = ((i3 & 7168) == 2048) | uu5Var2.e(ym4Var2.ordinal());
                Object objT = uu5Var2.T();
                if (zE || objT == a13.a) {
                    objT = new m12(gt5Var, ym4Var2, (byte) 19);
                    uu5Var2.t0(objT);
                }
                k(ym4Var2, (et5) objT, uu5Var2, 0);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1960863611);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            obj = pr9Var;
        } else {
            uu5Var2.b0();
            obj = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lz0((Object) str, (Object) str2, (Object) ym4Var, (qt5) gt5Var, obj, i, (byte) 2);
        }
    }

    public static final void h(String str, boolean z, gt5 gt5Var, sr9 sr9Var, String str2, boolean z2, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        gt5Var.getClass();
        uu5Var2.k0(-2094074025);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128) | 3072 | (uu5Var2.g(str2) ? 16384 : 8192) | (uu5Var2.h(z2) ? 131072 : 65536);
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(ttf.f(pr9Var, 1.0f), a);
            boolean z3 = ((i2 & 896) == 256) | ((i2 & 112) == 32);
            Object objT = uu5Var2.T();
            if (z3 || objT == a13.a) {
                objT = new sk((byte) 2, gt5Var, z);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarQ = ayc.q(sr9VarG, z2, null, null, (et5) objT, 14);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarQ);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z4 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            xj7 xj7VarH = bvc.h(uu5Var2, sr9VarF0, e00Var4, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            r4h.b(str, null, akd.n(uu5Var2).q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).j, uu5Var, (i2 & 14) | 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            if (str2 != null) {
                uu5Var2.i0(-1875912129);
                r4h.b(str2, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var, (i2 >> 12) & 14, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1875707963);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
            if (((Boolean) uu5Var2.k(n86.a)).booleanValue()) {
                uu5Var2.i0(450313827);
                lt4.g(z, gt5Var, null, z2, uu5Var2, ((i2 >> 3) & 126) | ((i2 >> 6) & 7168), 4);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(450435440);
                hoe.s(z, gt5Var, null, z2, h7e.K(akd.n(uu5Var2).b, akd.n(uu5Var2).a, 0L, 0L, uu5Var2, 65532), uu5Var, (i2 >> 3) & 57470, 76);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd(str, z, gt5Var, sr9Var2, str2, z2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0185  */
    /* JADX WARN: Code duplicated, block: B:103:0x0228  */
    /* JADX WARN: Code duplicated, block: B:106:0x0239  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0064  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:33:0x006f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0083  */
    /* JADX WARN: Code duplicated, block: B:41:0x008b  */
    /* JADX WARN: Code duplicated, block: B:42:0x008e  */
    /* JADX WARN: Code duplicated, block: B:46:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00be  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0104  */
    /* JADX WARN: Code duplicated, block: B:77:0x0108  */
    /* JADX WARN: Code duplicated, block: B:79:0x010c  */
    /* JADX WARN: Code duplicated, block: B:80:0x010f  */
    /* JADX WARN: Code duplicated, block: B:83:0x0114  */
    /* JADX WARN: Code duplicated, block: B:85:0x0118  */
    /* JADX WARN: Code duplicated, block: B:88:0x011e  */
    /* JADX WARN: Code duplicated, block: B:89:0x012b  */
    /* JADX WARN: Code duplicated, block: B:92:0x013c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0148  */
    /* JADX WARN: Code duplicated, block: B:96:0x0165 A[ADDED_TO_REGION] */
    public static final void i(final String str, final gt5 gt5Var, final String str2, sr9 sr9Var, boolean z, int i, int i2, boolean z2, String str3, et5 et5Var, uu5 uu5Var, final int i3, final int i4) {
        final boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        final boolean z4;
        int i10;
        int i11;
        int i12;
        String str4;
        int i13;
        int i14;
        int i15;
        int i16;
        boolean z5;
        final sr9 sr9Var2;
        final int i17;
        final et5 et5Var2;
        final int i18;
        final String str5;
        f0d f0dVarW;
        int i19;
        int i20;
        sr9 sr9Var3;
        et5 et5Var3;
        boolean z6;
        boolean z7;
        int i21;
        int i22;
        String str6;
        int i23;
        cz2 cz2Var;
        str.getClass();
        gt5Var.getClass();
        str2.getClass();
        uu5Var.k0(-546074949);
        int i24 = (uu5Var.g(str) ? 4 : 2) | i3 | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128);
        int i25 = i24 | 3072;
        int i26 = i4 & 16;
        if (i26 == 0) {
            if ((i3 & 24576) == 0) {
                z3 = z;
                i25 |= uu5Var.h(z3) ? 16384 : 8192;
            }
            i5 = i4 & 32;
            if (i5 != 0) {
                if ((196608 & i3) == 0) {
                    i6 = i;
                    if (uu5Var.e(i6)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i25 |= i7;
                }
                i8 = 524288 | i25;
                i9 = i4 & 128;
                if (i9 != 0) {
                    i11 = i25 | 13107200;
                    z4 = z2;
                } else {
                    z4 = z2;
                    if (uu5Var.h(z4)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i11 = i8 | i10;
                }
                i12 = i4 & 256;
                if (i12 != 0) {
                    if ((100663296 & i3) == 0) {
                        str4 = str3;
                        if (uu5Var.g(str4)) {
                            i13 = 67108864;
                        } else {
                            i13 = 33554432;
                        }
                        i11 |= i13;
                    }
                    i14 = i4 & 512;
                    if (i14 != 0) {
                        i15 = 805306368;
                    } else if (uu5Var.i(et5Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i16 = i11 | i15;
                    if ((i16 & 306783379) != 306783378) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (uu5Var.Y(i16 & 1, z5)) {
                        uu5Var.d0();
                        cz2 cz2VarN = null;
                        if ((i3 & 1) != 0 || uu5Var.D()) {
                            if (i26 != 0) {
                                z3 = true;
                            }
                            if (i5 != 0) {
                                i6 = 1;
                            }
                            if (z3) {
                                i19 = 1;
                            } else {
                                i19 = 4;
                            }
                            i20 = i16 & (-3670017);
                            if (i9 != 0) {
                                z4 = true;
                            }
                            if (i12 != 0) {
                                str4 = null;
                            }
                            sr9Var3 = pr9.q;
                            if (i14 != 0) {
                                z6 = z3;
                                z7 = z4;
                                i21 = i6;
                                i22 = i20;
                                str6 = str4;
                                i23 = i19;
                                et5Var3 = null;
                            } else {
                                et5Var3 = et5Var;
                                z6 = z3;
                                z7 = z4;
                                i21 = i6;
                                i22 = i20;
                                str6 = str4;
                                i23 = i19;
                            }
                        } else {
                            uu5Var.b0();
                            sr9Var3 = sr9Var;
                            i23 = i2;
                            et5Var3 = et5Var;
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i16 & (-3670017);
                            str6 = str4;
                        }
                        uu5Var.s();
                        if (str6 == null) {
                            uu5Var.i0(1218019134);
                            uu5Var.r(false);
                            cz2Var = null;
                        } else {
                            uu5Var.i0(1218019135);
                            cz2 cz2VarN2 = ul8.N(1388018543, new yk(str6, (byte) 17), uu5Var);
                            uu5Var.r(false);
                            cz2Var = cz2VarN2;
                        }
                        byte b2 = 12;
                        if (et5Var3 == null && z7 && str.length() > 0) {
                            uu5Var.i0(1218180056);
                            cz2VarN = ul8.N(1819347031, new a6(et5Var3, b2), uu5Var);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(1218601067);
                            uu5Var.r(false);
                        }
                        cz2 cz2Var2 = cz2VarN;
                        sr9 sr9VarF = ttf.f(sr9Var3, 1.0f);
                        zk4 zk4Var = sl8.a;
                        String str7 = str6;
                        boolean z8 = z6;
                        int i27 = i21;
                        int i28 = i23;
                        boolean z9 = z7;
                        wj7.n(str, gt5Var, sr9VarF, z9, null, null, ul8.N(-664022028, new yk(str2, (byte) 18), uu5Var), cz2Var2, cz2Var, null, null, null, z8, i28, i27, a, g.l(0L, 0L, 0L, 0L, ((pl8) uu5Var.k(zk4Var)).a.a, ((pl8) uu5Var.k(zk4Var)).a.B, 0L, uu5Var, 2147477503), uu5Var, (i22 & 14) | 12582912 | (i22 & 112) | ((i22 >> 12) & 7168), ((i22 << 9) & 29360128) | ((i22 << 12) & 1879048192), 48, 1177968);
                        et5Var2 = et5Var3;
                        sr9Var2 = sr9Var3;
                        z4 = z9;
                        z3 = z8;
                        i17 = i28;
                        i18 = i27;
                        str5 = str7;
                    } else {
                        uu5Var.b0();
                        sr9Var2 = sr9Var;
                        i17 = i2;
                        et5Var2 = et5Var;
                        i18 = i6;
                        str5 = str4;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: zm4
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                in4.i(str, gt5Var, str2, sr9Var2, z3, i18, i17, z4, str5, et5Var2, (uu5) obj, nal.K(i3 | 1), i4);
                                return woi.a;
                            }
                        };
                    }
                }
                i11 |= 100663296;
                str4 = str3;
                i14 = i4 & 512;
                if (i14 != 0) {
                    i15 = 805306368;
                } else if (uu5Var.i(et5Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i16 = i11 | i15;
                if ((i16 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (uu5Var.Y(i16 & 1, z5)) {
                    uu5Var.d0();
                    cz2 cz2VarN3 = null;
                    if ((i3 & 1) != 0) {
                        if (i26 != 0) {
                            z3 = true;
                        }
                        if (i5 != 0) {
                            i6 = 1;
                        }
                        if (z3) {
                            i19 = 1;
                        } else {
                            i19 = 4;
                        }
                        i20 = i16 & (-3670017);
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if (i12 != 0) {
                            str4 = null;
                        }
                        sr9Var3 = pr9.q;
                        if (i14 != 0) {
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                            et5Var3 = null;
                        } else {
                            et5Var3 = et5Var;
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                        }
                    } else {
                        if (i26 != 0) {
                            z3 = true;
                        }
                        if (i5 != 0) {
                            i6 = 1;
                        }
                        if (z3) {
                            i19 = 1;
                        } else {
                            i19 = 4;
                        }
                        i20 = i16 & (-3670017);
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if (i12 != 0) {
                            str4 = null;
                        }
                        sr9Var3 = pr9.q;
                        if (i14 != 0) {
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                            et5Var3 = null;
                        } else {
                            et5Var3 = et5Var;
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                        }
                    }
                    uu5Var.s();
                    if (str6 == null) {
                        uu5Var.i0(1218019134);
                        uu5Var.r(false);
                        cz2Var = null;
                    } else {
                        uu5Var.i0(1218019135);
                        cz2 cz2VarN4 = ul8.N(1388018543, new yk(str6, (byte) 17), uu5Var);
                        uu5Var.r(false);
                        cz2Var = cz2VarN4;
                    }
                    byte b3 = 12;
                    if (et5Var3 == null) {
                        uu5Var.i0(1218601067);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1218601067);
                        uu5Var.r(false);
                    }
                    cz2 cz2Var3 = cz2VarN3;
                    sr9 sr9VarF2 = ttf.f(sr9Var3, 1.0f);
                    zk4 zk4Var2 = sl8.a;
                    String str8 = str6;
                    boolean z10 = z6;
                    int i29 = i21;
                    int i210 = i23;
                    boolean z11 = z7;
                    wj7.n(str, gt5Var, sr9VarF2, z11, null, null, ul8.N(-664022028, new yk(str2, (byte) 18), uu5Var), cz2Var3, cz2Var, null, null, null, z10, i210, i29, a, g.l(0L, 0L, 0L, 0L, ((pl8) uu5Var.k(zk4Var2)).a.a, ((pl8) uu5Var.k(zk4Var2)).a.B, 0L, uu5Var, 2147477503), uu5Var, (i22 & 14) | 12582912 | (i22 & 112) | ((i22 >> 12) & 7168), ((i22 << 9) & 29360128) | ((i22 << 12) & 1879048192), 48, 1177968);
                    et5Var2 = et5Var3;
                    sr9Var2 = sr9Var3;
                    z4 = z11;
                    z3 = z10;
                    i17 = i210;
                    i18 = i29;
                    str5 = str8;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    i17 = i2;
                    et5Var2 = et5Var;
                    i18 = i6;
                    str5 = str4;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: zm4
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            in4.i(str, gt5Var, str2, sr9Var2, z3, i18, i17, z4, str5, et5Var2, (uu5) obj, nal.K(i3 | 1), i4);
                            return woi.a;
                        }
                    };
                }
            }
            i25 |= 196608;
            i6 = i;
            i8 = 524288 | i25;
            i9 = i4 & 128;
            if (i9 != 0) {
                i11 = i25 | 13107200;
                z4 = z2;
            } else {
                z4 = z2;
                if (uu5Var.h(z4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i11 = i8 | i10;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                if ((100663296 & i3) == 0) {
                    str4 = str3;
                    if (uu5Var.g(str4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i11 |= i13;
                }
                i14 = i4 & 512;
                if (i14 != 0) {
                    i15 = 805306368;
                } else if (uu5Var.i(et5Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i16 = i11 | i15;
                if ((i16 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (uu5Var.Y(i16 & 1, z5)) {
                    uu5Var.d0();
                    cz2 cz2VarN5 = null;
                    if ((i3 & 1) != 0) {
                        if (i26 != 0) {
                            z3 = true;
                        }
                        if (i5 != 0) {
                            i6 = 1;
                        }
                        if (z3) {
                            i19 = 1;
                        } else {
                            i19 = 4;
                        }
                        i20 = i16 & (-3670017);
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if (i12 != 0) {
                            str4 = null;
                        }
                        sr9Var3 = pr9.q;
                        if (i14 != 0) {
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                            et5Var3 = null;
                        } else {
                            et5Var3 = et5Var;
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                        }
                    } else {
                        if (i26 != 0) {
                            z3 = true;
                        }
                        if (i5 != 0) {
                            i6 = 1;
                        }
                        if (z3) {
                            i19 = 1;
                        } else {
                            i19 = 4;
                        }
                        i20 = i16 & (-3670017);
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if (i12 != 0) {
                            str4 = null;
                        }
                        sr9Var3 = pr9.q;
                        if (i14 != 0) {
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                            et5Var3 = null;
                        } else {
                            et5Var3 = et5Var;
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                        }
                    }
                    uu5Var.s();
                    if (str6 == null) {
                        uu5Var.i0(1218019134);
                        uu5Var.r(false);
                        cz2Var = null;
                    } else {
                        uu5Var.i0(1218019135);
                        cz2 cz2VarN6 = ul8.N(1388018543, new yk(str6, (byte) 17), uu5Var);
                        uu5Var.r(false);
                        cz2Var = cz2VarN6;
                    }
                    byte b4 = 12;
                    if (et5Var3 == null) {
                        uu5Var.i0(1218601067);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1218601067);
                        uu5Var.r(false);
                    }
                    cz2 cz2Var4 = cz2VarN5;
                    sr9 sr9VarF3 = ttf.f(sr9Var3, 1.0f);
                    zk4 zk4Var3 = sl8.a;
                    String str9 = str6;
                    boolean z12 = z6;
                    int i211 = i21;
                    int i212 = i23;
                    boolean z13 = z7;
                    wj7.n(str, gt5Var, sr9VarF3, z13, null, null, ul8.N(-664022028, new yk(str2, (byte) 18), uu5Var), cz2Var4, cz2Var, null, null, null, z12, i212, i211, a, g.l(0L, 0L, 0L, 0L, ((pl8) uu5Var.k(zk4Var3)).a.a, ((pl8) uu5Var.k(zk4Var3)).a.B, 0L, uu5Var, 2147477503), uu5Var, (i22 & 14) | 12582912 | (i22 & 112) | ((i22 >> 12) & 7168), ((i22 << 9) & 29360128) | ((i22 << 12) & 1879048192), 48, 1177968);
                    et5Var2 = et5Var3;
                    sr9Var2 = sr9Var3;
                    z4 = z13;
                    z3 = z12;
                    i17 = i212;
                    i18 = i211;
                    str5 = str9;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    i17 = i2;
                    et5Var2 = et5Var;
                    i18 = i6;
                    str5 = str4;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: zm4
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            in4.i(str, gt5Var, str2, sr9Var2, z3, i18, i17, z4, str5, et5Var2, (uu5) obj, nal.K(i3 | 1), i4);
                            return woi.a;
                        }
                    };
                }
            }
            i11 |= 100663296;
            str4 = str3;
            i14 = i4 & 512;
            if (i14 != 0) {
                i15 = 805306368;
            } else if (uu5Var.i(et5Var)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i16 = i11 | i15;
            if ((i16 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var.Y(i16 & 1, z5)) {
                uu5Var.d0();
                cz2 cz2VarN7 = null;
                if ((i3 & 1) != 0) {
                    if (i26 != 0) {
                        z3 = true;
                    }
                    if (i5 != 0) {
                        i6 = 1;
                    }
                    if (z3) {
                        i19 = 1;
                    } else {
                        i19 = 4;
                    }
                    i20 = i16 & (-3670017);
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    }
                    sr9Var3 = pr9.q;
                    if (i14 != 0) {
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                        et5Var3 = null;
                    } else {
                        et5Var3 = et5Var;
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                    }
                } else {
                    if (i26 != 0) {
                        z3 = true;
                    }
                    if (i5 != 0) {
                        i6 = 1;
                    }
                    if (z3) {
                        i19 = 1;
                    } else {
                        i19 = 4;
                    }
                    i20 = i16 & (-3670017);
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    }
                    sr9Var3 = pr9.q;
                    if (i14 != 0) {
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                        et5Var3 = null;
                    } else {
                        et5Var3 = et5Var;
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                    }
                }
                uu5Var.s();
                if (str6 == null) {
                    uu5Var.i0(1218019134);
                    uu5Var.r(false);
                    cz2Var = null;
                } else {
                    uu5Var.i0(1218019135);
                    cz2 cz2VarN8 = ul8.N(1388018543, new yk(str6, (byte) 17), uu5Var);
                    uu5Var.r(false);
                    cz2Var = cz2VarN8;
                }
                byte b5 = 12;
                if (et5Var3 == null) {
                    uu5Var.i0(1218601067);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1218601067);
                    uu5Var.r(false);
                }
                cz2 cz2Var5 = cz2VarN7;
                sr9 sr9VarF4 = ttf.f(sr9Var3, 1.0f);
                zk4 zk4Var4 = sl8.a;
                String str10 = str6;
                boolean z14 = z6;
                int i213 = i21;
                int i214 = i23;
                boolean z15 = z7;
                wj7.n(str, gt5Var, sr9VarF4, z15, null, null, ul8.N(-664022028, new yk(str2, (byte) 18), uu5Var), cz2Var5, cz2Var, null, null, null, z14, i214, i213, a, g.l(0L, 0L, 0L, 0L, ((pl8) uu5Var.k(zk4Var4)).a.a, ((pl8) uu5Var.k(zk4Var4)).a.B, 0L, uu5Var, 2147477503), uu5Var, (i22 & 14) | 12582912 | (i22 & 112) | ((i22 >> 12) & 7168), ((i22 << 9) & 29360128) | ((i22 << 12) & 1879048192), 48, 1177968);
                et5Var2 = et5Var3;
                sr9Var2 = sr9Var3;
                z4 = z15;
                z3 = z14;
                i17 = i214;
                i18 = i213;
                str5 = str10;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                i17 = i2;
                et5Var2 = et5Var;
                i18 = i6;
                str5 = str4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: zm4
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        in4.i(str, gt5Var, str2, sr9Var2, z3, i18, i17, z4, str5, et5Var2, (uu5) obj, nal.K(i3 | 1), i4);
                        return woi.a;
                    }
                };
            }
        }
        i25 = i24 | 27648;
        z3 = z;
        i5 = i4 & 32;
        if (i5 != 0) {
            if ((196608 & i3) == 0) {
                i6 = i;
                if (uu5Var.e(i6)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i25 |= i7;
            }
            i8 = 524288 | i25;
            i9 = i4 & 128;
            if (i9 != 0) {
                i11 = i25 | 13107200;
                z4 = z2;
            } else {
                z4 = z2;
                if (uu5Var.h(z4)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i11 = i8 | i10;
            }
            i12 = i4 & 256;
            if (i12 != 0) {
                if ((100663296 & i3) == 0) {
                    str4 = str3;
                    if (uu5Var.g(str4)) {
                        i13 = 67108864;
                    } else {
                        i13 = 33554432;
                    }
                    i11 |= i13;
                }
                i14 = i4 & 512;
                if (i14 != 0) {
                    i15 = 805306368;
                } else if (uu5Var.i(et5Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i16 = i11 | i15;
                if ((i16 & 306783379) != 306783378) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (uu5Var.Y(i16 & 1, z5)) {
                    uu5Var.d0();
                    cz2 cz2VarN9 = null;
                    if ((i3 & 1) != 0) {
                        if (i26 != 0) {
                            z3 = true;
                        }
                        if (i5 != 0) {
                            i6 = 1;
                        }
                        if (z3) {
                            i19 = 1;
                        } else {
                            i19 = 4;
                        }
                        i20 = i16 & (-3670017);
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if (i12 != 0) {
                            str4 = null;
                        }
                        sr9Var3 = pr9.q;
                        if (i14 != 0) {
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                            et5Var3 = null;
                        } else {
                            et5Var3 = et5Var;
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                        }
                    } else {
                        if (i26 != 0) {
                            z3 = true;
                        }
                        if (i5 != 0) {
                            i6 = 1;
                        }
                        if (z3) {
                            i19 = 1;
                        } else {
                            i19 = 4;
                        }
                        i20 = i16 & (-3670017);
                        if (i9 != 0) {
                            z4 = true;
                        }
                        if (i12 != 0) {
                            str4 = null;
                        }
                        sr9Var3 = pr9.q;
                        if (i14 != 0) {
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                            et5Var3 = null;
                        } else {
                            et5Var3 = et5Var;
                            z6 = z3;
                            z7 = z4;
                            i21 = i6;
                            i22 = i20;
                            str6 = str4;
                            i23 = i19;
                        }
                    }
                    uu5Var.s();
                    if (str6 == null) {
                        uu5Var.i0(1218019134);
                        uu5Var.r(false);
                        cz2Var = null;
                    } else {
                        uu5Var.i0(1218019135);
                        cz2 cz2VarN10 = ul8.N(1388018543, new yk(str6, (byte) 17), uu5Var);
                        uu5Var.r(false);
                        cz2Var = cz2VarN10;
                    }
                    byte b6 = 12;
                    if (et5Var3 == null) {
                        uu5Var.i0(1218601067);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(1218601067);
                        uu5Var.r(false);
                    }
                    cz2 cz2Var6 = cz2VarN9;
                    sr9 sr9VarF5 = ttf.f(sr9Var3, 1.0f);
                    zk4 zk4Var5 = sl8.a;
                    String str11 = str6;
                    boolean z16 = z6;
                    int i215 = i21;
                    int i216 = i23;
                    boolean z17 = z7;
                    wj7.n(str, gt5Var, sr9VarF5, z17, null, null, ul8.N(-664022028, new yk(str2, (byte) 18), uu5Var), cz2Var6, cz2Var, null, null, null, z16, i216, i215, a, g.l(0L, 0L, 0L, 0L, ((pl8) uu5Var.k(zk4Var5)).a.a, ((pl8) uu5Var.k(zk4Var5)).a.B, 0L, uu5Var, 2147477503), uu5Var, (i22 & 14) | 12582912 | (i22 & 112) | ((i22 >> 12) & 7168), ((i22 << 9) & 29360128) | ((i22 << 12) & 1879048192), 48, 1177968);
                    et5Var2 = et5Var3;
                    sr9Var2 = sr9Var3;
                    z4 = z17;
                    z3 = z16;
                    i17 = i216;
                    i18 = i215;
                    str5 = str11;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    i17 = i2;
                    et5Var2 = et5Var;
                    i18 = i6;
                    str5 = str4;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: zm4
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            in4.i(str, gt5Var, str2, sr9Var2, z3, i18, i17, z4, str5, et5Var2, (uu5) obj, nal.K(i3 | 1), i4);
                            return woi.a;
                        }
                    };
                }
            }
            i11 |= 100663296;
            str4 = str3;
            i14 = i4 & 512;
            if (i14 != 0) {
                i15 = 805306368;
            } else if (uu5Var.i(et5Var)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i16 = i11 | i15;
            if ((i16 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var.Y(i16 & 1, z5)) {
                uu5Var.d0();
                cz2 cz2VarN11 = null;
                if ((i3 & 1) != 0) {
                    if (i26 != 0) {
                        z3 = true;
                    }
                    if (i5 != 0) {
                        i6 = 1;
                    }
                    if (z3) {
                        i19 = 1;
                    } else {
                        i19 = 4;
                    }
                    i20 = i16 & (-3670017);
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    }
                    sr9Var3 = pr9.q;
                    if (i14 != 0) {
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                        et5Var3 = null;
                    } else {
                        et5Var3 = et5Var;
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                    }
                } else {
                    if (i26 != 0) {
                        z3 = true;
                    }
                    if (i5 != 0) {
                        i6 = 1;
                    }
                    if (z3) {
                        i19 = 1;
                    } else {
                        i19 = 4;
                    }
                    i20 = i16 & (-3670017);
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    }
                    sr9Var3 = pr9.q;
                    if (i14 != 0) {
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                        et5Var3 = null;
                    } else {
                        et5Var3 = et5Var;
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                    }
                }
                uu5Var.s();
                if (str6 == null) {
                    uu5Var.i0(1218019134);
                    uu5Var.r(false);
                    cz2Var = null;
                } else {
                    uu5Var.i0(1218019135);
                    cz2 cz2VarN12 = ul8.N(1388018543, new yk(str6, (byte) 17), uu5Var);
                    uu5Var.r(false);
                    cz2Var = cz2VarN12;
                }
                byte b7 = 12;
                if (et5Var3 == null) {
                    uu5Var.i0(1218601067);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1218601067);
                    uu5Var.r(false);
                }
                cz2 cz2Var7 = cz2VarN11;
                sr9 sr9VarF6 = ttf.f(sr9Var3, 1.0f);
                zk4 zk4Var6 = sl8.a;
                String str12 = str6;
                boolean z18 = z6;
                int i217 = i21;
                int i218 = i23;
                boolean z19 = z7;
                wj7.n(str, gt5Var, sr9VarF6, z19, null, null, ul8.N(-664022028, new yk(str2, (byte) 18), uu5Var), cz2Var7, cz2Var, null, null, null, z18, i218, i217, a, g.l(0L, 0L, 0L, 0L, ((pl8) uu5Var.k(zk4Var6)).a.a, ((pl8) uu5Var.k(zk4Var6)).a.B, 0L, uu5Var, 2147477503), uu5Var, (i22 & 14) | 12582912 | (i22 & 112) | ((i22 >> 12) & 7168), ((i22 << 9) & 29360128) | ((i22 << 12) & 1879048192), 48, 1177968);
                et5Var2 = et5Var3;
                sr9Var2 = sr9Var3;
                z4 = z19;
                z3 = z18;
                i17 = i218;
                i18 = i217;
                str5 = str12;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                i17 = i2;
                et5Var2 = et5Var;
                i18 = i6;
                str5 = str4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: zm4
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        in4.i(str, gt5Var, str2, sr9Var2, z3, i18, i17, z4, str5, et5Var2, (uu5) obj, nal.K(i3 | 1), i4);
                        return woi.a;
                    }
                };
            }
        }
        i25 |= 196608;
        i6 = i;
        i8 = 524288 | i25;
        i9 = i4 & 128;
        if (i9 != 0) {
            i11 = i25 | 13107200;
            z4 = z2;
        } else {
            z4 = z2;
            if (uu5Var.h(z4)) {
                i10 = 8388608;
            } else {
                i10 = 4194304;
            }
            i11 = i8 | i10;
        }
        i12 = i4 & 256;
        if (i12 != 0) {
            if ((100663296 & i3) == 0) {
                str4 = str3;
                if (uu5Var.g(str4)) {
                    i13 = 67108864;
                } else {
                    i13 = 33554432;
                }
                i11 |= i13;
            }
            i14 = i4 & 512;
            if (i14 != 0) {
                i15 = 805306368;
            } else if (uu5Var.i(et5Var)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i16 = i11 | i15;
            if ((i16 & 306783379) != 306783378) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var.Y(i16 & 1, z5)) {
                uu5Var.d0();
                cz2 cz2VarN13 = null;
                if ((i3 & 1) != 0) {
                    if (i26 != 0) {
                        z3 = true;
                    }
                    if (i5 != 0) {
                        i6 = 1;
                    }
                    if (z3) {
                        i19 = 1;
                    } else {
                        i19 = 4;
                    }
                    i20 = i16 & (-3670017);
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    }
                    sr9Var3 = pr9.q;
                    if (i14 != 0) {
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                        et5Var3 = null;
                    } else {
                        et5Var3 = et5Var;
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                    }
                } else {
                    if (i26 != 0) {
                        z3 = true;
                    }
                    if (i5 != 0) {
                        i6 = 1;
                    }
                    if (z3) {
                        i19 = 1;
                    } else {
                        i19 = 4;
                    }
                    i20 = i16 & (-3670017);
                    if (i9 != 0) {
                        z4 = true;
                    }
                    if (i12 != 0) {
                        str4 = null;
                    }
                    sr9Var3 = pr9.q;
                    if (i14 != 0) {
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                        et5Var3 = null;
                    } else {
                        et5Var3 = et5Var;
                        z6 = z3;
                        z7 = z4;
                        i21 = i6;
                        i22 = i20;
                        str6 = str4;
                        i23 = i19;
                    }
                }
                uu5Var.s();
                if (str6 == null) {
                    uu5Var.i0(1218019134);
                    uu5Var.r(false);
                    cz2Var = null;
                } else {
                    uu5Var.i0(1218019135);
                    cz2 cz2VarN14 = ul8.N(1388018543, new yk(str6, (byte) 17), uu5Var);
                    uu5Var.r(false);
                    cz2Var = cz2VarN14;
                }
                byte b8 = 12;
                if (et5Var3 == null) {
                    uu5Var.i0(1218601067);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1218601067);
                    uu5Var.r(false);
                }
                cz2 cz2Var8 = cz2VarN13;
                sr9 sr9VarF7 = ttf.f(sr9Var3, 1.0f);
                zk4 zk4Var7 = sl8.a;
                String str13 = str6;
                boolean z110 = z6;
                int i219 = i21;
                int i2110 = i23;
                boolean z111 = z7;
                wj7.n(str, gt5Var, sr9VarF7, z111, null, null, ul8.N(-664022028, new yk(str2, (byte) 18), uu5Var), cz2Var8, cz2Var, null, null, null, z110, i2110, i219, a, g.l(0L, 0L, 0L, 0L, ((pl8) uu5Var.k(zk4Var7)).a.a, ((pl8) uu5Var.k(zk4Var7)).a.B, 0L, uu5Var, 2147477503), uu5Var, (i22 & 14) | 12582912 | (i22 & 112) | ((i22 >> 12) & 7168), ((i22 << 9) & 29360128) | ((i22 << 12) & 1879048192), 48, 1177968);
                et5Var2 = et5Var3;
                sr9Var2 = sr9Var3;
                z4 = z111;
                z3 = z110;
                i17 = i2110;
                i18 = i219;
                str5 = str13;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                i17 = i2;
                et5Var2 = et5Var;
                i18 = i6;
                str5 = str4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: zm4
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        in4.i(str, gt5Var, str2, sr9Var2, z3, i18, i17, z4, str5, et5Var2, (uu5) obj, nal.K(i3 | 1), i4);
                        return woi.a;
                    }
                };
            }
        }
        i11 |= 100663296;
        str4 = str3;
        i14 = i4 & 512;
        if (i14 != 0) {
            i15 = 805306368;
        } else if (uu5Var.i(et5Var)) {
            i15 = 536870912;
        } else {
            i15 = 268435456;
        }
        i16 = i11 | i15;
        if ((i16 & 306783379) != 306783378) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (uu5Var.Y(i16 & 1, z5)) {
            uu5Var.d0();
            cz2 cz2VarN15 = null;
            if ((i3 & 1) != 0) {
                if (i26 != 0) {
                    z3 = true;
                }
                if (i5 != 0) {
                    i6 = 1;
                }
                if (z3) {
                    i19 = 1;
                } else {
                    i19 = 4;
                }
                i20 = i16 & (-3670017);
                if (i9 != 0) {
                    z4 = true;
                }
                if (i12 != 0) {
                    str4 = null;
                }
                sr9Var3 = pr9.q;
                if (i14 != 0) {
                    z6 = z3;
                    z7 = z4;
                    i21 = i6;
                    i22 = i20;
                    str6 = str4;
                    i23 = i19;
                    et5Var3 = null;
                } else {
                    et5Var3 = et5Var;
                    z6 = z3;
                    z7 = z4;
                    i21 = i6;
                    i22 = i20;
                    str6 = str4;
                    i23 = i19;
                }
            } else {
                if (i26 != 0) {
                    z3 = true;
                }
                if (i5 != 0) {
                    i6 = 1;
                }
                if (z3) {
                    i19 = 1;
                } else {
                    i19 = 4;
                }
                i20 = i16 & (-3670017);
                if (i9 != 0) {
                    z4 = true;
                }
                if (i12 != 0) {
                    str4 = null;
                }
                sr9Var3 = pr9.q;
                if (i14 != 0) {
                    z6 = z3;
                    z7 = z4;
                    i21 = i6;
                    i22 = i20;
                    str6 = str4;
                    i23 = i19;
                    et5Var3 = null;
                } else {
                    et5Var3 = et5Var;
                    z6 = z3;
                    z7 = z4;
                    i21 = i6;
                    i22 = i20;
                    str6 = str4;
                    i23 = i19;
                }
            }
            uu5Var.s();
            if (str6 == null) {
                uu5Var.i0(1218019134);
                uu5Var.r(false);
                cz2Var = null;
            } else {
                uu5Var.i0(1218019135);
                cz2 cz2VarN16 = ul8.N(1388018543, new yk(str6, (byte) 17), uu5Var);
                uu5Var.r(false);
                cz2Var = cz2VarN16;
            }
            byte b9 = 12;
            if (et5Var3 == null) {
                uu5Var.i0(1218601067);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1218601067);
                uu5Var.r(false);
            }
            cz2 cz2Var9 = cz2VarN15;
            sr9 sr9VarF8 = ttf.f(sr9Var3, 1.0f);
            zk4 zk4Var8 = sl8.a;
            String str14 = str6;
            boolean z112 = z6;
            int i2111 = i21;
            int i2112 = i23;
            boolean z113 = z7;
            wj7.n(str, gt5Var, sr9VarF8, z113, null, null, ul8.N(-664022028, new yk(str2, (byte) 18), uu5Var), cz2Var9, cz2Var, null, null, null, z112, i2112, i2111, a, g.l(0L, 0L, 0L, 0L, ((pl8) uu5Var.k(zk4Var8)).a.a, ((pl8) uu5Var.k(zk4Var8)).a.B, 0L, uu5Var, 2147477503), uu5Var, (i22 & 14) | 12582912 | (i22 & 112) | ((i22 >> 12) & 7168), ((i22 << 9) & 29360128) | ((i22 << 12) & 1879048192), 48, 1177968);
            et5Var2 = et5Var3;
            sr9Var2 = sr9Var3;
            z4 = z113;
            z3 = z112;
            i17 = i2112;
            i18 = i2111;
            str5 = str14;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            i17 = i2;
            et5Var2 = et5Var;
            i18 = i6;
            str5 = str4;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: zm4
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    in4.i(str, gt5Var, str2, sr9Var2, z3, i18, i17, z4, str5, et5Var2, (uu5) obj, nal.K(i3 | 1), i4);
                    return woi.a;
                }
            };
        }
    }

    public static final void j(final String str, final String str2, final ti2 ti2Var, final float f, final float f2, ArrayList arrayList, final ut5 ut5Var, sr9 sr9Var, uu5 uu5Var, final int i) {
        ArrayList arrayList2;
        final sr9 sr9Var2;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        str2.getClass();
        ut5Var.getClass();
        uu5Var2.k0(-1038568925);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.g(ti2Var) ? 256 : 128) | (uu5Var2.d(f) ? 2048 : 1024) | (uu5Var2.d(f2) ? 16384 : 8192) | (uu5Var2.g(arrayList) ? 131072 : 65536) | (uu5Var2.i(ut5Var) ? 1048576 : 524288) | 12582912;
        if (uu5Var2.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            boolean z = ((i2 & 7168) == 2048) | ((i2 & 57344) == 16384);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = tl8.B(new ti2(f, f2));
                uu5Var2.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, new xj7(1.0f, true), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.i, uu5Var, (i2 & 14) | 1572864, 0, 131004);
            r4h.b(str2, null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, ((i2 >> 3) & 14) | 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            ti2 ti2Var2 = (ti2) e4aVar.getValue();
            boolean zG = uu5Var2.g(e4aVar);
            Object objT2 = uu5Var2.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new vj3(e4aVar, (byte) 9);
                uu5Var2.t0(objT2);
            }
            gt5 gt5Var = (gt5) objT2;
            boolean zG2 = ((i2 & 3670016) == 1048576) | uu5Var2.g(e4aVar);
            Object objT3 = uu5Var2.T();
            if (zG2 || objT3 == jy1Var) {
                objT3 = new fn4(ut5Var, e4aVar, (byte) 0);
                uu5Var2.t0(objT3);
            }
            uuf.a(ti2Var2, gt5Var, null, false, ti2Var, (et5) objT3, null, uu5Var2, (i2 << 6) & 57344);
            sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA2 = uhd.a(jn4.g, xe8.D, uu5Var2, 6);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            uu5Var2.i0(-936915174);
            int size = arrayList.size();
            int i3 = 0;
            while (true) {
                arrayList2 = arrayList;
                if (i3 >= size) {
                    break;
                }
                String str3 = (String) arrayList2.get(i3);
                zk4 zk4Var2 = sl8.a;
                r4h.b(str3, null, ((pl8) uu5Var2.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.o, uu5Var, 0, 0, 131066);
                i3++;
                uu5Var2 = uu5Var;
            }
            lra.x(uu5Var2, false, true, true);
            sr9Var2 = pr9Var;
        } else {
            arrayList2 = arrayList;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final ArrayList arrayList3 = arrayList2;
            f0dVarW.d = new ut5(str, str2, ti2Var, f, f2, arrayList3, ut5Var, sr9Var2, i) { // from class: gn4
                public final /* synthetic */ String q;
                public final /* synthetic */ String t;
                public final /* synthetic */ ti2 u;
                public final /* synthetic */ float v;
                public final /* synthetic */ float w;
                public final /* synthetic */ ArrayList x;
                public final /* synthetic */ ut5 y;
                public final /* synthetic */ sr9 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    in4.j(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void k(ym4 ym4Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1429437308);
        int i2 = i | (uu5Var.e(ym4Var.ordinal()) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            gjg.c(et5Var, null, false, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qf2.g(wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r), uu5Var), 0L, 0.0f, 0.0f, null, null, ul8.N(-1391835953, new f6(ym4Var, (byte) 27), uu5Var), uu5Var, (i2 >> 3) & 14, 998);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(ym4Var, et5Var, i, (byte) 1);
        }
    }

    public static final void l(List list, List list2, gt5 gt5Var, String str, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        String strE0;
        String str2;
        Object next;
        String str3;
        list.getClass();
        list2.getClass();
        gt5Var.getClass();
        str.getClass();
        uu5Var.k0(-1781127303);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.g(list2) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.g(str) ? 2048 : 1024) | 24576;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            ArrayList arrayList = new ArrayList(rl2.t0(list2, 10));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                String str4 = (String) it.next();
                Iterator it2 = list.iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!e77.i(((k3b) next).q, str4));
                k3b k3bVar = (k3b) next;
                if (k3bVar != null && (str3 = (String) k3bVar.t) != null) {
                    str4 = str3;
                }
                arrayList.add(str4);
            }
            if (arrayList.isEmpty()) {
                uu5Var.i0(2028623745);
                uu5Var.r(false);
                str2 = str;
            } else {
                if (arrayList.size() <= 2) {
                    uu5Var.i0(2028625771);
                    uu5Var.r(false);
                    strE0 = ql2.R0(arrayList, ", ", null, null, null, 62);
                } else {
                    uu5Var.i0(2028627055);
                    strE0 = ual.e0(R.string.editor_selection_more, new Object[]{ql2.R0(ql2.q1(arrayList, 2), ", ", null, null, null, 62), Integer.valueOf(arrayList.size() - 2)}, uu5Var);
                    uu5Var.r(false);
                }
                str2 = strE0;
            }
            boolean z = !arrayList.isEmpty();
            cz2 cz2VarN = ul8.N(709258917, new vb((Object) list, (Object) list2, (Object) gt5Var, (byte) 5), uu5Var);
            sr9Var2 = pr9.q;
            b(str2, sr9Var2, z, false, cz2VarN, uu5Var, 24624, 8);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(list, list2, gt5Var, str, sr9Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r22v0, types: [uu5] */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r9v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v3, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8 */
    public static final void m(final List list, final Object obj, final gt5 gt5Var, sr9 sr9Var, boolean z, List list2, uu5 uu5Var, final int i, final int i2) {
        boolean z2;
        int i3;
        List list3;
        int i4;
        final sr9 sr9Var2;
        final List list4;
        final boolean z3;
        ?? r9;
        long jG;
        uu5 uu5Var2 = uu5Var;
        gt5Var.getClass();
        uu5Var2.k0(-860551128);
        int i5 = i | (uu5Var2.g(list) ? 4 : 2) | (uu5Var2.g(obj) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128);
        int i6 = i5 | 3072;
        int i7 = i2 & 16;
        if (i7 != 0) {
            i3 = i5 | 27648;
            z2 = z;
        } else {
            z2 = z;
            i3 = i6 | (uu5Var2.h(z2) ? 16384 : 8192);
        }
        int i8 = i2 & 32;
        if (i8 != 0) {
            i4 = i3 | 196608;
            list3 = list2;
        } else {
            list3 = list2;
            i4 = i3 | (uu5Var2.g(list3) ? 131072 : 65536);
        }
        int i9 = i4;
        ?? r12 = 0;
        boolean z4 = true;
        if (uu5Var2.Y(i9 & 1, (74899 & i9) != 74898)) {
            boolean z5 = i7 != 0 ? true : z2;
            List list5 = i8 != 0 ? null : list3;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var2, 6);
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
            Iterator itP = b3.p(uu5Var2, sr9VarF0, akd.w, 1672695745, list);
            ?? r10 = uu5Var2;
            while (itP.hasNext()) {
                k3b k3bVar = (k3b) itP.next();
                Object obj2 = k3bVar.q;
                String str = (String) k3bVar.t;
                boolean zI = e77.i(obj2, obj);
                z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                if (zI) {
                    r10.i0(-924753710);
                    jG = ((hc2) r10.k(p6h.g)).j;
                    r10.r(r12);
                } else {
                    r10.i0(-924672273);
                    jG = qf2.g(wl2.c(0.5f, ((pl8) r10.k(sl8.a)).a.r), r10);
                    r10.r(r12);
                }
                long j = jG;
                xj7 xj7Var = new xj7(1.0f, z4);
                int i10 = ((i9 & 896) == 256 ? z4 : r12) | (r10.i(obj2) ? 1 : 0);
                Object objT = r10.T();
                if (i10 != 0 || objT == a13.a) {
                    objT = new an4(r12, gt5Var, obj2);
                    r10.t0(objT);
                }
                int i11 = (i9 >> 6) & 896;
                int i12 = i9;
                boolean z6 = z5;
                ?? r22 = r10;
                gjg.c((et5) objT, xj7Var, z6, z3gVar, j, 0L, 0.0f, 0.0f, null, null, ul8.N(1114254522, new ob(zI, (Object) list5, (Object) list, (Object) str, obj2, (byte) 11), r10), r22, i11, 992);
                pr9Var = pr9Var;
                z4 = z4;
                r12 = r12 == true ? 1 : 0;
                z5 = z6;
                r10 = r22;
                i9 = i12;
            }
            r10.r(r12);
            r10.r(z4);
            sr9Var2 = pr9Var;
            list4 = list5;
            z3 = z5;
            r9 = r10;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            list4 = list3;
            z3 = z2;
            r9 = uu5Var2;
        }
        f0d f0dVarW = r9.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(list, obj, gt5Var, sr9Var2, z3, list4, i, i2) { // from class: bn4
                public final /* synthetic */ List q;
                public final /* synthetic */ Object t;
                public final /* synthetic */ gt5 u;
                public final /* synthetic */ sr9 v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ List x;
                public final /* synthetic */ byte y;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.y = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(1);
                    in4.m(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj3, iK, this.y);
                    return woi.a;
                }
            };
        }
    }

    public static final void n(ArrayList arrayList, gt5 gt5Var, String str, gt5 gt5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        Object obj;
        boolean z;
        String str2;
        gt5Var.getClass();
        gt5Var2.getClass();
        uu5Var.k0(1433123349);
        int i2 = i | (uu5Var.g(arrayList) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(str) ? 256 : 128) | (uu5Var.i(gt5Var2) ? 2048 : 1024) | 24576;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            int size = arrayList.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = arrayList.get(i3);
                    i3++;
                }
            } while (!((Boolean) gt5Var.j(obj)).booleanValue());
            fqc fqcVar = (fqc) obj;
            if (fqcVar != null && (str = fqcVar.a) != null) {
                str2 = str;
                z = false;
            } else if (str == null) {
                String str3 = ((fqc) ql2.K0(arrayList)).a;
                str2 = str3;
                z = false;
            } else {
                z = false;
                str2 = str;
            }
            boolean z2 = (e77.i(fqcVar, ql2.K0(arrayList)) || (fqcVar == null && str == null)) ? z : true;
            cz2 cz2VarN = ul8.N(2049248873, new og0(arrayList, fqcVar, str, gt5Var2, (byte) 2), uu5Var);
            pr9 pr9Var = pr9.q;
            b(str2, pr9Var, z2, false, cz2VarN, uu5Var, 24624, 8);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(arrayList, gt5Var, str, gt5Var2, sr9Var2, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(ArrayList arrayList, Object obj, gt5 gt5Var, sr9 sr9Var, boolean z, uu5 uu5Var, int i, int i2) {
        boolean z2;
        int i3;
        sr9 sr9Var2;
        boolean z3;
        boolean z4;
        int i4;
        Object obj2;
        String str;
        boolean z5;
        gt5Var.getClass();
        uu5Var.k0(-1921227036);
        byte b2 = 4;
        int i5 = i | (uu5Var.g(arrayList) ? 4 : 2) | (uu5Var.g(obj) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        int i6 = i5 | 24576;
        int i7 = i2 & 32;
        if (i7 != 0) {
            i3 = i5 | 221184;
            z2 = z;
        } else {
            z2 = z;
            i3 = i6 | (uu5Var.h(z2) ? 131072 : 65536);
        }
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            if (i7 != 0) {
                i4 = 0;
                z4 = true;
            } else {
                z4 = z2;
                i4 = 0;
            }
            int size = arrayList.size();
            int i8 = i4;
            do {
                if (i8 >= size) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = arrayList.get(i8);
                    i8++;
                }
            } while (!e77.i(((k3b) obj2).q, obj));
            k3b k3bVar = (k3b) obj2;
            String str2 = k3bVar != null ? (String) k3bVar.t : null;
            if (str2 == null) {
                str = (String) ((k3b) ql2.K0(arrayList)).t;
                z5 = i4;
            } else {
                str = str2;
                z5 = 1;
            }
            pr9 pr9Var = pr9.q;
            b(str, pr9Var, z5, z4, ul8.N(-1204976, new vb(obj, gt5Var, arrayList, b2), uu5Var), uu5Var, 24624 | ((i3 >> 6) & 7168), 0);
            sr9Var2 = pr9Var;
            z3 = z4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z3 = z2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vr3(arrayList, obj, gt5Var, sr9Var2, z3, i, i2, (byte) 1);
        }
    }
}
