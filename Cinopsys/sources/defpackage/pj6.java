package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class pj6 extends ojg implements ut5 {
    public final /* synthetic */ ml7 A;
    public final /* synthetic */ ml7 B;
    public final /* synthetic */ ml7 C;
    public /* synthetic */ Object w;
    public final /* synthetic */ e4a x;
    public final /* synthetic */ c4b y;
    public final /* synthetic */ ml7 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pj6(e4a e4aVar, c4b c4bVar, ml7 ml7Var, ml7 ml7Var2, ml7 ml7Var3, ml7 ml7Var4, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = e4aVar;
        this.y = c4bVar;
        this.z = ml7Var;
        this.A = ml7Var2;
        this.B = ml7Var3;
        this.C = ml7Var4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        pj6 pj6Var = (pj6) v((ja3) obj2, (hc3) obj);
        woi woiVar = woi.a;
        pj6Var.x(woiVar);
        return woiVar;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        pj6 pj6Var = new pj6(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
        pj6Var.w = obj;
        return pj6Var;
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        hc3 hc3Var = (hc3) this.w;
        d26.N(obj);
        float f = sj6.a;
        e4a e4aVar = this.x;
        int i = ((uj6) e4aVar.getValue()).r0;
        c4b c4bVar = this.y;
        boolean z = i > c4bVar.h();
        c4bVar.i(((uj6) e4aVar.getValue()).r0);
        woi woiVar = woi.a;
        if (!z) {
            return woiVar;
        }
        i53.A(hc3Var, null, null, new oj6(this.z, null, (byte) 0), 3);
        i53.A(hc3Var, null, null, new oj6(this.A, null, (byte) 1), 3);
        i53.A(hc3Var, null, null, new oj6(this.B, null, (byte) 2), 3);
        i53.A(hc3Var, null, null, new oj6(this.C, null, (byte) 3), 3);
        return woiVar;
    }
}
