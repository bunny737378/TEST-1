package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class j21 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ome t;
    public final /* synthetic */ et5 u;

    public /* synthetic */ j21(ome omeVar, et5 et5Var, byte b) {
        this.q = b;
        this.t = omeVar;
        this.u = et5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        et5 et5Var = this.u;
        ome omeVar = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    o7g.v(0, et5Var, uu5Var, omeVar.N == null);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    a7e.H(ual.d0(R.string.share_card_screen_passage, uu5Var2), omeVar.G, et5Var, uu5Var2, 0);
                }
                break;
        }
        return woiVar;
    }
}
