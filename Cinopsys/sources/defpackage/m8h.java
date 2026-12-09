package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m8h extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ n8h y;
    public final /* synthetic */ float z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m8h(n8h n8hVar, float f, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = n8hVar;
        this.z = f;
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
        return ((m8h) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        float f = this.z;
        n8h n8hVar = this.y;
        switch (b) {
            case 0:
                return new m8h(n8hVar, f, ja3Var, (byte) 0);
            default:
                return new m8h(n8hVar, f, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objA;
        Object objA2;
        byte b = this.w;
        woi woiVar = woi.a;
        float f = this.z;
        jc3 jc3Var = jc3.q;
        n8h n8hVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    yz yzVar = n8hVar.L;
                    if (yzVar == null) {
                        return woiVar;
                    }
                    Float f2 = new Float(f);
                    b30 b30Var = n8hVar.J ? hoe.t : n8hVar.I;
                    this.x = true;
                    objA = yz.a(yzVar, f2, b30Var, null, null, this, 12);
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objA = obj;
                }
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    yz yzVar2 = n8hVar.K;
                    if (yzVar2 == null) {
                        return woiVar;
                    }
                    Float f3 = new Float(f);
                    b30 b30Var2 = n8hVar.J ? hoe.t : n8hVar.I;
                    this.x = true;
                    objA2 = yz.a(yzVar2, f3, b30Var2, null, null, this, 12);
                    if (objA2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objA2 = obj;
                }
                return woiVar;
        }
    }
}
