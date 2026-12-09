package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ri9 extends ybd implements ut5 {
    public final /* synthetic */ byte u;
    public byte v;
    public /* synthetic */ Object w;
    public final /* synthetic */ gt5 x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ri9(byte b, ja3 ja3Var, gt5 gt5Var) {
        super(2, ja3Var);
        this.u = b;
        this.x = gt5Var;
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
        return ((ri9) v(ja3Var, ujgVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.u) {
            case 0:
                ri9 ri9Var = new ri9((byte) 0, ja3Var, this.x);
                ri9Var.w = obj;
                return ri9Var;
            default:
                ri9 ri9Var2 = new ri9((byte) 1, ja3Var, this.x);
                ri9Var2.w = obj;
                return ri9Var2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004f, code lost:
    
        if (r11 == r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0082, code lost:
    
        if (defpackage.ayg.b(r0, false, r9, r10) != r4) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r11 == r4) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:33:0x0095). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r11) {
        /*
            r10 = this;
            byte r0 = r10.u
            woi r1 = defpackage.woi.a
            gt5 r2 = r10.x
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            jc3 r4 = defpackage.jc3.q
            r5 = 1
            r6 = 2
            r7 = 0
            switch(r0) {
                case 0: goto L5b;
                default: goto L10;
            }
        L10:
            java.lang.Object r0 = r10.w
            ujg r0 = (defpackage.ujg) r0
            byte r8 = r10.v
            if (r8 == 0) goto L29
            if (r8 == r5) goto L25
            if (r8 != r6) goto L20
            defpackage.d26.N(r11)
            goto L53
        L20:
            defpackage.ds.r(r3)
            r1 = r7
            goto L5a
        L25:
            defpackage.d26.N(r11)
            goto L36
        L29:
            defpackage.d26.N(r11)
            r10.w = r0
            r10.v = r5
            java.lang.Object r11 = defpackage.n7b.Q(r0, r10)
            if (r11 == r4) goto L51
        L36:
            jmb r11 = (defpackage.jmb) r11
            r11.a()
            long r8 = r11.c
            rma r11 = new rma
            r11.<init>(r8)
            r2.j(r11)
            r10.w = r7
            r10.v = r6
            cmb r11 = defpackage.cmb.t
            java.lang.Object r11 = defpackage.ayg.j(r0, r11, r10)
            if (r11 != r4) goto L53
        L51:
            r1 = r4
            goto L5a
        L53:
            jmb r11 = (defpackage.jmb) r11
            if (r11 == 0) goto L5a
            r11.a()
        L5a:
            return r1
        L5b:
            java.lang.Object r0 = r10.w
            ujg r0 = (defpackage.ujg) r0
            byte r8 = r10.v
            cmb r9 = defpackage.cmb.q
            if (r8 == 0) goto L76
            if (r8 == r5) goto L72
            if (r8 != r6) goto L6d
            defpackage.d26.N(r11)
            goto L95
        L6d:
            defpackage.ds.r(r3)
            r1 = r7
            goto Lbb
        L72:
            defpackage.d26.N(r11)
            goto L84
        L76:
            defpackage.d26.N(r11)
            r10.w = r0
            r10.v = r5
            r11 = 0
            java.lang.Object r11 = defpackage.ayg.b(r0, r11, r9, r10)
            if (r11 == r4) goto L93
        L84:
            java.lang.Boolean r11 = java.lang.Boolean.TRUE
            r2.j(r11)
        L89:
            r10.w = r0
            r10.v = r6
            java.lang.Object r11 = r0.d(r9, r10)
            if (r11 != r4) goto L95
        L93:
            r1 = r4
            goto Lbb
        L95:
            bmb r11 = (defpackage.bmb) r11
            java.util.List r11 = r11.a
            if (r11 == 0) goto La1
            boolean r3 = r11.isEmpty()
            if (r3 != 0) goto Lb6
        La1:
            java.util.Iterator r11 = r11.iterator()
        La5:
            boolean r3 = r11.hasNext()
            if (r3 == 0) goto Lb6
            java.lang.Object r3 = r11.next()
            jmb r3 = (defpackage.jmb) r3
            boolean r3 = r3.d
            if (r3 == 0) goto La5
            goto L89
        Lb6:
            java.lang.Boolean r10 = java.lang.Boolean.FALSE
            r2.j(r10)
        Lbb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ri9.x(java.lang.Object):java.lang.Object");
    }
}
