package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qu6 extends ojg implements ut5 {
    public final /* synthetic */ yz A;
    public final /* synthetic */ long B;
    public final /* synthetic */ long C;
    public /* synthetic */ Object w;
    public final /* synthetic */ float x;
    public final /* synthetic */ float y;
    public final /* synthetic */ yz z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qu6(float f, float f2, yz yzVar, yz yzVar2, long j, long j2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = f;
        this.y = f2;
        this.z = yzVar;
        this.A = yzVar2;
        this.B = j;
        this.C = j2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((qu6) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        qu6 qu6Var = new qu6(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
        qu6Var.w = obj;
        return qu6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        hc3 hc3Var = (hc3) this.w;
        d26.N(obj);
        float f = this.y;
        float f2 = this.x;
        ja3 ja3Var = null;
        if (f2 != f) {
            i53.A(hc3Var, null, null, new wy0(this.z, f2, ja3Var, (byte) 1), 3);
        }
        return i53.A(hc3Var, null, null, new pu6(this.A, this.B, this.C, null), 3);
    }
}
