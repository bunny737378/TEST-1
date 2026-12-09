package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l7h {
    public static final qpb h = new qpb("theme_mode");
    public static final qpb i = new qpb("accent_theme");
    public static final qpb j = new qpb("navigation_style");
    public static final qpb k = new qpb("accent_per_service");
    public static final qpb l = new qpb("festive_enabled");
    public static final qpb m = new qpb("festive_last_opening_day");
    public static final qpb n = new qpb("active_backend");
    public final eo3 a;
    public final oyc b;
    public final oyc c;
    public final oyc d;
    public final oyc e;
    public final oyc f;
    public final nwf g;

    public l7h(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        ksg ksgVar = new ksg(eo3Var.b(), (byte) 5);
        ay3 ay3Var = xc4.a;
        rg5 rg5VarK = qgl.K(ksgVar, gx3.u);
        q6h q6hVar = q6h.x;
        i4 i4Var = i4.u;
        np4 np4Var = np4.q;
        j7a j7aVar = j7a.u;
        m7h m7hVar = new m7h(q6hVar, i4Var, false, np4Var, j7aVar, true, false);
        jy1 jy1Var = nqe.a;
        oyc oycVarW = rn3.W(rg5VarK, hc3Var, jy1Var, m7hVar);
        this.b = oycVarW;
        this.c = rn3.W(new ob2(oycVarW, (byte) 2), hc3Var, jy1Var, q6hVar);
        this.d = rn3.W(new ob2(oycVarW, (byte) 3), hc3Var, jy1Var, i4Var);
        this.e = rn3.W(new ob2(oycVarW, (byte) 4), hc3Var, jy1Var, j7aVar);
        this.f = rn3.W(new f9(oycVarW, (byte) 5), hc3Var, jy1Var, Boolean.TRUE);
        this.g = new nwf(eo3Var.b(), (byte) 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        r6h r6hVar;
        if (la3Var instanceof r6h) {
            r6hVar = (r6h) la3Var;
            int i2 = r6hVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r6hVar.x = i2 - Integer.MIN_VALUE;
            } else {
                r6hVar = new r6h(this, la3Var);
            }
        } else {
            r6hVar = new r6h(this, la3Var);
        }
        Object obj = r6hVar.v;
        int i3 = r6hVar.x;
        if (i3 == 0) {
            d26.N(obj);
            pse pseVar = new pse((byte) 28);
            r6hVar.x = 1;
            Object objE = jn4.E(this.a, pseVar, r6hVar);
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
        s6h s6hVar;
        if (la3Var instanceof s6h) {
            s6hVar = (s6h) la3Var;
            int i2 = s6hVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s6hVar.x = i2 - Integer.MIN_VALUE;
            } else {
                s6hVar = new s6h(this, la3Var);
            }
        } else {
            s6hVar = new s6h(this, la3Var);
        }
        Object obj = s6hVar.v;
        int i3 = s6hVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z, ja3Var, (byte) 21);
            s6hVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, s6hVar);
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
    public final Object c(i4 i4Var, la3 la3Var) {
        t6h t6hVar;
        if (la3Var instanceof t6h) {
            t6hVar = (t6h) la3Var;
            int i2 = t6hVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t6hVar.x = i2 - Integer.MIN_VALUE;
            } else {
                t6hVar = new t6h(this, la3Var);
            }
        } else {
            t6hVar = new t6h(this, la3Var);
        }
        Object obj = t6hVar.v;
        int i3 = t6hVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(obj);
            ale aleVar = new ale(i4Var, ja3Var, b);
            t6hVar.x = 1;
            Object objE = jn4.E(this.a, aleVar, t6hVar);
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
        u6h u6hVar;
        if (la3Var instanceof u6h) {
            u6hVar = (u6h) la3Var;
            int i2 = u6hVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                u6hVar.x = i2 - Integer.MIN_VALUE;
            } else {
                u6hVar = new u6h(this, la3Var);
            }
        } else {
            u6hVar = new u6h(this, la3Var);
        }
        Object obj = u6hVar.v;
        int i3 = u6hVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z, ja3Var, (byte) 22);
            u6hVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, u6hVar);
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
    public final Object e(String str, la3 la3Var) {
        v6h v6hVar;
        if (la3Var instanceof v6h) {
            v6hVar = (v6h) la3Var;
            int i2 = v6hVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                v6hVar.x = i2 - Integer.MIN_VALUE;
            } else {
                v6hVar = new v6h(this, la3Var);
            }
        } else {
            v6hVar = new v6h(this, la3Var);
        }
        Object obj = v6hVar.v;
        int i3 = v6hVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            sse sseVar = new sse(str, ja3Var, (byte) 18);
            v6hVar.x = 1;
            Object objE = jn4.E(this.a, sseVar, v6hVar);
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
    public final Object f(j7a j7aVar, la3 la3Var) {
        w6h w6hVar;
        if (la3Var instanceof w6h) {
            w6hVar = (w6h) la3Var;
            int i2 = w6hVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                w6hVar.x = i2 - Integer.MIN_VALUE;
            } else {
                w6hVar = new w6h(this, la3Var);
            }
        } else {
            w6hVar = new w6h(this, la3Var);
        }
        Object obj = w6hVar.v;
        int i3 = w6hVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            lhg lhgVar = new lhg(j7aVar, ja3Var, (byte) 8);
            w6hVar.x = 1;
            Object objE = jn4.E(this.a, lhgVar, w6hVar);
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
    public final Object g(wv0 wv0Var, i4 i4Var, la3 la3Var) {
        x6h x6hVar;
        if (la3Var instanceof x6h) {
            x6hVar = (x6h) la3Var;
            int i2 = x6hVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x6hVar.x = i2 - Integer.MIN_VALUE;
            } else {
                x6hVar = new x6h(this, la3Var);
            }
        } else {
            x6hVar = new x6h(this, la3Var);
        }
        Object obj = x6hVar.v;
        int i3 = x6hVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ryd rydVar = new ryd((byte) 13, ja3Var, wv0Var, i4Var);
            x6hVar.x = 1;
            Object objE = jn4.E(this.a, rydVar, x6hVar);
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
    public final Object h(q6h q6hVar, la3 la3Var) {
        y6h y6hVar;
        if (la3Var instanceof y6h) {
            y6hVar = (y6h) la3Var;
            int i2 = y6hVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y6hVar.x = i2 - Integer.MIN_VALUE;
            } else {
                y6hVar = new y6h(this, la3Var);
            }
        } else {
            y6hVar = new y6h(this, la3Var);
        }
        Object obj = y6hVar.v;
        int i3 = y6hVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            lhg lhgVar = new lhg(q6hVar, ja3Var, (byte) 9);
            y6hVar.x = 1;
            Object objE = jn4.E(this.a, lhgVar, y6hVar);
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
