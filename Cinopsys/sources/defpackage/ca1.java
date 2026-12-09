package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ca1 {
    public static final qpb d = new qpb("badge_show_watchlist");
    public static final qpb e = new qpb("badge_show_watching");
    public static final qpb f = new qpb("badge_show_watched");
    public static final qpb g = new qpb("badge_show_collected");
    public static final qpb h = new qpb("badge_show_favourite");
    public static final qpb i = new qpb("badge_show_note");
    public static final qpb j = new qpb("badge_show_rating");
    public static final qpb k = new qpb("badge_show_custom_list");
    public static final qpb l = new qpb("badge_show_provider_logos");
    public final eo3 a;
    public final oyc b;
    public final oyc c;

    public ca1(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        nj njVar = new nj(eo3Var.b(), (byte) 22);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        rg5 rg5VarK = qgl.K(njVar, gx3Var);
        Boolean bool = Boolean.TRUE;
        jy1 jy1Var = nqe.a;
        oyc oycVarW = rn3.W(rg5VarK, hc3Var, jy1Var, bool);
        oyc oycVarW2 = rn3.W(qgl.K(new nj(eo3Var.b(), (byte) 23), gx3Var), hc3Var, jy1Var, bool);
        oyc oycVarW3 = rn3.W(qgl.K(new nj(eo3Var.b(), (byte) 24), gx3Var), hc3Var, jy1Var, bool);
        oyc oycVarW4 = rn3.W(qgl.K(new nj(eo3Var.b(), (byte) 25), gx3Var), hc3Var, jy1Var, bool);
        oyc oycVarW5 = rn3.W(qgl.K(new nj(eo3Var.b(), (byte) 26), gx3Var), hc3Var, jy1Var, bool);
        oyc oycVarW6 = rn3.W(qgl.K(new nj(eo3Var.b(), (byte) 27), gx3Var), hc3Var, jy1Var, bool);
        oyc oycVarW7 = rn3.W(qgl.K(new nj(eo3Var.b(), (byte) 28), gx3Var), hc3Var, jy1Var, bool);
        oyc oycVarW8 = rn3.W(qgl.K(new nj(eo3Var.b(), (byte) 29), gx3Var), hc3Var, jy1Var, bool);
        this.b = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 0), gx3Var), hc3Var, jy1Var, Boolean.FALSE);
        this.c = rn3.W(qgl.K(new nw0(new rg5[]{oycVarW, oycVarW2, oycVarW3, oycVarW4, oycVarW5, oycVarW6, oycVarW7, oycVarW8}, (byte) 2), gx3Var), hc3Var, jy1Var, new sb1());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, la3 la3Var) {
        y81 y81Var;
        if (la3Var instanceof y81) {
            y81Var = (y81) la3Var;
            int i2 = y81Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y81Var.x = i2 - Integer.MIN_VALUE;
            } else {
                y81Var = new y81(this, la3Var);
            }
        } else {
            y81Var = new y81(this, la3Var);
        }
        Object obj = y81Var.v;
        int i3 = y81Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 10);
            y81Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, y81Var);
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
        z81 z81Var;
        if (la3Var instanceof z81) {
            z81Var = (z81) la3Var;
            int i2 = z81Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                z81Var.x = i2 - Integer.MIN_VALUE;
            } else {
                z81Var = new z81(this, la3Var);
            }
        } else {
            z81Var = new z81(this, la3Var);
        }
        Object obj = z81Var.v;
        int i3 = z81Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 11);
            z81Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, z81Var);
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
        a91 a91Var;
        if (la3Var instanceof a91) {
            a91Var = (a91) la3Var;
            int i2 = a91Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                a91Var.x = i2 - Integer.MIN_VALUE;
            } else {
                a91Var = new a91(this, la3Var);
            }
        } else {
            a91Var = new a91(this, la3Var);
        }
        Object obj = a91Var.v;
        int i3 = a91Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 12);
            a91Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, a91Var);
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
        b91 b91Var;
        if (la3Var instanceof b91) {
            b91Var = (b91) la3Var;
            int i2 = b91Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b91Var.x = i2 - Integer.MIN_VALUE;
            } else {
                b91Var = new b91(this, la3Var);
            }
        } else {
            b91Var = new b91(this, la3Var);
        }
        Object obj = b91Var.v;
        int i3 = b91Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 13);
            b91Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, b91Var);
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
        c91 c91Var;
        if (la3Var instanceof c91) {
            c91Var = (c91) la3Var;
            int i2 = c91Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c91Var.x = i2 - Integer.MIN_VALUE;
            } else {
                c91Var = new c91(this, la3Var);
            }
        } else {
            c91Var = new c91(this, la3Var);
        }
        Object obj = c91Var.v;
        int i3 = c91Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 14);
            c91Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, c91Var);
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
        d91 d91Var;
        if (la3Var instanceof d91) {
            d91Var = (d91) la3Var;
            int i2 = d91Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                d91Var.x = i2 - Integer.MIN_VALUE;
            } else {
                d91Var = new d91(this, la3Var);
            }
        } else {
            d91Var = new d91(this, la3Var);
        }
        Object obj = d91Var.v;
        int i3 = d91Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 15);
            d91Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, d91Var);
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
    public final Object g(boolean z, la3 la3Var) {
        e91 e91Var;
        if (la3Var instanceof e91) {
            e91Var = (e91) la3Var;
            int i2 = e91Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                e91Var.x = i2 - Integer.MIN_VALUE;
            } else {
                e91Var = new e91(this, la3Var);
            }
        } else {
            e91Var = new e91(this, la3Var);
        }
        Object obj = e91Var.v;
        int i3 = e91Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 16);
            e91Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, e91Var);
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
    public final Object h(boolean z, la3 la3Var) {
        f91 f91Var;
        if (la3Var instanceof f91) {
            f91Var = (f91) la3Var;
            int i2 = f91Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                f91Var.x = i2 - Integer.MIN_VALUE;
            } else {
                f91Var = new f91(this, la3Var);
            }
        } else {
            f91Var = new f91(this, la3Var);
        }
        Object obj = f91Var.v;
        int i3 = f91Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 17);
            f91Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, f91Var);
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
    public final Object i(boolean z, la3 la3Var) {
        g91 g91Var;
        if (la3Var instanceof g91) {
            g91Var = (g91) la3Var;
            int i2 = g91Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                g91Var.x = i2 - Integer.MIN_VALUE;
            } else {
                g91Var = new g91(this, la3Var);
            }
        } else {
            g91Var = new g91(this, la3Var);
        }
        Object obj = g91Var.v;
        int i3 = g91Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 18);
            g91Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, g91Var);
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
