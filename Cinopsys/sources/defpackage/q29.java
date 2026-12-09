package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class q29 {
    public final mrb a;
    public final bla b;
    public final pe8 c;

    public q29(hc3 hc3Var) {
        hc3Var.getClass();
        xw2 xw2Var = uk4.t;
        this.a = new mrb(3, bki.d0(1, yk4.SECONDS), hc3Var, 1);
        new mrb(285, bki.d0(5, yk4.MINUTES), hc3Var, 30);
        this.b = new bla();
        this.c = new pe8((byte) 17);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r6.a.a(r7, r0) == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.k60 r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.p29
            if (r0 == 0) goto L13
            r0 = r8
            p29 r0 = (defpackage.p29) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            p29 r0 = new p29
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r8)
            goto L53
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            k60 r7 = r0.v
            defpackage.d26.N(r8)
            goto L46
        L37:
            defpackage.d26.N(r8)
            r0.v = r7
            r0.y = r4
            bla r8 = r6.b
            java.lang.Object r8 = r8.b(r0)
            if (r8 == r5) goto L52
        L46:
            r0.v = r2
            r0.y = r3
            mrb r6 = r6.a
            java.lang.Object r6 = r6.a(r7, r0)
            if (r6 != r5) goto L53
        L52:
            return r5
        L53:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q29.a(k60, la3):java.lang.Object");
    }
}
