package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class up4 {
    public static final zk4 a = new zk4(new np2((byte) 19), (byte) 1);

    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:54:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0143  */
    /* JADX WARN: Code duplicated, block: B:59:0x014e  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    public static final void a(String str, float f, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        sr9 sr9Var2;
        int i3;
        cz2 cz2Var2;
        boolean z;
        sr9 sr9Var3;
        cz2 cz2Var3;
        f0d f0dVarW;
        sr9 sr9Var4;
        cz2 cz2Var4;
        Object objT;
        Object obj;
        Object obj2;
        Object objT2;
        str.getClass();
        uu5Var.k0(-548196640);
        int i4 = (uu5Var.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i4 |= uu5Var.d(f) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i3 = i4 | (uu5Var.g(sr9Var2) ? 256 : 128);
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                cz2Var2 = cz2Var;
                i3 |= uu5Var.i(cz2Var2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                if (i5 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i6 != 0) {
                    cz2Var4 = null;
                } else {
                    cz2Var4 = cz2Var2;
                }
                objT = uu5Var.T();
                obj = a13.a;
                obj2 = objT;
                if (objT == obj) {
                    f4a f4aVar = new f4a(Boolean.FALSE);
                    f4aVar.b0(Boolean.TRUE);
                    uu5Var.t0(f4aVar);
                    obj2 = f4aVar;
                }
                f4a f4aVar2 = (f4a) obj2;
                sr9 sr9VarJ0 = leg.J0(ttf.d(sr9Var4, 1.0f), 0.0f, f, 0.0f, 0.0f, 13);
                wa9 wa9VarC = tn1.c(xe8.y, false);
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
                tl8.P(akd.y, uu5Var, wa9VarC);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                wr4 wr4VarF = qr4.f(ayc.o0(300, 100, null, 4), 0.0f, 2);
                x3g x3gVarE0 = ayc.e0(1.0f, 400.0f, null, 4);
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    objT2 = new d24((byte) 21);
                    uu5Var.t0(objT2);
                }
                ul8.c(f4aVar2, null, wr4VarF.a(qr4.n(x3gVarE0, (gt5) objT2)), null, null, ul8.N(566441534, new nb(str, cz2Var4, (byte) 22), uu5Var), uu5Var, 196608, 26);
                uu5Var.r(true);
                sr9Var3 = sr9Var4;
                cz2Var3 = cz2Var4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                cz2Var3 = cz2Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new yo2(str, f, sr9Var3, cz2Var3, i, i2);
            }
        }
        i3 |= 3072;
        cz2Var2 = cz2Var;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            if (i5 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i6 != 0) {
                cz2Var4 = null;
            } else {
                cz2Var4 = cz2Var2;
            }
            objT = uu5Var.T();
            obj = a13.a;
            obj2 = objT;
            if (objT == obj) {
                f4a f4aVar3 = new f4a(Boolean.FALSE);
                f4aVar3.b0(Boolean.TRUE);
                uu5Var.t0(f4aVar3);
                obj2 = f4aVar3;
            }
            f4a f4aVar4 = (f4a) obj2;
            sr9 sr9VarJ1 = leg.J0(ttf.d(sr9Var4, 1.0f), 0.0f, f, 0.0f, 0.0f, 13);
            wa9 wa9VarC2 = tn1.c(xe8.y, false);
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
            tl8.P(akd.y, uu5Var, wa9VarC2);
            tl8.P(akd.x, uu5Var, scbVarM2);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            wr4 wr4VarF2 = qr4.f(ayc.o0(300, 100, null, 4), 0.0f, 2);
            x3g x3gVarE1 = ayc.e0(1.0f, 400.0f, null, 4);
            objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = new d24((byte) 21);
                uu5Var.t0(objT2);
            }
            ul8.c(f4aVar4, null, wr4VarF2.a(qr4.n(x3gVarE1, (gt5) objT2)), null, null, ul8.N(566441534, new nb(str, cz2Var4, (byte) 22), uu5Var), uu5Var, 196608, 26);
            uu5Var.r(true);
            sr9Var3 = sr9Var4;
            cz2Var3 = cz2Var4;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            cz2Var3 = cz2Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yo2(str, f, sr9Var3, cz2Var3, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0054  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0063  */
    /* JADX WARN: Code duplicated, block: B:35:0x009e A[ORIG_RETURN, RETURN] */
    public static final void b(int i, int i2, uu5 uu5Var, String str) {
        String strD0;
        f0d f0dVarW;
        c11 c11Var;
        et5 et5Var;
        uu5Var.k0(-1791361281);
        byte b = 4;
        int i3 = (((i2 & 1) == 0 && uu5Var.g(str)) ? 4 : 2) | i;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                if ((i2 & 1) != 0) {
                    strD0 = ual.d0(R.string.empty_find_something, uu5Var);
                }
                uu5Var.s();
                et5Var = (et5) uu5Var.k(a);
                if (et5Var == null) {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        return;
                    } else {
                        c11Var = new c11(strD0, i, i2, (byte) 3);
                    }
                } else {
                    ayc.k(uu5Var, ttf.h(pr9.q, 16.0f));
                    rpe.l(et5Var, null, false, null, null, null, qr1.d(), ul8.N(545134957, new df2(strD0, (byte) 5), uu5Var), uu5Var, 805306368, 382);
                }
                f0dVarW.d = c11Var;
            }
            uu5Var.b0();
            int i4 = i2 & 1;
            strD0 = str;
            uu5Var.s();
            et5Var = (et5) uu5Var.k(a);
            if (et5Var == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    return;
                } else {
                    c11Var = new c11(strD0, i, i2, (byte) 3);
                }
            } else {
                ayc.k(uu5Var, ttf.h(pr9.q, 16.0f));
                rpe.l(et5Var, null, false, null, null, null, qr1.d(), ul8.N(545134957, new df2(strD0, (byte) 5), uu5Var), uu5Var, 805306368, 382);
            }
            f0dVarW.d = c11Var;
        }
        uu5Var.b0();
        strD0 = str;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            c11Var = new c11(strD0, i, i2, b);
            f0dVarW.d = c11Var;
        }
    }
}
