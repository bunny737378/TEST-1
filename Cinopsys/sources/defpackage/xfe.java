package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xfe extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ zfe y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xfe(zfe zfeVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = zfeVar;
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
        return ((xfe) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        zfe zfeVar = this.y;
        switch (b) {
            case 0:
                return new xfe(zfeVar, ja3Var, (byte) 0);
            default:
                return new xfe(zfeVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        zfe zfeVar = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ih5 ih5Var = new ih5(zfeVar.b.b(), new sy3(3, ja3Var, (byte) 4), (byte) 1);
                    sz1 sz1Var = new sz1(zfeVar.c, b2);
                    this.x = true;
                    if (ih5Var.a(sz1Var, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woi.a;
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
                ih5 ih5Var2 = new ih5(zfeVar.b.b(), new xu2(), (byte) 1);
                this.x = true;
                Object objV = bf3.v(ih5Var2, this);
                return objV == jc3Var ? jc3Var : objV;
        }
    }
}
