package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zcd extends ybd implements ut5 {
    public final /* synthetic */ byte u;
    public boolean v;
    public /* synthetic */ Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zcd(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.u = b;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.u;
        woi woiVar = woi.a;
        ujg ujgVar = (ujg) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((zcd) v(ja3Var, ujgVar)).x(woiVar);
            default:
                ((zcd) v(ja3Var, ujgVar)).x(woiVar);
                return jc3.q;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.u) {
            case 0:
                zcd zcdVar = new zcd(2, ja3Var, (byte) 0);
                zcdVar.w = obj;
                return zcdVar;
            default:
                zcd zcdVar2 = new zcd(2, ja3Var, (byte) 1);
                zcdVar2.w = obj;
                return zcdVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c A[LOOP:0: B:14:0x0036->B:16:0x003c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:27:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002b -> B:13:0x002e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:4:0x000b
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r7) {
        /*
            r6 = this;
            byte r0 = r6.u
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            jc3 r2 = defpackage.jc3.q
            r3 = 1
            r4 = 0
            switch(r0) {
                case 0: goto L46;
                default: goto Lb;
            }
        Lb:
            java.lang.Object r0 = r6.w
            ujg r0 = (defpackage.ujg) r0
            boolean r5 = r6.v
            if (r5 == 0) goto L1e
            if (r5 != r3) goto L19
            defpackage.d26.N(r7)
            goto L2e
        L19:
            defpackage.ds.r(r1)
            r2 = r4
            goto L2d
        L1e:
            defpackage.d26.N(r7)
        L21:
            r6.w = r0
            r6.v = r3
            cmb r7 = defpackage.cmb.q
            java.lang.Object r7 = r0.d(r7, r6)
            if (r7 != r2) goto L2e
        L2d:
            return r2
        L2e:
            bmb r7 = (defpackage.bmb) r7
            java.util.List r7 = r7.a
            java.util.Iterator r7 = r7.iterator()
        L36:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto L21
            java.lang.Object r1 = r7.next()
            jmb r1 = (defpackage.jmb) r1
            r1.a()
            goto L36
        L46:
            java.lang.Object r0 = r6.w
            ujg r0 = (defpackage.ujg) r0
            boolean r5 = r6.v
            if (r5 == 0) goto L59
            if (r5 != r3) goto L54
            defpackage.d26.N(r7)
            goto L69
        L54:
            defpackage.ds.r(r1)
            r7 = r4
            goto L69
        L59:
            defpackage.d26.N(r7)
            r6.w = r4
            r6.v = r3
            cmb r7 = defpackage.cmb.t
            java.lang.Object r7 = defpackage.ayg.j(r0, r7, r6)
            if (r7 != r2) goto L69
            r7 = r2
        L69:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zcd.x(java.lang.Object):java.lang.Object");
    }
}
