package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class p8h extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ s8h y;
    public final /* synthetic */ xuf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p8h(s8h s8hVar, xuf xufVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = s8hVar;
        this.z = xufVar;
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
        return ((p8h) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        xuf xufVar = this.z;
        s8h s8hVar = this.y;
        switch (b) {
            case 0:
                return new p8h(s8hVar, xufVar, ja3Var, (byte) 0);
            default:
                return new p8h(s8hVar, xufVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        xuf xufVar = this.z;
        s8h s8hVar = this.y;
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
                yz yzVar = s8hVar.a;
                Float f = new Float(xufVar.a);
                x3g x3gVar = pyk.o0;
                this.x = true;
                return yz.a(yzVar, f, x3gVar, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
            default:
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
                yz yzVar2 = s8hVar.a;
                Float f2 = new Float(xufVar.a);
                x3g x3gVar2 = pyk.o0;
                this.x = true;
                return yz.a(yzVar2, f2, x3gVar2, null, null, this, 12) == jc3Var ? jc3Var : woiVar;
        }
    }
}
