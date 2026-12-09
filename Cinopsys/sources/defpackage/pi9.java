package defpackage;

import j$.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pi9 implements ut5 {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ kj9 t;

    public /* synthetic */ pi9(kj9 kj9Var) {
        this.t = kj9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        kj9 kj9Var = this.t;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 54);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, xhdVarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    uu5Var.i0(-602739820);
                    Collection collection = kj9Var.g;
                    Iterator it = ql2.q1(collection, 3).iterator();
                    while (it.hasNext()) {
                        gk7.h((ne6) it.next(), uu5Var, 0);
                    }
                    uu5Var.r(false);
                    k0 k0Var = (k0) collection;
                    if (k0Var.b() > 3) {
                        uu5Var.i0(-1504956765);
                        r4h.b(bjb.C(k0Var.b() - 3, "+"), null, ((pl8) uu5Var.k(sl8.a)).a.s, null, qt.D(12), null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 1597440, 0, 262058);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1504688088);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                xg7.c(kj9Var, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ pi9(kj9 kj9Var, int i) {
        this.t = kj9Var;
    }
}
