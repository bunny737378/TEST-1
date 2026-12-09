package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ip3 extends ojg implements gt5 {
    public final /* synthetic */ yb3 A;
    public final /* synthetic */ ut5 B;
    public nn3 w;
    public Object x;
    public byte y;
    public final /* synthetic */ mp3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip3(mp3 mp3Var, yb3 yb3Var, ut5 ut5Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.z = mp3Var;
        this.A = yb3Var;
        this.B = ut5Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((ip3) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new ip3(this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0067  */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x008c  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (r15 != r7) goto L18;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            r14 = this;
            byte r0 = r14.y
            r1 = 4
            r2 = 3
            r3 = 2
            mp3 r4 = r14.z
            r5 = 1
            r6 = 0
            jc3 r7 = defpackage.jc3.q
            if (r0 == 0) goto L32
            if (r0 == r5) goto L2e
            if (r0 == r3) goto L27
            if (r0 == r2) goto L21
            if (r0 != r1) goto L1b
            java.lang.Object r14 = r14.x
            defpackage.d26.N(r15)
            return r14
        L1b:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r14)
            return r6
        L21:
            nn3 r0 = r14.w
            defpackage.d26.N(r15)
            goto L68
        L27:
            nn3 r0 = r14.w
            defpackage.d26.N(r15)
        L2c:
            r12 = r0
            goto L4e
        L2e:
            defpackage.d26.N(r15)
            goto L42
        L32:
            defpackage.d26.N(r15)
            ho3 r15 = new ho3
            r15.<init>(r4, r6, r2)
            r14.y = r5
            java.lang.Object r15 = r4.h(r5, r15, r14)
            if (r15 == r7) goto L8a
        L42:
            r0 = r15
            nn3 r0 = (defpackage.nn3) r0
            r4.getClass()
            r14.w = r0
            r14.y = r3
            r15 = r6
            goto L2c
        L4e:
            r10 = r15
            mfc r10 = (defpackage.mfc) r10
            oy0 r8 = new oy0
            ut5 r11 = r14.B
            r13 = 0
            mp3 r9 = r14.z
            r8.<init>(r9, r10, r11, r12, r13)
            r14.w = r12
            r14.y = r2
            yb3 r15 = r14.A
            java.lang.Object r15 = defpackage.i53.T(r15, r8, r14)
            if (r15 == r7) goto L8a
            r0 = r12
        L68:
            java.lang.Object r2 = r0.b
            if (r2 == 0) goto L71
            int r2 = r2.hashCode()
            goto L72
        L71:
            r2 = 0
        L72:
            int r3 = r0.c
            if (r2 != r3) goto L8c
            java.lang.Object r0 = r0.b
            boolean r0 = defpackage.e77.i(r0, r15)
            if (r0 != 0) goto L8b
            r14.w = r6
            r14.x = r15
            r14.y = r1
            java.lang.Object r14 = r4.j(r15, r5, r14)
            if (r14 != r7) goto L8b
        L8a:
            return r7
        L8b:
            return r15
        L8c:
            java.lang.String r14 = "Data in DataStore was mutated but DataStore is only compatible with Immutable types."
            defpackage.ds.r(r14)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ip3.x(java.lang.Object):java.lang.Object");
    }
}
