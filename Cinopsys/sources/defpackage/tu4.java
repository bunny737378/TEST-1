package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tu4 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public /* synthetic */ Object w;
    public final /* synthetic */ String x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tu4(int i, String str, String str2, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = str;
        this.y = str2;
        this.z = i;
        this.A = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        tu4 tu4Var = (tu4) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        tu4Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        tu4 tu4Var = new tu4(this.z, this.x, this.y, this.A, ja3Var);
        tu4Var.w = obj;
        return tu4Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE episodes SET still_url = ?\n        WHERE show_backend_id = ? AND season_number = ? AND episode_number = ?\n        AND still_url IS NULL\n    ");
        try {
            jjdVarF0.A(1, this.x);
            jjdVarF0.A(2, this.y);
            jjdVarF0.e(3, this.z);
            jjdVarF0.e(4, this.A);
            jjdVarF0.Z();
            return woi.a;
        } finally {
            jjdVarF0.close();
        }
    }
}
