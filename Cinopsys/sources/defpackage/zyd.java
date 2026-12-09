package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zyd extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ nx4 B;
    public final /* synthetic */ tyd C;
    public byte w;
    public final /* synthetic */ wzd x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zyd(wzd wzdVar, int i, int i2, String str, nx4 nx4Var, tyd tydVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = wzdVar;
        this.y = i;
        this.z = i2;
        this.A = str;
        this.B = nx4Var;
        this.C = tydVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((zyd) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new zyd(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a3, code lost:
    
        if (r8.b(r2) == r0) goto L26;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r27) {
        /*
            r26 = this;
            r0 = r26
            wzd r1 = r0.x
            fy6 r2 = r1.s
            byte r3 = r0.w
            r4 = 2
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r3 == 0) goto L2e
            if (r3 == r5) goto L22
            if (r3 != r4) goto L1c
            defpackage.d26.N(r27)
            r25 = r1
            r8 = r2
            r2 = r0
            goto La6
        L1c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r6
        L22:
            defpackage.d26.N(r27)
            r25 = r1
            r23 = r2
            r9 = r4
            r2 = r0
            r0 = r7
            goto L9b
        L2e:
            defpackage.d26.N(r27)
            w6j r3 = r1.k
            r8 = r2
            java.lang.String r2 = r1.v
            nx4 r9 = r0.B
            if (r9 == 0) goto L3d
            java.lang.String r10 = r9.f
            goto L3e
        L3d:
            r10 = r6
        L3e:
            if (r9 == 0) goto L49
            ea8 r11 = r9.c
            if (r11 == 0) goto L49
            java.lang.String r11 = r11.toString()
            goto L4a
        L49:
            r11 = r6
        L4a:
            if (r9 == 0) goto L4e
            java.lang.String r6 = r9.b
        L4e:
            tyd r9 = r0.C
            r12 = r11
            java.lang.String r11 = r9.j
            r13 = r12
            java.lang.Integer r12 = r9.l
            r14 = r13
            java.lang.Integer r13 = r1.w
            java.lang.Double r15 = r9.m
            boolean r9 = r9.q
            java.lang.Boolean r17 = java.lang.Boolean.valueOf(r9)
            r0.w = r5
            r5 = r1
            r1 = r3
            int r3 = r0.y
            int r4 = r0.z
            r16 = r5
            java.lang.String r5 = r0.A
            r18 = r7
            r7 = 0
            r19 = r8
            r8 = 0
            r9 = r14
            r14 = 0
            r21 = r16
            r16 = r15
            r15 = 0
            r22 = r18
            r18 = 0
            r23 = r19
            r19 = 0
            r24 = r21
            r21 = 2044000(0x1f3060, float:2.864254E-39)
            r20 = r10
            r10 = r6
            r6 = r20
            r20 = r0
            r0 = r22
            r25 = r24
            java.lang.Object r1 = defpackage.w6j.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21)
            r2 = r20
            if (r1 == r0) goto La5
            r9 = 2
        L9b:
            r2.w = r9
            r8 = r23
            java.lang.Object r1 = r8.b(r2)
            if (r1 != r0) goto La6
        La5:
            return r0
        La6:
            ced r0 = defpackage.ced.q
            r8.a(r0)
            int r0 = r2.y
            int r1 = r2.z
            r5 = r25
            r5.k(r0, r1)
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zyd.x(java.lang.Object):java.lang.Object");
    }
}
