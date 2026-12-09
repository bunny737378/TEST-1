package defpackage;

import android.content.res.Configuration;
import com.cinopsys.movieshows.R;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class waa {
    public static final LinkedHashSet a = new LinkedHashSet();

    public static final void a(int i, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(-932312286);
        int i2 = (uu5Var.g(sr9Var) ? 32 : 16) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarP = ttf.p(ick.Z(sr9Var, new gb0(c(6, uu5Var, "gear"), (byte) 13)), 12.0f);
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.a;
            jhd jhdVar = khd.a;
            tn1.a(0, uu5Var, ual.d(v76.w(sr9VarP, j, jhdVar), 1.5f, ((pl8) uu5Var.k(zk4Var)).a.n, jhdVar));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, (byte) 10);
        }
    }

    public static final void b(String str, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        sr9 sr9Var3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(574471322);
        if ((i & 6) == 0) {
            i3 = i | (uu5Var2.g(str) ? 4 : 2);
        } else {
            i3 = i;
        }
        int i5 = i2 & 2;
        if (i5 != 0) {
            i4 = i3 | 48;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i4 = i3 | (uu5Var2.g(sr9Var2) ? 32 : 16);
        }
        byte b = 1;
        if (uu5Var2.Y(i4 & 1, (i4 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9Var4 = i5 != 0 ? pr9Var : sr9Var2;
            yz yzVarC = c(i4 & 14, uu5Var2, str);
            String strD0 = ual.d0(R.string.new_feature_badge, uu5Var2);
            Locale locale = ((Configuration) uu5Var2.k(st.a)).getLocales().get(0);
            locale.getClass();
            String upperCase = strD0.toUpperCase(locale);
            upperCase.getClass();
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new c7a((byte) 9);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarG = dtk.g(ick.Z(a8e.a(sr9Var4, (gt5) objT), new gb0(yzVarC, (byte) 13)), khd.a);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(bv3.t(v76.w(sr9VarG, ((pl8) uu5Var2.k(zk4Var)).a.u, qt.e), new a06(yzVarC, ((pl8) uu5Var2.k(zk4Var)).a.v, b)), 7.0f, 3.0f);
            xhd xhdVarA = uhd.a(new ee0(3.0f, true, new ds()), xe8.E, uu5Var2, 54);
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
            rs6.a(o7g.d0(), null, ttf.p(pr9Var, 11.0f), ((pl8) uu5Var2.k(zk4Var)).a.v, uu5Var2, 432, 0);
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.o;
            r4h.b(upperCase, null, ((pl8) uu5Var2.k(zk4Var)).a.v, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            sr9Var3 = sr9Var4;
        } else {
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c08(str, sr9Var3, i, i2, (byte) 1);
        }
    }

    public static final yz c(int i, uu5 uu5Var, String str) {
        String str2;
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (objT == obj) {
            objT = bf3.a(a.contains(str) ? 1.0f : 0.0f);
            uu5Var.t0(objT);
        }
        yz yzVar = (yz) objT;
        boolean zI = ((((i & 14) ^ 6) > 4 && uu5Var.g(str)) || (i & 6) == 4) | uu5Var.i(yzVar);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == obj) {
            str2 = str;
            Object l6Var = new l6((Object) str2, (Object) yzVar, false, (ja3) null, (byte) 25);
            uu5Var.t0(l6Var);
            objT2 = l6Var;
        } else {
            str2 = str;
        }
        jn4.h((ut5) objT2, uu5Var, str2);
        return yzVar;
    }
}
