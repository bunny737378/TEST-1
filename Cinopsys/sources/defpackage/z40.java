package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class z40 {
    public final s77 a;
    public final ce5 b;
    public final fc0 c;
    public final List d;
    public final n5g e;
    public final oyc f;
    public volatile boolean g;
    public final sv2 h;

    public z40(s77 s77Var, ce5 ce5Var, hc3 hc3Var, fc0 fc0Var, List list) {
        s77Var.getClass();
        hc3Var.getClass();
        fc0Var.getClass();
        list.getClass();
        this.a = s77Var;
        this.b = ce5Var;
        this.c = fc0Var;
        this.d = list;
        n5g n5gVarA = o5g.a(null);
        this.e = n5gVarA;
        this.f = rn3.s(n5gVarA);
        this.h = e77.a();
        i53.A(hc3Var, null, null, new x40(this, null, (byte) 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:13:0x002c, B:18:0x0038, B:26:0x0060, B:28:0x0073, B:31:0x008e, B:33:0x0094, B:19:0x003c, B:24:0x004f, B:22:0x0043), top: B:41:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #0 {all -> 0x00a7, blocks: (B:13:0x002c, B:18:0x0038, B:26:0x0060, B:28:0x0073, B:31:0x008e, B:33:0x0094, B:19:0x003c, B:24:0x004f, B:22:0x0043), top: B:41:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009e, code lost:
    
        if (r3.b(2020114, r1) == r2) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.la3 r9) {
        /*
            r8 = this;
            woi r0 = defpackage.woi.a
            boolean r1 = r9 instanceof defpackage.y40
            if (r1 == 0) goto L15
            r1 = r9
            y40 r1 = (defpackage.y40) r1
            int r2 = r1.y
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.y = r2
            goto L1a
        L15:
            y40 r1 = new y40
            r1.<init>(r8, r9)
        L1a:
            java.lang.Object r9 = r1.w
            jc3 r2 = defpackage.jc3.q
            int r3 = r1.y
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r3 == 0) goto L40
            if (r3 == r7) goto L3c
            if (r3 == r5) goto L36
            if (r3 != r4) goto L30
            defpackage.d26.N(r9)     // Catch: java.lang.Throwable -> La7
            goto La1
        L30:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r6
        L36:
            java.lang.Integer r3 = r1.v
            defpackage.d26.N(r9)     // Catch: java.lang.Throwable -> La7
            goto L60
        L3c:
            defpackage.d26.N(r9)     // Catch: java.lang.Throwable -> La7
            goto L4f
        L40:
            defpackage.d26.N(r9)
            s77 r9 = r8.a     // Catch: java.lang.Throwable -> La7
            ba1 r9 = r9.c     // Catch: java.lang.Throwable -> La7
            r1.y = r7     // Catch: java.lang.Throwable -> La7
            java.lang.Object r9 = defpackage.bf3.v(r9, r1)     // Catch: java.lang.Throwable -> La7
            if (r9 == r2) goto La0
        L4f:
            r3 = r9
            java.lang.Integer r3 = (java.lang.Integer) r3     // Catch: java.lang.Throwable -> La7
            s77 r9 = r8.a     // Catch: java.lang.Throwable -> La7
            ba1 r9 = r9.b     // Catch: java.lang.Throwable -> La7
            r1.v = r3     // Catch: java.lang.Throwable -> La7
            r1.y = r5     // Catch: java.lang.Throwable -> La7
            java.lang.Object r9 = defpackage.bf3.v(r9, r1)     // Catch: java.lang.Throwable -> La7
            if (r9 == r2) goto La0
        L60:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> La7
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> La7
            fc0 r5 = r8.c     // Catch: java.lang.Throwable -> La7
            r5.getClass()     // Catch: java.lang.Throwable -> La7
            java.util.List r5 = r8.d     // Catch: java.lang.Throwable -> La7
            gri r9 = defpackage.bki.r(r3, r9, r5)     // Catch: java.lang.Throwable -> La7
            if (r9 == 0) goto L89
            r8.g = r7     // Catch: java.lang.Throwable -> La7
            n5g r5 = r8.e     // Catch: java.lang.Throwable -> La7
            r5.getClass()     // Catch: java.lang.Throwable -> La7
            r5.n(r6, r9)     // Catch: java.lang.Throwable -> La7
            ce5 r5 = r8.b     // Catch: java.lang.Throwable -> La7
            fq r7 = new fq     // Catch: java.lang.Throwable -> La7
            java.lang.String r9 = r9.a     // Catch: java.lang.Throwable -> La7
            r7.<init>(r9)     // Catch: java.lang.Throwable -> La7
            r5.b(r7)     // Catch: java.lang.Throwable -> La7
        L89:
            r9 = 2020114(0x1ed312, float:2.830783E-39)
            if (r3 == 0) goto L94
            int r3 = r3.intValue()     // Catch: java.lang.Throwable -> La7
            if (r9 <= r3) goto La1
        L94:
            s77 r3 = r8.a     // Catch: java.lang.Throwable -> La7
            r1.v = r6     // Catch: java.lang.Throwable -> La7
            r1.y = r4     // Catch: java.lang.Throwable -> La7
            java.lang.Object r9 = r3.b(r9, r1)     // Catch: java.lang.Throwable -> La7
            if (r9 != r2) goto La1
        La0:
            return r2
        La1:
            sv2 r8 = r8.h
            r8.g0(r0)
            return r0
        La7:
            r9 = move-exception
            sv2 r8 = r8.h
            r8.g0(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z40.a(la3):java.lang.Object");
    }
}
