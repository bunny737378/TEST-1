package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class v2h extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v2h(Object obj, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = obj;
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
        }
        return ((v2h) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        Object obj2 = this.y;
        switch (b) {
            case 0:
                return new v2h((z2h) obj2, ja3Var, (byte) 0);
            case 1:
                return new v2h((xv7) obj2, ja3Var, (byte) 1);
            case 2:
                return new v2h((sv2) obj2, ja3Var, (byte) 2);
            case 3:
                return new v2h((n8h) obj2, ja3Var, (byte) 3);
            case 4:
                return new v2h((s8h) obj2, ja3Var, (byte) 4);
            case 5:
                return new v2h((jhh) obj2, ja3Var, (byte) 5);
            case 6:
                return new v2h((d31) obj2, ja3Var, (byte) 6);
            case 7:
                return new v2h((mpi) obj2, ja3Var, (byte) 7);
            default:
                return new v2h((x7k) obj2, ja3Var, (byte) 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        fi2 fi2Var;
        byte b = this.w;
        woi woiVar = woi.a;
        Object obj2 = this.y;
        jc3 jc3Var = jc3.q;
        b40 b40Var = 0;
        b40Var = 0;
        switch (b) {
            case 0:
                z2h z2hVar = (z2h) obj2;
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
                if (!h5h.d(z2hVar.l().b) && z2hVar.h()) {
                    b40 b40VarR = h7e.R(z2hVar.l());
                    b40 b40VarV = h7e.V(z2hVar.l(), z2hVar.l().a.t.length());
                    b40 b40VarU = h7e.U(z2hVar.l(), z2hVar.l().a.t.length());
                    z30 z30Var = new z30(b40VarV);
                    z30Var.c(b40VarU);
                    b40 b40VarJ = z30Var.j();
                    int iG = h5h.g(z2hVar.l().b);
                    z2hVar.c.j(z2h.b(b40VarJ, ual.c(iG, iG)));
                    z2hVar.r(c76.q);
                    z2hVar.a.e = true;
                    b40Var = b40VarR;
                }
                if (b40Var == 0 || (fi2Var = z2hVar.g) == null) {
                    return woiVar;
                }
                di2 di2VarH0 = sy1.h0(b40Var);
                this.x = true;
                ((ls) fi2Var).a(di2VarH0);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                xv7 xv7Var = (xv7) obj2;
                this.x = true;
                xv7Var.getClass();
                roe.n(xv7Var.a.a, new ly0((Object) new p3a(), (Object) xv7Var, (byte) 16), this);
                return jc3Var;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return ((sv2) obj2).C(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                n8h n8hVar = (n8h) obj2;
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                m1d m1dVar = new m1d();
                roe roeVar = n8hVar.G.a;
                eld eldVar = new eld(m1dVar, n8hVar, (byte) 11);
                this.x = true;
                roe.n(roeVar, eldVar, this);
                return jc3Var;
            case 4:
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
                yz yzVar = ((s8h) obj2).c;
                Float f = new Float(1.0f);
                x3g x3gVarE0 = ayc.e0(1.0f, 1000.0f, null, 4);
                this.x = true;
                return yz.a(yzVar, f, x3gVarE0, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            case 5:
                jhh jhhVar = (jhh) obj2;
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(2000L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                jhhVar.q.set(false);
                w7 w7Var = jhhVar.p;
                Set setA0 = ual.a0(u8.v);
                Set set = w7.o;
                w7Var.g(k9.u, l9.q, setA0, null, null);
                return woiVar;
            case 6:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.x = true;
                    return ((d31) obj2).j(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z7) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                n5g n5gVar = ((mpi) obj2).f;
                l7 l7Var = new l7(2, b40Var, (byte) 3);
                this.x = true;
                Object objW = bf3.w(n5gVar, l7Var, this);
                return objW == jc3Var ? jc3Var : objW;
            default:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    wb0 wb0Var = ((x7k) obj2).d;
                    this.x = true;
                    return wb0Var.d(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z9) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
