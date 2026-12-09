package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class szd extends ojg implements ut5 {
    public final /* synthetic */ double A;
    public byte w;
    public final /* synthetic */ wzd x;
    public final /* synthetic */ int y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public szd(wzd wzdVar, int i, int i2, double d, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = wzdVar;
        this.y = i;
        this.z = i2;
        this.A = d;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((szd) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new szd(this.x, this.y, this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        if (r0.b(r18) == r15) goto L29;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r19) {
        /*
            r18 = this;
            r11 = r18
            byte r0 = r11.w
            r13 = 2
            r1 = 0
            r2 = 1
            wzd r14 = r11.x
            jc3 r15 = defpackage.jc3.q
            if (r0 == 0) goto L20
            if (r0 == r2) goto L1c
            if (r0 != r13) goto L16
            defpackage.d26.N(r19)
            goto L8e
        L16:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r1
        L1c:
            defpackage.d26.N(r19)
            goto L83
        L20:
            defpackage.d26.N(r19)
            lxc r0 = r14.j
            r3 = r1
            java.lang.String r1 = r14.v
            int r4 = r14.m()
            n5g r5 = r14.z
            java.lang.Object r5 = r5.getValue()
            tyd r5 = (defpackage.tyd) r5
            v2 r5 = r5.h
            java.util.Iterator r5 = r5.iterator()
        L3a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L4e
            java.lang.Object r6 = r5.next()
            r7 = r6
            nx4 r7 = (defpackage.nx4) r7
            int r7 = r7.a
            int r8 = r11.y
            if (r7 != r8) goto L3a
            goto L4f
        L4e:
            r6 = r3
        L4f:
            nx4 r6 = (defpackage.nx4) r6
            if (r6 == 0) goto L56
            java.lang.String r5 = r6.f
            goto L57
        L56:
            r5 = r3
        L57:
            java.lang.Integer r7 = r14.w
            java.lang.Double r6 = new java.lang.Double
            double r8 = r11.A
            r6.<init>(r8)
            double r8 = r6.doubleValue()
            r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r8 = r8 % r16
            r16 = 0
            int r8 = (r8 > r16 ? 1 : (r8 == r16 ? 0 : -1))
            if (r8 != 0) goto L70
            r10 = r3
            goto L71
        L70:
            r10 = r6
        L71:
            r11.w = r2
            int r3 = r11.y
            r2 = r4
            int r4 = r11.z
            r6 = 0
            r8 = 0
            r9 = 0
            r12 = 2912(0xb60, float:4.08E-42)
            java.lang.Object r0 = defpackage.lxc.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            if (r0 == r15) goto L8d
        L83:
            fy6 r0 = r14.s
            r11.w = r13
            java.lang.Object r0 = r0.b(r11)
            if (r0 != r15) goto L8e
        L8d:
            return r15
        L8e:
            fy6 r0 = r14.s
            ced r1 = defpackage.ced.u
            r0.a(r1)
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.szd.x(java.lang.Object):java.lang.Object");
    }
}
