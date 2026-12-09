package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class re1 implements c0h {
    public final cz2 a;
    public final r4a b = new r4a();
    public final f4b c = tl8.B(null);

    public re1(cz2 cz2Var) {
        this.a = cz2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.c0h
    public final Object a(qzg qzgVar, la3 la3Var) {
        qe1 qe1Var;
        if (la3Var instanceof qe1) {
            qe1Var = (qe1) la3Var;
            int i = qe1Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qe1Var.x = i - Integer.MIN_VALUE;
            } else {
                qe1Var = new qe1(this, la3Var);
            }
        } else {
            qe1Var = new qe1(this, la3Var);
        }
        Object obj = qe1Var.v;
        int i2 = qe1Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            c8 c8Var = new c8((byte) 6, ja3Var, this, new pe1(qzgVar));
            qe1Var.x = 1;
            Object objA = this.b.a(k4a.q, c8Var, qe1Var);
            jc3 jc3Var = jc3.q;
            if (objA == jc3Var) {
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

    public final void b(final et5 et5Var, uu5 uu5Var, final int i) {
        final et5 et5Var2;
        uu5 uu5Var2;
        uu5Var.k0(723898654);
        int i2 = (uu5Var.g(this) ? 32 : 16) | i;
        final byte b = 0;
        final byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            pe1 pe1Var = (pe1) this.c.getValue();
            if (pe1Var == null) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5(this, et5Var, i, b) { // from class: oe1
                        public final /* synthetic */ byte q;
                        public final /* synthetic */ re1 t;
                        public final /* synthetic */ et5 u;

                        {
                            this.q = b;
                            this.t = this;
                        }

                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b3 = this.q;
                            woi woiVar = woi.a;
                            et5 et5Var3 = this.u;
                            re1 re1Var = this.t;
                            uu5 uu5Var3 = (uu5) obj;
                            ((Integer) obj2).getClass();
                            switch (b3) {
                                case 0:
                                    re1Var.b(et5Var3, uu5Var3, nal.K(7));
                                    break;
                                default:
                                    re1Var.b(et5Var3, uu5Var3, nal.K(7));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    return;
                }
                return;
            }
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            this.a.q(pe1Var, pe1Var.a, et5Var2, uu5Var2, 384);
        } else {
            et5Var2 = et5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW2 = uu5Var2.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new ut5(this, et5Var2, i, b2) { // from class: oe1
                public final /* synthetic */ byte q;
                public final /* synthetic */ re1 t;
                public final /* synthetic */ et5 u;

                {
                    this.q = b2;
                    this.t = this;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = this.q;
                    woi woiVar = woi.a;
                    et5 et5Var3 = this.u;
                    re1 re1Var = this.t;
                    uu5 uu5Var3 = (uu5) obj;
                    ((Integer) obj2).getClass();
                    switch (b3) {
                        case 0:
                            re1Var.b(et5Var3, uu5Var3, nal.K(7));
                            break;
                        default:
                            re1Var.b(et5Var3, uu5Var3, nal.K(7));
                            break;
                    }
                    return woiVar;
                }
            };
        }
    }
}
