package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hz2 implements vt5 {
    public final /* synthetic */ byte q;

    public /* synthetic */ hz2(byte b) {
        this.q = b;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                wxf wxfVar = (wxf) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                wxfVar.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= uu5Var.g(wxfVar) ? 4 : 2;
                }
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                    uu5Var.b0();
                } else {
                    h7e.x(wxfVar, null, null, 0L, 0L, 0L, 0L, 0L, uu5Var, iIntValue & 14);
                }
                break;
            case 1:
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var2.b0();
                } else {
                    e77.e(0, uu5Var2, null);
                }
                break;
            case 2:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    uu5Var3.b0();
                } else {
                    r4h.b(ual.d0(R.string.list_filter_clear, uu5Var3), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var3, 0, 0, 262142);
                }
                break;
            case 3:
                ut5 ut5Var = (ut5) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= uu5Var4.i(ut5Var) ? 4 : 2;
                }
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    uu5Var4.b0();
                } else {
                    ut5Var.p(uu5Var4, Integer.valueOf(iIntValue4 & 14));
                }
                break;
            default:
                ((Throwable) obj).getClass();
                ((woi) obj2).getClass();
                ((yb3) obj3).getClass();
                break;
        }
        return woiVar;
    }
}
