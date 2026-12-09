package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eui extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public byte w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ fui y;
    public final /* synthetic */ mr2 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eui(boolean z, fui fuiVar, mr2 mr2Var, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = fuiVar;
        this.z = mr2Var;
        this.A = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((eui) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new eui(this.x, this.y, this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r8 != r6) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if (r8 == r6) goto L17;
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
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L19
            if (r0 == r2) goto L15
            if (r0 != r1) goto Le
            defpackage.d26.N(r8)
            goto L5a
        Le:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L15:
            defpackage.d26.N(r8)
            goto L3b
        L19:
            defpackage.d26.N(r8)
            r8 = r1
            mr2 r1 = r7.z
            jc3 r6 = defpackage.jc3.q
            boolean r0 = r7.x
            fui r3 = r7.y
            if (r0 == 0) goto L41
            gr2 r8 = r3.d
            w1 r8 = r8.b()
            r7.w = r2
            java.lang.Object r8 = r8.t
            xq2 r8 = (defpackage.xq2) r8
            long r2 = r7.A
            java.lang.Object r8 = r8.Z(r1, r2, r7)
            if (r8 == r6) goto L59
        L3b:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r8.getClass()
            goto L5f
        L41:
            gr2 r0 = r3.d
            w1 r0 = r0.b()
            r7.w = r8
            java.lang.Object r8 = r0.t
            r0 = r8
            xq2 r0 = (defpackage.xq2) r0
            long r2 = r7.A
            iyc r4 = defpackage.iyc.u
            r5 = r7
            java.lang.Object r8 = r0.P(r1, r2, r4, r5)
            if (r8 != r6) goto L5a
        L59:
            return r6
        L5a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            r8.getClass()
        L5f:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.eui.x(java.lang.Object):java.lang.Object");
    }
}
