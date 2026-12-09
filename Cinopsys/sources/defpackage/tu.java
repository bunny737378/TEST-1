package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tu extends ybd implements ut5 {
    public final /* synthetic */ byte u;
    public byte v;
    public /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tu(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.u = b;
        this.x = obj;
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
        return ((tu) v(ja3Var, ujgVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.u;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                tu tuVar = new tu((vu) obj2, ja3Var, (byte) 0);
                tuVar.w = obj;
                return tuVar;
            case 1:
                tu tuVar2 = new tu((ut5) obj2, ja3Var, (byte) 1);
                tuVar2.w = obj;
                return tuVar2;
            default:
                tu tuVar3 = new tu((e4a) obj2, ja3Var, (byte) 2);
                tuVar3.w = obj;
                return tuVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x0183  */
    /* JADX WARN: Code duplicated, block: B:85:0x0194 A[LOOP:4: B:82:0x0181->B:85:0x0194, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0093 -> B:32:0x0098). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x0153 -> B:75:0x0157). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu.x(java.lang.Object):java.lang.Object");
    }
}
