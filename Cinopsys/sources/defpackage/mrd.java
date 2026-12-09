package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mrd extends ojg implements ut5 {
    public /* synthetic */ long A;
    public final /* synthetic */ nrd B;
    public long w;
    public long x;
    public long y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mrd(nrd nrdVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.B = nrdVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        long j = ((qxi) obj).a;
        mrd mrdVar = new mrd(this.B, (ja3) obj2);
        mrdVar.A = j;
        return mrdVar.x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        mrd mrdVar = new mrd(this.B, ja3Var);
        mrdVar.A = ((qxi) obj).a;
        return mrdVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0074, code lost:
    
        if (r0 == r8) goto L19;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r16) throws java.lang.Throwable {
        /*
            r15 = this;
            long r6 = r15.A
            byte r0 = r15.z
            r1 = 3
            r2 = 2
            r3 = 1
            nrd r4 = r15.B
            jc3 r8 = defpackage.jc3.q
            if (r0 == 0) goto L33
            if (r0 == r3) goto L2d
            if (r0 == r2) goto L23
            if (r0 != r1) goto L1c
            long r0 = r15.y
            defpackage.d26.N(r16)
            r3 = r0
            r0 = r16
            goto L77
        L1c:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L23:
            long r2 = r15.x
            long r9 = r15.w
            defpackage.d26.N(r16)
            r0 = r16
            goto L59
        L2d:
            defpackage.d26.N(r16)
            r0 = r16
            goto L42
        L33:
            defpackage.d26.N(r16)
            s8a r0 = r4.f
            r15.A = r6
            r15.z = r3
            java.lang.Object r0 = r0.b(r6, r15)
            if (r0 == r8) goto L76
        L42:
            qxi r0 = (defpackage.qxi) r0
            long r9 = r0.a
            long r11 = defpackage.qxi.f(r6, r9)
            r15.A = r6
            r15.w = r9
            r15.x = r11
            r15.z = r2
            java.lang.Object r0 = r4.a(r11, r15)
            if (r0 == r8) goto L76
            r2 = r11
        L59:
            qxi r0 = (defpackage.qxi) r0
            long r11 = r0.a
            s8a r0 = r4.f
            long r13 = defpackage.qxi.f(r2, r11)
            r15.A = r6
            r15.w = r9
            r15.x = r2
            r15.y = r11
            r15.z = r1
            r5 = r15
            r3 = r11
            r1 = r13
            java.lang.Object r0 = r0.a(r1, r3, r5)
            if (r0 != r8) goto L77
        L76:
            return r8
        L77:
            qxi r0 = (defpackage.qxi) r0
            long r0 = r0.a
            long r0 = defpackage.qxi.f(r3, r0)
            long r0 = defpackage.qxi.f(r6, r0)
            qxi r2 = new qxi
            r2.<init>(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mrd.x(java.lang.Object):java.lang.Object");
    }
}
