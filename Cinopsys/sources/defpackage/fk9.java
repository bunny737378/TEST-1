package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fk9 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ fk9(boolean z, f4a f4aVar, et5 et5Var, ngi ngiVar, ngi ngiVar2) {
        this.q = (byte) 0;
        this.t = z;
        this.u = f4aVar;
        this.v = et5Var;
        this.w = ngiVar;
        this.x = ngiVar2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj2 = this.x;
        Object obj3 = this.w;
        boolean z = this.t;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                f4b f4bVar = ((f4a) obj5).u;
                et5 et5Var = (et5) obj4;
                ngi ngiVar = (ngi) obj3;
                ngi ngiVar2 = (ngi) obj2;
                xcd xcdVar = (xcd) obj;
                float fFloatValue = 0.8f;
                float fFloatValue2 = 1.0f;
                xcdVar.o(z ? ((Boolean) f4bVar.getValue()).booleanValue() ? 1.0f : 0.8f : ((Number) ngiVar.B.getValue()).floatValue());
                if (!z) {
                    fFloatValue = ((Number) ngiVar.B.getValue()).floatValue();
                } else if (((Boolean) f4bVar.getValue()).booleanValue()) {
                    fFloatValue = 1.0f;
                }
                xcdVar.p(fFloatValue);
                if (!z) {
                    fFloatValue2 = ((Number) ngiVar2.B.getValue()).floatValue();
                } else if (!((Boolean) f4bVar.getValue()).booleanValue()) {
                    fFloatValue2 = 0.0f;
                }
                xcdVar.c(fFloatValue2);
                xcdVar.v(((yfi) et5Var.b()).a);
                break;
            case 1:
                eq7 eq7Var = (eq7) obj5;
                ck5 ck5Var = (ck5) obj4;
                z2h z2hVar = (z2h) obj3;
                ana anaVar = (ana) obj2;
                rma rmaVar = (rma) obj;
                if (eq7Var.c()) {
                    e1g e1gVar = eq7Var.c;
                    if (e1gVar != null) {
                        ((e04) e1gVar).b();
                    }
                } else {
                    ck5.b(ck5Var);
                }
                if (eq7Var.c() && z) {
                    if (eq7Var.b() == c76.t) {
                        z2hVar.d(rmaVar);
                    } else {
                        v4h v4hVarE = eq7Var.e();
                        if (v4hVarE != null) {
                            long j = rmaVar.a;
                            oj8 oj8Var = eq7Var.d;
                            ya3 ya3Var = eq7Var.v;
                            int iA = anaVar.a(v4hVarE.b(j, true));
                            ya3Var.j(c4h.a((c4h) oj8Var.t, null, ual.c(iA, iA), 5));
                            if (eq7Var.a.a.t.length() > 0) {
                                eq7Var.k.setValue(c76.u);
                            }
                        }
                    }
                }
                break;
            default:
                s3h s3hVar = (s3h) obj4;
                long jA = l7e.a(s3hVar.p(z));
                ((n1d) obj5).q = jA;
                s3hVar.C((y66) obj3, jA);
                ((n1d) obj2).q = 0L;
                s3hVar.v = -1;
                break;
        }
        return woiVar;
    }

    public /* synthetic */ fk9(Object obj, Object obj2, boolean z, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
        this.w = obj3;
        this.x = obj4;
    }
}
