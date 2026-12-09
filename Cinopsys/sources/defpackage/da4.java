package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class da4 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ ea4 y;
    public final /* synthetic */ rc5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ da4(ea4 ea4Var, rc5 rc5Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = ea4Var;
        this.z = rc5Var;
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
        return ((da4) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rc5 rc5Var = this.z;
        ea4 ea4Var = this.y;
        switch (b) {
            case 0:
                return new da4(ea4Var, rc5Var, ja3Var, (byte) 0);
            case 1:
                return new da4(ea4Var, rc5Var, ja3Var, (byte) 1);
            default:
                return new da4(ea4Var, rc5Var, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        rc5 rc5Var = this.z;
        ea4 ea4Var = this.y;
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
                tw1 tw1Var = ea4Var.f;
                mx6 mx6Var = rc5Var.a;
                mx6 mx6Var2 = rc5Var.b;
                this.x = true;
                return tw1Var.a(mx6Var, mx6Var2, this) == jc3Var ? jc3Var : woiVar;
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
                tw1 tw1Var2 = ea4Var.f;
                mx6 mx6Var3 = rc5Var.a;
                String strD = rc5Var.d();
                this.x = true;
                return tw1Var2.e(this, strD, mx6Var3) == jc3Var ? jc3Var : woiVar;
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
                tw1 tw1Var3 = ea4Var.f;
                mx6 mx6Var4 = rc5Var.a;
                mx6 mx6Var5 = rc5Var.b;
                String strD2 = rc5Var.d();
                this.x = true;
                return tw1Var3.g(this, strD2, mx6Var4, mx6Var5) == jc3Var ? jc3Var : woiVar;
        }
    }
}
