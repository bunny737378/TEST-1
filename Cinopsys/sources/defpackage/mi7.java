package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class mi7 extends zh7 {
    public final /* synthetic */ pi7 b;
    public final /* synthetic */ ut5 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi7(pi7 pi7Var, ut5 ut5Var, String str) {
        super(str);
        this.b = pi7Var;
        this.c = ut5Var;
    }

    @Override // defpackage.wa9
    public final xa9 b(ab9 ab9Var, List list, long j) {
        pi7 pi7Var = this.b;
        ki7 ki7Var = pi7Var.z;
        ki7Var.q = ab9Var.getLayoutDirection();
        ki7Var.t = ab9Var.b();
        ki7Var.u = ab9Var.r0();
        boolean zU0 = ab9Var.u0();
        ut5 ut5Var = this.c;
        if (zU0 || pi7Var.q.A == null) {
            pi7Var.v = 0;
            xa9 xa9Var = (xa9) ut5Var.p(ki7Var, new g63(j));
            return new li7(xa9Var, pi7Var, pi7Var.v, xa9Var, (byte) 1);
        }
        pi7Var.w = 0;
        xa9 xa9Var2 = (xa9) ut5Var.p(pi7Var.A, new g63(j));
        return new li7(xa9Var2, pi7Var, pi7Var.w, xa9Var2, (byte) 0);
    }
}
