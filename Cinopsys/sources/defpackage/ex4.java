package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ex4 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public final /* synthetic */ zwh C;
    public long w;
    public byte x;
    public final /* synthetic */ fx4 y;
    public final /* synthetic */ hx4 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex4(fx4 fx4Var, hx4 hx4Var, int i, String str, zwh zwhVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = fx4Var;
        this.z = hx4Var;
        this.A = i;
        this.B = str;
        this.C = zwhVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ex4) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ex4(this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00eb A[Catch: Exception -> 0x0132, TryCatch #1 {Exception -> 0x0132, blocks: (B:34:0x00dc, B:35:0x00e0, B:37:0x00eb, B:39:0x0107, B:25:0x00b7, B:29:0x00c2, B:31:0x00cf, B:16:0x0047), top: B:51:0x0047 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0105  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d9, code lost:
    
        if (defpackage.bf3.p(600 - r5, r2) == r0) goto L33;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex4.x(java.lang.Object):java.lang.Object");
    }
}
