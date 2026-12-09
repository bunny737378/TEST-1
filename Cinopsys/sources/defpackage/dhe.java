package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dhe implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ et5 t;

    public /* synthetic */ dhe(int i, et5 et5Var) {
        this.q = (byte) 1;
        this.t = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        et5 et5Var = this.t;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    a7e.Y(et5Var, uu5Var, 0);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                h6e.L(et5Var, (uu5) obj, nal.K(1));
                break;
            case 2:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    a7e.e0(ual.d0(R.string.settings_spoilers_title, uu5Var2), et5Var, uu5Var2, 0);
                }
                break;
            case 3:
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    m26.f(leg.J0(pr9.q, 8.0f, 8.0f, 0.0f, 0.0f, 12), ul8.N(-979767564, new k21(et5Var, (byte) 12), uu5Var3), uu5Var3, 48, 0);
                }
                break;
            case 4:
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    m26.g(0, 6, this.t, uu5Var4, null, null);
                }
                break;
            default:
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    a7e.e0(ual.d0(R.string.settings_tips_features, uu5Var5), et5Var, uu5Var5, 0);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ dhe(et5 et5Var, byte b) {
        this.q = b;
        this.t = et5Var;
    }
}
