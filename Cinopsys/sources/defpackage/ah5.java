package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ah5 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ vsb t;

    public /* synthetic */ ah5(vsb vsbVar, byte b) {
        this.q = b;
        this.t = vsbVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        zg5 zg5Var;
        eh5 eh5Var;
        byte b = this.q;
        woi woiVar = woi.a;
        mu5 mu5Var = aka.a;
        vsb vsbVar = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof zg5) {
                    zg5Var = (zg5) ja3Var;
                    int i = zg5Var.x;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        zg5Var.x = i - Integer.MIN_VALUE;
                    } else {
                        zg5Var = new zg5(this, ja3Var);
                    }
                } else {
                    zg5Var = new zg5(this, ja3Var);
                }
                Object obj2 = zg5Var.v;
                int i2 = zg5Var.x;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                if (obj == null) {
                    obj = mu5Var;
                }
                zg5Var.x = 1;
                return vsbVar.w.b(zg5Var, obj) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof eh5) {
                    eh5Var = (eh5) ja3Var;
                    int i3 = eh5Var.x;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        eh5Var.x = i3 - Integer.MIN_VALUE;
                    } else {
                        eh5Var = new eh5(this, ja3Var);
                    }
                } else {
                    eh5Var = new eh5(this, ja3Var);
                }
                Object obj3 = eh5Var.v;
                int i4 = eh5Var.x;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                if (obj == null) {
                    obj = mu5Var;
                }
                eh5Var.x = 1;
                return vsbVar.w.b(eh5Var, obj) == jc3Var ? jc3Var : woiVar;
        }
    }
}
