package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g7e extends ybd implements ut5 {
    public final /* synthetic */ byte u = 0;
    public long v;
    public boolean w;
    public /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7e(long j, n1d n1dVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.v = j;
        this.y = n1dVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.u;
        woi woiVar = woi.a;
        ujg ujgVar = (ujg) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((g7e) v(ja3Var, ujgVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.u;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                g7e g7eVar = new g7e(this.v, (n1d) obj2, ja3Var);
                g7eVar.x = obj;
                return g7eVar;
            default:
                g7e g7eVar2 = new g7e((jmb) obj2, ja3Var);
                g7eVar2.x = obj;
                return g7eVar2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003f  */
    /* JADX WARN: Code duplicated, block: B:15:0x0049  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003d -> B:13:0x0041). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:4:0x000d
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.u
            java.lang.Object r1 = r8.y
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            jc3 r4 = defpackage.jc3.q
            r5 = 1
            switch(r0) {
                case 0: goto L4b;
                default: goto Ld;
            }
        Ld:
            java.lang.Object r0 = r8.x
            ujg r0 = (defpackage.ujg) r0
            boolean r6 = r8.w
            if (r6 == 0) goto L21
            if (r6 != r5) goto L1d
            long r1 = r8.v
            defpackage.d26.N(r9)
            goto L41
        L1d:
            defpackage.ds.r(r3)
            goto L4a
        L21:
            defpackage.d26.N(r9)
            jmb r1 = (defpackage.jmb) r1
            long r1 = r1.b
            fzi r9 = r0.k()
            long r6 = r9.b()
            long r6 = r6 + r1
            r1 = r6
        L32:
            r8.x = r0
            r8.v = r1
            r8.w = r5
            r9 = 3
            java.lang.Object r9 = defpackage.ayg.a(r0, r8, r9)
            if (r9 != r4) goto L41
            r2 = r4
            goto L4a
        L41:
            jmb r9 = (defpackage.jmb) r9
            long r6 = r9.b
            int r3 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r3 < 0) goto L32
            r2 = r9
        L4a:
            return r2
        L4b:
            n1d r1 = (defpackage.n1d) r1
            java.lang.Object r0 = r8.x
            ujg r0 = (defpackage.ujg) r0
            boolean r6 = r8.w
            if (r6 == 0) goto L5f
            if (r6 != r5) goto L5b
            defpackage.d26.N(r9)
            goto L76
        L5b:
            defpackage.ds.r(r3)
            goto La8
        L5f:
            defpackage.d26.N(r9)
            long r2 = r8.v
            f7e r9 = new f7e
            r6 = 0
            r9.<init>(r1, r6)
            r8.x = r0
            r8.w = r5
            java.lang.Object r9 = defpackage.yy1.K(r0, r2, r9, r8)
            if (r9 != r4) goto L76
            r2 = r4
            goto La8
        L76:
            jmb r9 = (defpackage.jmb) r9
            if (r9 == 0) goto L8e
            long r8 = r1.q
            r1 = 9223372034707292159(0x7fffffff7fffffff, double:NaN)
            long r8 = r8 & r1
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            int r8 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r8 == 0) goto L8e
            ue4 r2 = defpackage.ue4.t
            goto La8
        L8e:
            vjg r8 = r0.w
            bmb r8 = r8.L
            java.util.List r8 = r8.a
            java.lang.Object r8 = defpackage.ql2.K0(r8)
            jmb r8 = (defpackage.jmb) r8
            boolean r9 = defpackage.q7b.E(r8)
            if (r9 == 0) goto La6
            r8.a()
            ue4 r2 = defpackage.ue4.q
            goto La8
        La6:
            ue4 r2 = defpackage.ue4.v
        La8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g7e.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g7e(jmb jmbVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = jmbVar;
    }
}
