package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xm1 extends ybd implements ut5 {
    public final /* synthetic */ byte u;
    public byte v;
    public /* synthetic */ Object w;
    public Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xm1(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.u = b;
        this.x = obj;
        this.y = obj2;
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
            case 2:
                break;
        }
        return ((xm1) v(ja3Var, ujgVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.u;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                xm1 xm1Var = new xm1((c3a) obj2, ja3Var, (byte) 0);
                xm1Var.w = obj;
                return xm1Var;
            case 1:
                xm1 xm1Var2 = new xm1((byte) 1, ja3Var, (yb3) this.x, (ut5) obj2);
                xm1Var2.w = obj;
                return xm1Var2;
            case 2:
                xm1 xm1Var3 = new xm1((o0h) obj2, ja3Var, (byte) 2);
                xm1Var3.w = obj;
                return xm1Var3;
            default:
                xm1 xm1Var4 = new xm1((byte) 3, ja3Var, (cmb) this.x, (o1d) obj2);
                xm1Var4.w = obj;
                return xm1Var4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x017b A[Catch: CancellationException -> 0x0193, TRY_ENTER, TryCatch #0 {CancellationException -> 0x0193, blocks: (B:72:0x016a, B:78:0x017b, B:80:0x0188, B:73:0x016e), top: B:110:0x015d }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0188 A[Catch: CancellationException -> 0x0193, TRY_LEAVE, TryCatch #0 {CancellationException -> 0x0193, blocks: (B:72:0x016a, B:78:0x017b, B:80:0x0188, B:73:0x016e), top: B:110:0x015d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x01a7  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00a4 -> B:33:0x00a8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x0122 -> B:57:0x0126). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:81:0x0190 -> B:76:0x0175). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:87:0x01a2 -> B:76:0x0175). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:78:0x017b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xm1.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xm1(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.u = b;
        this.y = obj;
    }
}
