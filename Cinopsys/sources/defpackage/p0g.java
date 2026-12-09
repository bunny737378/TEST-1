package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p0g extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ y0g y;
    public final /* synthetic */ t0g z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p0g(y0g y0gVar, t0g t0gVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = y0gVar;
        this.z = t0gVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((p0g) v(ja3Var, hc3Var)).x(woiVar);
                break;
            default:
                ((p0g) v(ja3Var, hc3Var)).x(woiVar);
                break;
        }
        return jc3Var;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        t0g t0gVar = this.z;
        y0g y0gVar = this.y;
        switch (b) {
            case 0:
                return new p0g(y0gVar, t0gVar, ja3Var, (byte) 0);
            default:
                return new p0g(y0gVar, t0gVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        t0g t0gVar = this.z;
        y0g y0gVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                oyc oycVarF = y0gVar.f();
                o0g o0gVar = new o0g(t0gVar, (byte) 1);
                this.x = true;
                oycVarF.a(o0gVar, this);
                return jc3Var;
            default:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        throw lra.f(obj);
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                oyc oycVarJ = y0gVar.j();
                o0g o0gVar2 = new o0g(t0gVar, (byte) 2);
                this.x = true;
                oycVarJ.a(o0gVar2, this);
                return jc3Var;
        }
    }
}
