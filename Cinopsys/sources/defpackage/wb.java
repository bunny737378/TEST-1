package defpackage;

import com.cinopsys.movieshows.R;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wb implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;

    public /* synthetic */ wb(e4a e4aVar, byte b) {
        this.q = b;
        this.t = e4aVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        String strL;
        byte b = this.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ac.b(((cre) e4aVar.getValue()).a, ((cre) e4aVar.getValue()).b, uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    r4h.b(ual.d0(((ei) e4aVar.getValue()).b() ? R.string.cd_deselect_all : R.string.cd_select_all, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var2, 0, 0, 262142);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    r4h.b(ual.e0(R.string.add_from_lists_add, new Object[]{Integer.valueOf(((ei) e4aVar.getValue()).h.size())}, uu5Var3), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var3.k(sl8.a)).b.m, uu5Var3, 1572864, 0, 131006);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                il5 il5Var = (il5) obj;
                uu5 uu5Var4 = (uu5) obj2;
                ((Integer) obj3).getClass();
                il5Var.getClass();
                uu5Var4.i0(-1424665176);
                int iOrdinal = il5Var.ordinal();
                if (iOrdinal == 0) {
                    uu5Var4.i0(666668800);
                    int iB = ((k0) ((jl5) e4aVar.getValue()).b).b();
                    if (iB > 0) {
                        uu5Var4.i0(209419103);
                        strL = ual.e0(R.string.incoming_requests_count, new Object[]{Integer.valueOf(iB)}, uu5Var4);
                        uu5Var4.r(false);
                    } else {
                        strL = cg5.l(uu5Var4, 209534485, R.string.incoming, uu5Var4, false);
                    }
                    uu5Var4.r(false);
                } else {
                    if (iOrdinal != 1) {
                        throw q8k.g(991334595, uu5Var4, false);
                    }
                    uu5Var4.i0(667016930);
                    int iB2 = ((k0) ((jl5) e4aVar.getValue()).c).b();
                    if (iB2 > 0) {
                        uu5Var4.i0(-1577825239);
                        strL = ual.e0(R.string.pending_requests_count, new Object[]{Integer.valueOf(iB2)}, uu5Var4);
                        uu5Var4.r(false);
                    } else {
                        strL = cg5.l(uu5Var4, -1577710849, R.string.pending, uu5Var4, false);
                    }
                    uu5Var4.r(false);
                }
                uu5Var4.r(false);
                return strL;
            case 4:
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    String str = (String) e4aVar.getValue();
                    String strD0 = ual.d0(R.string.followed_people_search_hint, uu5Var5);
                    sr9 sr9VarJ0 = leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, 0.0f, 0.0f, 8.0f, 7);
                    Object objT = uu5Var5.T();
                    if (objT == jy1Var) {
                        objT = new vj3(e4aVar, (byte) 18);
                        uu5Var5.t0(objT);
                    }
                    gt5 gt5Var = (gt5) objT;
                    Object objT2 = uu5Var5.T();
                    if (objT2 == jy1Var) {
                        objT2 = new ss5(e4aVar, (byte) 25);
                        uu5Var5.t0(objT2);
                    }
                    as4.d(str, gt5Var, strD0, sr9VarJ0, (et5) objT2, uu5Var5, 27696);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    Object objT3 = uu5Var6.T();
                    if (objT3 == jy1Var) {
                        objT3 = new my9(e4aVar, (byte) 6);
                        uu5Var6.t0(objT3);
                    }
                    ick.g((et5) objT3, null, false, null, null, null, dok.k0, uu5Var6, 1572870, 62);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    for (int i = 1; i < 11; i++) {
                        boolean zContains = ((Set) e4aVar.getValue()).contains(Integer.valueOf(i));
                        boolean zG = uu5Var7.g(e4aVar) | uu5Var7.e(i);
                        Object objT4 = uu5Var7.T();
                        if (zG || objT4 == jy1Var) {
                            objT4 = new ni9(i, e4aVar);
                            uu5Var7.t0(objT4);
                        }
                        n7b.x(i, 0, (et5) objT4, uu5Var7, zContains);
                    }
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var8.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    boolean zG2 = uu5Var8.g(e4aVar);
                    Object objT5 = uu5Var8.T();
                    if (zG2 || objT5 == jy1Var) {
                        objT5 = new t7g(e4aVar, (byte) 8);
                        uu5Var8.t0(objT5);
                    }
                    ick.g((et5) objT5, null, false, null, null, null, wpa.v0, uu5Var8, 1572864, 62);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
        }
    }
}
