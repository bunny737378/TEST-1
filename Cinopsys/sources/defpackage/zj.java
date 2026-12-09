package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zj {
    public static final qpb h = new qpb("ignore_leading_articles_in_title_sort");
    public static final qpb i = new qpb("show_background_gradients");
    public static final qpb j = new qpb("in_app_trailer_player");
    public static final qpb k = new qpb("haptics_enabled");
    public static final qpb l = new qpb("celebrate_achievements");
    public static final qpb m = new qpb("liquid_glass_enabled");
    public final eo3 a;
    public final nj b;
    public final nj c;
    public final nj d;
    public final nj e;
    public final nj f;
    public final yj g;

    public zj(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        byte b = 0;
        this.b = new nj(eo3Var.b(), b);
        this.c = new nj(eo3Var.b(), (byte) 1);
        this.d = new nj(eo3Var.b(), (byte) 2);
        this.e = new nj(eo3Var.b(), (byte) 3);
        this.f = new nj(eo3Var.b(), (byte) 4);
        this.g = new yj(eo3Var.b(), b);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, la3 la3Var) {
        ej ejVar;
        if (la3Var instanceof ej) {
            ejVar = (ej) la3Var;
            int i2 = ejVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ejVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ejVar = new ej(this, la3Var);
            }
        } else {
            ejVar = new ej(this, la3Var);
        }
        Object obj = ejVar.v;
        int i3 = ejVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 0);
            ejVar.x = 1;
            Object objE = jn4.E(this.a, fjVar, ejVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, la3 la3Var) {
        gj gjVar;
        if (la3Var instanceof gj) {
            gjVar = (gj) la3Var;
            int i2 = gjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                gjVar = new gj(this, la3Var);
            }
        } else {
            gjVar = new gj(this, la3Var);
        }
        Object obj = gjVar.v;
        int i3 = gjVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, b);
            gjVar.x = 1;
            Object objE = jn4.E(this.a, fjVar, gjVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(boolean z, la3 la3Var) {
        hj hjVar;
        if (la3Var instanceof hj) {
            hjVar = (hj) la3Var;
            int i2 = hjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                hjVar = new hj(this, la3Var);
            }
        } else {
            hjVar = new hj(this, la3Var);
        }
        Object obj = hjVar.v;
        int i3 = hjVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 2);
            hjVar.x = 1;
            Object objE = jn4.E(this.a, fjVar, hjVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(boolean z, la3 la3Var) {
        ij ijVar;
        if (la3Var instanceof ij) {
            ijVar = (ij) la3Var;
            int i2 = ijVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ijVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ijVar = new ij(this, la3Var);
            }
        } else {
            ijVar = new ij(this, la3Var);
        }
        Object obj = ijVar.v;
        int i3 = ijVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 3);
            ijVar.x = 1;
            Object objE = jn4.E(this.a, fjVar, ijVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(boolean z, la3 la3Var) {
        jj jjVar;
        if (la3Var instanceof jj) {
            jjVar = (jj) la3Var;
            int i2 = jjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                jjVar = new jj(this, la3Var);
            }
        } else {
            jjVar = new jj(this, la3Var);
        }
        Object obj = jjVar.v;
        int i3 = jjVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 4);
            jjVar.x = 1;
            Object objE = jn4.E(this.a, fjVar, jjVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(boolean z, la3 la3Var) {
        kj kjVar;
        if (la3Var instanceof kj) {
            kjVar = (kj) la3Var;
            int i2 = kjVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kjVar.x = i2 - Integer.MIN_VALUE;
            } else {
                kjVar = new kj(this, la3Var);
            }
        } else {
            kjVar = new kj(this, la3Var);
        }
        Object obj = kjVar.v;
        int i3 = kjVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 5);
            kjVar.x = 1;
            Object objE = jn4.E(this.a, fjVar, kjVar);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
