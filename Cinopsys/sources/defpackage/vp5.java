package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class vp5 {
    public static final long a = qt.D(8);
    public static final long b = qt.D(4);
    public static final long c = qt.D(4);
    public static final fw4 d = new fw4((byte) 28);
    public static final fw4 e = new fw4((byte) 29);
    public static final zk4 f = new zk4(new rm5((byte) 1), (byte) 0);

    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x0077  */
    /* JADX WARN: Code duplicated, block: B:48:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0083  */
    /* JADX WARN: Code duplicated, block: B:52:0x0100  */
    /* JADX WARN: Code duplicated, block: B:55:0x010a  */
    /* JADX WARN: Code duplicated, block: B:57:? A[RETURN, SYNTHETIC] */
    public static final void a(ued uedVar, y68 y68Var, List list, int i, cz2 cz2Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        int i5;
        boolean z;
        int i6;
        f0d f0dVarW;
        int i7;
        int i8;
        uu5Var.k0(991783985);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(uedVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.e(y68Var.ordinal()) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.i(list) ? 256 : 128;
        }
        int i9 = i3 & 4;
        if (i9 == 0) {
            if ((i2 & 3072) == 0) {
                i5 = i;
                i4 |= uu5Var.e(i5) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i4 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i4 & 1, z)) {
                if (i9 != 0) {
                    i7 = 0;
                } else {
                    i7 = i5;
                }
                u58 u58Var = hfd.c(hfd.b(uedVar, uu5Var)).c;
                u58Var.getClass();
                w04 w04Var = (w04) uu5Var.k(x13.e);
                e6h e6hVar = u58Var.a;
                e6hVar.getClass();
                float fN = w04Var.N(e6hVar.a);
                e6h e6hVar2 = u58Var.b;
                e6hVar2.getClass();
                float fN2 = w04Var.N(e6hVar2.a);
                e6h e6hVar3 = u58Var.c;
                e6hVar3.getClass();
                float fN3 = w04Var.N(e6hVar3.a);
                int iIntValue = ((Number) uu5Var.k(f)).intValue();
                b(list.size(), fN3, leg.M(fN, 0.0f, fN2, 0.0f, 10), ul8.N(936007618, new op5(y68Var, u58Var, uedVar, iIntValue, i7), uu5Var), ul8.N(1128938819, new pp5(uedVar, u58Var, iIntValue, cz2Var, list), uu5Var), uu5Var, 27648);
                i6 = i7;
            } else {
                uu5Var.b0();
                i6 = i5;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qg2(uedVar, y68Var, list, i6, cz2Var, i2, i3);
            }
        }
        i4 |= 3072;
        i5 = i;
        if ((i2 & 24576) == 0) {
            if (uu5Var.i(cz2Var)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i4 |= i8;
        }
        if ((i4 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i4 & 1, z)) {
            if (i9 != 0) {
                i7 = 0;
            } else {
                i7 = i5;
            }
            u58 u58Var2 = hfd.c(hfd.b(uedVar, uu5Var)).c;
            u58Var2.getClass();
            w04 w04Var2 = (w04) uu5Var.k(x13.e);
            e6h e6hVar4 = u58Var2.a;
            e6hVar4.getClass();
            float fN4 = w04Var2.N(e6hVar4.a);
            e6h e6hVar5 = u58Var2.b;
            e6hVar5.getClass();
            float fN5 = w04Var2.N(e6hVar5.a);
            e6h e6hVar6 = u58Var2.c;
            e6hVar6.getClass();
            float fN6 = w04Var2.N(e6hVar6.a);
            int iIntValue2 = ((Number) uu5Var.k(f)).intValue();
            b(list.size(), fN6, leg.M(fN4, 0.0f, fN5, 0.0f, 10), ul8.N(936007618, new op5(y68Var, u58Var2, uedVar, iIntValue2, i7), uu5Var), ul8.N(1128938819, new pp5(uedVar, u58Var2, iIntValue2, cz2Var, list), uu5Var), uu5Var, 27648);
            i6 = i7;
        } else {
            uu5Var.b0();
            i6 = i5;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qg2(uedVar, y68Var, list, i6, cz2Var, i2, i3);
        }
    }

    public static final void b(int i, float f2, s1b s1bVar, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, int i2) {
        uu5Var.k0(-1888378294);
        int i3 = (uu5Var.e(i) ? 4 : 2) | i2 | (uu5Var.d(f2) ? 32 : 16) | (uu5Var.g(s1bVar) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new up5(i, f2);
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
            a7e.o(ul8.N(-1117232110, new d40(i, (Object) s1bVar, (Object) cz2Var, (byte) 10), uu5Var), uu5Var, 6);
            uu5Var.i0(1702741527);
            for (int i4 = 0; i4 < i; i4++) {
                cz2Var2.g(Integer.valueOf(i4), uu5Var, 48);
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rp5(i, f2, s1bVar, cz2Var, cz2Var2, i2);
        }
    }

    public static final void c(cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(824663458);
        if (uu5Var.Y(i & 1, (i & 3) != 2)) {
            ick.c(f.a(0), ul8.N(20615394, new gm(cz2Var, (byte) 13), uu5Var), uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gm(cz2Var, i, (byte) 14);
        }
    }
}
