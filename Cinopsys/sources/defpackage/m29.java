package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class m29 {
    public static final qpb b = new qpb("mdblist_quota_remaining");
    public static final qpb c = new qpb("mdblist_quota_daily_limit");
    public static final qpb d = new qpb("mdblist_quota_reset_at");
    public final eo3 a;

    public m29(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        j29 j29Var;
        if (la3Var instanceof j29) {
            j29Var = (j29) la3Var;
            int i = j29Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j29Var.x = i - Integer.MIN_VALUE;
            } else {
                j29Var = new j29(this, la3Var);
            }
        } else {
            j29Var = new j29(this, la3Var);
        }
        Object obj = j29Var.v;
        int i2 = j29Var.x;
        if (i2 == 0) {
            d26.N(obj);
            va8 va8Var = new va8((byte) 10);
            j29Var.x = 1;
            Object objE = jn4.E(this.a, va8Var, j29Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        k29 k29Var;
        if (la3Var instanceof k29) {
            k29Var = (k29) la3Var;
            int i = k29Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                k29Var.x = i - Integer.MIN_VALUE;
            } else {
                k29Var = new k29(this, la3Var);
            }
        } else {
            k29Var = new k29(this, la3Var);
        }
        Object objV = k29Var.v;
        int i2 = k29Var.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            k29Var.x = 1;
            objV = bf3.v(rg5VarB, k29Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        t3a t3aVar = (t3a) objV;
        Integer num = (Integer) t3aVar.c(c);
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        Integer num2 = (Integer) t3aVar.c(b);
        int iIntValue2 = num2 != null ? num2.intValue() : iIntValue;
        Long l = (Long) t3aVar.c(d);
        return new n29(iIntValue2, iIntValue, l != null ? l.longValue() : 0L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(n29 n29Var, la3 la3Var) {
        l29 l29Var;
        if (la3Var instanceof l29) {
            l29Var = (l29) la3Var;
            int i = l29Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                l29Var.x = i - Integer.MIN_VALUE;
            } else {
                l29Var = new l29(this, la3Var);
            }
        } else {
            l29Var = new l29(this, la3Var);
        }
        Object obj = l29Var.v;
        int i2 = l29Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            p6 p6Var = new p6(n29Var, ja3Var, (byte) 27);
            l29Var.x = 1;
            Object objE = jn4.E(this.a, p6Var, l29Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
