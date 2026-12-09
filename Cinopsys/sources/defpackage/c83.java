package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class c83 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ c83(rg5 rg5Var, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = obj;
        this.v = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        z73 z73Var;
        byte b = this.q;
        ja3 ja3Var2 = null;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        Object obj = this.v;
        Object obj2 = this.u;
        rg5 rg5Var = this.t;
        switch (b) {
            case 0:
                if (ja3Var instanceof z73) {
                    z73Var = (z73) ja3Var;
                    int i = z73Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        z73Var.w = i - Integer.MIN_VALUE;
                    } else {
                        z73Var = new z73(this, ja3Var);
                    }
                } else {
                    z73Var = new z73(this, ja3Var);
                }
                Object obj3 = z73Var.v;
                int i2 = z73Var.w;
                if (i2 == 0) {
                    d26.N(obj3);
                    b83 b83Var = new b83(sg5Var, (i83) obj2, (ybe) obj);
                    z73Var.w = 1;
                    if (rg5Var.a(b83Var, z73Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj3);
                }
                return woiVar;
            case 1:
                Object objM = d26.m(ja3Var, sg5Var, z63.u, new ci5(obj, ja3Var2, (byte) 4), new rg5[]{rg5Var, (rg5) obj2});
                return objM == jc3Var ? objM : woiVar;
            default:
                Object objA = rg5Var.a(new f83((Object) sg5Var, obj2, obj, (byte) 3), ja3Var);
                return objA == jc3Var ? objA : woiVar;
        }
    }
}
