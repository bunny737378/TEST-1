package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nt9 extends ojg implements ut5 {
    public long A;
    public long B;
    public int C;
    public byte D;
    public /* synthetic */ Object E;
    public final /* synthetic */ pt9 F;
    public final /* synthetic */ o1d G;
    public final /* synthetic */ n1d H;
    public final /* synthetic */ o1d I;
    public final /* synthetic */ float J;
    public final /* synthetic */ float K;
    public j1d w;
    public j1d x;
    public long y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nt9(pt9 pt9Var, o1d o1dVar, n1d n1dVar, o1d o1dVar2, float f, float f2, ja3 ja3Var) {
        super(2, ja3Var);
        this.F = pt9Var;
        this.G = o1dVar;
        this.H = n1dVar;
        this.I = o1dVar2;
        this.J = f;
        this.K = f2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((nt9) v((ja3) obj2, (krd) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        nt9 nt9Var = new nt9(this.F, this.G, this.H, this.I, this.J, this.K, ja3Var);
        nt9Var.E = obj;
        return nt9Var;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0073  */
    /* JADX WARN: Code duplicated, block: B:17:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:20:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:24:0x0134  */
    /* JADX WARN: Code duplicated, block: B:27:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:29:0x01ac A[EDGE_INSN: B:29:0x01ac->B:30:0x01b7 BREAK  A[LOOP:0: B:13:0x006d->B:21:0x00d7]] */
    /* JADX WARN: Code duplicated, block: B:41:0x00e3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:42:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x01ec -> B:36:0x01ed). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x01fd -> B:13:0x006d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:41:0x00e3
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r36) {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nt9.x(java.lang.Object):java.lang.Object");
    }
}
