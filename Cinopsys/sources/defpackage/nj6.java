package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class nj6 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ nj6(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.u;
        Object obj4 = this.t;
        switch (b) {
            case 0:
                int iIntValue = ((Number) obj2).intValue();
                return (x56) ((yb) obj4).g((fl7) obj, Integer.valueOf(iIntValue), ((List) obj3).get(iIntValue));
            case 1:
                uu5 uu5Var = (uu5) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (uu5Var.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    aab.y(((kb0) obj4) == ((kb0) obj3), null, null, false, null, uu5Var, 48, 60);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    String str = (String) obj4;
                    u47 u47Var = (u47) obj3;
                    str.getClass();
                    u47Var.getClass();
                    r4h.b(str.substring(u47Var.q, u47Var.t + 1), leg.G0(pr9.q, 12.0f, 10.0f), 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.j, uu5Var2, 48, 0, 131068);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
        }
    }
}
