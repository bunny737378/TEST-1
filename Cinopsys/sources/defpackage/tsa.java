package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class tsa implements vt5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ e4a B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte q;
    public final /* synthetic */ fta t;
    public final /* synthetic */ e4a u;
    public final /* synthetic */ tj2 v;
    public final /* synthetic */ ut5 w;
    public final /* synthetic */ String x;
    public final /* synthetic */ ut5 y;
    public final /* synthetic */ qt5 z;

    public /* synthetic */ tsa(tj2 tj2Var, fta ftaVar, gt5 gt5Var, String str, e4a e4aVar, et5 et5Var, ut5 ut5Var, ut5 ut5Var2, e4a e4aVar2, e4a e4aVar3) {
        this.q = (byte) 2;
        this.v = tj2Var;
        this.t = ftaVar;
        this.C = gt5Var;
        this.x = str;
        this.u = e4aVar;
        this.z = et5Var;
        this.w = ut5Var;
        this.y = ut5Var2;
        this.A = e4aVar2;
        this.B = e4aVar3;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        et5 et5Var;
        byte b = this.q;
        e4a e4aVar = this.B;
        e4a e4aVar2 = this.A;
        final ut5 ut5Var = this.w;
        fta ftaVar = this.t;
        woi woiVar = woi.a;
        jy1 jy1Var = a13.a;
        qt5 qt5Var = this.z;
        e4a e4aVar3 = this.u;
        final String str = this.x;
        Object obj4 = this.C;
        tj2 tj2Var = this.v;
        final byte b2 = 1;
        switch (b) {
            case 0:
                ut5 ut5Var2 = (ut5) qt5Var;
                e4a e4aVar4 = (e4a) obj4;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    String strD0 = ual.d0(R.string.watched, uu5Var);
                    jw6 jw6VarZ = rqh.z();
                    List list = ftaVar.m;
                    pl2 pl2Var = (pl2) e4aVar3.getValue();
                    boolean zG = uu5Var.g(e4aVar3);
                    Object objT = uu5Var.T();
                    if (zG || objT == jy1Var) {
                        objT = new vj3(e4aVar3, (byte) 25);
                        uu5Var.t0(objT);
                    }
                    gt5 gt5Var = (gt5) objT;
                    boolean zQ = k2a.q(e4aVar2, "profile_watched");
                    boolean zI = uu5Var.i(tj2Var);
                    Object objT2 = uu5Var.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new wsa(tj2Var, (byte) 1);
                        uu5Var.t0(objT2);
                    }
                    et5 et5Var2 = (et5) objT2;
                    boolean zG2 = uu5Var.g(ut5Var) | uu5Var.g(str);
                    Object objT3 = uu5Var.T();
                    if (zG2 || objT3 == jy1Var) {
                        objT3 = new gt5() { // from class: xsa
                            @Override // defpackage.gt5
                            public final Object j(Object obj5) {
                                c1e c1eVar;
                                c1e c1eVar2;
                                byte b3 = b2;
                                woi woiVar2 = woi.a;
                                String str2 = str;
                                ut5 ut5Var3 = ut5Var;
                                pl2 pl2Var2 = (pl2) obj5;
                                switch (b3) {
                                    case 0:
                                        pl2Var2.getClass();
                                        int iOrdinal = pl2Var2.ordinal();
                                        if (iOrdinal != 1) {
                                            c1eVar = iOrdinal != 2 ? c1e.B : c1e.w;
                                        } else {
                                            c1eVar = c1e.v;
                                        }
                                        ut5Var3.p(c1eVar, str2);
                                        break;
                                    default:
                                        pl2Var2.getClass();
                                        int iOrdinal2 = pl2Var2.ordinal();
                                        if (iOrdinal2 != 1) {
                                            c1eVar2 = iOrdinal2 != 2 ? c1e.A : c1e.t;
                                        } else {
                                            c1eVar2 = c1e.u;
                                        }
                                        ut5Var3.p(c1eVar2, str2);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var.t0(objT3);
                    }
                    gt5 gt5Var2 = (gt5) objT3;
                    Object objT4 = uu5Var.T();
                    if (objT4 == jy1Var) {
                        objT4 = new j15(e4aVar, e4aVar4, (byte) 6);
                        uu5Var.t0(objT4);
                    }
                    vbb.Z(strD0, jw6VarZ, list, false, pl2Var, gt5Var, zQ, et5Var2, gt5Var2, this.y, ut5Var2, (gt5) objT4, false, ftaVar.d, uu5Var, 3072, 0);
                }
                break;
            case 1:
                ut5 ut5Var3 = (ut5) qt5Var;
                e4a e4aVar5 = (e4a) obj4;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    String strD1 = ual.d0(R.string.watchlist, uu5Var2);
                    jw6 jw6VarO = nal.o();
                    List list2 = ftaVar.n;
                    pl2 pl2Var2 = (pl2) e4aVar3.getValue();
                    boolean zG3 = uu5Var2.g(e4aVar3);
                    Object objT5 = uu5Var2.T();
                    if (zG3 || objT5 == jy1Var) {
                        objT5 = new vj3(e4aVar3, (byte) 24);
                        uu5Var2.t0(objT5);
                    }
                    gt5 gt5Var3 = (gt5) objT5;
                    boolean zQ2 = k2a.q(e4aVar2, "profile_watchlist");
                    boolean zI2 = uu5Var2.i(tj2Var);
                    Object objT6 = uu5Var2.T();
                    if (zI2 || objT6 == jy1Var) {
                        objT6 = new wsa(tj2Var, (byte) 0);
                        uu5Var2.t0(objT6);
                    }
                    et5 et5Var3 = (et5) objT6;
                    boolean zG4 = uu5Var2.g(ut5Var) | uu5Var2.g(str);
                    Object objT7 = uu5Var2.T();
                    if (zG4 || objT7 == jy1Var) {
                        final byte b3 = 0;
                        objT7 = new gt5() { // from class: xsa
                            @Override // defpackage.gt5
                            public final Object j(Object obj5) {
                                c1e c1eVar;
                                c1e c1eVar2;
                                byte b4 = b3;
                                woi woiVar2 = woi.a;
                                String str2 = str;
                                ut5 ut5Var4 = ut5Var;
                                pl2 pl2Var3 = (pl2) obj5;
                                switch (b4) {
                                    case 0:
                                        pl2Var3.getClass();
                                        int iOrdinal = pl2Var3.ordinal();
                                        if (iOrdinal != 1) {
                                            c1eVar = iOrdinal != 2 ? c1e.B : c1e.w;
                                        } else {
                                            c1eVar = c1e.v;
                                        }
                                        ut5Var4.p(c1eVar, str2);
                                        break;
                                    default:
                                        pl2Var3.getClass();
                                        int iOrdinal2 = pl2Var3.ordinal();
                                        if (iOrdinal2 != 1) {
                                            c1eVar2 = iOrdinal2 != 2 ? c1e.A : c1e.t;
                                        } else {
                                            c1eVar2 = c1e.u;
                                        }
                                        ut5Var4.p(c1eVar2, str2);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var2.t0(objT7);
                    }
                    gt5 gt5Var4 = (gt5) objT7;
                    Object objT8 = uu5Var2.T();
                    if (objT8 == jy1Var) {
                        objT8 = new j15(e4aVar, e4aVar5, (byte) 5);
                        uu5Var2.t0(objT8);
                    }
                    vbb.Z(strD1, jw6VarO, list2, false, pl2Var2, gt5Var3, zQ2, et5Var3, gt5Var4, this.y, ut5Var3, (gt5) objT8, false, ftaVar.c, uu5Var2, 3072, 0);
                }
                break;
            default:
                gt5 gt5Var5 = (gt5) obj4;
                et5 et5Var4 = (et5) qt5Var;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    String strD2 = ual.d0(R.string.favourites, uu5Var3);
                    jw6 jw6VarS = gq4.S();
                    boolean zQ3 = k2a.q(e4aVar3, "profile_favourites");
                    boolean zI3 = uu5Var3.i(tj2Var);
                    Object objT9 = uu5Var3.T();
                    if (zI3 || objT9 == jy1Var) {
                        objT9 = new wsa(tj2Var, (byte) 7);
                        uu5Var3.t0(objT9);
                    }
                    et5 et5Var5 = (et5) objT9;
                    fta ftaVar2 = this.t;
                    if (ftaVar2.q) {
                        uu5Var3.i0(-738746844);
                        uu5Var3.r(false);
                        et5Var = null;
                    } else {
                        uu5Var3.i0(-738838263);
                        boolean zG5 = uu5Var3.g(gt5Var5) | uu5Var3.g(str);
                        Object objT10 = uu5Var3.T();
                        if (zG5 || objT10 == jy1Var) {
                            objT10 = new hn4((byte) 4, gt5Var5, str);
                            uu5Var3.t0(objT10);
                        }
                        et5Var = (et5) objT10;
                        uu5Var3.r(false);
                    }
                    vbb.c(strD2, jw6VarS, zQ3, et5Var5, et5Var, null, ul8.N(-1358247315, new pg0(ftaVar2, et5Var4, this.w, this.y, this.A, this.B), uu5Var3), uu5Var3, 1572864, 32);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ tsa(fta ftaVar, e4a e4aVar, tj2 tj2Var, ut5 ut5Var, String str, ut5 ut5Var2, ut5 ut5Var3, e4a e4aVar2, e4a e4aVar3, e4a e4aVar4, byte b) {
        this.q = b;
        this.t = ftaVar;
        this.u = e4aVar;
        this.v = tj2Var;
        this.w = ut5Var;
        this.x = str;
        this.y = ut5Var2;
        this.z = ut5Var3;
        this.A = e4aVar2;
        this.B = e4aVar3;
        this.C = e4aVar4;
    }
}
