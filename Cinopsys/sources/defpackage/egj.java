package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class egj extends ojg implements gt5 {
    public long w;
    public byte x;
    public final /* synthetic */ String y;
    public final /* synthetic */ wgj z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egj(String str, wgj wgjVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = str;
        this.z = wgjVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((egj) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new egj(this.y, this.z, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
    
        if (r15 == r5) goto L28;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            r14 = this;
            byte r0 = r14.x
            wgj r1 = r14.z
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r0 == 0) goto L20
            if (r0 == r3) goto L19
            if (r0 != r2) goto L13
            defpackage.d26.N(r15)
            goto L7d
        L13:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r14)
            return r4
        L19:
            long r6 = r14.w
            defpackage.d26.N(r15)
            r13 = r14
            goto L4f
        L20:
            defpackage.d26.N(r15)
            java.lang.String r15 = r14.y
            java.lang.Long r15 = defpackage.edg.J0(r15)
            if (r15 == 0) goto L80
            long r6 = r15.longValue()
            rcj r15 = r1.b
            r14.w = r6
            r14.x = r3
            bm2 r8 = r15.a
            qo6 r9 = defpackage.qo6.b
            java.lang.String r15 = "people/"
            java.lang.String r10 = defpackage.tb2.m(r15, r6)
            d60 r11 = defpackage.d60.t
            xdi r12 = new xdi
            r15 = 27
            r12.<init>(r8, r15)
            r13 = r14
            java.lang.Object r15 = r8.e(r9, r10, r11, r12, r13)
            if (r15 == r5) goto L7c
        L4f:
            pbd r15 = (defpackage.pbd) r15
            boolean r14 = r15.a()
            if (r14 == 0) goto L80
            java.lang.Object r14 = r15.d
            buj r14 = (defpackage.buj) r14
            if (r14 == 0) goto L80
            java.lang.Long r15 = r14.a
            if (r15 == 0) goto L69
            long r8 = r15.longValue()
            int r15 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r15 == 0) goto L6a
        L69:
            r14 = r4
        L6a:
            if (r14 == 0) goto L80
            teb r14 = defpackage.bgd.L(r14)
            if (r14 == 0) goto L80
            r13.w = r6
            r13.x = r2
            java.lang.Object r15 = r1.V(r14, r13)
            if (r15 != r5) goto L7d
        L7c:
            return r5
        L7d:
            teb r15 = (defpackage.teb) r15
            return r15
        L80:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.egj.x(java.lang.Object):java.lang.Object");
    }
}
