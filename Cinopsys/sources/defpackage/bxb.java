package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bxb implements sg5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ boolean u;

    public bxb(sg5 sg5Var, yec yecVar, boolean z) {
        this.t = sg5Var;
        this.u = z;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0236  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r26v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v12, types: [mp4] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.util.ArrayList] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r13v4 java.lang.Object, still in use, count: 2, list:
          (r13v4 java.lang.Object) from 0x01a0: PHI (r13 I:??) = (r13v2 java.lang.Object), (r13v4 java.lang.Object) binds: [B:75:0x019f, B:143:0x01a0] A[DONT_GENERATE, DONT_INLINE]
          (r13v4 java.lang.Object) from 0x0192: CHECK_CAST (ww1) (r13v4 java.lang.Object)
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
    @Override // defpackage.sg5
    public final java.lang.Object m(java.lang.Object r30, defpackage.ja3 r31) {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bxb.m(java.lang.Object, ja3):java.lang.Object");
    }

    public bxb(sg5 sg5Var, boolean z) {
        this.t = sg5Var;
        this.u = z;
    }
}
