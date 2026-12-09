package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tvc extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ lxc y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tvc(lxc lxcVar, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = lxcVar;
        this.z = i;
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
            case 2:
                break;
        }
        return ((tvc) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new tvc(this.y, this.z, ja3Var, (byte) 0);
            case 1:
                return new tvc(this.y, this.z, ja3Var, (byte) 1);
            case 2:
                return new tvc(this.y, this.z, ja3Var, (byte) 2);
            default:
                return new tvc(this.y, this.z, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        int i = this.z;
        lxc lxcVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                wu4 wu4Var = lxcVar.h;
                this.x = true;
                Object objM0 = leg.M0(this, new a7(i, null, (byte) 14), wu4Var.a, true, false);
                return objM0 == jc3Var ? jc3Var : objM0;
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
                mv9 mv9Var = lxcVar.e;
                this.x = true;
                Object objM1 = leg.M0(this, new a7(i, null, (byte) 18), mv9Var.a, true, false);
                return objM1 == jc3Var ? jc3Var : objM1;
            case 2:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                rud rudVar = lxcVar.g;
                this.x = true;
                Object objM2 = leg.M0(this, new a7(i, null, (byte) 24), rudVar.a, true, false);
                return objM2 == jc3Var ? jc3Var : objM2;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                ate ateVar = lxcVar.f;
                this.x = true;
                Object objM3 = leg.M0(this, new a7(i, null, (byte) 25), ateVar.a, true, false);
                return objM3 == jc3Var ? jc3Var : objM3;
        }
    }
}
