package defpackage;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class jt8 {
    public static final List b;
    public static final LinkedHashMap c;
    public static final qpb d;
    public static final qpb e;
    public static final qpb f;
    public final eo3 a;

    static {
        List listO = bn1.O("watched", "plays", "ratings", "watchlist", "collection", "dropped", "lists", "structure");
        b = listO;
        int iQ = kk8.Q(rl2.t0(listO, 10));
        if (iQ < 16) {
            iQ = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
        for (Object obj : listO) {
            linkedHashMap.put(obj, new qpb(bjb.p("mdblist_initial_pull_", (String) obj)));
        }
        c = linkedHashMap;
        d = new qpb("mdblist_initial_pull_started_at");
        e = new qpb("mdblist_initial_pull_finished_at");
        f = new qpb("mdblist_hold_confirmation_reset");
    }

    public jt8(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        at8 at8Var;
        if (la3Var instanceof at8) {
            at8Var = (at8) la3Var;
            int i = at8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                at8Var.x = i - Integer.MIN_VALUE;
            } else {
                at8Var = new at8(this, la3Var);
            }
        } else {
            at8Var = new at8(this, la3Var);
        }
        Object obj = at8Var.v;
        int i2 = at8Var.x;
        if (i2 == 0) {
            d26.N(obj);
            va8 va8Var = new va8((byte) 8);
            at8Var.x = 1;
            Object objE = jn4.E(this.a, va8Var, at8Var);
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
        bt8 bt8Var;
        if (la3Var instanceof bt8) {
            bt8Var = (bt8) la3Var;
            int i = bt8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bt8Var.x = i - Integer.MIN_VALUE;
            } else {
                bt8Var = new bt8(this, la3Var);
            }
        } else {
            bt8Var = new bt8(this, la3Var);
        }
        Object objV = bt8Var.v;
        int i2 = bt8Var.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            bt8Var.x = 1;
            objV = bf3.v(rg5VarB, bt8Var);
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
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : c.entrySet()) {
            if (e77.i(t3aVar.c((qpb) entry.getValue()), Boolean.TRUE)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.keySet();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(la3 la3Var) {
        ct8 ct8Var;
        if (la3Var instanceof ct8) {
            ct8Var = (ct8) la3Var;
            int i = ct8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ct8Var.x = i - Integer.MIN_VALUE;
            } else {
                ct8Var = new ct8(this, la3Var);
            }
        } else {
            ct8Var = new ct8(this, la3Var);
        }
        Object objV = ct8Var.v;
        int i2 = ct8Var.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            ct8Var.x = 1;
            objV = bf3.v(rg5VarB, ct8Var);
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
        return Boolean.valueOf(e77.i(((t3a) objV).c(f), Boolean.TRUE));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, la3 la3Var) {
        dt8 dt8Var;
        if (la3Var instanceof dt8) {
            dt8Var = (dt8) la3Var;
            int i = dt8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                dt8Var.x = i - Integer.MIN_VALUE;
            } else {
                dt8Var = new dt8(this, la3Var);
            }
        } else {
            dt8Var = new dt8(this, la3Var);
        }
        Object obj = dt8Var.v;
        int i2 = dt8Var.x;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        if (i2 != 0) {
            if (i2 == 1) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        qpb qpbVar = (qpb) c.get(str);
        if (qpbVar != null) {
            et8 et8Var = new et8(qpbVar, ja3Var, (byte) 0);
            dt8Var.x = 1;
            Object objE = jn4.E(this.a, et8Var, dt8Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(la3 la3Var) {
        ft8 ft8Var;
        if (la3Var instanceof ft8) {
            ft8Var = (ft8) la3Var;
            int i = ft8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ft8Var.x = i - Integer.MIN_VALUE;
            } else {
                ft8Var = new ft8(this, la3Var);
            }
        } else {
            ft8Var = new ft8(this, la3Var);
        }
        Object obj = ft8Var.v;
        int i2 = ft8Var.x;
        if (i2 == 0) {
            d26.N(obj);
            va8 va8Var = new va8((byte) 9);
            ft8Var.x = 1;
            Object objE = jn4.E(this.a, va8Var, ft8Var);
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
    public final Object f(String str, la3 la3Var) {
        gt8 gt8Var;
        if (la3Var instanceof gt8) {
            gt8Var = (gt8) la3Var;
            int i = gt8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                gt8Var.x = i - Integer.MIN_VALUE;
            } else {
                gt8Var = new gt8(this, la3Var);
            }
        } else {
            gt8Var = new gt8(this, la3Var);
        }
        Object obj = gt8Var.v;
        int i2 = gt8Var.x;
        ja3 ja3Var = null;
        byte b2 = 1;
        if (i2 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, b2);
            gt8Var.x = 1;
            Object objE = jn4.E(this.a, kb8Var, gt8Var);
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
    public final Object g(String str, la3 la3Var) {
        ht8 ht8Var;
        if (la3Var instanceof ht8) {
            ht8Var = (ht8) la3Var;
            int i = ht8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ht8Var.x = i - Integer.MIN_VALUE;
            } else {
                ht8Var = new ht8(this, la3Var);
            }
        } else {
            ht8Var = new ht8(this, la3Var);
        }
        Object obj = ht8Var.v;
        int i2 = ht8Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 2);
            ht8Var.x = 1;
            Object objE = jn4.E(this.a, kb8Var, ht8Var);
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
    public final Object h(la3 la3Var) {
        it8 it8Var;
        if (la3Var instanceof it8) {
            it8Var = (it8) la3Var;
            int i = it8Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                it8Var.x = i - Integer.MIN_VALUE;
            } else {
                it8Var = new it8(this, la3Var);
            }
        } else {
            it8Var = new it8(this, la3Var);
        }
        Object objV = it8Var.v;
        int i2 = it8Var.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            it8Var.x = 1;
            objV = bf3.v(rg5VarB, it8Var);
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
        return ((t3a) objV).c(d);
    }
}
