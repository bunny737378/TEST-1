package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hoj extends ojg implements gt5 {
    public final /* synthetic */ long A;
    public final /* synthetic */ String B;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ poj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hoj(boolean z, poj pojVar, long j, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = z;
        this.z = pojVar;
        this.A = j;
        this.B = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((hoj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new hoj(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            default:
                return new hoj(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r0 == r6) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0071, code lost:
    
        if (r0 == r6) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b5, code lost:
    
        if (r0 == r6) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d7, code lost:
    
        if (r0 == r6) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:?, code lost:
    
        return r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return r6;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hoj.x(java.lang.Object):java.lang.Object");
    }
}
