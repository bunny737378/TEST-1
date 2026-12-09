package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pn2 implements gt5 {
    public final /* synthetic */ c5h A;
    public final /* synthetic */ t5h B;
    public final /* synthetic */ et5 C;
    public final /* synthetic */ e4a D;
    public final /* synthetic */ zz E;
    public final /* synthetic */ long F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ Integer u;
    public final /* synthetic */ float v;
    public final /* synthetic */ t8g w;
    public final /* synthetic */ long x;
    public final /* synthetic */ mx6 y;
    public final /* synthetic */ mx6 z;

    public /* synthetic */ pn2(mx6 mx6Var, on2 on2Var, float f, t8g t8gVar, c5h c5hVar, t5h t5hVar, long j, long j2, mx6 mx6Var2, mx6 mx6Var3, Integer num, et5 et5Var, eo2 eo2Var, e4a e4aVar, zz zzVar) {
        this.t = mx6Var;
        this.G = on2Var;
        this.v = f;
        this.w = t8gVar;
        this.A = c5hVar;
        this.B = t5hVar;
        this.x = j;
        this.F = j2;
        this.y = mx6Var2;
        this.z = mx6Var3;
        this.u = num;
        this.C = et5Var;
        this.H = eo2Var;
        this.D = e4aVar;
        this.E = zzVar;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0413  */
    /* JADX WARN: Code duplicated, block: B:114:0x0418  */
    /* JADX WARN: Code duplicated, block: B:24:0x0086  */
    /* JADX WARN: Code duplicated, block: B:49:0x0125  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r4v25 java.lang.Object, still in use, count: 2, list:
          (r4v25 java.lang.Object) from 0x040f: PHI (r4 I:??) = (r4v20 java.lang.Object), (r4v25 java.lang.Object) binds: [B:110:0x040d, B:169:0x040f] A[DONT_GENERATE, DONT_INLINE]
          (r4v25 java.lang.Object) from 0x0400: CHECK_CAST (java.lang.Number) (r4v25 java.lang.Object)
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
    public final java.lang.Object j(java.lang.Object r48) {
        /*
            Method dump skipped, instruction units count: 1302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pn2.j(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ pn2(mx6 mx6Var, Integer num, Integer num2, float f, t8g t8gVar, long j, mx6 mx6Var2, mx6 mx6Var3, c5h c5hVar, t5h t5hVar, db6 db6Var, et5 et5Var, e4a e4aVar, zz zzVar, long j2) {
        this.t = mx6Var;
        this.u = num;
        this.G = num2;
        this.v = f;
        this.w = t8gVar;
        this.x = j;
        this.y = mx6Var2;
        this.z = mx6Var3;
        this.A = c5hVar;
        this.B = t5hVar;
        this.H = db6Var;
        this.C = et5Var;
        this.D = e4aVar;
        this.E = zzVar;
        this.F = j2;
    }
}
