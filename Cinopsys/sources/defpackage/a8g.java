package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a8g implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ kg7 t;
    public final /* synthetic */ t8g u;
    public final /* synthetic */ k9g v;

    public /* synthetic */ a8g(kg7 kg7Var, t8g t8gVar, k9g k9gVar, byte b) {
        this.q = b;
        this.t = kg7Var;
        this.u = t8gVar;
        this.v = k9gVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        kg7 kg7Var = this.t;
        byte b2 = 1;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    dq4.a(leg.H0(ttf.f(pr9Var, 1.0f), 16.0f, 0.0f, 2), new ee0(12.0f, true, new ds()), new ee0(12.0f, true, new ds()), null, h9g.n(uu5Var) ? 1 : 2, 0, ul8.N(1445571105, new a8g(kg7Var, this.u, this.v, b2), uu5Var), uu5Var, 1572864, 40);
                }
                break;
            default:
                wi5 wi5Var = (wi5) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                wi5Var.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= uu5Var2.g(wi5Var) ? 4 : 2;
                }
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 19) != 18)) {
                    uu5Var2.b0();
                } else {
                    int i = kg7Var.a;
                    int i2 = kg7Var.b;
                    sr9 sr9VarB = wi5Var.b(1.0f, pr9Var, true);
                    t8g t8gVar = this.u;
                    k9g k9gVar = this.v;
                    d8g.c(R.string.last_7_days, i, i2, t8gVar, k9gVar, sr9VarB, uu5Var2, 0);
                    d8g.c(R.string.last_30_days, kg7Var.c, kg7Var.d, t8gVar, k9gVar, wi5Var.b(1.0f, pr9Var, true), uu5Var2, 0);
                }
                break;
        }
        return woiVar;
    }
}
