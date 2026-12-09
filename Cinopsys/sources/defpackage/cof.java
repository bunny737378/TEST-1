package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class cof {
    public final eo3 a;
    public final qpb b;

    public cof(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new qpb("simkl_custom_lists_all");
    }

    public static qpb b(String str) {
        return new qpb(bjb.p("simkl_rated_", str));
    }

    public static qpb c(String str) {
        return new qpb(bjb.p("simkl_removed_", str));
    }

    public static qpb h(String str) {
        return new qpb(bjb.p("simkl_all_", str));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        nnf nnfVar;
        if (la3Var instanceof nnf) {
            nnfVar = (nnf) la3Var;
            int i = nnfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nnfVar.x = i - Integer.MIN_VALUE;
            } else {
                nnfVar = new nnf(this, la3Var);
            }
        } else {
            nnfVar = new nnf(this, la3Var);
        }
        Object obj = nnfVar.v;
        int i2 = nnfVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            t6a t6aVar = new t6a(this, ja3Var, (byte) 27);
            nnfVar.x = 1;
            Object objE = jn4.E(this.a, t6aVar, nnfVar);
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
    public final Object d(String str, String str2, la3 la3Var) {
        xnf xnfVar;
        if (la3Var instanceof xnf) {
            xnfVar = (xnf) la3Var;
            int i = xnfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xnfVar.x = i - Integer.MIN_VALUE;
            } else {
                xnfVar = new xnf(this, la3Var);
            }
        } else {
            xnfVar = new xnf(this, la3Var);
        }
        Object obj = xnfVar.v;
        int i2 = xnfVar.x;
        if (i2 == 0) {
            d26.N(obj);
            ynf ynfVar = new ynf(this, str, str2, null, (byte) 0);
            xnfVar.x = 1;
            Object objE = jn4.E(this.a, ynfVar, xnfVar);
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
    public final Object e(String str, la3 la3Var) {
        znf znfVar;
        if (la3Var instanceof znf) {
            znfVar = (znf) la3Var;
            int i = znfVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                znfVar.x = i - Integer.MIN_VALUE;
            } else {
                znfVar = new znf(this, la3Var);
            }
        } else {
            znfVar = new znf(this, la3Var);
        }
        Object obj = znfVar.v;
        int i2 = znfVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ryd rydVar = new ryd((byte) 6, ja3Var, this, str);
            znfVar.x = 1;
            Object objE = jn4.E(this.a, rydVar, znfVar);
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
    public final Object f(String str, String str2, la3 la3Var) {
        aof aofVar;
        if (la3Var instanceof aof) {
            aofVar = (aof) la3Var;
            int i = aofVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                aofVar.x = i - Integer.MIN_VALUE;
            } else {
                aofVar = new aof(this, la3Var);
            }
        } else {
            aofVar = new aof(this, la3Var);
        }
        Object obj = aofVar.v;
        int i2 = aofVar.x;
        if (i2 == 0) {
            d26.N(obj);
            ynf ynfVar = new ynf(this, str, str2, null, (byte) 1);
            aofVar.x = 1;
            Object objE = jn4.E(this.a, ynfVar, aofVar);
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
    public final Object g(String str, String str2, la3 la3Var) {
        bof bofVar;
        if (la3Var instanceof bof) {
            bofVar = (bof) la3Var;
            int i = bofVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bofVar.x = i - Integer.MIN_VALUE;
            } else {
                bofVar = new bof(this, la3Var);
            }
        } else {
            bofVar = new bof(this, la3Var);
        }
        Object obj = bofVar.v;
        int i2 = bofVar.x;
        if (i2 == 0) {
            d26.N(obj);
            ynf ynfVar = new ynf(this, str, str2, null, (byte) 2);
            bofVar.x = 1;
            Object objE = jn4.E(this.a, ynfVar, bofVar);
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
