package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class y8d extends ojg implements ut5 {
    public final /* synthetic */ byte w = 1;
    public byte x;
    public final /* synthetic */ long y;
    public final /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8d(long j, ujg ujgVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = j;
        this.z = ujgVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((y8d) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.z;
        long j = this.y;
        switch (b) {
            case 0:
                return new y8d((z8d) obj2, j, ja3Var);
            default:
                return new y8d(j, (ujg) obj2, ja3Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003e, code lost:
    
        if (defpackage.bf3.p(8, r16) == r8) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a4, code lost:
    
        if (defpackage.yz.a(r0, r1, r2, null, null, r16, 12) == r8) goto L31;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            r16 = this;
            r5 = r16
            byte r0 = r5.w
            woi r7 = defpackage.woi.a
            java.lang.Object r1 = r5.z
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            jc3 r8 = defpackage.jc3.q
            r3 = 1
            r4 = 2
            long r9 = r5.y
            r11 = 0
            switch(r0) {
                case 0: goto L56;
                default: goto L14;
            }
        L14:
            byte r0 = r5.x
            r12 = 8
            if (r0 == 0) goto L2b
            if (r0 == r3) goto L27
            if (r0 != r4) goto L22
            defpackage.d26.N(r17)
            goto L42
        L22:
            defpackage.ds.r(r2)
            r7 = r11
            goto L55
        L27:
            defpackage.d26.N(r17)
            goto L38
        L2b:
            defpackage.d26.N(r17)
            long r14 = r9 - r12
            r5.x = r3
            java.lang.Object r0 = defpackage.bf3.p(r14, r5)
            if (r0 == r8) goto L40
        L38:
            r5.x = r4
            java.lang.Object r0 = defpackage.bf3.p(r12, r5)
            if (r0 != r8) goto L42
        L40:
            r7 = r8
            goto L55
        L42:
            ujg r1 = (defpackage.ujg) r1
            fy1 r0 = r1.u
            if (r0 == 0) goto L55
            dmb r1 = new dmb
            r1.<init>(r9)
            acd r2 = new acd
            r2.<init>(r1)
            r0.f(r2)
        L55:
            return r7
        L56:
            r12 = r1
            z8d r12 = (defpackage.z8d) r12
            byte r0 = r5.x
            if (r0 == 0) goto L6e
            if (r0 == r3) goto L6a
            if (r0 != r4) goto L65
            defpackage.d26.N(r17)
            goto La8
        L65:
            defpackage.ds.r(r2)
            r7 = r11
            goto Lad
        L6a:
            defpackage.d26.N(r17)
            goto L80
        L6e:
            defpackage.d26.N(r17)
            yz r0 = r12.t
            rma r1 = new rma
            r1.<init>(r9)
            r5.x = r3
            java.lang.Object r0 = r0.f(r5, r1)
            if (r0 == r8) goto La6
        L80:
            yz r0 = r12.t
            rma r1 = new rma
            r9 = 0
            r1.<init>(r9)
            rma r2 = new rma
            r9 = 4575657222473777152(0x3f8000003f800000, double:0.007812501848093234)
            r2.<init>(r9)
            r6 = 0
            r9 = 1137180672(0x43c80000, float:400.0)
            x3g r2 = defpackage.ayc.e0(r6, r9, r2, r3)
            r5.x = r4
            r3 = 0
            r4 = 0
            r6 = 12
            java.lang.Object r0 = defpackage.yz.a(r0, r1, r2, r3, r4, r5, r6)
            if (r0 != r8) goto La8
        La6:
            r7 = r8
            goto Lad
        La8:
            f4b r0 = r12.s
            r0.setValue(r11)
        Lad:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y8d.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y8d(z8d z8dVar, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = z8dVar;
        this.y = j;
    }
}
