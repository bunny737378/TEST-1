package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q01 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public /* synthetic */ Object y;
    public final /* synthetic */ yz z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q01(yz yzVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = yzVar;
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
        return ((q01) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                q01 q01Var = new q01(this.z, ja3Var, (byte) 0);
                q01Var.y = obj;
                return q01Var;
            default:
                q01 q01Var2 = new q01(this.z, ja3Var, (byte) 1);
                q01Var2.y = obj;
                return q01Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00f3 -> B:41:0x00c4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:51:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q01.x(java.lang.Object):java.lang.Object");
    }
}
