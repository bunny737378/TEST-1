package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f73 extends ojg implements ut5 {
    public Object A;
    public Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f73(Object obj, Object obj2, Object obj3, long j, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = obj;
        this.B = obj2;
        this.C = obj3;
        this.z = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((f73) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((f73) v((ja3) obj2, (ddj) obj)).x(woiVar);
            default:
                return ((f73) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.C;
        switch (b) {
            case 0:
                f73 f73Var = new f73((g73) this.A, (fri) this.B, (po1) obj2, this.z, ja3Var, (byte) 0);
                f73Var.y = obj;
                return f73Var;
            case 1:
                f73 f73Var2 = new f73((oej) this.A, (mr2) this.B, (String) obj2, this.z, ja3Var, (byte) 1);
                f73Var2.y = obj;
                return f73Var2;
            default:
                f73 f73Var3 = new f73((wgj) obj2, this.z, ja3Var);
                f73Var3.y = obj;
                return f73Var3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0086  */
    /* JADX WARN: Code duplicated, block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x009b -> B:18:0x009d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r19) {
        /*
            Method dump skipped, instruction units count: 354
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f73.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f73(wgj wgjVar, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.C = wgjVar;
        this.z = j;
    }
}
