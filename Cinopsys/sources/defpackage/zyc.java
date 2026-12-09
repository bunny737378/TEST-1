package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zyc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ bzc y;
    public final /* synthetic */ kv6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zyc(bzc bzcVar, kv6 kv6Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = bzcVar;
        this.z = kv6Var;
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
        return ((zyc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        kv6 kv6Var = this.z;
        bzc bzcVar = this.y;
        switch (b) {
            case 0:
                return new zyc(bzcVar, kv6Var, ja3Var, (byte) 0);
            default:
                return new zyc(bzcVar, kv6Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        kv6 kv6Var = this.z;
        bzc bzcVar = this.y;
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
                this.x = true;
                int i = bzc.f;
                Object objA = bzcVar.a(kv6Var, 0, this);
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
                this.x = true;
                int i2 = bzc.f;
                Object objA2 = bzcVar.a(kv6Var, 1, this);
                return objA2 == jc3Var ? jc3Var : objA2;
        }
    }
}
