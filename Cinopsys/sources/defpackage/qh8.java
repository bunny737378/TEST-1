package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qh8 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ MainActivity t;
    public final /* synthetic */ m7a u;
    public final /* synthetic */ cyf v;

    public /* synthetic */ qh8(m7a m7aVar, MainActivity mainActivity, cyf cyfVar) {
        this.q = (byte) 3;
        this.u = m7aVar;
        this.t = mainActivity;
        this.v = cyfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        m7a m7aVar = this.u;
        woi woiVar = woi.a;
        cyf cyfVar = this.v;
        MainActivity mainActivity = this.t;
        byte b2 = 2;
        byte b3 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = MainActivity.M0;
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    zc8.a(null, ul8.N(1186047366, new qh8(mainActivity, m7aVar, cyfVar, b3), uu5Var), uu5Var, 48);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                int i2 = MainActivity.M0;
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    wc8.a(null, ul8.N(192645611, new qh8(mainActivity, m7aVar, cyfVar, b2), uu5Var2), uu5Var2, 48);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i3 = MainActivity.M0;
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    zk4 zk4Var = rh9.a;
                    a6a a6aVar = mainActivity.X;
                    if (a6aVar == null) {
                        e77.X("navigationDataStore");
                        throw null;
                    }
                    ick.c(zk4Var.a(a6aVar), ul8.N(533073579, new qh8(m7aVar, mainActivity, cyfVar), uu5Var3), uu5Var3, 48);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                int i4 = MainActivity.M0;
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    a6a a6aVar2 = mainActivity.X;
                    if (a6aVar2 == null) {
                        e77.X("navigationDataStore");
                        throw null;
                    }
                    Object objT = uu5Var4.T();
                    jy1 jy1Var = a13.a;
                    if (objT == jy1Var) {
                        h4d h4dVar = mainActivity.p0;
                        if (h4dVar == null) {
                            e77.X("remoteConfigManager");
                            throw null;
                        }
                        objT = h4dVar.d();
                        uu5Var4.t0(objT);
                    }
                    epa epaVar = (epa) objT;
                    boolean zI = uu5Var4.i(mainActivity);
                    Object objT2 = uu5Var4.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new nh8(mainActivity, (byte) 5);
                        uu5Var4.t0(objT2);
                    }
                    et5 et5Var = (et5) objT2;
                    boolean zI2 = uu5Var4.i(mainActivity);
                    Object objT3 = uu5Var4.T();
                    if (zI2 || objT3 == jy1Var) {
                        objT3 = new sh8(mainActivity, (byte) 1);
                        uu5Var4.t0(objT3);
                    }
                    bki.a(this.u, a6aVar2, epaVar, et5Var, (gt5) objT3, uu5Var4, 0);
                    m7j m7jVar = mainActivity.l0;
                    if (m7jVar == null) {
                        e77.X("watchlistAddedNotices");
                        throw null;
                    }
                    xuh.n(m7jVar, cyfVar, uu5Var4, 48);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ qh8(MainActivity mainActivity, m7a m7aVar, cyf cyfVar, byte b) {
        this.q = b;
        this.t = mainActivity;
        this.u = m7aVar;
        this.v = cyfVar;
    }
}
