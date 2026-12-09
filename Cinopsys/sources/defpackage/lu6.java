package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lu6 extends ojg implements ut5 {
    public final /* synthetic */ float A;
    public final /* synthetic */ yz B;
    public final /* synthetic */ ev3 C;
    public final /* synthetic */ e4a D;
    public final /* synthetic */ e4a E;
    public final /* synthetic */ e4a F;
    public boolean w;
    public final /* synthetic */ long x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ yz z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu6(long j, boolean z, yz yzVar, float f, yz yzVar2, ev3 ev3Var, e4a e4aVar, e4a e4aVar2, e4a e4aVar3, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = j;
        this.y = z;
        this.z = yzVar;
        this.A = f;
        this.B = yzVar2;
        this.C = ev3Var;
        this.D = e4aVar;
        this.E = e4aVar2;
        this.F = e4aVar3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((lu6) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new lu6(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.w = true;
            Object objV = as4.v(this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.x, this.y, this);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
