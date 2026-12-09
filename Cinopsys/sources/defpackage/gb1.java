package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gb1 extends ybd implements ut5 {
    public float A;
    public float B;
    public boolean C;
    public byte D;
    public /* synthetic */ Object E;
    public final /* synthetic */ ta F;
    public final /* synthetic */ nb1 G;
    public final /* synthetic */ float H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ bb1 J;
    public final /* synthetic */ jb1 K;
    public jmb u;
    public txi v;
    public l4g w;
    public float x;
    public float y;
    public float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb1(ta taVar, nb1 nb1Var, float f, boolean z, bb1 bb1Var, jb1 jb1Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.F = taVar;
        this.G = nb1Var;
        this.H = f;
        this.I = z;
        this.J = bb1Var;
        this.K = jb1Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((gb1) v((ja3) obj2, (ujg) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        gb1 gb1Var = new gb1(this.F, this.G, this.H, this.I, this.J, this.K, ja3Var);
        gb1Var.E = obj;
        return gb1Var;
    }

    /* JADX WARN: Code duplicated, block: B:130:0x015a A[EDGE_INSN: B:130:0x015a->B:42:0x015a BREAK  A[LOOP:1: B:36:0x0127->B:40:0x0147], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x012d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0147 A[LOOP:1: B:36:0x0127->B:40:0x0147, LOOP_END] */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object, jmb, l4g, txi] */
    /* JADX WARN: Type inference failed for: r3v22, types: [ja3, lc3, yb3] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x011d -> B:35:0x011f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r28) {
        /*
            Method dump skipped, instruction units count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gb1.x(java.lang.Object):java.lang.Object");
    }
}
