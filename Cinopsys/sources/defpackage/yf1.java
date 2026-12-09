package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yf1 extends ybd implements ut5 {
    public cmb u;
    public boolean v;
    public /* synthetic */ Object w;
    public final /* synthetic */ hc3 x;
    public final /* synthetic */ lqh y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yf1(hc3 hc3Var, lqh lqhVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = hc3Var;
        this.y = lqhVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        ((yf1) v((ja3) obj2, (ujg) obj)).x(woi.a);
        return jc3.q;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        yf1 yf1Var = new yf1(this.x, this.y, ja3Var);
        yf1Var.w = obj;
        return yf1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x003d  */
    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    /* JADX WARN: Code duplicated, block: B:19:0x0053  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002a -> B:12:0x002d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:11:0x002c
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.w
            ujg r0 = (defpackage.ujg) r0
            boolean r1 = r7.v
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 != r3) goto L12
            cmb r1 = r7.u
            defpackage.d26.N(r8)
            goto L2d
        L12:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L18:
            defpackage.d26.N(r8)
            cmb r8 = defpackage.cmb.t
            r1 = r8
        L1e:
            r7.w = r0
            r7.u = r1
            r7.v = r3
            java.lang.Object r8 = r0.d(r1, r7)
            jc3 r4 = defpackage.jc3.q
            if (r8 != r4) goto L2d
            return r4
        L2d:
            bmb r8 = (defpackage.bmb) r8
            java.util.List r4 = r8.a
            r5 = 0
            java.lang.Object r4 = r4.get(r5)
            jmb r4 = (defpackage.jmb) r4
            int r4 = r4.i
            r5 = 2
            if (r4 != r5) goto L1e
            byte r8 = r8.f
            r4 = 4
            lqh r6 = r7.y
            if (r8 != r4) goto L50
            uf1 r8 = new uf1
            r8.<init>(r6, r2, r5)
            r4 = 3
            hc3 r5 = r7.x
            defpackage.i53.A(r5, r2, r2, r8, r4)
            goto L1e
        L50:
            r4 = 5
            if (r8 != r4) goto L1e
            boolean r8 = r6.a
            if (r8 != 0) goto L1e
            r6.a()
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yf1.x(java.lang.Object):java.lang.Object");
    }
}
