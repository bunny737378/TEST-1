package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wob implements gt5 {
    public final /* synthetic */ ut5 A;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ pq6 t;
    public final /* synthetic */ wag u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ String w;
    public final /* synthetic */ kob x;
    public final /* synthetic */ boolean y;
    public final /* synthetic */ ut5 z;

    public /* synthetic */ wob(pq6 pq6Var, wag wagVar, boolean z, String str, kob kobVar, boolean z2, ut5 ut5Var, ut5 ut5Var2) {
        this.t = pq6Var;
        this.u = wagVar;
        this.v = z;
        this.w = str;
        this.x = kobVar;
        this.y = z2;
        this.z = ut5Var;
        this.A = ut5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v1, types: [mp4] */
    /* JADX WARN: Type inference failed for: r13v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.util.ArrayList] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v5 java.lang.Object, still in use, count: 2, list:
          (r6v5 java.lang.Object) from 0x00a2: PHI (r6 I:??) = (r6v2 java.lang.Object), (r6v5 java.lang.Object) binds: [B:31:0x00a1, B:90:0x00a2] A[DONT_GENERATE, DONT_INLINE]
          (r6v5 java.lang.Object) from 0x008e: CHECK_CAST (oag) (r6v5 java.lang.Object)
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
    @Override // defpackage.gt5
    public final java.lang.Object j(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wob.j(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ wob(wag wagVar, pq6 pq6Var, boolean z, String str, kob kobVar, boolean z2, ut5 ut5Var, ut5 ut5Var2) {
        this.u = wagVar;
        this.t = pq6Var;
        this.v = z;
        this.w = str;
        this.x = kobVar;
        this.y = z2;
        this.z = ut5Var;
        this.A = ut5Var2;
    }
}
