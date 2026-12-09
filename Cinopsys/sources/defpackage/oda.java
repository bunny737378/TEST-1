package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class oda implements gt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ oda(boolean z, ck5 ck5Var, boolean z2, ck5 ck5Var2) {
        this.t = z;
        this.v = ck5Var;
        this.u = z2;
        this.w = ck5Var2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        boolean z;
        byte b = this.q;
        Object obj2 = this.w;
        boolean z2 = this.u;
        Object obj3 = this.v;
        boolean z3 = this.t;
        switch (b) {
            case 0:
                d5g d5gVar = (d5g) obj3;
                e4a e4aVar = (e4a) obj2;
                yqe yqeVar = (yqe) obj;
                yqeVar.getClass();
                if (yqeVar != yqe.q || !((Boolean) d5gVar.getValue()).booleanValue() || z3 || z2) {
                    z = true;
                } else {
                    e4aVar.setValue(Boolean.TRUE);
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                ck5 ck5Var = (ck5) obj3;
                ck5 ck5Var2 = (ck5) obj2;
                vj5 vj5Var = (vj5) obj;
                if (z3) {
                    vj5Var.a(ck5Var);
                }
                if (z2) {
                    vj5Var.b(ck5Var2);
                }
                return woi.a;
        }
    }

    public /* synthetic */ oda(boolean z, boolean z2, d5g d5gVar, e4a e4aVar) {
        this.t = z;
        this.u = z2;
        this.v = d5gVar;
        this.w = e4aVar;
    }
}
