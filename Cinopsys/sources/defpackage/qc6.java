package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qc6 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public /* synthetic */ Object w;
    public final /* synthetic */ double x;
    public final /* synthetic */ sc6 y;
    public final /* synthetic */ wh9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qc6(double d, sc6 sc6Var, wh9 wh9Var, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = d;
        this.y = sc6Var;
        this.z = wh9Var;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        qc6 qc6Var = (qc6) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        qc6Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        qc6 qc6Var = new qc6(this.x, this.y, this.z, this.A, ja3Var);
        qc6Var.w = obj;
        return qc6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("UPDATE hidden_items SET rating = ? WHERE media_type = ? AND backend_id = ?");
        try {
            jjdVarF0.h(this.x, 1);
            jjdVarF0.A(2, this.z.name());
            jjdVarF0.A(3, this.A);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
