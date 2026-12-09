package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class io2 extends ojg implements ut5 {
    public int A;
    public int B;
    public byte C;
    public /* synthetic */ Object D;
    public final /* synthetic */ rg5[] E;
    public final /* synthetic */ et5 F;
    public final /* synthetic */ vt5 G;
    public final /* synthetic */ sg5 H;
    public Object[] w;
    public s32 x;
    public byte[] y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io2(ja3 ja3Var, sg5 sg5Var, et5 et5Var, vt5 vt5Var, rg5[] rg5VarArr) {
        super(2, ja3Var);
        this.E = rg5VarArr;
        this.F = et5Var;
        this.G = vt5Var;
        this.H = sg5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((io2) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        io2 io2Var = new io2(ja3Var, this.H, this.F, this.G, this.E);
        io2Var.D = obj;
        return io2Var;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:27:0x00cb A[LOOP:0: B:27:0x00cb->B:49:?, LOOP_START, PHI: r2 r14
      0x00cb: PHI (r2v4 int) = (r2v3 int), (r2v5 int) binds: [B:24:0x00c6, B:49:?] A[DONT_GENERATE, DONT_INLINE]
      0x00cb: PHI (r14v6 mz6) = (r14v5 mz6), (r14v10 mz6) binds: [B:24:0x00c6, B:49:?] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:32:0x00db  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:41:0x0114  */
    /* JADX WARN: Code duplicated, block: B:45:0x0132  */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb A[EDGE_INSN: B:48:0x00eb->B:34:0x00eb BREAK  A[LOOP:0: B:27:0x00cb->B:49:?], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x012d -> B:8:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0132 -> B:40:0x0112). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r20) {
        /*
            Method dump skipped, instruction units count: 310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io2.x(java.lang.Object):java.lang.Object");
    }
}
