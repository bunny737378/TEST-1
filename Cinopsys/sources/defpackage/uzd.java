package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uzd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ wzd y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uzd(wzd wzdVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = wzdVar;
        this.z = str;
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
        return ((uzd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.z;
        wzd wzdVar = this.y;
        switch (b) {
            case 0:
                return new uzd(wzdVar, str, ja3Var, (byte) 0);
            default:
                return new uzd(wzdVar, str, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        String str = this.z;
        wzd wzdVar = this.y;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    k65 k65Var = wzdVar.n;
                    this.x = true;
                    k65Var.getClass();
                    Object objA = k65Var.a(wh9.w, str, hrh.a, this);
                    if (objA != jc3Var) {
                        objA = woiVar;
                    }
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    k65 k65Var2 = wzdVar.n;
                    this.x = true;
                    k65Var2.getClass();
                    Object objA2 = k65Var2.a(wh9.v, str, srh.a, this);
                    if (objA2 != jc3Var) {
                        objA2 = woiVar;
                    }
                    if (objA2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
