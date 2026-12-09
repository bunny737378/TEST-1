package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zj6 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ rk6 y;
    public final /* synthetic */ jqf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zj6(rk6 rk6Var, jqf jqfVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = rk6Var;
        this.z = jqfVar;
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
            case 1:
                break;
        }
        return ((zj6) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        jqf jqfVar = this.z;
        rk6 rk6Var = this.y;
        switch (b) {
            case 0:
                return new zj6(rk6Var, jqfVar, ja3Var, (byte) 0);
            case 1:
                return new zj6(rk6Var, jqfVar, ja3Var, (byte) 1);
            default:
                return new zj6(rk6Var, jqfVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jqf jqfVar = this.z;
        rk6 rk6Var = this.y;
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
                yh6 yh6Var = rk6Var.g;
                String str = jqfVar.q;
                this.x = true;
                return yh6Var.n(str, this) == jc3Var ? jc3Var : woiVar;
            case 1:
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
                yh6 yh6Var2 = rk6Var.g;
                String str2 = jqfVar.q;
                this.x = true;
                return yh6Var2.o(str2, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                yh6 yh6Var3 = rk6Var.g;
                String str3 = jqfVar.q;
                this.x = true;
                return yh6Var3.p(str3, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
