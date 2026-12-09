package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cji extends ojg implements ut5 {
    public byte A;
    public Enum[] B;
    public Object C;
    public Object D;
    public final /* synthetic */ Object E;
    public Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ byte w = 0;
    public int x;
    public int y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cji(wka[] wkaVarArr, dji djiVar, sfi sfiVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.C = wkaVarArr;
        this.E = djiVar;
        this.G = sfiVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((cji) v((ja3) obj2, (pfi) obj)).x(woiVar);
            default:
                return ((cji) v((ja3) obj2, (sgg) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.G;
        Object obj3 = this.E;
        switch (b) {
            case 0:
                return new cji((wka[]) this.C, (dji) obj3, (sfi) obj2, ja3Var);
            default:
                return new cji((xka[]) obj3, (eji) this.F, (ugg) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008f -> B:27:0x0090). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x010c -> B:52:0x010d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cji.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cji(xka[] xkaVarArr, eji ejiVar, ugg uggVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.E = xkaVarArr;
        this.F = ejiVar;
        this.G = uggVar;
    }
}
