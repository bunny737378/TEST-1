package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tz9 extends ojg implements ut5 {
    public final /* synthetic */ nv9 A;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ l0a y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tz9(l0a l0aVar, String str, nv9 nv9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = l0aVar;
        this.z = str;
        this.A = nv9Var;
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
        return ((tz9) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new tz9(this.y, this.z, this.A, ja3Var, (byte) 0);
            case 1:
                return new tz9(this.y, this.z, this.A, ja3Var, (byte) 1);
            default:
                return new tz9(this.y, this.z, this.A, ja3Var, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0498 A[PHI: r17 r184 r185
      0x0498: PHI (r17v3 nv9) = (r17v2 nv9), (r17v2 nv9), (r17v6 nv9) binds: [B:73:0x0482, B:77:0x0496, B:64:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x0498: PHI (r184v2 fy6) = (r184v1 fy6), (r184v1 fy6), (r184v4 fy6) binds: [B:73:0x0482, B:77:0x0496, B:64:0x042a] A[DONT_GENERATE, DONT_INLINE]
      0x0498: PHI (r185v2 ced) = (r185v1 ced), (r185v1 ced), (r185v4 ced) binds: [B:73:0x0482, B:77:0x0496, B:64:0x042a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:81:0x04a5  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x01fc, code lost:
    
        if (r0.b(r187) == r15) goto L28;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r188) {
        /*
            Method dump skipped, instruction units count: 1210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz9.x(java.lang.Object):java.lang.Object");
    }
}
