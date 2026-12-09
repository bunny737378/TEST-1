package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k08 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ k08(et5 et5Var, qt5 qt5Var, byte b) {
        this.q = b;
        this.u = et5Var;
        this.t = qt5Var;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x015f  */
    /* JADX WARN: Code duplicated, block: B:69:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:91:0x0258  */
    private final Object a(Object obj, Object obj2, Object obj3) {
        String strConcat;
        String str;
        String strConcat2;
        String strN;
        teb tebVar = (teb) this.t;
        Context context = (Context) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((wi5) obj).getClass();
        byte b = 1;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            rzf rzfVar = tebVar.m;
            String strA = rzf.a(rzfVar.a);
            String strConcat3 = strA != null ? "https://twitter.com/".concat(cj2.g(1, strA)) : null;
            jy1 jy1Var = a13.a;
            if (strConcat3 == null) {
                uu5Var.i0(117495200);
                uu5Var.r(false);
            } else {
                uu5Var.i0(117495201);
                String strD0 = ual.d0(R.string.cd_twitter, uu5Var);
                boolean zI = uu5Var.i(context) | uu5Var.g(strConcat3);
                Object objT = uu5Var.T();
                if (zI || objT == jy1Var) {
                    objT = new tj7(context, strConcat3, b);
                    uu5Var.t0(objT);
                }
                vbb.R(R.drawable.ic_twitter, strD0, (et5) objT, null, 0L, uu5Var, 0, 24);
                uu5Var.r(false);
            }
            String strA2 = rzf.a(rzfVar.b);
            String strConcat4 = strA2 != null ? "https://instagram.com/".concat(cj2.g(1, strA2)) : null;
            if (strConcat4 == null) {
                uu5Var.i0(117660988);
                uu5Var.r(false);
            } else {
                uu5Var.i0(117660989);
                String strD1 = ual.d0(R.string.cd_instagram, uu5Var);
                boolean zI2 = uu5Var.i(context) | uu5Var.g(strConcat4);
                Object objT2 = uu5Var.T();
                if (zI2 || objT2 == jy1Var) {
                    objT2 = new tj7(context, strConcat4, (byte) 2);
                    uu5Var.t0(objT2);
                }
                vbb.R(R.drawable.ic_instagram, strD1, (et5) objT2, null, 0L, uu5Var, 0, 24);
                uu5Var.r(false);
            }
            String strA3 = rzf.a(rzfVar.c);
            String strConcat5 = strA3 != null ? "https://www.facebook.com/".concat(cj2.g(1, strA3)) : null;
            if (strConcat5 == null) {
                uu5Var.i0(117829566);
                uu5Var.r(false);
            } else {
                uu5Var.i0(117829567);
                String strD2 = ual.d0(R.string.cd_facebook, uu5Var);
                boolean zI3 = uu5Var.i(context) | uu5Var.g(strConcat5);
                Object objT3 = uu5Var.T();
                if (zI3 || objT3 == jy1Var) {
                    objT3 = new tj7(context, strConcat5, (byte) 3);
                    uu5Var.t0(objT3);
                }
                vbb.R(R.drawable.ic_facebook, strD2, (et5) objT3, null, 0L, uu5Var, 0, 24);
                uu5Var.r(false);
            }
            String strA4 = rzf.a(rzfVar.e);
            if (strA4 != null) {
                String strF1 = xcg.f1(strA4, "@");
                if (strF1.length() <= 0) {
                    strF1 = null;
                }
                if (strF1 != null) {
                    strConcat = "https://www.tiktok.com/@".concat(cj2.g(1, strF1));
                } else {
                    strConcat = null;
                }
            } else {
                strConcat = null;
            }
            if (strConcat == null) {
                uu5Var.i0(117994114);
                uu5Var.r(false);
                str = "@";
            } else {
                uu5Var.i0(117994115);
                String strD3 = ual.d0(R.string.cd_tiktok, uu5Var);
                boolean zI4 = uu5Var.i(context) | uu5Var.g(strConcat);
                Object objT4 = uu5Var.T();
                if (zI4 || objT4 == jy1Var) {
                    objT4 = new tj7(context, strConcat, (byte) 4);
                    uu5Var.t0(objT4);
                }
                str = "@";
                vbb.R(R.drawable.ic_tiktok, strD3, (et5) objT4, null, 0L, uu5Var, 0, 24);
                uu5Var.r(false);
            }
            String strA5 = rzf.a(rzfVar.f);
            if (strA5 != null) {
                String strF2 = xcg.f1(strA5, str);
                if (strF2.length() <= 0) {
                    strF2 = null;
                }
                if (strF2 != null) {
                    strConcat2 = (strF2.length() == 24 && edg.E0(strF2, "UC", false)) ? "https://www.youtube.com/channel/".concat(cj2.g(1, strF2)) : "https://www.youtube.com/@".concat(cj2.g(1, strF2));
                } else {
                    strConcat2 = null;
                }
            } else {
                strConcat2 = null;
            }
            if (strConcat2 == null) {
                uu5Var.i0(118155872);
                uu5Var.r(false);
            } else {
                uu5Var.i0(118155873);
                String strD4 = ual.d0(R.string.cd_youtube, uu5Var);
                boolean zI5 = uu5Var.i(context) | uu5Var.g(strConcat2);
                Object objT5 = uu5Var.T();
                if (zI5 || objT5 == jy1Var) {
                    objT5 = new tj7(context, strConcat2, (byte) 5);
                    uu5Var.t0(objT5);
                }
                vbb.R(R.drawable.ic_youtube, strD4, (et5) objT5, null, 0L, uu5Var, 0, 24);
                uu5Var.r(false);
            }
            String strA6 = rzf.a(rzfVar.d);
            if (strA6 != null) {
                String strA7 = rzf.a(rzfVar.h);
                if (strA7 != null) {
                    for (int i = 0; i < strA7.length(); i++) {
                        char cCharAt = strA7.charAt(i);
                        if (!Character.isLetter(cCharAt) && cCharAt != '-') {
                            strA7 = null;
                            break;
                        }
                    }
                    if (strA7 == null) {
                        strA7 = "en";
                    }
                } else {
                    strA7 = "en";
                }
                strN = cg5.n("https://", strA7, ".wikipedia.org/wiki/", cj2.g(1, strA6));
            } else {
                strN = null;
            }
            if (strN == null) {
                uu5Var.i0(118321660);
                uu5Var.r(false);
            } else {
                uu5Var.i0(118321661);
                String strD5 = ual.d0(R.string.cd_wikipedia, uu5Var);
                boolean zI6 = uu5Var.i(context) | uu5Var.g(strN);
                Object objT6 = uu5Var.T();
                if (zI6 || objT6 == jy1Var) {
                    objT6 = new tj7(context, strN, (byte) 6);
                    uu5Var.t0(objT6);
                }
                vbb.R(R.drawable.ic_wikipedia, strD5, (et5) objT6, null, 0L, uu5Var, 0, 24);
                uu5Var.r(false);
            }
            String strA8 = rzf.a(rzfVar.g);
            String strConcat6 = strA8 != null ? "https://www.wikidata.org/wiki/".concat(cj2.g(1, strA8)) : null;
            if (strConcat6 == null) {
                uu5Var.i0(118490238);
                uu5Var.r(false);
            } else {
                uu5Var.i0(118490239);
                String strD6 = ual.d0(R.string.cd_wikidata, uu5Var);
                boolean zI7 = uu5Var.i(context) | uu5Var.g(strConcat6);
                Object objT7 = uu5Var.T();
                if (zI7 || objT7 == jy1Var) {
                    objT7 = new tj7(context, strConcat6, (byte) 7);
                    uu5Var.t0(objT7);
                }
                vbb.R(R.drawable.ic_wikidata, strD6, (et5) objT7, null, 0L, uu5Var, 0, 24);
                uu5Var.r(false);
            }
            String strF = dbb.F(tebVar);
            if (strF == null) {
                uu5Var.i0(118658134);
                uu5Var.r(false);
            } else {
                uu5Var.i0(118658135);
                String strD7 = ual.d0(R.string.cd_imdb, uu5Var);
                boolean zI8 = uu5Var.i(context) | uu5Var.g(strF);
                Object objT8 = uu5Var.T();
                if (zI8 || objT8 == jy1Var) {
                    objT8 = new tj7(context, strF, (byte) 8);
                    uu5Var.t0(objT8);
                }
                vbb.R(R.drawable.ic_imdb, strD7, (et5) objT8, null, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), uu5Var, 24576, 8);
                uu5Var.r(false);
            }
            Integer numO = dbb.O(tebVar);
            if (numO == null) {
                uu5Var.i0(118987478);
                uu5Var.r(false);
            } else {
                uu5Var.i0(118987479);
                int iIntValue2 = numO.intValue();
                String strD8 = ual.d0(R.string.cd_tmdb, uu5Var);
                boolean zI9 = uu5Var.i(context) | uu5Var.e(iIntValue2);
                Object objT9 = uu5Var.T();
                if (zI9 || objT9 == jy1Var) {
                    objT9 = new yf2(context, iIntValue2, b);
                    uu5Var.t0(objT9);
                }
                vbb.R(R.drawable.ic_tmdb, strD8, (et5) objT9, null, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), uu5Var, 24576, 8);
                uu5Var.r(false);
            }
            String str2 = tebVar.h;
            if (str2 == null) {
                uu5Var.i0(119316915);
                uu5Var.r(false);
            } else {
                uu5Var.i0(119316916);
                String strD9 = ual.d0(R.string.cd_website, uu5Var);
                boolean zI10 = uu5Var.i(context) | uu5Var.g(str2);
                Object objT10 = uu5Var.T();
                if (zI10 || objT10 == jy1Var) {
                    objT10 = new tj7(context, str2, (byte) 9);
                    uu5Var.t0(objT10);
                }
                vbb.R(R.drawable.ic_web, strD9, (et5) objT10, null, 0L, uu5Var, 0, 24);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        final ltc ltcVar = (ltc) this.t;
        final ut5 ut5Var = (ut5) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((do2) obj).getClass();
        final byte b = 1;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xe8 xe8Var = jn4.g;
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(xe8Var, qg1Var, uu5Var, 54);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            rs6.a(a7e.T0(), null, ttf.p(pr9Var, 24.0f), ((hc2) uu5Var.k(p6h.g)).i, uu5Var, 432, 0);
            final byte b2 = 0;
            r4h.b(String.valueOf(ltcVar.a), null, akd.n(uu5Var).q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).f, uu5Var, 1572864, 0, 131002);
            uu5Var.r(true);
            r4h.b(ez1.H(ltcVar.b, 0, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, 0, 0, 131066);
            uu5 uu5Var2 = uu5Var;
            b3.t(uu5Var2, true, pr9Var, 20.0f, uu5Var2);
            final byte b3 = 3;
            if (ltcVar.g) {
                uu5Var2.i0(1703211251);
                for (int i = 0; i < 4; i++) {
                    vbb.Q(0, uu5Var2, null);
                    if (i < 3) {
                        bvc.p(12.0f, 74458290, uu5Var2, uu5Var2, pr9Var);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(74543819);
                        uu5Var2.r(false);
                    }
                }
                uu5Var2.r(false);
            } else if (ltcVar.h != null) {
                uu5Var2.i0(1703498528);
                r4h.b(ual.d0(R.string.rating_breakdown_error, uu5Var2), null, akd.n(uu5Var2).w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).k, uu5Var2, 0, 0, 131066);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1703785619);
                String strD0 = ual.d0(R.string.filter_movies, uu5Var2);
                int i2 = ltcVar.c;
                int iB = ltcVar.b();
                boolean z2 = ltcVar.c > 0;
                boolean zG = uu5Var2.g(ut5Var) | uu5Var2.g(ltcVar);
                Object objT = uu5Var2.T();
                jy1 jy1Var = a13.a;
                if (zG || objT == jy1Var) {
                    objT = new et5() { // from class: mtc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b2;
                            woi woiVar = woi.a;
                            ltc ltcVar2 = ltcVar;
                            ut5 ut5Var2 = ut5Var;
                            switch (b4) {
                                case 0:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.u);
                                    break;
                                case 1:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.v);
                                    break;
                                case 2:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.w);
                                    break;
                                default:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.x);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT);
                }
                vbb.b(strD0, i2, iB, z2, (et5) objT, null, uu5Var2, 0);
                String strL = fk2.l(12.0f, R.string.filter_shows, uu5Var2, uu5Var2, pr9Var);
                int i3 = ltcVar.d;
                int iB2 = ltcVar.b();
                boolean z3 = ltcVar.d > 0;
                boolean zG2 = uu5Var2.g(ut5Var) | uu5Var2.g(ltcVar);
                Object objT2 = uu5Var2.T();
                if (zG2 || objT2 == jy1Var) {
                    objT2 = new et5() { // from class: mtc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b;
                            woi woiVar = woi.a;
                            ltc ltcVar2 = ltcVar;
                            ut5 ut5Var2 = ut5Var;
                            switch (b4) {
                                case 0:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.u);
                                    break;
                                case 1:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.v);
                                    break;
                                case 2:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.w);
                                    break;
                                default:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.x);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT2);
                }
                vbb.b(strL, i3, iB2, z3, (et5) objT2, null, uu5Var2, 0);
                String strL2 = fk2.l(12.0f, R.string.filter_seasons, uu5Var2, uu5Var2, pr9Var);
                int i4 = ltcVar.e;
                int iB3 = ltcVar.b();
                boolean z4 = ltcVar.e > 0;
                boolean zG3 = uu5Var2.g(ut5Var) | uu5Var2.g(ltcVar);
                Object objT3 = uu5Var2.T();
                if (zG3 || objT3 == jy1Var) {
                    final byte b4 = 2;
                    objT3 = new et5() { // from class: mtc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b5 = b4;
                            woi woiVar = woi.a;
                            ltc ltcVar2 = ltcVar;
                            ut5 ut5Var2 = ut5Var;
                            switch (b5) {
                                case 0:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.u);
                                    break;
                                case 1:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.v);
                                    break;
                                case 2:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.w);
                                    break;
                                default:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.x);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT3);
                }
                vbb.b(strL2, i4, iB3, z4, (et5) objT3, null, uu5Var2, 0);
                String strL3 = fk2.l(12.0f, R.string.filter_episodes, uu5Var2, uu5Var2, pr9Var);
                int i5 = ltcVar.f;
                int iB4 = ltcVar.b();
                boolean z5 = ltcVar.f > 0;
                boolean zG4 = uu5Var2.g(ut5Var) | uu5Var2.g(ltcVar);
                Object objT4 = uu5Var2.T();
                if (zG4 || objT4 == jy1Var) {
                    objT4 = new et5() { // from class: mtc
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b5 = b3;
                            woi woiVar = woi.a;
                            ltc ltcVar2 = ltcVar;
                            ut5 ut5Var2 = ut5Var;
                            switch (b5) {
                                case 0:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.u);
                                    break;
                                case 1:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.v);
                                    break;
                                case 2:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.w);
                                    break;
                                default:
                                    ut5Var2.p(Integer.valueOf(ltcVar2.a), lrc.x);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT4);
                }
                vbb.b(strL3, i5, iB4, z5, (et5) objT4, null, uu5Var2, 0);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Object e(Object obj, Object obj2, Object obj3) {
        o37 o37VarE;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        pr9 pr9Var = pr9.q;
        List list = (List) this.t;
        et5 et5Var = (et5) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        et5 et5Var2 = ci7.l0;
        ((u20) obj).getClass();
        int i = 0;
        boolean z = true;
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            sr9 sr9VarJ0 = leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, bo2VarA);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            Iterator itP = b3.p(uu5Var, sr9VarF0, e00Var, -290264248, list);
            while (itP.hasNext()) {
                String str = (String) itP.next();
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var, i);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var2);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, xhdVarA);
                tl8.P(e00Var3, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var, uu5Var, sr9VarF1);
                String strW0 = vbb.w0(str, uu5Var);
                egc egcVar = sl8.a;
                et5 et5Var3 = et5Var2;
                e00 e00Var5 = e00Var;
                uu5 uu5Var2 = uu5Var;
                r4h.b(strW0, new xj7(1.0f, true), ((pl8) uu5Var.k(egcVar)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(egcVar)).b.k, uu5Var2, 0, 0, 131064);
                str.getClass();
                gu3 gu3Var = gu3.a;
                String strJ = null;
                if (!gu3.s(str) && !gu3.p(str) && (o37VarE = gu3.E(str)) != null) {
                    strJ = gu3.j(o37VarE, gu3.c ? "HH:mm" : gu3.u("h:mm a", "hmm"));
                }
                if (strJ == null) {
                    strJ = "";
                }
                r4h.b(strJ, null, ((pl8) uu5Var2.k(egcVar)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var2.k(egcVar)).b.k, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var2, 0, 0, 131066);
                uu5Var2.r(true);
                et5Var2 = et5Var3;
                uu5Var = uu5Var2;
                i = 0;
                z = true;
                e00Var = e00Var5;
            }
            uu5 uu5Var3 = uu5Var;
            boolean z2 = i;
            boolean z3 = z;
            uu5Var3.r(z2);
            String strD0 = ual.d0(R.string.stats_rewatches_open, uu5Var3);
            jw6 jw6VarB = wj7.g;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("AutoMirrored.Rounded.OpenInNew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(18.0f, 19.0f);
                q6bVar.f(6.0f);
                q6bVar.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                q6bVar.n(6.0f);
                q6bVar.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                q6bVar.g(5.0f);
                q6bVar.e(0.55f, 0.0f, 1.0f, -0.45f, 1.0f, -1.0f);
                q6bVar.m(-0.45f, -1.0f, -1.0f, -1.0f);
                q6bVar.f(5.0f);
                q6bVar.e(-1.11f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                q6bVar.o(14.0f);
                q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVar.g(14.0f);
                q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVar.o(-6.0f);
                q6bVar.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                q6bVar.m(-1.0f, 0.45f, -1.0f, 1.0f);
                q6bVar.o(5.0f);
                q6bVar.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                q6bVar.c();
                q6bVar.j(14.0f, 4.0f);
                q6bVar.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                q6bVar.g(2.59f);
                q6bVar.i(-9.13f, 9.13f);
                q6bVar.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                q6bVar.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                q6bVar.h(19.0f, 6.41f);
                q6bVar.n(9.0f);
                q6bVar.e(0.0f, 0.55f, 0.45f, 1.0f, 1.0f, 1.0f);
                q6bVar.m(1.0f, -0.45f, 1.0f, -1.0f);
                q6bVar.n(4.0f);
                q6bVar.e(0.0f, -0.55f, -0.45f, -1.0f, -1.0f, -1.0f);
                q6bVar.g(-5.0f);
                q6bVar.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, z2 ? 1 : 0, h1gVar);
                jw6VarB = iw6Var.b();
                wj7.g = jw6VarB;
            }
            qf2.b(z2 ? 1 : 0, et5Var, uu5Var3, jw6VarB, strD0);
            uu5Var3.r(z3);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        et5 et5Var = (et5) this.u;
        gt5 gt5Var = (gt5) this.t;
        uu5 uu5Var = (uu5) obj2;
        ((Integer) obj3).getClass();
        uu5Var.i0(759876635);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = gzf.a(et5Var);
            uu5Var.t0(objT);
        }
        d5g d5gVar = (d5g) objT;
        Object objT2 = uu5Var.T();
        if (objT2 == jy1Var) {
            rma rmaVar = (rma) d5gVar.getValue();
            long j = rmaVar.a;
            objT2 = new yz(rmaVar, m7e.b, new rma(4333543705419175690L), 8);
            uu5Var.t0(objT2);
        }
        yz yzVar = (yz) objT2;
        boolean zI = uu5Var.i(yzVar);
        Object objT3 = uu5Var.T();
        if (zI || objT3 == jy1Var) {
            objT3 = new rzd((byte) 4, (ja3) null, (Object) d5gVar, (Object) yzVar);
            uu5Var.t0(objT3);
        }
        jn4.h((ut5) objT3, uu5Var, woi.a);
        c30 c30Var = yzVar.d;
        boolean zG = uu5Var.g(c30Var);
        Object objT4 = uu5Var.T();
        if (zG || objT4 == jy1Var) {
            objT4 = new t10(c30Var, (byte) 2);
            uu5Var.t0(objT4);
        }
        sr9 sr9Var = (sr9) gt5Var.j((et5) objT4);
        uu5Var.r(false);
        return sr9Var;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        gce gceVar = (gce) this.t;
        gce gceVar2 = (gce) this.u;
        sr9 sr9Var = (sr9) obj;
        uu5 uu5Var = (uu5) obj2;
        ((Integer) obj3).getClass();
        sr9Var.getClass();
        uu5Var.i0(-1145460561);
        long jC = wl2.c(0.18f, ((pl8) uu5Var.k(sl8.a)).a.a);
        byte b = 1;
        boolean z = gceVar == gceVar2;
        if (!z) {
            jC = 0;
        }
        zz zzVarA = lsf.a(jC, null, "settingHighlight", uu5Var, 384, 10);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = new io1();
            uu5Var.t0(objT);
        }
        io1 io1Var = (io1) objT;
        Boolean boolValueOf = Boolean.valueOf(z);
        boolean zH = uu5Var.h(z) | uu5Var.i(io1Var);
        Object objT2 = uu5Var.T();
        if (zH || objT2 == jy1Var) {
            objT2 = new qa3(z, io1Var, null, b);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, boolValueOf);
        sr9 sr9VarW = v76.w(dok.b(sr9Var, io1Var), ((wl2) zzVarA.getValue()).a, qt.e);
        uu5Var.r(false);
        return sr9VarW;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        Context context = (Context) this.t;
        et5 et5Var = (et5) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            boolean zI = uu5Var.i(context);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new zf2(context, (byte) 10);
                uu5Var.t0(objT);
            }
            et5 et5Var2 = (et5) objT;
            boolean zI2 = uu5Var.i(context);
            Object objT2 = uu5Var.T();
            if (zI2 || objT2 == jy1Var) {
                objT2 = new zf2(context, (byte) 11);
                uu5Var.t0(objT2);
            }
            a7e.Z(et5Var2, (et5) objT2, et5Var, uu5Var, 0);
            ayc.k(uu5Var, ttf.h(pr9.q, 24.0f));
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object l(Object obj, Object obj2, Object obj3) {
        ArrayList arrayList = (ArrayList) this.t;
        vk4 vk4Var = (vk4) this.u;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((wi5) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList.get(i);
                i++;
                a7e.i0((sre) obj4, vk4Var, uu5Var, 0);
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:325:0x0aa4  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        sr9 sr9VarP;
        byte b = this.q;
        byte b2 = 3;
        et5 et5Var = ci7.l0;
        Object obj4 = a13.a;
        byte b3 = 2;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj5 = this.u;
        Object obj6 = this.t;
        switch (b) {
            case 0:
                d18 d18Var = (d18) obj6;
                et5 et5Var2 = (et5) obj5;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    a18.a(0, et5Var2, uu5Var, d18Var.e());
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                String str = (String) obj;
                ((Boolean) obj2).getClass();
                str.getClass();
                ((d28) obj6).q(new iy7(((Integer) obj5).intValue(), str));
                return woiVar;
            case 2:
                mx6 mx6Var = (mx6) obj6;
                gt5 gt5Var = (gt5) obj5;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    sr9 sr9VarJ0 = leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                    u03.d.getClass();
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(et5Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(akd.y, uu5Var2, bo2VarA);
                    tl8.P(akd.x, uu5Var2, scbVarM);
                    tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var2);
                    tl8.P(akd.w, uu5Var2, sr9VarF0);
                    String strD0 = ual.d0(R.string.list_move_to_title, uu5Var2);
                    egc egcVar = sl8.a;
                    r4h.b(strD0, leg.H0(pr9Var, 20.0f, 0.0f, 2), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(egcVar)).b.g, uu5Var2, 1572912, 0, 131004);
                    ayc.k(uu5Var2, ttf.h(pr9Var, 8.0f));
                    if (((k0) mx6Var).isEmpty()) {
                        uu5Var2.i0(-353274737);
                        r4h.b(ual.d0(R.string.list_move_no_targets, uu5Var2), leg.G0(pr9Var, 20.0f, 12.0f), ((pl8) uu5Var2.k(egcVar)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(egcVar)).b.k, uu5Var2, 48, 0, 131064);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(-352905558);
                        boolean zI = uu5Var2.i(mx6Var) | uu5Var2.g(gt5Var);
                        Object objT = uu5Var2.T();
                        if (zI || objT == obj4) {
                            objT = new xd3(mx6Var, gt5Var, (byte) 1);
                            uu5Var2.t0(objT);
                        }
                        gk7.b(null, null, null, null, null, null, false, null, null, (gt5) objT, uu5Var2, 0, 0, 1023);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 3:
                jj0 jj0Var = (jj0) obj6;
                String str2 = (String) obj5;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var3.g(ao1Var) ? 4 : 2;
                }
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    h3b h3bVarA = ((hj0) e77.q(jj0Var.L, uu5Var3).getValue()).a();
                    ysf ysfVar = h3bVarA != null ? new ysf(h3bVarA.h()) : null;
                    w04 w04Var = (w04) uu5Var3.k(x13.e);
                    if (ysfVar != null) {
                        long j = ysfVar.a;
                        if (j != 9205357640488583168L) {
                            int i = (int) (j >> 32);
                            if (Float.intBitsToFloat(i) != Float.POSITIVE_INFINITY) {
                                int i2 = (int) (j & 4294967295L);
                                if (Float.intBitsToFloat(i2) != Float.POSITIVE_INFINITY) {
                                    float fIntBitsToFloat = Float.intBitsToFloat(i);
                                    float fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                                    long j2 = ao1Var.b;
                                    float fH = fIntBitsToFloat > ((float) g63.h(j2)) ? g63.h(j2) / fIntBitsToFloat : 1.0f;
                                    sr9VarP = ttf.q(pr9Var, w04Var.k0(fIntBitsToFloat * fH), w04Var.k0(fIntBitsToFloat2 * fH));
                                } else {
                                    sr9VarP = ttf.p(pr9Var, 64.0f);
                                }
                            } else {
                                sr9VarP = ttf.p(pr9Var, 64.0f);
                            }
                        } else {
                            sr9VarP = ttf.p(pr9Var, 64.0f);
                        }
                    } else {
                        sr9VarP = ttf.p(pr9Var, 64.0f);
                    }
                    dq4.d(jj0Var, str2, sr9VarP, null, s73.d, 0.0f, null, uu5Var3, 0, 104);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 4:
                List list = (List) obj6;
                t8g t8gVar = (t8g) obj5;
                xn1 xn1Var = (xn1) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                xn1Var.getClass();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var4.g(xn1Var) ? 4 : 2;
                }
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    h9g.d(ual.e0(R.string.memories_run_count, new Object[]{x7g.d(list.size())}, uu5Var4), t8gVar, leg.F0(xn1Var.a(pr9Var, xe8.A), 4.0f), null, uu5Var4, 0, 24);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 5:
                ne6 ne6Var = (ne6) obj6;
                cz2 cz2Var = (cz2) obj5;
                xn1 xn1Var2 = (xn1) obj;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                xn1Var2.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= uu5Var5.g(xn1Var2) ? 4 : 2;
                }
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    zr4.h(ne6Var, null, ttf.d(pr9Var, 1.0f), uu5Var5, 432);
                    cz2Var.g(xn1Var2, uu5Var5, Integer.valueOf(iIntValue5 & 14));
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 6:
                sr9 sr9Var = (sr9) obj6;
                cz2 cz2Var2 = (cz2) obj5;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    sr9 sr9VarJ1 = leg.J0(sr9Var, 12.0f, 12.0f, 12.0f, 0.0f, 8);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var6.U);
                    scb scbVarM2 = uu5Var6.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var6, sr9VarJ1);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(et5Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, wa9VarC);
                    tl8.P(akd.x, uu5Var6, scbVarM2);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF1);
                    fk2.t(0, cz2Var2, uu5Var6, true);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 7:
                yd9 yd9Var = (yd9) obj6;
                et5 et5Var3 = (et5) obj5;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    String strT = ck7.T(yd9Var, uu5Var7);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strT, leg.H0(pr9Var, 16.0f, 0.0f, 2), ((pl8) uu5Var7.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(zk4Var)).b.k, uu5Var7, 0, 0, 131064);
                    h9g.m(ual.d0(R.string.retry, uu5Var7), et5Var3, leg.H0(pr9Var, 16.0f, 0.0f, 2), null, null, uu5Var7, 0, 24);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 8:
                ze zeVar = (ze) obj6;
                gt5 gt5Var2 = (gt5) obj5;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    Object objT2 = uu5Var8.T();
                    if (objT2 == obj4) {
                        objT2 = new gq9(b2);
                        uu5Var8.t0(objT2);
                    }
                    et5 et5Var4 = (et5) objT2;
                    boolean zG = uu5Var8.g(gt5Var2);
                    Object objT3 = uu5Var8.T();
                    if (zG || objT3 == obj4) {
                        objT3 = new py9(gt5Var2, (byte) 6);
                        uu5Var8.t0(objT3);
                    }
                    hz1.b(zeVar, et5Var4, (et5) objT3, true, leg.G0(pr9Var, 16.0f, 4.0f), uu5Var8, 27696, 0);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 9:
                l8a l8aVar = (l8a) obj6;
                e4a e4aVar = (e4a) obj5;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    cz2 cz2Var3 = dok.l0;
                    boolean zI2 = uu5Var9.i(l8aVar);
                    Object objT4 = uu5Var9.T();
                    if (zI2 || objT4 == obj4) {
                        objT4 = new ly9(l8aVar, e4aVar, b3);
                        uu5Var9.t0(objT4);
                    }
                    o7g.o(cz2Var3, (et5) objT4, null, null, null, false, null, null, uu5Var9, 6, 508);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 10:
                et5 et5Var5 = (et5) obj5;
                et5 et5Var6 = (et5) obj6;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    sr9 sr9VarJ2 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var10), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var10, 48);
                    int iHashCode3 = Long.hashCode(uu5Var10.U);
                    scb scbVarM3 = uu5Var10.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var10, sr9VarJ2);
                    u03.d.getClass();
                    uu5Var10.m0();
                    if (uu5Var10.T) {
                        uu5Var10.l(et5Var);
                    } else {
                        uu5Var10.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var10, bo2VarA2);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var10, scbVarM3);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var10, numValueOf);
                    tl8.K(uu5Var10);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var10, sr9VarF2);
                    r4h.b(ual.d0(R.string.discard_changes, uu5Var10), null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(5), 0L, 0, false, 0, 0, null, akd.o(uu5Var10).g, uu5Var10, 1572864, 0, 129982);
                    r4h.b(fk2.l(8.0f, R.string.discard_changes_message, uu5Var10, uu5Var10, pr9Var), null, akd.n(uu5Var10).s, null, 0L, null, null, 0L, null, new xyg(5), 0L, 0, false, 0, 0, null, akd.o(uu5Var10).k, uu5Var10, 0, 0, 130042);
                    sr9 sr9VarD = cg5.d(pr9Var, 24.0f, uu5Var10, pr9Var, 1.0f);
                    xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var10, 6);
                    int iHashCode4 = Long.hashCode(uu5Var10.U);
                    scb scbVarM4 = uu5Var10.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var10, sr9VarD);
                    uu5Var10.m0();
                    if (uu5Var10.T) {
                        uu5Var10.l(et5Var);
                    } else {
                        uu5Var10.w0();
                    }
                    tl8.P(e00Var, uu5Var10, xhdVarA);
                    tl8.P(e00Var2, uu5Var10, scbVarM4);
                    tb2.x(iHashCode4, uu5Var10, e00Var3, uu5Var10);
                    tl8.P(e00Var4, uu5Var10, sr9VarF3);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    sr9 sr9VarJ = ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2);
                    z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                    s1b s1bVar = qr1.a;
                    rpe.j(et5Var5, sr9VarJ, false, z3gVar, qr1.b(qf2.g(akd.n(uu5Var10).r, uu5Var10), akd.n(uu5Var10).q, 0L, 0L, uu5Var10, 12), null, null, null, null, pyk.L, uu5Var10, 805306368, 484);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    rpe.j(et5Var6, ttf.j(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 48.0f, 0.0f, 2), false, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(akd.n(uu5Var10).a, akd.n(uu5Var10).b, 0L, 0L, uu5Var10, 12), null, null, null, null, pyk.M, uu5Var10, 805306368, 484);
                    uu5Var10.r(true);
                    uu5Var10.r(true);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 11:
                fta ftaVar = (fta) obj6;
                gt5 gt5Var3 = (gt5) obj5;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    k2a.a(ftaVar.Q, ftaVar.S, gt5Var3, uu5Var11, 0);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 12:
                fta ftaVar2 = (fta) obj6;
                et5 et5Var7 = (et5) obj5;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    ze zeVar2 = ftaVar2.I;
                    Object objT5 = uu5Var12.T();
                    if (objT5 == obj4) {
                        objT5 = new gq9((byte) 9);
                        uu5Var12.t0(objT5);
                    }
                    hz1.b(zeVar2, et5Var7, (et5) objT5, false, null, uu5Var12, 3456, 16);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                dtg dtgVar = (dtg) obj6;
                pxa pxaVar = (pxa) obj5;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var13.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    hz1.l(dtgVar, pxaVar.u0, pxaVar.d, null, uu5Var13, 0);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 14:
                sr9 sr9Var2 = (sr9) obj6;
                bgb bgbVar = (bgb) obj5;
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var14.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    sr9 sr9VarF4 = leg.F0(ttf.f(sr9Var2, 1.0f), 32.0f);
                    wa9 wa9VarC2 = tn1.c(xe8.y, false);
                    int iHashCode5 = Long.hashCode(uu5Var14.U);
                    scb scbVarM5 = uu5Var14.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var14, sr9VarF4);
                    u03.d.getClass();
                    uu5Var14.m0();
                    if (uu5Var14.T) {
                        uu5Var14.l(et5Var);
                    } else {
                        uu5Var14.w0();
                    }
                    tl8.P(akd.y, uu5Var14, wa9VarC2);
                    tl8.P(akd.x, uu5Var14, scbVarM5);
                    tl8.P(akd.z, uu5Var14, Integer.valueOf(iHashCode5));
                    tl8.K(uu5Var14);
                    tl8.P(akd.w, uu5Var14, sr9VarF5);
                    String strD1 = ual.d0(bgbVar.f == fc5.t ? R.string.person_history_empty : R.string.filmography_empty, uu5Var14);
                    zk4 zk4Var2 = sl8.a;
                    r4h.b(strD1, null, ((pl8) uu5Var14.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var14.k(zk4Var2)).b.j, uu5Var14, 0, 0, 130042);
                    uu5Var14.r(true);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 15:
                return a(obj, obj2, obj3);
            case 16:
                cz2 cz2Var4 = (cz2) obj6;
                ut5 ut5Var = (ut5) obj5;
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var15.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    cz2Var4.g(pr9Var, uu5Var15, 54);
                    ut5Var.p(uu5Var15, 0);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 17:
                String str3 = (String) obj;
                ((Boolean) obj2).getClass();
                str3.getClass();
                ((yec) obj6).B(new n1c(((Integer) obj5).intValue(), str3));
                return woiVar;
            case 18:
                a1a a1aVar = (a1a) obj6;
                s4c s4cVar = (s4c) obj5;
                uu5 uu5Var16 = (uu5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var16.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    ere.c(ul8.N(105491835, new jja(a1aVar, s4cVar, (byte) 13), uu5Var16), uu5Var16, 6);
                } else {
                    uu5Var16.b0();
                }
                return woiVar;
            case 19:
                i1f i1fVar = (i1f) obj6;
                s4c s4cVar2 = (s4c) obj5;
                uu5 uu5Var17 = (uu5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var17.Y(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    ere.c(ul8.N(1850289160, new jja(i1fVar, s4cVar2, (byte) 12), uu5Var17), uu5Var17, 6);
                } else {
                    uu5Var17.b0();
                }
                return woiVar;
            case 20:
                msc mscVar = (msc) obj6;
                e4a e4aVar2 = (e4a) obj5;
                uu5 uu5Var18 = (uu5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var18.Y(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    deb debVar = ((csc) e4aVar2.getValue()).i;
                    boolean zI3 = uu5Var18.i(mscVar);
                    Object objT6 = uu5Var18.T();
                    if (zI3 || objT6 == obj4) {
                        objT6 = new yrc(mscVar, (byte) 0);
                        uu5Var18.t0(objT6);
                    }
                    aab.C(debVar, (et5) objT6, leg.J0(pr9.q, 0.0f, 0.0f, 8.0f, 0.0f, 11), uu5Var18, 384);
                } else {
                    uu5Var18.b0();
                }
                return woiVar;
            case 21:
                return c(obj, obj2, obj3);
            case 22:
                e4a e4aVar3 = (e4a) obj6;
                gt5 gt5Var4 = (gt5) obj5;
                uu5 uu5Var19 = (uu5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var19.Y(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    sr9 sr9VarJ3 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                    be0 be0Var = jn4.c;
                    pg1 pg1Var = xe8.G;
                    bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var19, 0);
                    int iHashCode6 = Long.hashCode(uu5Var19.U);
                    scb scbVarM6 = uu5Var19.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var19, sr9VarJ3);
                    u03.d.getClass();
                    uu5Var19.m0();
                    if (uu5Var19.T) {
                        uu5Var19.l(et5Var);
                    } else {
                        uu5Var19.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var19, bo2VarA3);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var19, scbVarM6);
                    Integer numValueOf2 = Integer.valueOf(iHashCode6);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var19, numValueOf2);
                    tl8.K(uu5Var19);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var19, sr9VarF6);
                    String strD2 = ual.d0(R.string.filter_by_rating, uu5Var19);
                    String strD3 = ual.d0(R.string.clear_all, uu5Var19);
                    boolean z = !((Set) e4aVar3.getValue()).isEmpty();
                    boolean zG2 = uu5Var19.g(e4aVar3);
                    Object objT7 = uu5Var19.T();
                    if (zG2 || objT7 == obj4) {
                        objT7 = new wnc(e4aVar3, (byte) 16);
                        uu5Var19.t0(objT7);
                    }
                    qf2.d(0, 2, (et5) objT7, uu5Var19, null, strD2, strD3, z);
                    sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var19), true);
                    bo2 bo2VarA4 = zn2.a(be0Var, pg1Var, uu5Var19, 0);
                    int iHashCode7 = Long.hashCode(uu5Var19.U);
                    scb scbVarM7 = uu5Var19.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var19, sr9VarC0);
                    uu5Var19.m0();
                    if (uu5Var19.T) {
                        uu5Var19.l(et5Var);
                    } else {
                        uu5Var19.w0();
                    }
                    tl8.P(e00Var5, uu5Var19, bo2VarA4);
                    tl8.P(e00Var6, uu5Var19, scbVarM7);
                    tb2.x(iHashCode7, uu5Var19, e00Var7, uu5Var19);
                    tl8.P(e00Var8, uu5Var19, sr9VarF7);
                    dq4.a(ttf.f(pr9Var, 1.0f), new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(-1819436972, new wb(e4aVar3, (byte) 6), uu5Var19), uu5Var19, 1573302, 56);
                    uu5Var19.r(true);
                    boolean zG3 = uu5Var19.g(gt5Var4) | uu5Var19.g(e4aVar3);
                    Object objT8 = uu5Var19.T();
                    if (zG3 || objT8 == obj4) {
                        objT8 = new fl3(gt5Var4, e4aVar3, (byte) 7);
                        uu5Var19.t0(objT8);
                    }
                    qf2.c((et5) objT8, uu5Var19, 0);
                    uu5Var19.r(true);
                } else {
                    uu5Var19.b0();
                }
                return woiVar;
            case 23:
                return e(obj, obj2, obj3);
            case 24:
                return f(obj, obj2, obj3);
            case 25:
                return h(obj, obj2, obj3);
            case 26:
                ece eceVar = (ece) obj6;
                gt5 gt5Var5 = (gt5) obj5;
                dr6 dr6Var = (dr6) obj;
                uu5 uu5Var20 = (uu5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                dr6Var.getClass();
                if ((iIntValue20 & 6) == 0) {
                    iIntValue20 |= (iIntValue20 & 8) == 0 ? uu5Var20.g(dr6Var) : uu5Var20.i(dr6Var) ? 4 : 2;
                }
                if (uu5Var20.Y(iIntValue20 & 1, (iIntValue20 & 19) != 18)) {
                    eceVar.h.g(gt5Var5.j(dr6Var), uu5Var20, 0);
                } else {
                    uu5Var20.b0();
                }
                return woiVar;
            case 27:
                return k(obj, obj2, obj3);
            case 28:
                return l(obj, obj2, obj3);
            default:
                ze zeVar3 = (ze) obj6;
                fxe fxeVar = (fxe) obj5;
                uu5 uu5Var21 = (uu5) obj2;
                int iIntValue21 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var21.Y(iIntValue21 & 1, (iIntValue21 & 17) != 16)) {
                    Object objT9 = uu5Var21.T();
                    if (objT9 == obj4) {
                        objT9 = new s1e((byte) 20);
                        uu5Var21.t0(objT9);
                    }
                    hz1.b(zeVar3, (et5) objT9, fxeVar, true, leg.G0(pr9Var, 16.0f, 4.0f), uu5Var21, 27696, 0);
                } else {
                    uu5Var21.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ k08(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
