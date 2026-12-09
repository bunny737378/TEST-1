package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kp3 extends ojg implements gt5 {
    public final /* synthetic */ xb5 A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ boolean C;
    public m1d w;
    public byte x;
    public final /* synthetic */ m1d y;
    public final /* synthetic */ mp3 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp3(m1d m1dVar, mp3 mp3Var, xb5 xb5Var, Object obj, boolean z, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = m1dVar;
        this.z = mp3Var;
        this.A = xb5Var;
        this.B = obj;
        this.C = z;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((kp3) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new kp3(this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x005c, code lost:
    
        if (r11 == r9) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) throws java.io.IOException {
        /*
            r10 = this;
            byte r0 = r10.x
            r1 = 0
            woi r2 = defpackage.woi.a
            r3 = 0
            java.lang.Object r4 = r10.B
            mp3 r5 = r10.z
            m1d r6 = r10.y
            r7 = 2
            r8 = 1
            jc3 r9 = defpackage.jc3.q
            if (r0 == 0) goto L26
            if (r0 == r8) goto L20
            if (r0 != r7) goto L1a
            defpackage.d26.N(r11)
            goto L5f
        L1a:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            return r3
        L20:
            m1d r0 = r10.w
            defpackage.d26.N(r11)
            goto L38
        L26:
            defpackage.d26.N(r11)
            r57 r11 = r5.d()
            r10.w = r6
            r10.x = r8
            java.lang.Object r11 = r11.c(r10)
            if (r11 == r9) goto L5e
            r0 = r6
        L38:
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            r0.q = r11
            r10.w = r3
            r10.x = r7
            xb5 r11 = r10.A
            java.util.concurrent.atomic.AtomicBoolean r0 = r11.c
            boolean r0 = r0.get()
            if (r0 != 0) goto L76
            java.io.File r0 = r11.a
            wb5 r7 = new wb5
            r7.<init>(r1, r3, r11, r4)
            java.lang.Object r11 = defpackage.v7h.o0(r0, r7, r10)
            if (r11 == r9) goto L5c
            r11 = r2
        L5c:
            if (r11 != r9) goto L5f
        L5e:
            return r9
        L5f:
            boolean r10 = r10.C
            if (r10 == 0) goto L75
            p26 r10 = r5.h
            nn3 r11 = new nn3
            if (r4 == 0) goto L6d
            int r1 = r4.hashCode()
        L6d:
            int r0 = r6.q
            r11.<init>(r1, r0, r4)
            r10.G(r11)
        L75:
            return r2
        L76:
            java.lang.String r10 = "This scope has already been closed."
            defpackage.ds.r(r10)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kp3.x(java.lang.Object):java.lang.Object");
    }
}
