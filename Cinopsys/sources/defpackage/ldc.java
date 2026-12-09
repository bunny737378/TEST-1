package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ldc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ yec z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ldc(byte b, ja3 ja3Var, yec yecVar) {
        super(2, ja3Var);
        this.w = b;
        this.z = yecVar;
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
        }
        return ((ldc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        yec yecVar = this.z;
        switch (b) {
            case 0:
                ldc ldcVar = new ldc((byte) 0, ja3Var, yecVar);
                ldcVar.y = obj;
                return ldcVar;
            default:
                ldc ldcVar2 = new ldc((byte) 1, ja3Var, yecVar);
                ldcVar2.y = obj;
                return ldcVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        yec yecVar = this.z;
        switch (b) {
            case 0:
                q6c q6cVar = yecVar.h;
                l0f l0fVar = yecVar.g;
                z6c z6cVar = yecVar.c;
                hc3 hc3Var = (hc3) this.y;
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
                rg5 rg5VarA0 = leg.a0(qt.p(new ba1(bv3.n(z6cVar.f(true), z6cVar.g(true), z6cVar.e(true), yecVar.a0.j, bv3.n(l0fVar.b, l0fVar.d, leg.a0(new ca4(q6cVar.b, (byte) 1)), leg.a0(new ca4(q6cVar.b, (byte) 2)), l0fVar.j, new ddc(null, (byte) 0)), new edc(null, (byte) 0)), (byte) 16), 300L));
                gdc gdcVar = new gdc(yecVar, hc3Var, (byte) 0);
                this.y = null;
                this.x = true;
                return rg5VarA0.a(gdcVar, this) == jc3Var ? jc3Var : woiVar;
            default:
                q6c q6cVar2 = yecVar.h;
                l0f l0fVar2 = yecVar.g;
                z6c z6cVar2 = yecVar.c;
                hc3 hc3Var2 = (hc3) this.y;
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
                rg5 rg5VarA1 = leg.a0(qt.p(new ba1(bv3.n(z6cVar2.f(false), z6cVar2.g(false), z6cVar2.e(false), yecVar.a0.j, bv3.n(l0fVar2.b, l0fVar2.d, leg.a0(new ca4(q6cVar2.b, (byte) 3)), leg.a0(new ca4(q6cVar2.b, (byte) 4)), l0fVar2.j, new ddc(null, (byte) 1)), new edc(null, (byte) 1)), (byte) 16), 300L));
                gdc gdcVar2 = new gdc(yecVar, hc3Var2, (byte) 2);
                this.y = null;
                this.x = true;
                return rg5VarA1.a(gdcVar2, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
