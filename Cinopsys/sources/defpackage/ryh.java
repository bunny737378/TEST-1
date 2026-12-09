package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ryh {
    public final mrb a;
    public final mrb b;
    public final mrb c;
    public final bla d;
    public final bla e;

    public ryh(hc3 hc3Var) {
        hc3Var.getClass();
        xw2 xw2Var = uk4.t;
        yk4 yk4Var = yk4.SECONDS;
        this.a = new mrb(3, bki.d0(1, yk4Var), hc3Var, 1);
        this.b = new mrb(475, bki.d0(5, yk4.MINUTES), hc3Var, 100);
        this.c = new mrb(1, bki.d0(1, yk4Var), hc3Var, 0);
        this.d = new bla();
        this.e = new bla();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        if (r7.a.a(r8, r0) == r6) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.k60 r8, defpackage.la3 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.pyh
            if (r0 == 0) goto L13
            r0 = r9
            pyh r0 = (defpackage.pyh) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            pyh r0 = new pyh
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L40
            if (r1 == r5) goto L3a
            if (r1 == r4) goto L34
            if (r1 != r3) goto L2e
            defpackage.d26.N(r9)
            goto L68
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L34:
            k60 r8 = r0.v
            defpackage.d26.N(r9)
            goto L5b
        L3a:
            k60 r8 = r0.v
            defpackage.d26.N(r9)
            goto L4f
        L40:
            defpackage.d26.N(r9)
            r0.v = r8
            r0.y = r5
            bla r9 = r7.d
            java.lang.Object r9 = r9.b(r0)
            if (r9 == r6) goto L67
        L4f:
            r0.v = r8
            r0.y = r4
            mrb r9 = r7.b
            java.lang.Object r9 = r9.a(r8, r0)
            if (r9 == r6) goto L67
        L5b:
            r0.v = r2
            r0.y = r3
            mrb r7 = r7.a
            java.lang.Object r7 = r7.a(r8, r0)
            if (r7 != r6) goto L68
        L67:
            return r6
        L68:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ryh.a(k60, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r6.c.a(r7, r0) == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.k60 r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.qyh
            if (r0 == 0) goto L13
            r0 = r8
            qyh r0 = (defpackage.qyh) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            qyh r0 = new qyh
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
            bla r8 = r6.e
            java.lang.Object r8 = r8.b(r0)
            if (r8 == r5) goto L52
        L46:
            r0.v = r2
            r0.y = r3
            mrb r6 = r6.c
            java.lang.Object r6 = r6.a(r7, r0)
            if (r6 != r5) goto L53
        L52:
            return r5
        L53:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ryh.b(k60, la3):java.lang.Object");
    }
}
