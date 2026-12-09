package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rpf extends a25 {
    public final t4f k;
    public final ne4 l;
    public final i9a m;
    public final rg5 n;
    public final o4f o;
    public final rg5 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rpf(t4f t4fVar, ne4 ne4Var, ne4 ne4Var2, hc3 hc3Var, i9a i9aVar, gw0 gw0Var) {
        super(wv0.v, 86400000L, ne4Var2, hc3Var, new ef8("SimklTokenManager"));
        t4fVar.getClass();
        ne4Var.getClass();
        ne4Var2.getClass();
        hc3Var.getClass();
        i9aVar.getClass();
        gw0Var.getClass();
        this.k = t4fVar;
        this.l = ne4Var;
        this.m = i9aVar;
        rg5 rg5Var = t4fVar.i;
        this.n = rg5Var;
        o4f o4fVar = t4fVar.t;
        this.o = o4fVar;
        ja3 ja3Var = null;
        this.p = leg.a0(new c83(rg5Var, o4fVar, new pwb(3, ja3Var, (byte) 1), (byte) 1));
        i53.A(hc3Var, null, null, new sbe((byte) 15, ja3Var, (Object) this, (Object) gw0Var), 3);
    }

    @Override // defpackage.a25
    public final Object b(abg abgVar, w15 w15Var) {
        c5f c5fVar = (c5f) this.l.getValue();
        this.m.getClass();
        nlf nlfVar = new nlf(abgVar.b);
        bm2 bm2Var = c5fVar.a;
        return bm2Var.e(qo6.c, "oauth2/token", new njc(nlfVar, (byte) 27), new s69(bm2Var, (byte) 17), w15Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.a25
    public final Object f(ja3 ja3Var) {
        opf opfVar;
        if (ja3Var instanceof opf) {
            opfVar = (opf) ja3Var;
            int i = opfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                opfVar.x = i - Integer.MIN_VALUE;
            } else {
                opfVar = new opf(this, (la3) ja3Var);
            }
        } else {
            opfVar = new opf(this, (la3) ja3Var);
        }
        Object objG = opfVar.v;
        int i2 = opfVar.x;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objG);
            opfVar.x = 1;
            objG = g(opfVar);
            if (objG != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objG);
                return null;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objG);
        if (objG != null) {
            opfVar.x = 2;
            if (d("Simkl rejected the stored token and there is nothing to refresh with", opfVar) == obj) {
                return obj;
            }
        }
        return null;
    }

    @Override // defpackage.a25
    public final Object g(ja3 ja3Var) {
        return bf3.v(this.k.s, ja3Var);
    }

    @Override // defpackage.a25
    public final Object h(la3 la3Var) {
        return bf3.v(this.k.v, la3Var);
    }

    @Override // defpackage.a25
    public final Object p(z15 z15Var) {
        Object objA = this.k.a(z15Var);
        return objA == jc3.q ? objA : woi.a;
    }

    @Override // defpackage.a25
    public final Object q(String str, String str2, long j, y15 y15Var) {
        Object objH = this.k.h(str, str2, j, y15Var);
        return objH == jc3.q ? objH : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r(la3 la3Var) {
        mpf mpfVar;
        if (la3Var instanceof mpf) {
            mpfVar = (mpf) la3Var;
            int i = mpfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mpfVar.x = i - Integer.MIN_VALUE;
            } else {
                mpfVar = new mpf(this, la3Var);
            }
        } else {
            mpfVar = new mpf(this, la3Var);
        }
        Object objG = mpfVar.v;
        int i2 = mpfVar.x;
        if (i2 == 0) {
            d26.N(objG);
            mpfVar.x = 1;
            objG = g(mpfVar);
            Object obj = jc3.q;
            if (objG == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objG);
        }
        return Boolean.valueOf(h8e.M((String) objG));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0046, code lost:
    
        if (u(r0) == r4) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object s(defpackage.la3 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.npf
            if (r0 == 0) goto L13
            r0 = r6
            npf r0 = (defpackage.npf) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            npf r0 = new npf
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.d26.N(r6)
            goto L49
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L31:
            defpackage.d26.N(r6)
            goto L40
        L35:
            defpackage.d26.N(r6)
            r0.x = r3
            java.lang.Object r6 = r5.e(r0)
            if (r6 == r4) goto L48
        L40:
            r0.x = r2
            java.lang.Object r5 = r5.u(r0)
            if (r5 != r4) goto L49
        L48:
            return r4
        L49:
            woi r5 = defpackage.woi.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rpf.s(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(la3 la3Var) {
        ppf ppfVar;
        if (la3Var instanceof ppf) {
            ppfVar = (ppf) la3Var;
            int i = ppfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ppfVar.x = i - Integer.MIN_VALUE;
            } else {
                ppfVar = new ppf(this, la3Var);
            }
        } else {
            ppfVar = new ppf(this, la3Var);
        }
        Object objH = ppfVar.v;
        int i2 = ppfVar.x;
        if (i2 == 0) {
            d26.N(objH);
            ppfVar.x = 1;
            objH = h(ppfVar);
            Object obj = jc3.q;
            if (objH == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objH);
        }
        abg abgVar = (abg) objH;
        if (abgVar != null) {
            return abgVar.b;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(la3 la3Var) {
        qpf qpfVar;
        if (la3Var instanceof qpf) {
            qpfVar = (qpf) la3Var;
            int i = qpfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qpfVar.x = i - Integer.MIN_VALUE;
            } else {
                qpfVar = new qpf(this, la3Var);
            }
        } else {
            qpfVar = new qpf(this, la3Var);
        }
        Object objG = qpfVar.v;
        int i2 = qpfVar.x;
        woi woiVar = woi.a;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objG);
            qpfVar.x = 1;
            objG = g(qpfVar);
            if (objG != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objG);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objG);
        String str = (String) objG;
        if (str != null && !h8e.M(str)) {
            qpfVar.x = 2;
            if (d("Retiring the Simkl AUTH V1 grant; the user signs in again on V2", qpfVar) == obj) {
                return obj;
            }
        }
        return woiVar;
    }
}
