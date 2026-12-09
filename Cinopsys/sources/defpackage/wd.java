package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ e4a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wd(boolean z, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.x = z;
        this.y = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                ((wd) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            case 1:
                ((wd) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            case 2:
                return ((wd) v(ja3Var, hc3Var)).x(woiVar);
            default:
                return ((wd) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new wd(this.x, this.y, ja3Var, (byte) 0);
            case 1:
                return new wd(this.x, this.y, ja3Var, (byte) 1);
            case 2:
                return new wd(this.y, ja3Var, (byte) 2);
            default:
                return new wd(this.y, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        e4a e4aVar = this.y;
        switch (b) {
            case 0:
                d26.N(obj);
                if (!this.x) {
                    e4aVar.setValue(Boolean.FALSE);
                }
                return woiVar;
            case 1:
                d26.N(obj);
                if (!this.x) {
                    e4aVar.setValue(Boolean.FALSE);
                }
                return woiVar;
            case 2:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    if (bf3.p(100L, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                e4aVar.setValue(Boolean.TRUE);
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    zk4 zk4Var = syd.a;
                    if (((Boolean) e4aVar.getValue()) != null) {
                        this.x = true;
                        if (bf3.p(5000L, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zk4 zk4Var2 = syd.a;
                e4aVar.setValue(null);
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wd(e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = e4aVar;
    }
}
