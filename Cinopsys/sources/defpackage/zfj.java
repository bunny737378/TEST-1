package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zfj extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ wgj y;
    public final /* synthetic */ r2k z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zfj(wgj wgjVar, r2k r2kVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 1;
        this.y = wgjVar;
        this.z = r2kVar;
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
        return ((zfj) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        wgj wgjVar = this.y;
        r2k r2kVar = this.z;
        switch (b) {
            case 0:
                return new zfj(r2kVar, wgjVar, ja3Var, (byte) 0);
            case 1:
                return new zfj(wgjVar, r2kVar, ja3Var);
            default:
                return new zfj(r2kVar, wgjVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Integer num;
        Integer num2;
        byte b = this.w;
        wgj wgjVar = this.y;
        r2k r2kVar = this.z;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return (vjh) obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                vkj vkjVar = r2kVar.c;
                if (vkjVar != null && (num = vkjVar.a) != null) {
                    int iIntValue = num.intValue();
                    this.x = true;
                    obj = wgjVar.e0(new wfj(wgjVar, iIntValue, null, (byte) 2), this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                    return (vjh) obj;
                }
                return null;
            case 1:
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
                wh9 wh9Var = wh9.t;
                String strValueOf = String.valueOf(r2kVar.b);
                this.x = true;
                wgj wgjVar2 = this.y;
                Object objA0 = wgjVar2.a0("stats", new dgj(wgjVar2, wh9Var, strValueOf, null, (byte) 2), this);
                return objA0 == jc3Var ? jc3Var : objA0;
            default:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return (cnh) obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                vkj vkjVar2 = r2kVar.c;
                if (vkjVar2 != null && (num2 = vkjVar2.a) != null) {
                    int iIntValue2 = num2.intValue();
                    this.x = true;
                    obj = wgjVar.e0(new wfj(wgjVar, iIntValue2, null, (byte) 3), this);
                    if (obj == jc3Var) {
                        return jc3Var;
                    }
                    return (cnh) obj;
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zfj(r2k r2kVar, wgj wgjVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.z = r2kVar;
        this.y = wgjVar;
    }
}
