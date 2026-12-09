package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends ojg implements ut5 {
    public final /* synthetic */ i0 A;
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ c3a y;
    public final /* synthetic */ oqb z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f0(c3a c3aVar, oqb oqbVar, i0 i0Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = c3aVar;
        this.z = oqbVar;
        this.A = i0Var;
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
        return ((f0) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new f0(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new f0(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003c, code lost:
    
        if (r3.b(r9, r10) == r6) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006b, code lost:
    
        if (r3.b(r9, r10) == r6) goto L29;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.w
            woi r1 = defpackage.woi.a
            i0 r2 = r10.A
            c3a r3 = r10.y
            r4 = 0
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            jc3 r6 = defpackage.jc3.q
            r7 = 1
            r8 = 2
            oqb r9 = r10.z
            switch(r0) {
                case 0: goto L43;
                default: goto L14;
            }
        L14:
            byte r0 = r10.x
            if (r0 == 0) goto L29
            if (r0 == r7) goto L25
            if (r0 != r8) goto L20
            defpackage.d26.N(r11)
            goto L40
        L20:
            defpackage.ds.r(r5)
            r1 = r4
            goto L42
        L25:
            defpackage.d26.N(r11)
            goto L36
        L29:
            defpackage.d26.N(r11)
            long r4 = defpackage.sh2.a
            r10.x = r7
            java.lang.Object r11 = defpackage.bf3.p(r4, r10)
            if (r11 == r6) goto L3e
        L36:
            r10.x = r8
            java.lang.Object r10 = r3.b(r9, r10)
            if (r10 != r6) goto L40
        L3e:
            r1 = r6
            goto L42
        L40:
            r2.U = r9
        L42:
            return r1
        L43:
            byte r0 = r10.x
            if (r0 == 0) goto L58
            if (r0 == r7) goto L54
            if (r0 != r8) goto L4f
            defpackage.d26.N(r11)
            goto L6f
        L4f:
            defpackage.ds.r(r5)
            r1 = r4
            goto L71
        L54:
            defpackage.d26.N(r11)
            goto L65
        L58:
            defpackage.d26.N(r11)
            long r4 = defpackage.sh2.a
            r10.x = r7
            java.lang.Object r11 = defpackage.bf3.p(r4, r10)
            if (r11 == r6) goto L6d
        L65:
            r10.x = r8
            java.lang.Object r10 = r3.b(r9, r10)
            if (r10 != r6) goto L6f
        L6d:
            r1 = r6
            goto L71
        L6f:
            r2.Y = r9
        L71:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f0.x(java.lang.Object):java.lang.Object");
    }
}
