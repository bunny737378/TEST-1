package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t44 extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ int B;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ w44 y;
    public final /* synthetic */ y9h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t44(w44 w44Var, y9h y9hVar, int i, int i2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = w44Var;
        this.z = y9hVar;
        this.A = i;
        this.B = i2;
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
        return ((t44) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new t44(this.y, this.z, this.A, this.B, ja3Var, (byte) 0);
            default:
                return new t44(this.y, this.z, this.A, this.B, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005f, code lost:
    
        if (r0 != r6) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b8, code lost:
    
        if (r0 == r6) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x013e, code lost:
    
        if (r0 != r6) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0197, code lost:
    
        if (r0 == r6) goto L54;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t44.x(java.lang.Object):java.lang.Object");
    }
}
