package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z52 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ d4b y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z52(d4b d4bVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = d4bVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((z52) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((z52) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return jc3Var;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new z52(this.y, ja3Var, (byte) 0);
            default:
                return new z52(this.y, ja3Var, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0026 -> B:14:0x002a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x004d -> B:25:0x0051). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:23:0x004f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r7) {
        /*
            r6 = this;
            byte r0 = r6.w
            d4b r1 = r6.y
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            jc3 r4 = defpackage.jc3.q
            r5 = 1
            switch(r0) {
                case 0: goto L34;
                default: goto Ld;
            }
        Ld:
            boolean r0 = r6.x
            if (r0 == 0) goto L1b
            if (r0 != r5) goto L17
            defpackage.d26.N(r7)
            goto L2a
        L17:
            defpackage.ds.r(r3)
            goto L29
        L1b:
            defpackage.d26.N(r7)
        L1e:
            r6.x = r5
            r2 = 30000(0x7530, double:1.4822E-319)
            java.lang.Object r7 = defpackage.bf3.p(r2, r6)
            if (r7 != r4) goto L2a
            r2 = r4
        L29:
            return r2
        L2a:
            gu3 r7 = defpackage.gu3.a
            long r2 = defpackage.gu3.A()
            r1.i(r2)
            goto L1e
        L34:
            boolean r0 = r6.x
            if (r0 == 0) goto L42
            if (r0 != r5) goto L3e
            defpackage.d26.N(r7)
            goto L51
        L3e:
            defpackage.ds.r(r3)
            goto L50
        L42:
            defpackage.d26.N(r7)
        L45:
            r6.x = r5
            r2 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r7 = defpackage.bf3.p(r2, r6)
            if (r7 != r4) goto L51
            r2 = r4
        L50:
            return r2
        L51:
            gu3 r7 = defpackage.gu3.a
            long r2 = defpackage.gu3.A()
            r1.i(r2)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z52.x(java.lang.Object):java.lang.Object");
    }
}
