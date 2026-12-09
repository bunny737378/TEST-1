package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ihh extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ long B;
    public byte w;
    public final /* synthetic */ cnh x;
    public final /* synthetic */ String y;
    public final /* synthetic */ jhh z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ihh(cnh cnhVar, String str, jhh jhhVar, int i, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = cnhVar;
        this.y = str;
        this.z = jhhVar;
        this.A = i;
        this.B = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((ihh) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new ihh(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0084  */
    /* JADX WARN: Code duplicated, block: B:29:0x0099  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00af, code lost:
    
        if (r12.z.l(r12.A, r12, "show", r0) == r11) goto L31;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.w
            r7 = 5
            r8 = 4
            r6 = 3
            r9 = 2
            r1 = 1
            cnh r10 = r12.x
            r2 = 0
            jc3 r11 = defpackage.jc3.q
            if (r0 == 0) goto L34
            if (r0 == r1) goto L30
            if (r0 == r9) goto L2c
            if (r0 == r6) goto L28
            if (r0 == r8) goto L23
            if (r0 != r7) goto L1d
            defpackage.d26.N(r13)
            goto Lb2
        L1d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r2
        L23:
            defpackage.d26.N(r13)
            goto L99
        L28:
            defpackage.d26.N(r13)
            goto L84
        L2c:
            defpackage.d26.N(r13)
            goto L6f
        L30:
            defpackage.d26.N(r13)
            goto L5c
        L34:
            defpackage.d26.N(r13)
            boh r0 = r10.w
            if (r0 == 0) goto L48
            java.util.Map r0 = r0.b
            if (r0 == 0) goto L48
            java.lang.String r2 = r12.y
            java.lang.Object r0 = r0.get(r2)
            r2 = r0
            qfh r2 = (defpackage.qfh) r2
        L48:
            r3 = r2
            r12.w = r1
            java.util.Set r0 = defpackage.jhh.r
            jhh r0 = r12.z
            int r1 = r12.A
            java.lang.String r2 = "show"
            java.lang.String r4 = r12.y
            r5 = r12
            java.lang.Object r0 = r0.r(r1, r2, r3, r4, r5)
            if (r0 == r11) goto Lb1
        L5c:
            r12.w = r9
            java.util.Set r0 = defpackage.jhh.r
            jhh r0 = r12.z
            int r1 = r12.A
            cnh r2 = r12.x
            long r3 = r12.B
            r5 = r12
            java.lang.Object r0 = r0.s(r1, r2, r3, r5)
            if (r0 == r11) goto Lb1
        L6f:
            java.util.List r3 = r10.y
            r12.w = r6
            java.util.Set r0 = defpackage.jhh.r
            jhh r0 = r12.z
            int r1 = r12.A
            java.lang.String r2 = "show"
            long r4 = r12.B
            r6 = r12
            java.lang.Object r0 = r0.q(r1, r2, r3, r4, r6)
            if (r0 == r11) goto Lb1
        L84:
            java.util.List r3 = r10.k
            r12.w = r8
            java.util.Set r0 = defpackage.jhh.r
            jhh r0 = r12.z
            int r1 = r12.A
            java.lang.String r2 = "show"
            long r4 = r12.B
            r6 = r12
            java.lang.Object r0 = r0.o(r1, r2, r3, r4, r6)
            if (r0 == r11) goto Lb1
        L99:
            java.util.List r0 = r10.A
            java.util.List r1 = r10.B
            java.util.List r0 = defpackage.a7e.f1(r0, r1)
            r12.w = r7
            java.util.Set r1 = defpackage.jhh.r
            jhh r1 = r12.z
            int r2 = r12.A
            java.lang.String r3 = "show"
            java.lang.Object r0 = r1.l(r2, r12, r3, r0)
            if (r0 != r11) goto Lb2
        Lb1:
            return r11
        Lb2:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ihh.x(java.lang.Object):java.lang.Object");
    }
}
