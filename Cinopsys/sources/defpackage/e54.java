package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e54 extends ojg implements gt5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e54(Object obj, int i, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = obj;
        this.z = i;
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
        return ((e54) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        byte b = this.w;
        int i = this.z;
        Object obj = this.y;
        switch (b) {
            case 0:
                return new e54((o54) obj, i, ja3Var, (byte) 0);
            case 1:
                return new e54((o54) obj, i, ja3Var, (byte) 1);
            default:
                return new e54((wt5) obj, i, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) throws Throwable {
        byte b = this.w;
        int i = this.z;
        Object obj2 = this.y;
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
                w44 w44Var = ((o54) obj2).c;
                this.x = true;
                Object objD = w44Var.d(i, this);
                return objD == jc3Var ? jc3Var : objD;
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
                p8g p8gVar = ((o54) obj2).d;
                this.x = true;
                Object objT = i53.T(p8gVar.e, new p12(p8gVar, i, null), this);
                return objT == jc3Var ? jc3Var : objT;
            default:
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
                Integer num = new Integer(i);
                this.x = true;
                Object objN = ((wt5) obj2).n(num, "en-US", null, this);
                return objN == jc3Var ? jc3Var : objN;
        }
    }
}
