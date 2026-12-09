package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class z77 extends ojg implements ut5 {
    public final /* synthetic */ yz A;
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ short y;
    public final /* synthetic */ yz z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z77(int i, yz yzVar, yz yzVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = i;
        this.z = yzVar;
        this.A = yzVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((z77) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        z77 z77Var = new z77(this.y, this.z, this.A, ja3Var);
        z77Var.x = obj;
        return z77Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x005a, code lost:
    
        if (defpackage.yz.a(r13.z, r7, r8, null, null, r13, 12) == r5) goto L14;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.x
            hc3 r0 = (defpackage.hc3) r0
            byte r1 = r13.w
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L1f
            if (r1 == r3) goto L1b
            if (r1 != r2) goto L15
            defpackage.d26.N(r14)
            goto L5d
        L15:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r13)
            return r4
        L1b:
            defpackage.d26.N(r14)
            goto L2f
        L1f:
            defpackage.d26.N(r14)
            short r14 = r13.y
            long r6 = (long) r14
            r13.x = r0
            r13.w = r3
            java.lang.Object r14 = defpackage.bf3.p(r6, r13)
            if (r14 == r5) goto L5c
        L2f:
            om1 r14 = new om1
            yz r1 = r13.A
            r3 = 6
            r14.<init>(r1, r4, r3)
            r1 = 3
            defpackage.i53.A(r0, r4, r4, r14, r1)
            java.lang.Float r7 = new java.lang.Float
            r14 = 1065353216(0x3f800000, float:1.0)
            r7.<init>(r14)
            r14 = 1137180672(0x43c80000, float:400.0)
            r0 = 4
            r1 = 1056964608(0x3f000000, float:0.5)
            x3g r8 = defpackage.ayc.e0(r1, r14, r4, r0)
            r13.x = r4
            r13.w = r2
            yz r6 = r13.z
            r9 = 0
            r10 = 0
            r12 = 12
            r11 = r13
            java.lang.Object r13 = defpackage.yz.a(r6, r7, r8, r9, r10, r11, r12)
            if (r13 != r5) goto L5d
        L5c:
            return r5
        L5d:
            woi r13 = defpackage.woi.a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z77.x(java.lang.Object):java.lang.Object");
    }
}
