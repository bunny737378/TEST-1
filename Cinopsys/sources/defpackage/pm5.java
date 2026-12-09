package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class pm5 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ pm5(uv4 uv4Var, wv0 wv0Var, String str, et5 et5Var, int i) {
        this.q = (byte) 19;
        this.v = uv4Var;
        this.u = wv0Var;
        this.w = str;
        this.t = et5Var;
    }

    /* JADX WARN: Code duplicated, block: B:243:0x0298 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x031d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:? A[LOOP:4: B:87:0x0306->B:251:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0272  */
    /* JADX WARN: Code duplicated, block: B:58:0x027c  */
    /* JADX WARN: Code duplicated, block: B:61:0x0286  */
    /* JADX WARN: Code duplicated, block: B:66:0x029c  */
    /* JADX WARN: Code duplicated, block: B:83:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:84:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:86:0x0302  */
    /* JADX WARN: Code duplicated, block: B:89:0x030c  */
    /* JADX WARN: Multi-variable type inference failed */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r7v40 java.lang.Object, still in use, count: 2, list:
          (r7v40 java.lang.Object) from 0x02f2: PHI (r7 I:??) = (r7v37 java.lang.Object), (r7v40 java.lang.Object) binds: [B:80:0x02f1, B:247:0x02f2] A[DONT_GENERATE, DONT_INLINE]
          (r7v40 java.lang.Object) from 0x02e4: CHECK_CAST (l1f) (r7v40 java.lang.Object)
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
    @Override // defpackage.ut5
    public final java.lang.Object p(java.lang.Object r48, java.lang.Object r49) {
        /*
            Method dump skipped, instruction units count: 2460
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pm5.p(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ pm5(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4, boolean z) {
        this.q = b;
        this.v = obj;
        this.t = obj2;
        this.w = obj3;
        this.u = obj4;
    }

    public /* synthetic */ pm5(byte b, int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.t = obj3;
        this.u = obj4;
    }

    public /* synthetic */ pm5(et5 et5Var, et5 et5Var2, gce gceVar, rja rjaVar, int i) {
        this.q = (byte) 12;
        this.t = et5Var;
        this.u = et5Var2;
        this.v = gceVar;
        this.w = rjaVar;
    }

    public /* synthetic */ pm5(et5 et5Var, Object obj, Object obj2, e4a e4aVar, byte b) {
        this.q = b;
        this.t = et5Var;
        this.v = obj;
        this.w = obj2;
        this.u = e4aVar;
    }

    public /* synthetic */ pm5(Object obj, et5 et5Var, et5 et5Var2, Object obj2, int i, byte b) {
        this.q = b;
        this.v = obj;
        this.t = et5Var;
        this.u = et5Var2;
        this.w = obj2;
    }

    public /* synthetic */ pm5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.v = obj;
        this.w = obj2;
        this.t = obj3;
        this.u = obj4;
    }

    public /* synthetic */ pm5(String str, et5 et5Var, et5 et5Var2, sr9 sr9Var, int i) {
        this.q = (byte) 6;
        this.w = str;
        this.t = et5Var;
        this.u = et5Var2;
        this.v = sr9Var;
    }

    public /* synthetic */ pm5(String str, et5 et5Var, iyc iycVar, gt5 gt5Var) {
        this.q = (byte) 28;
        this.w = str;
        this.t = et5Var;
        this.v = iycVar;
        this.u = gt5Var;
    }

    public /* synthetic */ pm5(List list, String str, gt5 gt5Var, et5 et5Var, int i) {
        this.q = (byte) 29;
        this.v = list;
        this.w = str;
        this.u = gt5Var;
        this.t = et5Var;
    }
}
