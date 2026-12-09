package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ml0 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ et5 y;
    public final /* synthetic */ e4a z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml0(boolean z, et5 et5Var, e4a e4aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.x = z;
        this.y = et5Var;
        this.z = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                return ((ml0) v(ja3Var, hc3Var)).x(woiVar);
            case 1:
                ((ml0) v(ja3Var, hc3Var)).x(woiVar);
                return woiVar;
            default:
                return ((ml0) v(ja3Var, hc3Var)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        e4a e4aVar = this.z;
        et5 et5Var = this.y;
        switch (b) {
            case 0:
                return new ml0(et5Var, e4aVar, ja3Var, (byte) 0);
            case 1:
                return new ml0(this.x, et5Var, e4aVar, ja3Var);
            default:
                return new ml0(et5Var, e4aVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        et5 et5Var = this.y;
        e4a e4aVar = this.z;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    if (((nl0) e4aVar.getValue()).b) {
                        this.x = true;
                        if (bf3.p(1500L, this) == jc3Var) {
                            return jc3Var;
                        }
                    }
                    return woiVar;
                }
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                et5Var.b();
                return woiVar;
            case 1:
                d26.N(obj);
                if (this.x) {
                    long j = ((c4h) e4aVar.getValue()).b;
                    int i = h5h.c;
                    if (((int) (j >> 32)) != ((c4h) e4aVar.getValue()).a.t.length()) {
                        c4h c4hVar = (c4h) e4aVar.getValue();
                        int length = ((c4h) e4aVar.getValue()).a.t.length();
                        e4aVar.setValue(c4h.a(c4hVar, null, ual.c(length, length), 5));
                        et5Var.b();
                    }
                }
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    if (((Boolean) e4aVar.getValue()).booleanValue()) {
                        this.x = true;
                        if (bf3.p(600L, this) == jc3Var) {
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
                et5Var.b();
                return woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ml0(et5 et5Var, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = et5Var;
        this.z = e4aVar;
    }
}
