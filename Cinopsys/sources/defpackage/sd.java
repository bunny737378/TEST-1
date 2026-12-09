package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sd implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;

    public /* synthetic */ sd(List list, byte b) {
        this.q = b;
        this.t = list;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.q;
        woi woiVar = woi.a;
        List list = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((u20) obj).getClass();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    rpe.v(list, leg.J0(pr9.q, 0.0f, 12.0f, 0.0f, 0.0f, 13), uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                int iIntValue2 = ((Integer) obj).intValue();
                uu5 uu5Var2 = (uu5) obj2;
                ((Integer) obj3).getClass();
                uu5Var2.i0(1205262477);
                String strM0 = cz1.m0((bh3) list.get(iIntValue2), uu5Var2);
                uu5Var2.r(false);
                return strM0;
            case 2:
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String strR0 = ql2.R0(this.t, " · ", null, null, null, 62);
                    zk4 zk4Var = sl8.a;
                    r4h.b(strR0, null, ((pl8) uu5Var3.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var3.k(zk4Var)).b.k, uu5Var3, 0, 24576, 114682);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    cyb cybVar = (cyb) ql2.N0(list.indexOf(cyb.w) - 1, list);
                    cyb cybVar2 = cyb.v;
                    pr9 pr9Var = pr9.q;
                    p7b.m(cybVar == cybVar2 ? pr9Var : leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), null, uu5Var4, 0);
                    ayc.k(uu5Var4, ttf.h(pr9Var, 16.0f));
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            default:
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        z6e.r((kxf) it.next(), uu5Var5, 0);
                    }
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
        }
    }
}
