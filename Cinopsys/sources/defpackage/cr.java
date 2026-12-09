package defpackage;

import android.content.Context;
import android.net.Uri;
import androidx.glance.appwidget.AsyncRequestWorker;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cr extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public Object y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr(byte b, ja3 ja3Var, Object obj, Object obj2) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r10.f(r9, r1) == r6) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object A(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.z
            e4a r0 = (defpackage.e4a) r0
            byte r1 = r9.x
            r2 = 0
            woi r3 = defpackage.woi.a
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L21
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L17
            defpackage.d26.N(r10)
            goto L4d
        L17:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r2
        L1d:
            defpackage.d26.N(r10)
            goto L39
        L21:
            defpackage.d26.N(r10)
            int r10 = com.cinopsys.movieshows.MainActivity.M0
            java.lang.Object r10 = r0.getValue()
            rt6 r10 = (defpackage.rt6) r10
            if (r10 != 0) goto L2f
            return r3
        L2f:
            r9.x = r5
            r7 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r10 = defpackage.bf3.p(r7, r9)
            if (r10 == r6) goto L4c
        L39:
            java.lang.Object r10 = r9.y
            yz r10 = (defpackage.yz) r10
            java.lang.Float r1 = new java.lang.Float
            r5 = 1065353216(0x3f800000, float:1.0)
            r1.<init>(r5)
            r9.x = r4
            java.lang.Object r9 = r10.f(r9, r1)
            if (r9 != r6) goto L4d
        L4c:
            return r6
        L4d:
            int r9 = com.cinopsys.movieshows.MainActivity.M0
            r0.setValue(r2)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.A(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005d, code lost:
    
        if (defpackage.q7b.Y(r8, r0, r7) == r6) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object B(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.z
            e29 r0 = (defpackage.e29) r0
            java.lang.Object r1 = r7.y
            java.util.List r1 = (java.util.List) r1
            byte r2 = r7.x
            r3 = 0
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r2 == 0) goto L23
            if (r2 == r5) goto L1f
            if (r2 != r4) goto L19
            defpackage.d26.N(r8)
            goto L60
        L19:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r3
        L1f:
            defpackage.d26.N(r8)
            goto L32
        L23:
            defpackage.d26.N(r8)
            v70 r8 = r0.n
            r7.y = r1
            r7.x = r5
            java.lang.Object r8 = r8.n(r1, r7)
            if (r8 == r6) goto L5f
        L32:
            w1j r8 = r0.k
            java.util.ArrayList r0 = new java.util.ArrayList
            r2 = 10
            int r2 = defpackage.rl2.t0(r1, r2)
            r0.<init>(r2)
            java.util.Iterator r1 = r1.iterator()
        L43:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L55
            java.lang.Object r2 = r1.next()
            u09 r2 = (defpackage.u09) r2
            vtg r2 = r2.a
            r0.add(r2)
            goto L43
        L55:
            r7.y = r3
            r7.x = r4
            java.lang.Object r7 = defpackage.q7b.Y(r8, r0, r7)
            if (r7 != r6) goto L60
        L5f:
            return r6
        L60:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.B(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
    
        if (r6.f(r5, r0) == r3) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object C(java.lang.Object r6) {
        /*
            r5 = this;
            byte r0 = r5.x
            r1 = 2
            r2 = 1
            jc3 r3 = defpackage.jc3.q
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            defpackage.d26.N(r6)
            goto L45
        L10:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L17:
            defpackage.d26.N(r6)
            goto L31
        L1b:
            defpackage.d26.N(r6)
            java.lang.Object r6 = r5.y
            yz r6 = (defpackage.yz) r6
            java.lang.Float r0 = new java.lang.Float
            r4 = 1082130432(0x40800000, float:4.0)
            r0.<init>(r4)
            r5.x = r2
            java.lang.Object r6 = r6.f(r5, r0)
            if (r6 == r3) goto L44
        L31:
            java.lang.Object r6 = r5.z
            yz r6 = (defpackage.yz) r6
            java.lang.Float r0 = new java.lang.Float
            r2 = 1065353216(0x3f800000, float:1.0)
            r0.<init>(r2)
            r5.x = r1
            java.lang.Object r5 = r6.f(r5, r0)
            if (r5 != r3) goto L45
        L44:
            return r3
        L45:
            woi r5 = defpackage.woi.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.C(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0026 A[Catch: all -> 0x005e, TRY_ENTER, TryCatch #0 {all -> 0x005e, blocks: (B:6:0x0015, B:13:0x0026, B:15:0x0030, B:17:0x003c, B:10:0x001f), top: B:25:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0030 A[Catch: all -> 0x005e, TryCatch #0 {all -> 0x005e, blocks: (B:6:0x0015, B:13:0x0026, B:15:0x0030, B:17:0x003c, B:10:0x001f), top: B:25:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:17:0x003c A[Catch: all -> 0x005e, PHI: r10
      0x003c: PHI (r10v1 java.lang.Object) = (r10v7 java.lang.Object), (r10v0 java.lang.Object) binds: [B:16:0x003a, B:10:0x001f] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x005e, blocks: (B:6:0x0015, B:13:0x0026, B:15:0x0030, B:17:0x003c, B:10:0x001f), top: B:25:0x000f }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0056 -> B:13:0x0026). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object E(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.z
            pt9 r0 = (defpackage.pt9) r0
            java.lang.Object r1 = r9.y
            hc3 r1 = (defpackage.hc3) r1
            byte r2 = r9.x
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r2 == 0) goto L23
            if (r2 == r4) goto L1f
            if (r2 != r3) goto L19
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L5e
            goto L26
        L19:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r5
        L1f:
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L5e
            goto L3c
        L23:
            defpackage.d26.N(r10)
        L26:
            yb3 r10 = r1.i()     // Catch: java.lang.Throwable -> L5e
            boolean r10 = defpackage.ick.f0(r10)     // Catch: java.lang.Throwable -> L5e
            if (r10 == 0) goto L59
            rp1 r10 = r0.i     // Catch: java.lang.Throwable -> L5e
            r9.y = r1     // Catch: java.lang.Throwable -> L5e
            r9.x = r4     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r10 = r10.t(r9)     // Catch: java.lang.Throwable -> L5e
            if (r10 == r6) goto L58
        L3c:
            lt9 r10 = (defpackage.lt9) r10     // Catch: java.lang.Throwable -> L5e
            w04 r2 = r0.c     // Catch: java.lang.Throwable -> L5e
            r7 = 1086324736(0x40c00000, float:6.0)
            float r2 = r2.y0(r7)     // Catch: java.lang.Throwable -> L5e
            w04 r7 = r0.c     // Catch: java.lang.Throwable -> L5e
            r8 = 1065353216(0x3f800000, float:1.0)
            float r7 = r7.y0(r8)     // Catch: java.lang.Throwable -> L5e
            r9.y = r1     // Catch: java.lang.Throwable -> L5e
            r9.x = r3     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r10 = r0.f(r10, r2, r7, r9)     // Catch: java.lang.Throwable -> L5e
            if (r10 != r6) goto L26
        L58:
            return r6
        L59:
            r0.j = r5
            woi r9 = defpackage.woi.a
            return r9
        L5e:
            r9 = move-exception
            r0.j = r5
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.E(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:30:0x00b9 A[PHI: r9 r15
      0x00b9: PHI (r9v3 cr) = (r9v2 cr), (r9v0 cr), (r9v0 cr), (r9v0 cr) binds: [B:16:0x006c, B:25:0x00a4, B:29:0x00b7, B:12:0x0037] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r15v3 jc3) = (r15v2 jc3), (r15v5 jc3), (r15v5 jc3), (r15v6 jc3) binds: [B:16:0x006c, B:25:0x00a4, B:29:0x00b7, B:12:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c0, code lost:
    
        if (r13.b(r9) == r15) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object F(java.lang.Object r18) {
        /*
            Method dump skipped, instruction units count: 201
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.F(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007a  */
    /* JADX WARN: Code duplicated, block: B:32:0x007b A[Catch: Exception -> 0x015b, CancellationException -> 0x015e, PHI: r4
      0x007b: PHI (r4v11 java.lang.String) = (r4v10 java.lang.String), (r4v12 java.lang.String) binds: [B:29:0x0076, B:31:0x007a] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {CancellationException -> 0x015e, Exception -> 0x015b, blocks: (B:7:0x001b, B:26:0x006a, B:28:0x0074, B:32:0x007b, B:33:0x007d, B:35:0x0088, B:37:0x0090, B:38:0x0155, B:11:0x0028, B:16:0x003d, B:18:0x0047, B:21:0x004d, B:23:0x005b, B:14:0x0031), top: B:45:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0088 A[Catch: Exception -> 0x015b, CancellationException -> 0x015e, TryCatch #2 {CancellationException -> 0x015e, Exception -> 0x015b, blocks: (B:7:0x001b, B:26:0x006a, B:28:0x0074, B:32:0x007b, B:33:0x007d, B:35:0x0088, B:37:0x0090, B:38:0x0155, B:11:0x0028, B:16:0x003d, B:18:0x0047, B:21:0x004d, B:23:0x005b, B:14:0x0031), top: B:45:0x0011 }] */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0067, code lost:
    
        if (r0 == r8) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object G(java.lang.Object r89) {
        /*
            Method dump skipped, instruction units count: 352
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.G(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x011d, code lost:
    
        if (r1 == r11) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object H(java.lang.Object r96) {
        /*
            Method dump skipped, instruction units count: 708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.H(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r10 != r8) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        if (defpackage.ual.y(r2, r10, r9) == r8) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object I(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.z
            dba r0 = (defpackage.dba) r0
            aba r1 = r0.a
            java.lang.Object r2 = r9.y
            sg5 r2 = (defpackage.sg5) r2
            byte r3 = r9.x
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            jc3 r8 = defpackage.jc3.q
            if (r3 == 0) goto L2c
            if (r3 == r6) goto L28
            if (r3 == r5) goto L24
            if (r3 != r4) goto L1e
            defpackage.d26.N(r10)
            goto L57
        L1e:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r7
        L24:
            defpackage.d26.N(r10)
            goto L4a
        L28:
            defpackage.d26.N(r10)     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L5a
            goto L3b
        L2c:
            defpackage.d26.N(r10)
            ob0 r10 = r0.b     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L5a
            r9.y = r2     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L5a
            r9.x = r6     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L5a
            java.util.Set r10 = r10.a()     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L5a
            if (r10 == r8) goto L56
        L3b:
            java.util.Set r10 = (java.util.Set) r10     // Catch: java.lang.Exception -> L3e java.util.concurrent.CancellationException -> L5a
            goto L40
        L3e:
            tp4 r10 = defpackage.tp4.q
        L40:
            r9.y = r2
            r9.x = r5
            java.lang.Object r10 = r1.a(r10, r9)
            if (r10 == r8) goto L56
        L4a:
            yj r10 = r1.b
            r9.y = r7
            r9.x = r4
            java.lang.Object r9 = defpackage.ual.y(r2, r10, r9)
            if (r9 != r8) goto L57
        L56:
            return r8
        L57:
            woi r9 = defpackage.woi.a
            return r9
        L5a:
            r9 = move-exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.I(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01d2, code lost:
    
        if (r0 == r8) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object J(java.lang.Object r72) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.J(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00a4, code lost:
    
        if (r1.k(r58) == r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0121, code lost:
    
        if (r1.m(r58) == r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x019f, code lost:
    
        if (r1.h(r58) == r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x01aa, code lost:
    
        if (r1.g(r58) == r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0227, code lost:
    
        if (r1.l(r58) == r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x02a4, code lost:
    
        if (r1.r(r58) == r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0321, code lost:
    
        if (r1.q(r58) == r4) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0323, code lost:
    
        return r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object K(java.lang.Object r59) {
        /*
            Method dump skipped, instruction units count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.K(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0098, code lost:
    
        if (r14.f(r12, r15) == r6) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object L(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.z
            eu0 r0 = (defpackage.eu0) r0
            java.lang.Object r1 = r14.y
            hc3 r1 = (defpackage.hc3) r1
            byte r2 = r14.x
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r2 == 0) goto L25
            if (r2 == r4) goto L20
            if (r2 != r3) goto L1a
            defpackage.d26.N(r15)
            goto L9b
        L1a:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r14)
            return r5
        L20:
            defpackage.d26.N(r15)
            r12 = r14
            goto L7d
        L25:
            defpackage.d26.N(r15)
            boolean r15 = r0.a()
            if (r15 == 0) goto L39
            l26 r15 = new l26
            r2 = 15
            r15.<init>(r0, r5, r2)
            r2 = 3
            defpackage.i53.A(r1, r5, r5, r15, r2)
        L39:
            yz r7 = r0.b
            boolean r15 = r0.a()
            r1 = 1065353216(0x3f800000, float:1.0)
            if (r15 == 0) goto L45
            r15 = r1
            goto L46
        L45:
            r15 = 0
        L46:
            java.lang.Float r8 = new java.lang.Float
            r8.<init>(r15)
            boolean r15 = r0.a()
            r2 = 4
            r9 = 1136525312(0x43be0000, float:380.0)
            if (r15 == 0) goto L5d
            r15 = 1061662228(0x3f47ae14, float:0.78)
            x3g r15 = defpackage.ayc.e0(r15, r9, r5, r2)
            r9 = r15
            goto L6b
        L5d:
            java.lang.Float r15 = new java.lang.Float
            r10 = 981668463(0x3a83126f, float:0.001)
            r15.<init>(r10)
            x3g r10 = new x3g
            r10.<init>(r1, r9, r15)
            r9 = r10
        L6b:
            wtb r11 = new wtb
            r11.<init>(r0, r2)
            r14.y = r5
            r14.x = r4
            r10 = 0
            r13 = 4
            r12 = r14
            java.lang.Object r14 = defpackage.yz.a(r7, r8, r9, r10, r11, r12, r13)
            if (r14 == r6) goto L9a
        L7d:
            boolean r14 = r0.a()
            if (r14 != 0) goto L9b
            r14 = 0
            r0.d(r14)
            yz r14 = r0.e
            rma r15 = new rma
            r0 = 0
            r15.<init>(r0)
            r12.y = r5
            r12.x = r3
            java.lang.Object r14 = r14.f(r12, r15)
            if (r14 != r6) goto L9b
        L9a:
            return r6
        L9b:
            woi r14 = defpackage.woi.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.L(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x01fe, code lost:
    
        if (r2.l(r4, r140) == r7) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [mp4] */
    /* JADX WARN: Type inference failed for: r14v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r14v3, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object M(java.lang.Object r141) {
        /*
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.M(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007c, code lost:
    
        if (r1.i(r9, r0, r8) == r7) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.Object N(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.z
            yec r0 = (defpackage.yec) r0
            q6c r1 = r0.h
            byte r2 = r8.x
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            jc3 r7 = defpackage.jc3.q
            if (r2 == 0) goto L30
            if (r2 == r6) goto L28
            if (r2 == r5) goto L20
            if (r2 != r4) goto L1a
            defpackage.d26.N(r9)
            goto L7f
        L1a:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r3
        L20:
            java.lang.Object r0 = r8.y
            lcc r0 = (defpackage.lcc) r0
            defpackage.d26.N(r9)
            goto L68
        L28:
            java.lang.Object r0 = r8.y
            lcc r0 = (defpackage.lcc) r0
            defpackage.d26.N(r9)
            goto L52
        L30:
            defpackage.d26.N(r9)
            n5g r9 = r0.R
            java.lang.Object r9 = r9.getValue()
            lcc r9 = (defpackage.lcc) r9
            ik4 r0 = r9.L
            rk4 r0 = r0.a
            java.lang.String r0 = r0.name()
            ik4 r2 = r9.L
            i1g r2 = r2.b
            r8.y = r9
            r8.x = r6
            java.lang.Object r0 = r1.y(r0, r2, r8)
            if (r0 == r7) goto L7e
            r0 = r9
        L52:
            ik4 r9 = r0.M
            rk4 r9 = r9.a
            java.lang.String r9 = r9.name()
            ik4 r2 = r0.M
            i1g r2 = r2.b
            r8.y = r0
            r8.x = r5
            java.lang.Object r9 = r1.I(r9, r2, r8)
            if (r9 == r7) goto L7e
        L68:
            ik4 r9 = r0.N
            rk4 r9 = r9.a
            java.lang.String r9 = r9.name()
            ik4 r0 = r0.N
            i1g r0 = r0.b
            r8.y = r3
            r8.x = r4
            java.lang.Object r8 = r1.i(r9, r0, r8)
            if (r8 != r7) goto L7f
        L7e:
            return r7
        L7f:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.N(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0075 A[LOOP:0: B:21:0x006f->B:23:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1 A[LOOP:2: B:35:0x00cf->B:36:0x00d1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:39:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:49:0x011a A[LOOP:4: B:48:0x0118->B:49:0x011a, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x00a7, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00f1, please report this as an issue */
    private final Object z(Object obj) {
        LinkedHashSet linkedHashSet;
        LinkedHashSet linkedHashSet2;
        Iterator it;
        File[] fileArrListFiles;
        int i;
        File[] fileArrListFiles2;
        ArrayList arrayList;
        int i2;
        int size;
        ArrayList arrayList2;
        int i3;
        int size2;
        int i4;
        d98 d98Var = (d98) this.z;
        Context context = d98Var.a;
        byte b = this.x;
        jc3 jc3Var = jc3.q;
        if (b == 0) {
            d26.N(obj);
            vc8 vc8Var = d98Var.b;
            this.x = (byte) 1;
            obj = vc8Var.a(this);
            if (obj != jc3Var) {
            }
            return jc3Var;
        }
        if (b == 1) {
            d26.N(obj);
        } else {
            if (b != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            linkedHashSet = (LinkedHashSet) this.y;
            d26.N(obj);
        }
        linkedHashSet2 = new LinkedHashSet();
        it = ((Iterable) obj).iterator();
        while (it.hasNext()) {
            linkedHashSet2.add(new File((String) it.next()).getName());
        }
        gu3 gu3Var = gu3.a;
        long jA = gu3.A() - 60000;
        File file = new File(context.getFilesDir(), "profile");
        file.mkdirs();
        fileArrListFiles = file.listFiles();
        i = 0;
        if (fileArrListFiles != null) {
            arrayList2 = new ArrayList();
            for (File file2 : fileArrListFiles) {
                if (linkedHashSet.contains(file2.getName()) && file2.lastModified() < jA) {
                    arrayList2.add(file2);
                }
            }
            size2 = arrayList2.size();
            i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList2.get(i4);
                i4++;
                ((File) obj2).delete();
            }
        }
        File file3 = new File(context.getFilesDir(), "profile_cover");
        file3.mkdirs();
        fileArrListFiles2 = file3.listFiles();
        if (fileArrListFiles2 != null) {
            arrayList = new ArrayList();
            for (File file4 : fileArrListFiles2) {
                if (linkedHashSet2.contains(file4.getName()) && file4.lastModified() < jA) {
                    arrayList.add(file4);
                }
            }
            size = arrayList.size();
            while (i < size) {
                Object obj3 = arrayList.get(i);
                i++;
                ((File) obj3).delete();
            }
        }
        return woi.a;
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        Iterator it2 = ((Iterable) obj).iterator();
        while (it2.hasNext()) {
            linkedHashSet3.add(new File((String) it2.next()).getName());
        }
        pub pubVar = d98Var.c;
        this.y = linkedHashSet3;
        this.x = (byte) 2;
        obj = pubVar.a(this);
        if (obj != jc3Var) {
            linkedHashSet = linkedHashSet3;
            linkedHashSet2 = new LinkedHashSet();
            it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                linkedHashSet2.add(new File((String) it.next()).getName());
            }
            gu3 gu3Var2 = gu3.a;
            long jA2 = gu3.A() - 60000;
            File file5 = new File(context.getFilesDir(), "profile");
            file5.mkdirs();
            fileArrListFiles = file5.listFiles();
            i = 0;
            if (fileArrListFiles != null) {
                arrayList2 = new ArrayList();
                while (i3 < r6) {
                    if (linkedHashSet.contains(file2.getName())) {
                    }
                }
                size2 = arrayList2.size();
                i4 = 0;
                while (i4 < size2) {
                    Object obj4 = arrayList2.get(i4);
                    i4++;
                    ((File) obj4).delete();
                }
            }
            File file6 = new File(context.getFilesDir(), "profile_cover");
            file6.mkdirs();
            fileArrListFiles2 = file6.listFiles();
            if (fileArrListFiles2 != null) {
                arrayList = new ArrayList();
                while (i2 < r1) {
                    if (linkedHashSet2.contains(file4.getName())) {
                    }
                }
                size = arrayList.size();
                while (i < size) {
                    Object obj5 = arrayList.get(i);
                    i++;
                    ((File) obj5).delete();
                }
            }
            return woi.a;
        }
        return jc3Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) throws Throwable {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 3:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 10:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
                return jc3Var;
            case 12:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 15:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 16:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 17:
                return ((cr) v((ja3) obj2, (List) obj)).x(woiVar);
            case 18:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 19:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 20:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 21:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 22:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 23:
                return ((cr) v((ja3) obj2, (sg5) obj)).x(woiVar);
            case 24:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 25:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 26:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 27:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 28:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((cr) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        switch (b) {
            case 0:
                return new cr((byte) 0, ja3Var, (dr) this.y, (yf4) obj2);
            case 1:
                return new cr((byte) 1, ja3Var, (mv) this.y, (j27) obj2);
            case 2:
                return new cr((byte) 2, ja3Var, (c4a) this.y, (j27) obj2);
            case 3:
                cr crVar = new cr((AsyncRequestWorker) obj2, ja3Var, (byte) 3);
                crVar.y = obj;
                return crVar;
            case 4:
                return new cr((byte) 4, ja3Var, (b41) this.y, (String) obj2);
            case 5:
                return new cr((byte) 5, ja3Var, (f41) this.y, (Uri) obj2);
            case 6:
                return new cr((byte) 6, ja3Var, (gy0) this.y, (String) obj2);
            case 7:
                return new cr((byte) 7, ja3Var, (cv2) this.y, (br2) obj2);
            case 8:
                return new cr((byte) 8, ja3Var, (su2) this.y, (cv2) obj2);
            case 9:
                return new cr((byte) 9, ja3Var, (u97) this.y, (bi3) obj2);
            case 10:
                return new cr((byte) 10, ja3Var, (x75) this.y, (g75) obj2);
            case 11:
                return new cr((byte) 11, ja3Var, (t95) this.y, (d4b) obj2);
            case 12:
                return new cr((c46) obj2, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new cr((c46) obj2, ja3Var, (byte) 13);
            case 14:
                return new cr((byte) 14, ja3Var, (vu6) this.y, (String) obj2);
            case 15:
                return new cr((d98) obj2, ja3Var, (byte) 15);
            case 16:
                return new cr((byte) 16, ja3Var, (yz) this.y, (e4a) obj2);
            case 17:
                cr crVar2 = new cr((e29) obj2, ja3Var, (byte) 17);
                crVar2.y = obj;
                return crVar2;
            case 18:
                return new cr((byte) 18, ja3Var, (yz) this.y, (yz) obj2);
            case 19:
                cr crVar3 = new cr((pt9) obj2, ja3Var, (byte) 19);
                crVar3.y = obj;
                return crVar3;
            case 20:
                return new cr((byte) 20, ja3Var, (l0a) this.y, (nv9) obj2);
            case 21:
                return new cr((l0a) obj2, ja3Var, (byte) 21);
            case 22:
                return new cr((l0a) obj2, ja3Var, (byte) 22);
            case 23:
                cr crVar4 = new cr((dba) obj2, ja3Var, (byte) 23);
                crVar4.y = obj;
                return crVar4;
            case 24:
                return new cr((fua) obj2, ja3Var, (byte) 24);
            case 25:
                return new cr((byte) 25, ja3Var, (ce6) this.y, (fua) obj2);
            case 26:
                cr crVar5 = new cr((eu0) obj2, ja3Var, (byte) 26);
                crVar5.y = obj;
                return crVar5;
            case 27:
                return new cr((byte) 27, ja3Var, (yec) this.y, (ArrayList) obj2);
            case 28:
                return new cr((yec) obj2, ja3Var, (byte) 28);
            default:
                return new cr((byte) 29, ja3Var, (yec) this.y, (String) obj2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:265:0x0512  */
    /* JADX WARN: Code duplicated, block: B:302:0x060e  */
    /* JADX WARN: Code duplicated, block: B:523:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:524:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v27, types: [ag2] */
    /* JADX WARN: Type inference failed for: r11v20, types: [java.lang.Object, n5g] */
    /* JADX WARN: Type inference failed for: r13v0, types: [ja3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r18v10 */
    /* JADX WARN: Type inference failed for: r18v4, types: [ja3] */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v59, types: [l1f] */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:161:0x02b5 -> B:162:0x02b7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:165:0x02d5 -> B:167:0x02d8). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:234:0x048b -> B:236:0x048e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:213:0x043a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r58) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cr.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ cr(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = obj;
    }
}
