package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hie extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ kie y;
    public final /* synthetic */ wv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hie(kie kieVar, wv0 wv0Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = kieVar;
        this.z = wv0Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((hie) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new hie(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new hie(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        kie kieVar = this.y;
        wv0 wv0Var = this.z;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ir7 ir7Var = kieVar.t;
                    this.x = true;
                    if (ir7Var.a(wv0Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                wv0 wv0Var2 = kieVar.b;
                nck nckVar = kieVar.a0;
                if (wv0Var == wv0Var2) {
                    nck.b(nckVar, 27);
                    return woiVar;
                }
                nckVar.a(wv0Var);
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ir7 ir7Var2 = kieVar.t;
                    this.x = true;
                    if (ir7Var2.b(wv0Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                wv0 wv0Var3 = kieVar.b;
                nck nckVar2 = kieVar.a0;
                if (wv0Var == wv0Var3) {
                    nck.b(nckVar2, 27);
                    return woiVar;
                }
                nckVar2.a(wv0Var);
                return woiVar;
        }
    }
}
