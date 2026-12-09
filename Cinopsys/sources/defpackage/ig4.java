package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ig4 extends ybd implements ut5 {
    public byte u;
    public /* synthetic */ Object v;
    public final /* synthetic */ dh4 w;
    public final /* synthetic */ eh4 x;
    public final /* synthetic */ eh4 y;
    public final /* synthetic */ ut5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig4(dh4 dh4Var, eh4 eh4Var, eh4 eh4Var2, ut5 ut5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = dh4Var;
        this.x = eh4Var;
        this.y = eh4Var2;
        this.z = ut5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ig4) v((ja3) obj2, (ujg) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        ig4 ig4Var = new ig4(this.w, this.x, this.y, this.z, ja3Var);
        ig4Var.v = obj;
        return ig4Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[Catch: CancellationException -> 0x009a, TryCatch #0 {CancellationException -> 0x009a, blocks: (B:7:0x0016, B:24:0x0068, B:26:0x0070, B:28:0x007c, B:30:0x0088, B:31:0x008b, B:32:0x008e, B:33:0x0094, B:11:0x0021, B:19:0x0044, B:21:0x0048, B:12:0x0025, B:17:0x0036, B:15:0x002c), top: B:39:0x000e }] */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
    
        if (r11 == r7) goto L23;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.Object r0 = r10.v
            ujg r0 = (defpackage.ujg) r0
            byte r1 = r10.u
            r2 = 0
            eh4 r3 = r10.y
            r4 = 3
            r5 = 2
            r6 = 1
            jc3 r7 = defpackage.jc3.q
            if (r1 == 0) goto L29
            if (r1 == r6) goto L25
            if (r1 == r5) goto L21
            if (r1 != r4) goto L1a
            defpackage.d26.N(r11)     // Catch: java.util.concurrent.CancellationException -> L9a
            goto L68
        L1a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            r10 = 0
            return r10
        L21:
            defpackage.d26.N(r11)     // Catch: java.util.concurrent.CancellationException -> L9a
            goto L44
        L25:
            defpackage.d26.N(r11)     // Catch: java.util.concurrent.CancellationException -> L9a
            goto L36
        L29:
            defpackage.d26.N(r11)
            r10.v = r0     // Catch: java.util.concurrent.CancellationException -> L9a
            r10.u = r6     // Catch: java.util.concurrent.CancellationException -> L9a
            java.lang.Object r11 = defpackage.ayg.a(r0, r10, r5)     // Catch: java.util.concurrent.CancellationException -> L9a
            if (r11 == r7) goto L67
        L36:
            jmb r11 = (defpackage.jmb) r11     // Catch: java.util.concurrent.CancellationException -> L9a
            long r8 = r11.a     // Catch: java.util.concurrent.CancellationException -> L9a
            r10.v = r0     // Catch: java.util.concurrent.CancellationException -> L9a
            r10.u = r5     // Catch: java.util.concurrent.CancellationException -> L9a
            java.lang.Object r11 = defpackage.yy1.J(r0, r8, r10)     // Catch: java.util.concurrent.CancellationException -> L9a
            if (r11 == r7) goto L67
        L44:
            jmb r11 = (defpackage.jmb) r11     // Catch: java.util.concurrent.CancellationException -> L9a
            if (r11 == 0) goto L97
            dh4 r1 = r10.w     // Catch: java.util.concurrent.CancellationException -> L9a
            long r5 = r11.c     // Catch: java.util.concurrent.CancellationException -> L9a
            rma r8 = new rma     // Catch: java.util.concurrent.CancellationException -> L9a
            r8.<init>(r5)     // Catch: java.util.concurrent.CancellationException -> L9a
            r1.j(r8)     // Catch: java.util.concurrent.CancellationException -> L9a
            long r5 = r11.a     // Catch: java.util.concurrent.CancellationException -> L9a
            ut5 r11 = r10.z     // Catch: java.util.concurrent.CancellationException -> L9a
            hg4 r1 = new hg4     // Catch: java.util.concurrent.CancellationException -> L9a
            r1.<init>(r11, r2)     // Catch: java.util.concurrent.CancellationException -> L9a
            r10.v = r0     // Catch: java.util.concurrent.CancellationException -> L9a
            r10.u = r4     // Catch: java.util.concurrent.CancellationException -> L9a
            java.lang.Object r11 = defpackage.yy1.V(r0, r5, r1, r10)     // Catch: java.util.concurrent.CancellationException -> L9a
            if (r11 != r7) goto L68
        L67:
            return r7
        L68:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.util.concurrent.CancellationException -> L9a
            boolean r11 = r11.booleanValue()     // Catch: java.util.concurrent.CancellationException -> L9a
            if (r11 == 0) goto L94
            vjg r11 = r0.w     // Catch: java.util.concurrent.CancellationException -> L9a
            bmb r11 = r11.L     // Catch: java.util.concurrent.CancellationException -> L9a
            java.util.List r11 = r11.a     // Catch: java.util.concurrent.CancellationException -> L9a
            int r0 = r11.size()     // Catch: java.util.concurrent.CancellationException -> L9a
        L7a:
            if (r2 >= r0) goto L8e
            java.lang.Object r1 = r11.get(r2)     // Catch: java.util.concurrent.CancellationException -> L9a
            jmb r1 = (defpackage.jmb) r1     // Catch: java.util.concurrent.CancellationException -> L9a
            boolean r4 = defpackage.q7b.D(r1)     // Catch: java.util.concurrent.CancellationException -> L9a
            if (r4 == 0) goto L8b
            r1.a()     // Catch: java.util.concurrent.CancellationException -> L9a
        L8b:
            int r2 = r2 + 1
            goto L7a
        L8e:
            eh4 r10 = r10.x     // Catch: java.util.concurrent.CancellationException -> L9a
            r10.b()     // Catch: java.util.concurrent.CancellationException -> L9a
            goto L97
        L94:
            r3.b()     // Catch: java.util.concurrent.CancellationException -> L9a
        L97:
            woi r10 = defpackage.woi.a
            return r10
        L9a:
            r10 = move-exception
            r3.b()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig4.x(java.lang.Object):java.lang.Object");
    }
}
