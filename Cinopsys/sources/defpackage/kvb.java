package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kvb implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ String t;
    public final /* synthetic */ String u;

    public /* synthetic */ kvb(String str, String str2, byte b) {
        this.q = b;
        this.t = str;
        this.u = str2;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    uu5Var.b0();
                } else {
                    String str = this.t;
                    if (str == null) {
                        uu5Var.i0(-1365988360);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1365988359);
                        uh7.r(dtk.n(), ual.e0(R.string.profile_joined, new Object[]{str}, uu5Var), ual.e0(R.string.profile_member_since_desc, new Object[]{str}, uu5Var), uu5Var, 0, 0);
                        uu5Var.r(false);
                    }
                    String str2 = this.u;
                    if (str2 == null) {
                        uu5Var.i0(-1365722814);
                    } else {
                        uu5Var.i0(-1365722813);
                        uh7.r(q7b.N(), str2, null, uu5Var, 0, 4);
                    }
                    uu5Var.r(false);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    r4h.b(this.t, null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.h, uu5Var2, 1572864, 0, 131006);
                    String str3 = this.u;
                    if (str3 != null) {
                        uu5Var2.i0(-268060421);
                        mhg.s(0, uu5Var2, null, str3);
                    } else {
                        uu5Var2.i0(280083646);
                    }
                    uu5Var2.r(false);
                }
                break;
        }
        return woiVar;
    }
}
