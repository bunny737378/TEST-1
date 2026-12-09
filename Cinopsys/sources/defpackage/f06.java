package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f06 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f06(pzi pziVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = pziVar;
        this.y = z;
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
            case 2:
                break;
        }
        return ((f06) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.y;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new f06(z, obj2, ja3Var, (byte) 0);
            case 1:
                return new f06((pzi) obj2, z, ja3Var, (byte) 1);
            case 2:
                return new f06(z, obj2, ja3Var, (byte) 2);
            default:
                return new f06((pzi) obj2, z, ja3Var, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x01cf, code lost:
    
        if (r0 == r8) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x03bd, code lost:
    
        if (r0.e(false, r101) == r8) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0490, code lost:
    
        if (r1.e(true, r101) != r8) goto L74;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r102) {
        /*
            Method dump skipped, instruction units count: 1286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f06.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f06(boolean z, Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = z;
        this.z = obj;
    }
}
