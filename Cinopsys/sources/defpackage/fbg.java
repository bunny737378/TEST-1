package defpackage;

import com.cinopsys.movieshows.R;
import j$.time.DayOfWeek;
import j$.time.Month;
import j$.time.format.TextStyle;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fbg {
    public static final z3g a = new z3g(10.0f, 10.0f, 10.0f, 10.0f);
    public static final float b = 6.0f;

    public static final void a(String str, et5 et5Var, uu5 uu5Var, int i) {
        et5 et5Var2;
        uu5 uu5Var2;
        uu5Var.k0(714567799);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            ww.a(new bgd((byte) 26), et5Var2, null, ul8.N(-624705255, new bda(str, (byte) 25), uu5Var), uu5Var2, 3120, 4);
        } else {
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xz5(str, et5Var2, i, (byte) 5);
        }
    }

    public static final void b(long j, uu5 uu5Var, int i) {
        uu5Var.k0(480985173);
        int i2 = (uu5Var.f(j) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            tn1.a(0, uu5Var, v76.w(ttf.p(pr9.q, 14.0f), j, khd.b(4.0f)));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e11(j, i, (byte) 10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r12v19, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v56 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v3, types: [uu5] */
    /* JADX WARN: Type inference failed for: r67v0, types: [java.lang.Object, java.util.Map, tdb] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [int] */
    /* JADX WARN: Type inference failed for: r7v50 */
    public static final void c(tdb tdbVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        Integer numValueOf;
        int i2;
        Object obj;
        za7 za7Var;
        int i3;
        int i4;
        List list;
        jy1 jy1Var;
        ea8 ea8Var;
        ea8 ea8Var2;
        Locale locale;
        e4a e4aVar;
        int i5;
        boolean z;
        boolean z2;
        boolean z3;
        int i6;
        List list2;
        long j;
        long j2;
        float f;
        sr9 sr9VarD;
        ea8 ea8Var3;
        ?? r1;
        boolean z4;
        int i7;
        int i8;
        boolean z5;
        Object obj2;
        long j3;
        uu5 uu5Var3 = uu5Var;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        pr9 pr9Var = pr9.q;
        qg1 qg1Var = xe8.D;
        jy1 jy1Var2 = a13.a;
        za7 za7Var2 = ci7.l0;
        tdbVar.getClass();
        uu5Var3.k0(1055558700);
        int i9 = i | (uu5Var3.i(tdbVar) ? 4 : 2) | (uu5Var3.g(sr9Var) ? 32 : 16);
        if (uu5Var3.Y(i9 & 1, (i9 & 19) != 18)) {
            Object objT = uu5Var3.T();
            Object obj3 = objT;
            if (objT == jy1Var2) {
                gu3 gu3Var = gu3.a;
                ea8 ea8VarN = gu3.N();
                uu5Var3.t0(ea8VarN);
                obj3 = ea8VarN;
            }
            ea8 ea8Var4 = (ea8) obj3;
            boolean zG = uu5Var3.g(ea8Var4);
            Object objT2 = uu5Var3.T();
            Object obj4 = objT2;
            if (zG || objT2 == jy1Var2) {
                ea8 ea8Var5 = new ea8(ea8Var4.q.getYear(), ea8Var4.c());
                uu5Var3.t0(ea8Var5);
                obj4 = ea8Var5;
            }
            ea8 ea8Var6 = (ea8) obj4;
            boolean zG2 = uu5Var3.g(ea8Var6);
            Object objT3 = uu5Var3.T();
            Object obj5 = objT3;
            if (zG2 || objT3 == jy1Var2) {
                eu3.Companion.getClass();
                Integer numValueOf2 = Integer.valueOf(tl8.z(tl8.I(ea8Var6, 1, eu3.b), 1, eu3.a).q.getDayOfMonth());
                uu5Var3.t0(numValueOf2);
                obj5 = numValueOf2;
            }
            int iIntValue = ((Number) obj5).intValue();
            boolean zG3 = uu5Var3.g(ea8Var6);
            Object objT4 = uu5Var3.T();
            Object obj6 = objT4;
            if (zG3 || objT4 == jy1Var2) {
                Integer numValueOf3 = Integer.valueOf(ez1.C(ea8Var6.b()) - 1);
                uu5Var3.t0(numValueOf3);
                obj6 = numValueOf3;
            }
            int iIntValue2 = ((Number) obj6).intValue();
            ea8 ea8Var7 = ea8Var6;
            int i10 = ((iIntValue2 + iIntValue) + 6) / 7;
            boolean zG4 = uu5Var3.g(tdbVar);
            Object objT5 = uu5Var3.T();
            if (zG4 || objT5 == jy1Var2) {
                Iterator it = ((l2) tdbVar).d().iterator();
                if (it.hasNext()) {
                    ks9 ks9Var = (ks9) it.next();
                    numValueOf = Integer.valueOf(ks9Var.a + ks9Var.b);
                    while (it.hasNext()) {
                        ks9 ks9Var2 = (ks9) it.next();
                        int i11 = i10;
                        Integer numValueOf4 = Integer.valueOf(ks9Var2.a + ks9Var2.b);
                        if (numValueOf.compareTo(numValueOf4) < 0) {
                            numValueOf = numValueOf4;
                        }
                        i10 = i11;
                    }
                } else {
                    numValueOf = null;
                }
                i2 = i10;
                Integer numValueOf5 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0);
                uu5Var3.t0(numValueOf5);
                obj = numValueOf5;
            } else {
                i2 = i10;
                obj = objT5;
            }
            int iIntValue3 = ((Number) obj).intValue();
            gu3 gu3Var2 = gu3.a;
            hu huVar = hu.a;
            Locale locale2 = hu.b;
            zk4 zk4Var = sl8.a;
            int i12 = iIntValue;
            ea8 ea8Var8 = ea8Var4;
            long jC = wl2.c(0.08f, ((pl8) uu5Var3.k(zk4Var)).a.q);
            long j4 = ((pl8) uu5Var3.k(zk4Var)).a.a;
            Locale locale3 = locale2;
            List listO = bn1.O(new wl2(wl2.c(0.28f, j4)), new wl2(wl2.c(0.48f, j4)), new wl2(wl2.c(0.7f, j4)), new wl2(j4));
            long j5 = ((pl8) uu5Var3.k(zk4Var)).a.s;
            Object objT6 = uu5Var3.T();
            Object obj7 = objT6;
            if (objT6 == jy1Var2) {
                f4b f4bVarB = tl8.B(null);
                uu5Var3.t0(f4bVarB);
                obj7 = f4bVarB;
            }
            e4a e4aVar2 = (e4a) obj7;
            float f2 = b;
            bo2 bo2VarA = zn2.a(new ee0(f2, true, new ds()), xe8.G, uu5Var3, 6);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9Var);
            u03.d.getClass();
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var2);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, bo2VarA);
            tl8.P(e00Var3, uu5Var3, scbVarM);
            tb2.x(iHashCode, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF0);
            ee0 ee0Var = new ee0(f2, true, new ds());
            pr9 pr9Var2 = pr9Var;
            sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var2, 1.0f), 0.0f, 0.0f, 0.0f, 2.0f, 7);
            qg1 qg1Var2 = qg1Var;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var2, uu5Var3, 6);
            jy1 jy1Var3 = jy1Var2;
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarJ0);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(za7Var2);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, xhdVarA);
            tl8.P(e00Var3, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var2, uu5Var3);
            tl8.P(e00Var, uu5Var3, sr9VarF1);
            uu5Var3.i0(-2073752306);
            int i13 = 0;
            ?? r2 = uu5Var3;
            while (i13 < 7) {
                rg1 rg1Var = xe8.y;
                xj7 xj7Var = new xj7(1.0f, true);
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode3 = Long.hashCode(r2.U);
                scb scbVarM3 = r2.m();
                sr9 sr9VarF2 = v7h.f0(r2, xj7Var);
                u03.d.getClass();
                r2.m0();
                if (r2.T) {
                    r2.l(za7Var2);
                } else {
                    r2.w0();
                }
                tl8.P(e00Var4, r2, wa9VarC);
                tl8.P(e00Var3, r2, scbVarM3);
                tb2.x(iHashCode3, r2, e00Var2, r2);
                tl8.P(e00Var, r2, sr9VarF2);
                int i14 = i13 + 1;
                Locale locale4 = locale3;
                String displayName = DayOfWeek.of(i14).getDisplayName(TextStyle.SHORT_STANDALONE, locale4);
                displayName.getClass();
                r4h.b(displayName, null, j5, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) r2.k(sl8.a)).b.o, uu5Var, 0, 0, 131066);
                uu5 uu5Var4 = uu5Var;
                uu5Var4.r(true);
                listO = listO;
                pr9Var2 = pr9Var2;
                i13 = i14;
                jC = jC;
                e00Var = e00Var;
                e00Var2 = e00Var2;
                e00Var3 = e00Var3;
                e00Var4 = e00Var4;
                qg1Var2 = qg1Var2;
                jy1Var3 = jy1Var3;
                za7Var2 = za7Var2;
                ea8Var8 = ea8Var8;
                ea8Var7 = ea8Var7;
                i12 = i12;
                i2 = i2;
                locale3 = locale4;
                e4aVar2 = e4aVar2;
                r2 = uu5Var4;
            }
            e00 e00Var5 = e00Var;
            e00 e00Var6 = e00Var2;
            e00 e00Var7 = e00Var3;
            e00 e00Var8 = e00Var4;
            za7 za7Var3 = za7Var2;
            e4a e4aVar3 = e4aVar2;
            pr9 pr9Var3 = pr9Var2;
            qg1 qg1Var3 = qg1Var2;
            ea8 ea8Var9 = ea8Var8;
            ea8 ea8Var10 = ea8Var7;
            jy1 jy1Var4 = jy1Var3;
            int i15 = i12;
            long j6 = jC;
            Locale locale5 = locale3;
            long j7 = j5;
            boolean z6 = false;
            List list3 = listO;
            boolean z7 = true;
            r2.r(false);
            r2.r(true);
            r2.i0(-1181691044);
            int i16 = 0;
            int i17 = i2;
            while (i16 < i17) {
                ee0 ee0Var2 = new ee0(b, z7, new ds());
                pr9 pr9Var4 = pr9Var3;
                sr9 sr9VarF = ttf.f(pr9Var4, 1.0f);
                qg1 qg1Var4 = qg1Var3;
                xhd xhdVarA2 = uhd.a(ee0Var2, qg1Var4, r2, 6);
                int iHashCode4 = Long.hashCode(r2.U);
                scb scbVarM4 = r2.m();
                sr9 sr9VarF3 = v7h.f0(r2, sr9VarF);
                u03.d.getClass();
                r2.m0();
                if (r2.T) {
                    za7Var = za7Var3;
                    r2.l(za7Var);
                } else {
                    za7Var = za7Var3;
                    r2.w0();
                }
                e00 e00Var9 = e00Var8;
                tl8.P(e00Var9, r2, xhdVarA2);
                e00 e00Var10 = e00Var7;
                tl8.P(e00Var10, r2, scbVarM4);
                e00 e00Var11 = e00Var6;
                tb2.x(iHashCode4, r2, e00Var11, r2);
                e00 e00Var12 = e00Var5;
                tl8.P(e00Var12, r2, sr9VarF3);
                r2.i0(-238471309);
                ?? r0 = z7;
                for (?? r7 = z6; r7 < 7; r7++) {
                    int i18 = ((i16 * 7) + r7) - iIntValue2;
                    int i19 = i18 + 1;
                    if (r0 <= i19) {
                        int i20 = i15;
                        if (i19 <= i20) {
                            r2.i0(-876286354);
                            eu3.Companion.getClass();
                            i3 = i20;
                            ea8 ea8Var11 = ea8Var10;
                            ea8 ea8VarI = tl8.I(ea8Var11, i18, eu3.a);
                            ea8Var = ea8Var9;
                            boolean zEquals = ea8VarI.equals(ea8Var);
                            boolean z8 = ea8VarI.compareTo(ea8Var) < 0;
                            ea8Var2 = ea8Var11;
                            ks9 ks9Var3 = (ks9) tdbVar.get(ea8VarI);
                            int i21 = ks9Var3 != null ? ks9Var3.b + ks9Var3.a : 0;
                            boolean z9 = i21 > 0 || z8;
                            if (i21 <= 0) {
                                z3 = z9;
                                i6 = i16;
                                i4 = i17;
                                qg1Var4 = qg1Var4;
                                list2 = list3;
                                j = z8 ? j6 : 0L;
                            } else if (i21 <= 0 || iIntValue3 <= 0) {
                                z3 = z9;
                                i6 = i16;
                                i4 = i17;
                                qg1Var4 = qg1Var4;
                                list2 = list3;
                            } else {
                                z3 = z9;
                                if (i21 <= iIntValue3 / 4) {
                                    list2 = list3;
                                    i6 = i16;
                                    i4 = i17;
                                    j3 = ((wl2) list2.get(0)).a;
                                } else {
                                    i6 = i16;
                                    i4 = i17;
                                    list2 = list3;
                                    if (i21 <= iIntValue3 / 2) {
                                        j3 = ((wl2) list2.get(1)).a;
                                    } else if (i21 <= (iIntValue3 * 3) / 4) {
                                        qg1Var4 = qg1Var4;
                                        j = ((wl2) list2.get(2)).a;
                                    } else {
                                        j3 = ((wl2) list2.get(3)).a;
                                        j = j3;
                                    }
                                }
                                j = j3;
                            }
                            if (zEquals) {
                                i5 = i6;
                                list = list2;
                                sr9VarD = ual.d(pr9Var4, 1.75f, -4294967296L, a);
                                j2 = j6;
                                f = 1.0f;
                            } else {
                                i5 = i6;
                                list = list2;
                                if (z3) {
                                    j2 = j6;
                                    f = 1.0f;
                                    sr9VarD = pr9Var4;
                                } else {
                                    j2 = j6;
                                    f = 1.0f;
                                    sr9VarD = ual.d(pr9Var4, 1.0f, j2, a);
                                }
                            }
                            boolean z10 = zEquals || z8;
                            j6 = j2;
                            if (f <= 0.0d) {
                                h17.a("invalid weight; must be greater than zero");
                            }
                            sr9 sr9VarF4 = d26.f(f, new xj7(f > Float.MAX_VALUE ? Float.MAX_VALUE : f, true), false);
                            wa9 wa9VarC2 = tn1.c(xe8.u, false);
                            long j8 = j;
                            int iHashCode5 = Long.hashCode(r2.U);
                            scb scbVarM5 = r2.m();
                            sr9 sr9VarF5 = v7h.f0(r2, sr9VarF4);
                            u03.d.getClass();
                            r2.m0();
                            if (r2.T) {
                                r2.l(za7Var);
                            } else {
                                r2.w0();
                            }
                            tl8.P(e00Var9, r2, wa9VarC2);
                            tl8.P(e00Var10, r2, scbVarM5);
                            tb2.x(iHashCode5, r2, e00Var11, r2);
                            tl8.P(e00Var12, r2, sr9VarF5);
                            r2.i0(446459498);
                            sr9 sr9VarK = v76.w(ttf.d(pr9Var4, 1.0f), j8, a).K(sr9VarD);
                            if (z10) {
                                r2.i0(-49862295);
                                ea8Var3 = ea8VarI;
                                boolean zI = r2.i(ea8Var3);
                                Object objT7 = r2.T();
                                if (zI) {
                                    jy1Var = jy1Var4;
                                } else {
                                    jy1Var = jy1Var4;
                                    if (objT7 != jy1Var) {
                                        e4aVar = e4aVar3;
                                        obj2 = objT7;
                                    }
                                    sr9VarK = ayc.q(sr9VarK, false, null, null, (et5) obj2, 15);
                                    r1 = 0;
                                    r2.r(false);
                                }
                                e4aVar = e4aVar3;
                                ghe gheVar = new ghe(ea8Var3, e4aVar, (byte) 21);
                                r2.t0(gheVar);
                                obj2 = gheVar;
                                sr9VarK = ayc.q(sr9VarK, false, null, null, (et5) obj2, 15);
                                r1 = 0;
                                r2.r(false);
                            } else {
                                ea8Var3 = ea8VarI;
                                jy1Var = jy1Var4;
                                e4aVar = e4aVar3;
                                r1 = 0;
                                r2.i0(-49707481);
                                r2.r(false);
                            }
                            sr9 sr9Var2 = sr9VarK;
                            r2.r(r1);
                            tn1.a(r1, r2, sr9Var2);
                            if (e77.i((ea8) e4aVar.getValue(), ea8Var3)) {
                                r2.i0(955763563);
                                ks9 ks9Var4 = (ks9) tdbVar.get(ea8Var3);
                                pu3 pu3VarB = ea8Var3.b();
                                pu3VarB.getClass();
                                DayOfWeek dayOfWeekOf = DayOfWeek.of(pu3VarB.ordinal() + 1);
                                dayOfWeekOf.getClass();
                                Locale locale6 = locale5;
                                String displayName2 = dayOfWeekOf.getDisplayName(TextStyle.FULL, locale6);
                                zr9 zr9VarC = ea8Var3.c();
                                zr9VarC.getClass();
                                Month monthOf = Month.of(ck7.D(zr9VarC));
                                monthOf.getClass();
                                String displayName3 = monthOf.getDisplayName(TextStyle.SHORT, locale6);
                                if (ks9Var4 != null) {
                                    i8 = ks9Var4.a;
                                    i7 = ks9Var4.b;
                                } else {
                                    i7 = 0;
                                    i8 = 0;
                                }
                                locale = locale6;
                                r2.i0(933144264);
                                StringBuilder sb = new StringBuilder(displayName2 + ", " + ea8Var3.q.getDayOfMonth() + " " + displayName3);
                                if (i8 > 0 || i7 > 0) {
                                    sb.append("  •  ");
                                }
                                if (i8 > 0) {
                                    r2.i0(511617541);
                                    sb.append(ual.V(R.plurals.streak_episode_count, i8, new Object[]{Integer.valueOf(i8)}, r2));
                                    z5 = false;
                                } else {
                                    z5 = false;
                                    r2.i0(-1319648531);
                                }
                                r2.r(z5);
                                if (i7 > 0) {
                                    r2.i0(-1319619360);
                                    if (i8 > 0) {
                                        sb.append(", ");
                                    }
                                    sb.append(ual.V(R.plurals.streak_movie_count, i7, new Object[]{Integer.valueOf(i7)}, r2));
                                    z4 = false;
                                    r2.r(false);
                                } else {
                                    z4 = false;
                                    r2.i0(-1319483859);
                                    r2.r(false);
                                }
                                String string = sb.toString();
                                r2.r(z4);
                                Object objT8 = r2.T();
                                Object obj8 = objT8;
                                if (objT8 == jy1Var) {
                                    t7g t7gVar = new t7g(e4aVar, (byte) 4);
                                    r2.t0(t7gVar);
                                    obj8 = t7gVar;
                                }
                                a(string, (et5) obj8, r2, 48);
                                r2.r(z4);
                            } else {
                                locale = locale5;
                                z4 = false;
                                r2.i0(956016306);
                                r2.r(false);
                            }
                            r2.r(true);
                            r2.r(z4);
                            z2 = z4;
                            z = true;
                        } else {
                            i3 = i20;
                        }
                        jy1Var4 = jy1Var;
                        z6 = z2;
                        e4aVar3 = e4aVar;
                        r0 = z;
                        ea8Var9 = ea8Var;
                        i15 = i3;
                        i16 = i5;
                        list3 = list;
                        locale5 = locale;
                        j7 = j7;
                        i17 = i4;
                        qg1Var4 = qg1Var4;
                        ea8Var10 = ea8Var2;
                    } else {
                        i3 = i15;
                    }
                    i4 = i17;
                    qg1Var4 = qg1Var4;
                    list = list3;
                    jy1Var = jy1Var4;
                    ea8Var = ea8Var9;
                    ea8Var2 = ea8Var10;
                    locale = locale5;
                    e4aVar = e4aVar3;
                    i5 = i16;
                    r2.i0(-876449755);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    z = true;
                    z2 = false;
                    tn1.a(0, r2, d26.f(1.0f, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), false));
                    r2.r(false);
                    jy1Var4 = jy1Var;
                    z6 = z2;
                    e4aVar3 = e4aVar;
                    r0 = z;
                    ea8Var9 = ea8Var;
                    i15 = i3;
                    i16 = i5;
                    list3 = list;
                    locale5 = locale;
                    j7 = j7;
                    i17 = i4;
                    qg1Var4 = qg1Var4;
                    ea8Var10 = ea8Var2;
                }
                long j9 = j7;
                List list4 = list3;
                boolean z11 = z6;
                int i22 = i16;
                ?? r12 = r0;
                r2.r(z11);
                r2.r(r12);
                int i23 = i22 + 1;
                pr9Var3 = pr9Var4;
                e00Var7 = e00Var10;
                e00Var5 = e00Var12;
                e00Var6 = e00Var11;
                za7Var3 = za7Var;
                e00Var8 = e00Var9;
                z7 = r12 == true ? 1 : 0;
                list3 = list4;
                qg1Var3 = qg1Var4;
                i16 = i23;
                z6 = z11;
                j7 = j9;
            }
            boolean z12 = z7 ? 1 : 0;
            long j10 = j7;
            List list5 = list3;
            e00 e00Var13 = e00Var5;
            e00 e00Var14 = e00Var6;
            e00 e00Var15 = e00Var7;
            e00 e00Var16 = e00Var8;
            za7 za7Var4 = za7Var3;
            r2.r(z6);
            ee0 ee0Var3 = new ee0(4.0f, z12, new cc(xe8.I, z12 ? (byte) 1 : (byte) 0));
            qg1 qg1Var5 = xe8.E;
            sr9 sr9VarJ1 = leg.J0(ttf.f(pr9Var3, 1.0f), 0.0f, 4.0f, 0.0f, 0.0f, 13);
            xhd xhdVarA3 = uhd.a(ee0Var3, qg1Var5, r2, 54);
            int iHashCode6 = Long.hashCode(r2.U);
            scb scbVarM6 = r2.m();
            sr9 sr9VarF6 = v7h.f0(r2, sr9VarJ1);
            u03.d.getClass();
            r2.m0();
            if (r2.T) {
                r2.l(za7Var4);
            } else {
                r2.w0();
            }
            tl8.P(e00Var16, r2, xhdVarA3);
            tl8.P(e00Var15, r2, scbVarM6);
            tb2.x(iHashCode6, r2, e00Var14, r2);
            tl8.P(e00Var13, r2, sr9VarF6);
            r4h.b("0", null, j10, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) r2.k(sl8.a)).b.o, uu5Var, 6, 0, 131066);
            b(j6, uu5Var, 0);
            uu5Var.i0(476813175);
            Iterator it2 = list5.iterator();
            while (it2.hasNext()) {
                b(((wl2) it2.next()).a, uu5Var, 0);
            }
            uu5Var.r(false);
            r4h.b(String.valueOf(iIntValue3), null, j10, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.o, uu5Var, 0, 0, 131066);
            uu5 uu5Var5 = uu5Var;
            uu5Var5.r(true);
            uu5Var5.r(true);
            uu5Var2 = uu5Var5;
        } else {
            uu5Var3.b0();
            uu5Var2 = uu5Var3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(tdbVar, sr9Var, i, (byte) 19);
        }
    }
}
