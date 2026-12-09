package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sye extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ bze y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sye(bze bzeVar, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = bzeVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((sye) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        bze bzeVar = this.y;
        switch (b) {
            case 0:
                return new sye(bzeVar, ja3Var, (byte) 0);
            default:
                return new sye(bzeVar, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        bze bzeVar = this.y;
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
                w6j w6jVar = bzeVar.l;
                String str = bzeVar.F;
                this.x = true;
                return w6jVar.V(this, str, true) == jc3Var ? jc3Var : woiVar;
            default:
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
                lxc lxcVar = bzeVar.k;
                String str2 = bzeVar.F;
                this.x = true;
                return lxcVar.C(this, str2, true) == jc3Var ? jc3Var : woiVar;
        }
    }
}
