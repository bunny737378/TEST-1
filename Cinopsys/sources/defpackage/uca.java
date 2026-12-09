package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uca extends ybd implements ut5 {
    public Object u;
    public boolean v;
    public /* synthetic */ ja3 w;
    public final /* synthetic */ et5 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uca(et5 et5Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((uca) v((ja3) obj2, (c9e) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        uca ucaVar = new uca(this.x, ja3Var);
        ucaVar.w = (ja3) obj;
        return ucaVar;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0023  */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x002f -> B:14:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:13:0x002f
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r5) {
        /*
            r4 = this;
            ja3 r0 = r4.w
            c9e r0 = (defpackage.c9e) r0
            boolean r1 = r4.v
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L12
            java.lang.Object r1 = r4.u
            defpackage.d26.N(r5)
            goto L30
        L12:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r4)
            return r2
        L18:
            defpackage.d26.N(r5)
        L1b:
            et5 r5 = r4.x
            java.lang.Object r5 = r5.b()
            if (r5 == 0) goto L2f
            r4.w = r0
            r4.u = r5
            r4.v = r3
            r0.d(r4, r5)
            jc3 r4 = defpackage.jc3.q
            return r4
        L2f:
            r1 = r2
        L30:
            if (r1 != 0) goto L1b
            woi r4 = defpackage.woi.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uca.x(java.lang.Object):java.lang.Object");
    }
}
