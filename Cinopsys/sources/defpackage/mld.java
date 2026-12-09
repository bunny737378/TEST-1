package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mld implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ omd t;
    public final /* synthetic */ xld u;

    public /* synthetic */ mld(omd omdVar, xld xldVar, int i) {
        this.q = (byte) 7;
        this.t = omdVar;
        this.u = xldVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        int i;
        int i2;
        byte b = this.q;
        byte b2 = 4;
        nmd nmdVar = nmd.u;
        cz2 cz2VarN = null;
        xld xldVar = this.u;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        omd omdVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    String strD0 = ual.d0(R.string.calendar_filter_runtime, uu5Var);
                    List list = zwf.a;
                    Integer num = omdVar.g;
                    Integer num2 = omdVar.h;
                    xld xldVar2 = this.u;
                    boolean zI = uu5Var.i(xldVar2);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        eb1 eb1Var = new eb1(2, xldVar2, xld.class, "setRuntimes", "setRuntimes(Ljava/lang/Integer;Ljava/lang/Integer;)V", 0, (byte) 22);
                        uu5Var.t0(eb1Var);
                        objT = eb1Var;
                    }
                    gq4.w(strD0, list, num, num2, 0, 360, (ut5) ((fu5) objT), uu5Var, 221184);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    String strD1 = ual.d0(R.string.trakt_rating, uu5Var2);
                    List list2 = zwf.b;
                    Integer num3 = omdVar.i;
                    Integer num4 = omdVar.j;
                    xld xldVar3 = this.u;
                    boolean zI2 = uu5Var2.i(xldVar3);
                    Object objT2 = uu5Var2.T();
                    if (zI2 || objT2 == jy1Var) {
                        eb1 eb1Var2 = new eb1(2, xldVar3, xld.class, "setTraktRating", "setTraktRating(Ljava/lang/Integer;Ljava/lang/Integer;)V", 0, (byte) 23);
                        uu5Var2.t0(eb1Var2);
                        objT2 = eb1Var2;
                    }
                    gq4.w(strD1, list2, num3, num4, 0, 100, (ut5) ((fu5) objT2), uu5Var2, 221184);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    String strD2 = ual.d0(R.string.smart_list_imdb_rating, uu5Var3);
                    Double d = omdVar.k;
                    Double d2 = omdVar.l;
                    xld xldVar4 = this.u;
                    boolean zI3 = uu5Var3.i(xldVar4);
                    Object objT3 = uu5Var3.T();
                    if (zI3 || objT3 == jy1Var) {
                        eb1 eb1Var3 = new eb1(2, xldVar4, xld.class, "setImdbRating", "setImdbRating(Ljava/lang/Double;Ljava/lang/Double;)V", 0, (byte) 24);
                        uu5Var3.t0(eb1Var3);
                        objT3 = eb1Var3;
                    }
                    aab.i(strD2, d, d2, (ut5) ((fu5) objT3), uu5Var3, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    String strD3 = ual.d0(R.string.saved_filter_tmdb_rating, uu5Var4);
                    Double d3 = omdVar.m;
                    Double d4 = omdVar.n;
                    xld xldVar5 = this.u;
                    boolean zI4 = uu5Var4.i(xldVar5);
                    Object objT4 = uu5Var4.T();
                    if (zI4 || objT4 == jy1Var) {
                        objT4 = new eb1(2, xldVar5, xld.class, "setTmdbRating", "setTmdbRating(Ljava/lang/Double;Ljava/lang/Double;)V", 0, (byte) 16);
                        uu5Var4.t0(objT4);
                    }
                    aab.i(strD3, d3, d4, (ut5) ((fu5) objT4), uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.i0(982212091);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : nkd.x) {
                        if (!((nkd) obj3).u || omdVar.a == nmdVar) {
                            arrayList.add(obj3);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj4 = arrayList.get(i3);
                        i3++;
                        nkd nkdVar = (nkd) obj4;
                        switch (nkdVar.ordinal()) {
                            case 0:
                                i = R.string.chart_trending;
                                break;
                            case 1:
                                i = R.string.chart_popular;
                                break;
                            case 2:
                                i = R.string.chart_anticipated;
                                break;
                            case 3:
                                i = R.string.chart_most_watched;
                                break;
                            case 4:
                                i = R.string.chart_most_favorited;
                                break;
                            case 5:
                                i = R.string.chart_most_collected;
                                break;
                            case 6:
                                i = R.string.chart_box_office;
                                break;
                            default:
                                qp3.c();
                                return null;
                        }
                        arrayList2.add(new k3b(nkdVar, ual.d0(i, uu5Var5)));
                    }
                    uu5Var5.r(false);
                    nkd nkdVar2 = omdVar.b;
                    boolean zI5 = uu5Var5.i(xldVar);
                    Object objT5 = uu5Var5.T();
                    if (zI5 || objT5 == jy1Var) {
                        objT5 = new pld(xldVar, (byte) 2);
                        uu5Var5.t0(objT5);
                    }
                    in4.o(arrayList2, nkdVar2, (gt5) objT5, null, false, uu5Var5, 3072, 48);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var6.i0(1022660511);
                    ws4<dmd> ws4Var = dmd.v;
                    ArrayList arrayList3 = new ArrayList(rl2.t0(ws4Var, 10));
                    for (dmd dmdVar : ws4Var) {
                        int iOrdinal = dmdVar.ordinal();
                        if (iOrdinal == 0) {
                            i2 = R.string.period_daily;
                        } else if (iOrdinal == 1) {
                            i2 = R.string.period_weekly;
                        } else if (iOrdinal == 2) {
                            i2 = R.string.period_monthly;
                        } else if (iOrdinal == 3) {
                            i2 = R.string.period_yearly;
                        } else {
                            if (iOrdinal != 4) {
                                qp3.c();
                                return null;
                            }
                            i2 = R.string.period_all;
                        }
                        arrayList3.add(new k3b(dmdVar, ual.d0(i2, uu5Var6)));
                    }
                    uu5Var6.r(false);
                    dmd dmdVar2 = omdVar.c;
                    boolean zI6 = uu5Var6.i(xldVar);
                    Object objT6 = uu5Var6.T();
                    if (zI6 || objT6 == jy1Var) {
                        objT6 = new pld(xldVar, (byte) 0);
                        uu5Var6.t0(objT6);
                    }
                    in4.o(arrayList3, dmdVar2, (gt5) objT6, null, false, uu5Var6, 3072, 48);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    List listO = bn1.O(new k3b(nmdVar, ual.d0(R.string.movies, uu5Var7)), new k3b(nmd.v, ual.d0(R.string.shows, uu5Var7)));
                    nmd nmdVar2 = omdVar.a;
                    xld xldVar6 = this.u;
                    boolean zI7 = uu5Var7.i(xldVar6);
                    Object objT7 = uu5Var7.T();
                    if (zI7 || objT7 == jy1Var) {
                        wfb wfbVar = new wfb(1, xldVar6, xld.class, "setSection", "setSection(Lcom/cinopsys/movieshows/domain/savedfilter/SavedFilterSection;)V", 0, (byte) 17);
                        uu5Var7.t0(wfbVar);
                        objT7 = wfbVar;
                    }
                    in4.m(listO, nmdVar2, (gt5) ((fu5) objT7), null, false, null, uu5Var7, 0, 56);
                    cz2 cz2VarN2 = ul8.N(1989846672, new mld(omdVar, xldVar6, b2), uu5Var7);
                    if (omdVar.b.t) {
                        uu5Var7.i0(-1473550793);
                        cz2VarN = ul8.N(693800820, new mld(omdVar, xldVar6, (byte) 5), uu5Var7);
                        uu5Var7.r(false);
                    } else {
                        uu5Var7.i0(-1473178545);
                        uu5Var7.r(false);
                    }
                    in4.e(null, cz2VarN2, cz2VarN, uu5Var7, 48, 1);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                aab.Q(omdVar, xldVar, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ mld(omd omdVar, xld xldVar, byte b) {
        this.q = b;
        this.t = omdVar;
        this.u = xldVar;
    }
}
