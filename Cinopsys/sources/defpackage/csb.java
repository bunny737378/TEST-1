package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class csb {
    public static final qpb f = new qpb("crash_reporting_enabled");
    public static final qpb g = new qpb("analytics_enabled");
    public static final qpb h = new qpb("notifications_enabled");
    public static final qpb i = new qpb("notification_timing");
    public static final qpb j = new qpb("anonymous_user_id");
    public final eo3 a;
    public final bg9 b;
    public final xrb c;
    public final xrb d;
    public final xrb e;

    public csb(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new bg9(eo3Var.b(), (byte) 29);
        this.c = new xrb(eo3Var.b(), (byte) 0);
        this.d = new xrb(eo3Var.b(), (byte) 1);
        this.e = new xrb(eo3Var.b(), (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ja3 ja3Var) {
        orb orbVar;
        if (ja3Var instanceof orb) {
            orbVar = (orb) ja3Var;
            int i2 = orbVar.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                orbVar.y = i2 - Integer.MIN_VALUE;
            } else {
                orbVar = new orb(this, ja3Var);
            }
        } else {
            orbVar = new orb(this, ja3Var);
        }
        Object objV = orbVar.w;
        int i3 = orbVar.y;
        ja3 ja3Var2 = null;
        eo3 eo3Var = this.a;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objV);
            rg5 rg5VarB = eo3Var.b();
            orbVar.y = 1;
            objV = bf3.v(rg5VarB, orbVar);
            if (objV != jc3Var) {
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            String str = orbVar.v;
            d26.N(objV);
            return str;
        }
        d26.N(objV);
        String str2 = (String) ((t3a) objV).c(j);
        if (str2 != null) {
            return str2;
        }
        String strConcat = "anon_".concat(xcg.x1(12, bn1.Y().toString()));
        kb8 kb8Var = new kb8(strConcat, ja3Var2, (byte) 22);
        orbVar.v = strConcat;
        orbVar.y = 2;
        return jn4.E(eo3Var, kb8Var, orbVar) == jc3Var ? jc3Var : strConcat;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, la3 la3Var) {
        prb prbVar;
        if (la3Var instanceof prb) {
            prbVar = (prb) la3Var;
            int i2 = prbVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                prbVar.x = i2 - Integer.MIN_VALUE;
            } else {
                prbVar = new prb(this, la3Var);
            }
        } else {
            prbVar = new prb(this, la3Var);
        }
        Object obj = prbVar.v;
        int i3 = prbVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 13);
            prbVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, prbVar);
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
        qrb qrbVar;
        if (la3Var instanceof qrb) {
            qrbVar = (qrb) la3Var;
            int i2 = qrbVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qrbVar.x = i2 - Integer.MIN_VALUE;
            } else {
                qrbVar = new qrb(this, la3Var);
            }
        } else {
            qrbVar = new qrb(this, la3Var);
        }
        Object obj = qrbVar.v;
        int i3 = qrbVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 14);
            qrbVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, qrbVar);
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
    public final Object d(sja sjaVar, la3 la3Var) {
        rrb rrbVar;
        if (la3Var instanceof rrb) {
            rrbVar = (rrb) la3Var;
            int i2 = rrbVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rrbVar.x = i2 - Integer.MIN_VALUE;
            } else {
                rrbVar = new rrb(this, la3Var);
            }
        } else {
            rrbVar = new rrb(this, la3Var);
        }
        Object obj = rrbVar.v;
        int i3 = rrbVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            t6a t6aVar = new t6a(sjaVar, ja3Var, (byte) 7);
            rrbVar.x = 1;
            Object objE = jn4.E(this.a, t6aVar, rrbVar);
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
        srb srbVar;
        if (la3Var instanceof srb) {
            srbVar = (srb) la3Var;
            int i2 = srbVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                srbVar.x = i2 - Integer.MIN_VALUE;
            } else {
                srbVar = new srb(this, la3Var);
            }
        } else {
            srbVar = new srb(this, la3Var);
        }
        Object obj = srbVar.v;
        int i3 = srbVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 15);
            srbVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, srbVar);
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
