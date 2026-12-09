package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gg4 extends ybd implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ byte u;
    public byte v;
    public /* synthetic */ Object w;
    public final /* synthetic */ qt5 x;
    public final /* synthetic */ qt5 y;
    public Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg4(np2 np2Var, ve2 ve2Var, ut5 ut5Var, et5 et5Var, qf qfVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.u = (byte) 0;
        this.z = np2Var;
        this.A = ve2Var;
        this.x = ut5Var;
        this.y = et5Var;
        this.B = qfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.u;
        woi woiVar = woi.a;
        ujg ujgVar = (ujg) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((gg4) v(ja3Var, ujgVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.u;
        Object obj2 = this.B;
        qt5 qt5Var = this.y;
        qt5 qt5Var2 = this.x;
        Object obj3 = this.A;
        switch (b) {
            case 0:
                gg4 gg4Var = new gg4((np2) this.z, (ve2) obj3, (ut5) qt5Var2, (et5) qt5Var, (qf) obj2, ja3Var);
                gg4Var.w = obj;
                return gg4Var;
            case 1:
                gg4 gg4Var2 = new gg4(obj3, qt5Var2, qt5Var, obj2, ja3Var, (byte) 1);
                gg4Var2.w = obj;
                return gg4Var2;
            default:
                gg4 gg4Var3 = new gg4(obj3, qt5Var2, qt5Var, obj2, ja3Var, (byte) 2);
                gg4Var3.w = obj;
                return gg4Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    /* JADX WARN: Code duplicated, block: B:65:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x008c, code lost:
    
        if (r0 == r9) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0142, code lost:
    
        if (r0 == r9) goto L42;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r23) {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gg4.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gg4(Object obj, qt5 qt5Var, qt5 qt5Var2, Object obj2, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.u = b;
        this.A = obj;
        this.x = qt5Var;
        this.y = qt5Var2;
        this.B = obj2;
    }
}
