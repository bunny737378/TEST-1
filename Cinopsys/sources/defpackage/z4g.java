package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z4g extends ojg implements vt5 {
    public byte w;
    public /* synthetic */ sg5 x;
    public /* synthetic */ int y;
    public final /* synthetic */ a5g z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z4g(a5g a5gVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.z = a5gVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        z4g z4gVar = new z4g(this.z, (ja3) obj3);
        z4gVar.x = (sg5) obj;
        z4gVar.y = iIntValue;
        return z4gVar.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r0.m(defpackage.mqe.q, r12) == r9) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0080, code lost:
    
        if (r0.m(defpackage.mqe.u, r12) == r9) goto L28;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            r12 = this;
            sg5 r0 = r12.x
            int r1 = r12.y
            byte r2 = r12.w
            r3 = 0
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            jc3 r9 = defpackage.jc3.q
            if (r2 == 0) goto L30
            if (r2 == r8) goto L2c
            if (r2 == r7) goto L28
            if (r2 == r6) goto L24
            if (r2 == r5) goto L20
            if (r2 == r4) goto L2c
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r12)
            return r3
        L20:
            defpackage.d26.N(r13)
            goto L74
        L24:
            defpackage.d26.N(r13)
            goto L63
        L28:
            defpackage.d26.N(r13)
            goto L55
        L2c:
            defpackage.d26.N(r13)
            goto L83
        L30:
            defpackage.d26.N(r13)
            if (r1 <= 0) goto L44
            r12.x = r3
            r12.y = r1
            r12.w = r8
            mqe r13 = defpackage.mqe.q
            java.lang.Object r12 = r0.m(r13, r12)
            if (r12 != r9) goto L83
            goto L82
        L44:
            a5g r13 = r12.z
            short r13 = r13.q
            long r10 = (long) r13
            r12.x = r0
            r12.y = r1
            r12.w = r7
            java.lang.Object r13 = defpackage.bf3.p(r10, r12)
            if (r13 == r9) goto L82
        L55:
            r12.x = r0
            r12.y = r1
            r12.w = r6
            mqe r13 = defpackage.mqe.t
            java.lang.Object r13 = r0.m(r13, r12)
            if (r13 == r9) goto L82
        L63:
            r12.x = r0
            r12.y = r1
            r12.w = r5
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.Object r13 = defpackage.bf3.p(r5, r12)
            if (r13 == r9) goto L82
        L74:
            r12.x = r3
            r12.y = r1
            r12.w = r4
            mqe r13 = defpackage.mqe.u
            java.lang.Object r12 = r0.m(r13, r12)
            if (r12 != r9) goto L83
        L82:
            return r9
        L83:
            woi r12 = defpackage.woi.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z4g.x(java.lang.Object):java.lang.Object");
    }
}
