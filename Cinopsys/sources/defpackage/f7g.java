package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f7g implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ t8g t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ f7g(t8g t8gVar, et5 et5Var, byte b) {
        this.q = b;
        this.t = t8gVar;
        this.u = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        t8g t8gVar = this.t;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    o7g.E(ual.d0(R.string.calendar, uu5Var), t8gVar, et5Var, uu5Var, 0);
                }
                break;
            default:
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    o7g.E(ual.d0(R.string.stats_mosaic_see_all, uu5Var), t8gVar, et5Var, uu5Var, 0);
                }
                break;
        }
        return woiVar;
    }
}
