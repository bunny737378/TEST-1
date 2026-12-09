package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fie extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ kie y;
    public final /* synthetic */ pfe z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fie(kie kieVar, pfe pfeVar, ja3 ja3Var, byte b) {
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
            case 17:
                break;
            case 18:
                break;
            case 19:
                break;
            case 20:
                break;
            case 21:
                break;
            case 22:
                break;
            case 23:
                break;
            case 24:
                break;
            case 25:
                break;
            case 26:
                break;
            case 27:
                break;
            case 28:
                break;
        }
        return ((fie) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new fie(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new fie(this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new fie(this.y, this.z, ja3Var, (byte) 2);
            case 3:
                return new fie(this.y, this.z, ja3Var, (byte) 3);
            case 4:
                return new fie(this.y, this.z, ja3Var, (byte) 4);
            case 5:
                return new fie(this.y, this.z, ja3Var, (byte) 5);
            case 6:
                return new fie(this.y, this.z, ja3Var, (byte) 6);
            case 7:
                return new fie(this.y, this.z, ja3Var, (byte) 7);
            case 8:
                return new fie(this.y, this.z, ja3Var, (byte) 8);
            case 9:
                return new fie(this.y, this.z, ja3Var, (byte) 9);
            case 10:
                return new fie(this.y, this.z, ja3Var, (byte) 10);
            case 11:
                return new fie(this.y, this.z, ja3Var, (byte) 11);
            case 12:
                return new fie(this.y, this.z, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new fie(this.y, this.z, ja3Var, (byte) 13);
            case 14:
                return new fie(this.y, this.z, ja3Var, (byte) 14);
            case 15:
                return new fie(this.y, this.z, ja3Var, (byte) 15);
            case 16:
                return new fie(this.y, this.z, ja3Var, (byte) 16);
            case 17:
                return new fie(this.y, this.z, ja3Var, (byte) 17);
            case 18:
                return new fie(this.y, this.z, ja3Var, (byte) 18);
            case 19:
                return new fie(this.y, this.z, ja3Var, (byte) 19);
            case 20:
                return new fie(this.y, this.z, ja3Var, (byte) 20);
            case 21:
                return new fie(this.y, this.z, ja3Var, (byte) 21);
            case 22:
                return new fie(this.y, this.z, ja3Var, (byte) 22);
            case 23:
                return new fie(this.y, this.z, ja3Var, (byte) 23);
            case 24:
                return new fie(this.y, this.z, ja3Var, (byte) 24);
            case 25:
                return new fie(this.y, this.z, ja3Var, (byte) 25);
            case 26:
                return new fie(this.y, this.z, ja3Var, (byte) 26);
            case 27:
                return new fie(this.y, this.z, ja3Var, (byte) 27);
            case 28:
                return new fie(this.y, this.z, ja3Var, (byte) 28);
            default:
                return new fie(this.y, this.z, ja3Var, (byte) 29);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        pfe pfeVar = this.z;
        kie kieVar = this.y;
        jc3 jc3Var = jc3.q;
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
                l7h l7hVar = kieVar.f;
                boolean z2 = ((zde) pfeVar).a;
                this.x = true;
                return l7hVar.d(z2, this) == jc3Var ? jc3Var : woiVar;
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
                l7h l7hVar2 = kieVar.f;
                j7a j7aVar = ((see) pfeVar).a;
                this.x = true;
                return l7hVar2.f(j7aVar, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    hg7 hg7Var = kieVar.i;
                    kb0 kb0Var = ((sde) pfeVar).a;
                    d31 d31Var = new d31(kieVar, null, (byte) 8);
                    this.x = true;
                    if (hg7Var.b(kb0Var, d31Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                akd akdVar = kieVar.e0;
                kb0 kb0Var2 = ((sde) pfeVar).a;
                akdVar.getClass();
                pp6.y(kb0Var2);
                kieVar.c0.a();
                return woiVar;
            case 3:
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
                wv0 wv0Var = kieVar.b;
                zsg zsgVar = kieVar.l;
                boolean z6 = ((nee) pfeVar).a;
                this.x = true;
                return zsgVar.f0(wv0Var, z6, this) == jc3Var ? jc3Var : woiVar;
            case 4:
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
                zsg zsgVar2 = kieVar.l;
                tl9 tl9Var = ((ree) pfeVar).a;
                this.x = true;
                return zsgVar2.i0(tl9Var, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zsg zsgVar3 = kieVar.l;
                ws3 ws3Var = ((vde) pfeVar).a;
                this.x = true;
                return zsgVar3.Y(ws3Var, this) == jc3Var ? jc3Var : woiVar;
            case 6:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    l0f l0fVar = kieVar.e;
                    boolean z10 = ((mee) pfeVar).a;
                    this.x = true;
                    if (l0fVar.d(z10, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kieVar.c0.a();
                return woiVar;
            case 7:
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
                zj zjVar = kieVar.h;
                boolean z12 = ((oee) pfeVar).a;
                this.x = true;
                return zjVar.e(z12, this) == jc3Var ? jc3Var : woiVar;
            case 8:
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
                zsg zsgVar4 = kieVar.l;
                boolean z14 = ((kfe) pfeVar).a;
                this.x = true;
                return zsgVar4.v0(z14, this) == jc3Var ? jc3Var : woiVar;
            case 9:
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
                z6a z6aVar = kieVar.n;
                lw3 lw3Var = ((wde) pfeVar).a;
                this.x = true;
                return z6aVar.a(lw3Var, this) == jc3Var ? jc3Var : woiVar;
            case 10:
                boolean z16 = this.x;
                if (z16) {
                    if (z16) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                z6a z6aVar2 = kieVar.n;
                mx3 mx3Var = ((xde) pfeVar).a;
                this.x = true;
                return z6aVar2.b(mx3Var, this) == jc3Var ? jc3Var : woiVar;
            case 11:
                boolean z17 = this.x;
                if (!z17) {
                    d26.N(obj);
                    csb csbVar = kieVar.m;
                    boolean z18 = ((ude) pfeVar).a;
                    this.x = true;
                    if (csbVar.c(z18, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z17) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kieVar.E.a(((ude) pfeVar).a);
                return woiVar;
            case 12:
                boolean z19 = this.x;
                if (!z19) {
                    d26.N(obj);
                    csb csbVar2 = kieVar.m;
                    boolean z20 = ((qde) pfeVar).a;
                    this.x = true;
                    if (csbVar2.b(z20, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z19) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ce5 ce5Var = kieVar.E;
                boolean z21 = ((qde) pfeVar).a;
                uyk uykVar = ce5Var.b.a;
                Boolean boolValueOf = Boolean.valueOf(z21);
                uykVar.getClass();
                uykVar.c(new hxk(uykVar, boolValueOf));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z22 = this.x;
                if (z22) {
                    if (z22) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var = kieVar.o;
                boolean z23 = ((fee) pfeVar).a;
                this.x = true;
                return yb4Var.e(z23, this) == jc3Var ? jc3Var : woiVar;
            case 14:
                boolean z24 = this.x;
                if (z24) {
                    if (z24) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var2 = kieVar.o;
                boolean z25 = ((gee) pfeVar).a;
                this.x = true;
                return yb4Var2.f(z25, this) == jc3Var ? jc3Var : woiVar;
            case 15:
                boolean z26 = this.x;
                if (z26) {
                    if (z26) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var3 = kieVar.o;
                boolean z27 = ((eee) pfeVar).a;
                this.x = true;
                return yb4Var3.d(z27, this) == jc3Var ? jc3Var : woiVar;
            case 16:
                boolean z28 = this.x;
                if (z28) {
                    if (z28) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var4 = kieVar.o;
                boolean z29 = ((iee) pfeVar).a;
                this.x = true;
                return yb4Var4.h(z29, this) == jc3Var ? jc3Var : woiVar;
            case 17:
                boolean z30 = this.x;
                if (!z30) {
                    d26.N(obj);
                    l0f l0fVar2 = kieVar.e;
                    v30 v30Var = ((rde) pfeVar).a;
                    this.x = true;
                    if (l0fVar2.a(v30Var, this) == jc3Var) {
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
            case 18:
                boolean z31 = this.x;
                if (z31) {
                    if (z31) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var5 = kieVar.o;
                boolean z32 = ((hee) pfeVar).a;
                this.x = true;
                return yb4Var5.g(z32, this) == jc3Var ? jc3Var : woiVar;
            case 19:
                boolean z33 = this.x;
                if (z33) {
                    if (z33) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var6 = kieVar.o;
                boolean z34 = ((kee) pfeVar).a;
                this.x = true;
                return yb4Var6.j(z34, this) == jc3Var ? jc3Var : woiVar;
            case 20:
                boolean z35 = this.x;
                if (z35) {
                    if (z35) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var7 = kieVar.o;
                boolean z36 = ((lee) pfeVar).a;
                this.x = true;
                return yb4Var7.k(z36, this) == jc3Var ? jc3Var : woiVar;
            case 21:
                boolean z37 = this.x;
                if (z37) {
                    if (z37) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var8 = kieVar.o;
                boolean z38 = ((jee) pfeVar).a;
                this.x = true;
                return yb4Var8.i(z38, this) == jc3Var ? jc3Var : woiVar;
            case 22:
                boolean z39 = this.x;
                if (z39) {
                    if (z39) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var9 = kieVar.o;
                boolean z40 = ((cee) pfeVar).a;
                this.x = true;
                return yb4Var9.b(z40, this) == jc3Var ? jc3Var : woiVar;
            case 23:
                boolean z41 = this.x;
                if (z41) {
                    if (z41) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var10 = kieVar.o;
                boolean z42 = ((dee) pfeVar).a;
                this.x = true;
                return yb4Var10.c(z42, this) == jc3Var ? jc3Var : woiVar;
            case 24:
                boolean z43 = this.x;
                if (z43) {
                    if (z43) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yb4 yb4Var11 = kieVar.o;
                boolean z44 = ((bee) pfeVar).a;
                this.x = true;
                return yb4Var11.a(z44, this) == jc3Var ? jc3Var : woiVar;
            case 25:
                boolean z45 = this.x;
                if (z45) {
                    if (z45) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ca1 ca1Var = kieVar.p;
                boolean z46 = ((hfe) pfeVar).a;
                this.x = true;
                return ca1Var.i(z46, this) == jc3Var ? jc3Var : woiVar;
            case 26:
                boolean z47 = this.x;
                if (z47) {
                    if (z47) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ca1 ca1Var2 = kieVar.p;
                boolean z48 = ((gfe) pfeVar).a;
                this.x = true;
                return ca1Var2.h(z48, this) == jc3Var ? jc3Var : woiVar;
            case 27:
                boolean z49 = this.x;
                if (z49) {
                    if (z49) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ca1 ca1Var3 = kieVar.p;
                boolean z50 = ((ffe) pfeVar).a;
                this.x = true;
                return ca1Var3.g(z50, this) == jc3Var ? jc3Var : woiVar;
            case 28:
                boolean z51 = this.x;
                if (!z51) {
                    d26.N(obj);
                    q6c q6cVar = kieVar.K;
                    v4c v4cVar = ((tee) pfeVar).a;
                    this.x = true;
                    if (q6cVar.F(v4cVar, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z51) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                kieVar.c0.b();
                return woiVar;
            default:
                boolean z52 = this.x;
                if (z52) {
                    if (z52) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ca1 ca1Var4 = kieVar.p;
                boolean z53 = ((zee) pfeVar).a;
                this.x = true;
                return ca1Var4.a(z53, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
