package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.util.Log;
import com.cinopsys.movieshows.R;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n7b {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;

    public static final void A(kld kldVar, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i) {
        et5Var.getClass();
        et5Var3.getClass();
        uu5Var.k0(-1936777113);
        int i2 = i | (uu5Var.g(kldVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.i(et5Var3) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1421812288, new qa0((Object) kldVar, (Object) et5Var2, (Object) et5Var3, (byte) 25), uu5Var), uu5Var, ((i2 >> 3) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((Object) kldVar, et5Var, (Object) et5Var2, (Object) et5Var3, i, (byte) 1);
        }
    }

    public static final void B(kld kldVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        kldVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-987666990);
        int i2 = (uu5Var.g(kldVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            yg7.e(8 | (i2 & 112) | ((i2 >> 3) & 896) | ((i2 << 3) & 7168), 0, et5Var, et5Var2, uu5Var, f0(kldVar, false, uu5Var), sr9Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mkd(kldVar, et5Var, et5Var2, sr9Var, i, (byte) 0);
        }
    }

    public static final void C(kld kldVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        kldVar.getClass();
        et5Var.getClass();
        uu5Var.k0(505910575);
        int i2 = (uu5Var.g(kldVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            yg7.f(8 | (i2 & 112) | (i2 & 896) | (i2 & 7168), 0, et5Var, et5Var2, uu5Var, f0(kldVar, true, uu5Var), sr9Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mkd(kldVar, et5Var, et5Var2, sr9Var, i, (byte) 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public static final void D(int i, cz2 cz2Var, uu5 uu5Var, sr9 sr9Var, String str) {
        int i2;
        String str2;
        uu5 uu5Var2;
        String strD0;
        ?? r0;
        uu5 uu5Var3;
        uu5Var.k0(-1124647367);
        byte b2 = 2;
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        boolean z = false;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                strD0 = ual.d0(R.string.saved_filters, uu5Var);
            } else {
                uu5Var.b0();
                strD0 = str;
            }
            uu5Var.s();
            sr9 sr9VarH0 = leg.H0(ttf.h(ttf.f(sr9Var, 1.0f), 40.0f), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            if (strD0 != null) {
                uu5Var.i0(-1685382891);
                t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.h;
                po5 po5Var = po5.z;
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                r0 = 1;
                r4h.b(strD0, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131004);
                uu5 uu5Var4 = uu5Var;
                uu5Var4.r(false);
                z = false;
                uu5Var3 = uu5Var4;
            } else {
                uu5 uu5Var5 = uu5Var;
                r0 = 1;
                uu5Var5.i0(-1685165550);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                ayc.k(uu5Var5, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true));
                uu5Var5.r(false);
                uu5Var3 = uu5Var5;
            }
            if (cz2Var == null) {
                uu5Var3.i0(-1685092701);
            } else {
                uu5Var3.i0(-1685092700);
                m26.f(null, ul8.N(-598319435, new xua(cz2Var, b2), uu5Var3), uu5Var3, 48, r0);
            }
            uu5Var3.r(z);
            uu5Var3.r(r0);
            str2 = strD0;
            uu5Var2 = uu5Var3;
        } else {
            uu5 uu5Var6 = uu5Var;
            uu5Var6.b0();
            str2 = str;
            uu5Var2 = uu5Var6;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) sr9Var, (Object) str2, (Object) cz2Var, i, (byte) 21);
        }
    }

    public static final void E(jpd jpdVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var2;
        jpd jpdVar2 = jpdVar;
        uu5 uu5Var2 = uu5Var;
        jpdVar2.getClass();
        et5Var.getClass();
        uu5Var2.k0(1972407224);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(jpdVar2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var2.i(et5Var2) ? 32 : 16;
        } else {
            et5Var2 = et5Var;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            long j = akd.n(uu5Var2).a;
            long j2 = akd.n(uu5Var2).s;
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            qg1 qg1Var = xe8.E;
            ee0 ee0Var = new ee0(10.0f, true, new ds());
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ayc.q(ttf.j(ttf.f(pr9Var, 1.0f), 56.0f, 0.0f, 2), false, null, null, et5Var2, 15), 16.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var2, 54);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH0);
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
            rs6.a(jn4.L(), null, ttf.p(pr9Var, 34.0f), j2, uu5Var2, 432, 0);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            jpdVar2 = jpdVar;
            long j3 = jpdVar2.b.a;
            z3g z3gVar = ipd.a;
            r4h.b(nxb.b((int) j3, true), null, akd.n(uu5Var2).q, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).f, uu5Var, 1572864, 24960, 110522);
            r4h.b(ual.d0(R.string.this_week, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).n, uu5Var, 0, 24960, 110586);
            uu5Var.r(true);
            ayc.k(uu5Var, new xj7(1.0f, true));
            F(jpdVar2.c, j2, j, null, uu5Var, 0);
            rs6.a(lt4.H(), null, ttf.p(pr9Var, 20.0f), akd.n(uu5Var).s, uu5Var, 432, 0);
            uu5Var.r(true);
            jz1.l(leg.H0(pr9Var, 16.0f, 0.0f, 2), 0.0f, wl2.c(0.08f, akd.n(uu5Var).q), uu5Var, 6, 2);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) jpdVar2, et5Var, sr9Var, i, (byte) 22);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void F(mx6 mx6Var, long j, long j2, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        Long lValueOf;
        uu5Var.k0(1440431017);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128) | 3072;
        boolean z = true;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            boolean z2 = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                Iterator it = mx6Var.iterator();
                if (it.hasNext()) {
                    lValueOf = Long.valueOf(((hn3) it.next()).b);
                    while (it.hasNext()) {
                        Long lValueOf2 = Long.valueOf(((hn3) it.next()).b);
                        if (lValueOf.compareTo(lValueOf2) < 0) {
                            lValueOf = lValueOf2;
                        }
                    }
                } else {
                    lValueOf = null;
                }
                objT = Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L);
                uu5Var.t0(objT);
            }
            long jLongValue = ((Number) objT).longValue();
            xhd xhdVarA = uhd.a(new ee0(3.0f, true, new ds()), xe8.F, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9Var2 = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var2);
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
            uu5Var.i0(1131447830);
            int i3 = 0;
            for (Object obj : mx6Var) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    bn1.b0();
                    throw null;
                }
                hn3 hn3Var = (hn3) obj;
                boolean z3 = z;
                long j3 = jLongValue;
                tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(sr9Var2, 4.0f), ((cf4) zsk.r(new cf4((28.0f * (jLongValue > 0 ? hn3Var.b / jLongValue : 0.0f)) + 0.0f), new cf4(2.0f))).q), ipd.d(hn3Var.b, i3 == ((k0) mx6Var).size() + (-1) ? j2 : j), khd.c(2.0f, 2.0f)));
                i3 = i4;
                z = z3;
                jLongValue = j3;
            }
            uu5Var.r(false);
            uu5Var.r(z);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fi9(mx6Var, j, j2, sr9Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x01fe  */
    public static final void G(final String str, final gt5 gt5Var, final et5 et5Var, final ck5 ck5Var, final String str2, final float f, final sr9 sr9Var, uu5 uu5Var, final int i) {
        jy1 jy1Var;
        boolean z;
        Object objT;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        ck5Var.getClass();
        str2.getClass();
        uu5Var2.k0(1176465122);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.g(str2) ? 16384 : 8192);
        if ((i & 196608) == 0) {
            i2 |= uu5Var2.d(f) ? 131072 : 65536;
        }
        if (uu5Var2.Y(i2 & 1, (599187 & i2) != 599186)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.r;
            long j2 = ((pl8) uu5Var2.k(zk4Var)).a.q;
            long j3 = ((pl8) uu5Var2.k(zk4Var)).a.s;
            e1g e1gVar = (e1g) uu5Var2.k(x13.m);
            Object objT2 = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (objT2 == jy1Var2) {
                int length = str.length();
                objT2 = tl8.B(new c4h(4, ual.c(length, length), str));
                uu5Var2.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            boolean z2 = (i2 & 14) == 4;
            Object objT3 = uu5Var2.T();
            if (z2 || objT3 == jy1Var2) {
                objT3 = new oc5(str, e4aVar, null, (byte) 1);
                uu5Var2.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var2, str);
            sr9 sr9VarH0 = leg.H0(v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.h(sr9Var, f)), m26.i(j, uu5Var2), qt.e), 12.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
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
            jw6 jw6VarQ = q7b.Q();
            pr9 pr9Var = pr9.q;
            rs6.a(jw6VarQ, null, ttf.p(pr9Var, 20.0f), j3, uu5Var2, 48, 0);
            ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
            c4h c4hVar = (c4h) e4aVar.getValue();
            sr9 sr9VarD = d77.d(new xj7(1.0f, true), ck5Var);
            t5h t5hVarA = t5h.a(((pl8) uu5Var2.k(zk4Var)).b.k, j2, 0L, null, null, 0L, null, 0L, null, null, 0, 16777214);
            h1g h1gVar = new h1g(j2);
            xd7 xd7Var = new xd7(0, 0, 7, 119);
            boolean zG = uu5Var2.g(e1gVar);
            Object objT4 = uu5Var2.T();
            if (zG) {
                jy1Var = jy1Var2;
            } else {
                jy1Var = jy1Var2;
                if (objT4 == jy1Var) {
                }
                vd7 vd7Var = new vd7((gt5) objT4, null, null, null, 62);
                if ((i2 & 112) == 32) {
                    z = true;
                } else {
                    z = false;
                }
                objT = uu5Var2.T();
                if (z || objT == jy1Var) {
                    objT = new fp2(gt5Var, e4aVar, (byte) 11);
                    uu5Var2.t0(objT);
                }
                dbg.h(c4hVar, (gt5) objT, sr9VarD, false, t5hVarA, xd7Var, vd7Var, true, 0, 0, null, null, null, h1gVar, ul8.N(-165513055, new nc5(str2, j3, e4aVar, (byte) 1), uu5Var2), uu5Var, 102236160, 196608, 15896);
                ick.g(et5Var, ttf.p(pr9Var, 32.0f), false, null, null, null, ul8.N(-1050991456, new e11(j3, (byte) 6), uu5Var), uu5Var, ((i2 >> 6) & 14) | 1572864, 60);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
            }
            objT4 = new h21(e1gVar, (byte) 2);
            uu5Var2.t0(objT4);
            vd7 vd7Var2 = new vd7((gt5) objT4, null, null, null, 62);
            if ((i2 & 112) == 32) {
                z = true;
            } else {
                z = false;
            }
            objT = uu5Var2.T();
            if (z) {
                objT = new fp2(gt5Var, e4aVar, (byte) 11);
                uu5Var2.t0(objT);
            } else {
                objT = new fp2(gt5Var, e4aVar, (byte) 11);
                uu5Var2.t0(objT);
            }
            dbg.h(c4hVar, (gt5) objT, sr9VarD, false, t5hVarA, xd7Var, vd7Var2, true, 0, 0, null, null, null, h1gVar, ul8.N(-165513055, new nc5(str2, j3, e4aVar, (byte) 1), uu5Var2), uu5Var, 102236160, 196608, 15896);
            ick.g(et5Var, ttf.p(pr9Var, 32.0f), false, null, null, null, ul8.N(-1050991456, new e11(j3, (byte) 6), uu5Var), uu5Var, ((i2 >> 6) & 14) | 1572864, 60);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: jsd
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    n7b.G(str, gt5Var, et5Var, ck5Var, str2, f, sr9Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void H(float f, long j, uu5 uu5Var, int i, int i2) {
        uu5Var.k0(-1152705604);
        int i3 = (((i2 & 2) == 0 && uu5Var.f(j)) ? 32 : 16) | i;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
                int i4 = i2 & 2;
            } else if ((i2 & 2) != 0) {
                j = ((pl8) uu5Var.k(sl8.a)).b.l.b.d;
            }
            uu5Var.s();
            fk2.s(4.0f, ttf.h(ttf.f(pr9.q, f), ((w04) uu5Var.k(x13.e)).N(j)), uu5Var, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        long j2 = j;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new voc(f, j2, i, i2);
        }
    }

    public static final void I(List list, ut5 ut5Var, ut5 ut5Var2, wt5 wt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        Object p9Var;
        ee0 ee0Var;
        ut5Var.getClass();
        ut5Var2.getClass();
        uu5Var.k0(-1483272427);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.i(ut5Var) ? 32 : 16) | (uu5Var.i(ut5Var2) ? 256 : 128) | (uu5Var.i(wt5Var) ? 2048 : 1024) | 221184;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            boolean zI = ((i2 & 14) == 4) | uu5Var.i(a6aVar) | ((i2 & 112) == 32) | ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                ee0Var = ee0Var2;
                p9Var = new p9((Object) list, (Object) wt5Var, (Object) a6aVar, (Object) ut5Var, (Object) ut5Var2, (byte) 16);
                uu5Var.t0(p9Var);
            } else {
                p9Var = objT;
                ee0Var = ee0Var2;
            }
            gk7.d(sr9VarF, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) p9Var, uu5Var, 24960, 0, 1002);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Object) list, (Object) ut5Var, (Object) ut5Var2, (Object) wt5Var, sr9Var2, i, (byte) 1);
        }
    }

    public static final Object J(vkc vkcVar, String str, bn6 bn6Var) {
        fy1 fy1Var = new fy1(1, ayc.J(bn6Var));
        fy1Var.w();
        ou1.Companion.getClass();
        ou1 ou1Var = ou1.CACHED_OR_FETCHED;
        byte b2 = 4;
        pq6 pq6Var = new pq6(new ek1(fy1Var, b2), new ek1(fy1Var, (byte) 5), b2);
        str.getClass();
        ou1Var.getClass();
        vkcVar.z.d(str, ou1Var, vkcVar.M.a().b, vkcVar.f(), false, pq6Var);
        return fy1Var.t();
    }

    public static final void K(ha7 ha7Var, id7 id7Var, id7 id7Var2, String str) {
        i9e i9eVarE = id7Var2.e();
        i9eVarE.getClass();
        ha7Var.getClass();
        ual.R(ha7Var, i9eVarE);
        if (zsk.k(i9eVarE).contains(str)) {
            String strA = id7Var.e().a();
            String strA2 = id7Var2.e().a();
            throw new db7(tb2.q(tb2.t("Class '", strA2, "' cannot be serialized ", (ha7Var.a.g == ig2.t && e77.i(strA, strA2)) ? "in ALL_JSON_OBJECTS class discriminator mode" : bjb.h('\'', "as base class '", strA), " because it has property name that conflicts with JSON class discriminator '"), str, "'."), "You can either change class discriminator in JsonConfiguration, or rename property with @SerialName annotation.");
        }
    }

    public static final jtd L(jtd jtdVar) {
        dvf dvfVar = dvf.t;
        return jtd.a(jtdVar, null, dvfVar, dvfVar, dvfVar, null, false, false, null, null, null, null, null, null, null, null, false, null, false, null, 524001);
    }

    public static final jtd M(jtd jtdVar, String str) {
        return jtd.a(n0(jtdVar), str, null, null, null, null, false, false, null, null, null, null, null, null, null, null, false, null, false, null, 491358);
    }

    public static final x73 N(itd itdVar) {
        int iOrdinal = itdVar.ordinal();
        if (iOrdinal == 2) {
            return x73.q;
        }
        if (iOrdinal == 3) {
            return x73.t;
        }
        if (iOrdinal != 4) {
            return null;
        }
        return x73.u;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final lid P(wa7 wa7Var) {
        Long lValueOf;
        wa7Var.getClass();
        if (wa7Var instanceof mb7) {
            return hid.a;
        }
        if (wa7Var instanceof zb7) {
            zb7 zb7Var = (zb7) wa7Var;
            if (zb7Var.f()) {
                return new kid(zb7Var.d());
            }
            Boolean boolD = xa7.d(zb7Var);
            if (boolD != null) {
                return new eid(boolD.booleanValue());
            }
            try {
                lValueOf = Long.valueOf(xa7.i(zb7Var));
            } catch (ua7 unused) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                return new gid(lValueOf.longValue());
            }
            Double dP0 = ddg.p0(zb7Var.d());
            if (dP0 != null) {
                return new fid(dP0.doubleValue());
            }
        } else {
            if (wa7Var instanceof pb7) {
                ArrayList arrayList = new ArrayList();
                for (Map.Entry entry : ((Map) wa7Var).entrySet()) {
                    String str = (String) entry.getKey();
                    lid lidVarP = P((wa7) entry.getValue());
                    k3b k3bVar = lidVarP != null ? new k3b(str, lidVarP) : null;
                    if (k3bVar != null) {
                        arrayList.add(k3bVar);
                    }
                }
                return new jid(jk8.b0(arrayList));
            }
            if (!(wa7Var instanceof ja7)) {
                qp3.c();
                return null;
            }
            Iterable<wa7> iterable = (Iterable) wa7Var;
            ArrayList arrayList2 = new ArrayList(rl2.t0(iterable, 10));
            for (wa7 wa7Var2 : iterable) {
                pb7 pb7Var = wa7Var2 instanceof pb7 ? (pb7) wa7Var2 : null;
                arrayList2.add(pb7Var != null ? P(pb7Var) : null);
            }
            int i = 0;
            if (!arrayList2.isEmpty()) {
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    if (!(((lid) obj) instanceof jid)) {
                        arrayList2 = null;
                        break;
                    }
                }
            }
            if (arrayList2 != null) {
                ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    lid lidVar = (lid) obj2;
                    lidVar.getClass();
                    arrayList3.add(((jid) lidVar).a);
                }
                return new iid(arrayList3);
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x005c A[LOOP:0: B:21:0x004e->B:24:0x005c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:28:0x0031 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x003b -> B:18:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object Q(defpackage.ujg r6, defpackage.bd1 r7) {
        /*
            boolean r0 = r7 instanceof defpackage.kfd
            if (r0 == 0) goto L13
            r0 = r7
            kfd r0 = (defpackage.kfd) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            kfd r0 = new kfd
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.w
            int r1 = r0.x
            r2 = 1
            if (r1 == 0) goto L2e
            if (r1 != r2) goto L27
            ujg r6 = r0.v
            defpackage.d26.N(r7)
            goto L3e
        L27:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L2e:
            defpackage.d26.N(r7)
        L31:
            r0.v = r6
            r0.x = r2
            java.lang.Object r7 = defpackage.ujg.e(r6, r0)
            jc3 r1 = defpackage.jc3.q
            if (r7 != r1) goto L3e
            return r1
        L3e:
            bmb r7 = (defpackage.bmb) r7
            int r1 = r7.d
            java.util.List r7 = r7.a
            r1 = r1 & 66
            if (r1 == 0) goto L31
            int r1 = r7.size()
            r3 = 0
            r4 = r3
        L4e:
            if (r4 >= r1) goto L5f
            java.lang.Object r5 = r7.get(r4)
            jmb r5 = (defpackage.jmb) r5
            boolean r5 = defpackage.q7b.B(r5)
            if (r5 == 0) goto L31
            int r4 = r4 + 1
            goto L4e
        L5f:
            java.lang.Object r6 = r7.get(r3)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n7b.Q(ujg, bd1):java.lang.Object");
    }

    public static final RenderEffect R(RenderEffect renderEffect, RenderEffect renderEffect2, int i, long j) {
        renderEffect.getClass();
        renderEffect2.getClass();
        if ((9223372034707292159L & j) != 9205357640488583168L && !rma.c(j, 0L)) {
            renderEffect2 = ad4.e(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), renderEffect2, 8);
        }
        return ad4.b(i, renderEffect, renderEffect2);
    }

    public static final void S(dtk dtkVar) {
        dtkVar.getClass();
        if (dtkVar instanceof n9e) {
            ds.r("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (dtkVar instanceof zqb) {
            ds.r("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        } else if (dtkVar instanceof umb) {
            ds.r("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    public static final String T(ha7 ha7Var, i9e i9eVar) {
        i9eVar.getClass();
        ha7Var.getClass();
        for (Annotation annotation : i9eVar.getAnnotations()) {
            if (annotation instanceof na7) {
                return ((na7) annotation).discriminator();
            }
        }
        return ha7Var.a.e;
    }

    public static Object U(Class cls, Class cls2) {
        try {
            return cls.asSubclass(cls2).getConstructor(null).newInstance(null);
        } catch (Exception e) {
            throw new ServiceConfigurationError("Provider " + cls.getName() + " could not be instantiated.", e);
        }
    }

    public static final jw6 V() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Rounded.Person", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(12.0f, 12.0f);
        q6bVarI.e(2.21f, 0.0f, 4.0f, -1.79f, 4.0f, -4.0f);
        q6bVarI.m(-1.79f, -4.0f, -4.0f, -4.0f);
        q6bVarI.m(-4.0f, 1.79f, -4.0f, 4.0f);
        q6bVarI.m(1.79f, 4.0f, 4.0f, 4.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 14.0f);
        q6bVarI.e(-2.67f, 0.0f, -8.0f, 1.34f, -8.0f, 4.0f);
        q6bVarI.o(1.0f);
        q6bVarI.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
        q6bVarI.g(14.0f);
        q6bVarI.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
        q6bVarI.o(-1.0f);
        q6bVarI.e(0.0f, -2.66f, -5.33f, -4.0f, -8.0f, -4.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final void W(String str) {
        throw new IllegalArgumentException(lra.p("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
    }

    public static final void X(ze zeVar, a6a a6aVar, ut5 ut5Var, wt5 wt5Var) {
        if (zeVar.d()) {
            rh9.a(a6aVar, zeVar.b, wh9.t, zeVar.d, false, null, zeVar.e, zeVar.f, null, null, zeVar.i, null, null, null, null, null, zeVar.m, null, null, false, 228760);
            ut5Var.p(zeVar.b, null);
        } else if (zeVar.b()) {
            String str = zeVar.j;
            Integer num = zeVar.k;
            Integer num2 = zeVar.l;
            if (str == null || num == null || num2 == null) {
                return;
            }
            wt5Var.n(str, num, num2, null);
        }
    }

    public static final float Y(uu5 uu5Var) {
        float fC = v8k.c(uu5Var);
        WeakHashMap weakHashMap = mak.w;
        float fD = nal.c(e9e.j(uu5Var).f, uu5Var).d();
        float f = ((Configuration) uu5Var.k(st.a)).screenHeightDp;
        float f2 = fD + 120.0f + 0.0f;
        if (cf4.b(fC, 600.0f) < 0 || cf4.b(f, 480.0f) < 0) {
            return f2;
        }
        return ((cf4) zsk.x(new cf4((fC / 2.5f) + 0.0f), new cf4(f2), (cf4) pv2.m0(new cf4(f2), new cf4((f * 0.4f) + 0.0f)))).q;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00dd A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x00de A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object Z(g4d g4dVar, et5 et5Var, ut5 ut5Var, ja3 ja3Var) {
        p3d p3dVar;
        m1d m1dVar;
        Object objP;
        ut5 ut5Var2;
        g4d g4dVar2;
        m1d m1dVar2;
        if (ja3Var instanceof p3d) {
            p3dVar = (p3d) ja3Var;
            int i = p3dVar.A;
            if ((i & Integer.MIN_VALUE) != 0) {
                p3dVar.A = i - Integer.MIN_VALUE;
            } else {
                p3dVar = new p3d(ja3Var);
            }
        } else {
            p3dVar = new p3d(ja3Var);
        }
        Object obj = p3dVar.z;
        int i2 = p3dVar.A;
        Object obj2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj);
            m1dVar = new m1d();
            int i3 = g4dVar.u.get();
            m1dVar.q = i3;
            Integer num = new Integer(i3);
            p3dVar.v = g4dVar;
            p3dVar.w = et5Var;
            p3dVar.x = (ojg) ut5Var;
            p3dVar.y = m1dVar;
            p3dVar.A = 1;
            objP = ut5Var.p(num, p3dVar);
            ut5Var2 = ut5Var;
            if (objP != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            m1d m1dVar3 = p3dVar.y;
            ut5 ut5Var3 = (ut5) p3dVar.x;
            et5Var = (et5) p3dVar.w;
            g4d g4dVar3 = p3dVar.v;
            d26.N(obj);
            m1dVar = m1dVar3;
            g4dVar = g4dVar3;
            objP = obj;
            ut5Var2 = ut5Var3;
        } else {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            m1dVar2 = (m1d) p3dVar.w;
            g4dVar2 = p3dVar.v;
            d26.N(obj);
        }
        if (g4dVar2.u.get() == m1dVar2.q) {
            return obj;
        }
        return null;
        if (g4dVar.u.get() == m1dVar.q) {
            return objP;
        }
        se8 se8Var = se8.VERBOSE;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), "Remote config changed while reading " + ((String) et5Var.b()) + "; reading it again.");
        }
        int i4 = g4dVar.u.get();
        m1dVar.q = i4;
        Object num2 = new Integer(i4);
        p3dVar.v = g4dVar;
        p3dVar.w = m1dVar;
        p3dVar.x = null;
        p3dVar.y = null;
        p3dVar.A = 2;
        Object objP2 = ut5Var2.p(num2, p3dVar);
        if (objP2 != obj2) {
            g4dVar2 = g4dVar;
            m1dVar2 = m1dVar;
            obj = objP2;
            if (g4dVar2.u.get() == m1dVar2.q) {
                return obj;
            }
            return null;
        }
        return obj2;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x036e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0389  */
    /* JADX WARN: Code duplicated, block: B:112:0x0397  */
    /* JADX WARN: Code duplicated, block: B:115:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:116:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:121:0x03bf  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(snc sncVar, qmc qmcVar, List list, wt5 wt5Var, uu5 uu5Var, int i) {
        ish hshVar;
        ish ishVar;
        int i2;
        int i3;
        pr9 pr9Var;
        wt5 wt5Var2;
        boolean z;
        int i4;
        int i5;
        boolean z2;
        byte b2;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        ypa ypaVar;
        wt5 wt5Var3;
        boolean z6;
        et5 et5Var;
        boolean z7;
        String str2;
        et5 et5Var2;
        qmc qmcVar2 = qmcVar;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-936344435);
        int i6 = i | (uu5Var2.i(sncVar) ? 4 : 2) | (uu5Var2.i(qmcVar2) ? 32 : 16) | (uu5Var2.g(list) ? 256 : 128) | (uu5Var2.g(wt5Var) ? 2048 : 1024);
        if (uu5Var2.Y(i6 & 1, (i6 & 1171) != 1170)) {
            uu5Var2.d0();
            if ((i & 1) != 0 && !uu5Var2.D()) {
                uu5Var2.b0();
            }
            uu5Var2.s();
            ipc ipcVarY = fcb.Y(sncVar);
            int i7 = sncVar.q0;
            int i8 = sncVar.p0;
            int i9 = sncVar.G;
            int iOrdinal = ipcVarY.ordinal();
            if (iOrdinal == 0) {
                hshVar = esh.a;
            } else if (iOrdinal == 1) {
                hshVar = new hsh(null, i9);
            } else if (iOrdinal == 2) {
                hshVar = new gsh(null, i9);
            } else if (iOrdinal == 3) {
                hshVar = dsh.a;
            } else {
                if (iOrdinal != 4) {
                    qp3.c();
                    return;
                }
                hshVar = csh.a;
            }
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 20.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(new ee0(16.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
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
            boolean zG = sncVar.G();
            jy1 jy1Var = a13.a;
            if (zG) {
                uu5Var2.i0(-1405616143);
                ish ishVar2 = hshVar;
                boolean zH = sncVar.H();
                boolean z8 = sncVar.z > 0 && !sncVar.H();
                Double dH = sncVar.h();
                boolean z9 = sncVar.P;
                boolean zJ = sncVar.j();
                et5 et5Var3 = qmcVar2.e;
                et5 et5Var4 = qmcVar2.k;
                et5 et5Var5 = qmcVar2.s;
                et5 et5Var6 = qmcVar2.L;
                et5 et5Var7 = qmcVar2.T;
                if (et5Var7 == null) {
                    uu5Var2.i0(-623853475);
                    Object objT = uu5Var2.T();
                    if (objT == jy1Var) {
                        objT = new noc((byte) 2);
                        uu5Var2.t0(objT);
                    }
                    et5Var2 = (et5) objT;
                    uu5Var2.r(false);
                } else {
                    et5Var6 = et5Var6;
                    uu5Var2.i0(-1405598371);
                    uu5Var2.r(false);
                    et5Var2 = et5Var7;
                }
                et5 et5Var8 = et5Var2;
                wt5Var2 = null;
                z = true;
                ishVar = ishVar2;
                pr9Var = pr9Var2;
                z4 = false;
                i2 = i7;
                i3 = i8;
                m20.i(zH, z8, dH, false, z9, zJ, et5Var3, et5Var4, et5Var5, et5Var6, et5Var8, qmcVar2.o, qmcVar2.n, sncVar.k0, false, null, null, null, null, uu5Var, 0, 507904);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                ishVar = hshVar;
                i2 = i7;
                i3 = i8;
                pr9Var = pr9Var2;
                wt5Var2 = null;
                z = true;
                if (sncVar.C()) {
                    uu5Var2.i0(-1405590080);
                    m20.e(sncVar.B, sncVar.h(), qmcVar2.e, qmcVar2.f, qmcVar2.s, qmcVar2.T, qmcVar2.k, false, sncVar.j(), qmcVar2.L, qmcVar2.x, sncVar.c0, null, qmcVar2.n, sncVar.k0, false, null, null, uu5Var, 0, 0, 495616);
                    uu5Var2 = uu5Var;
                    z4 = false;
                    uu5Var2.r(false);
                } else {
                    if (sncVar.b == wh9.z) {
                        uu5Var2.i0(-1405563745);
                        et5 et5Var9 = qmcVar2.R;
                        if (et5Var9 == null) {
                            uu5Var2.i0(-622749379);
                            Object objT2 = uu5Var2.T();
                            if (objT2 == jy1Var) {
                                objT2 = new noc((byte) 3);
                                uu5Var2.t0(objT2);
                            }
                            et5Var9 = (et5) objT2;
                            z3 = false;
                        } else {
                            z3 = false;
                            uu5Var2.i0(-1405562662);
                        }
                        uu5Var2.r(z3);
                        m20.g(et5Var9, null, qmcVar2.Q, sncVar.g0, qmcVar2.n, sncVar.k0, qmcVar2.L, sncVar.j(), qmcVar2.S, sncVar.e0, qmcVar2.K, sncVar.h0, uu5Var, 0);
                        uu5Var2 = uu5Var;
                        z4 = false;
                        uu5Var2.r(false);
                        qmcVar2 = qmcVar;
                    } else {
                        uu5Var2.i0(-1405543181);
                        i4 = i3;
                        i5 = i2;
                        z2 = false;
                        b2 = 4;
                        qmcVar2 = qmcVar;
                        v(sncVar, qmcVar2, null, list, uu5Var2, (i6 & 126) | ((i6 << 3) & 7168));
                        uu5Var2.r(false);
                    }
                    if (sncVar.B() && (sncVar.F() || sncVar.I())) {
                        uu5Var2.i0(-621791696);
                        Float fW0 = a7e.w0(i4, i5);
                        et5 et5Var10 = qmcVar2.e;
                        et5 et5Var11 = qmcVar2.k;
                        ish ishVar3 = ishVar;
                        boolean zI = uu5Var2.i(ishVar3) | uu5Var2.i(qmcVar2);
                        Object objT3 = uu5Var2.T();
                        if (zI || objT3 == jy1Var) {
                            objT3 = new d8c(ishVar3, qmcVar2, (byte) 12);
                            uu5Var2.t0(objT3);
                        }
                        et5 et5Var12 = (et5) objT3;
                        et5 et5Var13 = qmcVar2.e;
                        et5 et5Var14 = qmcVar2.a;
                        et5 et5Var15 = qmcVar2.b;
                        et5 et5Var16 = qmcVar2.d;
                        if (et5Var11 == null) {
                            uu5Var2.i0(-620767363);
                            Object objT4 = uu5Var2.T();
                            if (objT4 == jy1Var) {
                                objT4 = new noc(b2);
                                uu5Var2.t0(objT4);
                            }
                            et5Var = (et5) objT4;
                            z6 = false;
                            uu5Var2.r(false);
                        } else {
                            z6 = z2;
                            uu5Var2.i0(-1405498943);
                            uu5Var2.r(z6);
                            et5Var = et5Var11;
                        }
                        boolean z10 = et5Var11 != null ? z : z6;
                        et5 et5Var17 = qmcVar2.w;
                        boolean z11 = sncVar.l0;
                        et5 et5Var18 = qmcVar2.f;
                        if (fW0 == null) {
                            uu5Var2.i0(-620409717);
                            z7 = false;
                            uu5Var2.r(false);
                            str2 = wt5Var2;
                        } else {
                            uu5Var2.i0(-620409716);
                            String strU = m20.u(a7e.x0(i4, i5), uu5Var2);
                            z7 = false;
                            uu5Var2.r(false);
                            str2 = strU;
                        }
                        z5 = z7;
                        uu5 uu5Var3 = uu5Var2;
                        m20.c(ishVar3, null, et5Var10, et5Var12, et5Var13, et5Var14, et5Var15, et5Var16, et5Var, false, z10, false, et5Var17, z11, et5Var18, fW0, str2, !fcb.I(sncVar), ttf.f(pr9Var, 1.0f), uu5Var3, 56, 100663296, 2560);
                        uu5Var2 = uu5Var3;
                        uu5Var2.r(z5);
                    } else {
                        z5 = z2;
                        uu5Var2.i0(-620116673);
                        uu5Var2.r(z5);
                    }
                    if (!sncVar.F() || sncVar.I()) {
                        boolean zF = sncVar.F();
                        String str3 = sncVar.r;
                        Integer num = sncVar.q;
                        str = sncVar.d;
                        if (str == null) {
                            str = sncVar.c;
                        }
                        ypaVar = new ypa(zF, str3, num, str, sncVar.e);
                    } else {
                        ypaVar = wt5Var2;
                    }
                    if (ypaVar == 0) {
                        uu5Var2.i0(-619964526);
                        uu5Var2.r(z5);
                    } else {
                        uu5Var2.i0(-619964525);
                        boolean z12 = sncVar.m0;
                        boolean z13 = sncVar.n0;
                        if (wt5Var == null && sncVar.o0) {
                            wt5Var3 = wt5Var;
                        } else {
                            wt5Var3 = wt5Var2;
                        }
                        k2a.l(ypaVar, z12, z13, wt5Var3, null, 0.0f, uu5Var2, 0, 48);
                        uu5Var2.r(z5);
                    }
                    uu5Var2.r(z);
                }
            }
            z2 = z4;
            i4 = i3;
            i5 = i2;
            b2 = 4;
            if (sncVar.B()) {
                z5 = z2;
                uu5Var2.i0(-620116673);
                uu5Var2.r(z5);
            } else {
                z5 = z2;
                uu5Var2.i0(-620116673);
                uu5Var2.r(z5);
            }
            if (sncVar.F()) {
                boolean zF2 = sncVar.F();
                String str4 = sncVar.r;
                Integer num2 = sncVar.q;
                str = sncVar.d;
                if (str == null) {
                    str = sncVar.c;
                }
                ypaVar = new ypa(zF2, str4, num2, str, sncVar.e);
            } else {
                boolean zF3 = sncVar.F();
                String str5 = sncVar.r;
                Integer num3 = sncVar.q;
                str = sncVar.d;
                if (str == null) {
                    str = sncVar.c;
                }
                ypaVar = new ypa(zF3, str5, num3, str, sncVar.e);
            }
            if (ypaVar == 0) {
                uu5Var2.i0(-619964526);
                uu5Var2.r(z5);
            } else {
                uu5Var2.i0(-619964525);
                boolean z14 = sncVar.m0;
                boolean z15 = sncVar.n0;
                if (wt5Var == null) {
                    wt5Var3 = wt5Var2;
                } else {
                    wt5Var3 = wt5Var2;
                }
                k2a.l(ypaVar, z14, z15, wt5Var3, null, 0.0f, uu5Var2, 0, 48);
                uu5Var2.r(z5);
            }
            uu5Var2.r(z);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 27, i, (Object) sncVar, (Object) qmcVar, (Object) list, (Object) wt5Var);
        }
    }

    public static final void a0(int[] iArr, int[] iArr2, i9e i9eVar) {
        i9eVar.getClass();
        ArrayList arrayList = new ArrayList();
        int length = iArr2.length;
        for (int i = 0; i < length; i++) {
            int i2 = iArr2[i] & (~iArr[i]);
            if (i2 != 0) {
                for (int i3 = 0; i3 < 32; i3++) {
                    if ((i2 & 1) != 0) {
                        arrayList.add(i9eVar.g((i << 5) + i3));
                    }
                    i2 >>>= 1;
                }
            }
        }
        throw new aq9(i9eVar.a(), arrayList);
    }

    public static final void b(int i, uu5 uu5Var) {
        uu5Var.k0(-463353120);
        if (uu5Var.Y(i & 1, i != 0)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var, 1.0f), 0.0f, 12.0f, 1);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            tn1.a(0, uu5Var, v76.w(dtk.g(ttf.h(ttf.t(pr9Var, 36.0f), 4.0f), khd.b(2.0f)), wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.q), qt.e));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new adb(i, (byte) 13);
        }
    }

    public static final void b0(wa7 wa7Var, String str) {
        wa7Var.getClass();
        throw new db7("Class with serial name " + str + " cannot be serialized polymorphically because it is represented as " + r1d.a(wa7Var.getClass()).d() + '.', "Make sure that its JsonTransformingSerializer returns JsonObject, so class discriminator can be added to it.");
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:38:0x0067  */
    /* JADX WARN: Code duplicated, block: B:41:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:46:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:50:0x01af  */
    /* JADX WARN: Code duplicated, block: B:52:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:55:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:56:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:58:0x021e  */
    /* JADX WARN: Code duplicated, block: B:61:0x022a  */
    /* JADX WARN: Code duplicated, block: B:63:? A[RETURN, SYNTHETIC] */
    public static final void c(String str, et5 et5Var, et5 et5Var2, boolean z, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        int i3;
        boolean z2;
        int i4;
        boolean z3;
        sr9 sr9Var2;
        boolean z4;
        f0d f0dVarW;
        boolean z5;
        boolean z6;
        za7 za7Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1461625735);
        if ((i & 6) == 0) {
            i3 = (uu5Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var2.i(et5Var2) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 == 0) {
            if ((i & 3072) == 0) {
                z2 = z;
                i3 |= uu5Var2.h(z2) ? 2048 : 1024;
            }
            i4 = i3 | 24576;
            if ((i4 & 9363) != 9362) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var2.Y(i4 & 1, z3)) {
                if (i5 != 0) {
                    z5 = true;
                } else {
                    z5 = z2;
                }
                pr9 pr9Var = pr9.q;
                sr9 sr9VarF0 = leg.F0(hoe.X(ttf.d(pr9Var, 1.0f)), 16.0f);
                bo2 bo2VarA = zn2.a(jn4.e, xe8.H, uu5Var2, 54);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
                u03.d.getClass();
                uu5Var2.m0();
                z6 = uu5Var2.T;
                za7Var = ci7.l0;
                if (z6) {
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
                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                String strD0 = ual.d0(R.string.error, uu5Var2);
                zk4 zk4Var = sl8.a;
                r4h.b(strD0, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.f, uu5Var, 1572864, 0, 131006);
                ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
                r4h.b(str, null, wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var)).a.o), null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, i4 & 14, 0, 130042);
                uu5Var2 = uu5Var;
                ayc.k(uu5Var2, ttf.h(pr9Var, 24.0f));
                xhd xhdVarA = uhd.a(new ee0(16.0f, true, new ds()), xe8.D, uu5Var2, 6);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, xhdVarA);
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                if (z5) {
                    uu5Var2.i0(381784902);
                    rpe.j(et5Var2, null, false, null, null, null, null, null, null, lyb.z, uu5Var2, ((i4 >> 6) & 14) | 805306368, 510);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(381922325);
                    uu5Var2.r(false);
                }
                rpe.j(et5Var, null, false, null, null, null, null, null, null, lyb.A, uu5Var2, ((i4 >> 3) & 14) | 805306368, 510);
                uu5Var2.r(true);
                uu5Var2.r(true);
                sr9Var2 = pr9Var;
                z4 = z5;
            } else {
                uu5Var2.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ux1(str, et5Var, et5Var2, z4, sr9Var2, i, i2);
            }
        }
        i3 |= 3072;
        z2 = z;
        i4 = i3 | 24576;
        if ((i4 & 9363) != 9362) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var2.Y(i4 & 1, z3)) {
            if (i5 != 0) {
                z5 = true;
            } else {
                z5 = z2;
            }
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF3 = leg.F0(hoe.X(ttf.d(pr9Var2, 1.0f)), 16.0f);
            bo2 bo2VarA2 = zn2.a(jn4.e, xe8.H, uu5Var2, 54);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, sr9VarF3);
            u03.d.getClass();
            uu5Var2.m0();
            z6 = uu5Var2.T;
            za7Var = ci7.l0;
            if (z6) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, bo2VarA2);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF4);
            String strD1 = ual.d0(R.string.error, uu5Var2);
            zk4 zk4Var2 = sl8.a;
            r4h.b(strD1, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var2)).b.f, uu5Var, 1572864, 0, 131006);
            ayc.k(uu5Var, ttf.h(pr9Var2, 8.0f));
            r4h.b(str, null, wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var2)).a.o), null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var2)).b.k, uu5Var, i4 & 14, 0, 130042);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, ttf.h(pr9Var2, 24.0f));
            xhd xhdVarA2 = uhd.a(new ee0(16.0f, true, new ds()), xe8.D, uu5Var2, 6);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var2, pr9Var2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var5, uu5Var2, xhdVarA2);
            tl8.P(e00Var6, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var7, uu5Var2);
            tl8.P(e00Var8, uu5Var2, sr9VarF5);
            if (z5) {
                uu5Var2.i0(381784902);
                rpe.j(et5Var2, null, false, null, null, null, null, null, null, lyb.z, uu5Var2, ((i4 >> 6) & 14) | 805306368, 510);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(381922325);
                uu5Var2.r(false);
            }
            rpe.j(et5Var, null, false, null, null, null, null, null, null, lyb.A, uu5Var2, ((i4 >> 3) & 14) | 805306368, 510);
            uu5Var2.r(true);
            uu5Var2.r(true);
            sr9Var2 = pr9Var2;
            z4 = z5;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            z4 = z2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ux1(str, et5Var, et5Var2, z4, sr9Var2, i, i2);
        }
    }

    public static final void c0(int i, int i2, i9e i9eVar) {
        i9eVar.getClass();
        ArrayList arrayList = new ArrayList();
        int i3 = i2 & (~i);
        for (int i4 = 0; i4 < 32; i4++) {
            if ((i3 & 1) != 0) {
                arrayList.add(i9eVar.g(i4));
            }
            i3 >>>= 1;
        }
        throw new aq9(i9eVar.a(), arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v18, types: [uu5] */
    /* JADX WARN: Type inference failed for: r11v17, types: [uu5] */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r15v15 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r8v1, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v10, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v11, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v12, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v13, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v14, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v15, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v16, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v17, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v18, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v19, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v21, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v22, types: [uu5] */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v33 */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v35 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v37 */
    /* JADX WARN: Type inference failed for: r8v38 */
    /* JADX WARN: Type inference failed for: r8v39 */
    /* JADX WARN: Type inference failed for: r8v40 */
    /* JADX WARN: Type inference failed for: r8v41 */
    /* JADX WARN: Type inference failed for: r8v42 */
    /* JADX WARN: Type inference failed for: r8v43 */
    /* JADX WARN: Type inference failed for: r8v44 */
    /* JADX WARN: Type inference failed for: r8v7, types: [uu5] */
    public static final void d(snc sncVar, wv0 wv0Var, et5 et5Var, boolean z, uu5 uu5Var, int i) {
        et5 et5Var2;
        boolean z2;
        snc sncVar2;
        ?? r8;
        e00 e00Var;
        wh9 wh9Var;
        ?? r2;
        ?? r9;
        float f;
        wh9 wh9Var2;
        pr9 pr9Var;
        ?? r10;
        String strV;
        ?? r11;
        ?? r12;
        ?? r13;
        ?? r14;
        ?? r15;
        uu5 uu5Var2;
        boolean z3;
        uu5 uu5Var3 = uu5Var;
        e00 e00Var2 = akd.w;
        e00 e00Var3 = akd.z;
        e00 e00Var4 = akd.x;
        e00 e00Var5 = akd.y;
        wh9 wh9Var3 = sncVar.b;
        uu5Var3.k0(-700047254);
        int i2 = i | (uu5Var3.i(sncVar) ? 4 : 2) | (uu5Var3.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 32 : 16) | (uu5Var3.i(et5Var) ? 256 : 128) | (uu5Var3.h(z) ? 2048 : 1024);
        if (uu5Var3.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Context context = (Context) uu5Var3.k(st.b);
            wh9 wh9Var4 = sncVar.b;
            Double d2 = sncVar.f;
            boolean z4 = sncVar.h0;
            String strR = e77.R(wh9Var4, sncVar.q, sncVar.k, sncVar.a, uu5Var, 0);
            fw0 fw0VarO = e77.O(wv0Var);
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.f(pr9Var2, 1.0f), 20.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(new ee0(16.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z5 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z5) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var5, uu5Var, xhdVarA);
            tl8.P(e00Var4, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var2, uu5Var, sr9VarF0);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var5, uu5Var, wa9VarC);
            tl8.P(e00Var4, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var2, uu5Var, sr9VarF1);
            sr9 sr9VarH = ttf.h(ttf.t(pr9Var2, 72.0f), 108.0f);
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            zk4 zk4Var = sl8.a;
            gjg.a(sr9VarH, z3gVar, wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.r), 0L, 0.0f, 2.0f, null, ul8.N(1186125807, new nd9((Object) strR, (Object) context, (Object) sncVar, (byte) 21), uu5Var), uu5Var, 12779526, 88);
            r9g.c(sncVar.C, sncVar.d0, tl8.G(leg.J0(yn1.a.a(pr9Var2, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), sncVar.e0, sncVar.j(), sncVar.k0, false, sncVar.D, sncVar.E, null, uu5Var, 0, 576);
            uu5Var.r(true);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var5, uu5Var, bo2VarA);
            tl8.P(e00Var4, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var2, uu5Var, sr9VarF2);
            r4h.b(sncVar.c, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.h, uu5Var, 1572864, 24960, 110522);
            uu5 uu5Var4 = uu5Var;
            wh9 wh9Var5 = wh9Var3;
            if (wh9Var5 == wh9.z) {
                uu5Var4.i0(1892629394);
                if (z4) {
                    uu5Var4.i0(1892658720);
                    H(0.45f, 0L, uu5Var4, 6, 2);
                    uu5 uu5Var5 = uu5Var;
                    H(0.65f, 0L, uu5Var5, 6, 2);
                    H(0.85f, 0L, uu5Var5, 6, 2);
                    uu5Var5.r(false);
                    e00Var = e00Var3;
                    z3 = false;
                    wh9Var = wh9Var5;
                    uu5Var2 = uu5Var5;
                } else {
                    boolean z6 = false;
                    uu5Var4.i0(1892923026);
                    uu5 uu5Var6 = uu5Var4;
                    for (String str : sncVar.i0) {
                        zk4 zk4Var2 = sl8.a;
                        r4h.b(str, null, wl2.c(0.7f, ((pl8) uu5Var6.k(zk4Var2)).a.q), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var6.k(zk4Var2)).b.l, uu5Var, 0, 24960, 110586);
                        wh9Var5 = wh9Var5;
                        z6 = z6;
                        uu5Var6 = uu5Var;
                        e00Var3 = e00Var3;
                    }
                    e00Var = e00Var3;
                    boolean z7 = z6;
                    wh9Var = wh9Var5;
                    uu5Var6.r(z7);
                    z3 = z7;
                    uu5Var2 = uu5Var6;
                }
                uu5Var2.r(z3);
                r2 = z3;
                r9 = uu5Var2;
            } else {
                e00Var = e00Var3;
                wh9Var = wh9Var5;
                r2 = 0;
                uu5Var4.i0(1893378974);
                uu5Var4.r(false);
                r9 = uu5Var4;
            }
            wh9 wh9Var6 = wh9.z;
            if (wh9Var == wh9Var6) {
                r9.i0(1896124830);
                r9.r(r2);
                wh9Var2 = wh9Var6;
                pr9Var = pr9Var2;
                f = 0.6f;
                r13 = r9;
            } else {
                r9.i0(1893514320);
                qg1 qg1Var = xe8.E;
                xhd xhdVarA2 = uhd.a(new ee0(6.0f, true, new ds()), qg1Var, r9, 54);
                int iHashCode4 = Long.hashCode(r9.U);
                scb scbVarM4 = r9.m();
                sr9 sr9VarF3 = v7h.f0(r9, pr9Var2);
                u03.d.getClass();
                r9.m0();
                if (r9.T) {
                    r9.l(za7Var);
                } else {
                    r9.w0();
                }
                tl8.P(e00Var5, r9, xhdVarA2);
                tl8.P(e00Var4, r9, scbVarM4);
                e00 e00Var6 = e00Var;
                tb2.x(iHashCode4, r9, e00Var6, r9);
                tl8.P(e00Var2, r9, sr9VarF3);
                if (d2 == null) {
                    r9.i0(1518673679);
                    r9.r(r2);
                    f = 0.6f;
                    wh9Var2 = wh9Var6;
                    pr9Var = pr9Var2;
                    r10 = r9;
                } else {
                    r9.i0(1518673680);
                    double dDoubleValue = d2.doubleValue();
                    xhd xhdVarA3 = uhd.a(new ee0(4.0f, true, new ds()), qg1Var, r9, 54);
                    int iHashCode5 = Long.hashCode(r9.U);
                    scb scbVarM5 = r9.m();
                    sr9 sr9VarF4 = v7h.f0(r9, pr9Var2);
                    r9.m0();
                    if (r9.T) {
                        r9.l(za7Var);
                    } else {
                        r9.w0();
                    }
                    tl8.P(e00Var5, r9, xhdVarA3);
                    tl8.P(e00Var4, r9, scbVarM5);
                    tb2.x(iHashCode5, r9, e00Var6, r9);
                    tl8.P(e00Var2, r9, sr9VarF4);
                    ?? r16 = r9;
                    rs6.b(ck7.O(fw0VarO.a, r2, r9), null, ttf.p(pr9Var2, 14.0f), e77.G(fw0VarO, r9), r16, 56);
                    String str2 = String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
                    zk4 zk4Var3 = sl8.a;
                    t5h t5hVar = ((pl8) r16.k(zk4Var3)).b.n;
                    po5 po5Var = po5.y;
                    long jC = wl2.c(0.85f, ((pl8) r16.k(zk4Var3)).a.q);
                    f = 0.6f;
                    wh9Var2 = wh9Var6;
                    pr9Var = pr9Var2;
                    r4h.b(str2, null, jC, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131002);
                    ?? r17 = uu5Var;
                    r17.r(true);
                    r17.r(r2);
                    r10 = r17;
                }
                Integer num = sncVar.n;
                if (num == null) {
                    r10.i0(1519683287);
                    r10.r(r2);
                    strV = null;
                } else {
                    r10.i0(1519683288);
                    int iIntValue = num.intValue();
                    strV = ual.V(R.plurals.episodes_count_short, iIntValue, new Object[]{Integer.valueOf(iIntValue)}, r10);
                    r10.r(r2);
                }
                r10.i0(603216501);
                pw7 pw7VarW = bn1.w();
                Integer num2 = sncVar.e;
                if (num2 != null) {
                    pw7VarW.add(String.valueOf(num2.intValue()));
                }
                if (sncVar.F()) {
                    r10.i0(-1732609059);
                    Integer num3 = sncVar.g;
                    if (num3 == null || num3.intValue() <= 0) {
                        num3 = null;
                    }
                    if (num3 == null) {
                        r10.i0(-1732609060);
                    } else {
                        r10.i0(-1732609059);
                        pw7VarW.add(lyb.t(num3.intValue(), 2, r2, r10, true));
                    }
                    r10.r(r2);
                    r10.r(r2);
                } else {
                    r10.i0(-1732471698);
                    r10.r(r2);
                    if (strV != null) {
                        pw7VarW.add(strV);
                    }
                }
                String str3 = sncVar.h;
                if (str3 != null) {
                    pw7VarW.add(str3);
                }
                pw7 pw7VarN = bn1.n(pw7VarW);
                r10.r(r2);
                if (pw7VarN.isEmpty()) {
                    r10.i0(1521110280);
                    r10.r(r2);
                    r11 = r10;
                } else {
                    r10.i0(1520372232);
                    if (d2 != null) {
                        r10.i0(1520436526);
                        zk4 zk4Var4 = sl8.a;
                        r4h.b("•", null, wl2.c(0.4f, ((pl8) r10.k(zk4Var4)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) r10.k(zk4Var4)).b.l, uu5Var, 6, 0, 131066);
                        ?? r18 = uu5Var;
                        r18.r(r2);
                        r12 = r18;
                    } else {
                        r10.i0(1520702568);
                        r10.r(r2);
                        r12 = r10;
                    }
                    String strR0 = ql2.R0(pw7VarN, " • ", null, null, null, 62);
                    zk4 zk4Var5 = sl8.a;
                    r4h.b(strR0, null, wl2.c(f, ((pl8) r12.k(zk4Var5)).a.q), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) r12.k(zk4Var5)).b.l, uu5Var, 0, 24960, 110586);
                    ?? r19 = uu5Var;
                    r19.r(r2);
                    r11 = r19;
                }
                r11.r(true);
                r11.r(r2);
                r13 = r11;
            }
            ayc.k(r13, ttf.h(pr9Var, 2.0f));
            zk4 zk4Var6 = sl8.a;
            long j = ((pl8) r13.k(zk4Var6)).b.l.b.d;
            qt.f(j);
            long jM = qt.M(e6h.c(j) * 1.15f, 1095216660480L & j);
            if (wh9Var == wh9Var2 && z4) {
                r13.i0(1896440317);
                H(1.0f, jM, r13, 6, 0);
                ?? r20 = uu5Var;
                H(0.7f, jM, r20, 6, 0);
                r20.r(r2);
                sncVar2 = sncVar;
                r15 = r20;
            } else {
                r13.i0(1896616459);
                sncVar2 = sncVar;
                String str4 = sncVar2.j;
                if (str4 == null) {
                    r13.i0(1896616458);
                    r13.r(r2);
                    r14 = r13;
                } else {
                    r13.i0(1896616459);
                    r4h.b(str4, null, wl2.c(f, ((pl8) r13.k(zk4Var6)).a.q), null, 0L, null, null, 0L, null, null, jM, 2, false, 2, 0, null, ((pl8) r13.k(zk4Var6)).b.l, uu5Var, 0, 24960, 108538);
                    ?? r21 = uu5Var;
                    r21.r(r2);
                    r14 = r21;
                }
                r14.r(r2);
                r15 = r14;
            }
            String strX = m20.x(r2, r15, sncVar2.H);
            et5Var2 = et5Var;
            z2 = z;
            ?? r110 = r15;
            ul8.f((!z || strX == null || ((sncVar2.J() || sncVar2.K() || ((sncVar2.G() || sncVar2.C()) && sncVar2.z > 0)) ? 1 : r2) == 0) ? r2 : 1, null, qr4.f(ayc.o0(200, r2, null, 6), 0.0f, 2).a(qr4.h(null, 0.9f, 5)), qr4.g(ayc.o0(150, r2, null, 6), 0.0f, 2).a(qr4.i(null, 0.9f, 5)), null, ul8.N(-1476096356, new w52(strX, sncVar2, et5Var2, z2), r15), r110, 1572870, 18);
            ?? r22 = r110;
            r22.r(true);
            r22.r(true);
            r8 = r22;
        } else {
            et5Var2 = et5Var;
            z2 = z;
            sncVar2 = sncVar;
            uu5Var3.b0();
            r8 = uu5Var3;
        }
        f0d f0dVarW = r8.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) sncVar2, (Object) wv0Var, (Object) et5Var2, z2, i, (byte) 20);
        }
    }

    public static final Rect d0(w47 w47Var) {
        return new Rect(w47Var.a, w47Var.b, w47Var.c, w47Var.d);
    }

    public static final void e(String str, ev6 ev6Var, String str2, boolean z, eu0 eu0Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2;
        sr9 sr9VarD;
        boolean z2;
        Object ogbVar;
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        boolean z3;
        e00 e00Var3;
        sr9 sr9Var2;
        dl6 dl6Var = qt.e;
        uu5Var.k0(738398134);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(ev6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(eu0Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 131072 : 65536;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (i3 & 74899) != 74898)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.n;
            sr9 sr9VarP = ttf.p(sr9Var, 88.0f);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarP);
            u03.d.getClass();
            uu5Var.m0();
            boolean z4 = uu5Var.T;
            za7 za7Var2 = ci7.l0;
            if (z4) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            e00 e00Var4 = akd.y;
            tl8.P(e00Var4, uu5Var, wa9VarC);
            e00 e00Var5 = akd.x;
            tl8.P(e00Var5, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var6 = akd.z;
            tl8.P(e00Var6, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var7 = akd.w;
            tl8.P(e00Var7, uu5Var, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarG = dtk.g(sr9VarD2, jhdVar);
            if (z) {
                uu5Var.i0(752627955);
                uu5Var.r(false);
                sr9VarD = v76.w(pr9Var, -2879517873930240L, dl6Var);
                z2 = false;
            } else {
                uu5Var.i0(752718475);
                sr9VarD = ual.d(v76.w(pr9Var, j, dl6Var), 1.0f, wl2.c(0.3f, ((pl8) uu5Var.k(zk4Var)).a.A), jhdVar);
                z2 = false;
                uu5Var.r(false);
            }
            sr9 sr9VarF1 = leg.F0(sr9VarG.K(sr9VarD), 4.0f);
            wa9 wa9VarC2 = tn1.c(rg1Var, z2);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF1);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, wa9VarC2);
            tl8.P(e00Var5, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var6, uu5Var);
            tl8.P(e00Var7, uu5Var, sr9VarF2);
            sr9 sr9VarP2 = ttf.p(pr9Var, 80.0f);
            if (eu0Var == null) {
                uu5Var.i0(994578968);
                uu5Var.r(false);
                z3 = false;
                rg1Var = rg1Var;
                pr9Var = pr9Var;
                e00Var = e00Var5;
                e00Var2 = e00Var7;
                za7Var = za7Var2;
                sr9Var2 = null;
                e00Var3 = e00Var6;
            } else {
                uu5Var.i0(994578969);
                String strD0 = ual.d0(R.string.profile_picture, uu5Var);
                boolean zG = uu5Var.g(eu0Var);
                Object objT = uu5Var.T();
                jy1 jy1Var = a13.a;
                if (zG || objT == jy1Var) {
                    objT = new wtb(eu0Var, (byte) 1);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarS = ayc.S(pr9Var, (gt5) objT);
                boolean zG2 = uu5Var.g(eu0Var);
                Object objT2 = uu5Var.T();
                if (zG2 || objT2 == jy1Var) {
                    objT2 = new wtb(eu0Var, (byte) 2);
                    uu5Var.t0(objT2);
                }
                sr9 sr9VarZ = ick.Z(sr9VarS, (gt5) objT2);
                boolean zG3 = uu5Var.g(eu0Var);
                Object objT3 = uu5Var.T();
                if (zG3 || objT3 == jy1Var) {
                    za7Var = za7Var2;
                    e00Var = e00Var5;
                    e00Var2 = e00Var7;
                    z3 = false;
                    e00Var3 = e00Var6;
                    ogbVar = new ogb(0, eu0Var, eu0.class, "open", "open()V", 0, (byte) 11);
                    uu5Var.t0(ogbVar);
                } else {
                    e00Var2 = e00Var7;
                    za7Var = za7Var2;
                    ogbVar = objT3;
                    z3 = false;
                    e00Var = e00Var5;
                    e00Var3 = e00Var6;
                }
                sr9 sr9VarQ = ayc.q(sr9VarZ, false, strD0, null, (et5) ((fu5) ogbVar), 13);
                uu5Var.r(z3);
                sr9Var2 = sr9VarQ;
            }
            if (sr9Var2 == null) {
                sr9Var2 = pr9Var;
            }
            sr9 sr9VarG2 = dtk.g(sr9VarP2.K(sr9Var2), jhdVar);
            wa9 wa9VarC3 = tn1.c(rg1Var, z3);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarG2);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, wa9VarC3);
            tl8.P(e00Var, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var2, uu5Var, sr9VarF3);
            uu5Var2 = uu5Var;
            fcb.k(str, 80.0f, null, str2, ev6Var, uu5Var2, (i3 & 14) | 48 | ((i3 << 3) & 7168) | ((i3 << 9) & 57344), 4);
            lra.x(uu5Var2, true, true, true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1(str, ev6Var, str2, z, eu0Var, sr9Var, i);
        }
    }

    public static final RectF e0(b1d b1dVar) {
        return new RectF(b1dVar.a, b1dVar.b, b1dVar.c, b1dVar.d);
    }

    public static final void f(String str, long j, ev6 ev6Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        ev6 ev6Var2;
        uu5Var.k0(-366117340);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.f(j) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            ev6Var2 = ev6Var;
            i2 |= uu5Var.i(ev6Var2) ? 256 : 128;
        } else {
            ev6Var2 = ev6Var;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            sr9 sr9VarW = v76.w(dtk.h(ttf.f(sr9Var, 1.0f)), j, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            pr9 pr9Var = pr9.q;
            if (str != null) {
                uu5Var.i0(1198750103);
                Context context = (Context) uu5Var.k(st.b);
                boolean z = (i2 & 14) == 4;
                Object objT = uu5Var.T();
                if (z || objT == a13.a) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = str;
                    objT = hv6Var.a();
                    uu5Var.t0(objT);
                }
                dr4.l((kv6) objT, ev6Var2, null, ttf.d(pr9Var, 1.0f), null, uu5Var, ((i2 >> 3) & 112) | 3456, 16);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1199223876);
                uu5Var.r(false);
            }
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            WeakHashMap weakHashMap = mak.w;
            tn1.a(0, uu5Var, v76.v(ttf.h(sr9VarF, nal.c(e9e.j(uu5Var).f, uu5Var).d() + 72.0f + 0.0f), new fv7(bn1.O(new wl2(wl2.c(0.5f, -72057594037927936L)), new wl2(0L)), null, 0L, 2139095040L), null, 6));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new p01(str, j, ev6Var, sr9Var, i);
        }
    }

    public static final qw7 f0(kld kldVar, boolean z, uu5 uu5Var) {
        String strL;
        String str = kldVar.b;
        ArrayList arrayList = kldVar.f;
        String strH0 = p7b.h0(kldVar.e, uu5Var, 1);
        if (!z || kldVar.d) {
            uu5Var.i0(1699044065);
            uu5Var.r(false);
            strL = null;
        } else {
            strL = cg5.l(uu5Var, -1053572375, R.string.smart_list_on_device, uu5Var, false);
        }
        return new qw7(str, arrayList, false, null, strH0, null, strL, 0, null, null, 1880);
    }

    public static final void g(int i, uu5 uu5Var, boolean z) {
        uu5Var.k0(1048524605);
        int i2 = (uu5Var.h(z) ? 4 : 2) | i;
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            s9g s9gVar = (s9g) uu5Var.k(u9g.a);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = new Object();
                uu5Var.t0(objT);
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            boolean zG = ((i2 & 14) == 4) | uu5Var.g(s9gVar) | uu5Var.i(objT);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new nq6(z, s9gVar, objT, (ja3) null);
                uu5Var.t0(objT2);
            }
            jn4.i(s9gVar, boolValueOf, (ut5) objT2, uu5Var);
            boolean zG2 = uu5Var.g(s9gVar) | uu5Var.i(objT);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == obj) {
                objT3 = new rb6(s9gVar, objT, b2);
                uu5Var.t0(objT3);
            }
            jn4.c(s9gVar, (gt5) objT3, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x10((byte) 13, i, z);
        }
    }

    public static final b1d g0(RectF rectF) {
        return new b1d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public static final void h(mui muiVar, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        et5 et5Var3;
        Integer num;
        yyh yyhVar;
        yyh yyhVar2;
        String str;
        mui muiVar2;
        yyh yyhVar3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(133173202);
        int i2 = i | (uu5Var2.i(muiVar) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128) | 3072;
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 160.0f);
            jy1 jy1Var = a13.a;
            if (et5Var2 == null) {
                uu5Var2.i0(-1186547574);
                uu5Var2.r(false);
                et5Var3 = null;
            } else {
                uu5Var2.i0(-1186547573);
                boolean zI = uu5Var2.i(l76Var) | uu5Var2.g(et5Var2);
                Object objT = uu5Var2.T();
                if (zI || objT == jy1Var) {
                    objT = new vg0(l76Var, et5Var2, (byte) 14);
                    uu5Var2.t0(objT);
                }
                uu5Var2.r(false);
                et5Var3 = (et5) objT;
            }
            sr9 sr9VarS = ayc.s(sr9VarT, false, null, null, null, et5Var3, et5Var, 239);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarS);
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
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, d26.f(1.7777778f, ttf.f(pr9Var, 1.0f), false));
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH);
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
            boolean zG = muiVar.g();
            hai haiVar = muiVar.g;
            l1i l1iVar = muiVar.e;
            wh9 wh9Var = zG ? wh9.t : wh9.u;
            if (l1iVar == null || (yyhVar3 = l1iVar.c) == null || (num = yyhVar3.d) == null) {
                num = (haiVar == null || (yyhVar = haiVar.c) == null) ? null : yyhVar.d;
            }
            String strA = muiVar.a();
            Integer numValueOf2 = ((l1iVar == null || (yyhVar2 = l1iVar.c) == null) && (haiVar == null || (yyhVar2 = haiVar.c) == null)) ? null : Integer.valueOf(yyhVar2.a);
            String strP = e77.P(wh9Var, num, strA, numValueOf2 != null ? String.valueOf(numValueOf2.intValue()) : null, uu5Var2, 0);
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            zk4 zk4Var = sl8.a;
            qgl.a(strP, null, v76.w(sr9VarD, ((pl8) uu5Var2.k(zk4Var)).a.r, qt.e), s73.a, uu5Var2, 1572912, 1976);
            tn1.a(6, uu5Var2, v76.v(ttf.d(pr9Var, 1.0f), new fv7(bn1.O(new wl2(0L), new wl2(wl2.c(0.8f, -72057594037927936L))), null, ((long) Float.floatToRawIntBits(40.0f)) & 4294967295L, 2139095040L), null, 6));
            rg1 rg1Var2 = xe8.A;
            yn1 yn1Var = yn1.a;
            sr9 sr9VarF2 = leg.F0(yn1Var.a(pr9Var, rg1Var2), 8.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            r4h.b((!muiVar.g() ? !(haiVar == null || (str = haiVar.a) == null) : !(l1iVar == null || (str = l1iVar.a) == null)) ? "" : str, null, -4294967296L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 1573248, 24960, 110522);
            uu5Var2 = uu5Var;
            ixh ixhVar = muiVar.f;
            if (!muiVar.f() || ixhVar == null) {
                muiVar2 = muiVar;
                uu5Var2.i0(589441614);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(589197923);
                muiVar2 = muiVar;
                r4h.b(lt4.x(ixhVar.a, ixhVar.b), null, wl2.c(0.8f, -4294967296L), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 384, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
            boolean zG2 = uu5Var2.g(muiVar2);
            Object objT2 = uu5Var2.T();
            if (zG2 || objT2 == jy1Var) {
                objT2 = as4.c0(muiVar2);
                uu5Var2.t0(objT2);
            }
            zr4.k((ne6) objT2, tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, 1), uu5Var2, 0);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((Object) muiVar, et5Var, et5Var2, (Object) sr9Var2, i, (byte) 22);
        }
    }

    public static final va6 h0(sqb sqbVar) {
        sqbVar.getClass();
        return new va6(sqbVar.t, sqbVar.q, sqbVar.u);
    }

    public static final void i(int i, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9Var2;
        uu5Var.k0(630640073);
        int i2 = i | 6;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9Var2 = pr9.q;
            sr9 sr9VarF = ttf.f(sr9Var2, 1.0f);
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new nwb((byte) 11);
                uu5Var.t0(objT);
            }
            gk7.d(sr9VarF, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 12607872, 6, 874);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var2, i, (byte) 18);
        }
    }

    public static final snc i0(pk4 pk4Var, de6 de6Var) {
        return new snc(pk4Var.a, wh9.u, pk4Var.c, null, pk4Var.d, pk4Var.i, pk4Var.k, pk4Var.l, pk4Var.m, pk4Var.h, pk4Var.f, null, null, pk4Var.n, pk4Var.o, false, null, pk4Var.e, null, null, null, null, null, null, null, jsh.q, null, d3j.q, null, false, de6Var, false, null, false, false, null, false, false, false, -1610842104, -4362, 63);
    }

    public static final void j(int i, uu5 uu5Var, sr9 sr9Var) {
        sr9 sr9Var2;
        uu5Var.k0(-1053367210);
        int i2 = i | 6;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9Var2 = pr9.q;
            sr9 sr9VarD = ttf.d(sr9Var2, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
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
            r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var, 0, 63);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var2, i, (byte) 11);
        }
    }

    public static final snc j0(m0f m0fVar, boolean z) {
        String str = m0fVar.a;
        wh9 wh9Var = wh9.u;
        String str2 = m0fVar.c;
        String str3 = m0fVar.w;
        Integer num = m0fVar.d;
        Double d2 = m0fVar.n;
        Integer num2 = m0fVar.p;
        String str4 = m0fVar.r;
        List list = m0fVar.s;
        String str5 = m0fVar.h;
        String str6 = m0fVar.f;
        Integer num3 = m0fVar.t;
        String str7 = m0fVar.i;
        boolean z2 = m0fVar.x;
        Integer num4 = m0fVar.b;
        String str8 = m0fVar.e;
        String str9 = m0fVar.k;
        return new snc(str, wh9Var, str2, str3, num, d2, num2, str4, list, str5, str6, null, null, num3, str7, z2, num4, str8, null, null, null, null, null, null, null, str9 != null ? jsh.v : jsh.t, m0fVar.o, str9 != null ? d3j.u : d3j.t, m0fVar.j, z, de6.u, false, null, false, false, null, false, false, m0fVar.z, -1610874880, -4362, 62);
    }

    /* JADX WARN: Code duplicated, block: B:70:0x02bd  */
    public static final void k(ne6 ne6Var, et5 et5Var, et5 et5Var2, v30 v30Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        et5 et5Var3;
        String str;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1134721790);
        int i2 = i | (uu5Var2.i(ne6Var) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128) | (uu5Var2.e(v30Var == null ? -1 : v30Var.ordinal()) ? 2048 : 1024) | 24576;
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            boolean zI = e77.i(ne6Var.d, "movie");
            boolean z = zI || ne6Var.a();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 160.0f);
            if (et5Var2 == null) {
                uu5Var2.i0(-1190200130);
                uu5Var2.r(false);
                et5Var3 = null;
            } else {
                uu5Var2.i0(-1190200129);
                boolean zI2 = uu5Var2.i(l76Var) | uu5Var2.g(et5Var2);
                Object objT = uu5Var2.T();
                if (zI2 || objT == a13.a) {
                    objT = new vg0(l76Var, et5Var2, (byte) 13);
                    uu5Var2.t0(objT);
                }
                et5Var3 = (et5) objT;
                uu5Var2.r(false);
            }
            sr9 sr9VarS = ayc.s(sr9VarT, false, null, null, null, et5Var3, et5Var, 239);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarS);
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
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, d26.f(1.7777778f, ttf.f(pr9Var, 1.0f), false));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.r, qt.e);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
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
            int i3 = i2 & 14;
            zr4.h(ne6Var, null, ttf.d(pr9Var, 1.0f), uu5Var2, i3 | 432);
            tn1.a(6, uu5Var2, v76.v(ttf.d(pr9Var, 1.0f), new fv7(bn1.O(new wl2(0L), new wl2(wl2.c(0.8f, -72057594037927936L))), null, ((long) Float.floatToRawIntBits(40.0f)) & 4294967295L, 2139095040L), null, 6));
            rg1 rg1Var2 = xe8.A;
            yn1 yn1Var = yn1.a;
            sr9 sr9VarF2 = leg.F0(yn1Var.a(pr9Var, rg1Var2), 8.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            String strR = "";
            if (zI) {
                str = ne6Var.g;
                if (str == null) {
                }
                r4h.b(str, null, -4294967296L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var2, 1573248, 24960, 110522);
                Integer num = ne6Var.m;
                Integer num2 = ne6Var.n;
                if (!z || num == null || num2 == null) {
                    uu5Var2 = uu5Var2;
                    uu5Var2.i0(-1350041498);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1350282306);
                    r4h.b(lt4.x(num.intValue(), num2.intValue()), null, wl2.c(0.8f, -4294967296L), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, 384, 0, 131066);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
                uu5Var2.r(true);
                zr4.k(ne6Var, tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, 1), uu5Var2, i3);
                uu5Var2.r(true);
                sr9Var2 = pr9Var;
            } else {
                String str2 = ne6Var.k;
                strR = q6e.R(v30Var, str2 != null ? str2 : "", ne6Var.l);
            }
            str = strR;
            r4h.b(str, null, -4294967296L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var2, 1573248, 24960, 110522);
            Integer num3 = ne6Var.m;
            Integer num4 = ne6Var.n;
            if (z) {
                uu5Var2 = uu5Var2;
                uu5Var2.i0(-1350041498);
                uu5Var2.r(false);
            } else {
                uu5Var2 = uu5Var2;
                uu5Var2.i0(-1350041498);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
            zr4.k(ne6Var, tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 8.0f, 0.0f, 11), 0.0f, -2.0f, 1), uu5Var2, i3);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Object) ne6Var, (Object) et5Var, (Object) et5Var2, (Object) v30Var, sr9Var2, i, (byte) 0);
        }
    }

    public static final snc k0(k1f k1fVar) {
        return new snc(k1fVar.a, wh9.u, k1fVar.c, null, k1fVar.d, k1fVar.j, k1fVar.k, k1fVar.l, k1fVar.m, k1fVar.g, k1fVar.e, null, null, k1fVar.n, k1fVar.o, false, null, null, null, null, null, null, null, null, null, k1fVar.p, null, d3j.q, k1fVar.i, false, null, false, null, false, false, null, false, false, false, -1610874872, -266, 63);
    }

    public static final void l(List list, ut5 ut5Var, wt5 wt5Var, gt5 gt5Var, v30 v30Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        Object t9Var;
        ee0 ee0Var;
        list.getClass();
        ut5Var.getClass();
        uu5Var.k0(2110548332);
        int i2 = i | (uu5Var.g(list) ? 4 : 2) | (uu5Var.i(ut5Var) ? 32 : 16) | (uu5Var.i(wt5Var) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024) | (uu5Var.e(v30Var == null ? -1 : v30Var.ordinal()) ? 16384 : 8192) | 196608;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var2 = new ee0(12.0f, true, new ds());
            boolean zI = ((i2 & 14) == 4) | ((i2 & 7168) == 2048) | uu5Var.i(a6aVar) | ((i2 & 112) == 32) | ((57344 & i2) == 16384) | ((i2 & 896) == 256);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                ee0Var = ee0Var2;
                t9Var = new t9((Object) list, (Object) gt5Var, (Object) v30Var, (Object) wt5Var, (Object) a6aVar, (Object) ut5Var, (byte) 14);
                uu5Var.t0(t9Var);
            } else {
                t9Var = objT;
                ee0Var = ee0Var2;
            }
            gk7.d(sr9VarF, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) t9Var, uu5Var, 24960, 0, 1002);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) list, (Object) ut5Var, (Object) wt5Var, (Object) gt5Var, (Object) v30Var, (Object) sr9Var2, i, (byte) 14);
        }
    }

    public static final snc l0(l1f l1fVar, boolean z) {
        return new snc(l1fVar.a, wh9.u, l1fVar.c, l1fVar.x, l1fVar.d, l1fVar.l, l1fVar.n, l1fVar.p, l1fVar.q, l1fVar.h, l1fVar.f, null, null, Integer.valueOf(l1fVar.k), l1fVar.r, l1fVar.y, l1fVar.b, l1fVar.e, null, null, null, null, null, null, null, jsh.u, l1fVar.m, d3j.q, l1fVar.t, z, null, false, null, false, false, null, false, false, false, -1610874880, -266, 63);
    }

    public static final void m(final et5 et5Var, final ut5 ut5Var, final ut5 ut5Var2, final wt5 wt5Var, final vt5 vt5Var, final ut5 ut5Var3, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final gt5 gt5Var5, final fua fuaVar, final ut5 ut5Var4, final gt5 gt5Var6, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        boolean z;
        Object aybVar;
        Object obj;
        cyf cyfVar;
        String str;
        qq9 qq9Var;
        uu5Var.k0(902845030);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(ut5Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.i(wt5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(vt5Var) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var.i(ut5Var3) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var.i(gt5Var2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= uu5Var.i(gt5Var3) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= uu5Var.i(gt5Var4) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.i(gt5Var5) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.i(fuaVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.i(ut5Var4) ? 256 : 128;
        }
        int i5 = i3;
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.i(gt5Var6) ? 2048 : 1024;
        }
        if (uu5Var.Y(i5 & 1, ((i5 & 306783379) == 306783378 && (i4 & 1171) == 1170) ? false : true)) {
            final e4a e4aVarB = zsk.B(fuaVar.r, uu5Var);
            final Context context = (Context) uu5Var.k(st.b);
            final long j = ((pl8) uu5Var.k(sl8.a)).a.n;
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = cg5.f(uu5Var);
            }
            cyf cyfVar2 = (cyf) objT;
            final a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            String str2 = ((fta) e4aVarB.getValue()).X;
            ja3 ja3Var = null;
            if (str2 == null) {
                uu5Var.i0(1572253351);
                uu5Var.r(false);
                cyfVar = cyfVar2;
                z = false;
                obj = obj2;
            } else {
                z = false;
                uu5Var.i0(1572253352);
                boolean zG = uu5Var.g(str2) | uu5Var.i(fuaVar);
                Object objT2 = uu5Var.T();
                if (zG || objT2 == obj2) {
                    obj = obj2;
                    cyfVar = cyfVar2;
                    str = str2;
                    aybVar = new ayb(cyfVar, str, fuaVar, ja3Var, (byte) 0);
                    uu5Var.t0(aybVar);
                } else {
                    aybVar = objT2;
                    cyfVar = cyfVar2;
                    str = str2;
                    obj = obj2;
                }
                jn4.h((ut5) aybVar, uu5Var, str);
                uu5Var.r(z);
            }
            qq9 qq9Var2 = ((fta) e4aVarB.getValue()).N;
            if (qq9Var2 == null) {
                uu5Var.i0(1572463996);
                uu5Var.r(z);
            } else {
                uu5Var.i0(1572463997);
                String strD0 = ual.d0(R.string.notice_blocked, uu5Var);
                boolean zG2 = uu5Var.g(strD0) | uu5Var.i(fuaVar);
                Object objT3 = uu5Var.T();
                if (zG2 || objT3 == obj) {
                    qq9Var = qq9Var2;
                    Object aybVar2 = new ayb(cyfVar, strD0, fuaVar, null, (byte) 1);
                    uu5Var.t0(aybVar2);
                    objT3 = aybVar2;
                } else {
                    qq9Var = qq9Var2;
                }
                jn4.h((ut5) objT3, uu5Var, qq9Var);
                uu5Var.r(z);
            }
            p7b.s(null, null, null, ul8.N(-246195028, new tf0(cyfVar, (byte) 2), uu5Var), null, 0, wl2.c(0.0f, j), 0L, null, ul8.N(759639477, new vt5() { // from class: wxb
                @Override // defpackage.vt5
                public final Object g(Object obj3, Object obj4, Object obj5) {
                    boolean z2;
                    uu5 uu5Var2 = (uu5) obj4;
                    int iIntValue = ((Integer) obj5).intValue();
                    ((q1b) obj3).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), j, qt.e);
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
                        final e4a e4aVar = e4aVarB;
                        if (((fta) e4aVar.getValue()).a) {
                            uu5Var2.i0(702123453);
                            n7b.j(0, uu5Var2, null);
                            uu5Var2.r(false);
                        } else {
                            String str3 = ((fta) e4aVar.getValue()).W;
                            final fua fuaVar2 = fuaVar;
                            final et5 et5Var2 = et5Var;
                            if (str3 != null) {
                                uu5Var2.i0(702125467);
                                String str4 = ((fta) e4aVar.getValue()).W;
                                if (str4 == null) {
                                    str4 = "Unknown error";
                                }
                                String str5 = str4;
                                boolean zI = uu5Var2.i(fuaVar2);
                                Object objT4 = uu5Var2.T();
                                if (zI || objT4 == a13.a) {
                                    objT4 = new rxb(fuaVar2, (byte) 0);
                                    uu5Var2.t0(objT4);
                                }
                                n7b.c(str5, (et5) objT4, et5Var2, false, null, uu5Var2, 0, 24);
                                uu5Var2.r(false);
                            } else {
                                fta ftaVar = (fta) e4aVar.getValue();
                                if (ftaVar.j == null || ftaVar.a) {
                                    uu5Var2.i0(294230003);
                                    uu5Var2.r(false);
                                } else {
                                    uu5Var2.i0(702137913);
                                    ggc ggcVarA = x0e.a.a(Boolean.FALSE);
                                    final Context context2 = context;
                                    final ut5 ut5Var5 = ut5Var;
                                    final ut5 ut5Var6 = ut5Var2;
                                    final wt5 wt5Var2 = wt5Var;
                                    final vt5 vt5Var2 = vt5Var;
                                    final ut5 ut5Var7 = ut5Var3;
                                    final gt5 gt5Var7 = gt5Var;
                                    final gt5 gt5Var8 = gt5Var2;
                                    final gt5 gt5Var9 = gt5Var3;
                                    final gt5 gt5Var10 = gt5Var4;
                                    final a6a a6aVar2 = a6aVar;
                                    final gt5 gt5Var11 = gt5Var5;
                                    final ut5 ut5Var8 = ut5Var4;
                                    final gt5 gt5Var12 = gt5Var6;
                                    ick.c(ggcVarA, ul8.N(1700645871, new ut5() { // from class: sxb
                                        @Override // defpackage.ut5
                                        public final Object p(Object obj6, Object obj7) {
                                            uu5 uu5Var3 = (uu5) obj6;
                                            int iIntValue2 = ((Integer) obj7).intValue();
                                            final byte b2 = 0;
                                            final byte b3 = 1;
                                            final byte b4 = 2;
                                            if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                                e4a e4aVar2 = e4aVar;
                                                fta ftaVar2 = (fta) e4aVar2.getValue();
                                                final fua fuaVar3 = fuaVar2;
                                                String str6 = fuaVar3.n;
                                                boolean zG3 = uu5Var3.g(e4aVar2) | uu5Var3.i(fuaVar3);
                                                Context context3 = context2;
                                                boolean zI2 = zG3 | uu5Var3.i(context3);
                                                Object objT5 = uu5Var3.T();
                                                jy1 jy1Var = a13.a;
                                                if (zI2 || objT5 == jy1Var) {
                                                    objT5 = new zi9(fuaVar3, context3, e4aVar2, (byte) 14);
                                                    uu5Var3.t0(objT5);
                                                }
                                                et5 et5Var3 = (et5) objT5;
                                                boolean zI3 = uu5Var3.i(fuaVar3);
                                                Object objT6 = uu5Var3.T();
                                                final byte b5 = 3;
                                                if (zI3 || objT6 == jy1Var) {
                                                    objT6 = new rxb(fuaVar3, (byte) 3);
                                                    uu5Var3.t0(objT6);
                                                }
                                                et5 et5Var4 = (et5) objT6;
                                                boolean zI4 = uu5Var3.i(fuaVar3);
                                                Object objT7 = uu5Var3.T();
                                                if (zI4 || objT7 == jy1Var) {
                                                    objT7 = new rxb(fuaVar3, (byte) 4);
                                                    uu5Var3.t0(objT7);
                                                }
                                                et5 et5Var5 = (et5) objT7;
                                                boolean zI5 = uu5Var3.i(fuaVar3);
                                                Object objT8 = uu5Var3.T();
                                                if (zI5 || objT8 == jy1Var) {
                                                    objT8 = new rxb(fuaVar3, (byte) 5);
                                                    uu5Var3.t0(objT8);
                                                }
                                                et5 et5Var6 = (et5) objT8;
                                                boolean zI6 = uu5Var3.i(fuaVar3);
                                                Object objT9 = uu5Var3.T();
                                                if (zI6 || objT9 == jy1Var) {
                                                    objT9 = new rxb(fuaVar3, (byte) 6);
                                                    uu5Var3.t0(objT9);
                                                }
                                                et5 et5Var7 = (et5) objT9;
                                                final gt5 gt5Var13 = gt5Var7;
                                                boolean zG4 = uu5Var3.g(gt5Var13) | uu5Var3.i(fuaVar3);
                                                Object objT10 = uu5Var3.T();
                                                if (zG4 || objT10 == jy1Var) {
                                                    objT10 = new et5() { // from class: vxb
                                                        @Override // defpackage.et5
                                                        public final Object b() {
                                                            byte b6 = b2;
                                                            woi woiVar = woi.a;
                                                            fua fuaVar4 = fuaVar3;
                                                            gt5 gt5Var14 = gt5Var13;
                                                            switch (b6) {
                                                                case 0:
                                                                    gt5Var14.j(fuaVar4.n);
                                                                    break;
                                                                case 1:
                                                                    gt5Var14.j(fuaVar4.n);
                                                                    break;
                                                                case 2:
                                                                    gt5Var14.j(fuaVar4.n);
                                                                    break;
                                                                default:
                                                                    gt5Var14.j(new vrc(fuaVar4.n, null, null));
                                                                    break;
                                                            }
                                                            return woiVar;
                                                        }
                                                    };
                                                    uu5Var3.t0(objT10);
                                                }
                                                et5 et5Var8 = (et5) objT10;
                                                final gt5 gt5Var14 = gt5Var8;
                                                boolean zG5 = uu5Var3.g(gt5Var14) | uu5Var3.i(fuaVar3);
                                                Object objT11 = uu5Var3.T();
                                                if (zG5 || objT11 == jy1Var) {
                                                    objT11 = new et5() { // from class: vxb
                                                        @Override // defpackage.et5
                                                        public final Object b() {
                                                            byte b6 = b3;
                                                            woi woiVar = woi.a;
                                                            fua fuaVar4 = fuaVar3;
                                                            gt5 gt5Var15 = gt5Var14;
                                                            switch (b6) {
                                                                case 0:
                                                                    gt5Var15.j(fuaVar4.n);
                                                                    break;
                                                                case 1:
                                                                    gt5Var15.j(fuaVar4.n);
                                                                    break;
                                                                case 2:
                                                                    gt5Var15.j(fuaVar4.n);
                                                                    break;
                                                                default:
                                                                    gt5Var15.j(new vrc(fuaVar4.n, null, null));
                                                                    break;
                                                            }
                                                            return woiVar;
                                                        }
                                                    };
                                                    uu5Var3.t0(objT11);
                                                }
                                                et5 et5Var9 = (et5) objT11;
                                                final gt5 gt5Var15 = gt5Var9;
                                                boolean zG6 = uu5Var3.g(gt5Var15) | uu5Var3.i(fuaVar3);
                                                Object objT12 = uu5Var3.T();
                                                if (zG6 || objT12 == jy1Var) {
                                                    objT12 = new et5() { // from class: vxb
                                                        @Override // defpackage.et5
                                                        public final Object b() {
                                                            byte b6 = b4;
                                                            woi woiVar = woi.a;
                                                            fua fuaVar4 = fuaVar3;
                                                            gt5 gt5Var16 = gt5Var15;
                                                            switch (b6) {
                                                                case 0:
                                                                    gt5Var16.j(fuaVar4.n);
                                                                    break;
                                                                case 1:
                                                                    gt5Var16.j(fuaVar4.n);
                                                                    break;
                                                                case 2:
                                                                    gt5Var16.j(fuaVar4.n);
                                                                    break;
                                                                default:
                                                                    gt5Var16.j(new vrc(fuaVar4.n, null, null));
                                                                    break;
                                                            }
                                                            return woiVar;
                                                        }
                                                    };
                                                    uu5Var3.t0(objT12);
                                                }
                                                et5 et5Var10 = (et5) objT12;
                                                final gt5 gt5Var16 = gt5Var10;
                                                boolean zG7 = uu5Var3.g(gt5Var16) | uu5Var3.i(fuaVar3);
                                                Object objT13 = uu5Var3.T();
                                                if (zG7 || objT13 == jy1Var) {
                                                    objT13 = new et5() { // from class: vxb
                                                        @Override // defpackage.et5
                                                        public final Object b() {
                                                            byte b6 = b5;
                                                            woi woiVar = woi.a;
                                                            fua fuaVar4 = fuaVar3;
                                                            gt5 gt5Var17 = gt5Var16;
                                                            switch (b6) {
                                                                case 0:
                                                                    gt5Var17.j(fuaVar4.n);
                                                                    break;
                                                                case 1:
                                                                    gt5Var17.j(fuaVar4.n);
                                                                    break;
                                                                case 2:
                                                                    gt5Var17.j(fuaVar4.n);
                                                                    break;
                                                                default:
                                                                    gt5Var17.j(new vrc(fuaVar4.n, null, null));
                                                                    break;
                                                            }
                                                            return woiVar;
                                                        }
                                                    };
                                                    uu5Var3.t0(objT13);
                                                }
                                                et5 et5Var11 = (et5) objT13;
                                                boolean zI7 = uu5Var3.i(fuaVar3);
                                                Object objT14 = uu5Var3.T();
                                                if (zI7 || objT14 == jy1Var) {
                                                    objT14 = new gt5() { // from class: uxb
                                                        @Override // defpackage.gt5
                                                        public final Object j(Object obj8) {
                                                            byte b6 = b3;
                                                            woi woiVar = woi.a;
                                                            fua fuaVar4 = fuaVar3;
                                                            switch (b6) {
                                                                case 0:
                                                                    ce6 ce6Var = (ce6) obj8;
                                                                    ce6Var.getClass();
                                                                    fuaVar4.s(new msa(ce6Var));
                                                                    break;
                                                                default:
                                                                    fuaVar4.s(new nsa(((Integer) obj8).intValue()));
                                                                    break;
                                                            }
                                                            return woiVar;
                                                        }
                                                    };
                                                    uu5Var3.t0(objT14);
                                                }
                                                gt5 gt5Var17 = (gt5) objT14;
                                                boolean zI8 = uu5Var3.i(fuaVar3);
                                                Object objT15 = uu5Var3.T();
                                                if (zI8 || objT15 == jy1Var) {
                                                    objT15 = new rxb(fuaVar3, (byte) 1);
                                                    uu5Var3.t0(objT15);
                                                }
                                                et5 et5Var12 = (et5) objT15;
                                                boolean zG8 = uu5Var3.g(gt5Var16);
                                                Object objT16 = uu5Var3.T();
                                                if (zG8 || objT16 == jy1Var) {
                                                    objT16 = new u65(gt5Var16, (byte) 20);
                                                    uu5Var3.t0(objT16);
                                                }
                                                gt5 gt5Var18 = (gt5) objT16;
                                                boolean zG9 = uu5Var3.g(e4aVar2);
                                                a6a a6aVar3 = a6aVar2;
                                                boolean zI9 = zG9 | uu5Var3.i(a6aVar3);
                                                ut5 ut5Var9 = ut5Var5;
                                                boolean zG10 = zI9 | uu5Var3.g(ut5Var9);
                                                wt5 wt5Var3 = wt5Var2;
                                                boolean zG11 = zG10 | uu5Var3.g(wt5Var3);
                                                Object objT17 = uu5Var3.T();
                                                if (zG11 || objT17 == jy1Var) {
                                                    pxb pxbVar = new pxb(e4aVar2, a6aVar3, ut5Var9, wt5Var3, (byte) 1);
                                                    uu5Var3.t0(pxbVar);
                                                    objT17 = pxbVar;
                                                }
                                                et5 et5Var13 = (et5) objT17;
                                                gt5 gt5Var19 = gt5Var11;
                                                boolean zG12 = uu5Var3.g(gt5Var19);
                                                Object objT18 = uu5Var3.T();
                                                if (zG12 || objT18 == jy1Var) {
                                                    objT18 = new u65(gt5Var19, (byte) 21);
                                                    uu5Var3.t0(objT18);
                                                }
                                                gt5 gt5Var20 = (gt5) objT18;
                                                boolean zI10 = uu5Var3.i(fuaVar3);
                                                Object objT19 = uu5Var3.T();
                                                if (zI10 || objT19 == jy1Var) {
                                                    objT19 = new rxb(fuaVar3, (byte) 2);
                                                    uu5Var3.t0(objT19);
                                                }
                                                et5 et5Var14 = (et5) objT19;
                                                ut5 ut5Var10 = ut5Var8;
                                                boolean zG13 = uu5Var3.g(ut5Var10) | uu5Var3.i(fuaVar3) | uu5Var3.g(e4aVar2);
                                                Object objT20 = uu5Var3.T();
                                                if (zG13 || objT20 == jy1Var) {
                                                    objT20 = new zi9(ut5Var10, fuaVar3, e4aVar2, (byte) 15);
                                                    uu5Var3.t0(objT20);
                                                }
                                                et5 et5Var15 = (et5) objT20;
                                                boolean zI11 = uu5Var3.i(fuaVar3);
                                                Object objT21 = uu5Var3.T();
                                                if (zI11 || objT21 == jy1Var) {
                                                    final byte b6 = 0;
                                                    objT21 = new gt5() { // from class: uxb
                                                        @Override // defpackage.gt5
                                                        public final Object j(Object obj8) {
                                                            byte b7 = b6;
                                                            woi woiVar = woi.a;
                                                            fua fuaVar4 = fuaVar3;
                                                            switch (b7) {
                                                                case 0:
                                                                    ce6 ce6Var = (ce6) obj8;
                                                                    ce6Var.getClass();
                                                                    fuaVar4.s(new msa(ce6Var));
                                                                    break;
                                                                default:
                                                                    fuaVar4.s(new nsa(((Integer) obj8).intValue()));
                                                                    break;
                                                            }
                                                            return woiVar;
                                                        }
                                                    };
                                                    uu5Var3.t0(objT21);
                                                }
                                                k2a.p(ftaVar2, str6, et5Var2, et5Var3, et5Var4, et5Var5, ut5Var9, ut5Var6, wt5Var3, vt5Var2, ut5Var7, et5Var6, et5Var7, et5Var8, et5Var9, et5Var10, et5Var11, gt5Var17, et5Var12, gt5Var18, et5Var13, gt5Var20, et5Var14, et5Var15, (gt5) objT21, gt5Var12, null, null, null, uu5Var3, 0);
                                            } else {
                                                uu5Var3.b0();
                                            }
                                            return woi.a;
                                        }
                                    }, uu5Var2), uu5Var2, 56);
                                    uu5Var2.r(false);
                                }
                                z2 = true;
                            }
                            uu5Var2.r(z2);
                        }
                        z2 = true;
                        uu5Var2.r(z2);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 805309440, 439);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: xxb
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    n7b.m(et5Var, ut5Var, ut5Var2, wt5Var, vt5Var, ut5Var3, gt5Var, gt5Var2, gt5Var3, gt5Var4, gt5Var5, fuaVar, ut5Var4, gt5Var6, (uu5) obj3, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final ArrayList m0(ArrayList arrayList, List list) {
        arrayList.getClass();
        list.getClass();
        ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            qh9 qh9Var = (qh9) obj;
            arrayList2.add(new k3b(qh9Var.b, qh9Var.a));
        }
        Set setD1 = ql2.D1(arrayList2);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : list) {
            qh9 qh9Var2 = (qh9) obj2;
            if (!setD1.contains(new k3b(qh9Var2.b, qh9Var2.a))) {
                arrayList3.add(obj2);
            }
        }
        return arrayList3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r0v37 */
    public static final void n(final boolean z, final int i, final et5 et5Var, final et5 et5Var2, final ut5 ut5Var, final ut5 ut5Var2, final wt5 wt5Var, final vt5 vt5Var, final ut5 ut5Var3, final et5 et5Var3, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final et5 et5Var4, final gt5 gt5Var5, final gt5 gt5Var6, final gt5 gt5Var7, final et5 et5Var5, final et5 et5Var6, final et5 et5Var7, final gt5 gt5Var8, qza qzaVar, uu5 uu5Var, final int i2, final int i3, final int i4) {
        int i5;
        int i6;
        int i7;
        final qza qzaVar2;
        uu5 uu5Var2;
        ?? r0;
        uu5 uu5Var3;
        qza qzaVar3;
        qza qzaVar4;
        e4a e4aVar;
        Object obj;
        uu5 uu5Var4;
        int i8;
        uu5 uu5Var5;
        uu5 uu5Var6 = uu5Var;
        uu5Var6.k0(-872166065);
        if ((i2 & 6) == 0) {
            i5 = (uu5Var6.h(z) ? 4 : 2) | i2;
        } else {
            i5 = i2;
        }
        if ((i2 & 48) == 0) {
            i5 |= uu5Var6.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i5 |= uu5Var6.i(et5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i5 |= uu5Var6.i(et5Var2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i5 |= uu5Var6.i(ut5Var) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i5 |= uu5Var6.i(ut5Var2) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i5 |= uu5Var6.i(wt5Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i5 |= uu5Var6.i(vt5Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i5 |= uu5Var6.i(ut5Var3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i5 |= uu5Var6.i(et5Var3) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i6 = i3 | (uu5Var6.i(gt5Var) ? 4 : 2);
        } else {
            i6 = i3;
        }
        if ((i3 & 48) == 0) {
            i6 |= uu5Var6.i(gt5Var2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i6 |= uu5Var6.i(gt5Var3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i6 |= uu5Var6.i(gt5Var4) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i6 |= uu5Var6.i(et5Var4) ? 16384 : 8192;
        }
        if ((i3 & 196608) == 0) {
            i6 |= uu5Var6.i(gt5Var5) ? 131072 : 65536;
        }
        if ((i3 & 1572864) == 0) {
            i6 |= uu5Var6.i(gt5Var6) ? 1048576 : 524288;
        }
        if ((i3 & 12582912) == 0) {
            i6 |= uu5Var6.i(gt5Var7) ? 8388608 : 4194304;
        }
        if ((i3 & 100663296) == 0) {
            i6 |= uu5Var6.i(et5Var5) ? 67108864 : 33554432;
        }
        if ((i3 & 805306368) == 0) {
            i6 |= uu5Var6.i(et5Var6) ? 536870912 : 268435456;
        }
        if ((i4 & 6) == 0) {
            i7 = i4 | (uu5Var6.i(et5Var7) ? 4 : 2);
        } else {
            i7 = i4;
        }
        if ((i4 & 48) == 0) {
            i7 |= uu5Var6.i(gt5Var8) ? 32 : 16;
        }
        int i9 = i7;
        if ((i4 & 384) == 0) {
            i9 |= 128;
        }
        if (uu5Var6.Y(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378 && (i9 & 147) == 146) ? false : true)) {
            uu5Var6.d0();
            if ((i2 & 1) == 0 || uu5Var6.D()) {
                wzi wziVarA = zl9.a(uu5Var6);
                r0 = 0;
                pzi pziVarR = d26.R(r1d.a(qza.class), wziVarA, null, (szi) uu5Var6.k(zl9.a), v76.I(wziVarA), uu5Var6);
                uu5Var3 = uu5Var6;
                qzaVar3 = (qza) pziVarR;
            } else {
                uu5Var6.b0();
                qzaVar3 = qzaVar;
                r0 = 0;
                uu5Var3 = uu5Var6;
            }
            uu5Var3.s();
            e4a e4aVarB = zsk.B(qzaVar3.M, uu5Var3);
            final e4a e4aVarB2 = zsk.B(qzaVar3.Q, uu5Var3);
            Object obj2 = a13.a;
            if (z) {
                qzaVar4 = qzaVar3;
                e4aVar = e4aVarB;
                obj = obj2;
                uu5 uu5Var7 = uu5Var3;
                uu5Var7.i0(1854467731);
                uu5Var7.r(r0);
                uu5Var4 = uu5Var7;
            } else {
                uu5Var3.i0(1854340879);
                Object objT = uu5Var3.T();
                if (objT == obj2) {
                    objT = gzf.a(new zxb(e4aVarB, r0));
                    uu5Var3.t0(objT);
                }
                e4aVar = e4aVarB;
                obj = obj2;
                qzaVar4 = qzaVar3;
                lch.a(ech.t, (Set) ((d5g) objT).getValue(), null, uu5Var3, 6, 4);
                uu5 uu5Var8 = uu5Var3;
                uu5Var8.r(r0);
                uu5Var4 = uu5Var8;
            }
            Object objT2 = uu5Var4.T();
            if (objT2 == obj) {
                objT2 = cg5.f(uu5Var4);
            }
            cyf cyfVar = (cyf) objT2;
            final String strD0 = ual.d0(R.string.profile_default_name, uu5Var4);
            final a6a a6aVar = (a6a) uu5Var4.k(rh9.a);
            String str = ((pxa) e4aVar.getValue()).m0;
            if (str == null) {
                uu5Var4.i0(1854819828);
                uu5Var4.r(r0);
            } else {
                uu5Var4.i0(1854819829);
                String strI = ry1.I(str, uu5Var4);
                boolean zG = uu5Var4.g(strI) | uu5Var4.i(qzaVar4);
                Object objT3 = uu5Var4.T();
                if (zG || objT3 == obj) {
                    objT3 = new oza(cyfVar, strI, qzaVar4, (ja3) null);
                    uu5Var4.t0(objT3);
                }
                jn4.h((ut5) objT3, uu5Var4, str);
                uu5Var4.r(false);
            }
            final ut5 ut5VarJ0 = h7e.j0(uu5Var4);
            long j = ((pl8) uu5Var4.k(sl8.a)).a.n;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), j, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            final qza qzaVar5 = qzaVar4;
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarW);
            u03.d.getClass();
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(ci7.l0);
            } else {
                uu5Var4.w0();
            }
            tl8.P(akd.y, uu5Var4, wa9VarC);
            tl8.P(akd.x, uu5Var4, scbVarM);
            tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
            tl8.K(uu5Var4);
            tl8.P(akd.w, uu5Var4, sr9VarF0);
            if (((pxa) e4aVar.getValue()).b) {
                uu5Var4.i0(1722338851);
                i8 = 0;
                j(0, uu5Var4, null);
                uu5Var4.r(false);
                uu5Var5 = uu5Var4;
            } else {
                ((pxa) e4aVar.getValue()).getClass();
                uu5Var4.i0(1722353498);
                final e4a e4aVar2 = e4aVar;
                uu5 uu5Var9 = uu5Var;
                ick.c(x0e.a.a(Boolean.FALSE), ul8.N(-1298444330, new ut5() { // from class: oxb
                    @Override // defpackage.ut5
                    public final Object p(Object obj3, Object obj4) {
                        uu5 uu5Var10 = (uu5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        byte b2 = 1;
                        byte b3 = 2;
                        if (uu5Var10.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            e4a e4aVar3 = e4aVar2;
                            pxa pxaVar = (pxa) e4aVar3.getValue();
                            dtg dtgVar = (dtg) e4aVarB2.getValue();
                            ut5 ut5Var4 = ut5VarJ0;
                            boolean zG2 = uu5Var10.g(ut5Var4) | uu5Var10.g(e4aVar3);
                            String str2 = strD0;
                            boolean zG3 = zG2 | uu5Var10.g(str2);
                            Object objT4 = uu5Var10.T();
                            byte b4 = 13;
                            jy1 jy1Var = a13.a;
                            if (zG3 || objT4 == jy1Var) {
                                objT4 = new zi9(ut5Var4, e4aVar3, str2, b4);
                                uu5Var10.t0(objT4);
                            }
                            et5 et5Var8 = (et5) objT4;
                            gt5 gt5Var9 = gt5Var2;
                            boolean zG4 = uu5Var10.g(gt5Var9);
                            Object objT5 = uu5Var10.T();
                            if (zG4 || objT5 == jy1Var) {
                                objT5 = new py9(gt5Var9, (byte) 21);
                                uu5Var10.t0(objT5);
                            }
                            et5 et5Var9 = (et5) objT5;
                            gt5 gt5Var10 = gt5Var3;
                            boolean zG5 = uu5Var10.g(gt5Var10);
                            Object objT6 = uu5Var10.T();
                            if (zG5 || objT6 == jy1Var) {
                                objT6 = new py9(gt5Var10, (byte) 22);
                                uu5Var10.t0(objT6);
                            }
                            et5 et5Var10 = (et5) objT6;
                            gt5 gt5Var11 = gt5Var4;
                            boolean zG6 = uu5Var10.g(gt5Var11);
                            Object objT7 = uu5Var10.T();
                            if (zG6 || objT7 == jy1Var) {
                                objT7 = new py9(gt5Var11, (byte) 23);
                                uu5Var10.t0(objT7);
                            }
                            et5 et5Var11 = (et5) objT7;
                            gt5 gt5Var12 = gt5Var5;
                            boolean zG7 = uu5Var10.g(gt5Var12);
                            gt5 gt5Var13 = gt5Var6;
                            boolean zG8 = zG7 | uu5Var10.g(gt5Var13);
                            et5 et5Var12 = et5Var5;
                            boolean zG9 = zG8 | uu5Var10.g(et5Var12);
                            Object objT8 = uu5Var10.T();
                            if (zG9 || objT8 == jy1Var) {
                                objT8 = new qxb(gt5Var12, gt5Var13, et5Var12, (byte) 0);
                                uu5Var10.t0(objT8);
                            }
                            gt5 gt5Var14 = (gt5) objT8;
                            qza qzaVar6 = qzaVar5;
                            boolean zI = uu5Var10.i(qzaVar6);
                            Object objT9 = uu5Var10.T();
                            byte b5 = 8;
                            if (zI || objT9 == jy1Var) {
                                objT9 = new swa(qzaVar6, b5);
                                uu5Var10.t0(objT9);
                            }
                            gt5 gt5Var15 = (gt5) objT9;
                            boolean zI2 = uu5Var10.i(qzaVar6);
                            Object objT10 = uu5Var10.T();
                            byte b6 = 9;
                            if (zI2 || objT10 == jy1Var) {
                                objT10 = new swa(qzaVar6, b6);
                                uu5Var10.t0(objT10);
                            }
                            gt5 gt5Var16 = (gt5) objT10;
                            boolean zI3 = uu5Var10.i(qzaVar6);
                            Object objT11 = uu5Var10.T();
                            byte b7 = 10;
                            if (zI3 || objT11 == jy1Var) {
                                objT11 = new swa(qzaVar6, b7);
                                uu5Var10.t0(objT11);
                            }
                            gt5 gt5Var17 = (gt5) objT11;
                            boolean zI4 = uu5Var10.i(qzaVar6);
                            Object objT12 = uu5Var10.T();
                            byte b8 = 11;
                            if (zI4 || objT12 == jy1Var) {
                                objT12 = new swa(qzaVar6, b8);
                                uu5Var10.t0(objT12);
                            }
                            gt5 gt5Var18 = (gt5) objT12;
                            boolean zI5 = uu5Var10.i(qzaVar6);
                            Object objT13 = uu5Var10.T();
                            if (zI5 || objT13 == jy1Var) {
                                objT13 = new xwa(qzaVar6, (byte) 15);
                                uu5Var10.t0(objT13);
                            }
                            et5 et5Var13 = (et5) objT13;
                            boolean zI6 = uu5Var10.i(qzaVar6);
                            Object objT14 = uu5Var10.T();
                            if (zI6 || objT14 == jy1Var) {
                                objT14 = new xwa(qzaVar6, b2);
                                uu5Var10.t0(objT14);
                            }
                            et5 et5Var14 = (et5) objT14;
                            boolean zI7 = uu5Var10.i(qzaVar6);
                            Object objT15 = uu5Var10.T();
                            if (zI7 || objT15 == jy1Var) {
                                objT15 = new xwa(qzaVar6, b3);
                                uu5Var10.t0(objT15);
                            }
                            et5 et5Var15 = (et5) objT15;
                            boolean zI8 = uu5Var10.i(qzaVar6);
                            Object objT16 = uu5Var10.T();
                            byte b9 = 3;
                            if (zI8 || objT16 == jy1Var) {
                                objT16 = new xwa(qzaVar6, b9);
                                uu5Var10.t0(objT16);
                            }
                            et5 et5Var16 = (et5) objT16;
                            boolean zI9 = uu5Var10.i(qzaVar6);
                            Object objT17 = uu5Var10.T();
                            if (zI9 || objT17 == jy1Var) {
                                objT17 = new swa(qzaVar6, b9);
                                uu5Var10.t0(objT17);
                            }
                            gt5 gt5Var19 = (gt5) objT17;
                            boolean zI10 = uu5Var10.i(qzaVar6);
                            Object objT18 = uu5Var10.T();
                            byte b10 = 4;
                            if (zI10 || objT18 == jy1Var) {
                                objT18 = new swa(qzaVar6, b10);
                                uu5Var10.t0(objT18);
                            }
                            gt5 gt5Var20 = (gt5) objT18;
                            boolean zI11 = uu5Var10.i(qzaVar6);
                            Object objT19 = uu5Var10.T();
                            byte b11 = 5;
                            if (zI11 || objT19 == jy1Var) {
                                objT19 = new swa(qzaVar6, b11);
                                uu5Var10.t0(objT19);
                            }
                            gt5 gt5Var21 = (gt5) objT19;
                            boolean zI12 = uu5Var10.i(qzaVar6);
                            Object objT20 = uu5Var10.T();
                            if (zI12 || objT20 == jy1Var) {
                                objT20 = new xwa(qzaVar6, b10);
                                uu5Var10.t0(objT20);
                            }
                            et5 et5Var17 = (et5) objT20;
                            boolean zI13 = uu5Var10.i(qzaVar6);
                            Object objT21 = uu5Var10.T();
                            if (zI13 || objT21 == jy1Var) {
                                objT21 = new xwa(qzaVar6, b11);
                                uu5Var10.t0(objT21);
                            }
                            et5 et5Var18 = (et5) objT21;
                            boolean zI14 = uu5Var10.i(qzaVar6);
                            Object objT22 = uu5Var10.T();
                            byte b12 = 6;
                            if (zI14 || objT22 == jy1Var) {
                                objT22 = new xwa(qzaVar6, b12);
                                uu5Var10.t0(objT22);
                            }
                            et5 et5Var19 = (et5) objT22;
                            boolean zI15 = uu5Var10.i(qzaVar6);
                            Object objT23 = uu5Var10.T();
                            byte b13 = 7;
                            if (zI15 || objT23 == jy1Var) {
                                objT23 = new xwa(qzaVar6, b13);
                                uu5Var10.t0(objT23);
                            }
                            et5 et5Var20 = (et5) objT23;
                            boolean zI16 = uu5Var10.i(qzaVar6);
                            Object objT24 = uu5Var10.T();
                            if (zI16 || objT24 == jy1Var) {
                                objT24 = new swa(qzaVar6, b12);
                                uu5Var10.t0(objT24);
                            }
                            gt5 gt5Var22 = (gt5) objT24;
                            boolean zI17 = uu5Var10.i(qzaVar6);
                            Object objT25 = uu5Var10.T();
                            if (zI17 || objT25 == jy1Var) {
                                objT25 = new xwa(qzaVar6, b5);
                                uu5Var10.t0(objT25);
                            }
                            et5 et5Var21 = (et5) objT25;
                            boolean zI18 = uu5Var10.i(qzaVar6);
                            Object objT26 = uu5Var10.T();
                            if (zI18 || objT26 == jy1Var) {
                                objT26 = new xwa(qzaVar6, b6);
                                uu5Var10.t0(objT26);
                            }
                            et5 et5Var22 = (et5) objT26;
                            boolean zI19 = uu5Var10.i(qzaVar6);
                            Object objT27 = uu5Var10.T();
                            if (zI19 || objT27 == jy1Var) {
                                objT27 = new xwa(qzaVar6, (byte) 10);
                                uu5Var10.t0(objT27);
                            }
                            et5 et5Var23 = (et5) objT27;
                            boolean zG10 = uu5Var10.g(e4aVar3);
                            a6a a6aVar2 = a6aVar;
                            boolean zI20 = zG10 | uu5Var10.i(a6aVar2);
                            ut5 ut5Var5 = ut5Var;
                            boolean zG11 = zI20 | uu5Var10.g(ut5Var5);
                            wt5 wt5Var2 = wt5Var;
                            boolean zG12 = zG11 | uu5Var10.g(wt5Var2);
                            Object objT28 = uu5Var10.T();
                            if (zG12 || objT28 == jy1Var) {
                                pxb pxbVar = new pxb(e4aVar3, a6aVar2, ut5Var5, wt5Var2, (byte) 0);
                                uu5Var10.t0(pxbVar);
                                objT28 = pxbVar;
                            }
                            et5 et5Var24 = (et5) objT28;
                            boolean zI21 = uu5Var10.i(qzaVar6);
                            Object objT29 = uu5Var10.T();
                            if (zI21 || objT29 == jy1Var) {
                                objT29 = new xwa(qzaVar6, b8);
                                uu5Var10.t0(objT29);
                            }
                            et5 et5Var25 = (et5) objT29;
                            boolean zI22 = uu5Var10.i(qzaVar6);
                            Object objT30 = uu5Var10.T();
                            if (zI22 || objT30 == jy1Var) {
                                objT30 = new xwa(qzaVar6, (byte) 12);
                                uu5Var10.t0(objT30);
                            }
                            et5 et5Var26 = (et5) objT30;
                            boolean zI23 = uu5Var10.i(qzaVar6);
                            Object objT31 = uu5Var10.T();
                            if (zI23 || objT31 == jy1Var) {
                                objT31 = new xwa(qzaVar6, (byte) 13);
                                uu5Var10.t0(objT31);
                            }
                            et5 et5Var27 = (et5) objT31;
                            boolean zI24 = uu5Var10.i(qzaVar6);
                            Object objT32 = uu5Var10.T();
                            if (zI24 || objT32 == jy1Var) {
                                objT32 = new swa(qzaVar6, b13);
                                uu5Var10.t0(objT32);
                            }
                            gt5 gt5Var23 = (gt5) objT32;
                            boolean zI25 = uu5Var10.i(qzaVar6);
                            Object objT33 = uu5Var10.T();
                            if (zI25 || objT33 == jy1Var) {
                                objT33 = new xwa(qzaVar6, (byte) 14);
                                uu5Var10.t0(objT33);
                            }
                            yg7.m(z, i, pxaVar, dtgVar, et5Var2, et5Var, et5Var8, ut5Var5, ut5Var2, wt5Var2, vt5Var, ut5Var3, et5Var3, gt5Var, et5Var9, et5Var10, et5Var11, et5Var4, gt5Var14, et5Var6, et5Var7, gt5Var8, gt5Var15, gt5Var16, gt5Var17, gt5Var18, et5Var13, et5Var14, et5Var15, et5Var16, gt5Var19, gt5Var20, gt5Var21, et5Var17, et5Var18, et5Var19, et5Var20, gt5Var22, et5Var21, et5Var22, et5Var23, et5Var24, et5Var25, et5Var26, et5Var27, gt5Var23, (et5) objT33, gt5Var7, null, null, null, null, null, uu5Var10, 0);
                        } else {
                            uu5Var10.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var9), uu5Var9, 56);
                i8 = 0;
                uu5Var9.r(false);
                uu5Var5 = uu5Var9;
            }
            sr9 sr9VarA = yn1.a.a(pr9Var, xe8.B);
            WeakHashMap weakHashMap = mak.w;
            ick.b(cyfVar, leg.J0(sr9VarA, 0.0f, 0.0f, 0.0f, nal.c(e9e.j(uu5Var5).e, uu5Var5).a() + 80.0f + 0.0f, 7), uu5Var5, 6, i8);
            uu5Var5.r(true);
            qzaVar2 = qzaVar5;
            uu5Var2 = uu5Var5;
        } else {
            uu5Var6.b0();
            qzaVar2 = qzaVar;
            uu5Var2 = uu5Var6;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: yxb
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(i2 | 1);
                    int iK2 = nal.K(i3);
                    int iK3 = nal.K(i4);
                    n7b.n(z, i, et5Var, et5Var2, ut5Var, ut5Var2, wt5Var, vt5Var, ut5Var3, et5Var3, gt5Var, gt5Var2, gt5Var3, gt5Var4, et5Var4, gt5Var5, gt5Var6, gt5Var7, et5Var5, et5Var6, et5Var7, gt5Var8, qzaVar2, (uu5) obj3, iK, iK2, iK3);
                    return woi.a;
                }
            };
        }
    }

    public static final jtd n0(jtd jtdVar) {
        dvf dvfVar = dvf.t;
        return jtd.a(jtd.a(jtdVar, null, dvfVar, dvfVar, dvfVar, null, false, false, null, null, null, null, null, null, null, null, false, null, false, null, 524001), null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, false, dvfVar, false, null, 327679);
    }

    public static final r13 o(xli xliVar, l13 l13Var) {
        return new r13(l13Var, xliVar);
    }

    public static final void p(y9h y9hVar, zd9 zd9Var, v2 v2Var, l8g l8gVar, et5 et5Var, uu5 uu5Var, int i) {
        v2Var.getClass();
        l8gVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-963816683);
        int i2 = i | (uu5Var.g(y9hVar) ? 4 : 2) | (uu5Var.e(zd9Var.ordinal()) ? 32 : 16) | (uu5Var.g(v2Var) ? 256 : 128) | (uu5Var.g(l8gVar) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(320205852, new mi9((Object) v2Var, (Object) et5Var, (Object) l8gVar, uu5Var.k(rh9.a), (Object) y9hVar, (Object) zd9Var, (byte) 5), uu5Var), uu5Var, ((i2 >> 12) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0((byte) 25, i, et5Var, (Object) y9hVar, (Object) zd9Var, (Object) v2Var, (Object) l8gVar);
        }
    }

    public static final void q(rke rkeVar, fz1 fz1Var, uu5 uu5Var, int i) {
        int i2;
        za7 za7Var;
        rke rkeVar2 = rkeVar;
        fz1 fz1Var2 = fz1Var;
        uu5 uu5Var2 = uu5Var;
        bz1 bz1Var = rkeVar2.a;
        nz1 nz1Var = rkeVar2.b;
        uu5Var2.k0(836288361);
        int i3 = i | (uu5Var2.g(rkeVar2) ? 4 : 2) | (uu5Var2.g(fz1Var2) ? 32 : 16);
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            d17 d17VarW = dq4.w(nz1Var);
            ir5 ir5VarE = tz1.e(bz1Var);
            int i4 = ir5VarE.a;
            long jV = ch2.v(nz1Var, fz1Var2, uu5Var2);
            boolean z = bz1Var == bz1.v;
            int iOrdinal = bz1Var.ordinal();
            if (iOrdinal == 0) {
                i2 = 680;
            } else if (iOrdinal == 1) {
                i2 = 608;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                i2 = 486;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = v76.w(ttf.d(pr9Var, 1.0f), jV, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            boolean z3 = z;
            za7 za7Var2 = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var2);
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
            if (rkeVar2.s == null || fz1Var2.b == null) {
                za7Var = za7Var2;
                uu5Var2.i0(420597523);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(420514877);
                za7Var = za7Var2;
                ch2.a(fz1Var2.b, bz1Var.q / 2, jV, 0.0f, uu5Var, 0, 8);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            sr9 sr9VarH = ttf.h(ttf.f(leg.H0(tl8.G(pr9Var, 0.0f, (float) r6, 1), 72.0f, 0.0f, 2), 1.0f), r19.b - i4);
            bo2 bo2VarA = zn2.a(jn4.e, xe8.H, uu5Var2, 54);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH);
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
            fz1Var2 = fz1Var;
            rt6 rt6Var = fz1Var2.a;
            sr9 sr9VarF = d26.f(0.6666667f, ttf.v(new xj7(1.0f, false), 0.0f, i2, 1), true);
            nz1 nz1Var2 = nz1.q;
            ch2.g(rt6Var, sr9VarF, 42.0f, nz1Var == nz1Var2 ? 2594073385365405696L : 3746994885677285376L, nz1Var == nz1Var2 ? 0.22f : 0.45f, false, uu5Var, 384, 32);
            ayc.k(uu5Var, ttf.h(pr9Var, 48.0f));
            int i5 = i3 & 14;
            ch2.d(rkeVar, d17VarW, 3, 936, new hf5(0, z3, 0.0f, 26), !z3, 0, false, null, uu5Var, i5 | 3072, 448);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            rkeVar2 = rkeVar;
            fke.d(rkeVar2, ir5VarE.c, d17VarW.b, fz1Var2, uu5Var2, i5 | ((i3 << 6) & 7168), 0);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(rkeVar2, fz1Var2, i, (byte) 7);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0149  */
    /* JADX WARN: Code duplicated, block: B:103:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0155  */
    /* JADX WARN: Code duplicated, block: B:108:0x018e  */
    /* JADX WARN: Code duplicated, block: B:109:0x0192  */
    /* JADX WARN: Code duplicated, block: B:112:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:113:0x01da  */
    /* JADX WARN: Code duplicated, block: B:116:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:119:0x020e  */
    /* JADX WARN: Code duplicated, block: B:122:0x029e  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:126:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:129:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:130:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:133:0x0302  */
    /* JADX WARN: Code duplicated, block: B:135:0x030f  */
    /* JADX WARN: Code duplicated, block: B:137:0x033b  */
    /* JADX WARN: Code duplicated, block: B:139:0x0355  */
    /* JADX WARN: Code duplicated, block: B:142:0x0367  */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:82:0x010d  */
    /* JADX WARN: Code duplicated, block: B:92:0x012f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0135  */
    /* JADX WARN: Code duplicated, block: B:95:0x013a  */
    /* JADX WARN: Code duplicated, block: B:98:0x0142  */
    /* JADX WARN: Code duplicated, block: B:99:0x0145  */
    public static final void r(final String str, final long j, final String str2, final String str3, final boolean z, sr9 sr9Var, cz2 cz2Var, ev6 ev6Var, ev6 ev6Var2, final eu0 eu0Var, ea6 ea6Var, boolean z2, final cz2 cz2Var2, uu5 uu5Var, final int i, final int i2, final int i3) {
        ev6 ev6Var3;
        int i4;
        int i5;
        int i6;
        int i7;
        ea6 ea6Var2;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean z3;
        uu5 uu5Var2;
        final sr9 sr9Var2;
        final ev6 ev6Var4;
        final boolean z4;
        final ev6 ev6Var5;
        final ea6 ea6Var3;
        f0d f0dVarW;
        int i12;
        pr9 pr9Var;
        ea6 ea6VarM;
        int i13;
        ev6 ev6Var6;
        int i14;
        boolean z5;
        ea6 ea6Var4;
        sr9 sr9Var3;
        float fY;
        boolean z6;
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        sr9 sr9VarL;
        ea6 ea6Var5;
        yn1 yn1Var;
        boolean z7;
        float f;
        boolean z8;
        final cz2 cz2Var3 = cz2Var;
        uu5Var.k0(1492852386);
        int i15 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.f(j) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128);
        if ((i & 3072) == 0) {
            i15 |= uu5Var.g(str3) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i15 |= uu5Var.h(z) ? 16384 : 8192;
        }
        int i16 = i15 | 196608;
        if ((1572864 & i) == 0) {
            i16 |= uu5Var.i(cz2Var3) ? 1048576 : 524288;
        }
        if ((i3 & 128) == 0) {
            ev6Var3 = ev6Var;
            int i17 = uu5Var.i(ev6Var3) ? 8388608 : 4194304;
            int i18 = i16 | i17;
            if ((i3 & 256) == 0 || !uu5Var.i(ev6Var2)) {
                i4 = 33554432;
            } else {
                i4 = 67108864;
            }
            int i19 = i18 | i4;
            if (uu5Var.g(eu0Var)) {
                i5 = 536870912;
            } else {
                i5 = 268435456;
            }
            i6 = i19 | i5;
            i7 = i3 & 1024;
            if (i7 != 0) {
                i9 = i2 | 6;
                ea6Var2 = ea6Var;
            } else {
                ea6Var2 = ea6Var;
                if (uu5Var.g(ea6Var2)) {
                    i8 = 4;
                } else {
                    i8 = 2;
                }
                i9 = i2 | i8;
            }
            i10 = i3 & 2048;
            if (i10 != 0) {
                if ((i2 & 48) == 0) {
                    if (uu5Var.h(z2)) {
                        i11 = 32;
                    } else {
                        i11 = 16;
                    }
                    i9 |= i11;
                }
                int i20 = i9;
                if ((i6 & 306783379) == 306783378 || (i20 & 147) != 146) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i6 & 1, z3)) {
                    uu5Var.d0();
                    i12 = i & 1;
                    pr9Var = pr9.q;
                    ea6VarM = null;
                    if (i12 != 0 || uu5Var.D()) {
                        i13 = i3 & 128;
                        ev6Var6 = ev6.d;
                        if (i13 != 0) {
                            i14 = i6 & (-29360129);
                            ev6Var3 = ev6Var6;
                        } else {
                            i14 = i6;
                        }
                        if ((i3 & 256) != 0) {
                            i14 &= -234881025;
                        } else {
                            ev6Var6 = ev6Var2;
                        }
                        if (i7 != 0) {
                            ea6Var2 = null;
                        }
                        if (i10 != 0) {
                            z5 = false;
                        } else {
                            z5 = z2;
                        }
                        ea6Var4 = ea6Var2;
                        sr9Var3 = pr9Var;
                    } else {
                        uu5Var.b0();
                        int i21 = (i3 & 128) != 0 ? i6 & (-29360129) : i6;
                        if ((i3 & 256) != 0) {
                            i21 &= -234881025;
                        }
                        ev6Var6 = ev6Var2;
                        z5 = z2;
                        i14 = i21;
                        ev6Var3 = ev6Var3;
                        ea6Var4 = ea6Var2;
                        sr9Var3 = sr9Var;
                    }
                    uu5Var.s();
                    fY = Y(uu5Var);
                    ev6 ev6Var7 = ev6Var3;
                    sr9 sr9VarF = ttf.f(sr9Var3, 1.0f);
                    rg1 rg1Var = xe8.u;
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    sr9 sr9Var4 = sr9Var3;
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
                    u03.d.getClass();
                    uu5Var.m0();
                    z6 = uu5Var.T;
                    za7Var = ci7.l0;
                    if (z6) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00Var = akd.y;
                    tl8.P(e00Var, uu5Var, wa9VarC);
                    e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var, numValueOf);
                    tl8.K(uu5Var);
                    e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var, sr9VarF0);
                    sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode2 = Long.hashCode(uu5Var.U);
                    scb scbVarM2 = uu5Var.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF2);
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var, uu5Var, bo2VarA);
                    tl8.P(e00Var2, uu5Var, scbVarM2);
                    tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                    tl8.P(e00Var4, uu5Var, sr9VarF1);
                    sr9 sr9VarH = ttf.h(pr9Var, fY);
                    if (ea6Var4 == null) {
                        uu5Var.i0(234806877);
                        uu5Var.r(false);
                        sr9VarL = null;
                    } else {
                        uu5Var.i0(234806878);
                        sr9VarL = n86.l(pr9Var, ea6Var4, -1.0f, uu5Var);
                        uu5Var.r(false);
                    }
                    if (sr9VarL == null) {
                        sr9VarL = pr9Var;
                    }
                    int i22 = i14 >> 15;
                    ea6Var5 = ea6Var4;
                    f(str, j, ev6Var7, sr9VarH.K(sr9VarL), uu5Var, (i14 & 126) | (i22 & 896));
                    ayc.k(uu5Var, ttf.h(pr9Var, 56.0f));
                    cz2Var2.g(do2.a, uu5Var, 54);
                    uu5Var.r(true);
                    yn1Var = yn1.a;
                    int i23 = i14 >> 3;
                    e(str2, ev6Var6, str3, z, eu0Var, tl8.G(leg.J0(yn1Var.a(pr9Var, rg1Var), 16.0f, 0.0f, 0.0f, 0.0f, 14), 0.0f, (fY - 44.0f) + 0.0f, 1), uu5Var, ((i14 >> 6) & 14) | ((i14 >> 21) & 112) | (i23 & 896) | (i23 & 7168) | (i22 & 57344));
                    uu5Var2 = uu5Var;
                    if (cz2Var != null) {
                        uu5Var2.i0(1207364081);
                        sr9 sr9VarJ0 = leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 16.0f, 0.0f, 11);
                        if (z5) {
                            f = (fY - 2.0f) + 0.0f + 5.0f;
                        } else {
                            f = fY - 24.0f;
                        }
                        sr9 sr9VarG = tl8.G(sr9VarJ0, 0.0f, f + 0.0f, 1);
                        wa9 wa9VarC2 = tn1.c(xe8.y, false);
                        int iHashCode3 = Long.hashCode(uu5Var2.U);
                        scb scbVarM3 = uu5Var2.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarG);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, wa9VarC2);
                        tl8.P(e00Var2, uu5Var2, scbVarM3);
                        tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF3);
                        zk4 zk4Var = n86.d;
                        if (ea6Var5 == null) {
                            uu5Var2.i0(1091467625);
                            z8 = false;
                        } else {
                            z8 = false;
                            uu5Var2.i0(1091467626);
                            ea6VarM = n86.m(ea6Var5, uu5Var2);
                        }
                        uu5Var2.r(z8);
                        cz2Var3 = cz2Var;
                        ick.c(zk4Var.a(ea6VarM), ul8.N(-1200501413, new jf2(cz2Var3, (byte) 5), uu5Var2), uu5Var2, 56);
                        z7 = true;
                        uu5Var2.r(true);
                        uu5Var2.r(z8);
                    } else {
                        cz2Var3 = cz2Var;
                        z7 = true;
                        uu5Var2.i0(1208337574);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(z7);
                    sr9Var2 = sr9Var4;
                    ea6Var3 = ea6Var5;
                    z4 = z5;
                    ev6Var4 = ev6Var6;
                    ev6Var5 = ev6Var7;
                } else {
                    uu5Var2 = uu5Var;
                    uu5Var2.b0();
                    sr9Var2 = sr9Var;
                    ev6Var4 = ev6Var2;
                    z4 = z2;
                    ev6Var5 = ev6Var3;
                    ea6Var3 = ea6Var2;
                }
                f0dVarW = uu5Var2.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: fvb
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i | 1);
                            int iK2 = nal.K(i2);
                            n7b.r(str, j, str2, str3, z, sr9Var2, cz2Var3, ev6Var5, ev6Var4, eu0Var, ea6Var3, z4, cz2Var2, (uu5) obj, iK, iK2, i3);
                            return woi.a;
                        }
                    };
                }
            }
            i9 |= 48;
            int i24 = i9;
            if ((i6 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (uu5Var.Y(i6 & 1, z3)) {
                uu5Var.d0();
                i12 = i & 1;
                pr9Var = pr9.q;
                ea6VarM = null;
                if (i12 != 0) {
                    i13 = i3 & 128;
                    ev6Var6 = ev6.d;
                    if (i13 != 0) {
                        i14 = i6 & (-29360129);
                        ev6Var3 = ev6Var6;
                    } else {
                        i14 = i6;
                    }
                    if ((i3 & 256) != 0) {
                        i14 &= -234881025;
                    } else {
                        ev6Var6 = ev6Var2;
                    }
                    if (i7 != 0) {
                        ea6Var2 = null;
                    }
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    ea6Var4 = ea6Var2;
                    sr9Var3 = pr9Var;
                } else {
                    i13 = i3 & 128;
                    ev6Var6 = ev6.d;
                    if (i13 != 0) {
                        i14 = i6 & (-29360129);
                        ev6Var3 = ev6Var6;
                    } else {
                        i14 = i6;
                    }
                    if ((i3 & 256) != 0) {
                        i14 &= -234881025;
                    } else {
                        ev6Var6 = ev6Var2;
                    }
                    if (i7 != 0) {
                        ea6Var2 = null;
                    }
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    ea6Var4 = ea6Var2;
                    sr9Var3 = pr9Var;
                }
                uu5Var.s();
                fY = Y(uu5Var);
                ev6 ev6Var8 = ev6Var3;
                sr9 sr9VarF4 = ttf.f(sr9Var3, 1.0f);
                rg1 rg1Var2 = xe8.u;
                wa9 wa9VarC3 = tn1.c(rg1Var2, false);
                sr9 sr9Var5 = sr9Var3;
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarF4);
                u03.d.getClass();
                uu5Var.m0();
                z6 = uu5Var.T;
                za7Var = ci7.l0;
                if (z6) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00Var = akd.y;
                tl8.P(e00Var, uu5Var, wa9VarC3);
                e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var, scbVarM4);
                Integer numValueOf2 = Integer.valueOf(iHashCode4);
                e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var, numValueOf2);
                tl8.K(uu5Var);
                e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var, sr9VarF5);
                sr9 sr9VarF6 = ttf.f(pr9Var, 1.0f);
                bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode5 = Long.hashCode(uu5Var.U);
                scb scbVarM5 = uu5Var.m();
                sr9 sr9VarF7 = v7h.f0(uu5Var, sr9VarF6);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, bo2VarA2);
                tl8.P(e00Var2, uu5Var, scbVarM5);
                tb2.x(iHashCode5, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF7);
                sr9 sr9VarH2 = ttf.h(pr9Var, fY);
                if (ea6Var4 == null) {
                    uu5Var.i0(234806877);
                    uu5Var.r(false);
                    sr9VarL = null;
                } else {
                    uu5Var.i0(234806878);
                    sr9VarL = n86.l(pr9Var, ea6Var4, -1.0f, uu5Var);
                    uu5Var.r(false);
                }
                if (sr9VarL == null) {
                    sr9VarL = pr9Var;
                }
                int i25 = i14 >> 15;
                ea6Var5 = ea6Var4;
                f(str, j, ev6Var8, sr9VarH2.K(sr9VarL), uu5Var, (i14 & 126) | (i25 & 896));
                ayc.k(uu5Var, ttf.h(pr9Var, 56.0f));
                cz2Var2.g(do2.a, uu5Var, 54);
                uu5Var.r(true);
                yn1Var = yn1.a;
                int i26 = i14 >> 3;
                e(str2, ev6Var6, str3, z, eu0Var, tl8.G(leg.J0(yn1Var.a(pr9Var, rg1Var2), 16.0f, 0.0f, 0.0f, 0.0f, 14), 0.0f, (fY - 44.0f) + 0.0f, 1), uu5Var, ((i14 >> 6) & 14) | ((i14 >> 21) & 112) | (i26 & 896) | (i26 & 7168) | (i25 & 57344));
                uu5Var2 = uu5Var;
                if (cz2Var != null) {
                    uu5Var2.i0(1207364081);
                    sr9 sr9VarJ1 = leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 16.0f, 0.0f, 11);
                    if (z5) {
                        f = (fY - 2.0f) + 0.0f + 5.0f;
                    } else {
                        f = fY - 24.0f;
                    }
                    sr9 sr9VarG2 = tl8.G(sr9VarJ1, 0.0f, f + 0.0f, 1);
                    wa9 wa9VarC4 = tn1.c(xe8.y, false);
                    int iHashCode6 = Long.hashCode(uu5Var2.U);
                    scb scbVarM6 = uu5Var2.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var2, sr9VarG2);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC4);
                    tl8.P(e00Var2, uu5Var2, scbVarM6);
                    tb2.x(iHashCode6, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF8);
                    zk4 zk4Var2 = n86.d;
                    if (ea6Var5 == null) {
                        uu5Var2.i0(1091467625);
                        z8 = false;
                    } else {
                        z8 = false;
                        uu5Var2.i0(1091467626);
                        ea6VarM = n86.m(ea6Var5, uu5Var2);
                    }
                    uu5Var2.r(z8);
                    cz2Var3 = cz2Var;
                    ick.c(zk4Var2.a(ea6VarM), ul8.N(-1200501413, new jf2(cz2Var3, (byte) 5), uu5Var2), uu5Var2, 56);
                    z7 = true;
                    uu5Var2.r(true);
                    uu5Var2.r(z8);
                } else {
                    cz2Var3 = cz2Var;
                    z7 = true;
                    uu5Var2.i0(1208337574);
                    uu5Var2.r(false);
                }
                uu5Var2.r(z7);
                sr9Var2 = sr9Var5;
                ea6Var3 = ea6Var5;
                z4 = z5;
                ev6Var4 = ev6Var6;
                ev6Var5 = ev6Var8;
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                sr9Var2 = sr9Var;
                ev6Var4 = ev6Var2;
                z4 = z2;
                ev6Var5 = ev6Var3;
                ea6Var3 = ea6Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: fvb
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        n7b.r(str, j, str2, str3, z, sr9Var2, cz2Var3, ev6Var5, ev6Var4, eu0Var, ea6Var3, z4, cz2Var2, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        ev6Var3 = ev6Var;
        int i110 = i16 | i17;
        if ((i3 & 256) == 0) {
            i4 = 33554432;
        } else {
            i4 = 33554432;
        }
        int i111 = i110 | i4;
        if (uu5Var.g(eu0Var)) {
            i5 = 536870912;
        } else {
            i5 = 268435456;
        }
        i6 = i111 | i5;
        i7 = i3 & 1024;
        if (i7 != 0) {
            i9 = i2 | 6;
            ea6Var2 = ea6Var;
        } else {
            ea6Var2 = ea6Var;
            if (uu5Var.g(ea6Var2)) {
                i8 = 4;
            } else {
                i8 = 2;
            }
            i9 = i2 | i8;
        }
        i10 = i3 & 2048;
        if (i10 != 0) {
            if ((i2 & 48) == 0) {
                if (uu5Var.h(z2)) {
                    i11 = 32;
                } else {
                    i11 = 16;
                }
                i9 |= i11;
            }
            int i27 = i9;
            if ((i6 & 306783379) == 306783378) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (uu5Var.Y(i6 & 1, z3)) {
                uu5Var.d0();
                i12 = i & 1;
                pr9Var = pr9.q;
                ea6VarM = null;
                if (i12 != 0) {
                    i13 = i3 & 128;
                    ev6Var6 = ev6.d;
                    if (i13 != 0) {
                        i14 = i6 & (-29360129);
                        ev6Var3 = ev6Var6;
                    } else {
                        i14 = i6;
                    }
                    if ((i3 & 256) != 0) {
                        i14 &= -234881025;
                    } else {
                        ev6Var6 = ev6Var2;
                    }
                    if (i7 != 0) {
                        ea6Var2 = null;
                    }
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    ea6Var4 = ea6Var2;
                    sr9Var3 = pr9Var;
                } else {
                    i13 = i3 & 128;
                    ev6Var6 = ev6.d;
                    if (i13 != 0) {
                        i14 = i6 & (-29360129);
                        ev6Var3 = ev6Var6;
                    } else {
                        i14 = i6;
                    }
                    if ((i3 & 256) != 0) {
                        i14 &= -234881025;
                    } else {
                        ev6Var6 = ev6Var2;
                    }
                    if (i7 != 0) {
                        ea6Var2 = null;
                    }
                    if (i10 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    ea6Var4 = ea6Var2;
                    sr9Var3 = pr9Var;
                }
                uu5Var.s();
                fY = Y(uu5Var);
                ev6 ev6Var9 = ev6Var3;
                sr9 sr9VarF9 = ttf.f(sr9Var3, 1.0f);
                rg1 rg1Var3 = xe8.u;
                wa9 wa9VarC5 = tn1.c(rg1Var3, false);
                sr9 sr9Var6 = sr9Var3;
                int iHashCode7 = Long.hashCode(uu5Var.U);
                scb scbVarM7 = uu5Var.m();
                sr9 sr9VarF10 = v7h.f0(uu5Var, sr9VarF9);
                u03.d.getClass();
                uu5Var.m0();
                z6 = uu5Var.T;
                za7Var = ci7.l0;
                if (z6) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00Var = akd.y;
                tl8.P(e00Var, uu5Var, wa9VarC5);
                e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var, scbVarM7);
                Integer numValueOf3 = Integer.valueOf(iHashCode7);
                e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var, numValueOf3);
                tl8.K(uu5Var);
                e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var, sr9VarF10);
                sr9 sr9VarF11 = ttf.f(pr9Var, 1.0f);
                bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                int iHashCode8 = Long.hashCode(uu5Var.U);
                scb scbVarM8 = uu5Var.m();
                sr9 sr9VarF12 = v7h.f0(uu5Var, sr9VarF11);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, bo2VarA3);
                tl8.P(e00Var2, uu5Var, scbVarM8);
                tb2.x(iHashCode8, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF12);
                sr9 sr9VarH3 = ttf.h(pr9Var, fY);
                if (ea6Var4 == null) {
                    uu5Var.i0(234806877);
                    uu5Var.r(false);
                    sr9VarL = null;
                } else {
                    uu5Var.i0(234806878);
                    sr9VarL = n86.l(pr9Var, ea6Var4, -1.0f, uu5Var);
                    uu5Var.r(false);
                }
                if (sr9VarL == null) {
                    sr9VarL = pr9Var;
                }
                int i28 = i14 >> 15;
                ea6Var5 = ea6Var4;
                f(str, j, ev6Var9, sr9VarH3.K(sr9VarL), uu5Var, (i14 & 126) | (i28 & 896));
                ayc.k(uu5Var, ttf.h(pr9Var, 56.0f));
                cz2Var2.g(do2.a, uu5Var, 54);
                uu5Var.r(true);
                yn1Var = yn1.a;
                int i29 = i14 >> 3;
                e(str2, ev6Var6, str3, z, eu0Var, tl8.G(leg.J0(yn1Var.a(pr9Var, rg1Var3), 16.0f, 0.0f, 0.0f, 0.0f, 14), 0.0f, (fY - 44.0f) + 0.0f, 1), uu5Var, ((i14 >> 6) & 14) | ((i14 >> 21) & 112) | (i29 & 896) | (i29 & 7168) | (i28 & 57344));
                uu5Var2 = uu5Var;
                if (cz2Var != null) {
                    uu5Var2.i0(1207364081);
                    sr9 sr9VarJ2 = leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 16.0f, 0.0f, 11);
                    if (z5) {
                        f = (fY - 2.0f) + 0.0f + 5.0f;
                    } else {
                        f = fY - 24.0f;
                    }
                    sr9 sr9VarG3 = tl8.G(sr9VarJ2, 0.0f, f + 0.0f, 1);
                    wa9 wa9VarC6 = tn1.c(xe8.y, false);
                    int iHashCode9 = Long.hashCode(uu5Var2.U);
                    scb scbVarM9 = uu5Var2.m();
                    sr9 sr9VarF13 = v7h.f0(uu5Var2, sr9VarG3);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC6);
                    tl8.P(e00Var2, uu5Var2, scbVarM9);
                    tb2.x(iHashCode9, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF13);
                    zk4 zk4Var3 = n86.d;
                    if (ea6Var5 == null) {
                        uu5Var2.i0(1091467625);
                        z8 = false;
                    } else {
                        z8 = false;
                        uu5Var2.i0(1091467626);
                        ea6VarM = n86.m(ea6Var5, uu5Var2);
                    }
                    uu5Var2.r(z8);
                    cz2Var3 = cz2Var;
                    ick.c(zk4Var3.a(ea6VarM), ul8.N(-1200501413, new jf2(cz2Var3, (byte) 5), uu5Var2), uu5Var2, 56);
                    z7 = true;
                    uu5Var2.r(true);
                    uu5Var2.r(z8);
                } else {
                    cz2Var3 = cz2Var;
                    z7 = true;
                    uu5Var2.i0(1208337574);
                    uu5Var2.r(false);
                }
                uu5Var2.r(z7);
                sr9Var2 = sr9Var6;
                ea6Var3 = ea6Var5;
                z4 = z5;
                ev6Var4 = ev6Var6;
                ev6Var5 = ev6Var9;
            } else {
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                sr9Var2 = sr9Var;
                ev6Var4 = ev6Var2;
                z4 = z2;
                ev6Var5 = ev6Var3;
                ea6Var3 = ea6Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: fvb
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iK = nal.K(i | 1);
                        int iK2 = nal.K(i2);
                        n7b.r(str, j, str2, str3, z, sr9Var2, cz2Var3, ev6Var5, ev6Var4, eu0Var, ea6Var3, z4, cz2Var2, (uu5) obj, iK, iK2, i3);
                        return woi.a;
                    }
                };
            }
        }
        i9 |= 48;
        int i210 = i9;
        if ((i6 & 306783379) == 306783378) {
            z3 = true;
        } else {
            z3 = true;
        }
        if (uu5Var.Y(i6 & 1, z3)) {
            uu5Var.d0();
            i12 = i & 1;
            pr9Var = pr9.q;
            ea6VarM = null;
            if (i12 != 0) {
                i13 = i3 & 128;
                ev6Var6 = ev6.d;
                if (i13 != 0) {
                    i14 = i6 & (-29360129);
                    ev6Var3 = ev6Var6;
                } else {
                    i14 = i6;
                }
                if ((i3 & 256) != 0) {
                    i14 &= -234881025;
                } else {
                    ev6Var6 = ev6Var2;
                }
                if (i7 != 0) {
                    ea6Var2 = null;
                }
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                ea6Var4 = ea6Var2;
                sr9Var3 = pr9Var;
            } else {
                i13 = i3 & 128;
                ev6Var6 = ev6.d;
                if (i13 != 0) {
                    i14 = i6 & (-29360129);
                    ev6Var3 = ev6Var6;
                } else {
                    i14 = i6;
                }
                if ((i3 & 256) != 0) {
                    i14 &= -234881025;
                } else {
                    ev6Var6 = ev6Var2;
                }
                if (i7 != 0) {
                    ea6Var2 = null;
                }
                if (i10 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                ea6Var4 = ea6Var2;
                sr9Var3 = pr9Var;
            }
            uu5Var.s();
            fY = Y(uu5Var);
            ev6 ev6Var10 = ev6Var3;
            sr9 sr9VarF14 = ttf.f(sr9Var3, 1.0f);
            rg1 rg1Var4 = xe8.u;
            wa9 wa9VarC7 = tn1.c(rg1Var4, false);
            sr9 sr9Var7 = sr9Var3;
            int iHashCode10 = Long.hashCode(uu5Var.U);
            scb scbVarM10 = uu5Var.m();
            sr9 sr9VarF15 = v7h.f0(uu5Var, sr9VarF14);
            u03.d.getClass();
            uu5Var.m0();
            z6 = uu5Var.T;
            za7Var = ci7.l0;
            if (z6) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC7);
            e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM10);
            Integer numValueOf4 = Integer.valueOf(iHashCode10);
            e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf4);
            tl8.K(uu5Var);
            e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF15);
            sr9 sr9VarF16 = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA4 = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode11 = Long.hashCode(uu5Var.U);
            scb scbVarM11 = uu5Var.m();
            sr9 sr9VarF17 = v7h.f0(uu5Var, sr9VarF16);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA4);
            tl8.P(e00Var2, uu5Var, scbVarM11);
            tb2.x(iHashCode11, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF17);
            sr9 sr9VarH4 = ttf.h(pr9Var, fY);
            if (ea6Var4 == null) {
                uu5Var.i0(234806877);
                uu5Var.r(false);
                sr9VarL = null;
            } else {
                uu5Var.i0(234806878);
                sr9VarL = n86.l(pr9Var, ea6Var4, -1.0f, uu5Var);
                uu5Var.r(false);
            }
            if (sr9VarL == null) {
                sr9VarL = pr9Var;
            }
            int i211 = i14 >> 15;
            ea6Var5 = ea6Var4;
            f(str, j, ev6Var10, sr9VarH4.K(sr9VarL), uu5Var, (i14 & 126) | (i211 & 896));
            ayc.k(uu5Var, ttf.h(pr9Var, 56.0f));
            cz2Var2.g(do2.a, uu5Var, 54);
            uu5Var.r(true);
            yn1Var = yn1.a;
            int i212 = i14 >> 3;
            e(str2, ev6Var6, str3, z, eu0Var, tl8.G(leg.J0(yn1Var.a(pr9Var, rg1Var4), 16.0f, 0.0f, 0.0f, 0.0f, 14), 0.0f, (fY - 44.0f) + 0.0f, 1), uu5Var, ((i14 >> 6) & 14) | ((i14 >> 21) & 112) | (i212 & 896) | (i212 & 7168) | (i211 & 57344));
            uu5Var2 = uu5Var;
            if (cz2Var != null) {
                uu5Var2.i0(1207364081);
                sr9 sr9VarJ3 = leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 16.0f, 0.0f, 11);
                if (z5) {
                    f = (fY - 2.0f) + 0.0f + 5.0f;
                } else {
                    f = fY - 24.0f;
                }
                sr9 sr9VarG4 = tl8.G(sr9VarJ3, 0.0f, f + 0.0f, 1);
                wa9 wa9VarC8 = tn1.c(xe8.y, false);
                int iHashCode12 = Long.hashCode(uu5Var2.U);
                scb scbVarM12 = uu5Var2.m();
                sr9 sr9VarF18 = v7h.f0(uu5Var2, sr9VarG4);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC8);
                tl8.P(e00Var2, uu5Var2, scbVarM12);
                tb2.x(iHashCode12, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF18);
                zk4 zk4Var4 = n86.d;
                if (ea6Var5 == null) {
                    uu5Var2.i0(1091467625);
                    z8 = false;
                } else {
                    z8 = false;
                    uu5Var2.i0(1091467626);
                    ea6VarM = n86.m(ea6Var5, uu5Var2);
                }
                uu5Var2.r(z8);
                cz2Var3 = cz2Var;
                ick.c(zk4Var4.a(ea6VarM), ul8.N(-1200501413, new jf2(cz2Var3, (byte) 5), uu5Var2), uu5Var2, 56);
                z7 = true;
                uu5Var2.r(true);
                uu5Var2.r(z8);
            } else {
                cz2Var3 = cz2Var;
                z7 = true;
                uu5Var2.i0(1208337574);
                uu5Var2.r(false);
            }
            uu5Var2.r(z7);
            sr9Var2 = sr9Var7;
            ea6Var3 = ea6Var5;
            z4 = z5;
            ev6Var4 = ev6Var6;
            ev6Var5 = ev6Var10;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            ev6Var4 = ev6Var2;
            z4 = z2;
            ev6Var5 = ev6Var3;
            ea6Var3 = ea6Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: fvb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    int iK2 = nal.K(i2);
                    n7b.r(str, j, str2, str3, z, sr9Var2, cz2Var3, ev6Var5, ev6Var4, eu0Var, ea6Var3, z4, cz2Var2, (uu5) obj, iK, iK2, i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void s(final String str, final boolean z, final int i, final et5 et5Var, final et5 et5Var2, final ut5 ut5Var, final ut5 ut5Var2, final wt5 wt5Var, final vt5 vt5Var, final ut5 ut5Var3, final et5 et5Var3, final gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, final gt5 gt5Var4, final et5 et5Var4, final gt5 gt5Var5, final gt5 gt5Var6, final gt5 gt5Var7, final et5 et5Var5, final et5 et5Var6, final et5 et5Var7, final ut5 ut5Var4, final gt5 gt5Var8, final mxb mxbVar, uu5 uu5Var, final int i2) {
        int i3;
        int i4;
        et5 et5Var8;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        mxbVar.getClass();
        uu5Var2.k0(-2109894316);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 384) == 0) {
            i4 = i;
            i3 |= uu5Var2.e(i4) ? 256 : 128;
        } else {
            i4 = i;
        }
        if ((i2 & 3072) == 0) {
            et5Var8 = et5Var;
            i3 |= uu5Var2.i(et5Var8) ? 2048 : 1024;
        } else {
            et5Var8 = et5Var;
        }
        int i5 = i3 | (uu5Var2.i(et5Var2) ? 16384 : 8192) | (uu5Var2.i(ut5Var) ? 131072 : 65536) | (uu5Var2.i(ut5Var2) ? 1048576 : 524288) | (uu5Var2.i(wt5Var) ? 8388608 : 4194304) | (uu5Var2.i(vt5Var) ? 67108864 : 33554432) | (uu5Var2.i(ut5Var3) ? 536870912 : 268435456);
        int i6 = (uu5Var2.i(et5Var3) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | (uu5Var2.i(gt5Var2) ? 256 : 128) | (uu5Var2.i(gt5Var3) ? 2048 : 1024) | (uu5Var2.i(gt5Var4) ? 16384 : 8192) | (uu5Var2.i(et5Var4) ? 131072 : 65536) | (uu5Var2.i(gt5Var5) ? 1048576 : 524288) | (uu5Var2.i(gt5Var6) ? 8388608 : 4194304) | (uu5Var2.i(gt5Var7) ? 67108864 : 33554432) | (uu5Var2.i(et5Var5) ? 536870912 : 268435456);
        int i7 = (uu5Var2.i(et5Var6) ? 4 : 2) | (uu5Var2.i(et5Var7) ? 32 : 16) | (uu5Var2.i(ut5Var4) ? 256 : 128) | (uu5Var2.i(gt5Var8) ? 2048 : 1024) | (uu5Var2.i(mxbVar) ? 16384 : 8192);
        if (uu5Var2.Y(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 306783379) == 306783378 && (i7 & 9363) == 9362) ? false : true)) {
            e4a e4aVarZ = zsk.z(mxbVar.c, str, uu5Var2, (i5 << 3) & 112);
            String str2 = (String) e4aVarZ.getValue();
            jy1 jy1Var = a13.a;
            if (str2 == null) {
                uu5Var2.i0(986430213);
                boolean z3 = (i6 & 3670016) == 1048576;
                Object objT = uu5Var2.T();
                if (z3 || objT == jy1Var) {
                    objT = new u65(gt5Var5, (byte) 16);
                    uu5Var2.t0(objT);
                }
                gt5 gt5Var9 = (gt5) objT;
                z2 = (i6 & 29360128) == 8388608;
                Object objT2 = uu5Var2.T();
                if (z2 || objT2 == jy1Var) {
                    objT2 = new u65(gt5Var6, (byte) 17);
                    uu5Var2.t0(objT2);
                }
                n(z, i4, et5Var8, et5Var2, ut5Var, ut5Var2, wt5Var, vt5Var, ut5Var3, et5Var3, gt5Var, gt5Var2, gt5Var3, gt5Var4, et5Var4, gt5Var9, (gt5) objT2, gt5Var7, et5Var5, et5Var6, et5Var7, gt5Var8, null, uu5Var2, ((i5 >> 3) & 268435454) | ((i6 << 27) & 1879048192), ((i6 >> 3) & 264306686) | ((i7 << 27) & 1879048192), ((i7 >> 3) & 14) | ((i7 >> 6) & 112));
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(987589427);
                wzi wziVarA = zl9.a(uu5Var2);
                fua fuaVar = (fua) d26.R(r1d.a(fua.class), wziVarA, null, new ge2((gc0) uu5Var2.k(zl9.a), e4aVarZ, (byte) 28), wziVarA instanceof q76 ? ((q76) wziVarA).c() : ug3.b, uu5Var2);
                boolean z4 = (i6 & 3670016) == 1048576;
                Object objT3 = uu5Var2.T();
                if (z4 || objT3 == jy1Var) {
                    objT3 = new u65(gt5Var5, (byte) 18);
                    uu5Var2.t0(objT3);
                }
                gt5 gt5Var10 = (gt5) objT3;
                z2 = (i6 & 29360128) == 8388608;
                Object objT4 = uu5Var2.T();
                if (z2 || objT4 == jy1Var) {
                    objT4 = new u65(gt5Var6, (byte) 19);
                    uu5Var2.t0(objT4);
                }
                int i8 = i5 >> 12;
                int i9 = i6 << 12;
                m(et5Var, ut5Var, ut5Var2, wt5Var, vt5Var, ut5Var3, gt5Var2, gt5Var3, gt5Var4, gt5Var10, (gt5) objT4, fuaVar, ut5Var4, gt5Var8, uu5Var2, ((i5 >> 9) & 14) | (i8 & 112) | (i8 & 896) | (i8 & 7168) | (57344 & i8) | (i8 & 458752) | (i9 & 3670016) | (i9 & 29360128) | (i9 & 234881024), i7 & 8064);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: txb
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    n7b.s(str, z, i, et5Var, et5Var2, ut5Var, ut5Var2, wt5Var, vt5Var, ut5Var3, et5Var3, gt5Var, gt5Var2, gt5Var3, gt5Var4, et5Var4, gt5Var5, gt5Var6, gt5Var7, et5Var5, et5Var6, et5Var7, ut5Var4, gt5Var8, mxbVar, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void t(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        cz2 cz2Var2;
        uu5Var.k0(790527681);
        byte b2 = 4;
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                f4b f4bVar = new f4b(null, pp6.H);
                uu5Var.t0(f4bVar);
                objT = f4bVar;
            }
            e4a e4aVar = (e4a) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new my9(e4aVar, (byte) 27);
                uu5Var.t0(objT2);
            }
            et5 et5Var = (et5) objT2;
            rnb rnbVar = oy3.a;
            re1 re1VarK = o7g.K(pyk.v, uu5Var, 6);
            sr9Var2 = sr9Var;
            cz2Var2 = cz2Var;
            ick.d(new ggc[]{d0h.b.a(o7g.p0(et5Var, uu5Var, 2)), d0h.a.a(re1VarK)}, ul8.N(1070596993, new kz0(sr9Var2, e4aVar, cz2Var2, re1VarK, et5Var), uu5Var), uu5Var, 48);
        } else {
            sr9Var2 = sr9Var;
            cz2Var2 = cz2Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gy(sr9Var2, cz2Var2, i, b2);
        }
    }

    public static final void u(sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(155925518);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        byte b2 = 3;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            boolean z = uu5Var.k(d0h.a) != null;
            boolean z2 = uu5Var.k(d0h.b) != null;
            if (z) {
                if (z2) {
                    uu5Var.i0(-1977187922);
                    wa9 wa9VarC = tn1.c(xe8.u, true);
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
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    bjb.v((i2 >> 3) & 14, cz2Var, uu5Var, true, false);
                } else {
                    uu5Var.i0(-1976997706);
                    o7g.y(sr9Var, cz2Var, uu5Var, i2 & 126);
                    uu5Var.r(false);
                }
            } else if (z2) {
                uu5Var.i0(-1976846922);
                oy3.d(sr9Var, cz2Var, uu5Var, i2 & 126);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1976716505);
                t(sr9Var, cz2Var, uu5Var, i2 & 126);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gy(sr9Var, cz2Var, i, b2);
        }
    }

    public static final void v(snc sncVar, qmc qmcVar, sr9 sr9Var, List list, uu5 uu5Var, int i) {
        int i2;
        snc sncVar2;
        sr9 sr9Var2;
        sr9 sr9Var3;
        String str;
        String str2;
        String str3;
        jw6 jw6VarV;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        jw6 jw6VarH;
        String str9;
        String str10;
        String str11;
        jw6 jw6VarC;
        String str12;
        String str13;
        String str14;
        String strValueOf;
        jw6 jw6VarY;
        String str15;
        String str16;
        String str17;
        list = list;
        Object obj = sncVar.D;
        et5 et5Var = qmcVar.U;
        et5 et5Var2 = qmcVar.T;
        et5 et5Var3 = qmcVar.V;
        et5 et5Var4 = qmcVar.x;
        et5 et5Var5 = qmcVar.l;
        uu5Var.k0(-1840763525);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(sncVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(qmcVar) ? 32 : 16;
        }
        int i3 = i2 | 384;
        if ((i & 3072) == 0) {
            i3 |= (i & 4096) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 2048 : 1024;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                sr9Var3 = pr9.q;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            String strD0 = ual.d0(R.string.pin_short, uu5Var);
            String strD1 = ual.d0(R.string.pinned, uu5Var);
            String strD2 = ual.d0(R.string.action_hold, uu5Var);
            String strD3 = ual.d0(R.string.action_resume, uu5Var);
            sr9 sr9Var4 = sr9Var3;
            String strD4 = ual.d0(R.string.action_drop, uu5Var);
            String strD5 = ual.d0(R.string.action_restore, uu5Var);
            String strD6 = ual.d0(R.string.rate, uu5Var);
            String strD7 = ual.d0(R.string.note, uu5Var);
            String strD8 = ual.d0(R.string.noted, uu5Var);
            String strD9 = ual.d0(R.string.lists, uu5Var);
            String strD10 = ual.d0(R.string.collect, uu5Var);
            String strD11 = ual.d0(R.string.collected, uu5Var);
            String strD12 = ual.d0(R.string.favourite, uu5Var);
            String strD13 = ual.d0(R.string.favourited, uu5Var);
            String strD14 = ual.d0(R.string.check_in, uu5Var);
            String strD15 = ual.d0(R.string.action_hide_recommendation, uu5Var);
            String strD16 = ual.d0(R.string.custom_images_action, uu5Var);
            String strD17 = ual.d0(R.string.comments, uu5Var);
            String strD18 = ual.d0(R.string.links, uu5Var);
            l76 l76Var = (l76) uu5Var.k(x13.h);
            boolean z = sncVar.N;
            boolean z2 = sncVar.O;
            boolean z3 = sncVar.e0;
            boolean z4 = sncVar.d0;
            boolean z5 = obj != null;
            boolean zE = sncVar.E();
            int i4 = i3;
            boolean z6 = sncVar.c0;
            boolean z7 = sncVar.k0;
            boolean zJ = sncVar.j();
            et5 et5Var6 = qmcVar.P;
            Object obj2 = qmcVar.o;
            et5 et5Var7 = qmcVar.m;
            et5 et5Var8 = qmcVar.K;
            et5 et5Var9 = qmcVar.J;
            et5 et5Var10 = qmcVar.n;
            et5 et5Var11 = qmcVar.L;
            et5 et5Var12 = qmcVar.s;
            boolean zH = uu5Var.h(z) | uu5Var.h(z5) | uu5Var.g(obj) | uu5Var.h(z4) | uu5Var.h(z3) | uu5Var.h(z2) | uu5Var.h(zE) | uu5Var.h(z6) | uu5Var.h(z7) | uu5Var.h(zJ) | uu5Var.g(et5Var5) | uu5Var.g(et5Var12) | uu5Var.g(et5Var11) | uu5Var.g(et5Var10) | uu5Var.g(et5Var9) | uu5Var.g(et5Var8) | uu5Var.g(et5Var7) | uu5Var.g(obj2);
            et5 et5Var13 = et5Var6;
            boolean zG = zH | uu5Var.g(et5Var13) | uu5Var.g(et5Var4) | uu5Var.g(et5Var3) | uu5Var.g(et5Var2) | uu5Var.g(et5Var) | ((((i4 & 7168) ^ 3072) > 2048 && uu5Var.g(list)) || (i4 & 3072) == 2048) | uu5Var.g(l76Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                pw7 pw7VarW = bn1.w();
                if (et5Var5 != null) {
                    uc ucVar = uc.v;
                    if (z) {
                        jw6VarY = ul8.A();
                        str15 = strD0;
                        str17 = strD1;
                        str16 = str17;
                    } else {
                        jw6VarY = p7b.Y();
                        str15 = strD0;
                        str16 = str15;
                        str17 = strD1;
                    }
                    List listO = bn1.O(str15, str17);
                    vm1 vm1VarP0 = qgl.p0(l76Var, z, et5Var5);
                    sncVar2 = sncVar;
                    pw7VarW.add(new yd(ucVar, jw6VarY, str16, vm1VarP0, null, listO, sncVar2.N, null, false, null, 1936));
                } else {
                    sncVar2 = sncVar;
                    et5Var13 = et5Var13;
                }
                if (et5Var12 != null) {
                    uc ucVar2 = uc.w;
                    jw6 jw6VarT0 = obj != null ? a7e.T0() : h7e.T();
                    boolean z8 = obj != null;
                    Double dH = sncVar2.h();
                    if (dH != null) {
                        double dDoubleValue = dH.doubleValue();
                        strValueOf = dDoubleValue % 1.0d == 0.0d ? String.valueOf((int) dDoubleValue) : String.valueOf(dDoubleValue);
                    } else {
                        strValueOf = null;
                    }
                    pw7VarW.add(new yd(ucVar2, jw6VarT0, strD6, et5Var12, null, null, z8, strValueOf, false, null, 1840));
                }
                if (et5Var10 != null) {
                    pw7VarW.add(new yd(uc.x, vbb.j0(), strD9, et5Var10, null, null, sncVar2.k0, null, false, null, 1968));
                }
                if (et5Var9 != null) {
                    uc ucVar3 = uc.y;
                    if (z4) {
                        jw6VarC = uh7.P();
                        str12 = strD11;
                        str14 = str12;
                        str13 = strD10;
                    } else {
                        jw6VarC = wj7.C();
                        str12 = strD11;
                        str13 = strD10;
                        str14 = str13;
                    }
                    pw7VarW.add(new yd(ucVar3, jw6VarC, str14, qgl.p0(l76Var, z4, et5Var9), null, bn1.O(str13, str12), sncVar2.d0, null, false, null, 1936));
                }
                if (et5Var8 != null) {
                    uc ucVar4 = uc.z;
                    if (z3) {
                        jw6VarH = gq4.S();
                        str9 = strD12;
                        str11 = strD13;
                        str10 = str11;
                    } else {
                        jw6VarH = cs4.H();
                        str9 = strD12;
                        str10 = str9;
                        str11 = strD13;
                    }
                    pw7VarW.add(new yd(ucVar4, jw6VarH, str10, qgl.p0(l76Var, z3, et5Var8), null, bn1.O(str9, str11), sncVar2.e0, null, false, null, 1936));
                }
                if (et5Var4 != null) {
                    pw7VarW.add(new yd(uc.A, aab.e0(), strD14, et5Var4, null, null, sncVar2.c0, null, false, null, 1968));
                }
                if (et5Var11 != null) {
                    uc ucVar5 = uc.B;
                    jw6 jw6VarK = sncVar2.j() ? jn4.K() : hz1.c0();
                    if (sncVar2.j()) {
                        str8 = strD8;
                        str7 = strD7;
                    } else {
                        str7 = strD7;
                        str8 = str7;
                    }
                    pw7VarW.add(new yd(ucVar5, jw6VarK, str8, et5Var11, null, bn1.O(str7, strD8), sncVar2.j(), null, false, null, 1936));
                }
                if (et5Var7 != null) {
                    uc ucVar6 = uc.C;
                    if (z2) {
                        jw6VarV = zsk.I();
                        str4 = strD3;
                        str6 = str4;
                        str5 = strD2;
                    } else {
                        jw6VarV = p7b.V();
                        str4 = strD3;
                        str5 = strD2;
                        str6 = str5;
                    }
                    pw7VarW.add(new yd(ucVar6, jw6VarV, str6, qgl.p0(l76Var, z2, et5Var7), null, bn1.O(str5, str4), sncVar2.O, null, false, null, 1936));
                }
                if (obj2 != null) {
                    uc ucVar7 = uc.D;
                    jw6 jw6VarT = sncVar2.E() ? sqh.t() : nsh.j();
                    if (sncVar2.E()) {
                        str = strD4;
                        str3 = strD5;
                        str2 = str3;
                    } else {
                        str = strD4;
                        str2 = str;
                        str3 = strD5;
                    }
                    pw7VarW.add(new yd(ucVar7, jw6VarT, str2, qgl.p0(l76Var, sncVar2.E(), new zi9(sncVar2, qmcVar, obj2, (byte) 28)), null, bn1.O(str, str3), sncVar2.E(), null, false, null, 1936));
                }
                if (et5Var13 != null) {
                    pw7VarW.add(new yd(uc.E, nsh.j(), strD15, et5Var13, null, null, false, null, false, null, 2032));
                }
                if (et5Var2 != null) {
                    pw7VarW.add(new yd(uc.F, sy1.Q(), strD17, et5Var2, null, null, false, null, false, null, 2032));
                }
                if (et5Var != null) {
                    pw7VarW.add(new yd(uc.G, ck7.A(), strD18, et5Var, null, null, false, null, false, null, 2032));
                }
                if (et5Var3 != null) {
                    pw7VarW.add(new yd(uc.H, cs4.I(), strD16, et5Var3, null, null, false, null, false, null, 2032));
                }
                objT = o7g.q0(bn1.n(pw7VarW), list);
                uu5Var.t0(objT);
            } else {
                sncVar2 = sncVar;
                sr9Var4 = sr9Var4;
                list = list;
            }
            rpe.a((List) objT, sr9Var4, uu5Var, (i4 >> 3) & 112);
            sr9Var2 = sr9Var4;
        } else {
            sncVar2 = sncVar;
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((Object) sncVar2, (Object) qmcVar, sr9Var2, (Object) list, i, (byte) 11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0211  */
    /* JADX WARN: Code duplicated, block: B:104:0x0223 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:105:0x0225  */
    /* JADX WARN: Code duplicated, block: B:107:0x0247  */
    /* JADX WARN: Code duplicated, block: B:110:0x0256  */
    /* JADX WARN: Code duplicated, block: B:112:0x028d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x028f  */
    /* JADX WARN: Code duplicated, block: B:115:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:118:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:120:0x02cf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:121:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:124:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:131:0x0304  */
    /* JADX WARN: Code duplicated, block: B:133:0x0328  */
    /* JADX WARN: Code duplicated, block: B:136:0x033a  */
    /* JADX WARN: Code duplicated, block: B:157:0x0394  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:161:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:164:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:165:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:168:0x03bd  */
    /* JADX WARN: Code duplicated, block: B:169:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:172:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:176:0x0402  */
    /* JADX WARN: Code duplicated, block: B:179:0x0415 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:193:0x046d  */
    /* JADX WARN: Code duplicated, block: B:196:0x0480  */
    /* JADX WARN: Code duplicated, block: B:19:0x0044  */
    /* JADX WARN: Code duplicated, block: B:209:0x04d6  */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:212:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:214:0x0506 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:215:0x0508  */
    /* JADX WARN: Code duplicated, block: B:218:0x051a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0541  */
    /* JADX WARN: Code duplicated, block: B:227:0x0558  */
    /* JADX WARN: Code duplicated, block: B:229:0x056a  */
    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:232:0x0578  */
    /* JADX WARN: Code duplicated, block: B:234:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:27:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x0065  */
    /* JADX WARN: Code duplicated, block: B:31:0x0068  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0080  */
    /* JADX WARN: Code duplicated, block: B:42:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0151 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x0153  */
    /* JADX WARN: Code duplicated, block: B:72:0x0166  */
    /* JADX WARN: Code duplicated, block: B:75:0x016e  */
    /* JADX WARN: Code duplicated, block: B:77:0x017d  */
    /* JADX WARN: Code duplicated, block: B:80:0x018a  */
    /* JADX WARN: Code duplicated, block: B:82:0x019b  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:92:0x01c4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:93:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:96:0x01dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x01de  */
    /* JADX WARN: Code duplicated, block: B:99:0x0201  */
    public static final void w(snc sncVar, final qmc qmcVar, sr9 sr9Var, List list, wt5 wt5Var, wv0 wv0Var, boolean z, uu5 uu5Var, int i, int i2) {
        List list2;
        int i3;
        int i4;
        wt5 wt5Var2;
        int i5;
        int i6;
        int iOrdinal;
        int i7;
        int i8;
        int i9;
        boolean z2;
        int i10;
        int i11;
        final byte b2;
        boolean z3;
        snc sncVar2;
        final qmc qmcVar2;
        List list3;
        sr9 sr9Var2;
        f0d f0dVarW;
        pr9 pr9Var;
        int i12;
        sr9 sr9Var3;
        List list4;
        wt5 wt5Var3;
        boolean z4;
        boolean z5;
        jy1 jy1Var;
        wv0 wv0Var2;
        boolean z6;
        boolean z7;
        jy1 jy1Var2;
        yd9 yd9Var;
        yd9 yd9Var2;
        jy1 jy1Var3;
        boolean zI;
        Object objT;
        et5 et5Var;
        String str;
        String str2;
        jy1 jy1Var4;
        boolean zI2;
        Object objT2;
        wh9 wh9Var;
        Integer num;
        String str3;
        String strT;
        yd9 yd9Var3;
        boolean z8;
        boolean zI3;
        Object objT3;
        et5 et5Var2;
        boolean zI4;
        Object objT4;
        boolean zI5;
        Object objT5;
        e5d e5dVarA;
        boolean zI6;
        Object objT6;
        boolean zI7;
        Object objT7;
        boolean zI8;
        Object objT8;
        boolean z9;
        uu5 uu5Var2 = uu5Var;
        Integer num2 = sncVar.D;
        String str4 = sncVar.a0;
        yd9 yd9Var4 = sncVar.Z;
        uu5Var2.k0(1729954795);
        int i13 = i | (uu5Var2.i(sncVar) ? 4 : 2) | (uu5Var2.i(qmcVar) ? 32 : 16) | 384;
        if ((i2 & 8) == 0) {
            list2 = list;
            int i14 = uu5Var2.g(list2) ? 2048 : 1024;
            i3 = i13 | i14;
            i4 = i2 & 16;
            if (i4 != 0) {
                i6 = i3 | 24576;
                wt5Var2 = wt5Var;
            } else {
                wt5Var2 = wt5Var;
                if (uu5Var2.g(wt5Var2)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i6 = i3 | i5;
            }
            if (wv0Var == null) {
                iOrdinal = -1;
            } else {
                iOrdinal = wv0Var.ordinal();
            }
            if (uu5Var2.e(iOrdinal)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i8 = i6 | i7;
            i9 = i2 & 64;
            if (i9 != 0) {
                i11 = i8 | 1572864;
                z2 = z;
            } else {
                z2 = z;
                if (uu5Var2.h(z2)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i11 = i8 | i10;
            }
            b2 = 0;
            if ((599187 & i11) != 599186) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var2.Y(i11 & 1, z3)) {
                uu5Var2.d0();
                if ((i & 1) != 0 || uu5Var2.D()) {
                    if ((i2 & 8) != 0) {
                        list2 = vc.a;
                        i11 &= -7169;
                    }
                    if (i4 != 0) {
                        wt5Var2 = null;
                    }
                    pr9Var = pr9.q;
                    i12 = i11;
                    if (i9 != 0) {
                        list4 = list2;
                        sr9Var3 = pr9Var;
                        wt5Var3 = wt5Var2;
                        z4 = true;
                    } else {
                        sr9Var3 = pr9Var;
                    }
                    uu5Var2.s();
                    xqe xqeVarJ = i53.J(6, 2, null, uu5Var2);
                    long j = ((pl8) uu5Var2.k(sl8.a)).a.I;
                    k3b k3bVarF = nn2.f(sncVar.m, j);
                    long j2 = ((wl2) k3bVarF.q).a;
                    long j3 = ((wl2) k3bVarF.t).a;
                    boolean z10 = z4;
                    List list5 = list4;
                    wt5 wt5Var4 = wt5Var3;
                    qf2.a(qmcVar.I, sr9Var3, xqeVarJ, j, c6e.S(24.0f), null, null, ul8.N(-1873721294, new soc(j2, sncVar, wv0Var, qmcVar, z4, list4, wt5Var3), uu5Var2), uu5Var2, 12779568, 64);
                    z5 = sncVar.K;
                    jy1Var = a13.a;
                    if (z5) {
                        uu5Var2.i0(1773598282);
                        String str5 = sncVar.I;
                        et5 et5Var3 = qmcVar.F;
                        zI8 = uu5Var2.i(qmcVar);
                        objT8 = uu5Var2.T();
                        if (zI8 || objT8 == jy1Var) {
                            objT8 = new t6((Object) qmcVar, (byte) 28);
                            uu5Var2.t0(objT8);
                        }
                        vt5 vt5Var = (vt5) objT8;
                        if (!sncVar.I() || sncVar.G()) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        c2i.i(str5, et5Var3, vt5Var, null, z9, null, uu5Var2, 0, 40);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1773949047);
                        uu5Var2.r(false);
                    }
                    if (sncVar.L) {
                        uu5Var2.i0(1774009001);
                        et5 et5Var4 = qmcVar.G;
                        wv0Var.getClass();
                        if (!sncVar.G() || sncVar.B()) {
                            e5dVarA = e5d.q;
                        } else {
                            e5dVarA = we6.a(wv0Var, num2 != null, true, !sncVar.C());
                        }
                        e5d e5dVar = e5dVarA;
                        zI6 = uu5Var2.i(qmcVar);
                        objT6 = uu5Var2.T();
                        if (zI6 || objT6 == jy1Var) {
                            final byte b3 = 6;
                            objT6 = new et5() { // from class: toc
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b4 = b3;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar;
                                    switch (b4) {
                                        case 0:
                                            et5 et5Var5 = qmcVar3.q;
                                            if (et5Var5 != null) {
                                                et5Var5.b();
                                            }
                                            break;
                                        case 1:
                                            et5 et5Var6 = qmcVar3.u;
                                            if (et5Var6 != null) {
                                                et5Var6.b();
                                            }
                                            break;
                                        case 2:
                                            et5 et5Var7 = qmcVar3.z;
                                            if (et5Var7 != null) {
                                                et5Var7.b();
                                            }
                                            break;
                                        case 3:
                                            et5 et5Var8 = qmcVar3.A;
                                            if (et5Var8 != null) {
                                                et5Var8.b();
                                            }
                                            break;
                                        case 4:
                                            et5 et5Var9 = qmcVar3.B;
                                            if (et5Var9 != null) {
                                                et5Var9.b();
                                            }
                                            break;
                                        case 5:
                                            et5 et5Var10 = qmcVar3.N;
                                            if (et5Var10 != null) {
                                                et5Var10.b();
                                            }
                                            break;
                                        case 6:
                                            qmcVar3.i.b();
                                            break;
                                        case 7:
                                            qmcVar3.j.b();
                                            break;
                                        default:
                                            qmcVar3.c.b();
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT6);
                        }
                        et5 et5Var5 = (et5) objT6;
                        zI7 = uu5Var2.i(qmcVar);
                        objT7 = uu5Var2.T();
                        if (zI7 || objT7 == jy1Var) {
                            final byte b4 = 7;
                            objT7 = new et5() { // from class: toc
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b5 = b4;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar;
                                    switch (b5) {
                                        case 0:
                                            et5 et5Var6 = qmcVar3.q;
                                            if (et5Var6 != null) {
                                                et5Var6.b();
                                            }
                                            break;
                                        case 1:
                                            et5 et5Var7 = qmcVar3.u;
                                            if (et5Var7 != null) {
                                                et5Var7.b();
                                            }
                                            break;
                                        case 2:
                                            et5 et5Var8 = qmcVar3.z;
                                            if (et5Var8 != null) {
                                                et5Var8.b();
                                            }
                                            break;
                                        case 3:
                                            et5 et5Var9 = qmcVar3.A;
                                            if (et5Var9 != null) {
                                                et5Var9.b();
                                            }
                                            break;
                                        case 4:
                                            et5 et5Var10 = qmcVar3.B;
                                            if (et5Var10 != null) {
                                                et5Var10.b();
                                            }
                                            break;
                                        case 5:
                                            et5 et5Var11 = qmcVar3.N;
                                            if (et5Var11 != null) {
                                                et5Var11.b();
                                            }
                                            break;
                                        case 6:
                                            qmcVar3.i.b();
                                            break;
                                        case 7:
                                            qmcVar3.j.b();
                                            break;
                                        default:
                                            qmcVar3.c.b();
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT7);
                        }
                        f5d.b(et5Var4, et5Var5, wv0Var, null, null, null, false, e5dVar, (et5) objT7, uu5Var2, (i12 >> 9) & 896, 120);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1774366679);
                        uu5Var2.r(false);
                    }
                    if (sncVar.M) {
                        uu5Var2.i0(1774423781);
                        et5 et5Var6 = qmcVar.H;
                        zI5 = uu5Var2.i(qmcVar);
                        objT5 = uu5Var2.T();
                        if (zI5 || objT5 == jy1Var) {
                            final byte b5 = 8;
                            objT5 = new et5() { // from class: toc
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b6 = b5;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar;
                                    switch (b6) {
                                        case 0:
                                            et5 et5Var7 = qmcVar3.q;
                                            if (et5Var7 != null) {
                                                et5Var7.b();
                                            }
                                            break;
                                        case 1:
                                            et5 et5Var8 = qmcVar3.u;
                                            if (et5Var8 != null) {
                                                et5Var8.b();
                                            }
                                            break;
                                        case 2:
                                            et5 et5Var9 = qmcVar3.z;
                                            if (et5Var9 != null) {
                                                et5Var9.b();
                                            }
                                            break;
                                        case 3:
                                            et5 et5Var10 = qmcVar3.A;
                                            if (et5Var10 != null) {
                                                et5Var10.b();
                                            }
                                            break;
                                        case 4:
                                            et5 et5Var11 = qmcVar3.B;
                                            if (et5Var11 != null) {
                                                et5Var11.b();
                                            }
                                            break;
                                        case 5:
                                            et5 et5Var12 = qmcVar3.N;
                                            if (et5Var12 != null) {
                                                et5Var12.b();
                                            }
                                            break;
                                        case 6:
                                            qmcVar3.i.b();
                                            break;
                                        case 7:
                                            qmcVar3.j.b();
                                            break;
                                        default:
                                            qmcVar3.c.b();
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT5);
                        }
                        wv0Var2 = wv0Var;
                        f5d.b(et5Var6, (et5) objT5, wv0Var2, null, null, null, false, null, null, uu5Var2, (i12 >> 9) & 896, 504);
                        uu5Var2.r(false);
                    } else {
                        wv0Var2 = wv0Var;
                        uu5Var2.i0(1774631543);
                        uu5Var2.r(false);
                    }
                    if (sncVar.S) {
                        uu5Var2.i0(1774695000);
                        String strE0 = ual.e0(R.string.unhide_from_backend_title, new Object[]{e77.n(wv0Var2, uu5Var2)}, uu5Var2);
                        String strE1 = ual.e0(R.string.unhide_from_backend_question, new Object[]{e77.n(wv0Var2, uu5Var2)}, uu5Var2);
                        String strD0 = ual.d0(R.string.action_restore, uu5Var2);
                        et5 et5Var7 = qmcVar.r;
                        zI4 = uu5Var2.i(qmcVar);
                        objT4 = uu5Var2.T();
                        if (zI4 || objT4 == jy1Var) {
                            objT4 = new et5() { // from class: toc
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b6 = b2;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar;
                                    switch (b6) {
                                        case 0:
                                            et5 et5Var8 = qmcVar3.q;
                                            if (et5Var8 != null) {
                                                et5Var8.b();
                                            }
                                            break;
                                        case 1:
                                            et5 et5Var9 = qmcVar3.u;
                                            if (et5Var9 != null) {
                                                et5Var9.b();
                                            }
                                            break;
                                        case 2:
                                            et5 et5Var10 = qmcVar3.z;
                                            if (et5Var10 != null) {
                                                et5Var10.b();
                                            }
                                            break;
                                        case 3:
                                            et5 et5Var11 = qmcVar3.A;
                                            if (et5Var11 != null) {
                                                et5Var11.b();
                                            }
                                            break;
                                        case 4:
                                            et5 et5Var12 = qmcVar3.B;
                                            if (et5Var12 != null) {
                                                et5Var12.b();
                                            }
                                            break;
                                        case 5:
                                            et5 et5Var13 = qmcVar3.N;
                                            if (et5Var13 != null) {
                                                et5Var13.b();
                                            }
                                            break;
                                        case 6:
                                            qmcVar3.i.b();
                                            break;
                                        case 7:
                                            qmcVar3.j.b();
                                            break;
                                        default:
                                            qmcVar3.c.b();
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT4);
                        }
                        f5d.b(et5Var7, (et5) objT4, wv0Var2, strE0, strE1, strD0, false, null, null, uu5Var2, (i12 >> 9) & 896, 448);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1775161271);
                        uu5Var2.r(false);
                    }
                    if (sncVar.T) {
                        uu5Var2.i0(1775208112);
                        String str6 = sncVar.c;
                        Double dH = sncVar.h();
                        et5 et5Var8 = qmcVar.v;
                        zI3 = uu5Var2.i(qmcVar);
                        objT3 = uu5Var2.T();
                        if (zI3 || objT3 == jy1Var) {
                            objT3 = new gt5() { // from class: uoc
                                @Override // defpackage.gt5
                                public final Object j(Object obj) {
                                    byte b6 = b2;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar;
                                    switch (b6) {
                                        case 0:
                                            Double d2 = (Double) obj;
                                            d2.getClass();
                                            gt5 gt5Var = qmcVar3.t;
                                            if (gt5Var != null) {
                                                gt5Var.j(d2);
                                            }
                                            break;
                                        case 1:
                                            String str7 = (String) obj;
                                            str7.getClass();
                                            gt5 gt5Var2 = qmcVar3.y;
                                            if (gt5Var2 != null) {
                                                gt5Var2.j(str7);
                                            }
                                            break;
                                        default:
                                            String str8 = (String) obj;
                                            str8.getClass();
                                            gt5 gt5Var3 = qmcVar3.M;
                                            if (gt5Var3 != null) {
                                                gt5Var3.j(str8);
                                            }
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT3);
                        }
                        gt5 gt5Var = (gt5) objT3;
                        if (num2 != null || qmcVar.u == null) {
                            uu5Var2.i0(1775625651);
                            uu5Var2.r(false);
                            et5Var2 = null;
                        } else {
                            uu5Var2.i0(1775551313);
                            boolean zI9 = uu5Var2.i(qmcVar);
                            Object objT9 = uu5Var2.T();
                            if (zI9 || objT9 == jy1Var) {
                                final byte b6 = 1;
                                objT9 = new et5() { // from class: toc
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b7 = b6;
                                        woi woiVar = woi.a;
                                        qmc qmcVar3 = qmcVar;
                                        switch (b7) {
                                            case 0:
                                                et5 et5Var9 = qmcVar3.q;
                                                if (et5Var9 != null) {
                                                    et5Var9.b();
                                                }
                                                break;
                                            case 1:
                                                et5 et5Var10 = qmcVar3.u;
                                                if (et5Var10 != null) {
                                                    et5Var10.b();
                                                }
                                                break;
                                            case 2:
                                                et5 et5Var11 = qmcVar3.z;
                                                if (et5Var11 != null) {
                                                    et5Var11.b();
                                                }
                                                break;
                                            case 3:
                                                et5 et5Var12 = qmcVar3.A;
                                                if (et5Var12 != null) {
                                                    et5Var12.b();
                                                }
                                                break;
                                            case 4:
                                                et5 et5Var13 = qmcVar3.B;
                                                if (et5Var13 != null) {
                                                    et5Var13.b();
                                                }
                                                break;
                                            case 5:
                                                et5 et5Var14 = qmcVar3.N;
                                                if (et5Var14 != null) {
                                                    et5Var14.b();
                                                }
                                                break;
                                            case 6:
                                                qmcVar3.i.b();
                                                break;
                                            case 7:
                                                qmcVar3.j.b();
                                                break;
                                            default:
                                                qmcVar3.c.b();
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var2.t0(objT9);
                            }
                            uu5Var2.r(false);
                            et5Var2 = (et5) objT9;
                        }
                        z6 = false;
                        ktc.c(str6, null, dH, et5Var8, gt5Var, et5Var2, 0L, 0L, uu5Var, 0, 194);
                        uu5Var2 = uu5Var;
                        uu5Var2.r(false);
                    } else {
                        z6 = false;
                        uu5Var2.i0(1775676119);
                        uu5Var2.r(false);
                    }
                    if (sncVar.U || !(sncVar.F() || sncVar.C())) {
                        z7 = z6;
                        jy1Var2 = jy1Var;
                        yd9Var = yd9Var4;
                        uu5Var2.i0(1776547095);
                        uu5Var2.r(z7);
                    } else {
                        uu5Var2.i0(1775769646);
                        String str7 = sncVar.c;
                        String str8 = sncVar.k;
                        Integer num3 = sncVar.e;
                        String strValueOf = num3 != null ? String.valueOf(num3.intValue()) : null;
                        String str9 = strValueOf == null ? "" : strValueOf;
                        Integer num4 = sncVar.g;
                        String str10 = sncVar.Y;
                        boolean zI10 = uu5Var2.i(qmcVar);
                        Object objT10 = uu5Var2.T();
                        if (zI10) {
                            jy1Var4 = jy1Var;
                        } else {
                            jy1Var4 = jy1Var;
                            if (objT10 == jy1Var4) {
                            }
                            gt5 gt5Var2 = (gt5) objT10;
                            boolean z11 = sncVar.X;
                            zI2 = uu5Var2.i(qmcVar);
                            objT2 = uu5Var2.T();
                            if (zI2 || objT2 == jy1Var4) {
                                final byte b7 = 2;
                                objT2 = new et5() { // from class: toc
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b8 = b7;
                                        woi woiVar = woi.a;
                                        qmc qmcVar3 = qmcVar;
                                        switch (b8) {
                                            case 0:
                                                et5 et5Var9 = qmcVar3.q;
                                                if (et5Var9 != null) {
                                                    et5Var9.b();
                                                }
                                                break;
                                            case 1:
                                                et5 et5Var10 = qmcVar3.u;
                                                if (et5Var10 != null) {
                                                    et5Var10.b();
                                                }
                                                break;
                                            case 2:
                                                et5 et5Var11 = qmcVar3.z;
                                                if (et5Var11 != null) {
                                                    et5Var11.b();
                                                }
                                                break;
                                            case 3:
                                                et5 et5Var12 = qmcVar3.A;
                                                if (et5Var12 != null) {
                                                    et5Var12.b();
                                                }
                                                break;
                                            case 4:
                                                et5 et5Var13 = qmcVar3.B;
                                                if (et5Var13 != null) {
                                                    et5Var13.b();
                                                }
                                                break;
                                            case 5:
                                                et5 et5Var14 = qmcVar3.N;
                                                if (et5Var14 != null) {
                                                    et5Var14.b();
                                                }
                                                break;
                                            case 6:
                                                qmcVar3.i.b();
                                                break;
                                            case 7:
                                                qmcVar3.j.b();
                                                break;
                                            default:
                                                qmcVar3.c.b();
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var2.t0(objT2);
                            }
                            et5 et5Var9 = (et5) objT2;
                            et5 et5Var10 = qmcVar.C;
                            if (sncVar.C()) {
                                wh9Var = wh9.u;
                            } else {
                                wh9Var = sncVar.b;
                            }
                            if (sncVar.C()) {
                                num = sncVar.x;
                            } else {
                                num = sncVar.q;
                            }
                            if (sncVar.C()) {
                                str3 = sncVar.w;
                            } else {
                                str3 = sncVar.a;
                            }
                            if (yd9Var4 == 0) {
                                uu5Var2.i0(1776513924);
                                z8 = false;
                                uu5Var2.r(false);
                                yd9Var3 = yd9Var4;
                                strT = null;
                            } else {
                                uu5Var2.i0(334401565);
                                strT = ck7.T(yd9Var4, uu5Var2);
                                yd9Var3 = yd9Var4;
                                z8 = false;
                                uu5Var2.r(false);
                            }
                            String str11 = str3;
                            uu5 uu5Var3 = uu5Var2;
                            z7 = z8;
                            jy1Var2 = jy1Var4;
                            yd9Var = yd9Var3;
                            jz1.b(str7, str8, str9, num4, str10, gt5Var2, z11, et5Var9, et5Var10, wh9Var, num, str11, strT, uu5Var3, 0);
                            uu5Var2 = uu5Var3;
                            uu5Var2.r(z7);
                        }
                        final byte b8 = 1;
                        objT10 = new gt5() { // from class: uoc
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                byte b9 = b8;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b9) {
                                    case 0:
                                        Double d2 = (Double) obj;
                                        d2.getClass();
                                        gt5 gt5Var3 = qmcVar3.t;
                                        if (gt5Var3 != null) {
                                            gt5Var3.j(d2);
                                        }
                                        break;
                                    case 1:
                                        String str12 = (String) obj;
                                        str12.getClass();
                                        gt5 gt5Var4 = qmcVar3.y;
                                        if (gt5Var4 != null) {
                                            gt5Var4.j(str12);
                                        }
                                        break;
                                    default:
                                        String str13 = (String) obj;
                                        str13.getClass();
                                        gt5 gt5Var5 = qmcVar3.M;
                                        if (gt5Var5 != null) {
                                            gt5Var5.j(str13);
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT10);
                        gt5 gt5Var3 = (gt5) objT10;
                        boolean z12 = sncVar.X;
                        zI2 = uu5Var2.i(qmcVar);
                        objT2 = uu5Var2.T();
                        if (zI2) {
                            final byte b9 = 2;
                            objT2 = new et5() { // from class: toc
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b10 = b9;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar;
                                    switch (b10) {
                                        case 0:
                                            et5 et5Var11 = qmcVar3.q;
                                            if (et5Var11 != null) {
                                                et5Var11.b();
                                            }
                                            break;
                                        case 1:
                                            et5 et5Var12 = qmcVar3.u;
                                            if (et5Var12 != null) {
                                                et5Var12.b();
                                            }
                                            break;
                                        case 2:
                                            et5 et5Var13 = qmcVar3.z;
                                            if (et5Var13 != null) {
                                                et5Var13.b();
                                            }
                                            break;
                                        case 3:
                                            et5 et5Var14 = qmcVar3.A;
                                            if (et5Var14 != null) {
                                                et5Var14.b();
                                            }
                                            break;
                                        case 4:
                                            et5 et5Var15 = qmcVar3.B;
                                            if (et5Var15 != null) {
                                                et5Var15.b();
                                            }
                                            break;
                                        case 5:
                                            et5 et5Var16 = qmcVar3.N;
                                            if (et5Var16 != null) {
                                                et5Var16.b();
                                            }
                                            break;
                                        case 6:
                                            qmcVar3.i.b();
                                            break;
                                        case 7:
                                            qmcVar3.j.b();
                                            break;
                                        default:
                                            qmcVar3.c.b();
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT2);
                        } else {
                            final byte b10 = 2;
                            objT2 = new et5() { // from class: toc
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b11 = b10;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar;
                                    switch (b11) {
                                        case 0:
                                            et5 et5Var11 = qmcVar3.q;
                                            if (et5Var11 != null) {
                                                et5Var11.b();
                                            }
                                            break;
                                        case 1:
                                            et5 et5Var12 = qmcVar3.u;
                                            if (et5Var12 != null) {
                                                et5Var12.b();
                                            }
                                            break;
                                        case 2:
                                            et5 et5Var13 = qmcVar3.z;
                                            if (et5Var13 != null) {
                                                et5Var13.b();
                                            }
                                            break;
                                        case 3:
                                            et5 et5Var14 = qmcVar3.A;
                                            if (et5Var14 != null) {
                                                et5Var14.b();
                                            }
                                            break;
                                        case 4:
                                            et5 et5Var15 = qmcVar3.B;
                                            if (et5Var15 != null) {
                                                et5Var15.b();
                                            }
                                            break;
                                        case 5:
                                            et5 et5Var16 = qmcVar3.N;
                                            if (et5Var16 != null) {
                                                et5Var16.b();
                                            }
                                            break;
                                        case 6:
                                            qmcVar3.i.b();
                                            break;
                                        case 7:
                                            qmcVar3.j.b();
                                            break;
                                        default:
                                            qmcVar3.c.b();
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT2);
                        }
                        et5 et5Var11 = (et5) objT2;
                        et5 et5Var12 = qmcVar.C;
                        if (sncVar.C()) {
                            wh9Var = wh9.u;
                        } else {
                            wh9Var = sncVar.b;
                        }
                        if (sncVar.C()) {
                            num = sncVar.x;
                        } else {
                            num = sncVar.q;
                        }
                        if (sncVar.C()) {
                            str3 = sncVar.w;
                        } else {
                            str3 = sncVar.a;
                        }
                        if (yd9Var4 == 0) {
                            uu5Var2.i0(1776513924);
                            z8 = false;
                            uu5Var2.r(false);
                            yd9Var3 = yd9Var4;
                            strT = null;
                        } else {
                            uu5Var2.i0(334401565);
                            strT = ck7.T(yd9Var4, uu5Var2);
                            yd9Var3 = yd9Var4;
                            z8 = false;
                            uu5Var2.r(false);
                        }
                        String str12 = str3;
                        uu5 uu5Var4 = uu5Var2;
                        z7 = z8;
                        jy1Var2 = jy1Var4;
                        yd9Var = yd9Var3;
                        jz1.b(str7, str8, str9, num4, str10, gt5Var3, z12, et5Var11, et5Var12, wh9Var, num, str12, strT, uu5Var4, 0);
                        uu5Var2 = uu5Var4;
                        uu5Var2.r(z7);
                    }
                    sncVar2 = sncVar;
                    if (sncVar2.V || str4 == null) {
                        qmcVar2 = qmcVar;
                        yd9Var2 = yd9Var;
                        jy1Var3 = jy1Var2;
                        uu5Var2.i0(1777043095);
                        uu5Var2.r(z7);
                    } else {
                        uu5Var2.i0(1776637553);
                        String str13 = sncVar2.b0;
                        String str14 = str13 == null ? "" : str13;
                        boolean z13 = sncVar2.X;
                        qmcVar2 = qmcVar;
                        boolean zI11 = uu5Var2.i(qmcVar2);
                        Object objT11 = uu5Var2.T();
                        jy1Var3 = jy1Var2;
                        if (zI11 || objT11 == jy1Var3) {
                            final byte b11 = 3;
                            objT11 = new et5() { // from class: toc
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b12 = b11;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar2;
                                    switch (b12) {
                                        case 0:
                                            et5 et5Var13 = qmcVar3.q;
                                            if (et5Var13 != null) {
                                                et5Var13.b();
                                            }
                                            break;
                                        case 1:
                                            et5 et5Var14 = qmcVar3.u;
                                            if (et5Var14 != null) {
                                                et5Var14.b();
                                            }
                                            break;
                                        case 2:
                                            et5 et5Var15 = qmcVar3.z;
                                            if (et5Var15 != null) {
                                                et5Var15.b();
                                            }
                                            break;
                                        case 3:
                                            et5 et5Var16 = qmcVar3.A;
                                            if (et5Var16 != null) {
                                                et5Var16.b();
                                            }
                                            break;
                                        case 4:
                                            et5 et5Var17 = qmcVar3.B;
                                            if (et5Var17 != null) {
                                                et5Var17.b();
                                            }
                                            break;
                                        case 5:
                                            et5 et5Var18 = qmcVar3.N;
                                            if (et5Var18 != null) {
                                                et5Var18.b();
                                            }
                                            break;
                                        case 6:
                                            qmcVar3.i.b();
                                            break;
                                        case 7:
                                            qmcVar3.j.b();
                                            break;
                                        default:
                                            qmcVar3.c.b();
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT11);
                        }
                        et5 et5Var13 = (et5) objT11;
                        et5 et5Var14 = qmcVar2.D;
                        yd9Var2 = yd9Var;
                        if (yd9Var2 == null) {
                            uu5Var2.i0(1777009924);
                            uu5Var2.r(z7);
                            str2 = null;
                        } else {
                            uu5Var2.i0(334417565);
                            String strT2 = ck7.T(yd9Var2, uu5Var2);
                            uu5Var2.r(z7);
                            str2 = strT2;
                        }
                        ry1.c(str4, str14, z13, et5Var13, et5Var14, str2, uu5Var2, 0);
                        uu5Var2.r(z7);
                    }
                    if (sncVar2.W || !(sncVar2.F() || sncVar2.C())) {
                        uu5Var2.i0(1777476599);
                        uu5Var2.r(z7);
                    } else {
                        uu5Var2.i0(1777163313);
                        String str15 = sncVar2.c;
                        boolean zI12 = uu5Var2.i(qmcVar2);
                        Object objT12 = uu5Var2.T();
                        if (zI12 || objT12 == jy1Var3) {
                            final byte b12 = 4;
                            objT12 = new et5() { // from class: toc
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b13 = b12;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar2;
                                    switch (b13) {
                                        case 0:
                                            et5 et5Var15 = qmcVar3.q;
                                            if (et5Var15 != null) {
                                                et5Var15.b();
                                            }
                                            break;
                                        case 1:
                                            et5 et5Var16 = qmcVar3.u;
                                            if (et5Var16 != null) {
                                                et5Var16.b();
                                            }
                                            break;
                                        case 2:
                                            et5 et5Var17 = qmcVar3.z;
                                            if (et5Var17 != null) {
                                                et5Var17.b();
                                            }
                                            break;
                                        case 3:
                                            et5 et5Var18 = qmcVar3.A;
                                            if (et5Var18 != null) {
                                                et5Var18.b();
                                            }
                                            break;
                                        case 4:
                                            et5 et5Var19 = qmcVar3.B;
                                            if (et5Var19 != null) {
                                                et5Var19.b();
                                            }
                                            break;
                                        case 5:
                                            et5 et5Var110 = qmcVar3.N;
                                            if (et5Var110 != null) {
                                                et5Var110.b();
                                            }
                                            break;
                                        case 6:
                                            qmcVar3.i.b();
                                            break;
                                        case 7:
                                            qmcVar3.j.b();
                                            break;
                                        default:
                                            qmcVar3.c.b();
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT12);
                        }
                        et5 et5Var15 = (et5) objT12;
                        et5 et5Var16 = qmcVar2.E;
                        if (yd9Var2 == null) {
                            uu5Var2.i0(1777400772);
                            uu5Var2.r(z7);
                            str = null;
                        } else {
                            uu5Var2.i0(334430173);
                            String strT3 = ck7.T(yd9Var2, uu5Var2);
                            uu5Var2.r(z7);
                            str = strT3;
                        }
                        k2g.l(str15, et5Var15, et5Var16, str, sncVar2.X, uu5Var2, 0, 0);
                        uu5Var2.r(z7);
                    }
                    if (sncVar2.j0) {
                        uu5Var2.i0(1777524060);
                        String strD1 = ual.d0(R.string.my_note, uu5Var2);
                        String str16 = sncVar2.c;
                        String str17 = sncVar2.f0;
                        List list6 = kfa.r;
                        int iG0 = v7h.g0(wv0Var);
                        et5 et5Var17 = qmcVar2.O;
                        zI = uu5Var2.i(qmcVar2);
                        objT = uu5Var2.T();
                        if (zI || objT == jy1Var3) {
                            final byte b13 = 2;
                            objT = new gt5() { // from class: uoc
                                @Override // defpackage.gt5
                                public final Object j(Object obj) {
                                    byte b14 = b13;
                                    woi woiVar = woi.a;
                                    qmc qmcVar3 = qmcVar2;
                                    switch (b14) {
                                        case 0:
                                            Double d2 = (Double) obj;
                                            d2.getClass();
                                            gt5 gt5Var4 = qmcVar3.t;
                                            if (gt5Var4 != null) {
                                                gt5Var4.j(d2);
                                            }
                                            break;
                                        case 1:
                                            String str18 = (String) obj;
                                            str18.getClass();
                                            gt5 gt5Var5 = qmcVar3.y;
                                            if (gt5Var5 != null) {
                                                gt5Var5.j(str18);
                                            }
                                            break;
                                        default:
                                            String str19 = (String) obj;
                                            str19.getClass();
                                            gt5 gt5Var6 = qmcVar3.M;
                                            if (gt5Var6 != null) {
                                                gt5Var6.j(str19);
                                            }
                                            break;
                                    }
                                    return woiVar;
                                }
                            };
                            uu5Var2.t0(objT);
                        }
                        gt5 gt5Var4 = (gt5) objT;
                        if (sncVar2.j() || qmcVar2.N == null) {
                            uu5Var2.i0(1778022323);
                            uu5Var2.r(z7);
                            et5Var = null;
                        } else {
                            uu5Var2.i0(1777949907);
                            boolean zI13 = uu5Var2.i(qmcVar2);
                            Object objT13 = uu5Var2.T();
                            if (zI13 || objT13 == jy1Var3) {
                                final byte b14 = 5;
                                objT13 = new et5() { // from class: toc
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b15 = b14;
                                        woi woiVar = woi.a;
                                        qmc qmcVar3 = qmcVar2;
                                        switch (b15) {
                                            case 0:
                                                et5 et5Var18 = qmcVar3.q;
                                                if (et5Var18 != null) {
                                                    et5Var18.b();
                                                }
                                                break;
                                            case 1:
                                                et5 et5Var19 = qmcVar3.u;
                                                if (et5Var19 != null) {
                                                    et5Var19.b();
                                                }
                                                break;
                                            case 2:
                                                et5 et5Var110 = qmcVar3.z;
                                                if (et5Var110 != null) {
                                                    et5Var110.b();
                                                }
                                                break;
                                            case 3:
                                                et5 et5Var111 = qmcVar3.A;
                                                if (et5Var111 != null) {
                                                    et5Var111.b();
                                                }
                                                break;
                                            case 4:
                                                et5 et5Var112 = qmcVar3.B;
                                                if (et5Var112 != null) {
                                                    et5Var112.b();
                                                }
                                                break;
                                            case 5:
                                                et5 et5Var113 = qmcVar3.N;
                                                if (et5Var113 != null) {
                                                    et5Var113.b();
                                                }
                                                break;
                                            case 6:
                                                qmcVar3.i.b();
                                                break;
                                            case 7:
                                                qmcVar3.j.b();
                                                break;
                                            default:
                                                qmcVar3.c.b();
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var2.t0(objT13);
                            }
                            uu5Var2.r(z7);
                            et5Var = (et5) objT13;
                        }
                        yg7.k(strD1, str16, str17, false, false, iG0, et5Var17, gt5Var4, et5Var, uu5Var2, 0, 24);
                        uu5Var2.r(z7);
                    } else {
                        uu5Var2.i0(1778072791);
                        uu5Var2.r(z7);
                    }
                    sr9Var2 = sr9Var3;
                    list3 = list5;
                    wt5Var2 = wt5Var4;
                    z2 = z10;
                } else {
                    uu5Var2.b0();
                    if ((i2 & 8) != 0) {
                        i11 &= -7169;
                    }
                    sr9Var3 = sr9Var;
                    i12 = i11;
                }
                wt5Var3 = wt5Var2;
                z4 = z2;
                list4 = list2;
                uu5Var2.s();
                xqe xqeVarJ2 = i53.J(6, 2, null, uu5Var2);
                long j4 = ((pl8) uu5Var2.k(sl8.a)).a.I;
                k3b k3bVarF2 = nn2.f(sncVar.m, j4);
                long j5 = ((wl2) k3bVarF2.q).a;
                long j6 = ((wl2) k3bVarF2.t).a;
                boolean z14 = z4;
                List list7 = list4;
                wt5 wt5Var5 = wt5Var3;
                qf2.a(qmcVar.I, sr9Var3, xqeVarJ2, j4, c6e.S(24.0f), null, null, ul8.N(-1873721294, new soc(j5, sncVar, wv0Var, qmcVar, z4, list4, wt5Var3), uu5Var2), uu5Var2, 12779568, 64);
                z5 = sncVar.K;
                jy1Var = a13.a;
                if (z5) {
                    uu5Var2.i0(1773598282);
                    String str18 = sncVar.I;
                    et5 et5Var18 = qmcVar.F;
                    zI8 = uu5Var2.i(qmcVar);
                    objT8 = uu5Var2.T();
                    if (zI8) {
                        objT8 = new t6((Object) qmcVar, (byte) 28);
                        uu5Var2.t0(objT8);
                    } else {
                        objT8 = new t6((Object) qmcVar, (byte) 28);
                        uu5Var2.t0(objT8);
                    }
                    vt5 vt5Var2 = (vt5) objT8;
                    if (sncVar.I()) {
                        z9 = true;
                    } else {
                        z9 = true;
                    }
                    c2i.i(str18, et5Var18, vt5Var2, null, z9, null, uu5Var2, 0, 40);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1773949047);
                    uu5Var2.r(false);
                }
                if (sncVar.L) {
                    uu5Var2.i0(1774009001);
                    et5 et5Var19 = qmcVar.G;
                    wv0Var.getClass();
                    if (sncVar.G()) {
                        e5dVarA = e5d.q;
                    } else {
                        e5dVarA = e5d.q;
                    }
                    e5d e5dVar2 = e5dVarA;
                    zI6 = uu5Var2.i(qmcVar);
                    objT6 = uu5Var2.T();
                    if (zI6) {
                        final byte b15 = 6;
                        objT6 = new et5() { // from class: toc
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b16 = b15;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b16) {
                                    case 0:
                                        et5 et5Var110 = qmcVar3.q;
                                        if (et5Var110 != null) {
                                            et5Var110.b();
                                        }
                                        break;
                                    case 1:
                                        et5 et5Var111 = qmcVar3.u;
                                        if (et5Var111 != null) {
                                            et5Var111.b();
                                        }
                                        break;
                                    case 2:
                                        et5 et5Var112 = qmcVar3.z;
                                        if (et5Var112 != null) {
                                            et5Var112.b();
                                        }
                                        break;
                                    case 3:
                                        et5 et5Var113 = qmcVar3.A;
                                        if (et5Var113 != null) {
                                            et5Var113.b();
                                        }
                                        break;
                                    case 4:
                                        et5 et5Var114 = qmcVar3.B;
                                        if (et5Var114 != null) {
                                            et5Var114.b();
                                        }
                                        break;
                                    case 5:
                                        et5 et5Var115 = qmcVar3.N;
                                        if (et5Var115 != null) {
                                            et5Var115.b();
                                        }
                                        break;
                                    case 6:
                                        qmcVar3.i.b();
                                        break;
                                    case 7:
                                        qmcVar3.j.b();
                                        break;
                                    default:
                                        qmcVar3.c.b();
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT6);
                    } else {
                        final byte b16 = 6;
                        objT6 = new et5() { // from class: toc
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b17 = b16;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b17) {
                                    case 0:
                                        et5 et5Var110 = qmcVar3.q;
                                        if (et5Var110 != null) {
                                            et5Var110.b();
                                        }
                                        break;
                                    case 1:
                                        et5 et5Var111 = qmcVar3.u;
                                        if (et5Var111 != null) {
                                            et5Var111.b();
                                        }
                                        break;
                                    case 2:
                                        et5 et5Var112 = qmcVar3.z;
                                        if (et5Var112 != null) {
                                            et5Var112.b();
                                        }
                                        break;
                                    case 3:
                                        et5 et5Var113 = qmcVar3.A;
                                        if (et5Var113 != null) {
                                            et5Var113.b();
                                        }
                                        break;
                                    case 4:
                                        et5 et5Var114 = qmcVar3.B;
                                        if (et5Var114 != null) {
                                            et5Var114.b();
                                        }
                                        break;
                                    case 5:
                                        et5 et5Var115 = qmcVar3.N;
                                        if (et5Var115 != null) {
                                            et5Var115.b();
                                        }
                                        break;
                                    case 6:
                                        qmcVar3.i.b();
                                        break;
                                    case 7:
                                        qmcVar3.j.b();
                                        break;
                                    default:
                                        qmcVar3.c.b();
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT6);
                    }
                    et5 et5Var20 = (et5) objT6;
                    zI7 = uu5Var2.i(qmcVar);
                    objT7 = uu5Var2.T();
                    if (zI7) {
                        final byte b17 = 7;
                        objT7 = new et5() { // from class: toc
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b18 = b17;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b18) {
                                    case 0:
                                        et5 et5Var110 = qmcVar3.q;
                                        if (et5Var110 != null) {
                                            et5Var110.b();
                                        }
                                        break;
                                    case 1:
                                        et5 et5Var111 = qmcVar3.u;
                                        if (et5Var111 != null) {
                                            et5Var111.b();
                                        }
                                        break;
                                    case 2:
                                        et5 et5Var112 = qmcVar3.z;
                                        if (et5Var112 != null) {
                                            et5Var112.b();
                                        }
                                        break;
                                    case 3:
                                        et5 et5Var113 = qmcVar3.A;
                                        if (et5Var113 != null) {
                                            et5Var113.b();
                                        }
                                        break;
                                    case 4:
                                        et5 et5Var114 = qmcVar3.B;
                                        if (et5Var114 != null) {
                                            et5Var114.b();
                                        }
                                        break;
                                    case 5:
                                        et5 et5Var115 = qmcVar3.N;
                                        if (et5Var115 != null) {
                                            et5Var115.b();
                                        }
                                        break;
                                    case 6:
                                        qmcVar3.i.b();
                                        break;
                                    case 7:
                                        qmcVar3.j.b();
                                        break;
                                    default:
                                        qmcVar3.c.b();
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT7);
                    } else {
                        final byte b18 = 7;
                        objT7 = new et5() { // from class: toc
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b19 = b18;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b19) {
                                    case 0:
                                        et5 et5Var110 = qmcVar3.q;
                                        if (et5Var110 != null) {
                                            et5Var110.b();
                                        }
                                        break;
                                    case 1:
                                        et5 et5Var111 = qmcVar3.u;
                                        if (et5Var111 != null) {
                                            et5Var111.b();
                                        }
                                        break;
                                    case 2:
                                        et5 et5Var112 = qmcVar3.z;
                                        if (et5Var112 != null) {
                                            et5Var112.b();
                                        }
                                        break;
                                    case 3:
                                        et5 et5Var113 = qmcVar3.A;
                                        if (et5Var113 != null) {
                                            et5Var113.b();
                                        }
                                        break;
                                    case 4:
                                        et5 et5Var114 = qmcVar3.B;
                                        if (et5Var114 != null) {
                                            et5Var114.b();
                                        }
                                        break;
                                    case 5:
                                        et5 et5Var115 = qmcVar3.N;
                                        if (et5Var115 != null) {
                                            et5Var115.b();
                                        }
                                        break;
                                    case 6:
                                        qmcVar3.i.b();
                                        break;
                                    case 7:
                                        qmcVar3.j.b();
                                        break;
                                    default:
                                        qmcVar3.c.b();
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT7);
                    }
                    f5d.b(et5Var19, et5Var20, wv0Var, null, null, null, false, e5dVar2, (et5) objT7, uu5Var2, (i12 >> 9) & 896, 120);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1774366679);
                    uu5Var2.r(false);
                }
                if (sncVar.M) {
                    uu5Var2.i0(1774423781);
                    et5 et5Var21 = qmcVar.H;
                    zI5 = uu5Var2.i(qmcVar);
                    objT5 = uu5Var2.T();
                    if (zI5) {
                        final byte b19 = 8;
                        objT5 = new et5() { // from class: toc
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b110 = b19;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b110) {
                                    case 0:
                                        et5 et5Var110 = qmcVar3.q;
                                        if (et5Var110 != null) {
                                            et5Var110.b();
                                        }
                                        break;
                                    case 1:
                                        et5 et5Var111 = qmcVar3.u;
                                        if (et5Var111 != null) {
                                            et5Var111.b();
                                        }
                                        break;
                                    case 2:
                                        et5 et5Var112 = qmcVar3.z;
                                        if (et5Var112 != null) {
                                            et5Var112.b();
                                        }
                                        break;
                                    case 3:
                                        et5 et5Var113 = qmcVar3.A;
                                        if (et5Var113 != null) {
                                            et5Var113.b();
                                        }
                                        break;
                                    case 4:
                                        et5 et5Var114 = qmcVar3.B;
                                        if (et5Var114 != null) {
                                            et5Var114.b();
                                        }
                                        break;
                                    case 5:
                                        et5 et5Var115 = qmcVar3.N;
                                        if (et5Var115 != null) {
                                            et5Var115.b();
                                        }
                                        break;
                                    case 6:
                                        qmcVar3.i.b();
                                        break;
                                    case 7:
                                        qmcVar3.j.b();
                                        break;
                                    default:
                                        qmcVar3.c.b();
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT5);
                    } else {
                        final byte b110 = 8;
                        objT5 = new et5() { // from class: toc
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b111 = b110;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b111) {
                                    case 0:
                                        et5 et5Var110 = qmcVar3.q;
                                        if (et5Var110 != null) {
                                            et5Var110.b();
                                        }
                                        break;
                                    case 1:
                                        et5 et5Var111 = qmcVar3.u;
                                        if (et5Var111 != null) {
                                            et5Var111.b();
                                        }
                                        break;
                                    case 2:
                                        et5 et5Var112 = qmcVar3.z;
                                        if (et5Var112 != null) {
                                            et5Var112.b();
                                        }
                                        break;
                                    case 3:
                                        et5 et5Var113 = qmcVar3.A;
                                        if (et5Var113 != null) {
                                            et5Var113.b();
                                        }
                                        break;
                                    case 4:
                                        et5 et5Var114 = qmcVar3.B;
                                        if (et5Var114 != null) {
                                            et5Var114.b();
                                        }
                                        break;
                                    case 5:
                                        et5 et5Var115 = qmcVar3.N;
                                        if (et5Var115 != null) {
                                            et5Var115.b();
                                        }
                                        break;
                                    case 6:
                                        qmcVar3.i.b();
                                        break;
                                    case 7:
                                        qmcVar3.j.b();
                                        break;
                                    default:
                                        qmcVar3.c.b();
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT5);
                    }
                    wv0Var2 = wv0Var;
                    f5d.b(et5Var21, (et5) objT5, wv0Var2, null, null, null, false, null, null, uu5Var2, (i12 >> 9) & 896, 504);
                    uu5Var2.r(false);
                } else {
                    wv0Var2 = wv0Var;
                    uu5Var2.i0(1774631543);
                    uu5Var2.r(false);
                }
                if (sncVar.S) {
                    uu5Var2.i0(1774695000);
                    String strE2 = ual.e0(R.string.unhide_from_backend_title, new Object[]{e77.n(wv0Var2, uu5Var2)}, uu5Var2);
                    String strE3 = ual.e0(R.string.unhide_from_backend_question, new Object[]{e77.n(wv0Var2, uu5Var2)}, uu5Var2);
                    String strD2 = ual.d0(R.string.action_restore, uu5Var2);
                    et5 et5Var22 = qmcVar.r;
                    zI4 = uu5Var2.i(qmcVar);
                    objT4 = uu5Var2.T();
                    if (zI4) {
                        objT4 = new et5() { // from class: toc
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b111 = b2;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b111) {
                                    case 0:
                                        et5 et5Var110 = qmcVar3.q;
                                        if (et5Var110 != null) {
                                            et5Var110.b();
                                        }
                                        break;
                                    case 1:
                                        et5 et5Var111 = qmcVar3.u;
                                        if (et5Var111 != null) {
                                            et5Var111.b();
                                        }
                                        break;
                                    case 2:
                                        et5 et5Var112 = qmcVar3.z;
                                        if (et5Var112 != null) {
                                            et5Var112.b();
                                        }
                                        break;
                                    case 3:
                                        et5 et5Var113 = qmcVar3.A;
                                        if (et5Var113 != null) {
                                            et5Var113.b();
                                        }
                                        break;
                                    case 4:
                                        et5 et5Var114 = qmcVar3.B;
                                        if (et5Var114 != null) {
                                            et5Var114.b();
                                        }
                                        break;
                                    case 5:
                                        et5 et5Var115 = qmcVar3.N;
                                        if (et5Var115 != null) {
                                            et5Var115.b();
                                        }
                                        break;
                                    case 6:
                                        qmcVar3.i.b();
                                        break;
                                    case 7:
                                        qmcVar3.j.b();
                                        break;
                                    default:
                                        qmcVar3.c.b();
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT4);
                    } else {
                        objT4 = new et5() { // from class: toc
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b111 = b2;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b111) {
                                    case 0:
                                        et5 et5Var110 = qmcVar3.q;
                                        if (et5Var110 != null) {
                                            et5Var110.b();
                                        }
                                        break;
                                    case 1:
                                        et5 et5Var111 = qmcVar3.u;
                                        if (et5Var111 != null) {
                                            et5Var111.b();
                                        }
                                        break;
                                    case 2:
                                        et5 et5Var112 = qmcVar3.z;
                                        if (et5Var112 != null) {
                                            et5Var112.b();
                                        }
                                        break;
                                    case 3:
                                        et5 et5Var113 = qmcVar3.A;
                                        if (et5Var113 != null) {
                                            et5Var113.b();
                                        }
                                        break;
                                    case 4:
                                        et5 et5Var114 = qmcVar3.B;
                                        if (et5Var114 != null) {
                                            et5Var114.b();
                                        }
                                        break;
                                    case 5:
                                        et5 et5Var115 = qmcVar3.N;
                                        if (et5Var115 != null) {
                                            et5Var115.b();
                                        }
                                        break;
                                    case 6:
                                        qmcVar3.i.b();
                                        break;
                                    case 7:
                                        qmcVar3.j.b();
                                        break;
                                    default:
                                        qmcVar3.c.b();
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT4);
                    }
                    f5d.b(et5Var22, (et5) objT4, wv0Var2, strE2, strE3, strD2, false, null, null, uu5Var2, (i12 >> 9) & 896, 448);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1775161271);
                    uu5Var2.r(false);
                }
                if (sncVar.T) {
                    uu5Var2.i0(1775208112);
                    String str19 = sncVar.c;
                    Double dH2 = sncVar.h();
                    et5 et5Var23 = qmcVar.v;
                    zI3 = uu5Var2.i(qmcVar);
                    objT3 = uu5Var2.T();
                    if (zI3) {
                        objT3 = new gt5() { // from class: uoc
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                byte b111 = b2;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b111) {
                                    case 0:
                                        Double d2 = (Double) obj;
                                        d2.getClass();
                                        gt5 gt5Var5 = qmcVar3.t;
                                        if (gt5Var5 != null) {
                                            gt5Var5.j(d2);
                                        }
                                        break;
                                    case 1:
                                        String str110 = (String) obj;
                                        str110.getClass();
                                        gt5 gt5Var6 = qmcVar3.y;
                                        if (gt5Var6 != null) {
                                            gt5Var6.j(str110);
                                        }
                                        break;
                                    default:
                                        String str111 = (String) obj;
                                        str111.getClass();
                                        gt5 gt5Var7 = qmcVar3.M;
                                        if (gt5Var7 != null) {
                                            gt5Var7.j(str111);
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT3);
                    } else {
                        objT3 = new gt5() { // from class: uoc
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                byte b111 = b2;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar;
                                switch (b111) {
                                    case 0:
                                        Double d2 = (Double) obj;
                                        d2.getClass();
                                        gt5 gt5Var5 = qmcVar3.t;
                                        if (gt5Var5 != null) {
                                            gt5Var5.j(d2);
                                        }
                                        break;
                                    case 1:
                                        String str110 = (String) obj;
                                        str110.getClass();
                                        gt5 gt5Var6 = qmcVar3.y;
                                        if (gt5Var6 != null) {
                                            gt5Var6.j(str110);
                                        }
                                        break;
                                    default:
                                        String str111 = (String) obj;
                                        str111.getClass();
                                        gt5 gt5Var7 = qmcVar3.M;
                                        if (gt5Var7 != null) {
                                            gt5Var7.j(str111);
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT3);
                    }
                    gt5 gt5Var5 = (gt5) objT3;
                    if (num2 != null) {
                        uu5Var2.i0(1775625651);
                        uu5Var2.r(false);
                        et5Var2 = null;
                    } else {
                        uu5Var2.i0(1775625651);
                        uu5Var2.r(false);
                        et5Var2 = null;
                    }
                    z6 = false;
                    ktc.c(str19, null, dH2, et5Var23, gt5Var5, et5Var2, 0L, 0L, uu5Var, 0, 194);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    z6 = false;
                    uu5Var2.i0(1775676119);
                    uu5Var2.r(false);
                }
                if (sncVar.U) {
                    z7 = z6;
                    jy1Var2 = jy1Var;
                    yd9Var = yd9Var4;
                    uu5Var2.i0(1776547095);
                    uu5Var2.r(z7);
                } else {
                    z7 = z6;
                    jy1Var2 = jy1Var;
                    yd9Var = yd9Var4;
                    uu5Var2.i0(1776547095);
                    uu5Var2.r(z7);
                }
                sncVar2 = sncVar;
                if (sncVar2.V) {
                    qmcVar2 = qmcVar;
                    yd9Var2 = yd9Var;
                    jy1Var3 = jy1Var2;
                    uu5Var2.i0(1777043095);
                    uu5Var2.r(z7);
                } else {
                    qmcVar2 = qmcVar;
                    yd9Var2 = yd9Var;
                    jy1Var3 = jy1Var2;
                    uu5Var2.i0(1777043095);
                    uu5Var2.r(z7);
                }
                if (sncVar2.W) {
                    uu5Var2.i0(1777476599);
                    uu5Var2.r(z7);
                } else {
                    uu5Var2.i0(1777476599);
                    uu5Var2.r(z7);
                }
                if (sncVar2.j0) {
                    uu5Var2.i0(1777524060);
                    String strD3 = ual.d0(R.string.my_note, uu5Var2);
                    String str110 = sncVar2.c;
                    String str111 = sncVar2.f0;
                    List list8 = kfa.r;
                    int iG1 = v7h.g0(wv0Var);
                    et5 et5Var110 = qmcVar2.O;
                    zI = uu5Var2.i(qmcVar2);
                    objT = uu5Var2.T();
                    if (zI) {
                        final byte b111 = 2;
                        objT = new gt5() { // from class: uoc
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                byte b112 = b111;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar2;
                                switch (b112) {
                                    case 0:
                                        Double d2 = (Double) obj;
                                        d2.getClass();
                                        gt5 gt5Var6 = qmcVar3.t;
                                        if (gt5Var6 != null) {
                                            gt5Var6.j(d2);
                                        }
                                        break;
                                    case 1:
                                        String str112 = (String) obj;
                                        str112.getClass();
                                        gt5 gt5Var7 = qmcVar3.y;
                                        if (gt5Var7 != null) {
                                            gt5Var7.j(str112);
                                        }
                                        break;
                                    default:
                                        String str113 = (String) obj;
                                        str113.getClass();
                                        gt5 gt5Var8 = qmcVar3.M;
                                        if (gt5Var8 != null) {
                                            gt5Var8.j(str113);
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT);
                    } else {
                        final byte b112 = 2;
                        objT = new gt5() { // from class: uoc
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                byte b113 = b112;
                                woi woiVar = woi.a;
                                qmc qmcVar3 = qmcVar2;
                                switch (b113) {
                                    case 0:
                                        Double d2 = (Double) obj;
                                        d2.getClass();
                                        gt5 gt5Var6 = qmcVar3.t;
                                        if (gt5Var6 != null) {
                                            gt5Var6.j(d2);
                                        }
                                        break;
                                    case 1:
                                        String str112 = (String) obj;
                                        str112.getClass();
                                        gt5 gt5Var7 = qmcVar3.y;
                                        if (gt5Var7 != null) {
                                            gt5Var7.j(str112);
                                        }
                                        break;
                                    default:
                                        String str113 = (String) obj;
                                        str113.getClass();
                                        gt5 gt5Var8 = qmcVar3.M;
                                        if (gt5Var8 != null) {
                                            gt5Var8.j(str113);
                                        }
                                        break;
                                }
                                return woiVar;
                            }
                        };
                        uu5Var2.t0(objT);
                    }
                    gt5 gt5Var6 = (gt5) objT;
                    if (sncVar2.j()) {
                        uu5Var2.i0(1778022323);
                        uu5Var2.r(z7);
                        et5Var = null;
                    } else {
                        uu5Var2.i0(1778022323);
                        uu5Var2.r(z7);
                        et5Var = null;
                    }
                    yg7.k(strD3, str110, str111, false, false, iG1, et5Var110, gt5Var6, et5Var, uu5Var2, 0, 24);
                    uu5Var2.r(z7);
                } else {
                    uu5Var2.i0(1778072791);
                    uu5Var2.r(z7);
                }
                sr9Var2 = sr9Var3;
                list3 = list7;
                wt5Var2 = wt5Var5;
                z2 = z14;
            } else {
                sncVar2 = sncVar;
                qmcVar2 = qmcVar;
                uu5Var2.b0();
                list3 = list2;
                sr9Var2 = sr9Var;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new kw4(sncVar2, qmcVar2, sr9Var2, list3, wt5Var2, wv0Var, z2, i, i2);
            }
        }
        list2 = list;
        i3 = i13 | i14;
        i4 = i2 & 16;
        if (i4 != 0) {
            i6 = i3 | 24576;
            wt5Var2 = wt5Var;
        } else {
            wt5Var2 = wt5Var;
            if (uu5Var2.g(wt5Var2)) {
                i5 = 16384;
            } else {
                i5 = 8192;
            }
            i6 = i3 | i5;
        }
        if (wv0Var == null) {
            iOrdinal = -1;
        } else {
            iOrdinal = wv0Var.ordinal();
        }
        if (uu5Var2.e(iOrdinal)) {
            i7 = 131072;
        } else {
            i7 = 65536;
        }
        i8 = i6 | i7;
        i9 = i2 & 64;
        if (i9 != 0) {
            i11 = i8 | 1572864;
            z2 = z;
        } else {
            z2 = z;
            if (uu5Var2.h(z2)) {
                i10 = 1048576;
            } else {
                i10 = 524288;
            }
            i11 = i8 | i10;
        }
        b2 = 0;
        if ((599187 & i11) != 599186) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var2.Y(i11 & 1, z3)) {
            uu5Var2.d0();
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    list2 = vc.a;
                    i11 &= -7169;
                }
                if (i4 != 0) {
                    wt5Var2 = null;
                }
                pr9Var = pr9.q;
                i12 = i11;
                if (i9 != 0) {
                    list4 = list2;
                    sr9Var3 = pr9Var;
                    wt5Var3 = wt5Var2;
                    z4 = true;
                } else {
                    sr9Var3 = pr9Var;
                    wt5Var3 = wt5Var2;
                    z4 = z2;
                    list4 = list2;
                }
            } else {
                if ((i2 & 8) != 0) {
                    list2 = vc.a;
                    i11 &= -7169;
                }
                if (i4 != 0) {
                    wt5Var2 = null;
                }
                pr9Var = pr9.q;
                i12 = i11;
                if (i9 != 0) {
                    list4 = list2;
                    sr9Var3 = pr9Var;
                    wt5Var3 = wt5Var2;
                    z4 = true;
                } else {
                    sr9Var3 = pr9Var;
                    wt5Var3 = wt5Var2;
                    z4 = z2;
                    list4 = list2;
                }
            }
            uu5Var2.s();
            xqe xqeVarJ3 = i53.J(6, 2, null, uu5Var2);
            long j7 = ((pl8) uu5Var2.k(sl8.a)).a.I;
            k3b k3bVarF3 = nn2.f(sncVar.m, j7);
            long j8 = ((wl2) k3bVarF3.q).a;
            long j9 = ((wl2) k3bVarF3.t).a;
            boolean z15 = z4;
            List list9 = list4;
            wt5 wt5Var6 = wt5Var3;
            qf2.a(qmcVar.I, sr9Var3, xqeVarJ3, j7, c6e.S(24.0f), null, null, ul8.N(-1873721294, new soc(j8, sncVar, wv0Var, qmcVar, z4, list4, wt5Var3), uu5Var2), uu5Var2, 12779568, 64);
            z5 = sncVar.K;
            jy1Var = a13.a;
            if (z5) {
                uu5Var2.i0(1773598282);
                String str112 = sncVar.I;
                et5 et5Var111 = qmcVar.F;
                zI8 = uu5Var2.i(qmcVar);
                objT8 = uu5Var2.T();
                if (zI8) {
                    objT8 = new t6((Object) qmcVar, (byte) 28);
                    uu5Var2.t0(objT8);
                } else {
                    objT8 = new t6((Object) qmcVar, (byte) 28);
                    uu5Var2.t0(objT8);
                }
                vt5 vt5Var3 = (vt5) objT8;
                if (sncVar.I()) {
                    z9 = true;
                } else {
                    z9 = true;
                }
                c2i.i(str112, et5Var111, vt5Var3, null, z9, null, uu5Var2, 0, 40);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1773949047);
                uu5Var2.r(false);
            }
            if (sncVar.L) {
                uu5Var2.i0(1774009001);
                et5 et5Var112 = qmcVar.G;
                wv0Var.getClass();
                if (sncVar.G()) {
                    e5dVarA = e5d.q;
                } else {
                    e5dVarA = e5d.q;
                }
                e5d e5dVar3 = e5dVarA;
                zI6 = uu5Var2.i(qmcVar);
                objT6 = uu5Var2.T();
                if (zI6) {
                    final byte b113 = 6;
                    objT6 = new et5() { // from class: toc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b114 = b113;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b114) {
                                case 0:
                                    et5 et5Var113 = qmcVar3.q;
                                    if (et5Var113 != null) {
                                        et5Var113.b();
                                    }
                                    break;
                                case 1:
                                    et5 et5Var114 = qmcVar3.u;
                                    if (et5Var114 != null) {
                                        et5Var114.b();
                                    }
                                    break;
                                case 2:
                                    et5 et5Var115 = qmcVar3.z;
                                    if (et5Var115 != null) {
                                        et5Var115.b();
                                    }
                                    break;
                                case 3:
                                    et5 et5Var116 = qmcVar3.A;
                                    if (et5Var116 != null) {
                                        et5Var116.b();
                                    }
                                    break;
                                case 4:
                                    et5 et5Var117 = qmcVar3.B;
                                    if (et5Var117 != null) {
                                        et5Var117.b();
                                    }
                                    break;
                                case 5:
                                    et5 et5Var118 = qmcVar3.N;
                                    if (et5Var118 != null) {
                                        et5Var118.b();
                                    }
                                    break;
                                case 6:
                                    qmcVar3.i.b();
                                    break;
                                case 7:
                                    qmcVar3.j.b();
                                    break;
                                default:
                                    qmcVar3.c.b();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT6);
                } else {
                    final byte b114 = 6;
                    objT6 = new et5() { // from class: toc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b115 = b114;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b115) {
                                case 0:
                                    et5 et5Var113 = qmcVar3.q;
                                    if (et5Var113 != null) {
                                        et5Var113.b();
                                    }
                                    break;
                                case 1:
                                    et5 et5Var114 = qmcVar3.u;
                                    if (et5Var114 != null) {
                                        et5Var114.b();
                                    }
                                    break;
                                case 2:
                                    et5 et5Var115 = qmcVar3.z;
                                    if (et5Var115 != null) {
                                        et5Var115.b();
                                    }
                                    break;
                                case 3:
                                    et5 et5Var116 = qmcVar3.A;
                                    if (et5Var116 != null) {
                                        et5Var116.b();
                                    }
                                    break;
                                case 4:
                                    et5 et5Var117 = qmcVar3.B;
                                    if (et5Var117 != null) {
                                        et5Var117.b();
                                    }
                                    break;
                                case 5:
                                    et5 et5Var118 = qmcVar3.N;
                                    if (et5Var118 != null) {
                                        et5Var118.b();
                                    }
                                    break;
                                case 6:
                                    qmcVar3.i.b();
                                    break;
                                case 7:
                                    qmcVar3.j.b();
                                    break;
                                default:
                                    qmcVar3.c.b();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT6);
                }
                et5 et5Var24 = (et5) objT6;
                zI7 = uu5Var2.i(qmcVar);
                objT7 = uu5Var2.T();
                if (zI7) {
                    final byte b115 = 7;
                    objT7 = new et5() { // from class: toc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b116 = b115;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b116) {
                                case 0:
                                    et5 et5Var113 = qmcVar3.q;
                                    if (et5Var113 != null) {
                                        et5Var113.b();
                                    }
                                    break;
                                case 1:
                                    et5 et5Var114 = qmcVar3.u;
                                    if (et5Var114 != null) {
                                        et5Var114.b();
                                    }
                                    break;
                                case 2:
                                    et5 et5Var115 = qmcVar3.z;
                                    if (et5Var115 != null) {
                                        et5Var115.b();
                                    }
                                    break;
                                case 3:
                                    et5 et5Var116 = qmcVar3.A;
                                    if (et5Var116 != null) {
                                        et5Var116.b();
                                    }
                                    break;
                                case 4:
                                    et5 et5Var117 = qmcVar3.B;
                                    if (et5Var117 != null) {
                                        et5Var117.b();
                                    }
                                    break;
                                case 5:
                                    et5 et5Var118 = qmcVar3.N;
                                    if (et5Var118 != null) {
                                        et5Var118.b();
                                    }
                                    break;
                                case 6:
                                    qmcVar3.i.b();
                                    break;
                                case 7:
                                    qmcVar3.j.b();
                                    break;
                                default:
                                    qmcVar3.c.b();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT7);
                } else {
                    final byte b116 = 7;
                    objT7 = new et5() { // from class: toc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b117 = b116;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b117) {
                                case 0:
                                    et5 et5Var113 = qmcVar3.q;
                                    if (et5Var113 != null) {
                                        et5Var113.b();
                                    }
                                    break;
                                case 1:
                                    et5 et5Var114 = qmcVar3.u;
                                    if (et5Var114 != null) {
                                        et5Var114.b();
                                    }
                                    break;
                                case 2:
                                    et5 et5Var115 = qmcVar3.z;
                                    if (et5Var115 != null) {
                                        et5Var115.b();
                                    }
                                    break;
                                case 3:
                                    et5 et5Var116 = qmcVar3.A;
                                    if (et5Var116 != null) {
                                        et5Var116.b();
                                    }
                                    break;
                                case 4:
                                    et5 et5Var117 = qmcVar3.B;
                                    if (et5Var117 != null) {
                                        et5Var117.b();
                                    }
                                    break;
                                case 5:
                                    et5 et5Var118 = qmcVar3.N;
                                    if (et5Var118 != null) {
                                        et5Var118.b();
                                    }
                                    break;
                                case 6:
                                    qmcVar3.i.b();
                                    break;
                                case 7:
                                    qmcVar3.j.b();
                                    break;
                                default:
                                    qmcVar3.c.b();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT7);
                }
                f5d.b(et5Var112, et5Var24, wv0Var, null, null, null, false, e5dVar3, (et5) objT7, uu5Var2, (i12 >> 9) & 896, 120);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1774366679);
                uu5Var2.r(false);
            }
            if (sncVar.M) {
                uu5Var2.i0(1774423781);
                et5 et5Var25 = qmcVar.H;
                zI5 = uu5Var2.i(qmcVar);
                objT5 = uu5Var2.T();
                if (zI5) {
                    final byte b117 = 8;
                    objT5 = new et5() { // from class: toc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b118 = b117;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b118) {
                                case 0:
                                    et5 et5Var113 = qmcVar3.q;
                                    if (et5Var113 != null) {
                                        et5Var113.b();
                                    }
                                    break;
                                case 1:
                                    et5 et5Var114 = qmcVar3.u;
                                    if (et5Var114 != null) {
                                        et5Var114.b();
                                    }
                                    break;
                                case 2:
                                    et5 et5Var115 = qmcVar3.z;
                                    if (et5Var115 != null) {
                                        et5Var115.b();
                                    }
                                    break;
                                case 3:
                                    et5 et5Var116 = qmcVar3.A;
                                    if (et5Var116 != null) {
                                        et5Var116.b();
                                    }
                                    break;
                                case 4:
                                    et5 et5Var117 = qmcVar3.B;
                                    if (et5Var117 != null) {
                                        et5Var117.b();
                                    }
                                    break;
                                case 5:
                                    et5 et5Var118 = qmcVar3.N;
                                    if (et5Var118 != null) {
                                        et5Var118.b();
                                    }
                                    break;
                                case 6:
                                    qmcVar3.i.b();
                                    break;
                                case 7:
                                    qmcVar3.j.b();
                                    break;
                                default:
                                    qmcVar3.c.b();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT5);
                } else {
                    final byte b118 = 8;
                    objT5 = new et5() { // from class: toc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b119 = b118;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b119) {
                                case 0:
                                    et5 et5Var113 = qmcVar3.q;
                                    if (et5Var113 != null) {
                                        et5Var113.b();
                                    }
                                    break;
                                case 1:
                                    et5 et5Var114 = qmcVar3.u;
                                    if (et5Var114 != null) {
                                        et5Var114.b();
                                    }
                                    break;
                                case 2:
                                    et5 et5Var115 = qmcVar3.z;
                                    if (et5Var115 != null) {
                                        et5Var115.b();
                                    }
                                    break;
                                case 3:
                                    et5 et5Var116 = qmcVar3.A;
                                    if (et5Var116 != null) {
                                        et5Var116.b();
                                    }
                                    break;
                                case 4:
                                    et5 et5Var117 = qmcVar3.B;
                                    if (et5Var117 != null) {
                                        et5Var117.b();
                                    }
                                    break;
                                case 5:
                                    et5 et5Var118 = qmcVar3.N;
                                    if (et5Var118 != null) {
                                        et5Var118.b();
                                    }
                                    break;
                                case 6:
                                    qmcVar3.i.b();
                                    break;
                                case 7:
                                    qmcVar3.j.b();
                                    break;
                                default:
                                    qmcVar3.c.b();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT5);
                }
                wv0Var2 = wv0Var;
                f5d.b(et5Var25, (et5) objT5, wv0Var2, null, null, null, false, null, null, uu5Var2, (i12 >> 9) & 896, 504);
                uu5Var2.r(false);
            } else {
                wv0Var2 = wv0Var;
                uu5Var2.i0(1774631543);
                uu5Var2.r(false);
            }
            if (sncVar.S) {
                uu5Var2.i0(1774695000);
                String strE4 = ual.e0(R.string.unhide_from_backend_title, new Object[]{e77.n(wv0Var2, uu5Var2)}, uu5Var2);
                String strE5 = ual.e0(R.string.unhide_from_backend_question, new Object[]{e77.n(wv0Var2, uu5Var2)}, uu5Var2);
                String strD4 = ual.d0(R.string.action_restore, uu5Var2);
                et5 et5Var26 = qmcVar.r;
                zI4 = uu5Var2.i(qmcVar);
                objT4 = uu5Var2.T();
                if (zI4) {
                    objT4 = new et5() { // from class: toc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b119 = b2;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b119) {
                                case 0:
                                    et5 et5Var113 = qmcVar3.q;
                                    if (et5Var113 != null) {
                                        et5Var113.b();
                                    }
                                    break;
                                case 1:
                                    et5 et5Var114 = qmcVar3.u;
                                    if (et5Var114 != null) {
                                        et5Var114.b();
                                    }
                                    break;
                                case 2:
                                    et5 et5Var115 = qmcVar3.z;
                                    if (et5Var115 != null) {
                                        et5Var115.b();
                                    }
                                    break;
                                case 3:
                                    et5 et5Var116 = qmcVar3.A;
                                    if (et5Var116 != null) {
                                        et5Var116.b();
                                    }
                                    break;
                                case 4:
                                    et5 et5Var117 = qmcVar3.B;
                                    if (et5Var117 != null) {
                                        et5Var117.b();
                                    }
                                    break;
                                case 5:
                                    et5 et5Var118 = qmcVar3.N;
                                    if (et5Var118 != null) {
                                        et5Var118.b();
                                    }
                                    break;
                                case 6:
                                    qmcVar3.i.b();
                                    break;
                                case 7:
                                    qmcVar3.j.b();
                                    break;
                                default:
                                    qmcVar3.c.b();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT4);
                } else {
                    objT4 = new et5() { // from class: toc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b119 = b2;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b119) {
                                case 0:
                                    et5 et5Var113 = qmcVar3.q;
                                    if (et5Var113 != null) {
                                        et5Var113.b();
                                    }
                                    break;
                                case 1:
                                    et5 et5Var114 = qmcVar3.u;
                                    if (et5Var114 != null) {
                                        et5Var114.b();
                                    }
                                    break;
                                case 2:
                                    et5 et5Var115 = qmcVar3.z;
                                    if (et5Var115 != null) {
                                        et5Var115.b();
                                    }
                                    break;
                                case 3:
                                    et5 et5Var116 = qmcVar3.A;
                                    if (et5Var116 != null) {
                                        et5Var116.b();
                                    }
                                    break;
                                case 4:
                                    et5 et5Var117 = qmcVar3.B;
                                    if (et5Var117 != null) {
                                        et5Var117.b();
                                    }
                                    break;
                                case 5:
                                    et5 et5Var118 = qmcVar3.N;
                                    if (et5Var118 != null) {
                                        et5Var118.b();
                                    }
                                    break;
                                case 6:
                                    qmcVar3.i.b();
                                    break;
                                case 7:
                                    qmcVar3.j.b();
                                    break;
                                default:
                                    qmcVar3.c.b();
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT4);
                }
                f5d.b(et5Var26, (et5) objT4, wv0Var2, strE4, strE5, strD4, false, null, null, uu5Var2, (i12 >> 9) & 896, 448);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1775161271);
                uu5Var2.r(false);
            }
            if (sncVar.T) {
                uu5Var2.i0(1775208112);
                String str113 = sncVar.c;
                Double dH3 = sncVar.h();
                et5 et5Var27 = qmcVar.v;
                zI3 = uu5Var2.i(qmcVar);
                objT3 = uu5Var2.T();
                if (zI3) {
                    objT3 = new gt5() { // from class: uoc
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            byte b119 = b2;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b119) {
                                case 0:
                                    Double d2 = (Double) obj;
                                    d2.getClass();
                                    gt5 gt5Var7 = qmcVar3.t;
                                    if (gt5Var7 != null) {
                                        gt5Var7.j(d2);
                                    }
                                    break;
                                case 1:
                                    String str114 = (String) obj;
                                    str114.getClass();
                                    gt5 gt5Var8 = qmcVar3.y;
                                    if (gt5Var8 != null) {
                                        gt5Var8.j(str114);
                                    }
                                    break;
                                default:
                                    String str115 = (String) obj;
                                    str115.getClass();
                                    gt5 gt5Var9 = qmcVar3.M;
                                    if (gt5Var9 != null) {
                                        gt5Var9.j(str115);
                                    }
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT3);
                } else {
                    objT3 = new gt5() { // from class: uoc
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            byte b119 = b2;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar;
                            switch (b119) {
                                case 0:
                                    Double d2 = (Double) obj;
                                    d2.getClass();
                                    gt5 gt5Var7 = qmcVar3.t;
                                    if (gt5Var7 != null) {
                                        gt5Var7.j(d2);
                                    }
                                    break;
                                case 1:
                                    String str114 = (String) obj;
                                    str114.getClass();
                                    gt5 gt5Var8 = qmcVar3.y;
                                    if (gt5Var8 != null) {
                                        gt5Var8.j(str114);
                                    }
                                    break;
                                default:
                                    String str115 = (String) obj;
                                    str115.getClass();
                                    gt5 gt5Var9 = qmcVar3.M;
                                    if (gt5Var9 != null) {
                                        gt5Var9.j(str115);
                                    }
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT3);
                }
                gt5 gt5Var7 = (gt5) objT3;
                if (num2 != null) {
                    uu5Var2.i0(1775625651);
                    uu5Var2.r(false);
                    et5Var2 = null;
                } else {
                    uu5Var2.i0(1775625651);
                    uu5Var2.r(false);
                    et5Var2 = null;
                }
                z6 = false;
                ktc.c(str113, null, dH3, et5Var27, gt5Var7, et5Var2, 0L, 0L, uu5Var, 0, 194);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                z6 = false;
                uu5Var2.i0(1775676119);
                uu5Var2.r(false);
            }
            if (sncVar.U) {
                z7 = z6;
                jy1Var2 = jy1Var;
                yd9Var = yd9Var4;
                uu5Var2.i0(1776547095);
                uu5Var2.r(z7);
            } else {
                z7 = z6;
                jy1Var2 = jy1Var;
                yd9Var = yd9Var4;
                uu5Var2.i0(1776547095);
                uu5Var2.r(z7);
            }
            sncVar2 = sncVar;
            if (sncVar2.V) {
                qmcVar2 = qmcVar;
                yd9Var2 = yd9Var;
                jy1Var3 = jy1Var2;
                uu5Var2.i0(1777043095);
                uu5Var2.r(z7);
            } else {
                qmcVar2 = qmcVar;
                yd9Var2 = yd9Var;
                jy1Var3 = jy1Var2;
                uu5Var2.i0(1777043095);
                uu5Var2.r(z7);
            }
            if (sncVar2.W) {
                uu5Var2.i0(1777476599);
                uu5Var2.r(z7);
            } else {
                uu5Var2.i0(1777476599);
                uu5Var2.r(z7);
            }
            if (sncVar2.j0) {
                uu5Var2.i0(1777524060);
                String strD5 = ual.d0(R.string.my_note, uu5Var2);
                String str114 = sncVar2.c;
                String str115 = sncVar2.f0;
                List list10 = kfa.r;
                int iG2 = v7h.g0(wv0Var);
                et5 et5Var113 = qmcVar2.O;
                zI = uu5Var2.i(qmcVar2);
                objT = uu5Var2.T();
                if (zI) {
                    final byte b119 = 2;
                    objT = new gt5() { // from class: uoc
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            byte b1110 = b119;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar2;
                            switch (b1110) {
                                case 0:
                                    Double d2 = (Double) obj;
                                    d2.getClass();
                                    gt5 gt5Var8 = qmcVar3.t;
                                    if (gt5Var8 != null) {
                                        gt5Var8.j(d2);
                                    }
                                    break;
                                case 1:
                                    String str116 = (String) obj;
                                    str116.getClass();
                                    gt5 gt5Var9 = qmcVar3.y;
                                    if (gt5Var9 != null) {
                                        gt5Var9.j(str116);
                                    }
                                    break;
                                default:
                                    String str117 = (String) obj;
                                    str117.getClass();
                                    gt5 gt5Var10 = qmcVar3.M;
                                    if (gt5Var10 != null) {
                                        gt5Var10.j(str117);
                                    }
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT);
                } else {
                    final byte b1110 = 2;
                    objT = new gt5() { // from class: uoc
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            byte b1111 = b1110;
                            woi woiVar = woi.a;
                            qmc qmcVar3 = qmcVar2;
                            switch (b1111) {
                                case 0:
                                    Double d2 = (Double) obj;
                                    d2.getClass();
                                    gt5 gt5Var8 = qmcVar3.t;
                                    if (gt5Var8 != null) {
                                        gt5Var8.j(d2);
                                    }
                                    break;
                                case 1:
                                    String str116 = (String) obj;
                                    str116.getClass();
                                    gt5 gt5Var9 = qmcVar3.y;
                                    if (gt5Var9 != null) {
                                        gt5Var9.j(str116);
                                    }
                                    break;
                                default:
                                    String str117 = (String) obj;
                                    str117.getClass();
                                    gt5 gt5Var10 = qmcVar3.M;
                                    if (gt5Var10 != null) {
                                        gt5Var10.j(str117);
                                    }
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT);
                }
                gt5 gt5Var8 = (gt5) objT;
                if (sncVar2.j()) {
                    uu5Var2.i0(1778022323);
                    uu5Var2.r(z7);
                    et5Var = null;
                } else {
                    uu5Var2.i0(1778022323);
                    uu5Var2.r(z7);
                    et5Var = null;
                }
                yg7.k(strD5, str114, str115, false, false, iG2, et5Var113, gt5Var8, et5Var, uu5Var2, 0, 24);
                uu5Var2.r(z7);
            } else {
                uu5Var2.i0(1778072791);
                uu5Var2.r(z7);
            }
            sr9Var2 = sr9Var3;
            list3 = list9;
            wt5Var2 = wt5Var6;
            z2 = z15;
        } else {
            sncVar2 = sncVar;
            qmcVar2 = qmcVar;
            uu5Var2.b0();
            list3 = list2;
            sr9Var2 = sr9Var;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kw4(sncVar2, qmcVar2, sr9Var2, list3, wt5Var2, wv0Var, z2, i, i2);
        }
    }

    public static final void x(int i, int i2, et5 et5Var, uu5 uu5Var, boolean z) {
        long jG;
        long j;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-948443846);
        int i3 = i2 | (uu5Var2.e(i) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            zk4 zk4Var = sl8.a;
            long j2 = ((pl8) uu5Var2.k(zk4Var)).a.r;
            long j3 = ((pl8) uu5Var2.k(zk4Var)).a.s;
            if (z) {
                uu5Var2.i0(1499524373);
                zk4 zk4Var2 = p6h.g;
                jG = ((hc2) uu5Var2.k(zk4Var2)).j;
                uu5Var2.r(false);
                uu5Var2.i0(1499661331);
                j = ((hc2) uu5Var2.k(zk4Var2)).k;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1499580607);
                jG = qf2.g(j2, uu5Var2);
                uu5Var2.r(false);
                uu5Var2.i0(1499719797);
                j = ((pl8) uu5Var2.k(zk4Var)).a.q;
                uu5Var2.r(false);
            }
            long jF = qf2.f(z, uu5Var2);
            float f = z ? 0.0f : 1.0f;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ayc.q(ual.d(v76.w(dtk.g(pr9Var, z3gVar), jG, qt.e), f, jF, z3gVar), false, null, null, et5Var, 15), 12.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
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
            long j4 = j;
            rs6.a(a7e.T0(), null, ttf.p(pr9Var, 16.0f), j4, uu5Var2, 432, 0);
            r4h.b(String.valueOf(i), null, j4, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new du2(i, z, et5Var, i2, (byte) 1);
        }
    }

    public static final void y(deb debVar, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        debVar.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1745929796);
        int i2 = i | (uu5Var.g(debVar) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = tl8.B(debVar);
                uu5Var.t0(objT);
            }
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(2091459331, new k08(objT, (Object) gt5Var, (byte) 22), uu5Var), uu5Var, ((i2 >> 3) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((Object) debVar, (Object) et5Var, (Object) gt5Var, i, (byte) 24);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void z(z8d z8dVar, String str, sr9 sr9Var, boolean z, boolean z2, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        boolean z3;
        boolean z4;
        uu5Var.k0(1129341741);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(z8dVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            z3 = z2;
            i2 |= uu5Var.h(z3) ? 16384 : 8192;
        } else {
            z3 = z2;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            uu5Var.i0(-1931603123);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(new rma(0L));
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            byte b2 = 0;
            uu5Var.r(false);
            uu5Var.i0(-1931600257);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new m8d(e4aVar, b2);
                uu5Var.t0(objT2);
            }
            uu5Var.r(false);
            sr9 sr9VarS = ayc.S(sr9Var, (gt5) objT2);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarS);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            e00 e00Var = akd.z;
            if (uu5Var.T || !e77.i(uu5Var.T(), Integer.valueOf(iHashCode))) {
                uu5Var.t0(Integer.valueOf(iHashCode));
                uu5Var.b(e00Var, Integer.valueOf(iHashCode));
            }
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(872013070);
            int i3 = i2 & 14;
            boolean zG = (i3 == 4) | uu5Var.g(str);
            Object objT3 = uu5Var.T();
            if (zG || objT3 == jy1Var) {
                z4 = false;
                objT3 = new l8d(z8dVar, str, new n8d(e4aVar, 0 == true ? 1 : 0));
                uu5Var.t0(objT3);
            } else {
                z4 = false;
            }
            uu5Var.r(z4);
            cz2Var.n((l8d) objT3, Boolean.valueOf(z3), uu5Var, Integer.valueOf((i2 >> 9) & 1008));
            uu5Var.r(true);
            HashSet hashSet = z8dVar.r;
            Boolean boolValueOf = Boolean.valueOf(z);
            uu5Var.i0(-1931586729);
            boolean zI = ((i2 & 7168) == 2048) | (i3 == 4) | uu5Var.i(str);
            Object objT4 = uu5Var.T();
            if (zI || objT4 == jy1Var) {
                objT4 = new lbc(z, z8dVar, str, (ja3) null);
                uu5Var.t0(objT4);
            }
            uu5Var.r(false);
            jn4.i(hashSet, boolValueOf, (ut5) objT4, uu5Var);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new o8d(z8dVar, str, sr9Var, z, z3, cz2Var, i);
        }
    }
}
