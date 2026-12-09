package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tzd extends ojg implements ut5 {
    public byte w;
    public final /* synthetic */ wzd x;
    public final /* synthetic */ int y;
    public final /* synthetic */ double z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tzd(wzd wzdVar, int i, double d, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = wzdVar;
        this.y = i;
        this.z = d;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((tzd) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new tzd(this.x, this.y, this.z, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x008a, code lost:
    
        if (r0.b(r20) == r13) goto L26;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r21) {
        /*
            r20 = this;
            r9 = r20
            byte r0 = r9.w
            r1 = 0
            r11 = 2
            r2 = 1
            wzd r12 = r9.x
            jc3 r13 = defpackage.jc3.q
            if (r0 == 0) goto L20
            if (r0 == r2) goto L1c
            if (r0 != r11) goto L16
            defpackage.d26.N(r21)
            goto L8d
        L16:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r1
        L1c:
            defpackage.d26.N(r21)
            goto L82
        L20:
            defpackage.d26.N(r21)
            lxc r0 = r12.j
            r3 = r1
            java.lang.String r1 = r12.v
            int r4 = r12.m()
            n5g r5 = r12.z
            java.lang.Object r5 = r5.getValue()
            tyd r5 = (defpackage.tyd) r5
            sud r5 = r5.g
            if (r5 == 0) goto L58
            java.lang.String r5 = r5.h
            if (r5 == 0) goto L58
            r6 = 10
            java.lang.Integer r5 = defpackage.edg.G0(r6, r5)
            if (r5 == 0) goto L58
            int r15 = r5.intValue()
            yyh r14 = new yyh
            java.lang.Integer r5 = r12.w
            r16 = 118(0x76, float:1.65E-43)
            r18 = 0
            r19 = 0
            r17 = r5
            r14.<init>(r15, r16, r17, r18, r19)
            goto L59
        L58:
            r14 = r3
        L59:
            java.lang.Integer r5 = r12.w
            java.lang.Double r6 = new java.lang.Double
            double r7 = r9.z
            r6.<init>(r7)
            double r7 = r6.doubleValue()
            r15 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = r7 % r15
            r15 = 0
            int r7 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r7 != 0) goto L71
            r8 = r3
            goto L72
        L71:
            r8 = r6
        L72:
            r9.w = r2
            int r3 = r9.y
            r6 = 0
            r7 = 0
            r10 = 352(0x160, float:4.93E-43)
            r2 = r4
            r4 = r14
            java.lang.Object r0 = defpackage.lxc.f(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 == r13) goto L8c
        L82:
            fy6 r0 = r12.s
            r9.w = r11
            java.lang.Object r0 = r0.b(r9)
            if (r0 != r13) goto L8d
        L8c:
            return r13
        L8d:
            fy6 r0 = r12.s
            ced r1 = defpackage.ced.u
            r0.a(r1)
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tzd.x(java.lang.Object):java.lang.Object");
    }
}
