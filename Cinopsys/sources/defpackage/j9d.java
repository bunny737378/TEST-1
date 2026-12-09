package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j9d implements ls7 {
    public final /* synthetic */ cs7 q;
    public final /* synthetic */ o1d t;
    public final /* synthetic */ hc3 u;
    public final /* synthetic */ cs7 v;
    public final /* synthetic */ fy1 w;
    public final /* synthetic */ v4a x;
    public final /* synthetic */ ut5 y;

    public j9d(cs7 cs7Var, o1d o1dVar, hc3 hc3Var, cs7 cs7Var2, fy1 fy1Var, v4a v4aVar, ut5 ut5Var) {
        this.q = cs7Var;
        this.t = o1dVar;
        this.u = hc3Var;
        this.v = cs7Var2;
        this.w = fy1Var;
        this.x = v4aVar;
        this.y = ut5Var;
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        cs7 cs7Var2 = this.q;
        o1d o1dVar = this.t;
        if (cs7Var == cs7Var2) {
            o1dVar.q = i53.A(this.u, null, null, new ji5(this.x, this.y, null, (byte) 5), 3);
            return;
        }
        if (cs7Var == this.v) {
            u97 u97Var = (u97) o1dVar.q;
            if (u97Var != null) {
                u97Var.l(null);
            }
            o1dVar.q = null;
        }
        if (cs7Var == cs7.ON_DESTROY) {
            this.w.f(woi.a);
        }
    }
}
