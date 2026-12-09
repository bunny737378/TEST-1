package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class v4i {
    public static final ai2 a = d26.o(p4i.z, new n4i(0), "TraktHeaders");
    public static final ai2 b = d26.o(s4i.z, new n4i(1), "TraktRetry");
    public static final ai2 c = d26.o(q4i.z, new n4i(2), "TraktRateLimit");
    public static final ai2 d = d26.p("JsonContentTypeHeader", new n4i(3));

    /* JADX WARN: Code duplicated, block: B:25:0x004f A[Catch: CancellationException -> 0x008a, TRY_ENTER, TryCatch #1 {CancellationException -> 0x008a, blocks: (B:13:0x0029, B:28:0x006c, B:25:0x004f, B:29:0x0073), top: B:39:0x0021 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0069  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x0069 -> B:28:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object a(defpackage.oqc r12, long r13, defpackage.la3 r15) {
        /*
            boolean r0 = r15 instanceof defpackage.u4i
            if (r0 == 0) goto L13
            r0 = r15
            u4i r0 = (defpackage.u4i) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            u4i r0 = new u4i
            r0.<init>(r15)
        L18:
            java.lang.Object r15 = r0.y
            int r1 = r0.z
            mqc r2 = defpackage.mqc.a
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L42
            if (r1 == r5) goto L33
            if (r1 != r4) goto L2d
            oqc r12 = r0.v
            defpackage.d26.N(r15)     // Catch: java.util.concurrent.CancellationException -> L8a
            goto L87
        L2d:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r12)
            return r3
        L33:
            long r12 = r0.x
            long r6 = r0.w
            oqc r14 = r0.v
            defpackage.d26.N(r15)     // Catch: java.util.concurrent.CancellationException -> L3f
            r15 = r0
            r0 = r6
            goto L6c
        L3f:
            r13 = move-exception
            r12 = r14
            goto L8b
        L42:
            defpackage.d26.N(r15)
            r15 = r0
            r0 = r13
        L47:
            r6 = 0
            int r6 = (r6 > r13 ? 1 : (r6 == r13 ? 0 : -1))
            jc3 r7 = defpackage.jc3.q
            if (r6 >= 0) goto L73
            n5g r6 = r12.a     // Catch: java.util.concurrent.CancellationException -> L8a
            lqc r8 = new lqc     // Catch: java.util.concurrent.CancellationException -> L8a
            r8.<init>(r0, r13)     // Catch: java.util.concurrent.CancellationException -> L8a
            r6.n(r3, r8)     // Catch: java.util.concurrent.CancellationException -> L8a
            r15.v = r12     // Catch: java.util.concurrent.CancellationException -> L8a
            r15.w = r0     // Catch: java.util.concurrent.CancellationException -> L8a
            r15.x = r13     // Catch: java.util.concurrent.CancellationException -> L8a
            r15.z = r5     // Catch: java.util.concurrent.CancellationException -> L8a
            r8 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r6 = defpackage.bf3.p(r8, r15)     // Catch: java.util.concurrent.CancellationException -> L8a
            if (r6 == r7) goto L86
            r10 = r13
            r14 = r12
            r12 = r10
        L6c:
            r6 = -1
            long r12 = r12 + r6
            r10 = r12
            r12 = r14
            r13 = r10
            goto L47
        L73:
            n5g r13 = r12.a     // Catch: java.util.concurrent.CancellationException -> L8a
            r13.n(r3, r2)     // Catch: java.util.concurrent.CancellationException -> L8a
            r15.v = r12     // Catch: java.util.concurrent.CancellationException -> L8a
            r15.w = r0     // Catch: java.util.concurrent.CancellationException -> L8a
            r15.z = r4     // Catch: java.util.concurrent.CancellationException -> L8a
            r13 = 100
            java.lang.Object r12 = defpackage.bf3.p(r13, r15)     // Catch: java.util.concurrent.CancellationException -> L8a
            if (r12 != r7) goto L87
        L86:
            return r7
        L87:
            woi r12 = defpackage.woi.a
            return r12
        L8a:
            r13 = move-exception
        L8b:
            n5g r12 = r12.a
            r12.n(r3, r2)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v4i.a(oqc, long, la3):java.lang.Object");
    }
}
