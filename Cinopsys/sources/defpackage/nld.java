package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nld implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ArrayList t;
    public final /* synthetic */ omd u;
    public final /* synthetic */ xld v;
    public final /* synthetic */ String w;

    public /* synthetic */ nld(ArrayList arrayList, omd omdVar, xld xldVar, String str, byte b) {
        this.q = b;
        this.t = arrayList;
        this.u = omdVar;
        this.v = xldVar;
        this.w = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        jy1 jy1Var = a13.a;
        omd omdVar = this.u;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    in4.c(384, ul8.N(-15781899, new nld(this.t, this.u, this.v, this.w, (byte) 9), uu5Var), uu5Var, null, ual.d0(R.string.filter_genres, uu5Var));
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    in4.c(384, ul8.N(287105492, new nld(this.t, this.u, this.v, this.w, (byte) 7), uu5Var2), uu5Var2, null, ual.d0(R.string.calendar_filter_certifications, uu5Var2));
                }
                break;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    in4.c(384, ul8.N(-1000679636, new nld(this.t, this.u, this.v, this.w, (byte) 10), uu5Var3), uu5Var3, null, ual.d0(R.string.filter_countries, uu5Var3));
                }
                break;
            case 3:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    in4.c(384, ul8.N(-1983673013, new nld(this.t, this.u, this.v, this.w, (byte) 8), uu5Var4), uu5Var4, null, ual.d0(R.string.calendar_filter_languages, uu5Var4));
                }
                break;
            case 4:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    in4.c(384, ul8.N(1579192656, new nld(this.t, this.u, this.v, this.w, (byte) 11), uu5Var5), uu5Var5, null, ual.d0(R.string.filter_networks, uu5Var5));
                }
                break;
            case 5:
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var6.b0();
                } else {
                    in4.c(384, ul8.N(-692275089, new nld(this.t, this.u, this.v, this.w, (byte) 6), uu5Var6), uu5Var6, null, ual.d0(R.string.calendar_filter_status, uu5Var6));
                }
                break;
            case 6:
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uu5Var7.b0();
                } else {
                    List list = omdVar.q;
                    xld xldVar = this.v;
                    boolean zI = uu5Var7.i(xldVar);
                    Object objT = uu5Var7.T();
                    if (zI || objT == jy1Var) {
                        wfb wfbVar = new wfb(1, xldVar, xld.class, "toggleStatus", "toggleStatus(Ljava/lang/String;)V", 0, (byte) 14);
                        uu5Var7.t0(wfbVar);
                        objT = wfbVar;
                    }
                    in4.l(this.t, list, (gt5) ((fu5) objT), this.w, null, uu5Var7, 0);
                }
                break;
            case 7:
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    uu5Var8.b0();
                } else {
                    List list2 = omdVar.o;
                    xld xldVar2 = this.v;
                    boolean zI2 = uu5Var8.i(xldVar2);
                    Object objT2 = uu5Var8.T();
                    if (zI2 || objT2 == jy1Var) {
                        wfb wfbVar2 = new wfb(1, xldVar2, xld.class, "toggleCertification", "toggleCertification(Ljava/lang/String;)V", 0, (byte) 11);
                        uu5Var8.t0(wfbVar2);
                        objT2 = wfbVar2;
                    }
                    in4.l(this.t, list2, (gt5) ((fu5) objT2), this.w, null, uu5Var8, 0);
                }
                break;
            case 8:
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    uu5Var9.b0();
                } else {
                    List list3 = omdVar.r;
                    xld xldVar3 = this.v;
                    boolean zI3 = uu5Var9.i(xldVar3);
                    Object objT3 = uu5Var9.T();
                    if (zI3 || objT3 == jy1Var) {
                        wfb wfbVar3 = new wfb(1, xldVar3, xld.class, "toggleLanguage", "toggleLanguage(Ljava/lang/String;)V", 0, (byte) 13);
                        uu5Var9.t0(wfbVar3);
                        objT3 = wfbVar3;
                    }
                    in4.l(this.t, list3, (gt5) ((fu5) objT3), this.w, null, uu5Var9, 0);
                }
                break;
            case 9:
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (!uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    uu5Var10.b0();
                } else {
                    List list4 = omdVar.d;
                    xld xldVar4 = this.v;
                    boolean zI4 = uu5Var10.i(xldVar4);
                    Object objT4 = uu5Var10.T();
                    if (zI4 || objT4 == jy1Var) {
                        wfb wfbVar4 = new wfb(1, xldVar4, xld.class, "toggleGenre", "toggleGenre(Ljava/lang/String;)V", 0, (byte) 10);
                        uu5Var10.t0(wfbVar4);
                        objT4 = wfbVar4;
                    }
                    in4.l(this.t, list4, (gt5) ((fu5) objT4), this.w, null, uu5Var10, 0);
                }
                break;
            case 10:
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (!uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    uu5Var11.b0();
                } else {
                    List list5 = omdVar.s;
                    xld xldVar5 = this.v;
                    boolean zI5 = uu5Var11.i(xldVar5);
                    Object objT5 = uu5Var11.T();
                    if (zI5 || objT5 == jy1Var) {
                        wfb wfbVar5 = new wfb(1, xldVar5, xld.class, "toggleCountry", "toggleCountry(Ljava/lang/String;)V", 0, (byte) 12);
                        uu5Var11.t0(wfbVar5);
                        objT5 = wfbVar5;
                    }
                    in4.l(this.t, list5, (gt5) ((fu5) objT5), this.w, null, uu5Var11, 0);
                }
                break;
            default:
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (!uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    uu5Var12.b0();
                } else {
                    List list6 = omdVar.p;
                    ArrayList arrayList = new ArrayList(rl2.t0(list6, 10));
                    Iterator it = list6.iterator();
                    while (it.hasNext()) {
                        arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                    }
                    xld xldVar6 = this.v;
                    boolean zI6 = uu5Var12.i(xldVar6);
                    Object objT6 = uu5Var12.T();
                    if (zI6 || objT6 == jy1Var) {
                        objT6 = new pld(xldVar6, (byte) 1);
                        uu5Var12.t0(objT6);
                    }
                    in4.l(this.t, arrayList, (gt5) objT6, this.w, null, uu5Var12, 0);
                }
                break;
        }
        return woiVar;
    }
}
