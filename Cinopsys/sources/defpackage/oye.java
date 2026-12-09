package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oye extends ojg implements ut5 {
    public final /* synthetic */ byte w = 0;
    public byte x;
    public /* synthetic */ int y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oye(bze bzeVar, int i, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = bzeVar;
        this.y = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((oye) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((oye) v((ja3) obj2, Integer.valueOf(((Number) obj).intValue()))).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new oye((bze) obj2, this.y, ja3Var);
            default:
                oye oyeVar = new oye((zmi) obj2, ja3Var);
                oyeVar.y = ((Number) obj).intValue();
                return oyeVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        if (r14 == r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0089, code lost:
    
        if (r14 != r3) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f4, code lost:
    
        if (defpackage.ual.t(r1, r13) == r3) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:?, code lost:
    
        return r3;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oye.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oye(zmi zmiVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = zmiVar;
    }
}
