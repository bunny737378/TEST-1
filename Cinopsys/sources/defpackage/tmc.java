package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tmc extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ String B;
    public final /* synthetic */ snc C;
    public final /* synthetic */ boolean D;
    public byte w;
    public final /* synthetic */ qnc x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tmc(qnc qncVar, String str, int i, int i2, String str2, snc sncVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qncVar;
        this.y = str;
        this.z = i;
        this.A = i2;
        this.B = str2;
        this.C = sncVar;
        this.D = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((tmc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new tmc(this.x, this.y, this.z, this.A, this.B, this.C, this.D, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00b7, code lost:
    
        if (r14.b(r2) == r0) goto L32;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r29) {
        /*
            Method dump skipped, instruction units count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tmc.x(java.lang.Object):java.lang.Object");
    }
}
