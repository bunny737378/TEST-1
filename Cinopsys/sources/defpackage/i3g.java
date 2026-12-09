package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i3g {
    public static final qpb c = new qpb("spoiler_hide_episode_titles");
    public static final qpb d = new qpb("spoiler_hide_episode_overviews");
    public static final qpb e = new qpb("spoiler_hide_episode_stills");
    public static final qpb f = new qpb("spoiler_hide_ratings");
    public static final qpb g = new qpb("spoiler_tap_to_reveal");
    public final eo3 a;
    public final xrb b;

    public i3g(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new xrb(eo3Var.b(), (byte) 15);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, la3 la3Var) {
        b3g b3gVar;
        if (la3Var instanceof b3g) {
            b3gVar = (b3g) la3Var;
            int i = b3gVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                b3gVar.x = i - Integer.MIN_VALUE;
            } else {
                b3gVar = new b3g(this, la3Var);
            }
        } else {
            b3gVar = new b3g(this, la3Var);
        }
        Object obj = b3gVar.v;
        int i2 = b3gVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z, ja3Var, (byte) 8);
            b3gVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, b3gVar);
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
    public final Object b(boolean z, la3 la3Var) {
        c3g c3gVar;
        if (la3Var instanceof c3g) {
            c3gVar = (c3g) la3Var;
            int i = c3gVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                c3gVar.x = i - Integer.MIN_VALUE;
            } else {
                c3gVar = new c3g(this, la3Var);
            }
        } else {
            c3gVar = new c3g(this, la3Var);
        }
        Object obj = c3gVar.v;
        int i2 = c3gVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z, ja3Var, (byte) 9);
            c3gVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, c3gVar);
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
    public final Object c(boolean z, la3 la3Var) {
        d3g d3gVar;
        if (la3Var instanceof d3g) {
            d3gVar = (d3g) la3Var;
            int i = d3gVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                d3gVar.x = i - Integer.MIN_VALUE;
            } else {
                d3gVar = new d3g(this, la3Var);
            }
        } else {
            d3gVar = new d3g(this, la3Var);
        }
        Object obj = d3gVar.v;
        int i2 = d3gVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z, ja3Var, (byte) 10);
            d3gVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, d3gVar);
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
    public final Object d(boolean z, la3 la3Var) {
        e3g e3gVar;
        if (la3Var instanceof e3g) {
            e3gVar = (e3g) la3Var;
            int i = e3gVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                e3gVar.x = i - Integer.MIN_VALUE;
            } else {
                e3gVar = new e3g(this, la3Var);
            }
        } else {
            e3gVar = new e3g(this, la3Var);
        }
        Object obj = e3gVar.v;
        int i2 = e3gVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z, ja3Var, (byte) 11);
            e3gVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, e3gVar);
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
    public final Object e(boolean z, la3 la3Var) {
        f3g f3gVar;
        if (la3Var instanceof f3g) {
            f3gVar = (f3g) la3Var;
            int i = f3gVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                f3gVar.x = i - Integer.MIN_VALUE;
            } else {
                f3gVar = new f3g(this, la3Var);
            }
        } else {
            f3gVar = new f3g(this, la3Var);
        }
        Object obj = f3gVar.v;
        int i2 = f3gVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z, ja3Var, (byte) 12);
            f3gVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, f3gVar);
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
