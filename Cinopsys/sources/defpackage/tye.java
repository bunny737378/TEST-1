package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tye extends ojg implements ut5 {
    public final /* synthetic */ byte w = 1;
    public boolean x;
    public final /* synthetic */ bze y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tye(bze bzeVar, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = bzeVar;
        this.z = z;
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
        return ((tye) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        boolean z = this.z;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                return new tye(z, bzeVar, ja3Var);
            default:
                return new tye(bzeVar, z, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.z;
        bze bzeVar = this.y;
        jc3 jc3Var = jc3.q;
        ja3 ja3Var = null;
        byte b2 = 1;
        switch (b) {
            case 0:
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
                sye syeVar = new sye(bzeVar, ja3Var, (byte) 0);
                sye syeVar2 = new sye(bzeVar, ja3Var, b2);
                this.x = true;
                return we6.b(z, syeVar, syeVar2, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return bzeVar.p.f(z ^ true, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tye(boolean z, bze bzeVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = z;
        this.y = bzeVar;
    }
}
