package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ry0 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ba1 t;

    public /* synthetic */ ry0(ba1 ba1Var, byte b) {
        this.q = b;
        this.t = ba1Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        py0 py0Var;
        sy0 sy0Var;
        byte b = this.q;
        woi woiVar = woi.a;
        ba1 ba1Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof py0) {
                    py0Var = (py0) ja3Var;
                    int i = py0Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        py0Var.w = i - Integer.MIN_VALUE;
                    } else {
                        py0Var = new py0(this, ja3Var);
                    }
                } else {
                    py0Var = new py0(this, ja3Var);
                }
                Object obj = py0Var.v;
                int i2 = py0Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    ed edVar = new ed(sg5Var, (byte) 10);
                    py0Var.w = 1;
                    return ba1Var.a(edVar, py0Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof sy0) {
                    sy0Var = (sy0) ja3Var;
                    int i3 = sy0Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        sy0Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        sy0Var = new sy0(this, ja3Var);
                    }
                } else {
                    sy0Var = new sy0(this, ja3Var);
                }
                Object obj2 = sy0Var.v;
                int i4 = sy0Var.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    ed edVar2 = new ed(sg5Var, (byte) 11);
                    sy0Var.w = 1;
                    return ba1Var.a(edVar2, sy0Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
