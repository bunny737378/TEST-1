package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fh5 extends ojg implements vt5 {
    public /* synthetic */ hc3 A;
    public /* synthetic */ sg5 B;
    public final /* synthetic */ rg5 C;
    public s32 w;
    public o1d x;
    public s32 y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fh5(rg5 rg5Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.C = rg5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        fh5 fh5Var = new fh5(this.C, (ja3) obj3);
        fh5Var.A = (hc3) obj;
        fh5Var.B = (sg5) obj2;
        return fh5Var.x(woi.a);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        o1d o1dVar;
        s32 s32VarN;
        s32 s32Var;
        hc3 hc3Var = this.A;
        sg5 sg5Var = this.B;
        boolean z = this.z;
        if (!z) {
            d26.N(obj);
            vsb vsbVarN = e77.N(hc3Var, -1, new bh5(this.C, null, (byte) 1), 1);
            o1dVar = new o1d();
            s32VarN = e77.N(hc3Var, 0, new dh5(2, null, (byte) 0), 1);
            s32Var = vsbVarN;
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            s32VarN = this.y;
            o1dVar = this.x;
            s32Var = this.w;
            d26.N(obj);
        }
        while (o1dVar.q != aka.c) {
            yb3 yb3Var = this.t;
            yb3Var.getClass();
            k6e k6eVar = new k6e(yb3Var);
            k6eVar.f(s32Var.o(), new dc1((byte) 6, (ja3) null, o1dVar, s32VarN));
            k6eVar.f(s32VarN.n(), new vt((byte) 8, (ja3) null, o1dVar, sg5Var));
            this.A = null;
            this.B = sg5Var;
            this.w = s32Var;
            this.x = o1dVar;
            this.y = s32VarN;
            this.z = true;
            Object objC = gf0.a.getObjectVolatile(k6eVar, k6e.x) instanceof i6e ? k6eVar.c(this) : k6eVar.d(this);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        }
        return woi.a;
    }
}
