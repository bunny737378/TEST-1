package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uj3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ int u;

    public /* synthetic */ uj3(List list, int i, byte b) {
        this.q = b;
        this.t = list;
        this.u = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        int i = this.u;
        List<List> list = this.t;
        uu5 uu5Var = (uu5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                yy1.x(list, uu5Var, nal.K(i | 1));
                break;
            case 1:
                num.intValue();
                a18.I(list, uu5Var, nal.K(i | 1));
                break;
            default:
                int iIntValue = num.intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    for (List list2 : list) {
                        uu5Var.i0(-387902567);
                        Iterator it = ql2.q1(list2, i).iterator();
                        while (it.hasNext()) {
                            ((ut5) it.next()).p(uu5Var, 0);
                        }
                        uu5Var.r(false);
                        uu5Var.i0(-387900834);
                        int size = i - list2.size();
                        if (size < 0) {
                            size = 0;
                        }
                        for (int i2 = 0; i2 < size; i2++) {
                            tn1.a(6, uu5Var, pr9.q);
                        }
                        uu5Var.r(false);
                    }
                } else {
                    uu5Var.b0();
                }
                break;
        }
        return woiVar;
    }
}
