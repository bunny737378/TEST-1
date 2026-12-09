package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class u0i extends ojg implements gt5 {
    public final /* synthetic */ n0a A;
    public final /* synthetic */ f1i B;
    public final /* synthetic */ String C;
    public final /* synthetic */ long D;
    public final /* synthetic */ long E;
    public final /* synthetic */ long F;
    public final /* synthetic */ AtomicInteger G;
    public Throwable w;
    public byte x;
    public final /* synthetic */ wci y;
    public final /* synthetic */ ol9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0i(wci wciVar, ol9 ol9Var, n0a n0aVar, f1i f1iVar, String str, long j, long j2, long j3, AtomicInteger atomicInteger, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = wciVar;
        this.z = ol9Var;
        this.A = n0aVar;
        this.B = f1iVar;
        this.C = str;
        this.D = j;
        this.E = j2;
        this.F = j3;
        this.G = atomicInteger;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((u0i) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new u0i(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x008b  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a0, code lost:
    
        if (r12.a(r17) != r13) goto L36;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r18) throws java.lang.Throwable {
        /*
            r17 = this;
            r9 = r17
            byte r0 = r9.x
            r1 = 0
            r10 = 3
            r11 = 2
            r2 = 1
            ol9 r12 = r9.z
            jc3 r13 = defpackage.jc3.q
            if (r0 == 0) goto L2c
            if (r0 == r2) goto L26
            if (r0 == r11) goto L21
            if (r0 == r10) goto L1a
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r1
        L1a:
            java.lang.Throwable r0 = r9.w
            defpackage.d26.N(r18)
            goto Lb2
        L21:
            defpackage.d26.N(r18)
            goto La2
        L26:
            defpackage.d26.N(r18)     // Catch: java.lang.Throwable -> La5
            r0 = r11
            goto L9a
        L2c:
            defpackage.d26.N(r18)
            n0a r0 = r9.A
            wci r3 = r9.y
            if (r3 == 0) goto L4e
            int r4 = r12.b()
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r4)
            int r4 = r12.c
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r4)
            if (r0 == 0) goto L4a
            java.lang.String r4 = r0.f
            goto L4b
        L4a:
            r4 = r1
        L4b:
            r3.g(r5, r6, r4)
        L4e:
            f1i r3 = r9.B     // Catch: java.lang.Throwable -> La5
            r4 = r1
            java.lang.String r1 = r9.C     // Catch: java.lang.Throwable -> La5
            long r5 = r9.D     // Catch: java.lang.Throwable -> La5
            r8 = r4
            r6 = r5
            long r4 = r9.E     // Catch: java.lang.Throwable -> La5
            if (r0 == 0) goto L5e
            java.lang.String r0 = r0.q     // Catch: java.lang.Throwable -> La5
            goto L5f
        L5e:
            r0 = r8
        L5f:
            long r14 = r9.F     // Catch: java.lang.Throwable -> La5
            java.util.Set r8 = defpackage.f1i.r     // Catch: java.lang.Throwable -> La5
            r3.getClass()     // Catch: java.lang.Throwable -> La5
            if (r0 == 0) goto L8b
            boolean r8 = defpackage.xcg.X0(r0)     // Catch: java.lang.Throwable -> La5
            if (r8 != 0) goto L8b
            gu3 r8 = defpackage.gu3.a     // Catch: java.lang.Throwable -> La5
            ea8 r8 = defpackage.gu3.O()     // Catch: java.lang.Throwable -> La5
            vt3 r16 = defpackage.eu3.Companion     // Catch: java.lang.Throwable -> La5
            r16.getClass()     // Catch: java.lang.Throwable -> La5
            zt3 r10 = defpackage.eu3.a     // Catch: java.lang.Throwable -> La5
            r11 = 90
            ea8 r8 = defpackage.tl8.z(r8, r11, r10)     // Catch: java.lang.Throwable -> La5
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> La5
            int r0 = r0.compareTo(r8)     // Catch: java.lang.Throwable -> La5
            if (r0 <= 0) goto L8c
        L8b:
            r14 = r4
        L8c:
            java.util.concurrent.atomic.AtomicInteger r8 = r9.G     // Catch: java.lang.Throwable -> La5
            r9.x = r2     // Catch: java.lang.Throwable -> La5
            r0 = r3
            r2 = r6
            r6 = r14
            java.lang.Object r0 = r0.d(r1, r2, r4, r6, r8, r9)     // Catch: java.lang.Throwable -> La5
            if (r0 == r13) goto Lb1
            r0 = 2
        L9a:
            r9.x = r0
            java.lang.Object r0 = r12.a(r9)
            if (r0 == r13) goto Lb1
        La2:
            woi r0 = defpackage.woi.a
            return r0
        La5:
            r0 = move-exception
            r9.w = r0
            r1 = 3
            r9.x = r1
            java.lang.Object r1 = r12.a(r9)
            if (r1 != r13) goto Lb2
        Lb1:
            return r13
        Lb2:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u0i.x(java.lang.Object):java.lang.Object");
    }
}
