package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l6j extends ojg implements gt5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ String B;
    public int w;
    public byte x;
    public final /* synthetic */ Integer y;
    public final /* synthetic */ w6j z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6j(Integer num, w6j w6jVar, String str, String str2, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = num;
        this.z = w6jVar;
        this.A = str;
        this.B = str2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((l6j) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new l6j(this.y, this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0090  */
    /* JADX WARN: Code duplicated, block: B:32:0x0093  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a7  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (r15 != r12) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0071, code lost:
    
        if (r15 != r12) goto L24;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            r14 = this;
            w6j r0 = r14.z
            ate r1 = r0.c
            byte r2 = r14.x
            java.lang.String r3 = r14.B
            r4 = 0
            java.lang.Integer r5 = r14.y
            r6 = 5
            r7 = 4
            r8 = 3
            r9 = 2
            r10 = 1
            java.lang.String r11 = r14.A
            jc3 r12 = defpackage.jc3.q
            if (r2 == 0) goto L41
            if (r2 == r10) goto L3d
            if (r2 == r9) goto L39
            if (r2 == r8) goto L33
            if (r2 == r7) goto L2d
            if (r2 != r6) goto L27
            int r14 = r14.w
            defpackage.d26.N(r15)
            goto La5
        L27:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r14)
            return r4
        L2d:
            int r1 = r14.w
            defpackage.d26.N(r15)
            goto L91
        L33:
            int r2 = r14.w
            defpackage.d26.N(r15)
            goto L86
        L39:
            defpackage.d26.N(r15)
            goto L73
        L3d:
            defpackage.d26.N(r15)
            goto L58
        L41:
            defpackage.d26.N(r15)
            wu4 r15 = r0.e
            r2 = 0
            if (r5 != 0) goto L60
            r14.x = r10
            tgd r15 = r15.a
            bu4 r9 = new bu4
            r9.<init>(r11, r4, r10)
            java.lang.Object r15 = defpackage.leg.M0(r14, r9, r15, r2, r10)
            if (r15 == r12) goto La3
        L58:
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
        L5e:
            r2 = r15
            goto L7a
        L60:
            int r13 = r5.intValue()
            r14.x = r9
            tgd r15 = r15.a
            hu4 r9 = new hu4
            r9.<init>(r11, r13, r4, r2)
            java.lang.Object r15 = defpackage.leg.M0(r14, r9, r15, r2, r10)
            if (r15 == r12) goto La3
        L73:
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            goto L5e
        L7a:
            if (r2 <= 0) goto La8
            r14.w = r2
            r14.x = r8
            java.lang.Object r15 = r1.s(r2, r14, r11)
            if (r15 == r12) goto La3
        L86:
            r14.w = r2
            r14.x = r7
            java.lang.Object r15 = r1.P(r11, r3, r14)
            if (r15 == r12) goto La3
            r1 = r2
        L91:
            if (r5 == 0) goto La7
            rud r15 = r0.d
            int r0 = r5.intValue()
            r14.w = r1
            r14.x = r6
            java.lang.Object r14 = r15.s(r0, r14, r11, r3)
            if (r14 != r12) goto La4
        La3:
            return r12
        La4:
            r14 = r1
        La5:
            r2 = r14
            goto La8
        La7:
            r2 = r1
        La8:
            java.lang.Integer r14 = new java.lang.Integer
            r14.<init>(r2)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l6j.x(java.lang.Object):java.lang.Object");
    }
}
