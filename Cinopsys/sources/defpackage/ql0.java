package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ql0 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ rl0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ql0(rl0 rl0Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = rl0Var;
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
        return ((ql0) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rl0 rl0Var = this.y;
        switch (b) {
            case 0:
                return new ql0(rl0Var, ja3Var, (byte) 0);
            default:
                return new ql0(rl0Var, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        rl0 rl0Var = this.y;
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
                ih0 ih0Var = rl0Var.e;
                wv0 wv0Var = rl0Var.c.c;
                wv0 wv0Var2 = rl0Var.b;
                this.x = true;
                return ih0Var.a(wv0Var, wv0Var2, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    xv0 xv0Var = (xv0) jk8.R(rl0Var.c.c, rl0Var.d);
                    this.x = true;
                    return rl0Var.e(xv0Var, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
