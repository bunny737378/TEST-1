package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class wf0 implements wt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ qt5 B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ String t;
    public final /* synthetic */ int u;
    public final /* synthetic */ float v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ wf0(ws4 ws4Var, String str, String str2, int i, LinkedHashMap linkedHashMap, float f, l76 l76Var, mg0 mg0Var, vt5 vt5Var, e4a e4aVar) {
        this.w = ws4Var;
        this.t = str;
        this.x = str2;
        this.u = i;
        this.y = linkedHashMap;
        this.v = f;
        this.z = l76Var;
        this.A = mg0Var;
        this.B = vt5Var;
        this.C = e4aVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x012c  */
    /* JADX WARN: Code duplicated, block: B:40:0x0143  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r3v20 java.lang.Object, still in use, count: 2, list:
          (r3v20 java.lang.Object) from 0x0128: PHI (r3 I:??) = (r3v9 java.lang.Object), (r3v20 java.lang.Object) binds: [B:33:0x0127, B:84:0x0128] A[DONT_GENERATE, DONT_INLINE]
          (r3v20 java.lang.Object) from 0x0120: CHECK_CAST (k3b) (r3v20 java.lang.Object)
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
    @Override // defpackage.wt5
    public final java.lang.Object n(java.lang.Object r55, java.lang.Object r56, java.lang.Object r57, java.lang.Object r58) {
        /*
            Method dump skipped, instruction units count: 970
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wf0.n(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ wf0(String str, gt5 gt5Var, e1g e1gVar, et5 et5Var, et5 et5Var2, ck5 ck5Var, gt5 gt5Var2, int i, float f, wh9 wh9Var) {
        this.t = str;
        this.w = gt5Var;
        this.x = e1gVar;
        this.y = et5Var;
        this.z = et5Var2;
        this.A = ck5Var;
        this.B = gt5Var2;
        this.u = i;
        this.v = f;
        this.C = wh9Var;
    }
}
