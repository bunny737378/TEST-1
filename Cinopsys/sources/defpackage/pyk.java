package defpackage;

import android.net.NetworkRequest;
import android.os.Build;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class pyk {
    public static final cz2 A;
    public static final cz2 E;
    public static final cz2 F;
    public static final cz2 H;
    public static final cz2 I;
    public static final cz2 K;
    public static final cz2 L;
    public static final cz2 M;
    public static final cz2 N;
    public static final cz2 O;
    public static final cz2 P;
    public static final cz2 R;
    public static final cz2 S;
    public static final cz2 T;
    public static final cz2 U;
    public static final cz2 V;
    public static final cz2 W;
    public static final cz2 X;
    public static final cz2 Y;
    public static final ae0 a;
    public static final ae0 b;
    public static final cz2 e0;
    public static final cz2 f0;
    public static final cz2 g;
    public static final cz2 g0;
    public static final cz2 h0;
    public static final cz2 i;
    public static final cz2 j;
    public static final cz2 k;
    public static final cz2 l;
    public static final er4 l0;
    public static final cz2 m;
    public static final cz2 n;
    public static final okb n0;
    public static final cz2 o;
    public static final cz2 p;
    public static final cz2 q;
    public static final cz2 r;
    public static final cz2 s;
    public static final cz2 t;
    public static final cz2 u;
    public static final cz2 v;
    public static final cz2 w;
    public static final cz2 x;
    public static final cz2 y;
    public static final cz2 z;
    public static final float[][] c = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] d = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] e = {95.047f, 100.0f, 108.883f};
    public static final float[][] f = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final cz2 h = new cz2(-1058467623, false, new ez2(8));
    public static final cz2 B = new cz2(-1579712157, false, new mz2(23));
    public static final cz2 C = new cz2(-508498725, false, new mz2(24));
    public static final cz2 D = new cz2(-316789398, false, new mz2(25));
    public static final cz2 G = new cz2(-179199167, false, new nz2(29));
    public static final cz2 J = new cz2(-952752374, false, new pz2(2));
    public static final cz2 Q = new cz2(2124947386, false, new oz2(28));
    public static final cz2 Z = new cz2(734973551, false, new pz2(20));
    public static final cz2 a0 = new cz2(828732171, false, new rz2(21));
    public static final cz2 b0 = new cz2(826039604, false, new rz2(22));
    public static final cz2 c0 = new cz2(-613719426, false, new kz2(9));
    public static final cz2 d0 = new cz2(-141438413, false, new kz2(10));
    public static final jc3 i0 = jc3.q;
    public static final char[] j0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public static final char[] k0 = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int[] m0 = {13, 15, 14};
    public static final x3g o0 = new x3g(0.85f, 320.0f, Float.valueOf(0.5f));

    static {
        byte b2 = 0;
        a = new ae0(b2);
        byte b3 = 1;
        b = new ae0(b3);
        byte b4 = 3;
        byte b5 = 4;
        g = new cz2(210148896, false, new oo2(b5));
        byte b6 = 9;
        i = new cz2(-1294659894, false, new ez2(b6));
        byte b7 = 10;
        j = new cz2(-257339998, false, new ez2(b7));
        byte b8 = 15;
        k = new cz2(1260177123, false, new oo2(b8));
        l = new cz2(993891387, false, new fz2(b3));
        m = new cz2(-1620818929, false, new gz2(b6));
        n = new cz2(1052251000, false, new gz2(b7));
        byte b9 = 17;
        o = new cz2(2041861221, false, new gz2(b9));
        byte b10 = 18;
        p = new cz2(-1155721982, false, new gz2(b10));
        byte b11 = 19;
        q = new cz2(968680839, false, new gz2(b11));
        byte b12 = 5;
        r = new cz2(-295399517, false, new fz2(b12));
        byte b13 = 6;
        s = new cz2(-1235500490, false, new fz2(b13));
        byte b14 = 7;
        t = new cz2(-860492065, false, new fz2(b14));
        u = new cz2(636288403, false, new jz2(b2));
        v = new cz2(-1357803046, false, new jz2(b3));
        w = new cz2(76362280, false, new lz2(b3));
        byte b15 = 26;
        x = new cz2(1189619773, false, new fz2(b15));
        y = new cz2(770557540, false, new lz2(b8));
        z = new cz2(-432984936, false, new mz2(b2));
        A = new cz2(-1333820229, false, new lz2(b10));
        E = new cz2(1191873534, false, new mz2(b15));
        byte b16 = 27;
        F = new cz2(981766948, false, new mz2(b16));
        H = new cz2(1592619092, false, new pz2(b2));
        I = new cz2(-1371511443, false, new pz2(b3));
        K = new cz2(6184770, false, new pz2(b4));
        L = new cz2(1779354999, false, new oz2(b5));
        M = new cz2(1695885422, false, new oz2(b12));
        N = new cz2(1421450106, false, new oz2(b13));
        O = new cz2(711899742, false, new oz2(b15));
        P = new cz2(2115693141, false, new oz2(b16));
        R = new cz2(2009511683, false, new kz2(b13));
        S = new cz2(1023003855, false, new rz2(b14));
        T = new cz2(65202748, false, new rz2(b8));
        byte b17 = 16;
        U = new cz2(-1938714054, false, new rz2(b17));
        V = new cz2(-1117447323, false, new pz2(b17));
        W = new cz2(-2135208121, false, new pz2(b9));
        X = new cz2(-713274358, false, new pz2(b10));
        Y = new cz2(2059422188, false, new pz2(b11));
        e0 = new cz2(-1609021081, false, new zz2(b12));
        f0 = new cz2(1007740556, false, new zz2(b13));
        g0 = new cz2(-696207808, false, new zz2(b14));
        h0 = new cz2(-540788271, false, new zz2(b17));
        l0 = new er4(b10);
        n0 = new okb(b4);
    }

    public static final void a(et5 et5Var, uu5 uu5Var, int i2) {
        et5 et5Var2;
        uu5 uu5Var2;
        uu5Var.k0(-2018141959);
        byte b2 = 4;
        int i3 = i2 | (uu5Var.i(et5Var) ? 4 : 2);
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            String strD0 = ual.d0(R.string.edit_profile_change_photo, uu5Var);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, 44.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarT = q6e.T(sr9VarP, 6.0f, jhdVar, 0L, 0L, 28);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarQ = ayc.q(ual.d(v76.w(sr9VarT, ((pl8) uu5Var.k(zk4Var)).a.a, jhdVar), 3.0f, -4294967296L, jhdVar), false, strD0, null, et5Var, 13);
            et5Var2 = et5Var;
            boolean zG = uu5Var.g(strD0) | ((i3 & 14) == 4);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new qb(b2, et5Var2, strD0);
                uu5Var.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9VarQ, false, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarB);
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
            jw6 jw6VarB = yy1.h;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Rounded.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(3.0f, 17.46f);
                q6bVar.o(3.04f);
                q6bVar.e(0.0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f);
                q6bVar.g(3.04f);
                q6bVar.e(0.13f, 0.0f, 0.26f, -0.05f, 0.35f, -0.15f);
                q6bVar.h(17.81f, 9.94f);
                q6bVar.i(-3.75f, -3.75f);
                q6bVar.h(3.15f, 17.1f);
                q6bVar.e(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f);
                q6bVar.c();
                q6bVar.j(20.71f, 7.04f);
                q6bVar.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                q6bVar.i(-2.34f, -2.34f);
                q6bVar.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                q6bVar.i(-1.83f, 1.83f);
                tb2.B(q6bVar, 3.75f, 3.75f, 1.83f, -1.83f);
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                yy1.h = jw6VarB;
            }
            uu5Var2 = uu5Var;
            rs6.a(jw6VarB, strD0, ttf.p(pr9Var, 20.0f), ((pl8) uu5Var.k(zk4Var)).a.b, uu5Var2, 384, 0);
            uu5Var2.r(true);
        } else {
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a6(et5Var2, i2, (byte) 18);
        }
    }

    public static final void b(final eu0 eu0Var, final gt5 gt5Var, final sr9 sr9Var, gt5 gt5Var2, gt5 gt5Var3, final cz2 cz2Var, uu5 uu5Var, final int i2, final int i3) {
        gt5 gt5Var4;
        int i4;
        gt5 gt5Var5;
        int i5;
        final gt5 gt5Var6;
        final gt5 gt5Var7;
        f0d f0dVarW;
        ut5 ut5Var;
        gt5Var.getClass();
        uu5Var.k0(-733118373);
        int i6 = i2 | (uu5Var.g(eu0Var) ? 4 : 2);
        if ((i2 & 48) == 0) {
            i6 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        int i7 = i6 | (uu5Var.g(sr9Var) ? 256 : 128);
        int i8 = i3 & 8;
        if (i8 != 0) {
            i4 = i7 | 3072;
            gt5Var4 = gt5Var2;
        } else {
            gt5Var4 = gt5Var2;
            i4 = i7 | (uu5Var.i(gt5Var4) ? 2048 : 1024);
        }
        int i9 = i3 & 16;
        if (i9 != 0) {
            i5 = i4 | 24576;
            gt5Var5 = gt5Var3;
        } else {
            gt5Var5 = gt5Var3;
            i5 = i4 | (uu5Var.i(gt5Var5) ? 16384 : 8192);
        }
        if (uu5Var.Y(i5 & 1, (74899 & i5) != 74898)) {
            ja3 ja3Var = null;
            final gt5 gt5Var8 = i8 != 0 ? null : gt5Var4;
            jy1 jy1Var = a13.a;
            if (i9 != 0) {
                Object objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = new wva((byte) 27);
                    uu5Var.t0(objT);
                }
                gt5Var5 = (gt5) objT;
            }
            Boolean boolValueOf = Boolean.valueOf(eu0Var.a());
            int i10 = i5 & 14;
            boolean z2 = i10 == 4;
            Object objT2 = uu5Var.T();
            if (z2 || objT2 == jy1Var) {
                objT2 = new cr(eu0Var, ja3Var, (byte) 26);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, boolValueOf);
            if (eu0Var.b()) {
                gt5 gt5Var9 = gt5Var8;
                gt5 gt5Var10 = gt5Var5;
                boolean z3 = i10 == 4;
                Object objT3 = uu5Var.T();
                if (z3 || objT3 == jy1Var) {
                    objT3 = new ogb(0, eu0Var, eu0.class, "close", "close()V", 0, (byte) 9);
                    uu5Var.t0(objT3);
                }
                ww.a(n0, (et5) ((fu5) objT3), new rnb(22, true), ul8.N(-1121632387, new vtb(eu0Var, gt5Var, sr9Var, gt5Var9, gt5Var10, cz2Var), uu5Var), uu5Var, 3462, 0);
                gt5Var6 = gt5Var9;
                gt5Var7 = gt5Var10;
            } else {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                final gt5 gt5Var11 = gt5Var5;
                ut5Var = new ut5() { // from class: ytb
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        int i11 = i2;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i11 | 1);
                                pyk.b(eu0Var, gt5Var, sr9Var, gt5Var8, gt5Var11, cz2Var, (uu5) obj, iK, i3);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i11 | 1);
                                pyk.b(eu0Var, gt5Var, sr9Var, gt5Var8, gt5Var11, cz2Var, (uu5) obj, iK2, i3);
                                break;
                        }
                        return woiVar;
                    }
                };
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        gt5Var6 = gt5Var4;
        gt5Var7 = gt5Var5;
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5() { // from class: ytb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    int i11 = i2;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i11 | 1);
                            pyk.b(eu0Var, gt5Var, sr9Var, gt5Var6, gt5Var7, cz2Var, (uu5) obj, iK, i3);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i11 | 1);
                            pyk.b(eu0Var, gt5Var, sr9Var, gt5Var6, gt5Var7, cz2Var, (uu5) obj, iK2, i3);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void c(s8h s8hVar, mzf mzfVar, ea6 ea6Var, o16 o16Var, uu5 uu5Var, int i2) {
        ea6 ea6Var2;
        uu5Var.k0(1551335465);
        int i3 = i2 | (uu5Var.i(s8hVar) ? 32 : 16) | (uu5Var.g(mzfVar) ? 256 : 128) | (uu5Var.g(o16Var) ? 16384 : 8192);
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            yn1 yn1Var = yn1.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(yn1Var.b(pr9Var), 3.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            int i4 = i3 & 112;
            boolean z2 = (i4 == 32 || uu5Var.i(s8hVar)) | ((i3 & 896) == 256);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = new f6e(s8hVar, mzfVar, b2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarJ = qt.J(pr9Var, new ve2((gt5) objT, (byte) 5));
            boolean z3 = i4 == 32 || uu5Var.i(s8hVar);
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == jy1Var) {
                objT2 = new njc(s8hVar, (byte) 14);
                uu5Var.t0(objT2);
            }
            ea6Var2 = ea6Var;
            tn1.a(0, uu5Var, bv3.B(dtk.g(ick.Z(sr9VarJ, (gt5) objT2), khd.a), new j96(ea6Var2, null, 6), o16Var));
            uu5Var.r(true);
        } else {
            ea6Var2 = ea6Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 5, i2, (Object) s8hVar, (Object) mzfVar, (Object) ea6Var2, (Object) o16Var);
        }
    }

    public static final void d(eu0 eu0Var, String str, String str2, ev6 ev6Var, et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-1356446667);
        int i3 = (uu5Var.g(eu0Var) ? 4 : 2) | i2 | (uu5Var.g(str) ? 32 : 16);
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.g(str2) ? 256 : 128;
        }
        int i4 = i3 | (uu5Var.i(ev6Var) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.i(et5Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 9363) != 9362)) {
            String strD0 = ual.d0(R.string.profile_picture, uu5Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = new wva((byte) 26);
                uu5Var.t0(objT);
            }
            gt5 gt5Var = (gt5) objT;
            boolean zG = uu5Var.g(strD0);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new bj9(strD0, (byte) 5);
                uu5Var.t0(objT2);
            }
            b(eu0Var, gt5Var, a8e.b(pr9.q, false, (gt5) objT2), null, null, ul8.N(-389212993, new rj1((Object) et5Var, (Object) eu0Var, (Object) str, (Object) str2, (Object) ev6Var, (byte) 9), uu5Var), uu5Var, (i4 & 14) | 196656, 24);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lz0((Object) eu0Var, (Object) str, str2, (Object) ev6Var, et5Var, i2, (byte) 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void e(List list, int i2, vt5 vt5Var, ut5 ut5Var, gt5 gt5Var, uu5 uu5Var, int i3) {
        int i4;
        int i5;
        long j2;
        boolean z2;
        int i6;
        int i7 = i2;
        uu5 uu5Var2 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var2.k0(-807106592);
        if ((i3 & 6) == 0) {
            i4 = ((i3 & 8) == 0 ? uu5Var2.g(list) : uu5Var2.i(list) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var2.e(i7) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var2.i(vt5Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var2.i(ut5Var) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= uu5Var2.i(gt5Var) ? 16384 : 8192;
        }
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarY = s6e.Y(leg.F0(ttf.c(pr9Var, 1.0f), 3.0f));
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarY);
            u03.d.getClass();
            uu5Var2.m0();
            int i8 = i4;
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var4, uu5Var2, xhdVarA);
            tl8.P(e00Var3, uu5Var2, scbVarM);
            tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
            Iterator itP = b3.p(uu5Var2, sr9VarF0, e00Var, 1477930656, list);
            int i9 = 0;
            while (itP.hasNext()) {
                Object next = itP.next();
                int i10 = i9 + 1;
                if (i9 < 0) {
                    bn1.b0();
                    throw null;
                }
                boolean z4 = i9 == i7;
                if (z4) {
                    uu5Var2.i0(-837467890);
                    j2 = akd.n(uu5Var2).q;
                    i5 = 0;
                    uu5Var2.r(false);
                } else {
                    i5 = 0;
                    uu5Var2.i0(-837387321);
                    j2 = akd.n(uu5Var2).s;
                    uu5Var2.r(false);
                }
                e00 e00Var5 = e00Var4;
                int i11 = i9;
                e00 e00Var6 = e00Var;
                e00 e00Var7 = e00Var2;
                e00 e00Var8 = e00Var3;
                int i12 = i8;
                pr9 pr9Var2 = pr9Var;
                zz zzVarA = lsf.a(j2, ayc.o0(200, i5, null, 6), "segmentLabel", uu5Var2, 384, 8);
                rg1 rg1Var = xe8.y;
                sr9 sr9VarC = ttf.c(pr9Var2, 1.0f);
                boolean zE = ((i12 & 7168) == 2048) | uu5Var2.e(i11);
                Object objT = uu5Var2.T();
                jy1 jy1Var = a13.a;
                if (zE || objT == jy1Var) {
                    z2 = false;
                    objT = new g6e(ut5Var, i11, 0 == true ? 1 : 0);
                    uu5Var2.t0(objT);
                } else {
                    z2 = false;
                }
                sr9 sr9VarG = dtk.g(f81.o(sr9VarC, (gt5) objT), khd.a);
                Object objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = tb2.h(uu5Var2);
                }
                c3a c3aVar = (c3a) objT2;
                hgd hgdVar = new hgd(4);
                boolean zI = ((57344 & i12) == 16384 ? true : z2) | uu5Var2.i(next);
                Object objT3 = uu5Var2.T();
                if (zI != 0 || objT3 == jy1Var) {
                    i6 = 2;
                    objT3 = new an4((byte) 2, gt5Var, next);
                    uu5Var2.t0(objT3);
                } else {
                    i6 = 2;
                }
                sr9 sr9VarH0 = leg.H0(ttf.v(u6e.h0(sr9VarG, z4, c3aVar, null, false, hgdVar, (et5) objT3, 8), 56.0f, 0.0f, i6), 12.0f, 0.0f, i6);
                wa9 wa9VarC = tn1.c(rg1Var, z2);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH0);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var5, uu5Var2, wa9VarC);
                tl8.P(e00Var8, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var7, uu5Var2);
                tl8.P(e00Var6, uu5Var2, sr9VarF1);
                r4h.b((String) vt5Var.g(next, uu5Var2, Integer.valueOf((i12 >> 3) & 112)), null, ((wl2) zzVarA.getValue()).a, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).m, uu5Var, 1572864, 24576, 114618);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                e00Var4 = e00Var5;
                i8 = i12;
                i9 = i10;
                e00Var3 = e00Var8;
                e00Var2 = e00Var7;
                pr9Var = pr9Var2;
                e00Var = e00Var6;
                itP = itP;
                i7 = i2;
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new w9(list, i2, vt5Var, ut5Var, gt5Var, i3, (byte) 3);
        }
    }

    public static final void f(List list, Object obj, gt5 gt5Var, vt5 vt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        List list2;
        int i3;
        gt5 gt5Var2;
        boolean z2;
        s8h s8hVar;
        boolean z3;
        long jC;
        boolean z4;
        long jC2;
        mzf mzfVar;
        uu5 uu5Var2 = uu5Var;
        gt5Var.getClass();
        uu5Var2.k0(-1315708406);
        if ((i2 & 6) == 0) {
            list2 = list;
            i3 = (uu5Var2.g(list2) ? 4 : 2) | i2;
        } else {
            list2 = list;
            i3 = i2;
        }
        int i4 = i3 | (uu5Var2.g(obj) ? 32 : 16) | (uu5Var2.i(gt5Var) ? 256 : 128) | (uu5Var2.i(vt5Var) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var2.g(sr9Var) ? 16384 : 8192;
        }
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            Boolean bool = (Boolean) uu5Var2.k(n86.a);
            boolean zBooleanValue = bool.booleanValue();
            zk4 zk4Var = p6h.g;
            boolean z5 = ((hc2) uu5Var2.k(zk4Var)).l;
            int iIndexOf = list.indexOf(obj);
            int i5 = iIndexOf < 0 ? 0 : iIndexOf;
            boolean zE = uu5Var2.e(list2.size());
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zE || objT == jy1Var) {
                objT = new mzf();
                uu5Var2.t0(objT);
            }
            mzf mzfVar2 = (mzf) objT;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = new s8h();
                uu5Var2.t0(objT2);
            }
            s8h s8hVar2 = (s8h) objT2;
            boolean zE2 = uu5Var2.e(list2.size());
            Object objT3 = uu5Var2.T();
            if (zE2 || objT3 == jy1Var) {
                objT3 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT3);
            }
            e4a e4aVar = (e4a) objT3;
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT4);
            }
            e4a e4aVar2 = (e4a) objT4;
            Object objT5 = uu5Var2.T();
            if (objT5 == jy1Var) {
                objT5 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT5);
            }
            e4a e4aVar3 = (e4a) objT5;
            xuf xufVar = (xuf) mzfVar2.get(Integer.valueOf(i5));
            boolean zG = uu5Var2.g(xufVar) | uu5Var2.g(e4aVar) | uu5Var2.i(s8hVar2) | uu5Var2.h(zBooleanValue);
            Object objT6 = uu5Var2.T();
            if (zG || objT6 == jy1Var) {
                z2 = zBooleanValue;
                s8hVar = s8hVar2;
                objT6 = new sw4(xufVar, s8hVar, z2, e4aVar, e4aVar3, e4aVar2, (ja3) null);
                uu5Var2.t0(objT6);
            } else {
                z2 = zBooleanValue;
                s8hVar = s8hVar2;
            }
            jn4.i(xufVar, bool, (ut5) objT6, uu5Var2);
            Object objT7 = uu5Var2.T();
            if (objT7 == jy1Var) {
                objT7 = tb2.g(uu5Var2);
            }
            ea6 ea6Var = (ea6) objT7;
            boolean z6 = z2 && ((Boolean) e4aVar2.getValue()).booleanValue();
            o16 o16Var = ((w16) uu5Var2.k(x16.a)).f;
            if (z2) {
                uu5Var2.i0(664839374);
                jC = wl2.c(0.1f, ((pl8) uu5Var2.k(sl8.a)).a.q);
                z3 = false;
                uu5Var2.r(false);
            } else {
                z3 = false;
                uu5Var2.i0(664915882);
                jC = wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r);
                uu5Var2.r(false);
            }
            if (z2) {
                z4 = z5;
                jC2 = -4294967296L;
                if (z4) {
                    uu5Var2.i0(1550181199);
                    uu5Var2.r(z3);
                    jC2 = wl2.c(0.18f, -4294967296L);
                } else {
                    uu5Var2.i0(1550182401);
                    uu5Var2.r(z3);
                }
            } else {
                uu5Var2.i0(1550179882);
                z4 = z5;
                jC2 = ((hc2) uu5Var2.k(zk4Var)).j;
                uu5Var2.r(z3);
            }
            sr9 sr9VarC0 = bf3.c0(dtk.g(ttf.h(sr9Var, 36.0f), khd.a), bf3.a0(uu5Var2), false);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            long j2 = jC2;
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarC0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z7 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z7) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            yn1 yn1Var = yn1.a;
            sr9 sr9VarB = pr9.q;
            sr9 sr9VarB2 = yn1Var.b(sr9VarB);
            if (z6) {
                sr9VarB = d26.B(sr9VarB, ea6Var, 0.0f, 6);
            }
            sr9 sr9VarF1 = leg.F0(v76.w(sr9VarB2.K(sr9VarB), jC, qt.e), 3.0f);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                uu5Var2.i0(67255446);
                mzfVar = mzfVar2;
                g(s8hVar, mzfVar, j2, z2 && !z4, uu5Var2, 8);
            } else {
                mzfVar = mzfVar2;
                uu5Var2.i0(2084980332);
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
            if (z6) {
                uu5Var2.i0(-1819417643);
                c(s8hVar, mzfVar, ea6Var, o16Var, uu5Var, 3142);
                uu5Var2 = uu5Var;
            } else {
                uu5Var2.i0(-567336526);
            }
            uu5Var2.r(false);
            boolean zG2 = uu5Var2.g(mzfVar);
            Object objT8 = uu5Var2.T();
            if (zG2 || objT8 == jy1Var) {
                objT8 = new e6e(mzfVar, (byte) 0);
                uu5Var2.t0(objT8);
            }
            ut5 ut5Var = (ut5) objT8;
            boolean z8 = (i4 & 896) == 256;
            Object objT9 = uu5Var2.T();
            if (z8 || objT9 == jy1Var) {
                gt5Var2 = gt5Var;
                objT9 = new fp2(gt5Var2, e4aVar3, (byte) 13);
                uu5Var2.t0(objT9);
            } else {
                gt5Var2 = gt5Var;
            }
            e(list, i5, vt5Var, ut5Var, (gt5) objT9, uu5Var2, (i4 & 14) | ((i4 >> 3) & 896));
            uu5Var2.r(true);
        } else {
            gt5Var2 = gt5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lz0((Object) list, obj, (Object) gt5Var2, (qt5) vt5Var, (Object) sr9Var, i2, (byte) 5);
        }
    }

    public static final void g(s8h s8hVar, mzf mzfVar, long j2, boolean z2, uu5 uu5Var, int i2) {
        uu5Var.k0(325391653);
        int i3 = i2 | (uu5Var.i(s8hVar) ? 4 : 2) | (uu5Var.g(mzfVar) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            boolean z3 = ((i3 & 14) == 4 || uu5Var.i(s8hVar)) | ((i3 & 112) == 32);
            Object objT = uu5Var.T();
            if (z3 || objT == a13.a) {
                objT = new f6e(s8hVar, mzfVar, b2);
                uu5Var.t0(objT);
            }
            ve2 ve2Var = new ve2((gt5) objT, (byte) 5);
            sr9 sr9VarT = pr9.q;
            sr9 sr9VarJ = qt.J(sr9VarT, ve2Var);
            if (z2) {
                sr9VarT = q6e.T(sr9VarT, 1.0f, khd.a, 0L, 0L, 28);
            }
            tn1.a(0, uu5Var, v76.w(sr9VarJ.K(sr9VarT), j2, khd.a));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ix(s8hVar, mzfVar, j2, z2, i2);
        }
    }

    public static final void h(eu0 eu0Var, gt5 gt5Var, sr9 sr9Var, gt5 gt5Var2, gt5 gt5Var3, cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-218415367);
        int i3 = i2 | (uu5Var.g(eu0Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128) | (uu5Var.i(gt5Var2) ? 2048 : 1024) | (uu5Var.i(gt5Var3) ? 16384 : 8192) | (uu5Var.i(cz2Var) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            String strD0 = ual.d0(R.string.close, uu5Var);
            w04 w04Var = (w04) uu5Var.k(x13.e);
            l76 l76Var = (l76) uu5Var.k(x13.h);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            hc3 hc3Var = (hc3) objT;
            float fY0 = w04Var.y0(400.0f);
            e4a e4aVarN = tl8.N(gt5Var2, uu5Var);
            e4a e4aVarN2 = tl8.N(gt5Var3, uu5Var);
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = tl8.B(new rma(0L));
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
            int i4 = i3 & 14;
            boolean z2 = i4 == 4;
            Object objT3 = uu5Var.T();
            if (z2 || objT3 == obj) {
                objT3 = new xva(eu0Var, e4aVar, (byte) 7);
                uu5Var.t0(objT3);
            }
            sr9 sr9VarS = ayc.S(sr9VarD, (gt5) objT3);
            boolean zG = uu5Var.g(e4aVarN2) | uu5Var.i(hc3Var) | (i4 == 4) | uu5Var.d(fY0) | uu5Var.g(e4aVarN) | uu5Var.i(l76Var);
            Object objT4 = uu5Var.T();
            if (zG || objT4 == obj) {
                Object cubVar = new cub(eu0Var, hc3Var, e4aVarN2, fY0, l76Var, e4aVarN);
                uu5Var.t0(cubVar);
                objT4 = cubVar;
            }
            qt.a(rjg.b(sr9VarS, eu0Var, (PointerInputEventHandler) objT4), null, ul8.N(955057743, new bxa(gt5Var, w04Var, eu0Var, strD0, sr9Var, e4aVar, cz2Var), uu5Var), uu5Var, 3072, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vtb(eu0Var, gt5Var, sr9Var, gt5Var2, gt5Var3, cz2Var, i2);
        }
    }

    public static final sr9 i(sr9 sr9Var, eu0 eu0Var) {
        sr9Var.getClass();
        eu0Var.getClass();
        return Build.VERSION.SDK_INT < 31 ? sr9Var : ick.Z(sr9Var, new wtb(eu0Var, (byte) 3));
    }

    public static String j(byte[] bArr) {
        int length = bArr.length;
        StringBuilder sb = new StringBuilder(length << 1);
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = (bArr[i2] & 240) >>> 4;
            char[] cArr = j0;
            sb.append(cArr[i3]);
            sb.append(cArr[bArr[i2] & 15]);
        }
        return sb.toString();
    }

    public static final int[] k(NetworkRequest networkRequest) {
        networkRequest.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            return zt.b(networkRequest);
        }
        int[] iArr = {17, 5, 2, 10, 29, 19, 3, 32, 7, 4, 12, 36, 23, 0, 33, 20, 11, 13, 18, 21, 15, 35, 34, 8, 1, 25, 14, 16, 6, 9};
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 30; i2++) {
            int i3 = iArr[i2];
            if (l50.r(networkRequest, i3)) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        return ql2.x1(arrayList);
    }

    public static final int[] l(NetworkRequest networkRequest) {
        networkRequest.getClass();
        if (Build.VERSION.SDK_INT >= 31) {
            return zt.D(networkRequest);
        }
        int[] iArr = {2, 0, 3, 6, 10, 9, 8, 4, 1, 5};
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 10; i2++) {
            int i3 = iArr[i2];
            if (l50.s(networkRequest, i3)) {
                arrayList.add(Integer.valueOf(i3));
            }
        }
        return ql2.x1(arrayList);
    }

    public static int m(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        if (f5 <= 0.008856452f) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float f6 = f5;
        float[] fArr = e;
        return ln2.b(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static final Object n(ztk ztkVar) {
        oc7 oc7Var = (oc7) ztkVar.t;
        sv3 sv3Var = new sv3();
        sv3Var.q = oc7Var;
        sv3Var.t = sv3Var;
        jc3 jc3Var = i0;
        sv3Var.u = jc3Var;
        while (true) {
            Object obj = sv3Var.u;
            ja3 ja3Var = sv3Var.t;
            if (ja3Var == null) {
                d26.N(obj);
                return obj;
            }
            if (e77.i(jc3Var, obj)) {
                try {
                    oc7 oc7Var2 = sv3Var.q;
                    bki.h(3, oc7Var2);
                    oc7 oc7Var3 = new oc7(oc7Var2.x, ja3Var);
                    oc7Var3.w = sv3Var;
                    Object objX = oc7Var3.x(woi.a);
                    if (objX != jc3.q) {
                        ja3Var.f(objX);
                    }
                } catch (Throwable th) {
                    ja3Var.f(new acd(th));
                }
            } else {
                sv3Var.u = jc3Var;
                ja3Var.f(obj);
            }
        }
    }

    public static float o(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    public static final sr9 p(sr9 sr9Var, gt5 gt5Var) {
        return sr9Var.K(new dj5(gt5Var));
    }

    public static final eu0 q(uu5 uu5Var) {
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = new eu0();
            uu5Var.t0(objT);
        }
        return (eu0) objT;
    }

    public static ee0 r(float f2) {
        return new ee0(f2, false, null);
    }

    public static float s() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }
}
