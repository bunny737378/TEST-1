package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dh5 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ dh5(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                ((dh5) v((ja3) obj2, (vsb) obj)).x(woiVar);
                return jc3.q;
            default:
                return ((dh5) v((ja3) obj2, (sg5) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                dh5 dh5Var = new dh5(2, ja3Var, (byte) 0);
                dh5Var.y = obj;
                return dh5Var;
            default:
                dh5 dh5Var2 = new dh5(2, ja3Var, (byte) 1);
                dh5Var2.y = obj;
                return dh5Var2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0098 -> B:31:0x0081). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:40:?
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.w
            woi r1 = defpackage.woi.a
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            jc3 r3 = defpackage.jc3.q
            r4 = 1
            r5 = 2
            r6 = 3
            r7 = 0
            switch(r0) {
                case 0: goto L57;
                default: goto Lf;
            }
        Lf:
            java.lang.Object r0 = r11.y
            sg5 r0 = (defpackage.sg5) r0
            byte r8 = r11.x
            if (r8 == 0) goto L2e
            if (r8 == r4) goto L2a
            if (r8 == r5) goto L26
            if (r8 != r6) goto L21
            defpackage.d26.N(r12)
            goto L56
        L21:
            defpackage.ds.r(r2)
            r1 = r7
            goto L56
        L26:
            defpackage.d26.N(r12)
            goto L49
        L2a:
            defpackage.d26.N(r12)
            goto L3d
        L2e:
            defpackage.d26.N(r12)
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            r11.y = r0
            r11.x = r4
            java.lang.Object r12 = r0.m(r12, r11)
            if (r12 == r3) goto L55
        L3d:
            r11.y = r0
            r11.x = r5
            r4 = 1500(0x5dc, double:7.41E-321)
            java.lang.Object r12 = defpackage.bf3.p(r4, r11)
            if (r12 == r3) goto L55
        L49:
            java.lang.Boolean r12 = java.lang.Boolean.TRUE
            r11.y = r7
            r11.x = r6
            java.lang.Object r11 = r0.m(r12, r11)
            if (r11 != r3) goto L56
        L55:
            r1 = r3
        L56:
            return r1
        L57:
            java.lang.Object r0 = r11.y
            vsb r0 = (defpackage.vsb) r0
            byte r8 = r11.x
            r9 = 1000(0x3e8, double:4.94E-321)
            if (r8 == 0) goto L74
            if (r8 == r4) goto L70
            if (r8 == r5) goto L6c
            if (r8 == r6) goto L70
            defpackage.ds.r(r2)
            r3 = r7
            goto L9a
        L6c:
            defpackage.d26.N(r12)
            goto L90
        L70:
            defpackage.d26.N(r12)
            goto L81
        L74:
            defpackage.d26.N(r12)
            r11.y = r0
            r11.x = r4
            java.lang.Object r12 = defpackage.bf3.p(r9, r11)
            if (r12 == r3) goto L9a
        L81:
            r0.getClass()
            r11.y = r0
            r11.x = r5
            rp1 r12 = r0.w
            java.lang.Object r12 = r12.b(r11, r1)
            if (r12 == r3) goto L9a
        L90:
            r11.y = r0
            r11.x = r6
            java.lang.Object r12 = defpackage.bf3.p(r9, r11)
            if (r12 != r3) goto L81
        L9a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dh5.x(java.lang.Object):java.lang.Object");
    }
}
