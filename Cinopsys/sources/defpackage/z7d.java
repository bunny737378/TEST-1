package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z7d extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ b8d y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z7d(b8d b8dVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = b8dVar;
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
        return ((z7d) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        b8d b8dVar = this.y;
        switch (b) {
            case 0:
                return new z7d(b8dVar, ja3Var, (byte) 0);
            case 1:
                return new z7d(b8dVar, ja3Var, (byte) 1);
            default:
                return new z7d(b8dVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        b8d b8dVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    jcc jccVar = b8dVar.b;
                    this.x = true;
                    return jccVar.h(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    jcc jccVar2 = b8dVar.b;
                    this.x = true;
                    return jccVar2.i(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    jcc jccVar3 = b8dVar.b;
                    this.x = true;
                    return jccVar3.g(this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
