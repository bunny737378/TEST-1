package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class txe extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ cte B;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ bze y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ txe(bze bzeVar, String str, boolean z, cte cteVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = bzeVar;
        this.z = str;
        this.A = z;
        this.B = cteVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:57:0x02a7, code lost:
    
        if (r15.b(r139) == r14) goto L58;
     */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object z(java.lang.Object r140) {
        /*
            Method dump skipped, instruction units count: 961
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.txe.z(java.lang.Object):java.lang.Object");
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
            case 1:
                break;
        }
        return ((txe) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new txe(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            case 1:
                return new txe(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
            default:
                return new txe(this.y, this.z, this.A, this.B, ja3Var, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x06d5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:134:0x06e8  */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x06ea, code lost:
    
        if (r0 == r2) goto L136;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r145) {
        /*
            Method dump skipped, instruction units count: 2058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.txe.x(java.lang.Object):java.lang.Object");
    }
}
