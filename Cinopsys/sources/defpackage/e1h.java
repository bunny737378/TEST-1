package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e1h extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ h1h y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e1h(h1h h1hVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = h1hVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((e1h) v(ja3Var, hc3Var)).x(woiVar);
            case 1:
                return ((e1h) v(ja3Var, hc3Var)).x(woiVar);
            case 2:
                return ((e1h) v(ja3Var, hc3Var)).x(woiVar);
            case 3:
                return ((e1h) v(ja3Var, hc3Var)).x(woiVar);
            case 4:
                return ((e1h) v(ja3Var, hc3Var)).x(woiVar);
            default:
                ((e1h) v(ja3Var, hc3Var)).x(woiVar);
                return jc3.q;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        h1h h1hVar = this.y;
        switch (b) {
            case 0:
                return new e1h(h1hVar, ja3Var, (byte) 0);
            case 1:
                return new e1h(h1hVar, ja3Var, (byte) 1);
            case 2:
                return new e1h(h1hVar, ja3Var, (byte) 2);
            case 3:
                return new e1h(h1hVar, ja3Var, (byte) 3);
            case 4:
                return new e1h(h1hVar, ja3Var, (byte) 4);
            default:
                return new e1h(h1hVar, ja3Var, (byte) 5);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        h1h h1hVar = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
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
                s3h s3hVar = h1hVar.K;
                this.x = true;
                s3hVar.c(true, this);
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
                s3h s3hVar2 = h1hVar.K;
                this.x = true;
                s3hVar2.e(this);
                return woiVar == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    s3h s3hVar3 = h1hVar.K;
                    this.x = true;
                    return s3hVar3.t(false, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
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
                this.x = true;
                Object objA = i53.O(new ba1(e77.W(new b1h(h1hVar, (byte) 7)), (byte) 15), 1).a(new m7(h1hVar, (byte) 15), this);
                if (objA != jc3Var) {
                    objA = woiVar;
                }
                return objA == jc3Var ? jc3Var : woiVar;
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    s3h s3hVar4 = h1hVar.K;
                    this.x = true;
                    return s3hVar4.A(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z6 = this.x;
                if (z6) {
                    if (z6) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sbe sbeVar = new sbe(h1hVar, ja3Var, (byte) 22);
                this.x = true;
                ikb.a(h1hVar, sbeVar, this);
                return jc3Var;
        }
    }
}
