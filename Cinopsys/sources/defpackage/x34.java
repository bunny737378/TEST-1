package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x34 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ qx3 y;
    public final /* synthetic */ z9h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x34(qx3 qx3Var, z9h z9hVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = qx3Var;
        this.z = z9hVar;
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
        return ((x34) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        z9h z9hVar = this.z;
        qx3 qx3Var = this.y;
        switch (b) {
            case 0:
                return new x34(qx3Var, z9hVar, ja3Var, (byte) 0);
            default:
                return new x34(qx3Var, z9hVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        z9h z9hVar = this.z;
        qx3 qx3Var = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    int iOrdinal = z9hVar.ordinal();
                    this.x = true;
                    return qx3Var.f(iOrdinal, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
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
                if (qx3Var.q() == z9hVar.ordinal()) {
                    return woiVar;
                }
                int iOrdinal2 = z9hVar.ordinal();
                this.x = true;
                return qx3Var.f(iOrdinal2, ayc.e0(0.0f, 0.0f, null, 7), this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
