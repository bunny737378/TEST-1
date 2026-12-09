package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ru4 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public /* synthetic */ Object w;
    public final /* synthetic */ double x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru4(double d, String str, int i, int i2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = d;
        this.y = str;
        this.z = i;
        this.A = i2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Exception {
        ru4 ru4Var = (ru4) v((ja3) obj2, (bjd) obj);
        woi woiVar = woi.a;
        ru4Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        ru4 ru4Var = new ru4(this.x, this.y, this.z, this.A, ja3Var);
        ru4Var.w = obj;
        return ru4Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Exception {
        bjd bjdVar = (bjd) this.w;
        d26.N(obj);
        jjd jjdVarF0 = bjdVar.f0("\n        UPDATE episodes SET rating = ?\n        WHERE show_backend_id = ? AND season_number = ? AND episode_number = ?\n    ");
        try {
            jjdVarF0.h(this.x, 1);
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
