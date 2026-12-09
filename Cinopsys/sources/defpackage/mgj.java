package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mgj extends ojg implements gt5 {
    public byte w;
    public final /* synthetic */ wgj x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mgj(wgj wgjVar, String str, int i, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = wgjVar;
        this.y = str;
        this.z = i;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((mgj) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new mgj(this.x, this.y, this.z, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003e, code lost:
    
        if (r7 == r5) goto L16;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r7) {
        /*
            r6 = this;
            byte r0 = r6.w
            r1 = 0
            wgj r2 = r6.x
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r0 == 0) goto L1d
            if (r0 == r4) goto L19
            if (r0 != r3) goto L13
            defpackage.d26.N(r7)
            goto L41
        L13:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r1
        L19:
            defpackage.d26.N(r7)
            goto L2e
        L1d:
            defpackage.d26.N(r7)
            b4k r7 = r2.e
            r6.w = r4
            int r0 = r6.z
            java.lang.String r4 = r6.y
            java.lang.Object r7 = r7.j(r0, r6, r4)
            if (r7 == r5) goto L40
        L2e:
            java.lang.Long r7 = (java.lang.Long) r7
            if (r7 == 0) goto L44
            long r0 = r7.longValue()
            r6.w = r3
            java.lang.String r7 = "seasons"
            java.lang.Object r7 = r2.R(r0, r6, r7)
            if (r7 != r5) goto L41
        L40:
            return r5
        L41:
            java.lang.Integer r7 = (java.lang.Integer) r7
            return r7
        L44:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mgj.x(java.lang.Object):java.lang.Object");
    }
}
