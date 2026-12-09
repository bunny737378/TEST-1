package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class axa implements vt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ axa(wch wchVar, v2 v2Var, v2 v2Var2, v2 v2Var3, boolean z, cnh cnhVar, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, gt5 gt5Var3) {
        this.q = (byte) 2;
        this.t = wchVar;
        this.v = v2Var;
        this.w = v2Var2;
        this.x = v2Var3;
        this.u = z;
        this.y = cnhVar;
        this.z = gt5Var;
        this.A = gt5Var2;
        this.B = et5Var;
        this.C = gt5Var3;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        Object obj4 = this.C;
        Object obj5 = this.B;
        Object obj6 = this.A;
        Object obj7 = this.z;
        Object obj8 = this.y;
        Object obj9 = this.x;
        Object obj10 = this.w;
        Object obj11 = this.v;
        Object obj12 = this.t;
        switch (b) {
            case 0:
                pxa pxaVar = (pxa) obj12;
                qza qzaVar = (qza) obj11;
                tj2 tj2Var = (tj2) obj10;
                e4a e4aVar = (e4a) obj9;
                e4a e4aVar2 = (e4a) obj8;
                e4a e4aVar3 = (e4a) obj7;
                e4a e4aVar4 = (e4a) obj6;
                e4a e4aVar5 = (e4a) obj5;
                e4a e4aVar6 = (e4a) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    String strD0 = ual.d0(R.string.watchlist, uu5Var);
                    jw6 jw6VarO = nal.o();
                    mx6 mx6Var = pxaVar.y;
                    pl2 pl2Var = pxaVar.A;
                    boolean zI = uu5Var.i(qzaVar);
                    Object objT = uu5Var.T();
                    if (zI || objT == jy1Var) {
                        objT = new wc9(1, qzaVar, qza.class, "setWatchlistRailTab", "setWatchlistRailTab(Lcom/cinopsys/movieshows/ui/screens/profile/CollectionTypeFilter;)V", 0, (byte) 22);
                        uu5Var.t0(objT);
                    }
                    gt5 gt5Var = (gt5) ((fu5) objT);
                    boolean z = !((Set) e4aVar2.getValue()).contains("profile_watchlist");
                    boolean zI2 = uu5Var.i(tj2Var);
                    Object objT2 = uu5Var.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new wsa(tj2Var, (byte) 16);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var = (et5) objT2;
                    boolean zG = uu5Var.g(e4aVar);
                    Object objT3 = uu5Var.T();
                    if (zG || objT3 == jy1Var) {
                        objT3 = new vj3(e4aVar, (byte) 27);
                        uu5Var.t0(objT3);
                    }
                    gt5 gt5Var2 = (gt5) objT3;
                    ut5 ut5Var = (ut5) e4aVar3.getValue();
                    ut5 ut5Var2 = (ut5) e4aVar4.getValue();
                    Object objT4 = uu5Var.T();
                    if (objT4 == jy1Var) {
                        objT4 = new j15(e4aVar5, e4aVar6, (byte) 10);
                        uu5Var.t0(objT4);
                    }
                    vbb.Z(strD0, jw6VarO, mx6Var, this.u, pl2Var, gt5Var, z, et5Var, gt5Var2, ut5Var, ut5Var2, (gt5) objT4, true, false, uu5Var, 0, 8192);
                }
                break;
            case 1:
                pxa pxaVar2 = (pxa) obj12;
                qza qzaVar2 = (qza) obj11;
                tj2 tj2Var2 = (tj2) obj10;
                e4a e4aVar7 = (e4a) obj9;
                e4a e4aVar8 = (e4a) obj8;
                e4a e4aVar9 = (e4a) obj7;
                e4a e4aVar10 = (e4a) obj6;
                e4a e4aVar11 = (e4a) obj5;
                e4a e4aVar12 = (e4a) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    String strD1 = ual.d0(R.string.watched, uu5Var2);
                    jw6 jw6VarZ = rqh.z();
                    mx6 mx6Var2 = pxaVar2.x;
                    pl2 pl2Var2 = pxaVar2.z;
                    boolean zI3 = uu5Var2.i(qzaVar2);
                    Object objT5 = uu5Var2.T();
                    if (zI3 || objT5 == jy1Var) {
                        objT5 = new wc9(1, qzaVar2, qza.class, "setWatchedRailTab", "setWatchedRailTab(Lcom/cinopsys/movieshows/ui/screens/profile/CollectionTypeFilter;)V", 0, (byte) 21);
                        uu5Var2.t0(objT5);
                    }
                    gt5 gt5Var3 = (gt5) ((fu5) objT5);
                    boolean z2 = !((Set) e4aVar8.getValue()).contains("profile_watched");
                    boolean zI4 = uu5Var2.i(tj2Var2);
                    Object objT6 = uu5Var2.T();
                    if (zI4 || objT6 == jy1Var) {
                        objT6 = new wsa(tj2Var2, (byte) 12);
                        uu5Var2.t0(objT6);
                    }
                    et5 et5Var2 = (et5) objT6;
                    boolean zG2 = uu5Var2.g(e4aVar7);
                    Object objT7 = uu5Var2.T();
                    if (zG2 || objT7 == jy1Var) {
                        objT7 = new vj3(e4aVar7, (byte) 26);
                        uu5Var2.t0(objT7);
                    }
                    gt5 gt5Var4 = (gt5) objT7;
                    ut5 ut5Var3 = (ut5) e4aVar9.getValue();
                    ut5 ut5Var4 = (ut5) e4aVar10.getValue();
                    Object objT8 = uu5Var2.T();
                    if (objT8 == jy1Var) {
                        objT8 = new j15(e4aVar11, e4aVar12, (byte) 9);
                        uu5Var2.t0(objT8);
                    }
                    vbb.Z(strD1, jw6VarZ, mx6Var2, this.u, pl2Var2, gt5Var3, z2, et5Var2, gt5Var4, ut5Var3, ut5Var4, (gt5) objT8, true, false, uu5Var2, 0, 8192);
                }
                break;
            default:
                wch wchVar = (wch) obj12;
                v2 v2Var = (v2) obj11;
                v2 v2Var2 = (v2) obj10;
                v2 v2Var3 = (v2) obj9;
                cnh cnhVar = (cnh) obj8;
                gt5 gt5Var5 = (gt5) obj7;
                gt5 gt5Var6 = (gt5) obj6;
                et5 et5Var3 = (et5) obj5;
                gt5 gt5Var7 = (gt5) obj4;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    h6e.T(wchVar, null, 0.0f, null, uu5Var3, 0, 14);
                    List list = cnhVar != null ? cnhVar.F : null;
                    if (list == null) {
                        list = mp4.q;
                    }
                    ry1.i(v2Var, v2Var2, v2Var3, this.u, null, list, gt5Var5, gt5Var6, et5Var3, gt5Var7, uu5Var3, 0, 16);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ axa(pxa pxaVar, boolean z, qza qzaVar, tj2 tj2Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4, e4a e4aVar5, e4a e4aVar6, byte b) {
        this.q = b;
        this.t = pxaVar;
        this.u = z;
        this.v = qzaVar;
        this.w = tj2Var;
        this.x = e4aVar;
        this.y = e4aVar2;
        this.z = e4aVar3;
        this.A = e4aVar4;
        this.B = e4aVar5;
        this.C = e4aVar6;
    }
}
