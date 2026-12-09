package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ch0 extends ojg implements ut5 {
    public /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public byte y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch0(boolean z, boolean z2, yz yzVar, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.z = z2;
        this.A = yzVar;
        this.B = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((ch0) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new ch0(this.x, this.z, (yz) this.A, (e4a) this.B, ja3Var);
            default:
                ch0 ch0Var = new ch0((nb1) this.B, ja3Var, this.z);
                ch0Var.A = obj;
                return ch0Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0086  */
    /* JADX WARN: Code duplicated, block: B:25:0x0090  */
    /* JADX WARN: Code duplicated, block: B:28:0x0096  */
    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:32:0x009d  */
    /* JADX WARN: Code duplicated, block: B:35:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ea, code lost:
    
        if (defpackage.yz.a(r0, r1, r3, null, null, r16, 12) == r8) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x014d, code lost:
    
        if (defpackage.yz.a(r0, r1, r2, null, null, r16, 12) == r8) goto L61;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch0.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch0(nb1 nb1Var, ja3 ja3Var, boolean z) {
        super(2, ja3Var);
        this.B = nb1Var;
        this.z = z;
    }
}
