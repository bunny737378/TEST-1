package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class kl extends ojg implements vt5 {
    public final /* synthetic */ vt5 A;
    public final /* synthetic */ byte w;
    public byte x;
    public /* synthetic */ dib y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kl(vt5 vt5Var, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.A = vt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        vt5 vt5Var = this.A;
        dib dibVar = (dib) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                kl klVar = new kl(vt5Var, ja3Var, (byte) 0);
                klVar.y = dibVar;
                klVar.z = obj2;
                return klVar.x(woiVar);
            default:
                kl klVar2 = new kl(vt5Var, ja3Var, (byte) 1);
                klVar2.y = dibVar;
                klVar2.z = obj2;
                return klVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        vt5 vt5Var = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                dib dibVar = this.y;
                Object obj2 = this.z;
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    if (!(obj2 instanceof qua)) {
                        return woiVar;
                    }
                    Object obj3 = dibVar.q;
                    this.y = dibVar;
                    this.z = null;
                    this.x = (byte) 1;
                    obj = vt5Var.g(obj3, obj2, this);
                    if (obj != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                qua quaVar = (qua) obj;
                if (quaVar == null) {
                    return woiVar;
                }
                this.y = null;
                this.z = null;
                this.x = (byte) 2;
                if (dibVar.d(this, quaVar) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
            default:
                dib dibVar2 = this.y;
                Object obj4 = this.z;
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    Object obj5 = dibVar2.q;
                    this.y = dibVar2;
                    this.z = null;
                    this.x = (byte) 1;
                    obj = vt5Var.g(obj5, obj4, this);
                    if (obj != jc3Var) {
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
                qua quaVar2 = (qua) obj;
                if (quaVar2 == null) {
                    return woiVar;
                }
                this.y = null;
                this.z = null;
                this.x = (byte) 2;
                if (dibVar2.d(this, quaVar2) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
        }
    }
}
