package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gne implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ String u;
    public final /* synthetic */ deb v;
    public final /* synthetic */ gt5 w;

    public /* synthetic */ gne(mx6 mx6Var, String str, deb debVar, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = str;
        this.v = debVar;
        this.w = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    a7e.h0(0, uu5Var, ual.d0(R.string.app_icon_title, uu5Var));
                    dq4.a(leg.J0(leg.H0(pr9.q, 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7), new ee0(12.0f, true, new ds()), new ee0(12.0f, true, new ds()), null, 0, 0, ul8.N(-1407997004, new gne(this.t, this.u, this.v, this.w, (byte) 1), uu5Var), uu5Var, 1573302, 56);
                } else {
                    uu5Var.b0();
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    for (String str : this.t) {
                        ha0 ha0VarA = ia0.a(str);
                        boolean zI = e77.i(str, this.u);
                        boolean z = !this.v.contains(str);
                        gt5 gt5Var = this.w;
                        boolean zG = uu5Var2.g(gt5Var) | uu5Var2.g(str);
                        Object objT = uu5Var2.T();
                        if (zG || objT == a13.a) {
                            objT = new hn4((byte) 9, gt5Var, str);
                            uu5Var2.t0(objT);
                        }
                        k2g.d(ha0VarA, zI, z, (et5) objT, uu5Var2, 0);
                    }
                } else {
                    uu5Var2.b0();
                }
                break;
        }
        return woiVar;
    }
}
