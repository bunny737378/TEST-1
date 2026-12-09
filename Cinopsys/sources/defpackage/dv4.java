package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class dv4 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Double t;

    public /* synthetic */ dv4(Double d, byte b) {
        this.q = b;
        this.t = d;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        String strL;
        byte b = this.q;
        woi woiVar = woi.a;
        int i = R.string.rate;
        Double d = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    jw6 jw6VarT0 = d != null ? a7e.T0() : s6e.G();
                    pr9 pr9Var = pr9.q;
                    rs6.a(jw6VarT0, null, ttf.p(pr9Var, 18.0f), 0L, uu5Var, 48, 8);
                    ayc.k(uu5Var, ttf.t(pr9Var, 6.0f));
                    if (d != null) {
                        double dDoubleValue = d.doubleValue();
                        strL = dDoubleValue % 1.0d == 0.0d ? String.valueOf((int) dDoubleValue) : String.valueOf(dDoubleValue);
                    } else {
                        strL = null;
                    }
                    if (strL == null) {
                        strL = cg5.l(uu5Var, 1261341144, R.string.rate, uu5Var, false);
                    } else {
                        uu5Var.i0(1261339811);
                        uu5Var.r(false);
                    }
                    r4h.b(strL, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.n, uu5Var, 0, 0, 131070);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    if (d != null) {
                        i = R.string.update_rating;
                    }
                    r4h.b(ual.d0(i, uu5Var2), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.m, uu5Var2, 1572864, 0, 131006);
                }
                break;
        }
        return woiVar;
    }
}
