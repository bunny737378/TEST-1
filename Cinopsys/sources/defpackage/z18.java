package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z18 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ d28 y;
    public final /* synthetic */ gz7 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ z18(d28 d28Var, gz7 gz7Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = d28Var;
        this.z = gz7Var;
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
        return ((z18) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new z18(this.y, this.z, ja3Var, (byte) 0);
            default:
                return new z18(this.y, this.z, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        d28 d28Var = this.y;
        jc3 jc3Var = jc3.q;
        gz7 gz7Var = this.z;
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
                qwf qwfVar = d28Var.e;
                boolean z2 = ((my7) gz7Var).a;
                this.x = true;
                return jn4.E(qwfVar.a, new pze(z2, null, (byte) 7), this) == jc3Var ? jc3Var : woiVar;
            default:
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
                fx4 fx4Var = d28Var.l;
                by7 by7Var = (by7) gz7Var;
                hx4 hx4Var = new hx4(by7Var.a, by7Var.e, by7Var.b, dvf.t, by7Var.f, null, by7Var.d, null, null, 28608);
                Integer num = new Integer(by7Var.c);
                this.x = true;
                return fx4Var.o(hx4Var, num, 0, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
