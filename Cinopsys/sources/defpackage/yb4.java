package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yb4 {
    public static final qpb m = new qpb("discover_hide_watched_movies");
    public static final qpb n = new qpb("discover_hide_watched_shows");
    public static final qpb o = new qpb("discover_hide_watched_anime");
    public static final qpb p = new qpb("discover_hide_watching_shows");
    public static final qpb q = new qpb("discover_hide_watching_anime");
    public static final qpb r = new qpb("discover_hide_watchlist_movies");
    public static final qpb s = new qpb("discover_hide_watchlist_shows");
    public static final qpb t = new qpb("discover_hide_watchlist_anime");
    public static final qpb u = new qpb("discover_hide_collected_movies");
    public static final qpb v = new qpb("discover_hide_collected_shows");
    public static final qpb w = new qpb("discover_hide_collected_anime");
    public final eo3 a;
    public final oyc b;
    public final oyc c;
    public final oyc d;
    public final oyc e;
    public final oyc f;
    public final oyc g;
    public final oyc h;
    public final oyc i;
    public final oyc j;
    public final oyc k;
    public final oyc l;

    public yb4(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        ba1 ba1Var = new ba1(eo3Var.b(), (byte) 6);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        rg5 rg5VarK = qgl.K(ba1Var, gx3Var);
        Boolean bool = Boolean.FALSE;
        jy1 jy1Var = nqe.a;
        this.b = rn3.W(rg5VarK, hc3Var, jy1Var, bool);
        this.c = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 7), gx3Var), hc3Var, jy1Var, bool);
        this.d = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 8), gx3Var), hc3Var, jy1Var, bool);
        this.e = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 9), gx3Var), hc3Var, jy1Var, bool);
        this.f = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 10), gx3Var), hc3Var, jy1Var, bool);
        this.g = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 11), gx3Var), hc3Var, jy1Var, bool);
        this.h = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 12), gx3Var), hc3Var, jy1Var, bool);
        this.i = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 13), gx3Var), hc3Var, jy1Var, bool);
        this.j = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 14), gx3Var), hc3Var, jy1Var, bool);
        this.k = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 4), gx3Var), hc3Var, jy1Var, bool);
        this.l = rn3.W(qgl.K(new ba1(eo3Var.b(), (byte) 5), gx3Var), hc3Var, jy1Var, bool);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, la3 la3Var) {
        qa4 qa4Var;
        if (la3Var instanceof qa4) {
            qa4Var = (qa4) la3Var;
            int i = qa4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qa4Var.x = i - Integer.MIN_VALUE;
            } else {
                qa4Var = new qa4(this, la3Var);
            }
        } else {
            qa4Var = new qa4(this, la3Var);
        }
        Object obj = qa4Var.v;
        int i2 = qa4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 21);
            qa4Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, qa4Var);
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
        ra4 ra4Var;
        if (la3Var instanceof ra4) {
            ra4Var = (ra4) la3Var;
            int i = ra4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ra4Var.x = i - Integer.MIN_VALUE;
            } else {
                ra4Var = new ra4(this, la3Var);
            }
        } else {
            ra4Var = new ra4(this, la3Var);
        }
        Object obj = ra4Var.v;
        int i2 = ra4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 22);
            ra4Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, ra4Var);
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
        sa4 sa4Var;
        if (la3Var instanceof sa4) {
            sa4Var = (sa4) la3Var;
            int i = sa4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                sa4Var.x = i - Integer.MIN_VALUE;
            } else {
                sa4Var = new sa4(this, la3Var);
            }
        } else {
            sa4Var = new sa4(this, la3Var);
        }
        Object obj = sa4Var.v;
        int i2 = sa4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 23);
            sa4Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, sa4Var);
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
        ta4 ta4Var;
        if (la3Var instanceof ta4) {
            ta4Var = (ta4) la3Var;
            int i = ta4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ta4Var.x = i - Integer.MIN_VALUE;
            } else {
                ta4Var = new ta4(this, la3Var);
            }
        } else {
            ta4Var = new ta4(this, la3Var);
        }
        Object obj = ta4Var.v;
        int i2 = ta4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 24);
            ta4Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, ta4Var);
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
        ua4 ua4Var;
        if (la3Var instanceof ua4) {
            ua4Var = (ua4) la3Var;
            int i = ua4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ua4Var.x = i - Integer.MIN_VALUE;
            } else {
                ua4Var = new ua4(this, la3Var);
            }
        } else {
            ua4Var = new ua4(this, la3Var);
        }
        Object obj = ua4Var.v;
        int i2 = ua4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 25);
            ua4Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, ua4Var);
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
    public final Object f(boolean z, la3 la3Var) {
        va4 va4Var;
        if (la3Var instanceof va4) {
            va4Var = (va4) la3Var;
            int i = va4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                va4Var.x = i - Integer.MIN_VALUE;
            } else {
                va4Var = new va4(this, la3Var);
            }
        } else {
            va4Var = new va4(this, la3Var);
        }
        Object obj = va4Var.v;
        int i2 = va4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 26);
            va4Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, va4Var);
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
    public final Object g(boolean z, la3 la3Var) {
        wa4 wa4Var;
        if (la3Var instanceof wa4) {
            wa4Var = (wa4) la3Var;
            int i = wa4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wa4Var.x = i - Integer.MIN_VALUE;
            } else {
                wa4Var = new wa4(this, la3Var);
            }
        } else {
            wa4Var = new wa4(this, la3Var);
        }
        Object obj = wa4Var.v;
        int i2 = wa4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 27);
            wa4Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, wa4Var);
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
    public final Object h(boolean z, la3 la3Var) {
        xa4 xa4Var;
        if (la3Var instanceof xa4) {
            xa4Var = (xa4) la3Var;
            int i = xa4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xa4Var.x = i - Integer.MIN_VALUE;
            } else {
                xa4Var = new xa4(this, la3Var);
            }
        } else {
            xa4Var = new xa4(this, la3Var);
        }
        Object obj = xa4Var.v;
        int i2 = xa4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 28);
            xa4Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, xa4Var);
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
    public final Object i(boolean z, la3 la3Var) {
        ya4 ya4Var;
        if (la3Var instanceof ya4) {
            ya4Var = (ya4) la3Var;
            int i = ya4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ya4Var.x = i - Integer.MIN_VALUE;
            } else {
                ya4Var = new ya4(this, la3Var);
            }
        } else {
            ya4Var = new ya4(this, la3Var);
        }
        Object obj = ya4Var.v;
        int i2 = ya4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 29);
            ya4Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, ya4Var);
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
    public final Object j(boolean z, la3 la3Var) {
        za4 za4Var;
        if (la3Var instanceof za4) {
            za4Var = (za4) la3Var;
            int i = za4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                za4Var.x = i - Integer.MIN_VALUE;
            } else {
                za4Var = new za4(this, la3Var);
            }
        } else {
            za4Var = new za4(this, la3Var);
        }
        Object obj = za4Var.v;
        int i2 = za4Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 0);
            za4Var.x = 1;
            Object objE = jn4.E(this.a, ab4Var, za4Var);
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
    public final Object k(boolean z, la3 la3Var) {
        bb4 bb4Var;
        if (la3Var instanceof bb4) {
            bb4Var = (bb4) la3Var;
            int i = bb4Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bb4Var.x = i - Integer.MIN_VALUE;
            } else {
                bb4Var = new bb4(this, la3Var);
            }
        } else {
            bb4Var = new bb4(this, la3Var);
        }
        Object obj = bb4Var.v;
        int i2 = bb4Var.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, b);
            bb4Var.x = 1;
            Object objE = jn4.E(this.a, ab4Var, bb4Var);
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
