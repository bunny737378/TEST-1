package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class lj0 implements mj0 {
    public static final lj0 a = new lj0();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(bzc bzcVar, kv6 kv6Var, la3 la3Var) {
        kj0 kj0Var;
        if (la3Var instanceof kj0) {
            kj0Var = (kj0) la3Var;
            int i = kj0Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                kj0Var.y = i - Integer.MIN_VALUE;
            } else {
                kj0Var = new kj0(this, la3Var);
            }
        } else {
            kj0Var = new kj0(this, la3Var);
        }
        Object objB = kj0Var.w;
        int i2 = kj0Var.y;
        if (i2 == 0) {
            d26.N(objB);
            kj0Var.v = kv6Var;
            kj0Var.y = 1;
            objB = bzcVar.b(kv6Var, kj0Var);
            Object obj = jc3.q;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kv6Var = kj0Var.v;
            d26.N(objB);
        }
        pv6 pv6Var = (pv6) objB;
        if (pv6Var instanceof lfg) {
            lfg lfgVar = (lfg) pv6Var;
            return new gj0(nal.d(lfgVar.a, kv6Var.a), lfgVar);
        }
        if (!(pv6Var instanceof by4)) {
            qp3.c();
            return null;
        }
        by4 by4Var = (by4) pv6Var;
        qt6 qt6Var = by4Var.a;
        return new ej0(qt6Var != null ? nal.d(qt6Var, kv6Var.a) : null, by4Var);
    }
}
