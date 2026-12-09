package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dd6 extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ vd6 B;
    public final /* synthetic */ String C;
    public final /* synthetic */ boolean D;
    public final /* synthetic */ Integer E;
    public final /* synthetic */ String F;
    public final /* synthetic */ Integer G;
    public final /* synthetic */ String H;
    public final /* synthetic */ Double I;
    public vd6 w;
    public bn9 x;
    public boolean y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd6(ja3 ja3Var, vd6 vd6Var, Double d, Integer num, Integer num2, String str, String str2, String str3, boolean z) {
        super(2, ja3Var);
        this.B = vd6Var;
        this.C = str;
        this.D = z;
        this.E = num;
        this.F = str2;
        this.G = num2;
        this.H = str3;
        this.I = d;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((dd6) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        String str = this.H;
        dd6 dd6Var = new dd6(ja3Var, this.B, this.I, this.E, this.G, this.C, this.F, str, this.D);
        dd6Var.A = obj;
        return dd6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c4, code lost:
    
        if (r3.b(r1, r2, (defpackage.cze) r1, r31.E, r31.F, r31.G, r31.H, r31) == r9) goto L22;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 202
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dd6.x(java.lang.Object):java.lang.Object");
    }
}
