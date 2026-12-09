package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class z25 {
    public static final z25 c = new z25(tp4.q, new sy(2, null, 3));
    public final Set a;
    public final ut5 b;

    public z25(Set set, ut5 ut5Var) {
        this.a = set;
        this.b = ut5Var;
    }

    public static Object a(List list, ut5 ut5Var, la3 la3Var) {
        Object objQ = bv3.q(la3Var, new iw1((byte) 4, (ja3) null, (Object) list, (Object) ut5Var));
        return objQ == jc3.q ? objQ : woi.a;
    }

    public final Set b() {
        return this.a;
    }

    public final ut5 c() {
        return this.b;
    }

    public final List d(ArrayList arrayList) {
        return ql2.y1(cce.l0(this.a, ql2.D1(arrayList)));
    }
}
