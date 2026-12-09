package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class od9 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ do7 t;
    public final /* synthetic */ float u;
    public final /* synthetic */ float v;

    public /* synthetic */ od9(do7 do7Var, float f, float f2, byte b) {
        this.q = b;
        this.t = do7Var;
        this.u = f;
        this.v = f2;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    /* JADX WARN: Code duplicated, block: B:19:0x005c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0068  */
    /*  JADX ERROR: JadxRuntimeException in pass: IfRegionVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r5v4 java.lang.Object, still in use, count: 2, list:
          (r5v4 java.lang.Object) from 0x004f: PHI (r5 I:??) = (r5v1 java.lang.Object), (r5v4 java.lang.Object) binds: [B:15:0x004e, B:25:0x004f] A[DONT_GENERATE, DONT_INLINE]
          (r5v4 java.lang.Object) from 0x0041: CHECK_CAST (xn7) (r5v4 java.lang.Object)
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
            r8 = this;
            byte r0 = r8.q
            r1 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            float r3 = r8.v
            float r4 = r8.u
            do7 r8 = r8.t
            switch(r0) {
                case 0: goto L2c;
                default: goto Le;
            }
        Le:
            zn7 r8 = r8.d
            java.lang.Object r0 = r8.b
            c4b r0 = (defpackage.c4b) r0
            int r0 = r0.h()
            if (r0 > 0) goto L27
            java.lang.Object r8 = r8.c
            c4b r8 = (defpackage.c4b) r8
            int r8 = r8.h()
            float r8 = (float) r8
            float r2 = defpackage.ee6.b(r8, r4, r3, r1, r2)
        L27:
            java.lang.Float r8 = java.lang.Float.valueOf(r2)
            return r8
        L2c:
            wn7 r0 = r8.h()
            java.util.List r0 = r0.n
            java.util.Iterator r0 = r0.iterator()
        L36:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L4e
            java.lang.Object r5 = r0.next()
            r6 = r5
            xn7 r6 = (defpackage.xn7) r6
            java.lang.Object r6 = r6.k
            java.lang.String r7 = "metadata"
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L36
            goto L4f
        L4e:
            r5 = 0
        L4f:
            xn7 r5 = (defpackage.xn7) r5
            if (r5 == 0) goto L5c
            float r4 = r4 + r3
            int r8 = r5.o
            float r8 = (float) r8
            float r1 = defpackage.ee6.b(r4, r8, r3, r1, r2)
            goto L69
        L5c:
            zn7 r8 = r8.d
            java.lang.Object r8 = r8.b
            c4b r8 = (defpackage.c4b) r8
            int r8 = r8.h()
            if (r8 <= 0) goto L69
            r1 = r2
        L69:
            java.lang.Float r8 = java.lang.Float.valueOf(r1)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od9.b():java.lang.Object");
    }
}
