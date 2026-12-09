package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q8h extends ojg implements ut5 {
    public final /* synthetic */ xuf A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ s8h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q8h(s8h s8hVar, xuf xufVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = s8hVar;
        this.A = xufVar;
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
        return ((q8h) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        xuf xufVar = this.A;
        s8h s8hVar = this.z;
        switch (b) {
            case 0:
                q8h q8hVar = new q8h(s8hVar, xufVar, ja3Var, (byte) 0);
                q8hVar.y = obj;
                return q8hVar;
            default:
                q8h q8hVar2 = new q8h(s8hVar, xufVar, ja3Var, (byte) 1);
                q8hVar2.y = obj;
                return q8hVar2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        s8h s8hVar = this.z;
        xuf xufVar = this.A;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                hc3 hc3Var = (hc3) this.y;
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                i53.A(hc3Var, null, null, new v2h(s8hVar, ja3Var, (byte) 4), 3);
                i53.A(hc3Var, null, null, new p8h(s8hVar, xufVar, ja3Var, (byte) 0), 3);
                yz yzVar = s8hVar.b;
                Float f = new Float(xufVar.b);
                x3g x3gVar = pyk.o0;
                this.y = null;
                this.x = true;
                Object objA = yz.a(yzVar, f, x3gVar, null, null, this, 12);
                return objA == jc3Var ? jc3Var : objA;
            default:
                hc3 hc3Var2 = (hc3) this.y;
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                i53.A(hc3Var2, null, null, new p8h(s8hVar, xufVar, ja3Var, b2), 3);
                yz yzVar2 = s8hVar.b;
                Float f2 = new Float(xufVar.b);
                x3g x3gVar2 = pyk.o0;
                this.y = null;
                this.x = true;
                Object objA2 = yz.a(yzVar2, f2, x3gVar2, null, null, this, 12);
                return objA2 == jc3Var ? jc3Var : objA2;
        }
    }
}
