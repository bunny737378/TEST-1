package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ly9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ly9(k03 k03Var, ut5 ut5Var) {
        this.q = (byte) 15;
        this.u = k03Var;
        this.t = ut5Var;
    }

    /* JADX WARN: Code duplicated, block: B:136:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:199:0x0586  */
    /* JADX WARN: Code duplicated, block: B:201:0x058a  */
    /* JADX WARN: Code duplicated, block: B:205:0x059b  */
    /* JADX WARN: Code duplicated, block: B:208:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:214:0x05db A[LOOP:8: B:213:0x05d9->B:214:0x05db, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:217:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:237:0x05c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x05ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:94:0x0277  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r2v8 java.lang.Object, still in use, count: 2, list:
          (r2v8 java.lang.Object) from 0x0582: PHI (r2 I:??) = (r2v3 java.lang.Object), (r2v8 java.lang.Object) binds: [B:196:0x0581, B:234:0x0582] A[DONT_GENERATE, DONT_INLINE]
          (r2v8 java.lang.Object) from 0x057a: CHECK_CAST (zk0) (r2v8 java.lang.Object)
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
    @Override // defpackage.et5
    public final java.lang.Object b() {
        /*
            Method dump skipped, instruction units count: 1698
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ly9.b():java.lang.Object");
    }

    public /* synthetic */ ly9(eji ejiVar, sla slaVar, vla vlaVar) {
        this.q = (byte) 7;
        this.t = ejiVar;
        this.u = vlaVar;
    }

    public /* synthetic */ ly9(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
