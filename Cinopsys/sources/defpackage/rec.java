package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rec extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ th9 y;
    public final /* synthetic */ yec z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rec(yec yecVar, th9 th9Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 0;
        this.z = yecVar;
        this.y = th9Var;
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
        return ((rec) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        yec yecVar = this.z;
        th9 th9Var = this.y;
        switch (b) {
            case 0:
                return new rec(yecVar, th9Var, ja3Var);
            case 1:
                return new rec(th9Var, yecVar, ja3Var, (byte) 1);
            default:
                return new rec(th9Var, yecVar, ja3Var, (byte) 2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01a4, code lost:
    
        if (r10.O(r2, r13, r12) != r3) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x015d, code lost:
    
        if (r10.o(r2, r13, r12) != r3) goto L85;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rec.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rec(th9 th9Var, yec yecVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = th9Var;
        this.z = yecVar;
    }
}
