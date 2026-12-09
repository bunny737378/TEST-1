package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sfj extends ojg implements gt5 {
    public final /* synthetic */ int A;
    public byte w;
    public final /* synthetic */ wgj x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sfj(wgj wgjVar, String str, int i, int i2, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = wgjVar;
        this.y = str;
        this.z = i;
        this.A = i2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((sfj) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new sfj(this.x, this.y, this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0040, code lost:
    
        if (r8 == r5) goto L16;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.w
            r1 = 0
            wgj r2 = r7.x
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r0 == 0) goto L1d
            if (r0 == r4) goto L19
            if (r0 != r3) goto L13
            defpackage.d26.N(r8)
            goto L43
        L13:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r1
        L19:
            defpackage.d26.N(r8)
            goto L30
        L1d:
            defpackage.d26.N(r8)
            b4k r8 = r2.e
            r7.w = r4
            int r0 = r7.z
            int r4 = r7.A
            java.lang.String r6 = r7.y
            java.lang.Object r8 = r8.b(r0, r4, r7, r6)
            if (r8 == r5) goto L42
        L30:
            java.lang.Long r8 = (java.lang.Long) r8
            if (r8 == 0) goto L46
            long r0 = r8.longValue()
            r7.w = r3
            java.lang.String r8 = "episodes"
            java.lang.Object r8 = r2.R(r0, r7, r8)
            if (r8 != r5) goto L43
        L42:
            return r5
        L43:
            java.lang.Integer r8 = (java.lang.Integer) r8
            return r8
        L46:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sfj.x(java.lang.Object):java.lang.Object");
    }
}
