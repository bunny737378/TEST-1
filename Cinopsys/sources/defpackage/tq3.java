package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tq3 {
    public static final s1b a = leg.M(24.0f, 10.0f, 24.0f, 0.0f, 8);

    public static final void a(Long l, gt5 gt5Var, vv1 vv1Var, u47 u47Var, lr3 lr3Var, er3 er3Var, cr3 cr3Var, ck5 ck5Var, uu5 uu5Var, int i) {
        qq3 qq3Var;
        Object vq3Var;
        uu5Var.k0(-432341251);
        int i2 = i | (uu5Var.g(l) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(vv1Var) ? 256 : 128) | (uu5Var.i(u47Var) ? 2048 : 1024) | (uu5Var.g(lr3Var) ? 16384 : 8192) | (uu5Var.g(er3Var) ? 131072 : 65536) | (uu5Var.g(cr3Var) ? 1048576 : 524288) | (uu5Var.g(ck5Var) ? 8388608 : 4194304);
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            boolean zG = uu5Var.g(vv1Var.a);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = vv1Var.c(vv1Var.a);
                uu5Var.t0(objT);
            }
            qq3 qq3Var2 = (qq3) objT;
            String strA = bv3.A(R.string.m3c_date_input_invalid_for_pattern, uu5Var);
            String strA2 = bv3.A(R.string.m3c_date_input_invalid_year_range, uu5Var);
            String strA3 = bv3.A(R.string.m3c_date_input_invalid_not_allowed, uu5Var);
            boolean zG2 = uu5Var.g(qq3Var2) | ((i2 & 57344) == 16384);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == jy1Var) {
                qq3Var = qq3Var2;
                vq3Var = new vq3(u47Var, er3Var, qq3Var, lr3Var, strA, strA2, strA3);
                uu5Var.t0(vq3Var);
            } else {
                vq3Var = objT2;
                qq3Var = qq3Var2;
            }
            vq3 vq3Var2 = (vq3) vq3Var;
            String upperCase = qq3Var.a.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            String strA4 = bv3.A(R.string.m3c_date_input_label, uu5Var);
            sr9 sr9VarE0 = leg.E0(ttf.f(pr9.q, 1.0f), a);
            vq3Var2.getClass();
            int i3 = i2 << 3;
            b(sr9VarE0, l, gt5Var, vv1Var, ul8.N(-752164549, new hz0(strA4, upperCase, (byte) 2), uu5Var), ul8.N(-1179434278, new yk(upperCase, (byte) 11), uu5Var), vq3Var2, qq3Var, vv1Var.a, cr3Var, ck5Var, uu5Var, (i3 & 112) | 221190 | (i3 & 896) | (i3 & 7168));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fl1(l, gt5Var, vv1Var, u47Var, lr3Var, er3Var, cr3Var, ck5Var, i, (byte) 1);
        }
    }

    public static final void b(sr9 sr9Var, Long l, gt5 gt5Var, vv1 vv1Var, cz2 cz2Var, cz2 cz2Var2, vq3 vq3Var, qq3 qq3Var, Locale locale, cr3 cr3Var, ck5 ck5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        Object objA;
        qq3 qq3Var2;
        Long l2 = l;
        cr3 cr3Var2 = cr3Var;
        String str = qq3Var.c;
        uu5Var.k0(1456309913);
        int i2 = i | (uu5Var.g(l2) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.g(vv1Var) ? 2048 : 1024) | (uu5Var.e(0) ? 1048576 : 524288) | (uu5Var.g(vq3Var) ? 8388608 : 4194304) | (uu5Var.g(qq3Var) ? 67108864 : 33554432) | (uu5Var.g(locale) ? 536870912 : 268435456);
        int i3 = (uu5Var.g(cr3Var2) ? (char) 4 : (char) 2) | (uu5Var.g(ck5Var) ? ' ' : (char) 16);
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            int i4 = i2 & 112;
            int i5 = i2 & 234881024;
            int i6 = i2 & 1879048192;
            boolean z = (i4 == 32) | (i5 == 67108864) | (i6 == 536870912);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                if (l2 == null || (objA = vv1Var.a(l2.longValue(), str, locale)) == null) {
                    objA = "";
                }
                uu5Var.t0(objA);
            } else {
                objA = objT;
            }
            String str2 = (String) objA;
            int length = str2.length();
            long jC = ual.c(length, length);
            Object[] objArr = new Object[0];
            bgd bgdVar = bgd.I;
            boolean zG = uu5Var.g(str2) | uu5Var.f(jC);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new gs3(str2, jC, (byte) 1);
                uu5Var.t0(objT2);
            }
            y3h y3hVar = (y3h) bf3.Y(objArr, bgdVar, (et5) objT2, uu5Var, 48);
            int i7 = 29360128 & i2;
            int i8 = 3670016 & i2;
            boolean zG2 = uu5Var.g(y3hVar.c().u) | (i7 == 8388608) | (i5 == 67108864) | (i6 == 536870912) | (i8 == 1048576);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == jy1Var) {
                CharSequence charSequenceY1 = xcg.y1(y3hVar.c().u);
                String strA = charSequenceY1.length() == str.length() ? vq3Var.a(vv1Var.j(charSequenceY1.toString(), str, locale), locale) : "";
                uu5Var.t0(strA);
                objT3 = strA;
            }
            String str3 = (String) objT3;
            int i9 = i2 & 7168;
            boolean z2 = (i5 == 67108864) | (i9 == 2048) | (i7 == 8388608) | (i8 == 1048576) | (i6 == 536870912) | ((i2 & 896) == 256);
            Object objT4 = uu5Var.T();
            if (z2 || objT4 == jy1Var) {
                qq3Var2 = qq3Var;
                objT4 = new uq3(qq3Var2, vv1Var, vq3Var, locale, gt5Var);
                uu5Var.t0(objT4);
            } else {
                qq3Var2 = qq3Var;
            }
            uq3 uq3Var = (uq3) objT4;
            boolean z3 = i5 == 67108864;
            Object objT5 = uu5Var.T();
            if (z3 || objT5 == jy1Var) {
                objT5 = new xq3(qq3Var2);
                uu5Var.t0(objT5);
            }
            xq3 xq3Var = (xq3) objT5;
            float f = 16.0f;
            if (!xcg.X0(str3)) {
                if (!((16.0f >= 0.0f) & (4.0f >= 0.0f) & (16.0f >= 0.0f) & (0.0f >= 0.0f))) {
                    h17.a("Padding must be non-negative");
                }
                f = 16.0f - (0.0f + 4.0f);
            }
            sr9 sr9VarJ0 = leg.J0(sr9Var, 0.0f, 0.0f, 0.0f, f, 7);
            boolean zG3 = uu5Var.g(str3);
            Object objT6 = uu5Var.T();
            if (zG3 || objT6 == jy1Var) {
                objT6 = new u6(str3, (byte) 20);
                uu5Var.t0(objT6);
            }
            sr9 sr9VarB = a8e.b(sr9VarJ0, false, (gt5) objT6);
            sr9 sr9VarD = pr9.q;
            if (ck5Var != null) {
                sr9VarD = d77.d(sr9VarD, ck5Var);
            }
            sr9 sr9VarK = sr9VarB.K(sr9VarD);
            uu5Var.i0(1467396926);
            cz2 cz2VarN = ul8.N(-1457245063, new i20(cz2Var, (byte) 2), uu5Var);
            uu5Var.r(false);
            cr3Var2 = cr3Var;
            wj7.l(y3hVar, sr9VarK, false, null, null, cz2VarN, cz2Var2, ul8.N(-357881838, new yk(str3, (byte) 12), uu5Var), !xcg.X0(str3), uq3Var, xq3Var, new xd7(0, 3, 7, 113), bgd.H, null, null, cr3Var2.y, null, uu5Var, 12582912);
            uu5Var2 = uu5Var;
            boolean z4 = (i3 & 112) == 32;
            Object objT7 = uu5Var2.T();
            if (z4 || objT7 == jy1Var) {
                objT7 = new o12(ck5Var, null);
                uu5Var2.t0(objT7);
            }
            jn4.h((ut5) objT7, uu5Var2, woi.a);
            boolean zG4 = (i4 == 32) | (i9 == 2048) | (i5 == 67108864) | (i6 == 536870912) | uu5Var2.g(y3hVar);
            Object objT8 = uu5Var2.T();
            if (zG4 || objT8 == jy1Var) {
                l2 = l;
                objT8 = new gc1(l2, vv1Var, qq3Var2, locale, y3hVar, null, (byte) 2);
                uu5Var2.t0(objT8);
            } else {
                l2 = l;
            }
            jn4.h((ut5) objT8, uu5Var2, l2);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rq3(sr9Var, l2, gt5Var, vv1Var, cz2Var, cz2Var2, vq3Var, qq3Var, locale, cr3Var2, ck5Var, i);
        }
    }
}
