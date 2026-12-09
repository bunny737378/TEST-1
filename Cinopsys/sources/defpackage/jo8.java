package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jo8 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ep8 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jo8(ep8 ep8Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ep8Var;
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
        return ((jo8) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.z;
        ep8 ep8Var = this.y;
        switch (b) {
            case 0:
                return new jo8(ep8Var, str, ja3Var, (byte) 0);
            default:
                return new jo8(ep8Var, str, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        String str = this.z;
        ep8 ep8Var = this.y;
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
                rw8 rw8Var = ep8Var.d;
                wh9 wh9Var = wh9.t;
                this.x = true;
                Object objA = rw8Var.a(this, wh9Var, str);
                return objA == jc3Var ? jc3Var : objA;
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
                rw8 rw8Var2 = ep8Var.d;
                wh9 wh9Var2 = wh9.u;
                this.x = true;
                Object objA2 = rw8Var2.a(this, wh9Var2, str);
                return objA2 == jc3Var ? jc3Var : objA2;
        }
    }
}
