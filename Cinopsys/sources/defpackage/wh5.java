package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class wh5 implements sg5 {
    public final /* synthetic */ m1d q;
    public final /* synthetic */ byte t;
    public final /* synthetic */ sg5 u;
    public final /* synthetic */ Object v;

    /* JADX WARN: Multi-variable type inference failed */
    public wh5(m1d m1dVar, int i, sg5 sg5Var, Object obj) {
        this.q = m1dVar;
        this.t = i;
        this.u = sg5Var;
        this.v = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        vh5 vh5Var;
        if (ja3Var instanceof vh5) {
            vh5Var = (vh5) ja3Var;
            int i = vh5Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vh5Var.x = i - Integer.MIN_VALUE;
            } else {
                vh5Var = new vh5(this, ja3Var);
            }
        } else {
            vh5Var = new vh5(this, ja3Var);
        }
        Object obj2 = vh5Var.v;
        int i2 = vh5Var.x;
        woi woiVar = woi.a;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
                d26.N(obj2);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj2);
        m1d m1dVar = this.q;
        int i3 = m1dVar.q + 1;
        m1dVar.q = i3;
        jc3 jc3Var = jc3.q;
        byte b = this.t;
        sg5 sg5Var = this.u;
        if (i3 < b) {
            vh5Var.x = 1;
            return sg5Var.m(obj, vh5Var) == jc3Var ? jc3Var : woiVar;
        }
        vh5Var.x = 2;
        i53.r(sg5Var, obj, this.v, vh5Var);
        return jc3Var;
    }
}
