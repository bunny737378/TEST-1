package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uf7 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ vf7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uf7(vf7 vf7Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = vf7Var;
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
        return ((uf7) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        vf7 vf7Var = this.y;
        switch (b) {
            case 0:
                return new uf7(vf7Var, ja3Var, (byte) 0);
            default:
                return new uf7(vf7Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        vf7 vf7Var = this.y;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    p4g p4gVar = vf7Var.k;
                    if (p4gVar != null) {
                        this.x = (byte) 1;
                        if (p4gVar.v(this) != jc3Var) {
                        }
                    }
                    return jc3Var;
                }
                if (b2 == 1) {
                    d26.N(obj);
                } else {
                    if (b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                }
                return null;
                p4g p4gVar2 = vf7Var.l;
                if (p4gVar2 != null) {
                    this.x = (byte) 2;
                    if (p4gVar2.v(this) != jc3Var) {
                        return woiVar;
                    }
                    return jc3Var;
                }
                return null;
            default:
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    p4g p4gVar3 = vf7Var.l;
                    if (p4gVar3 != null) {
                        this.x = (byte) 1;
                        if (p4gVar3.v(this) != jc3Var) {
                        }
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                il2 il2Var = vf7Var.h;
                this.x = (byte) 2;
                if (il2Var.j(this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
        }
    }
}
