package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ba extends ybd implements ut5 {
    public final /* synthetic */ byte u;
    public boolean v;
    public /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ba(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.u = b;
        this.x = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.u;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        ujg ujgVar = (ujg) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((ba) v(ja3Var, ujgVar)).x(woiVar);
            case 1:
                return ((ba) v(ja3Var, ujgVar)).x(woiVar);
            case 2:
                ((ba) v(ja3Var, ujgVar)).x(woiVar);
                return jc3Var;
            default:
                ((ba) v(ja3Var, ujgVar)).x(woiVar);
                return jc3Var;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.u;
        Object obj2 = this.x;
        switch (b) {
            case 0:
                ba baVar = new ba((boolean[]) obj2, ja3Var, (byte) 0);
                baVar.w = obj;
                return baVar;
            case 1:
                ba baVar2 = new ba((cmb) obj2, ja3Var, (byte) 1);
                baVar2.w = obj;
                return baVar2;
            case 2:
                ba baVar3 = new ba((ya3) obj2, ja3Var, (byte) 2);
                baVar3.w = obj;
                return baVar3;
            default:
                ba baVar4 = new ba((s3h) obj2, ja3Var, (byte) 3);
                baVar4.w = obj;
                return baVar4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002d -> B:13:0x0030). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x005c -> B:23:0x005f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:14:0x003e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ba.x(java.lang.Object):java.lang.Object");
    }
}
