package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jsj extends ojg implements gt5 {
    public Integer A;
    public String B;
    public String C;
    public byte D;
    public final /* synthetic */ etj E;
    public final /* synthetic */ cte F;
    public final /* synthetic */ String G;
    public final /* synthetic */ long H;
    public final /* synthetic */ cze I;
    public etj w;
    public String x;
    public Integer y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jsj(etj etjVar, cte cteVar, String str, long j, cze czeVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.E = etjVar;
        this.F = cteVar;
        this.G = str;
        this.H = j;
        this.I = czeVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((jsj) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new jsj(this.E, this.F, this.G, this.H, this.I, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b5, code lost:
    
        if (r9.v(r1, r8, r11, r7, r2, r6, r4, r16.H, r10, r0, r12, r16) == r14) goto L34;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            r16 = this;
            r13 = r16
            cte r0 = r13.F
            java.lang.String r1 = r0.a
            byte r2 = r13.D
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r14 = defpackage.jc3.q
            if (r2 == 0) goto L37
            if (r2 == r4) goto L1e
            if (r2 != r3) goto L18
            defpackage.d26.N(r17)
            goto Lb8
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r5
        L1e:
            java.lang.String r1 = r13.C
            java.lang.String r2 = r13.B
            java.lang.Integer r4 = r13.A
            java.lang.String r6 = r13.z
            java.lang.Integer r7 = r13.y
            java.lang.String r8 = r13.x
            etj r9 = r13.w
            defpackage.d26.N(r17)
            r11 = r6
            r6 = r1
            r1 = r8
            r8 = r7
            r7 = r4
            r4 = r17
            goto L76
        L37:
            defpackage.d26.N(r17)
            java.lang.Integer r7 = defpackage.h7e.W(r0)
            java.lang.Integer r2 = r0.c
            java.lang.String r6 = r0.l
            if (r6 == 0) goto L4a
            boolean r8 = defpackage.xcg.X0(r6)
            if (r8 == 0) goto L4b
        L4a:
            r6 = r5
        L4b:
            ea8 r8 = r0.k
            if (r8 == 0) goto L54
            java.lang.String r8 = r8.toString()
            goto L55
        L54:
            r8 = r5
        L55:
            etj r9 = r13.E
            rud r10 = r9.j
            r13.w = r9
            r13.x = r1
            r13.y = r7
            java.lang.String r11 = r13.G
            r13.z = r11
            r13.A = r2
            r13.B = r6
            r13.C = r8
            r13.D = r4
            java.lang.Object r4 = r10.j(r1, r13)
            if (r4 == r14) goto Lb7
            r15 = r7
            r7 = r2
            r2 = r6
            r6 = r8
            r8 = r15
        L76:
            r10 = r4
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r10 > 0) goto L80
            r4 = r5
        L80:
            java.lang.Integer r4 = (java.lang.Integer) r4
            java.lang.Double r10 = r0.h
            ore r0 = r0.D
            if (r0 == 0) goto L92
            java.lang.String r0 = r0.c
            if (r0 == 0) goto L92
            boolean r12 = defpackage.xcg.X0(r0)
            if (r12 == 0) goto L93
        L92:
            r0 = r5
        L93:
            cze r12 = r13.I
            java.lang.Integer r12 = r12.A
            r13.w = r5
            r13.x = r5
            r13.y = r5
            r13.z = r5
            r13.A = r5
            r13.B = r5
            r13.C = r5
            r13.D = r3
            r5 = r2
            r2 = r8
            r3 = r11
            r11 = r0
            r0 = r9
            long r8 = r13.H
            r15 = r7
            r7 = r4
            r4 = r15
            java.lang.Object r0 = r0.v(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13)
            if (r0 != r14) goto Lb8
        Lb7:
            return r14
        Lb8:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jsj.x(java.lang.Object):java.lang.Object");
    }
}
