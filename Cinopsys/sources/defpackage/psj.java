package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class psj extends ojg implements gt5 {
    public final /* synthetic */ cnh A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ long C;
    public final /* synthetic */ Double D;
    public final /* synthetic */ String E;
    public byte w;
    public final /* synthetic */ z0k x;
    public final /* synthetic */ etj y;
    public final /* synthetic */ cze z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public psj(z0k z0kVar, etj etjVar, cze czeVar, cnh cnhVar, Integer num, long j, Double d, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = z0kVar;
        this.y = etjVar;
        this.z = czeVar;
        this.A = cnhVar;
        this.B = num;
        this.C = j;
        this.D = d;
        this.E = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((psj) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new psj(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0041  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062  */
    /* JADX WARN: Code duplicated, block: B:31:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002f, code lost:
    
        if (r0 != r14) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a6, code lost:
    
        if (r15.y.v(r4, r7, r6, r8, r9, r5, r3, r15.C, r15.D, r15.E, r12, r15) == r14) goto L49;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r16) {
        /*
            r15 = this;
            byte r0 = r15.w
            r1 = 2
            r2 = 1
            r3 = 0
            jc3 r14 = defpackage.jc3.q
            if (r0 == 0) goto L1e
            if (r0 == r2) goto L18
            if (r0 != r1) goto L12
            defpackage.d26.N(r16)
            goto La9
        L12:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r3
        L18:
            defpackage.d26.N(r16)
            r0 = r16
            goto L31
        L1e:
            defpackage.d26.N(r16)
            z0k r0 = r15.x
            if (r0 == 0) goto L38
            etj r4 = r15.y
            h1k r4 = r4.c
            r15.w = r2
            java.lang.Object r0 = r4.g(r0, r15)
            if (r0 == r14) goto La8
        L31:
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            goto L39
        L38:
            r0 = 0
        L39:
            cze r2 = r15.z
            java.lang.String r4 = r2.b
            cnh r5 = r15.A
            if (r5 == 0) goto L51
            int r6 = r5.a
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r6)
            int r6 = r7.intValue()
            if (r6 > 0) goto L4f
            r7 = r3
        L4f:
            if (r7 != 0) goto L53
        L51:
            java.lang.Integer r7 = r15.B
        L53:
            if (r5 == 0) goto L5f
            java.lang.String r6 = r5.b
            if (r6 == 0) goto L5f
            boolean r8 = defpackage.xcg.X0(r6)
            if (r8 == 0) goto L60
        L5f:
            r6 = r3
        L60:
            if (r5 == 0) goto L67
            java.lang.Integer r8 = r5.j()
            goto L68
        L67:
            r8 = r3
        L68:
            if (r5 == 0) goto L74
            java.lang.String r9 = r5.o
            if (r9 == 0) goto L74
            boolean r10 = defpackage.xcg.X0(r9)
            if (r10 == 0) goto L75
        L74:
            r9 = r3
        L75:
            if (r5 == 0) goto L81
            java.lang.String r5 = r5.g
            if (r5 == 0) goto L81
            boolean r10 = defpackage.xcg.X0(r5)
            if (r10 == 0) goto L82
        L81:
            r5 = r3
        L82:
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r0)
            int r0 = r10.intValue()
            if (r0 <= 0) goto L8e
            r3 = r10
        L8e:
            java.lang.Integer r12 = r2.A
            r15.w = r1
            etj r0 = r15.y
            r1 = r4
            r2 = r7
            r4 = r8
            r7 = r3
            r3 = r6
            r6 = r5
            r5 = r9
            long r8 = r15.C
            java.lang.Double r10 = r15.D
            java.lang.String r11 = r15.E
            r13 = r15
            java.lang.Object r0 = r0.v(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13)
            if (r0 != r14) goto La9
        La8:
            return r14
        La9:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.psj.x(java.lang.Object):java.lang.Object");
    }
}
