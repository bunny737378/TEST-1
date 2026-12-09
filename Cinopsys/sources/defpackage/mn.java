package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class mn implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ mn(boolean z, c5h c5hVar, List list, et5 et5Var) {
        this.q = (byte) 8;
        this.t = z;
        this.u = c5hVar;
        this.v = list;
        this.w = et5Var;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x036c  */
    /* JADX WARN: Code duplicated, block: B:104:0x0374  */
    /* JADX WARN: Code duplicated, block: B:105:0x0387  */
    /* JADX WARN: Code duplicated, block: B:106:0x039f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [on] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v10 java.lang.Object, still in use, count: 2, list:
          (r7v10 java.lang.Object) from 0x0368: PHI (r7 I:??) = (r7v7 java.lang.Object), (r7v10 java.lang.Object) binds: [B:99:0x0367, B:147:0x0368] A[DONT_GENERATE, DONT_INLINE]
          (r7v10 java.lang.Object) from 0x035b: CHECK_CAST (bv7) (r7v10 java.lang.Object)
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
    public final java.lang.Object j(java.lang.Object r31) {
        /*
            Method dump skipped, instruction units count: 1132
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mn.j(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ mn(qnc qncVar, snc sncVar, ws3 ws3Var, boolean z) {
        this.q = (byte) 6;
        this.u = qncVar;
        this.v = sncVar;
        this.w = ws3Var;
        this.t = z;
    }

    public /* synthetic */ mn(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
        this.w = obj3;
    }

    public /* synthetic */ mn(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
        this.w = obj3;
    }

    public /* synthetic */ mn(boolean z, e4a e4aVar, je0 je0Var, gt5 gt5Var) {
        this.q = (byte) 3;
        this.t = z;
        this.u = e4aVar;
        this.w = je0Var;
        this.v = gt5Var;
    }

    public /* synthetic */ mn(mx6 mx6Var, boolean z, tdb tdbVar, gt5 gt5Var) {
        this.q = (byte) 7;
        this.u = mx6Var;
        this.t = z;
        this.w = tdbVar;
        this.v = gt5Var;
    }
}
