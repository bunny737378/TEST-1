package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nb9 extends ojg implements ut5 {
    public final /* synthetic */ rb9 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ qb9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nb9(qb9 qb9Var, rb9 rb9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = qb9Var;
        this.A = rb9Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        bjd bjdVar = (bjd) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((nb9) v(ja3Var, bjdVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        rb9 rb9Var = this.A;
        qb9 qb9Var = this.z;
        switch (b) {
            case 0:
                nb9 nb9Var = new nb9(qb9Var, rb9Var, ja3Var, (byte) 0);
                nb9Var.y = obj;
                return nb9Var;
            default:
                nb9 nb9Var2 = new nb9(qb9Var, rb9Var, ja3Var, (byte) 1);
                nb9Var2.y = obj;
                return nb9Var2;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        rb9 rb9Var = this.A;
        qb9 qb9Var = this.z;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                bjd bjdVar = (bjd) this.y;
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ts0 ts0Var = qb9Var.d;
                    this.y = null;
                    this.x = true;
                    ts0Var.V(bjdVar, rb9Var);
                    if (woiVar == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                bjd bjdVar2 = (bjd) this.y;
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ts0 ts0Var2 = qb9Var.b;
                    this.y = null;
                    this.x = true;
                    ts0Var2.V(bjdVar2, rb9Var);
                    if (woiVar == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
