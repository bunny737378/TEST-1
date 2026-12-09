package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x6 extends ojg implements ut5 {
    public final /* synthetic */ w81 A;
    public final /* synthetic */ int B;
    public final /* synthetic */ boolean C;
    public final /* synthetic */ float D;
    public final /* synthetic */ byte w;
    public usb x;
    public boolean y;
    public /* synthetic */ Object z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x6(w81 w81Var, int i, boolean z, float f, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.A = w81Var;
        this.B = i;
        this.C = z;
        this.D = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        usb usbVar = (usb) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((x6) v(ja3Var, usbVar)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                x6 x6Var = new x6(this.A, this.B, this.C, this.D, ja3Var, (byte) 0);
                x6Var.z = obj;
                return x6Var;
            case 1:
                x6 x6Var2 = new x6(this.A, this.B, this.C, this.D, ja3Var, (byte) 1);
                x6Var2.z = obj;
                return x6Var2;
            default:
                x6 x6Var3 = new x6(this.A, this.B, this.C, this.D, ja3Var, (byte) 2);
                x6Var3.z = obj;
                return x6Var3;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        rt6 rt6VarA;
        byte b = this.w;
        woi woiVar = woi.a;
        float f = this.D;
        boolean z = this.C;
        int i = this.B;
        w81 w81Var = this.A;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                usb usbVar = (usb) this.z;
                boolean z2 = this.y;
                if (!z2) {
                    d26.N(obj);
                    s81 s81Var = t81.a;
                    rt6VarA = t81.a(w81Var, i, z, false);
                    if (rt6VarA == null) {
                        this.z = null;
                        this.x = usbVar;
                        this.y = true;
                        obj = t81.b(w81Var, i, z, i / f, this);
                        if (obj == jc3Var) {
                            return jc3Var;
                        }
                    }
                    usbVar.setValue(rt6VarA);
                    return woiVar;
                }
                if (!z2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                usbVar = this.x;
                d26.N(obj);
                rt6VarA = (rt6) obj;
                usbVar.setValue(rt6VarA);
                return woiVar;
            case 1:
                usb usbVar2 = (usb) this.z;
                boolean z3 = this.y;
                if (!z3) {
                    d26.N(obj);
                    s81 s81Var2 = t81.a;
                    this.z = null;
                    this.x = usbVar2;
                    this.y = true;
                    obj = t81.b(w81Var, i, z, i / f, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    usbVar2 = this.x;
                    d26.N(obj);
                }
                usbVar2.setValue(obj);
                return woiVar;
            default:
                usb usbVar3 = (usb) this.z;
                boolean z4 = this.y;
                if (!z4) {
                    d26.N(obj);
                    s81 s81Var3 = t81.a;
                    this.z = null;
                    this.x = usbVar3;
                    this.y = true;
                    obj = t81.b(w81Var, i, z, i / f, this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    usbVar3 = this.x;
                    d26.N(obj);
                }
                usbVar3.setValue(obj);
                return woiVar;
        }
    }
}
