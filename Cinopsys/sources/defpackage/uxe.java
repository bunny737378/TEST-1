package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uxe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ bze y;
    public final /* synthetic */ cte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uxe(bze bzeVar, cte cteVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = bzeVar;
        this.z = cteVar;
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
        return ((uxe) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        cte cteVar = this.z;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                return new uxe(bzeVar, cteVar, ja3Var, (byte) 0);
            default:
                return new uxe(bzeVar, cteVar, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00db A[PHI: r13 r17 r20
      0x00db: PHI (r13v4 byte) = (r13v2 byte), (r13v2 byte), (r13v7 byte) binds: [B:34:0x00c4, B:38:0x00d9, B:26:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r17v3 fy6) = (r17v2 fy6), (r17v2 fy6), (r17v5 fy6) binds: [B:34:0x00c4, B:38:0x00d9, B:26:0x0063] A[DONT_GENERATE, DONT_INLINE]
      0x00db: PHI (r20v3 woi) = (r13v0 woi), (r13v0 woi), (r20v6 woi) binds: [B:34:0x00c4, B:38:0x00d9, B:26:0x0063] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e3, code lost:
    
        if (r1.b(r21) == r15) goto L41;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uxe.x(java.lang.Object):java.lang.Object");
    }
}
