package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ple extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public byte w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ cme y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ple(boolean z, cme cmeVar, int i, String str, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = z;
        this.y = cmeVar;
        this.z = i;
        this.A = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((ple) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new ple(this.x, this.y, this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002c, code lost:
    
        if (r7 == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r7 == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        return r4;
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
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L15
            if (r0 == r2) goto L11
            if (r0 == r1) goto L11
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L11:
            defpackage.d26.N(r7)
            goto L38
        L15:
            defpackage.d26.N(r7)
            cme r7 = r6.y
            zmh r7 = r7.i
            java.lang.String r0 = r6.A
            int r3 = r6.z
            jc3 r4 = defpackage.jc3.q
            boolean r5 = r6.x
            if (r5 == 0) goto L2f
            r6.w = r2
            java.lang.Object r7 = r7.f(r3, r6, r0)
            if (r7 != r4) goto L38
            goto L37
        L2f:
            r6.w = r1
            java.lang.Object r7 = r7.k(r3, r6, r0)
            if (r7 != r4) goto L38
        L37:
            return r4
        L38:
            pbd r7 = (defpackage.pbd) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ple.x(java.lang.Object):java.lang.Object");
    }
}
