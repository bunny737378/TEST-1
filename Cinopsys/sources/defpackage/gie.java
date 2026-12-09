package defpackage;

import com.cinopsys.movieshows.data.worker.DriveBackupWorker;

/* JADX INFO: loaded from: classes2.dex */
public final class gie extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ kie y;
    public final /* synthetic */ pfe z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gie(kie kieVar, pfe pfeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = kieVar;
        this.z = pfeVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                break;
            case 14:
                break;
            case 15:
                break;
            case 16:
                break;
        }
        return ((gie) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new gie(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new gie(this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new gie(this.y, this.z, ja3Var, (byte) 2);
            case 3:
                return new gie(this.y, this.z, ja3Var, (byte) 3);
            case 4:
                return new gie(this.y, this.z, ja3Var, (byte) 4);
            case 5:
                return new gie(this.y, this.z, ja3Var, (byte) 5);
            case 6:
                return new gie(this.y, this.z, ja3Var, (byte) 6);
            case 7:
                return new gie(this.y, this.z, ja3Var, (byte) 7);
            case 8:
                return new gie(this.y, this.z, ja3Var, (byte) 8);
            case 9:
                return new gie(this.y, this.z, ja3Var, (byte) 9);
            case 10:
                return new gie(this.y, this.z, ja3Var, (byte) 10);
            case 11:
                return new gie(this.y, this.z, ja3Var, (byte) 11);
            case 12:
                return new gie(this.y, this.z, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new gie(this.y, this.z, ja3Var, (byte) 13);
            case 14:
                return new gie(this.y, this.z, ja3Var, (byte) 14);
            case 15:
                return new gie(this.y, this.z, ja3Var, (byte) 15);
            case 16:
                return new gie(this.y, this.z, ja3Var, (byte) 16);
            default:
                return new gie(this.y, this.z, ja3Var, (byte) 17);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        pfe pfeVar = this.z;
        jc3 jc3Var = jc3.q;
        kie kieVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ca1 ca1Var = kieVar.p;
                boolean z2 = ((bfe) pfeVar).a;
                this.x = true;
                return ca1Var.c(z2, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ca1 ca1Var2 = kieVar.p;
                boolean z4 = ((cfe) pfeVar).a;
                this.x = true;
                return ca1Var2.d(z4, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ca1 ca1Var3 = kieVar.p;
                boolean z6 = ((afe) pfeVar).a;
                this.x = true;
                return ca1Var3.b(z6, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ca1 ca1Var4 = kieVar.p;
                boolean z8 = ((efe) pfeVar).a;
                this.x = true;
                return ca1Var4.f(z8, this) == jc3Var ? jc3Var : woiVar;
            case 4:
                boolean z9 = this.x;
                if (z9) {
                    if (z9) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ca1 ca1Var5 = kieVar.p;
                boolean z10 = ((dfe) pfeVar).a;
                this.x = true;
                return ca1Var5.e(z10, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                boolean z11 = this.x;
                if (z11) {
                    if (z11) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                p57 p57Var = kieVar.J;
                boolean z12 = ((ife) pfeVar).a;
                this.x = true;
                return p57Var.d(z12, this) == jc3Var ? jc3Var : woiVar;
            case 6:
                boolean z13 = this.x;
                if (z13) {
                    if (z13) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                q6c q6cVar = kieVar.K;
                boolean z14 = ((aee) pfeVar).a;
                this.x = true;
                return q6cVar.s(z14, this) == jc3Var ? jc3Var : woiVar;
            case 7:
                boolean z15 = this.x;
                if (z15) {
                    if (z15) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                p57 p57Var2 = kieVar.J;
                boolean z16 = ((uee) pfeVar).a;
                this.x = true;
                return p57Var2.a(z16, this) == jc3Var ? jc3Var : woiVar;
            case 8:
                boolean z17 = this.x;
                if (z17) {
                    if (z17) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                p57 p57Var3 = kieVar.J;
                boolean z18 = ((vee) pfeVar).a;
                this.x = true;
                return p57Var3.b(z18, this) == jc3Var ? jc3Var : woiVar;
            case 9:
                boolean z19 = this.x;
                if (z19) {
                    if (z19) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                p57 p57Var4 = kieVar.J;
                boolean z20 = ((wee) pfeVar).a;
                this.x = true;
                return p57Var4.c(z20, this) == jc3Var ? jc3Var : woiVar;
            case 10:
                boolean z21 = this.x;
                if (!z21) {
                    d26.N(obj);
                    l7h l7hVar = kieVar.f;
                    q6h q6hVar = ((jfe) pfeVar).a;
                    this.x = true;
                    if (l7hVar.h(q6hVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z21) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kieVar.c0.a();
                return woiVar;
            case 11:
                boolean z22 = this.x;
                if (!z22) {
                    d26.N(obj);
                    n61 n61Var = kieVar.O;
                    i41 i41Var = ((yde) pfeVar).a;
                    this.x = true;
                    if (n61Var.g(i41Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z22) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                fck fckVar = kieVar.f0;
                i41 i41Var2 = ((yde) pfeVar).a;
                fckVar.getClass();
                ef8 ef8Var = DriveBackupWorker.j;
                ae0.o(fckVar.a, i41Var2, x05.t);
                return woiVar;
            case 12:
                boolean z23 = this.x;
                if (z23) {
                    if (z23) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                n61 n61Var2 = kieVar.O;
                String string = ((gde) pfeVar).a.toString();
                this.x = true;
                return n61Var2.m(string, this) == jc3Var ? jc3Var : woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z24 = this.x;
                if (!z24) {
                    d26.N(obj);
                    l7h l7hVar2 = kieVar.f;
                    i4 i4Var = ((pde) pfeVar).a;
                    this.x = true;
                    if (l7hVar2.c(i4Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z24) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kieVar.c0.a();
                return woiVar;
            case 14:
                boolean z25 = this.x;
                if (z25) {
                    if (z25) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l98 l98Var = kieVar.N;
                boolean z26 = ((pee) pfeVar).a;
                this.x = true;
                return l98Var.c(z26, this) == jc3Var ? jc3Var : woiVar;
            case 15:
                boolean z27 = this.x;
                if (z27) {
                    if (z27) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l98 l98Var2 = kieVar.N;
                i41 i41Var3 = ((qee) pfeVar).a;
                this.x = true;
                return l98Var2.d(i41Var3, this) == jc3Var ? jc3Var : woiVar;
            case 16:
                boolean z28 = this.x;
                if (!z28) {
                    d26.N(obj);
                    l7h l7hVar3 = kieVar.f;
                    boolean z29 = ((ode) pfeVar).a;
                    this.x = true;
                    if (l7hVar3.b(z29, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z28) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kieVar.c0.a();
                return woiVar;
            default:
                boolean z30 = this.x;
                if (!z30) {
                    d26.N(obj);
                    l7h l7hVar4 = kieVar.f;
                    yee yeeVar = (yee) pfeVar;
                    wv0 wv0Var = yeeVar.a;
                    i4 i4Var2 = yeeVar.b;
                    this.x = true;
                    if (l7hVar4.g(wv0Var, i4Var2, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z30) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kieVar.c0.a();
                return woiVar;
        }
    }
}
