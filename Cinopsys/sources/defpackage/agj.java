package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class agj extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ wgj y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ agj(wgj wgjVar, String str, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = wgjVar;
        this.z = str;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((agj) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        String str = this.z;
        wgj wgjVar = this.y;
        switch (b) {
            case 0:
                return new agj(wgjVar, str, ja3Var, (byte) 0);
            case 1:
                return new agj(wgjVar, str, ja3Var, (byte) 1);
            default:
                return new agj(wgjVar, str, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Integer num;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        wgj wgjVar = this.y;
        String str = this.z;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 == 0) {
                    d26.N(obj);
                    wh9 wh9Var = wh9.t;
                    this.x = (byte) 1;
                    obj = wgjVar.c0(this, wh9Var, str);
                    if (obj != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b2 != 1) {
                    if (b2 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                fo9 fo9Var = new fo9(wgjVar, (r2k) obj, null);
                this.x = (byte) 2;
                Object objQ = bv3.q(this, fo9Var);
                if (objQ != jc3Var) {
                    return objQ;
                }
                return jc3Var;
            case 1:
                byte b3 = this.x;
                if (b3 == 0) {
                    d26.N(obj);
                    wh9 wh9Var2 = wh9.u;
                    this.x = (byte) 1;
                    obj = wgjVar.c0(this, wh9Var2, str);
                    if (obj != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b3 != 1) {
                    if (b3 == 2) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                r2k r2kVar = (r2k) obj;
                fo9 fo9Var2 = new fo9(wgjVar, r2kVar, String.valueOf(r2kVar.b), (ja3) null);
                this.x = (byte) 2;
                Object objQ2 = bv3.q(this, fo9Var2);
                if (objQ2 != jc3Var) {
                    return objQ2;
                }
                return jc3Var;
            default:
                byte b4 = this.x;
                if (b4 != 0) {
                    if (b4 == 1) {
                        d26.N(obj);
                    } else {
                        if (b4 != 2) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                    }
                    return (Integer) obj;
                }
                d26.N(obj);
                wh9 wh9Var3 = wh9.u;
                this.x = (byte) 1;
                obj = wgjVar.c0(this, wh9Var3, str);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                vkj vkjVar = ((r2k) obj).c;
                if (vkjVar != null && (num = vkjVar.a) != null) {
                    return num;
                }
                ate ateVar = wgjVar.g;
                this.x = (byte) 2;
                obj = ateVar.p(str, this);
                if (obj == jc3Var) {
                    return jc3Var;
                }
                return (Integer) obj;
        }
    }
}
