package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z2d implements hc3, w2d {
    public static final ky1 v = new ky1(0);
    public final yb3 q;
    public final z2d t = this;
    public volatile yb3 u;

    public z2d(yb3 yb3Var) {
        this.q = yb3Var;
    }

    @Override // defpackage.w2d
    public final void a() {
        b();
    }

    public final void b() {
        synchronized (this.t) {
            yb3 yb3Var = this.u;
            if (yb3Var == null) {
                this.u = v;
            } else {
                ick.x(yb3Var, new i15());
            }
        }
    }

    @Override // defpackage.w2d
    public final void d() {
        b();
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        yb3 yb3VarO;
        yb3 yb3Var = this.u;
        if (yb3Var == null || yb3Var == v) {
            o13 o13Var = (o13) this.q.R(o13.t);
            yb3 y2dVar = o13Var != null ? new y2d(o13Var, this) : ip4.q;
            synchronized (this.t) {
                yb3 yb3Var2 = this.u;
                if (yb3Var2 == null) {
                    yb3 yb3Var3 = this.q;
                    yb3VarO = yb3Var3.O(new w97((u97) yb3Var3.R(akd.H))).O(ip4.q).O(y2dVar);
                } else if (yb3Var2 == v) {
                    yb3 yb3Var4 = this.q;
                    w97 w97Var = new w97((u97) yb3Var4.R(akd.H));
                    w97Var.F(new i15());
                    yb3VarO = yb3Var4.O(w97Var).O(ip4.q).O(y2dVar);
                } else {
                    yb3VarO = yb3Var2;
                }
                this.u = yb3VarO;
            }
            yb3Var = yb3VarO;
        }
        yb3Var.getClass();
        return yb3Var;
    }

    @Override // defpackage.w2d
    public final void e() {
    }
}
