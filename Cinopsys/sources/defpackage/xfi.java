package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xfi extends ybd implements ut5 {
    public byte A;
    public /* synthetic */ Object B;
    public final /* synthetic */ vb C;
    public float u;
    public float v;
    public float w;
    public long x;
    public boolean y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xfi(vb vbVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = vbVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((xfi) v((ja3) obj2, (ujg) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        xfi xfiVar = new xfi(this.C, ja3Var);
        xfiVar.B = obj;
        return xfiVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0099  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a7 A[LOOP:0: B:18:0x0097->B:22:0x00a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:96:0x00aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0089 -> B:17:0x008c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r33) {
        /*
            Method dump skipped, instruction units count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xfi.x(java.lang.Object):java.lang.Object");
    }
}
