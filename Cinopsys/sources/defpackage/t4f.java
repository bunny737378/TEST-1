package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class t4f extends yc1 {
    public final qpb p;
    public final qpb q;
    public final qpb r;
    public final o4f s;
    public final o4f t;
    public final o4f u;
    public final o4f v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4f(eo3 eo3Var) {
        super(eo3Var, "simkl");
        eo3Var.getClass();
        this.p = new qpb("simkl_account_type");
        this.q = new qpb("simkl_refresh_token");
        this.r = new qpb("simkl_token_expires_at");
        this.s = new o4f(eo3Var.b(), this, (byte) 0);
        o4f o4fVar = new o4f(eo3Var.b(), this, (byte) 1);
        this.t = o4fVar;
        this.u = o4fVar;
        this.v = new o4f(eo3Var.b(), this, (byte) 2);
    }

    @Override // defpackage.yc1
    public final void b(t3a t3aVar) {
        t3aVar.getClass();
        t3aVar.d(this.p);
        t3aVar.d(this.q);
        t3aVar.d(this.r);
    }

    @Override // defpackage.yc1
    public final rg5 d() {
        return this.u;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object h(String str, String str2, long j, ja3 ja3Var) {
        j4f j4fVar;
        if (ja3Var instanceof j4f) {
            j4fVar = (j4f) ja3Var;
            int i = j4fVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j4fVar.x = i - Integer.MIN_VALUE;
            } else {
                j4fVar = new j4f(this, (la3) ja3Var);
            }
        } else {
            j4fVar = new j4f(this, (la3) ja3Var);
        }
        j4f j4fVar2 = j4fVar;
        Object obj = j4fVar2.v;
        int i2 = j4fVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            cm8 cm8Var = new cm8(this, str, str2, j, null, (byte) 1);
            j4fVar2.x = 1;
            Object objE = jn4.E(this.a, cm8Var, j4fVar2);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        if (defpackage.jn4.E(r6.a, r7, r0) == r5) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, defpackage.la3 r11) {
        /*
            r6 = this;
            boolean r0 = r11 instanceof defpackage.k4f
            if (r0 == 0) goto L13
            r0 = r11
            k4f r0 = (defpackage.k4f) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            k4f r0 = new k4f
            r0.<init>(r6, r11)
        L18:
            java.lang.Object r11 = r0.w
            int r1 = r0.y
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2b
            defpackage.d26.N(r11)
            goto L57
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r4
        L31:
            java.lang.String r10 = r0.v
            defpackage.d26.N(r11)
            goto L44
        L37:
            defpackage.d26.N(r11)
            r0.v = r10
            r0.y = r3
            java.lang.Object r7 = r6.g(r7, r8, r9, r0)
            if (r7 == r5) goto L56
        L44:
            ryd r7 = new ryd
            r8 = 5
            r7.<init>(r8, r4, r6, r10)
            r0.v = r4
            r0.y = r2
            eo3 r6 = r6.a
            java.lang.Object r6 = defpackage.jn4.E(r6, r7, r0)
            if (r6 != r5) goto L57
        L56:
            return r5
        L57:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t4f.i(java.lang.String, java.lang.String, java.lang.String, java.lang.String, la3):java.lang.Object");
    }
}
