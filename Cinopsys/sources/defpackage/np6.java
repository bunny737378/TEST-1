package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class np6 implements vt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ np6(byte b) {
        this.q = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean, int] */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        k3b k3bVar;
        long j;
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        String strL;
        int i12;
        int i13;
        int i14;
        int i15;
        byte b = this.q;
        int i16 = R.string.movies;
        int i17 = R.string.anime;
        int i18 = 6;
        pr9 pr9Var = pr9.q;
        float f = 1.0f;
        woi woiVar = woi.a;
        ?? r7 = 0;
        switch (b) {
            case 0:
                up6 up6Var = (up6) obj3;
                ((gq6) obj).getClass();
                ((fp6) obj2).getClass();
                up6Var.getClass();
                int i19 = up6Var.e().q;
                return Boolean.valueOf(500 <= i19 && i19 < 600);
            case 1:
                s07 s07Var = (s07) obj;
                uu5 uu5Var = (uu5) obj2;
                ((Integer) obj3).getClass();
                s07Var.getClass();
                uu5Var.i0(-1998730632);
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    int iOrdinal = s07Var.ordinal();
                    if (iOrdinal == 0) {
                        k3bVar = new k3b(new wl2(-20025409571651584L), new wl2(-14383815409532928L));
                    } else if (iOrdinal == 1) {
                        k3bVar = new k3b(new wl2(-11583513912410112L), new wl2(-8193676614303744L));
                    } else if (iOrdinal == 2) {
                        k3bVar = new k3b(new wl2(-16916214026600448L), new wl2(-12123378416615424L));
                    } else if (iOrdinal == 3) {
                        k3bVar = new k3b(new wl2(-2877649563156480L), new wl2(-2014468510842880L));
                    } else {
                        if (iOrdinal != 4) {
                            qp3.c();
                            return null;
                        }
                        k3bVar = new k3b(new wl2(-18992345382912L), new wl2(-13413182865408L));
                    }
                    objT = v76.w(ual.d(pr9Var, 1.0f, ((wl2) k3bVar.q).a, khd.b(4.0f)), ((wl2) k3bVar.t).a, khd.b(4.0f));
                    uu5Var.t0(objT);
                }
                sr9 sr9Var = (sr9) objT;
                uu5Var.r(false);
                return sr9Var;
            case 2:
                s07 s07Var2 = (s07) obj;
                uu5 uu5Var2 = (uu5) obj2;
                ((Integer) obj3).getClass();
                s07Var2.getClass();
                uu5Var2.i0(818489191);
                Object objT2 = uu5Var2.T();
                if (objT2 == a13.a) {
                    int iOrdinal2 = s07Var2.ordinal();
                    if (iOrdinal2 == 0) {
                        j = -71986654063099904L;
                    } else if (iOrdinal2 == 1) {
                        j = -56227645959962624L;
                    } else if (iOrdinal2 == 2) {
                        j = -66050807396564992L;
                    } else if (iOrdinal2 == 3) {
                        j = -39938505748512768L;
                    } else {
                        if (iOrdinal2 != 4) {
                            qp3.c();
                            return null;
                        }
                        j = -34511453792763904L;
                    }
                    t5h t5hVar = new t5h(j, 0L, null, null, null, 0L, 0L, 0, 0, 0L, null, null, 0, 16777214);
                    uu5Var2.t0(t5hVar);
                    objT2 = t5hVar;
                }
                t5h t5hVar2 = (t5h) objT2;
                uu5Var2.r(false);
                return t5hVar2;
            case 3:
                z68 z68Var = (z68) obj;
                uu5 uu5Var3 = (uu5) obj2;
                ((Integer) obj3).getClass();
                z68Var.getClass();
                uu5Var3.i0(-2081255800);
                int iOrdinal3 = z68Var.ordinal();
                if (iOrdinal3 == 0) {
                    i17 = R.string.filter_all_items;
                } else if (iOrdinal3 == 1) {
                    i17 = R.string.filter_movies_items;
                } else if (iOrdinal3 == 2) {
                    i17 = R.string.filter_shows_items;
                } else if (iOrdinal3 != 3) {
                    if (iOrdinal3 == 4) {
                        i17 = R.string.filter_seasons_items;
                    } else {
                        if (iOrdinal3 != 5) {
                            qp3.c();
                            return null;
                        }
                        i17 = R.string.filter_episodes_items;
                    }
                }
                String strD0 = ual.d0(i17, uu5Var3);
                uu5Var3.r(false);
                return strD0;
            case 4:
                jp2 jp2Var = (jp2) obj;
                uu5 uu5Var4 = (uu5) obj2;
                ((Integer) obj3).getClass();
                jp2Var.getClass();
                uu5Var4.i0(-499300891);
                for (k3b k3bVar2 : b5a.b) {
                    if (k3bVar2.q == jp2Var) {
                        String strD1 = ual.d0(((Number) k3bVar2.t).intValue(), uu5Var4);
                        uu5Var4.r(false);
                        return strD1;
                    }
                }
                vbd.m("Collection contains no element matching the predicate.");
                return null;
            case 5:
                k3b k3bVar3 = (k3b) obj;
                uu5 uu5Var5 = (uu5) obj2;
                ((Integer) obj3).getClass();
                k3bVar3.getClass();
                uu5Var5.i0(-139044609);
                String strD2 = ual.d0(((Number) k3bVar3.t).intValue(), uu5Var5);
                uu5Var5.r(false);
                return strD2;
            case 6:
                fc5 fc5Var = (fc5) obj;
                uu5 uu5Var6 = (uu5) obj2;
                ((Integer) obj3).getClass();
                fc5Var.getClass();
                uu5Var6.i0(-1457750048);
                int iOrdinal4 = fc5Var.ordinal();
                if (iOrdinal4 == 0) {
                    z = false;
                    i = -738455005;
                    i2 = R.string.filter_all;
                } else if (iOrdinal4 == 1) {
                    z = false;
                    i = -738452442;
                    i2 = R.string.filter_movies;
                } else if (iOrdinal4 == 2) {
                    z = false;
                    i = -738449819;
                    i2 = R.string.filter_shows;
                } else {
                    if (iOrdinal4 != 3) {
                        throw q8k.g(-738456499, uu5Var6, false);
                    }
                    i = -738447151;
                    i2 = R.string.filter_from_your_history;
                    z = false;
                }
                String strL2 = cg5.l(uu5Var6, i, i2, uu5Var6, z);
                uu5Var6.r(z);
                return strL2;
            case 7:
                pl2 pl2Var = (pl2) obj;
                uu5 uu5Var7 = (uu5) obj2;
                ((Integer) obj3).getClass();
                pl2Var.getClass();
                uu5Var7.i0(1689398943);
                String strD3 = ual.d0(fcb.D(pl2Var), uu5Var7);
                uu5Var7.r(false);
                return strD3;
            case 8:
                ((Integer) obj2).intValue();
                ((Integer) obj3).intValue();
                ((String) obj).getClass();
                return woiVar;
            case 9:
                ((Integer) obj2).intValue();
                ((String) obj).getClass();
                return woiVar;
            case 10:
                wi5 wi5Var = (wi5) obj;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                wi5Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var8.g(wi5Var) ? 4 : 2;
                }
                if (uu5Var8.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var8.i0(-1328883881);
                    for (int i20 = 0; i20 < 3; i20++) {
                        tn1.a(0, uu5Var8, ere.g(uu5Var8, b3.h(12.0f, 12.0f, 12.0f, 12.0f, d26.f(0.6666667f, wi5Var.b(1.0f, pr9Var, true), false))));
                    }
                    uu5Var8.r(false);
                    uu5Var8.i0(1754760250);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 11:
                wi5 wi5Var2 = (wi5) obj;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                wi5Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var9.g(wi5Var2) ? 4 : 2;
                }
                if (uu5Var9.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var9.i0(189350504);
                    for (int i21 = 0; i21 < 6; i21++) {
                        tn1.a(0, uu5Var9, ere.g(uu5Var9, b3.h(12.0f, 12.0f, 12.0f, 12.0f, d26.f(0.6666667f, wi5Var2.b(1.0f, pr9Var, true), false))));
                    }
                    uu5Var9.r(false);
                    uu5Var9.i0(1575337321);
                    uu5Var9.r(false);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 12:
                wi5 wi5Var3 = (wi5) obj;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                wi5Var3.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var10.g(wi5Var3) ? 4 : 2;
                }
                if (uu5Var10.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    uu5Var10.i0(1385619287);
                    int i22 = 0;
                    while (i22 < i18) {
                        sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, wi5Var3.b(f, pr9Var, true));
                        be0 be0Var = jn4.c;
                        pg1 pg1Var = xe8.G;
                        bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var10, r7);
                        int iHashCode = Long.hashCode(uu5Var10.U);
                        scb scbVarM = uu5Var10.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var10, sr9VarH);
                        u03.d.getClass();
                        uu5Var10.m0();
                        boolean z2 = uu5Var10.T;
                        et5 et5Var = ci7.l0;
                        if (z2) {
                            uu5Var10.l(et5Var);
                        } else {
                            uu5Var10.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var10, bo2VarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var10, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var10, numValueOf);
                        tl8.K(uu5Var10);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var10, sr9VarF0);
                        tn1.a(r7, uu5Var10, ere.g(uu5Var10, d26.f(0.6666667f, ttf.f(pr9Var, f), r7)));
                        sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, f), 8.0f, 6.0f);
                        bo2 bo2VarA2 = zn2.a(new ee0(4.0f, true, new ds()), pg1Var, uu5Var10, 6);
                        int iHashCode2 = Long.hashCode(uu5Var10.U);
                        scb scbVarM2 = uu5Var10.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var10, sr9VarG0);
                        uu5Var10.m0();
                        if (uu5Var10.T) {
                            uu5Var10.l(et5Var);
                        } else {
                            uu5Var10.w0();
                        }
                        tl8.P(e00Var, uu5Var10, bo2VarA2);
                        tl8.P(e00Var2, uu5Var10, scbVarM2);
                        tb2.x(iHashCode2, uu5Var10, e00Var3, uu5Var10);
                        tl8.P(e00Var4, uu5Var10, sr9VarF1);
                        fk2.s(4.0f, ttf.h(ttf.f(pr9Var, 0.7f), 12.0f), uu5Var10, uu5Var10, 0);
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        xhd xhdVarA = uhd.a(new ee0(6.0f, true, new ds()), xe8.E, uu5Var10, 54);
                        int iHashCode3 = Long.hashCode(uu5Var10.U);
                        scb scbVarM3 = uu5Var10.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var10, sr9VarF);
                        uu5Var10.m0();
                        if (uu5Var10.T) {
                            uu5Var10.l(et5Var);
                        } else {
                            uu5Var10.w0();
                        }
                        tl8.P(e00Var, uu5Var10, xhdVarA);
                        tl8.P(e00Var2, uu5Var10, scbVarM3);
                        tb2.x(iHashCode3, uu5Var10, e00Var3, uu5Var10);
                        fk2.s(2.0f, ttf.h(bvc.h(uu5Var10, sr9VarF2, e00Var4, 1.0f, true), 4.0f), uu5Var10, uu5Var10, 0);
                        tn1.a(0, uu5Var10, ere.g(uu5Var10, b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.h(ttf.t(pr9Var, 24.0f), 24.0f))));
                        uu5Var10.r(true);
                        uu5Var10.r(true);
                        uu5Var10.r(true);
                        i22++;
                        r7 = 0;
                        i18 = 6;
                        f = 1.0f;
                    }
                    boolean z3 = r7;
                    uu5Var10.r(z3);
                    uu5Var10.i0(6636070);
                    uu5Var10.r(z3);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                a1a a1aVar = (a1a) obj;
                uu5 uu5Var11 = (uu5) obj2;
                ((Integer) obj3).getClass();
                a1aVar.getClass();
                uu5Var11.i0(988975789);
                int iOrdinal5 = a1aVar.ordinal();
                if (iOrdinal5 == 0) {
                    i3 = 1217965551;
                    i4 = R.string.watchlist;
                } else if (iOrdinal5 == 1) {
                    i3 = 1217963181;
                    i4 = R.string.watched;
                } else if (iOrdinal5 == 2) {
                    i3 = 1217967950;
                    i4 = R.string.calendar;
                } else {
                    if (iOrdinal5 != 3) {
                        throw q8k.g(1217961805, uu5Var11, false);
                    }
                    i3 = 1217970285;
                    i4 = R.string.dropped;
                }
                String strL3 = cg5.l(uu5Var11, i3, i4, uu5Var11, false);
                uu5Var11.r(false);
                return strL3;
            case 14:
                i1f i1fVar = (i1f) obj;
                uu5 uu5Var12 = (uu5) obj2;
                ((Integer) obj3).getClass();
                i1fVar.getClass();
                uu5Var12.i0(1623435138);
                int iOrdinal6 = i1fVar.ordinal();
                if (iOrdinal6 == 0) {
                    i5 = 1048041539;
                    i6 = R.string.watching;
                } else if (iOrdinal6 == 1) {
                    i5 = 1048043908;
                    i6 = R.string.watchlist;
                } else if (iOrdinal6 == 2) {
                    i5 = 1048046242;
                    i6 = R.string.watched;
                } else if (iOrdinal6 == 3) {
                    i5 = 1048048547;
                    i6 = R.string.calendar;
                } else {
                    if (iOrdinal6 != 4) {
                        throw q8k.g(1048040231, uu5Var12, false);
                    }
                    i5 = 1048050850;
                    i6 = R.string.dropped;
                }
                String strL4 = cg5.l(uu5Var12, i5, i6, uu5Var12, false);
                uu5Var12.r(false);
                return strL4;
            case 15:
                v58 v58Var = (v58) obj;
                uu5 uu5Var13 = (uu5) obj2;
                ((Integer) obj3).getClass();
                v58Var.getClass();
                uu5Var13.i0(1956660833);
                switch (v58Var.ordinal()) {
                    case 0:
                        i7 = -844612766;
                        i8 = R.string.personal;
                        break;
                    case 1:
                        i7 = -844601558;
                        i8 = R.string.list_tab_dynamic;
                        break;
                    case 2:
                        i7 = -844598965;
                        i8 = R.string.list_tab_external;
                        break;
                    case 3:
                        i7 = -844610529;
                        i8 = R.string.smart;
                        break;
                    case 4:
                        i7 = -844608484;
                        i8 = R.string.ai;
                        break;
                    case 5:
                        i7 = -844606169;
                        i8 = R.string.saved_filters;
                        break;
                    case 6:
                        i7 = -844596308;
                        i8 = R.string.list_tab_following;
                        break;
                    case 7:
                        i7 = -844603777;
                        i8 = R.string.liked;
                        break;
                    case 8:
                        i7 = -844593719;
                        i8 = R.string.list_tab_shared;
                        break;
                    default:
                        throw q8k.g(-844613762, uu5Var13, false);
                }
                String strL5 = cg5.l(uu5Var13, i7, i8, uu5Var13, false);
                uu5Var13.r(false);
                return strL5;
            case 16:
                i0g i0gVar = (i0g) obj;
                uu5 uu5Var14 = (uu5) obj2;
                ((Integer) obj3).getClass();
                i0gVar.getClass();
                uu5Var14.i0(230261870);
                int iOrdinal7 = i0gVar.ordinal();
                if (iOrdinal7 == 0) {
                    i9 = -2056639792;
                    i10 = R.string.followers;
                } else if (iOrdinal7 == 1) {
                    i9 = -2056637258;
                    i10 = R.string.following_label;
                } else {
                    if (iOrdinal7 != 2) {
                        throw q8k.g(-2056641385, uu5Var14, false);
                    }
                    i9 = -2056634610;
                    i10 = R.string.friends;
                }
                String strL6 = cg5.l(uu5Var14, i9, i10, uu5Var14, false);
                uu5Var14.r(false);
                return strL6;
            case 17:
                lrc lrcVar = (lrc) obj;
                uu5 uu5Var15 = (uu5) obj2;
                ((Integer) obj3).getClass();
                lrcVar.getClass();
                uu5Var15.i0(146258554);
                int iOrdinal8 = lrcVar.ordinal();
                if (iOrdinal8 == 0) {
                    i11 = R.string.filter_all;
                } else if (iOrdinal8 == 1) {
                    i11 = R.string.filter_movies;
                } else if (iOrdinal8 == 2) {
                    i11 = R.string.filter_shows;
                } else if (iOrdinal8 == 3) {
                    i11 = R.string.filter_seasons;
                } else {
                    if (iOrdinal8 != 4) {
                        qp3.c();
                        return null;
                    }
                    i11 = R.string.filter_episodes;
                }
                String strD4 = ual.d0(i11, uu5Var15);
                uu5Var15.r(false);
                return strD4;
            case 18:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                uu5 uu5Var16 = (uu5) obj2;
                ((Integer) obj3).getClass();
                uu5Var16.i0(-2081496060);
                if (zBooleanValue) {
                    i16 = R.string.shows;
                }
                String strD5 = ual.d0(i16, uu5Var16);
                uu5Var16.r(false);
                return strD5;
            case 19:
                kcc kccVar = (kcc) obj;
                uu5 uu5Var17 = (uu5) obj2;
                ((Integer) obj3).getClass();
                kccVar.getClass();
                uu5Var17.i0(907441326);
                int iOrdinal9 = kccVar.ordinal();
                if (iOrdinal9 == 0) {
                    strL = cg5.l(uu5Var17, 172755981, R.string.movies, uu5Var17, false);
                } else if (iOrdinal9 == 1) {
                    strL = cg5.l(uu5Var17, 172758636, R.string.shows, uu5Var17, false);
                } else {
                    if (iOrdinal9 != 2) {
                        throw q8k.g(172754183, uu5Var17, false);
                    }
                    strL = cg5.l(uu5Var17, 172761260, R.string.anime, uu5Var17, false);
                }
                uu5Var17.r(false);
                return strL;
            case 20:
                itd itdVar = (itd) obj;
                uu5 uu5Var18 = (uu5) obj2;
                ((Integer) obj3).getClass();
                itdVar.getClass();
                uu5Var18.i0(-1318123236);
                switch (itdVar.ordinal()) {
                    case 0:
                        i12 = -1456034477;
                        i13 = R.string.search_type_library;
                        break;
                    case 1:
                        i12 = -1456032337;
                        i13 = R.string.search_type_all;
                        break;
                    case 2:
                        i12 = -1456030254;
                        i13 = R.string.search_type_movies;
                        break;
                    case 3:
                        i12 = -1456028111;
                        i13 = R.string.search_type_shows;
                        break;
                    case 4:
                        i12 = -1456025967;
                        i13 = R.string.search_type_anime;
                        break;
                    case 5:
                        i12 = -1456023790;
                        i13 = R.string.search_type_people;
                        break;
                    case 6:
                        i12 = -1456021647;
                        i13 = R.string.search_type_lists;
                        break;
                    case 7:
                        i12 = -1456019535;
                        i13 = R.string.search_type_users;
                        break;
                    default:
                        throw q8k.g(-1456035250, uu5Var18, false);
                }
                String strL7 = cg5.l(uu5Var18, i12, i13, uu5Var18, false);
                uu5Var18.r(false);
                return strL7;
            case 21:
                pl2 pl2Var2 = (pl2) obj;
                uu5 uu5Var19 = (uu5) obj2;
                ((Integer) obj3).getClass();
                pl2Var2.getClass();
                uu5Var19.i0(513276126);
                String strD6 = ual.d0(fcb.D(pl2Var2), uu5Var19);
                uu5Var19.r(false);
                return strD6;
            case 22:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                uu5 uu5Var20 = (uu5) obj2;
                ((Integer) obj3).getClass();
                uu5Var20.i0(-1862402607);
                String strD7 = ual.d0(zBooleanValue2 ? R.string.watch_date_unknown : R.string.profile_watch_history, uu5Var20);
                uu5Var20.r(false);
                return strD7;
            case 23:
                pe6 pe6Var = (pe6) obj;
                uu5 uu5Var21 = (uu5) obj2;
                ((Integer) obj3).getClass();
                pe6Var.getClass();
                uu5Var21.i0(1188178661);
                int iOrdinal10 = pe6Var.a().ordinal();
                String strD8 = ual.d0(iOrdinal10 != 1 ? iOrdinal10 != 2 ? R.string.filter_all : R.string.filter_shows : R.string.filter_movies, uu5Var21);
                uu5Var21.r(false);
                return strD8;
            case 24:
                pl2 pl2Var3 = (pl2) obj;
                uu5 uu5Var22 = (uu5) obj2;
                ((Integer) obj3).getClass();
                pl2Var3.getClass();
                uu5Var22.i0(-1647280419);
                String strD9 = ual.d0(fcb.D(pl2Var3), uu5Var22);
                uu5Var22.r(false);
                return strD9;
            case 25:
                kz1 kz1Var = (kz1) obj;
                uu5 uu5Var23 = (uu5) obj2;
                ((Integer) obj3).getClass();
                kz1Var.getClass();
                uu5Var23.i0(-770577949);
                int iOrdinal11 = kz1Var.ordinal();
                if (iOrdinal11 == 0) {
                    i14 = R.string.share_card_screen_period_all_time;
                } else if (iOrdinal11 == 1) {
                    i14 = R.string.share_card_screen_period_year;
                } else {
                    if (iOrdinal11 != 2) {
                        qp3.c();
                        return null;
                    }
                    i14 = R.string.share_card_screen_period_month;
                }
                String strD10 = ual.d0(i14, uu5Var23);
                uu5Var23.r(false);
                return strD10;
            case 26:
                f5h f5hVar = (f5h) obj;
                uu5 uu5Var24 = (uu5) obj2;
                ((Integer) obj3).getClass();
                f5hVar.getClass();
                uu5Var24.i0(-2146094605);
                int iOrdinal12 = f5hVar.ordinal();
                if (iOrdinal12 == 0) {
                    i15 = R.string.share_card_screen_review;
                } else if (iOrdinal12 == 1) {
                    i15 = R.string.share_card_screen_text_description;
                } else {
                    if (iOrdinal12 != 2) {
                        qp3.c();
                        return null;
                    }
                    i15 = R.string.share_card_screen_text_none;
                }
                String strD11 = ual.d0(i15, uu5Var24);
                uu5Var24.r(false);
                return strD11;
            case 27:
                lib libVarI = ((sa9) obj2).I(((g63) obj3).a);
                int i23 = libVarI.t;
                int i24 = libVarI.q;
                Map mapSingletonMap = Collections.singletonMap(uuf.a, Integer.valueOf(i23 / 2));
                mapSingletonMap.getClass();
                return ((ab9) obj).a0(i24, i23, mapSingletonMap, new r20(libVarI, (byte) 12));
            case 28:
                ab9 ab9Var = (ab9) obj;
                sa9 sa9Var = (sa9) obj2;
                ab9Var.getClass();
                sa9Var.getClass();
                lib libVarI2 = sa9Var.I(g63.a(((g63) obj3).a, 0, 0, 0, 0, 10));
                int iN0 = ab9Var.N0(24.0f);
                return ab9Var.a0(iN0, iN0, np4.q, new l5(libVarI2, iN0, (byte) 9));
            default:
                String str = (String) obj;
                uu5 uu5Var25 = (uu5) obj2;
                ((Integer) obj3).getClass();
                str.getClass();
                uu5Var25.i0(36854775);
                for (k3b k3bVar4 : zti.b) {
                    if (e77.i(k3bVar4.q, str)) {
                        String strD12 = ual.d0(((Number) k3bVar4.t).intValue(), uu5Var25);
                        uu5Var25.r(false);
                        return strD12;
                    }
                }
                vbd.m("Collection contains no element matching the predicate.");
                return null;
        }
    }
}
