package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pgj extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ wgj y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pgj(wgj wgjVar, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = wgjVar;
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
        return ((pgj) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.z;
        wgj wgjVar = this.y;
        switch (b) {
            case 0:
                return new pgj(wgjVar, str, ja3Var, (byte) 0);
            default:
                return new pgj(wgjVar, str, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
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
                b4k b4kVar = this.y.e;
                this.x = true;
                rji rjiVar = b4kVar.d;
                String str = this.z;
                Object objB = rjiVar.b(str, false, new r3k(b4kVar, str, null, (byte) 1), this);
                return objB == jc3Var ? jc3Var : objB;
            default:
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
                wh9 wh9Var = wh9.u;
                this.x = true;
                wgj wgjVar = this.y;
                Object objA0 = wgjVar.a0("stats", new dgj(wgjVar, wh9Var, this.z, null, (byte) 2), this);
                return objA0 == jc3Var ? jc3Var : objA0;
        }
    }
}
