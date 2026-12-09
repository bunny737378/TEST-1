package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yw5 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ v2 t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ yw5(v2 v2Var, gt5 gt5Var) {
        this.t = v2Var;
        this.u = gt5Var;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0033  */
    /* JADX WARN: Code duplicated, block: B:14:0x0036  */
    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:1: B:18:0x003f->B:34:?, LOOP_END, SYNTHETIC] */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v8 java.lang.Object, still in use, count: 2, list:
          (r0v8 java.lang.Object) from 0x002f: PHI (r0 I:??) = (r0v2 java.lang.Object), (r0v8 java.lang.Object) binds: [B:10:0x002e, B:30:0x002f] A[DONT_GENERATE, DONT_INLINE]
          (r0v8 java.lang.Object) from 0x0027: CHECK_CAST (d0e) (r0v8 java.lang.Object)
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
    public final java.lang.Object p(java.lang.Object r6, java.lang.Object r7) {
        /*
            r5 = this;
            byte r0 = r5.q
            woi r1 = defpackage.woi.a
            gt5 r2 = r5.u
            v2 r5 = r5.t
            switch(r0) {
                case 0: goto L59;
                default: goto Lb;
            }
        Lb:
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            java.util.Iterator r5 = r5.iterator()
        L1b:
            boolean r0 = r5.hasNext()
            r3 = 0
            if (r0 == 0) goto L2e
            java.lang.Object r0 = r5.next()
            r4 = r0
            d0e r4 = (defpackage.d0e) r4
            int r4 = r4.a
            if (r4 != r6) goto L1b
            goto L2f
        L2e:
            r0 = r3
        L2f:
            d0e r0 = (defpackage.d0e) r0
            if (r0 == 0) goto L36
            java.util.List r5 = r0.g
            goto L37
        L36:
            r5 = r3
        L37:
            if (r5 != 0) goto L3b
            mp4 r5 = defpackage.mp4.q
        L3b:
            java.util.Iterator r5 = r5.iterator()
        L3f:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L51
            java.lang.Object r6 = r5.next()
            r0 = r6
            nx4 r0 = (defpackage.nx4) r0
            int r0 = r0.a
            if (r0 != r7) goto L3f
            r3 = r6
        L51:
            nx4 r3 = (defpackage.nx4) r3
            if (r3 == 0) goto L58
            r2.j(r3)
        L58:
            return r1
        L59:
            uu5 r6 = (defpackage.uu5) r6
            java.lang.Integer r7 = (java.lang.Integer) r7
            r7.getClass()
            r7 = 1
            int r7 = defpackage.nal.K(r7)
            defpackage.gq4.p(r5, r2, r6, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yw5.p(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public /* synthetic */ yw5(v2 v2Var, gt5 gt5Var, int i) {
        this.t = v2Var;
        this.u = gt5Var;
    }
}
