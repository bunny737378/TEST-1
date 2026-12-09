package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zi5 implements sg5 {
    public final /* synthetic */ sg5 q;
    public final /* synthetic */ ugd t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ gt5 v;

    public zi5(sg5 sg5Var, ugd ugdVar, boolean z, gt5 gt5Var) {
        this.q = sg5Var;
        this.t = ugdVar;
        this.u = z;
        this.v = gt5Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0057, code lost:
    
        if (r6.m(r8, r0) == r5) goto L21;
     */
    @Override // defpackage.sg5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m(java.lang.Object r7, defpackage.ja3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.yi5
            if (r0 == 0) goto L13
            r0 = r8
            yi5 r0 = (defpackage.yi5) r0
            int r1 = r0.w
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.w = r1
            goto L18
        L13:
            yi5 r0 = new yi5
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.v
            int r1 = r0.w
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r8)
            goto L5a
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            sg5 r6 = r0.x
            defpackage.d26.N(r8)
            goto L4f
        L37:
            defpackage.d26.N(r8)
            java.util.Set r7 = (java.util.Set) r7
            sg5 r7 = r6.q
            r0.x = r7
            r0.w = r4
            ugd r8 = r6.t
            boolean r1 = r6.u
            gt5 r6 = r6.v
            java.lang.Object r8 = defpackage.bki.Q(r8, r4, r1, r6, r0)
            if (r8 == r5) goto L59
            r6 = r7
        L4f:
            r0.x = r2
            r0.w = r3
            java.lang.Object r6 = r6.m(r8, r0)
            if (r6 != r5) goto L5a
        L59:
            return r5
        L5a:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zi5.m(java.lang.Object, ja3):java.lang.Object");
    }
}
