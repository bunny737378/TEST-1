package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s83 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ z83 u;
    public final /* synthetic */ wv0 v;

    public /* synthetic */ s83(sg5 sg5Var, z83 z83Var, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = z83Var;
        this.v = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0069  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        r83 r83Var;
        v83 v83Var;
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.v;
        z83 z83Var = this.u;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof r83) {
                    r83Var = (r83) ja3Var;
                    int i = r83Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        r83Var.w = i - Integer.MIN_VALUE;
                    } else {
                        r83Var = new r83(this, ja3Var);
                    }
                } else {
                    r83Var = new r83(this, ja3Var);
                }
                Object obj2 = r83Var.v;
                int i2 = r83Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                qpb qpbVar = z83.b;
                z83Var.getClass();
                Object objC = ((t3a) obj).c(z83.a(wv0Var));
                r83Var.w = 1;
                return sg5Var.m(objC, r83Var) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof v83) {
                    v83Var = (v83) ja3Var;
                    int i3 = v83Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        v83Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        v83Var = new v83(this, ja3Var);
                    }
                } else {
                    v83Var = new v83(this, ja3Var);
                }
                Object obj3 = v83Var.v;
                int i4 = v83Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                qpb qpbVar2 = z83.b;
                z83Var.getClass();
                Object objC2 = ((t3a) obj).c(z83.b(wv0Var));
                v83Var.w = 1;
                return sg5Var.m(objC2, v83Var) == jc3Var ? jc3Var : woiVar;
        }
    }
}
