package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mi2 extends ojg implements vt5 {
    public /* synthetic */ long w;
    public final /* synthetic */ ni2 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mi2(ni2 ni2Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.x = ni2Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        long j = ((rma) obj2).a;
        mi2 mi2Var = new mi2(this.x, (ja3) obj3);
        mi2Var.w = j;
        woi woiVar = woi.a;
        mi2Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        long j = this.w;
        d26.N(obj);
        l6g l6gVar = x13.f;
        ni2 ni2Var = this.x;
        sj5.a((sj5) bki.p(ni2Var, l6gVar));
        ni2Var.M = Float.intBitsToFloat((int) (j >> 32));
        ni2Var.N = Float.intBitsToFloat((int) (j & 4294967295L));
        return woi.a;
    }
}
