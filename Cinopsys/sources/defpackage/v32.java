package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class v32 extends u32 {
    public final ut5 v;

    public v32(ut5 ut5Var, yb3 yb3Var, int i, hp1 hp1Var) {
        super(yb3Var, i, hp1Var);
        this.v = ut5Var;
    }

    @Override // defpackage.u32
    public Object e(vsb vsbVar, ja3 ja3Var) {
        Object objP = this.v.p(vsbVar, ja3Var);
        return objP == jc3.q ? objP : woi.a;
    }

    @Override // defpackage.u32
    public u32 f(yb3 yb3Var, int i, hp1 hp1Var) {
        return new v32(this.v, yb3Var, i, hp1Var);
    }

    @Override // defpackage.u32
    public final String toString() {
        return "block[" + this.v + "] -> " + super.toString();
    }
}
