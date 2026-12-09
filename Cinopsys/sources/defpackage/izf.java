package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class izf extends ojg implements ut5 {
    public final /* synthetic */ e4a A;
    public final /* synthetic */ byte w;
    public boolean x;
    public /* synthetic */ Object y;
    public final /* synthetic */ ut5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ izf(ut5 ut5Var, e4a e4aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = ut5Var;
        this.A = e4aVar;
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
        return ((izf) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                izf izfVar = new izf(this.z, this.A, ja3Var, (byte) 0);
                izfVar.y = obj;
                return izfVar;
            case 1:
                izf izfVar2 = new izf(this.z, this.A, ja3Var, (byte) 1);
                izfVar2.y = obj;
                return izfVar2;
            default:
                izf izfVar3 = new izf(this.z, this.A, ja3Var, (byte) 2);
                izfVar3.y = obj;
                return izfVar3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        e4a e4aVar = this.A;
        ut5 ut5Var = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                hc3 hc3Var = (hc3) this.y;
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
                usb usbVar = new usb(e4aVar, hc3Var.i());
                this.y = null;
                this.x = true;
                return ut5Var.p(usbVar, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                hc3 hc3Var2 = (hc3) this.y;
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
                usb usbVar2 = new usb(e4aVar, hc3Var2.i());
                this.y = null;
                this.x = true;
                return ut5Var.p(usbVar2, this) == jc3Var ? jc3Var : woiVar;
            default:
                hc3 hc3Var3 = (hc3) this.y;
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
                usb usbVar3 = new usb(e4aVar, hc3Var3.i());
                this.y = null;
                this.x = true;
                return ut5Var.p(usbVar3, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
