package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class di implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ li u;
    public final /* synthetic */ e4a v;

    public /* synthetic */ di(List list, li liVar, e4a e4aVar, byte b) {
        this.q = b;
        this.t = list;
        this.u = liVar;
        this.v = e4aVar;
    }

    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        String strL;
        byte b = this.q;
        woi woiVar = woi.a;
        List list = this.t;
        e4a e4aVar = this.v;
        li liVar = this.u;
        jy1 jy1Var = a13.a;
        byte b2 = 0;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                int i = (iIntValue2 & 6) == 0 ? (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2 : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (!uu5Var.Y(i & 1, (i & 147) != 146)) {
                    uu5Var.b0();
                } else {
                    mi miVar = (mi) list.get(iIntValue);
                    uu5Var.i0(-1600447784);
                    if (miVar.c) {
                        strL = cg5.l(uu5Var, -1160003866, R.string.watchlist, uu5Var, false);
                    } else {
                        uu5Var.i0(-1160002392);
                        uu5Var.r(false);
                        strL = miVar.b;
                    }
                    boolean zI = e77.i(miVar.a, ((ei) e4aVar.getValue()).d);
                    boolean zI2 = uu5Var.i(liVar) | uu5Var.i(miVar);
                    Object objT = uu5Var.T();
                    if (zI2 || objT == jy1Var) {
                        objT = new zh(liVar, miVar, b2);
                        uu5Var.t0(objT);
                    }
                    as4.e(strL, zI, (et5) objT, null, false, null, uu5Var, 0, 56);
                    uu5Var.r(false);
                }
                break;
            default:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                int i2 = (iIntValue4 & 6) == 0 ? (uu5Var2.g(rl7Var2) ? 4 : 2) | iIntValue4 : iIntValue4;
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (!uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    uu5Var2.b0();
                } else {
                    pz7 pz7Var = (pz7) list.get(iIntValue3);
                    uu5Var2.i0(874820482);
                    String strH = wj7.H(pz7Var);
                    ei eiVar = (ei) e4aVar.getValue();
                    eiVar.getClass();
                    boolean zContains = eiVar.g.contains(strH);
                    String strD0 = ual.d0(R.string.add_from_lists_in_list, uu5Var2);
                    boolean z = !zContains;
                    ei eiVar2 = (ei) e4aVar.getValue();
                    eiVar2.getClass();
                    boolean zContains2 = eiVar2.h.contains(strH);
                    wv0 wv0Var = ((ei) e4aVar.getValue()).b;
                    boolean zH = uu5Var2.h(zContains) | uu5Var2.i(liVar) | uu5Var2.i(pz7Var);
                    Object objT2 = uu5Var2.T();
                    if (zH || objT2 == jy1Var) {
                        objT2 = new ai(zContains, liVar, pz7Var);
                        uu5Var2.t0(objT2);
                    }
                    et5 et5Var = (et5) objT2;
                    Object objT3 = uu5Var2.T();
                    if (objT3 == jy1Var) {
                        objT3 = bi.t;
                        uu5Var2.t0(objT3);
                    }
                    et5 et5Var2 = (et5) objT3;
                    Object objT4 = uu5Var2.T();
                    if (objT4 == jy1Var) {
                        objT4 = bi.u;
                        uu5Var2.t0(objT4);
                    }
                    et5 et5Var3 = (et5) objT4;
                    sr9 sr9VarB = pr9.q;
                    if (zContains) {
                        uu5Var2.i0(875673508);
                        sr9 sr9VarK = h8e.k(sr9VarB, 0.4f);
                        boolean zG = uu5Var2.g(strD0);
                        Object objT5 = uu5Var2.T();
                        if (zG || objT5 == jy1Var) {
                            objT5 = new ci(strD0, (byte) 0);
                            uu5Var2.t0(objT5);
                        }
                        sr9VarB = a8e.b(sr9VarK, false, (gt5) objT5);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(875817193);
                        uu5Var2.r(false);
                    }
                    a18.g(pz7Var, false, z, zContains2, false, wv0Var, et5Var, et5Var2, et5Var3, sr9VarB, uu5Var2, 113270832);
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
