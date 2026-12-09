package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fa2 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ s57 B;
    public final /* synthetic */ e4a C;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ yz y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fa2(yz yzVar, float f, boolean z, s57 s57Var, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = yzVar;
        this.z = f;
        this.A = z;
        this.B = s57Var;
        this.C = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((fa2) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new fa2(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 0);
            default:
                return new fa2(this.y, this.z, this.A, this.B, this.C, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (r6.f(r12, r13) == r5) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        if (defpackage.mn4.a(r6, r7, r13, r11, r12) == r5) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r6.f(r12, r13) == r5) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a0, code lost:
    
        if (defpackage.mn4.a(r6, r7, r13, r11, r12) == r5) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:?, code lost:
    
        return r5;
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
            woi r1 = defpackage.woi.a
            boolean r2 = r12.A
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            jc3 r5 = defpackage.jc3.q
            yz r6 = r12.y
            float r7 = r12.z
            r8 = 1
            r9 = 2
            e4a r10 = r12.C
            s57 r11 = r12.B
            switch(r0) {
                case 0: goto L60;
                default: goto L18;
            }
        L18:
            byte r0 = r12.x
            if (r0 == 0) goto L29
            if (r0 == r8) goto L25
            if (r0 == r9) goto L25
            defpackage.ds.r(r4)
            r1 = r3
            goto L5f
        L25:
            defpackage.d26.N(r13)
            goto L5c
        L29:
            defpackage.d26.N(r13)
            f4b r13 = r6.f
            java.lang.Object r13 = r13.getValue()
            cf4 r13 = (defpackage.cf4) r13
            float r13 = r13.q
            boolean r13 = defpackage.cf4.c(r13, r7)
            if (r13 != 0) goto L5f
            if (r2 != 0) goto L4c
            cf4 r13 = new cf4
            r13.<init>(r7)
            r12.x = r8
            java.lang.Object r12 = r6.f(r12, r13)
            if (r12 != r5) goto L5c
            goto L5a
        L4c:
            java.lang.Object r13 = r10.getValue()
            s57 r13 = (defpackage.s57) r13
            r12.x = r9
            java.lang.Object r12 = defpackage.mn4.a(r6, r7, r13, r11, r12)
            if (r12 != r5) goto L5c
        L5a:
            r1 = r5
            goto L5f
        L5c:
            r10.setValue(r11)
        L5f:
            return r1
        L60:
            byte r0 = r12.x
            if (r0 == 0) goto L71
            if (r0 == r8) goto L6d
            if (r0 == r9) goto L6d
            defpackage.ds.r(r4)
            r1 = r3
            goto La7
        L6d:
            defpackage.d26.N(r13)
            goto La4
        L71:
            defpackage.d26.N(r13)
            f4b r13 = r6.f
            java.lang.Object r13 = r13.getValue()
            cf4 r13 = (defpackage.cf4) r13
            float r13 = r13.q
            boolean r13 = defpackage.cf4.c(r13, r7)
            if (r13 != 0) goto La7
            if (r2 != 0) goto L94
            cf4 r13 = new cf4
            r13.<init>(r7)
            r12.x = r8
            java.lang.Object r12 = r6.f(r12, r13)
            if (r12 != r5) goto La4
            goto La2
        L94:
            java.lang.Object r13 = r10.getValue()
            s57 r13 = (defpackage.s57) r13
            r12.x = r9
            java.lang.Object r12 = defpackage.mn4.a(r6, r7, r13, r11, r12)
            if (r12 != r5) goto La4
        La2:
            r1 = r5
            goto La7
        La4:
            r10.setValue(r11)
        La7:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fa2.x(java.lang.Object):java.lang.Object");
    }
}
