package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gyb implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ gyb(xtd xtdVar, a6a a6aVar, ut5 ut5Var, ut5 ut5Var2) {
        this.q = (byte) 7;
        this.t = xtdVar;
        this.w = a6aVar;
        this.u = ut5Var;
        this.v = ut5Var2;
    }

    /* JADX WARN: Code duplicated, block: B:121:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:124:0x05d5  */
    /* JADX WARN: Code duplicated, block: B:125:0x05de  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v42, types: [java.lang.Object, java.util.List, mx6] */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.lang.Object[], java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r3v35, types: [float] */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37, types: [ph4] */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v44, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v28, types: [p26] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v8 java.lang.Object, still in use, count: 2, list:
          (r5v8 java.lang.Object) from 0x05b6: PHI (r5 I:??) = (r5v5 java.lang.Object), (r5v8 java.lang.Object) binds: [B:118:0x05b5, B:157:0x05b6] A[DONT_GENERATE, DONT_INLINE]
          (r5v8 java.lang.Object) from 0x05a4: CHECK_CAST (zwh) (r5v8 java.lang.Object)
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
    public final java.lang.Object j(java.lang.Object r60) {
        /*
            Method dump skipped, instruction units count: 1818
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gyb.j(java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ gyb(byte b, gt5 gt5Var, Object obj, Object obj2, Object obj3) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.w = gt5Var;
        this.v = obj3;
    }

    public /* synthetic */ gyb(Double d, Double d2, List list, ArrayList arrayList) {
        this.q = (byte) 5;
        this.u = d;
        this.v = d2;
        this.t = list;
        this.w = arrayList;
    }

    public /* synthetic */ gyb(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }

    public /* synthetic */ gyb(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
        this.v = obj3;
        this.w = obj4;
    }
}
