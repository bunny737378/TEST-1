package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lsc extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ Double B;
    public final /* synthetic */ double C;
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ msc y;
    public final /* synthetic */ src z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lsc(msc mscVar, src srcVar, int i, Double d, double d2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = mscVar;
        this.z = srcVar;
        this.A = i;
        this.B = d;
        this.C = d2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((lsc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        lsc lscVar = new lsc(this.y, this.z, this.A, this.B, this.C, ja3Var);
        lscVar.x = obj;
        return lscVar;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0148  */
    /* JADX WARN: Code duplicated, block: B:56:0x015e  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ec, code lost:
    
        if (defpackage.lxc.f(r0, r1, r3, r2, null, r4, null, null, r8, r9, 360) == r11) goto L30;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r39) {
        /*
            Method dump skipped, instruction units count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lsc.x(java.lang.Object):java.lang.Object");
    }
}
