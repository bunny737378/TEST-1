package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m2b implements md1 {
    public boolean q;
    public final Object t;
    public final Object u;
    public Object v;
    public Object w;
    public final Object x;

    public m2b(int i, float f, u2b u2bVar) {
        this.t = u2bVar;
        this.u = new c4b(i);
        this.v = new b4b(f);
        this.x = new qm7(i, 30, 100);
    }

    @Override // defpackage.md1
    public final void a(x43 x43Var) {
        ((h36) this.x).E.post(new nz3(this, x43Var, (byte) 5));
    }

    public final void b(x43 x43Var) {
        xhk xhkVar = (xhk) ((h36) this.x).B.get((i60) this.u);
        if (xhkVar != null) {
            xhkVar.q(x43Var);
        }
    }

    public m2b(h36 h36Var, f50 f50Var, i60 i60Var) {
        this.x = h36Var;
        this.v = null;
        this.w = null;
        this.q = false;
        this.t = f50Var;
        this.u = i60Var;
    }
}
