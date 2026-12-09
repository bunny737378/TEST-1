package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eb extends ojg implements ut5 {
    public final /* synthetic */ yz A;
    public final /* synthetic */ byte w;
    public float x;
    public byte y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eb(yz yzVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = yzVar;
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
        return ((eb) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                eb ebVar = new eb(this.A, ja3Var, (byte) 0);
                ebVar.z = obj;
                return ebVar;
            case 1:
                eb ebVar2 = new eb(this.A, ja3Var, (byte) 1);
                ebVar2.z = obj;
                return ebVar2;
            default:
                eb ebVar3 = new eb(this.A, ja3Var, (byte) 2);
                ebVar3.z = obj;
                return ebVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0123 A[PHI: r0
      0x0123: PHI (r0v9 float) = (r0v14 float), (r0v15 float) binds: [B:62:0x0158, B:52:0x011e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:68:0x017c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0088 -> B:24:0x008c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0101 -> B:45:0x0105). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:68:0x017c -> B:61:0x0149). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r16) {
        /*
            Method dump skipped, instruction units count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eb.x(java.lang.Object):java.lang.Object");
    }
}
