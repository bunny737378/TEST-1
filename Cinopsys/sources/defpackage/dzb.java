package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dzb implements et5 {
    public final /* synthetic */ boolean q;
    public final /* synthetic */ a6a t;
    public final /* synthetic */ ne6 u;
    public final /* synthetic */ ut5 v;
    public final /* synthetic */ v30 w;
    public final /* synthetic */ wt5 x;

    public dzb(boolean z, a6a a6aVar, ne6 ne6Var, ut5 ut5Var, v30 v30Var, wt5 wt5Var) {
        this.q = z;
        this.t = a6aVar;
        this.u = ne6Var;
        this.v = ut5Var;
        this.w = v30Var;
        this.x = wt5Var;
    }

    @Override // defpackage.et5
    public final Object b() {
        ne6 ne6Var = this.u;
        boolean z = ne6Var.t;
        boolean z2 = this.q;
        ut5 ut5Var = this.v;
        if (z2) {
            String str = ne6Var.e;
            wh9 wh9Var = wh9.t;
            String str2 = ne6Var.g;
            rh9.a(this.t, str, wh9Var, str2 == null ? "" : str2, ne6Var.t, ne6Var.h, ne6Var.q, ne6Var.r, null, ne6Var.s, ne6Var.o, null, null, null, null, null, ne6Var.f, null, null, true, 228480);
            ut5Var.p(ne6Var.e, Boolean.valueOf(z));
        } else {
            boolean zA = ne6Var.a();
            String str3 = ne6Var.i;
            if (!zA) {
                Integer num = ne6Var.m;
                Integer num2 = ne6Var.n;
                if (str3 != null && num != null && num2 != null) {
                    this.x.n(str3, num, num2, ne6Var.j);
                }
            } else if (str3 != null) {
                wh9 wh9Var2 = wh9.t;
                String str4 = ne6Var.k;
                rh9.a(this.t, str3, wh9Var2, q6e.R(this.w, str4 != null ? str4 : "", ne6Var.l), ne6Var.t, null, ne6Var.q, ne6Var.r, null, null, ne6Var.o, null, null, null, null, null, ne6Var.j, null, null, true, 228752);
                ut5Var.p(str3, Boolean.valueOf(z));
            }
        }
        return woi.a;
    }
}
