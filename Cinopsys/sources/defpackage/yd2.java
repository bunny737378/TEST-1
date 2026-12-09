package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yd2 implements vt5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ kie t;
    public final /* synthetic */ qge u;
    public final /* synthetic */ m7a v;
    public final /* synthetic */ pe8 w;

    public /* synthetic */ yd2(m7a m7aVar, qge qgeVar, kie kieVar, pe8 pe8Var) {
        this.v = m7aVar;
        this.u = qgeVar;
        this.t = kieVar;
        this.w = pe8Var;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0092  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b8  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v5 java.lang.Object, still in use, count: 2, list:
          (r3v5 java.lang.Object) from 0x008e: PHI (r3 I:??) = (r3v1 java.lang.Object), (r3v5 java.lang.Object) binds: [B:15:0x008d, B:27:0x008e] A[DONT_GENERATE, DONT_INLINE]
          (r3v5 java.lang.Object) from 0x0080: CHECK_CAST (fge) (r3v5 java.lang.Object)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.dex.visitors.regions.TernaryMod.makeTernaryInsn(TernaryMod.java:132)
        	at jadx.core.dex.visitors.regions.TernaryMod.processRegion(TernaryMod.java:67)
        	at jadx.core.dex.visitors.regions.TernaryMod.enterRegion(TernaryMod.java:50)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:96)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.TernaryMod.process(TernaryMod.java:36)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.process(IfRegionVisitor.java:44)
        	at jadx.core.dex.visitors.regions.IfRegionVisitor.visit(IfRegionVisitor.java:30)
        */
    @Override // defpackage.vt5
    public final java.lang.Object g(java.lang.Object r11, java.lang.Object r12, java.lang.Object r13) {
        /*
            Method dump skipped, instruction units count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yd2.g(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ yd2(kie kieVar, qge qgeVar, m7a m7aVar, pe8 pe8Var) {
        this.t = kieVar;
        this.u = qgeVar;
        this.v = m7aVar;
        this.w = pe8Var;
    }
}
