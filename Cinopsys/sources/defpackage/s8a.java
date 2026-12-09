package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s8a {
    public w8a a;
    public w8a b;
    public et5 c = new qs7(this, 5);
    public hc3 d;

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0052, code lost:
    
        if (r0 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006c, code lost:
    
        if (r0 == r1) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x006e, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(long r8, long r10, defpackage.la3 r12) {
        /*
            r7 = this;
            boolean r0 = r12 instanceof defpackage.q8a
            if (r0 == 0) goto L14
            r0 = r12
            q8a r0 = (defpackage.q8a) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.x = r1
        L12:
            r12 = r0
            goto L1a
        L14:
            q8a r0 = new q8a
            r0.<init>(r7, r12)
            goto L12
        L1a:
            java.lang.Object r0 = r12.v
            int r1 = r12.x
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L35
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r0)
            goto L6f
        L2b:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r2
        L31:
            defpackage.d26.N(r0)
            goto L54
        L35:
            defpackage.d26.N(r0)
            w8a r0 = r7.a
            if (r0 == 0) goto L41
            w8a r0 = r0.u1()
            goto L42
        L41:
            r0 = r2
        L42:
            r5 = 0
            jc3 r1 = defpackage.jc3.q
            if (r0 != 0) goto L5b
            w8a r7 = r7.b
            if (r7 == 0) goto L75
            r12.x = r4
            java.lang.Object r0 = r7.O(r8, r10, r12)
            if (r0 == r1) goto L6e
        L54:
            qxi r0 = (defpackage.qxi) r0
            long r5 = r0.j()
            goto L75
        L5b:
            w8a r7 = r7.a
            if (r7 == 0) goto L63
            w8a r2 = r7.u1()
        L63:
            r7 = r2
            if (r7 == 0) goto L75
            r12.x = r3
            java.lang.Object r0 = r7.O(r8, r10, r12)
            if (r0 != r1) goto L6f
        L6e:
            return r1
        L6f:
            qxi r0 = (defpackage.qxi) r0
            long r5 = r0.j()
        L75:
            qxi r7 = defpackage.qxi.a(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s8a.a(long, long, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(long j, la3 la3Var) {
        r8a r8aVar;
        long j2;
        if (la3Var instanceof r8a) {
            r8aVar = (r8a) la3Var;
            int i = r8aVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                r8aVar.x = i - Integer.MIN_VALUE;
            } else {
                r8aVar = new r8a(this, la3Var);
            }
        } else {
            r8aVar = new r8a(this, la3Var);
        }
        Object objP0 = r8aVar.v;
        int i2 = r8aVar.x;
        if (i2 == 0) {
            d26.N(objP0);
            w8a w8aVar = this.a;
            w8a w8aVarU1 = w8aVar != null ? w8aVar.u1() : null;
            if (w8aVarU1 != null) {
                r8aVar.x = 1;
                objP0 = w8aVarU1.P0(j, r8aVar);
                jc3 jc3Var = jc3.q;
                if (objP0 == jc3Var) {
                    return jc3Var;
                }
            } else {
                j2 = 0;
            }
            return qxi.a(j2);
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objP0);
        j2 = ((qxi) objP0).j();
        return qxi.a(j2);
    }

    public final hc3 c() {
        hc3 hc3Var = (hc3) this.c.b();
        return hc3Var == null ? x8a.b : hc3Var;
    }
}
