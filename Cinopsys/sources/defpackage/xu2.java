package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class xu2 extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xu2() {
        super(3, null);
        this.w = (byte) 3;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        byte b2 = 3;
        sg5 sg5Var = (sg5) obj;
        switch (b) {
            case 0:
                xu2 xu2Var = new xu2(b2, (ja3) obj3, (byte) 0);
                xu2Var.y = sg5Var;
                xu2Var.z = obj2;
                return xu2Var.x(woiVar);
            case 1:
                xu2 xu2Var2 = new xu2(b2, (ja3) obj3, (byte) 1);
                xu2Var2.y = sg5Var;
                xu2Var2.z = obj2;
                return xu2Var2.x(woiVar);
            case 2:
                xu2 xu2Var3 = new xu2(b2, (ja3) obj3, (byte) 2);
                xu2Var3.y = sg5Var;
                xu2Var3.z = obj2;
                return xu2Var3.x(woiVar);
            default:
                xu2 xu2Var4 = new xu2(b2, (ja3) obj3, b2);
                xu2Var4.y = sg5Var;
                xu2Var4.z = (Throwable) obj2;
                return xu2Var4.x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                sg5 sg5Var = this.y;
                Object obj2 = this.z;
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
                qu2 qu2Var = (qu2) obj2;
                rg5 rg5VarQ = qu2Var.a() ? ((xq2) qu2Var.b.t).Q() : new ba0(np4.q, (byte) 7);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var, rg5VarQ, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                sg5 sg5Var2 = this.y;
                Object obj3 = this.z;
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
                qu2 qu2Var2 = (qu2) obj3;
                rg5 rg5VarI = qu2Var2.a() ? ((xq2) qu2Var2.b.t).I() : new ba0(null, (byte) 7);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var2, rg5VarI, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                sg5 sg5Var3 = this.y;
                Object obj4 = this.z;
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
                ba0 ba0Var = ((Boolean) obj4).booleanValue() ? new ba0(Boolean.TRUE, (byte) 7) : new ba0(new qya(2, null, (byte) 0), (byte) 11);
                this.y = null;
                this.z = null;
                this.x = true;
                return ual.y(sg5Var3, ba0Var, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sg5 sg5Var4 = this.y;
                Log.w("FirebaseSessions", "Failed to read config values: " + ((Throwable) this.z));
                eae eaeVar = akd.P;
                this.y = null;
                this.x = true;
                return sg5Var4.m(eaeVar, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xu2(int i, ja3 ja3Var, byte b) {
        super(i, ja3Var);
        this.w = b;
    }
}
