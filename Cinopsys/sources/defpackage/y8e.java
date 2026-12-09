package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y8e extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ dib y;
    public final /* synthetic */ vt5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y8e(vt5 vt5Var, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.z = vt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        vt5 vt5Var = this.z;
        dib dibVar = (dib) obj;
        ja3 ja3Var = (ja3) obj3;
        switch (b) {
            case 0:
                y8e y8eVar = new y8e(vt5Var, ja3Var, (byte) 0);
                y8eVar.y = dibVar;
                return y8eVar.x(woiVar);
            default:
                y8e y8eVar2 = new y8e(vt5Var, ja3Var, (byte) 1);
                y8eVar2.y = dibVar;
                return y8eVar2.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        vt5 vt5Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                dib dibVar = this.y;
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
                Object obj2 = dibVar.q;
                Object objB = dibVar.b();
                objB.getClass();
                this.y = null;
                this.x = true;
                return vt5Var.g(obj2, (qua) objB, this) == jc3Var ? jc3Var : woiVar;
            default:
                dib dibVar2 = this.y;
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
                Object obj3 = dibVar2.q;
                mie mieVar = new mie(1, dibVar2, dib.class, "proceed", "proceed(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 8);
                this.y = null;
                this.x = true;
                return vt5Var.g(obj3, mieVar, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
