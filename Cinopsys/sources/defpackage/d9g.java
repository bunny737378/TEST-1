package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d9g implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ x9h u;
    public final /* synthetic */ gt5 v;

    public /* synthetic */ d9g(List list, x9h x9hVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = x9hVar;
        this.v = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        gt5 gt5Var = this.v;
        x9h x9hVar = this.u;
        List list = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    r4h.b(ual.d0(R.string.stats_select_year, uu5Var), leg.G0(pr9Var, 16.0f, 8.0f), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.h, uu5Var, 1572912, 0, 131004);
                    qt.a(null, null, ul8.N(-289539230, new d9g(list, x9hVar, gt5Var, b2), uu5Var), uu5Var, 3072, 7);
                    ayc.k(uu5Var, ttf.h(pr9Var, 32.0f));
                }
                break;
            default:
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.g(ao1Var) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                } else {
                    v56 v56Var = new v56(cz1.t0((ao1Var.c() - 32.0f) + 0.0f, 90.0f, 8.0f));
                    s1b s1bVar = new s1b(16.0f, 8.0f, 16.0f, 8.0f);
                    ee0 ee0Var = new ee0(8.0f, true, new ds());
                    ee0 ee0Var2 = new ee0(8.0f, true, new ds());
                    sr9 sr9VarH = ttf.h(pr9Var, 300.0f);
                    boolean zI = uu5Var2.i(list) | uu5Var2.i(x9hVar) | uu5Var2.g(gt5Var);
                    Object objT = uu5Var2.T();
                    if (zI || objT == a13.a) {
                        objT = new qxb((byte) 25, gt5Var, list, x9hVar);
                        uu5Var2.t0(objT);
                    }
                    jn4.n(v56Var, sr9VarH, null, s1bVar, ee0Var2, ee0Var, null, false, null, null, (gt5) objT, uu5Var2, 1772592, 1940);
                }
                break;
        }
        return woiVar;
    }
}
