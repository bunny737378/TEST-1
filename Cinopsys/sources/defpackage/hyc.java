package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hyc {
    public static final t5h a = new t5h(0, 0, null, null, null, 0, 0, 0, 0, 0, new kkb(null, new pjb(0)), null, 0, 16252927);
    public static final List b = bn1.O(iyc.u, iyc.v, iyc.w, iyc.x);
    public static final List c = bn1.O(iyc.y, iyc.z, iyc.A);

    public static final void a(iyc iycVar, int i, boolean z, sr9 sr9Var, uu5 uu5Var, int i2) {
        long jC;
        po5 po5Var;
        long j;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(476939629);
        int i3 = i2 | (uu5Var2.e(iycVar.ordinal()) ? 4 : 2) | (uu5Var2.e(i) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.g(sr9Var) ? 2048 : 1024);
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, sr9Var);
            if (z) {
                uu5Var2.i0(756935160);
                jC = wl2.c(0.18f, ((pl8) uu5Var2.k(sl8.a)).a.a);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(757033151);
                uu5Var2.r(false);
                jC = 0;
            }
            sr9 sr9VarG0 = leg.G0(v76.w(sr9VarH, jC, qt.e), 8.0f, 3.0f);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarK = h8e.k(pr9.q, i > 0 ? 1.0f : 0.35f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarK);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            r4h.b(f(iycVar), null, 0L, null, qt.D(16), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a, uu5Var2, 24576, 12582912, 131054);
            uu5Var2.r(true);
            String strD = x7g.d(i);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.o;
            if (z) {
                po5Var = po5.A;
                uu5Var2.i0(-94762152);
                j = ((pl8) uu5Var2.k(zk4Var)).a.a;
                uu5Var2.r(false);
            } else {
                po5Var = po5.x;
                uu5Var2.i0(-94691441);
                j = ((pl8) uu5Var2.k(zk4Var)).a.s;
                uu5Var2.r(false);
            }
            r4h.b(strD, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131002);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rt0(iycVar, i, z, sr9Var, i2);
        }
    }

    public static final void b(iyc iycVar, p7i p7iVar, gt5 gt5Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(679847979);
        int i2 = i | (uu5Var.e(iycVar == null ? -1 : iycVar.ordinal()) ? 4 : 2) | (uu5Var.i(p7iVar) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | 24576;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            l76 l76Var = (l76) uu5Var.k(x13.h);
            bgd bgdVar = new bgd((byte) 27);
            rnb rnbVar = new rnb(30, true);
            pr9 pr9Var = pr9.q;
            ww.a(bgdVar, et5Var, rnbVar, ul8.N(-286118579, new pg0((Object) pr9Var, (Object) p7iVar, (Object) iycVar, (Object) et5Var, (Object) l76Var, (Object) gt5Var, (byte) 18), uu5Var), uu5Var, ((i2 >> 6) & 112) | 3456, 0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new czb((Object) iycVar, (Object) p7iVar, (Object) gt5Var, et5Var, sr9Var2, i, (byte) 6);
        }
    }

    public static final void c(iyc iycVar, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        long j;
        float f;
        float f2;
        uu5Var.k0(-1674842245);
        int i2 = i | (uu5Var.e(iycVar == null ? -1 : iycVar.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            String strD0 = ual.d0(R.string.reaction_choose, uu5Var);
            ea6 ea6Var = (ea6) uu5Var.k(n86.f);
            jhd jhdVarB = khd.b(24.0f);
            sr9 sr9VarJ = pr9.q;
            if (ea6Var != null) {
                uu5Var.i0(1089349877);
                sr9VarJ = n86.j(dtk.g(sr9VarJ, jhdVarB), ea6Var, jhdVarB, uu5Var, 0, 0);
                uu5Var.r(false);
                uu5Var.i0(1089353350);
                uu5Var.r(false);
                j = 0;
            } else {
                uu5Var.i0(1089350883);
                uu5Var.r(false);
                uu5Var.i0(1089354738);
                j = ((pl8) uu5Var.k(sl8.a)).a.H;
                uu5Var.r(false);
            }
            sr9 sr9Var = sr9VarJ;
            if (ea6Var != null) {
                f = 0.0f;
                f2 = 0.0f;
            } else {
                f = 3.0f;
                f2 = 8.0f;
            }
            gjg.a(sr9Var, jhdVarB, j, 0L, f, f2, null, ul8.N(-890551914, new pm5(strD0, et5Var, iycVar, gt5Var), uu5Var), uu5Var, 12582912, 72);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((byte) 29, i, et5Var, iycVar, gt5Var);
        }
    }

    public static final void d(p7i p7iVar, iyc iycVar, et5 et5Var, uu5 uu5Var, int i) {
        long j;
        float f;
        float f2;
        uu5Var.k0(-350397273);
        int i2 = i | (uu5Var.i(p7iVar) ? 4 : 2) | (uu5Var.e(iycVar == null ? -1 : iycVar.ordinal()) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            ea6 ea6Var = (ea6) uu5Var.k(n86.f);
            jhd jhdVarB = khd.b(20.0f);
            sr9 sr9VarJ = pr9.q;
            if (ea6Var != null) {
                uu5Var.i0(-1724321087);
                sr9VarJ = n86.j(dtk.g(sr9VarJ, jhdVarB), ea6Var, jhdVarB, uu5Var, 0, 0);
                uu5Var.r(false);
                uu5Var.i0(-1724317614);
                uu5Var.r(false);
                j = 0;
                f = 0.0f;
                f2 = 0.0f;
            } else {
                uu5Var.i0(-1724320081);
                uu5Var.r(false);
                uu5Var.i0(-1724316229);
                j = ((pl8) uu5Var.k(sl8.a)).a.G;
                uu5Var.r(false);
                f = 2.0f;
                f2 = 4.0f;
            }
            gjg.c(et5Var, sr9VarJ, false, jhdVarB, j, 0L, f, f2, null, null, ul8.N(-1051859908, new jja(p7iVar, iycVar, (byte) 14), uu5Var), uu5Var, (i2 >> 6) & 14, 804);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9((byte) 28, i, et5Var, p7iVar, iycVar);
        }
    }

    public static final void e(p7i p7iVar, iyc iycVar, int i, sr9 sr9Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        sr9 sr9Var2;
        long jC;
        boolean z;
        boolean z2;
        uu5 uu5Var3;
        String strL;
        uu5 uu5Var4 = uu5Var;
        uu5Var4.k0(-1292481953);
        int i3 = i2 | (uu5Var4.i(p7iVar) ? 4 : 2) | (uu5Var4.e(iycVar == null ? -1 : iycVar.ordinal()) ? 32 : 16) | (uu5Var4.e(i) ? 256 : 128) | 3072;
        boolean z3 = false;
        if (uu5Var4.Y(i3 & 1, (i3 & 1171) != 1170)) {
            if (iycVar != null) {
                uu5Var4.i0(52139794);
                jC = ((pl8) uu5Var4.k(sl8.a)).a.a;
                uu5Var4.r(false);
            } else {
                uu5Var4.i0(52195005);
                jC = wl2.c(0.6f, ((pl8) uu5Var4.k(sl8.a)).a.q);
                uu5Var4.r(false);
            }
            long j = jC;
            Map map = p7iVar != null ? p7iVar.c : null;
            if (map == null) {
                map = np4.q;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (((Number) entry.getValue()).intValue() > 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            List listN1 = ql2.n1(linkedHashMap.entrySet(), new fvc((byte) 3));
            ArrayList arrayList = new ArrayList();
            Iterator it = listN1.iterator();
            while (it.hasNext()) {
                String str = (String) ((Map.Entry) it.next()).getKey();
                iyc.t.getClass();
                iyc iycVarL = okb.l(str);
                if (iycVarL != null) {
                    arrayList.add(iycVarL);
                }
            }
            List listQ1 = ql2.q1(arrayList, 3);
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var4, 48);
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var4, pr9Var);
            u03.d.getClass();
            uu5Var4.m0();
            boolean z4 = uu5Var4.T;
            za7 za7Var = ci7.l0;
            if (z4) {
                uu5Var4.l(za7Var);
            } else {
                uu5Var4.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var4, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var4, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var4, numValueOf);
            tl8.K(uu5Var4);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var4, sr9VarF0);
            if (listQ1.isEmpty()) {
                z = true;
                z2 = false;
                sr9Var2 = pr9Var;
                uu5Var4.i0(1630171765);
                r4h.b(f(iycVar == null ? iyc.u : iycVar), h8e.k(sr9Var2, iycVar == null ? 0.45f : 1.0f), 0L, null, qt.D(14), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a, uu5Var, 24576, 12582912, 131052);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            } else {
                uu5Var4.i0(1629815885);
                xhd xhdVarA2 = uhd.a(new ee0(1.0f, true, new ds()), xe8.D, uu5Var4, 6);
                int iHashCode2 = Long.hashCode(uu5Var4.U);
                scb scbVarM2 = uu5Var4.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var4, pr9Var);
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var);
                } else {
                    uu5Var4.w0();
                }
                tl8.P(e00Var, uu5Var4, xhdVarA2);
                tl8.P(e00Var2, uu5Var4, scbVarM2);
                tb2.x(iHashCode2, uu5Var4, e00Var3, uu5Var4);
                for (Iterator itP = b3.p(uu5Var4, sr9VarF1, e00Var4, -1239291651, listQ1); itP.hasNext(); itP = itP) {
                    uu5 uu5Var5 = uu5Var4;
                    r4h.b(f((iyc) itP.next()), null, 0L, null, qt.D(14), null, null, 0L, null, null, 0L, 0, false, 0, 0, null, a, uu5Var5, 24576, 12582912, 131054);
                    pr9Var = pr9Var;
                    z3 = z3;
                    uu5Var4 = uu5Var5;
                }
                uu5Var3 = uu5Var4;
                z2 = z3;
                sr9Var2 = pr9Var;
                z = true;
                lra.x(uu5Var3, z2, true, z2);
            }
            if (i > 0) {
                uu5Var3.i0(-917235525);
                uu5Var3.r(z2);
                strL = x7g.d(i);
            } else {
                strL = cg5.l(uu5Var3, -917234303, R.string.reaction_like, uu5Var3, z2);
            }
            uu5 uu5Var6 = uu5Var3;
            r4h.b(strL, null, j, null, 0L, null, iycVar != null ? po5.z : po5.x, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(sl8.a)).b.o, uu5Var6, 0, 0, 131002);
            uu5Var2 = uu5Var6;
            uu5Var2.r(z);
        } else {
            uu5Var2 = uu5Var4;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu(p7iVar, iycVar, i, sr9Var2, i2, (byte) 20);
        }
    }

    public static final String f(iyc iycVar) {
        iycVar.getClass();
        switch (iycVar.ordinal()) {
            case 0:
                return "👍";
            case 1:
                return "👎";
            case 2:
                return "❤️";
            case 3:
                return "😂";
            case 4:
                return "😮";
            case 5:
                return "👏";
            case 6:
                return "🫣";
            default:
                qp3.c();
                return null;
        }
    }
}
