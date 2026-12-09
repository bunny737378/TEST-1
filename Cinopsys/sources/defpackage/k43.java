package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k43 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ String u;

    public /* synthetic */ k43(byte b, String str, boolean z) {
        this.q = b;
        this.t = z;
        this.u = str;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        uu5 uu5Var2;
        byte b = this.q;
        woi woiVar = woi.a;
        pr9 pr9Var = pr9.q;
        boolean z = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    if (z) {
                        uu5Var3.i0(-46048013);
                        r4c.a(ttf.p(pr9Var, 18.0f), ((pl8) uu5Var3.k(sl8.a)).a.b, 2.0f, 0L, 0, 0.0f, uu5Var3, 384, 56);
                        uu5Var = uu5Var3;
                        ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var3;
                        uu5Var.i0(-45589616);
                        uu5Var.r(false);
                    }
                    String strD0 = this.u;
                    if (strD0 == null) {
                        uu5Var.i0(-1248394184);
                        strD0 = ual.d0(z ? R.string.deleting : R.string.delete, uu5Var);
                    } else {
                        uu5Var.i0(-1248394680);
                    }
                    uu5Var.r(false);
                    r4h.b(strD0, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 1572864, 0, 131006);
                }
                break;
            default:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var4.b0();
                } else {
                    if (z) {
                        uu5Var4.i0(-1225288333);
                        r4c.a(ttf.p(pr9Var, 20.0f), ((pl8) uu5Var4.k(sl8.a)).a.b, 2.0f, 0L, 0, 0.0f, uu5Var4, 384, 56);
                        uu5Var2 = uu5Var4;
                        ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var4;
                        uu5Var2.i0(-1225035590);
                        uu5Var2.r(false);
                    }
                    r4h.b(this.u, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.h, uu5Var2, 1572864, 0, 131006);
                }
                break;
        }
        return woiVar;
    }
}
