package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s00 extends vh7 {
    public jgi G;
    public e4a H;
    public t00 I;
    public lib J;
    public lib K;
    public final r00 N;
    public final r00 O;
    public long L = 0;
    public long M = 0;
    public long P = -9223372034707292160L;

    /* JADX WARN: Type inference failed for: r1v2, types: [r00] */
    /* JADX WARN: Type inference failed for: r1v3, types: [r00] */
    public s00(jgi jgiVar, e4a e4aVar, t00 t00Var) {
        this.G = jgiVar;
        this.H = e4aVar;
        this.I = t00Var;
        final byte b = 0;
        this.N = new gt5(this) { // from class: r00
            public final /* synthetic */ s00 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b2 = b;
                woi woiVar = woi.a;
                s00 s00Var = this.t;
                kib kibVar = (kib) obj;
                switch (b2) {
                    case 0:
                        lib libVar = s00Var.J;
                        libVar.getClass();
                        long j = s00Var.L;
                        rg1 rg1Var = s00Var.I.b;
                        int i = libVar.q;
                        kib.k(kibVar, libVar, rg1Var.a((((long) libVar.t) & 4294967295L) | (((long) i) << 32), j, eh7.q));
                        break;
                    default:
                        lib libVar2 = s00Var.K;
                        libVar2.getClass();
                        long j2 = s00Var.M;
                        rg1 rg1Var2 = s00Var.I.b;
                        int i2 = libVar2.q;
                        kib.k(kibVar, libVar2, rg1Var2.a((((long) libVar2.t) & 4294967295L) | (((long) i2) << 32), j2, eh7.q));
                        break;
                }
                return woiVar;
            }
        };
        final byte b2 = 1;
        this.O = new gt5(this) { // from class: r00
            public final /* synthetic */ s00 t;

            {
                this.t = this;
            }

            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b3 = b2;
                woi woiVar = woi.a;
                s00 s00Var = this.t;
                kib kibVar = (kib) obj;
                switch (b3) {
                    case 0:
                        lib libVar = s00Var.J;
                        libVar.getClass();
                        long j = s00Var.L;
                        rg1 rg1Var = s00Var.I.b;
                        int i = libVar.q;
                        kib.k(kibVar, libVar, rg1Var.a((((long) libVar.t) & 4294967295L) | (((long) i) << 32), j, eh7.q));
                        break;
                    default:
                        lib libVar2 = s00Var.K;
                        libVar2.getClass();
                        long j2 = s00Var.M;
                        rg1 rg1Var2 = s00Var.I.b;
                        int i2 = libVar2.q;
                        kib.k(kibVar, libVar2, rg1Var2.a((((long) libVar2.t) & 4294967295L) | (((long) i2) << 32), j2, eh7.q));
                        break;
                }
                return woiVar;
            }
        };
    }

    @Override // defpackage.qh7
    public final xa9 c(ab9 ab9Var, sa9 sa9Var, long j) {
        long j2;
        lib libVarI = sa9Var.I(j);
        if (ab9Var.u0()) {
            j2 = (((long) libVarI.q) << 32) | (((long) libVarI.t) & 4294967295L);
        } else {
            jgi jgiVar = this.G;
            int i = libVarI.q;
            if (jgiVar == null) {
                j2 = (((long) i) << 32) | (((long) libVarI.t) & 4294967295L);
                this.P = j2;
            } else {
                final long j3 = (((long) i) << 32) | (((long) libVarI.t) & 4294967295L);
                final byte b = 0;
                final byte b2 = 1;
                igi igiVarA = jgiVar.a(new gt5(this) { // from class: q00
                    public final /* synthetic */ s00 t;

                    {
                        this.t = this;
                    }

                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        id5 id5Var;
                        byte b3 = b;
                        long j4 = 0;
                        long j5 = j3;
                        s00 s00Var = this.t;
                        switch (b3) {
                            case 0:
                                lgi lgiVar = (lgi) obj;
                                if (!e77.i(lgiVar.b(), s00Var.I.b())) {
                                    d5g d5gVar = (d5g) s00Var.I.d.g(lgiVar.b());
                                    j5 = d5gVar != null ? ((a57) d5gVar.getValue()).a : 0L;
                                } else if (!a57.b(s00Var.P, -9223372034707292160L)) {
                                    j5 = s00Var.P;
                                }
                                d5g d5gVar2 = (d5g) s00Var.I.d.g(lgiVar.d());
                                j4 = d5gVar2 != null ? ((a57) d5gVar2.getValue()).a : 0L;
                                auf aufVar = (auf) s00Var.H.getValue();
                                return (aufVar == null || (id5Var = (id5) aufVar.b.p(new a57(j5), new a57(j4))) == null) ? d00.a() : id5Var;
                            default:
                                if (e77.i(obj, s00Var.I.b())) {
                                    j4 = a57.b(s00Var.P, -9223372034707292160L) ? j5 : s00Var.P;
                                } else {
                                    d5g d5gVar3 = (d5g) s00Var.I.d.g(obj);
                                    if (d5gVar3 != null) {
                                        j4 = ((a57) d5gVar3.getValue()).a;
                                    }
                                }
                                return new a57(j4);
                        }
                    }
                }, new gt5(this) { // from class: q00
                    public final /* synthetic */ s00 t;

                    {
                        this.t = this;
                    }

                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        id5 id5Var;
                        byte b3 = b2;
                        long j4 = 0;
                        long j5 = j3;
                        s00 s00Var = this.t;
                        switch (b3) {
                            case 0:
                                lgi lgiVar = (lgi) obj;
                                if (!e77.i(lgiVar.b(), s00Var.I.b())) {
                                    d5g d5gVar = (d5g) s00Var.I.d.g(lgiVar.b());
                                    j5 = d5gVar != null ? ((a57) d5gVar.getValue()).a : 0L;
                                } else if (!a57.b(s00Var.P, -9223372034707292160L)) {
                                    j5 = s00Var.P;
                                }
                                d5g d5gVar2 = (d5g) s00Var.I.d.g(lgiVar.d());
                                j4 = d5gVar2 != null ? ((a57) d5gVar2.getValue()).a : 0L;
                                auf aufVar = (auf) s00Var.H.getValue();
                                return (aufVar == null || (id5Var = (id5) aufVar.b.p(new a57(j5), new a57(j4))) == null) ? d00.a() : id5Var;
                            default:
                                if (e77.i(obj, s00Var.I.b())) {
                                    j4 = a57.b(s00Var.P, -9223372034707292160L) ? j5 : s00Var.P;
                                } else {
                                    d5g d5gVar3 = (d5g) s00Var.I.d.g(obj);
                                    if (d5gVar3 != null) {
                                        j4 = ((a57) d5gVar3.getValue()).a;
                                    }
                                }
                                return new a57(j4);
                        }
                    }
                });
                j2 = ((a57) igiVarA.getValue()).a;
                this.P = ((a57) igiVarA.getValue()).a;
            }
        }
        boolean zU0 = ab9Var.u0();
        np4 np4Var = np4.q;
        if (zU0) {
            this.J = libVarI;
            this.L = j2;
            return ab9Var.a0((int) (j2 >> 32), (int) (j2 & 4294967295L), np4Var, this.N);
        }
        this.K = libVarI;
        this.M = j2;
        return ab9Var.a0((int) (j2 >> 32), (int) (j2 & 4294967295L), np4Var, this.O);
    }

    @Override // defpackage.rr9
    public final void n1() {
        this.P = -9223372034707292160L;
    }
}
