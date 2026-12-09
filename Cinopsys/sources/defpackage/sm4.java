package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sm4 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ sm4(byte b, gt5 gt5Var, Object obj, Object obj2) {
        this.q = b;
        this.t = obj;
        this.v = obj2;
        this.u = gt5Var;
    }

    /* JADX WARN: Code duplicated, block: B:158:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:178:0x062e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0639  */
    /* JADX WARN: Code duplicated, block: B:191:0x065b  */
    /* JADX WARN: Code duplicated, block: B:192:0x0665  */
    /* JADX WARN: Code duplicated, block: B:225:0x029b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0282 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0284 A[LOOP:0: B:49:0x0241->B:62:0x0284, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v14 java.lang.Object, still in use, count: 2, list:
          (r4v14 java.lang.Object) from 0x062a: PHI (r4 I:??) = (r4v11 java.lang.Object), (r4v14 java.lang.Object) binds: [B:175:0x0629, B:233:0x062a] A[DONT_GENERATE, DONT_INLINE]
          (r4v14 java.lang.Object) from 0x061e: CHECK_CAST (xn7) (r4v14 java.lang.Object)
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
    public final java.lang.Object j(java.lang.Object r30) {
        /*
            Method dump skipped, instruction units count: 2072
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sm4.j(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ sm4(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }
}
