package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gdd extends ojg implements gt5 {
    public byte w;
    public final /* synthetic */ hdd x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gdd(hdd hddVar, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = hddVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((gdd) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new gdd(this.x, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0032, code lost:
    
        if (r6.e(r5) == r4) goto L14;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r6) {
        /*
            r5 = this;
            byte r0 = r5.w
            hdd r1 = r5.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r0 == 0) goto L1d
            if (r0 == r3) goto L19
            if (r0 != r2) goto L12
            defpackage.d26.N(r6)
            goto L35
        L12:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L19:
            defpackage.d26.N(r6)
            goto L2a
        L1d:
            defpackage.d26.N(r6)
            odd r6 = r1.a
            r5.w = r3
            java.lang.Object r6 = r6.e(r5)
            if (r6 == r4) goto L34
        L2a:
            bjg r6 = r1.b
            r5.w = r2
            java.lang.Object r5 = r6.e(r5)
            if (r5 != r4) goto L35
        L34:
            return r4
        L35:
            woi r5 = defpackage.woi.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gdd.x(java.lang.Object):java.lang.Object");
    }
}
