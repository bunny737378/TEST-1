package defpackage;

import android.content.res.Configuration;
import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import java.util.Arrays;
import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d81 {
    public static final z3g a = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
    public static final jhd b = khd.b(3.0f);

    public static final void a(z71 z71Var, sbk sbkVar, s1b s1bVar, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        long j;
        z71 z71Var2 = z71Var;
        uu5 uu5Var2 = uu5Var;
        z71Var2.getClass();
        sbkVar.getClass();
        uu5Var2.k0(-1662536219);
        int i2 = i | (uu5Var2.g(z71Var2) ? 4 : 2) | (uu5Var2.g(sbkVar) ? 32 : 16) | (uu5Var2.g(s1bVar) ? 256 : 128) | 3072;
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            long jG = qf2.g(((pl8) uu5Var2.k(sl8.a)).a.r, uu5Var2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
            Set set = sk0.a;
            uj0 uj0Var = z71Var2.e;
            if (uj0Var == null || uj0Var.a <= 0) {
                uj0Var = null;
            }
            if (uj0Var == null) {
                uu5Var2.i0(-255593810);
                uu5Var2.r(false);
                j = jG;
            } else {
                uu5Var2.i0(-255593809);
                j = jG;
                ok0.c(z71Var2, uj0Var, sbkVar, j, s1bVar, uu5Var2, (i2 & 14) | ((i2 << 3) & 896) | ((i2 << 6) & 57344));
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            }
            c(z71Var2.a, z71Var2.d, sbkVar, j, uu5Var2, (i2 << 3) & 896);
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            z71Var2 = z71Var2;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 6, i, (Object) z71Var2, (Object) sbkVar, (Object) s1bVar, (Object) sr9Var2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(qb1 qb1Var, qq7 qq7Var, sbk sbkVar, uu5 uu5Var, int i) {
        int i2;
        String strB0;
        long jG;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        float f;
        int i3;
        pr9 pr9Var;
        za7 za7Var;
        boolean z;
        uu5 uu5Var2 = uu5Var;
        qb1Var.getClass();
        qq7Var.getClass();
        int i4 = qq7Var.b;
        w81 w81Var = qq7Var.a;
        boolean z2 = qq7Var.c;
        sbkVar.getClass();
        f6 f6Var = sbkVar.a;
        uu5Var2.k0(1939545340);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.g(qb1Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(qq7Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var2.g(sbkVar) : uu5Var2.i(sbkVar) ? 256 : 128;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            Locale locale = ((Configuration) uu5Var2.k(st.a)).getLocales().get(0);
            locale.getClass();
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = c81.z;
                uu5Var2.t0(objT);
            }
            gt5 gt5Var = (gt5) ((fu5) objT);
            gt5Var.getClass();
            String strH = h(qq7Var, sbkVar, locale, gt5Var);
            if (strH != null) {
                String strO = z6.o(sbkVar);
                float f2 = h9g.a;
                strB0 = edg.B0(strH, " · ", strO, false);
            } else {
                strB0 = (String) f6Var.p(Integer.valueOf(z2 ? R.string.achievement_earned : R.string.achievement_locked), new Object[0]);
            }
            long j = i4;
            String strR0 = ql2.R0(ze0.M0(new String[]{f6Var.p(Integer.valueOf(z6.j(w81Var)), new Object[0]), x7g.d(j), strB0}), z6.o(sbkVar), null, null, null, 62);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = b81.z;
                uu5Var2.t0(objT2);
            }
            String strH2 = h(qq7Var, sbkVar, locale, (gt5) ((fu5) objT2));
            if (z2) {
                uu5Var2.i0(-112725561);
                jG = ((hc2) uu5Var2.k(p6h.g)).f;
            } else {
                uu5Var2.i0(-112725012);
                jG = g(uu5Var2);
            }
            uu5Var2.r(false);
            long j2 = jG;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.j(ttf.f(pr9Var2, 1.0f), 56.0f, 0.0f, 2), 0.0f, 8.0f, 1);
            boolean zG = uu5Var2.g(strR0);
            Object objT3 = uu5Var2.T();
            if (zG || objT3 == jy1Var) {
                objT3 = new u6(strR0, (byte) 13);
                uu5Var2.t0(objT3);
            }
            sr9 sr9VarA = a8e.a(sr9VarH0, (gt5) objT3);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z3) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var5 = akd.y;
            tl8.P(e00Var5, uu5Var2, xhdVarA);
            e00 e00Var6 = akd.x;
            tl8.P(e00Var6, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var7 = akd.z;
            tl8.P(e00Var7, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var8 = akd.w;
            tl8.P(e00Var8, uu5Var2, sr9VarF0);
            if (z2) {
                uu5Var2.i0(-1178433286);
                e00Var = e00Var6;
                e00Var3 = e00Var8;
                e00Var4 = e00Var7;
                f = 1.0f;
                i3 = 0;
                pr9Var = pr9Var2;
                e00Var2 = e00Var5;
                z6.b(qq7Var.a, z6.h(qb1Var), 36.0f, null, uu5Var2, 384, 8);
                uu5Var2.r(false);
                za7Var = za7Var2;
                z = true;
            } else {
                e00Var = e00Var6;
                e00Var2 = e00Var5;
                e00Var3 = e00Var8;
                e00Var4 = e00Var7;
                f = 1.0f;
                i3 = 0;
                pr9Var = pr9Var2;
                uu5Var2.i0(-1178348532);
                wa9 wa9VarC = tn1.c(xe8.y, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var2, uu5Var2, wa9VarC);
                tl8.P(e00Var, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var4, uu5Var2);
                tl8.P(e00Var3, uu5Var2, sr9VarF1);
                w81 w81Var2 = w81.B;
                z6.b(w81Var2, null, 36.0f, null, uu5Var2, 438, 8);
                za7Var = za7Var2;
                rs6.a(uh7.Q(), null, ttf.p(pr9Var, 14.0f), wl2.c(0.55f, o7g.g0(w81Var2) << 32), uu5Var, 432, 0);
                uu5Var2 = uu5Var;
                z = true;
                uu5Var2.r(true);
                uu5Var2.r(false);
            }
            sr9 sr9VarH1 = leg.H0(new xj7(f, z), 12.0f, 0.0f, 2);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, i3);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarH1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, bo2VarA);
            tl8.P(e00Var, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var4, uu5Var2);
            tl8.P(e00Var3, uu5Var2, sr9VarF2);
            String str = (String) f6Var.p(Integer.valueOf(z6.j(w81Var)), new Object[i3]);
            zk4 zk4Var = sl8.a;
            pr9 pr9Var3 = pr9Var;
            r4h.b(str, null, j2, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 1572864, 0, 131002);
            uu5 uu5Var3 = uu5Var;
            if (z2) {
                uu5Var3.i0(-353384386);
                zz zzVarF = f(strH2 != null, uu5Var3);
                if (strH2 == null) {
                    strH2 = "";
                }
                String str2 = strH2;
                t5h t5hVar = ((pl8) uu5Var3.k(zk4Var)).b.l;
                long jG2 = g(uu5Var3);
                boolean zG2 = uu5Var3.g(zzVarF);
                Object objT4 = uu5Var3.T();
                if (zG2 || objT4 == jy1Var) {
                    objT4 = new cb(zzVarF, (byte) 8);
                    uu5Var3.t0(objT4);
                }
                r4h.b(str2, ick.Z(pr9Var3, (gt5) objT4), jG2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131064);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(-353063412);
                uu5Var3.r(false);
            }
            uu5Var3.r(true);
            r4h.b(x7g.d(j), null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var3.k(zk4Var)).b.j, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) qb1Var, (Object) qq7Var, (Object) sbkVar, i, (byte) 4);
        }
    }

    public static final void c(qb1 qb1Var, v2 v2Var, sbk sbkVar, long j, uu5 uu5Var, int i) {
        Integer numValueOf;
        pr9 pr9Var;
        uu5 uu5Var2 = uu5Var;
        qb1Var.getClass();
        v2Var.getClass();
        sbkVar.getClass();
        f6 f6Var = sbkVar.a;
        uu5Var2.k0(1908797646);
        int i2 = (i & 6) == 0 ? (uu5Var2.g(qb1Var) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(v2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var2.g(sbkVar) : uu5Var2.i(sbkVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.f(j) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarG0 = leg.G0(v76.w(dtk.g(ttf.f(leg.J0(pr9Var2, 0.0f, 12.0f, 0.0f, 0.0f, 13), 1.0f), a), j, qt.e), 16.0f, 12.0f);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            String str = (String) f6Var.p(Integer.valueOf(R.string.achievement_levels), new Object[0]);
            t5h t5hVar = ((pl8) uu5Var2.k(sl8.a)).b.h;
            po5 po5Var = po5.A;
            long j2 = ((hc2) uu5Var2.k(p6h.g)).f;
            sr9 sr9VarJ0 = leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 4.0f, 7);
            pr9 pr9Var3 = pr9Var2;
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new p60((byte) 25);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9VarJ0, false, (gt5) objT);
            int i3 = i2;
            r4h.b(str, sr9VarB, j2, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
            uu5Var2 = uu5Var;
            s6 s6Var = qb1Var.a;
            int i4 = z6.c;
            s6Var.getClass();
            switch (s6Var.ordinal()) {
                case 0:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_final_credits);
                    break;
                case 1:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_long_haul);
                    break;
                case 2:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_season_finale);
                    break;
                case 3:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_pilot_episode);
                    break;
                case 4:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_archive_reel);
                    break;
                case 5:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_full_palette);
                    break;
                case 6:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_atlas);
                    break;
                case 7:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_directors_cut);
                    break;
                case 8:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_familiar_face);
                    break;
                case 9:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_month_by_month);
                    break;
                case 10:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_double_feature);
                    break;
                case 11:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_day_one);
                    break;
                case 12:
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    numValueOf = null;
                    break;
                case 14:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_ticket_stubs);
                    break;
                case 15:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_remote_control);
                    break;
                case 16:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_running_time);
                    break;
                case 17:
                    numValueOf = Integer.valueOf(R.string.achievement_rule_scorecard);
                    break;
                default:
                    qp3.c();
                    return;
            }
            if (numValueOf == null) {
                uu5Var2.i0(-753812653);
            } else {
                uu5Var2.i0(-753812652);
                e(0, uu5Var2, (String) f6Var.p(Integer.valueOf(numValueOf.intValue()), new Object[0]));
            }
            uu5Var2.r(false);
            uu5Var2.i0(-855598453);
            int i5 = 0;
            for (Object obj : v2Var) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    bn1.b0();
                    throw null;
                }
                qq7 qq7Var = (qq7) obj;
                if (i5 > 0) {
                    uu5Var2.i0(-989137847);
                    pr9Var = pr9Var3;
                    jz1.l(leg.J0(pr9Var, 48.0f, 0.0f, 0.0f, 0.0f, 14), 0.0f, wl2.c(0.08f, ((pl8) uu5Var2.k(sl8.a)).a.q), uu5Var2, 6, 2);
                } else {
                    pr9Var = pr9Var3;
                    uu5Var2.i0(-598375331);
                }
                uu5Var2.r(false);
                b(qb1Var, qq7Var, sbkVar, uu5Var2, i3 & 910);
                i5 = i6;
                pr9Var3 = pr9Var;
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new p01(qb1Var, v2Var, sbkVar, j, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void d(nba nbaVar, sbk sbkVar, long j, boolean z, sr9 sr9Var, et5 et5Var, uu5 uu5Var, int i) {
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        Integer numValueOf;
        String quantityString;
        nba nbaVar2 = nbaVar;
        uu5 uu5Var2 = uu5Var;
        nbaVar2.getClass();
        sbkVar.getClass();
        f6 f6Var = sbkVar.a;
        sr9Var.getClass();
        uu5Var2.k0(-842893076);
        int i2 = i | (uu5Var2.g(nbaVar2) ? 4 : 2) | (uu5Var2.g(sbkVar) ? 32 : 16) | (uu5Var2.f(j) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192) | (uu5Var2.i(et5Var) ? 131072 : 65536);
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            sr9 sr9VarF0 = leg.F0(ttf.f(sr9Var, 1.0f), 16.0f);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new p60((byte) 23);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarB = a8e.b(sr9VarF0, true, (gt5) objT);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarB);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z5 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z5) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf2 = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            boolean z6 = nbaVar2 instanceof kba;
            if (z6) {
                z2 = z6;
                str = (String) f6Var.p(Integer.valueOf(R.string.achievement_next), new String[]{f6Var.p(Integer.valueOf(z6.j(((kba) nbaVar2).a)), new Object[0])});
            } else {
                z2 = z6;
                if (nbaVar2 instanceof mba) {
                    str = (String) f6Var.p(Integer.valueOf(R.string.achievement_top_level), new Object[0]);
                } else if (!(nbaVar2 instanceof lba)) {
                    qp3.c();
                    return;
                } else {
                    Long l = ((lba) nbaVar2).a;
                    str = l != null ? (String) f6Var.p(Integer.valueOf(R.string.achievement_back_earned_on), new String[]{f81.f(l.longValue())}) : (String) f6Var.p(Integer.valueOf(R.string.achievement_earned), new Object[0]);
                }
            }
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            String str2 = str;
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            zk4 zk4Var = sl8.a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.h;
            po5 po5Var = po5.A;
            long j2 = ((hc2) uu5Var2.k(p6h.g)).f;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(str2, new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), j2, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 1572864, 0, 131000);
            jw6 jw6VarB = dq4.i;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Rounded.KeyboardArrowUp", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarE = cg5.e(8.12f, 14.71f, 12.0f, 10.83f);
                q6bVarE.i(3.88f, 3.88f);
                q6bVarE.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                q6bVarE.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                q6bVarE.h(12.7f, 8.71f);
                q6bVarE.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                q6bVarE.h(6.7f, 13.3f);
                q6bVarE.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                q6bVarE.e(0.39f, 0.38f, 1.03f, 0.39f, 1.42f, 0.0f);
                q6bVarE.c();
                iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                dq4.i = jw6VarB;
            }
            long jG = g(uu5Var);
            boolean z7 = (i2 & 458752) == 131072;
            Object objT2 = uu5Var.T();
            if (z7 || objT2 == jy1Var) {
                objT2 = new qf(et5Var, (byte) 15);
                uu5Var.t0(objT2);
            }
            rs6.a(jw6VarB, null, ick.Z(pr9Var, (gt5) objT2), jG, uu5Var, 48, 0);
            uu5Var.r(true);
            t5h t5hVarA = t5h.a(((pl8) uu5Var.k(zk4Var)).b.k, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151);
            if (z2) {
                uu5Var.i0(-2003642775);
                kba kbaVar = (kba) nbaVar2;
                int i3 = kbaVar.c;
                Integer num = kbaVar.b;
                if (num != null) {
                    numValueOf = Integer.valueOf(i3 - num.intValue());
                    z4 = true;
                } else {
                    z4 = false;
                    numValueOf = null;
                }
                zz zzVarF = f(z4, uu5Var);
                sr9 sr9VarF = ttf.f(leg.J0(pr9Var, 0.0f, 6.0f, 0.0f, 0.0f, 13), 1.0f);
                boolean zG = uu5Var.g(zzVarF);
                Object objT3 = uu5Var.T();
                if (zG || objT3 == jy1Var) {
                    objT3 = new cb(zzVarF, (byte) 9);
                    uu5Var.t0(objT3);
                }
                sr9 sr9VarZ = ick.Z(sr9VarF, (gt5) objT3);
                xhd xhdVarA2 = uhd.a(jn4.g, xe8.D, uu5Var, 6);
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarZ);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, xhdVarA2);
                tl8.P(e00Var2, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF3);
                String strC = num != null ? z6.c(num.intValue(), i3, null, sbkVar) : null;
                if (strC == null) {
                    strC = "";
                }
                long jG2 = g(uu5Var);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                r4h.b(strC, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), jG2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 0, 0, 131064);
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    quantityString = ((Resources) sbkVar.b.t).getQuantityString(R.plurals.achievement_to_go, iIntValue, Arrays.copyOf(new String[]{x7g.d(iIntValue)}, 1));
                    quantityString.getClass();
                } else {
                    quantityString = null;
                }
                r4h.b(quantityString == null ? "" : quantityString, leg.J0(pr9Var, 12.0f, 0.0f, 0.0f, 0.0f, 14), g(uu5Var), null, 0L, null, null, 0L, null, new xyg(6), 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 48, 0, 130040);
                uu5Var.r(true);
                w81 w81Var = kbaVar.e;
                w81Var.getClass();
                long jK = ick.K(f81.i(w81Var), j, 3.0d, z) << 32;
                sr9 sr9VarH = ttf.h(ttf.f(leg.J0(pr9Var, 0.0f, 10.0f, 0.0f, 0.0f, 13), 1.0f), 6.0f);
                boolean zG2 = uu5Var.g(zzVarF);
                Object objT4 = uu5Var.T();
                if (zG2 || objT4 == jy1Var) {
                    objT4 = new cb(zzVarF, (byte) 10);
                    uu5Var.t0(objT4);
                }
                sr9 sr9VarZ2 = ick.Z(sr9VarH, (gt5) objT4);
                jhd jhdVar = b;
                sr9 sr9VarG = dtk.g(sr9VarZ2, jhdVar);
                long jC = wl2.c(0.1f, ((pl8) uu5Var.k(zk4Var)).a.q);
                dl6 dl6Var = qt.e;
                sr9 sr9VarW = v76.w(sr9VarG, jC, dl6Var);
                Object objT5 = uu5Var.T();
                if (objT5 == jy1Var) {
                    objT5 = new p60((byte) 24);
                    uu5Var.t0(objT5);
                }
                sr9 sr9VarA = a8e.a(sr9VarW, (gt5) objT5);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode4 = Long.hashCode(uu5Var.U);
                scb scbVarM4 = uu5Var.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarA);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var, uu5Var, wa9VarC);
                tl8.P(e00Var2, uu5Var, scbVarM4);
                tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
                tl8.P(e00Var4, uu5Var, sr9VarF4);
                Float f = kbaVar.d;
                tn1.a(0, uu5Var, v76.w(dtk.g(ttf.c(ttf.f(pr9Var, f != null ? f.floatValue() : 0.0f), 1.0f), jhdVar), jK, dl6Var));
                uu5Var.r(true);
                uu5Var.r(false);
                z3 = true;
                nbaVar2 = nbaVar;
                uu5Var2 = uu5Var;
            } else {
                if (nbaVar2 instanceof mba) {
                    uu5Var.i0(-2001766872);
                    int i4 = ((mba) nbaVar2).a;
                    r4h.b(z6.c(i4, i4, Integer.valueOf(R.plurals.achievement_count_levels), sbkVar), leg.J0(pr9Var, 0.0f, 6.0f, 0.0f, 0.0f, 13), g(uu5Var), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVarA, uu5Var, 48, 0, 131064);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    uu5Var2 = uu5Var;
                    if (!(nbaVar2 instanceof lba)) {
                        throw q8k.g(-1173013516, uu5Var2, false);
                    }
                    uu5Var2.i0(-1172942970);
                    uu5Var2.r(false);
                }
                z3 = true;
            }
            uu5Var2.r(z3);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a81(nbaVar2, sbkVar, j, z, sr9Var, et5Var, i);
        }
    }

    public static final void e(int i, uu5 uu5Var, String str) {
        byte b2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(247609802);
        int i2 = i | (uu5Var.g(str) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 8.0f, 5);
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.D, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
            rs6.a(cs4.J(), null, ttf.p(leg.J0(pr9Var, 0.0f, 1.0f, 0.0f, 0.0f, 13), 18.0f), g(uu5Var2), uu5Var2, 432, 0);
            b2 = 1;
            r4h.b(str, null, g(uu5Var2), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.k, uu5Var, i2 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i, b2);
        }
    }

    public static final zz f(boolean z, uu5 uu5Var) {
        return b00.b(z ? 1.0f : 0.0f, ayc.o0(150, 0, null, 6), "badge numbers", null, uu5Var, 3120, 20);
    }

    public static final long g(uu5 uu5Var) {
        hc2 hc2Var = (hc2) uu5Var.k(p6h.g);
        boolean z = hc2Var.l;
        long jY = ((long) rn3.Y(hc2Var.g)) & 4294967295L;
        if (!z) {
            jY = 4282664004L;
        }
        return jY << 32;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final String h(qq7 qq7Var, sbk sbkVar, Locale locale, gt5 gt5Var) {
        String str;
        String strG;
        Object objValueOf = Integer.valueOf(R.string.achievement_level_crossed);
        qq7Var.getClass();
        sbkVar.getClass();
        f6 f6Var = sbkVar.a;
        gt5Var.getClass();
        String str2 = null;
        if (!qq7Var.c) {
            return null;
        }
        qh3 qh3Var = qq7Var.e;
        if (qh3Var != null) {
            if (qh3Var instanceof ph3) {
                strG = ((ph3) qh3Var).a;
            } else if (qh3Var instanceof oh3) {
                oh3 oh3Var = (oh3) qh3Var;
                strG = (String) f6Var.p(objValueOf, new String[]{oh3Var.a, f6Var.p(Integer.valueOf(R.string.season_number_label), new Integer[]{Integer.valueOf(oh3Var.b)})});
            } else {
                if (!(qh3Var instanceof nh3)) {
                    qp3.c();
                    return null;
                }
                strG = ok0.g(((nh3) qh3Var).a, sbkVar, locale);
            }
            str2 = strG;
        }
        Long l = qq7Var.d;
        if (l == null || (str = (String) gt5Var.j(l)) == null) {
            return str2;
        }
        return (String) (str2 != null ? f6Var.p(objValueOf, new String[]{str2, str}) : f6Var.p(Integer.valueOf(R.string.achievement_back_earned_on), new String[]{str}));
    }
}
