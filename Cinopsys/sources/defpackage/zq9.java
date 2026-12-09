package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zq9 {
    public static final qpb d = new qpb("moderation_terms_accepted");
    public static final qpb e = new qpb("moderation_pending_reports");
    public final eo3 a;
    public final yj b;
    public final yj c;

    public zq9(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new yj(eo3Var.b(), (byte) 9);
        this.c = new yj(eo3Var.b(), (byte) 10);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        rq9 rq9Var;
        if (la3Var instanceof rq9) {
            rq9Var = (rq9) la3Var;
            int i = rq9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rq9Var.x = i - Integer.MIN_VALUE;
            } else {
                rq9Var = new rq9(this, la3Var);
            }
        } else {
            rq9Var = new rq9(this, la3Var);
        }
        Object obj = rq9Var.v;
        int i2 = rq9Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            va8 va8Var = new va8(2, ja3Var, (byte) 18);
            rq9Var.x = 1;
            Object objE = jn4.E(this.a, va8Var, rq9Var);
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
    public final Object b(String str, la3 la3Var) {
        sq9 sq9Var;
        if (la3Var instanceof sq9) {
            sq9Var = (sq9) la3Var;
            int i = sq9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                sq9Var.x = i - Integer.MIN_VALUE;
            } else {
                sq9Var = new sq9(this, la3Var);
            }
        } else {
            sq9Var = new sq9(this, la3Var);
        }
        Object obj = sq9Var.v;
        int i2 = sq9Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 5);
            sq9Var.x = 1;
            Object objE = jn4.E(this.a, kb8Var, sq9Var);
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
    public final Object c(String str, la3 la3Var) {
        tq9 tq9Var;
        if (la3Var instanceof tq9) {
            tq9Var = (tq9) la3Var;
            int i = tq9Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tq9Var.x = i - Integer.MIN_VALUE;
            } else {
                tq9Var = new tq9(this, la3Var);
            }
        } else {
            tq9Var = new tq9(this, la3Var);
        }
        Object obj = tq9Var.v;
        int i2 = tq9Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 6);
            tq9Var.x = 1;
            Object objE = jn4.E(this.a, kb8Var, tq9Var);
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
