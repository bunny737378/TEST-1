package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class l0f {
    public static final qpb l = new qpb("include_specials");
    public static final qpb m = new qpb("exclude_hidden_from_stats");
    public static final qpb n = new qpb("show_watchlist_in_watching");
    public static final qpb o = new qpb("seasons_ascending");
    public static final qpb p = new qpb("episodes_ascending");
    public static final qpb q = new qpb("show_upcoming_movie_notifications");
    public static final qpb r = new qpb("show_upcoming_episode_notifications");
    public static final qpb s = new qpb("notify_on_hold_episodes");
    public static final qpb t = new qpb("anime_title_language");
    public static final qpb u = new qpb("seasons_layout_style");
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

    public l0f(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        xrb xrbVar = new xrb(eo3Var.b(), (byte) 6);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        rg5 rg5VarK = qgl.K(xrbVar, gx3Var);
        Boolean bool = Boolean.FALSE;
        jy1 jy1Var = nqe.a;
        this.b = rn3.W(rg5VarK, hc3Var, jy1Var, bool);
        this.c = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 7), gx3Var), hc3Var, jy1Var, bool);
        this.d = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 8), gx3Var), hc3Var, jy1Var, bool);
        this.e = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 9), gx3Var), hc3Var, jy1Var, bool);
        rg5 rg5VarK2 = qgl.K(new xrb(eo3Var.b(), (byte) 10), gx3Var);
        Boolean bool2 = Boolean.TRUE;
        this.f = rn3.W(rg5VarK2, hc3Var, jy1Var, bool2);
        this.g = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 11), gx3Var), hc3Var, jy1Var, bool2);
        this.h = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 12), gx3Var), hc3Var, jy1Var, bool2);
        this.i = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 13), gx3Var), hc3Var, jy1Var, bool2);
        this.j = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 14), gx3Var), hc3Var, jy1Var, v30.u);
        this.k = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 5), gx3Var), hc3Var, jy1Var, r0e.u);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(v30 v30Var, la3 la3Var) {
        gze gzeVar;
        if (la3Var instanceof gze) {
            gzeVar = (gze) la3Var;
            int i = gzeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                gzeVar.x = i - Integer.MIN_VALUE;
            } else {
                gzeVar = new gze(this, la3Var);
            }
        } else {
            gzeVar = new gze(this, la3Var);
        }
        Object obj = gzeVar.v;
        int i2 = gzeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            t6a t6aVar = new t6a(v30Var, ja3Var, (byte) 24);
            gzeVar.x = 1;
            Object objE = jn4.E(this.a, t6aVar, gzeVar);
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
        hze hzeVar;
        if (la3Var instanceof hze) {
            hzeVar = (hze) la3Var;
            int i = hzeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                hzeVar.x = i - Integer.MIN_VALUE;
            } else {
                hzeVar = new hze(this, la3Var);
            }
        } else {
            hzeVar = new hze(this, la3Var);
        }
        Object obj = hzeVar.v;
        int i2 = hzeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 24);
            hzeVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, hzeVar);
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
        ize izeVar;
        if (la3Var instanceof ize) {
            izeVar = (ize) la3Var;
            int i = izeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                izeVar.x = i - Integer.MIN_VALUE;
            } else {
                izeVar = new ize(this, la3Var);
            }
        } else {
            izeVar = new ize(this, la3Var);
        }
        Object obj = izeVar.v;
        int i2 = izeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 25);
            izeVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, izeVar);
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
        jze jzeVar;
        if (la3Var instanceof jze) {
            jzeVar = (jze) la3Var;
            int i = jzeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jzeVar.x = i - Integer.MIN_VALUE;
            } else {
                jzeVar = new jze(this, la3Var);
            }
        } else {
            jzeVar = new jze(this, la3Var);
        }
        Object obj = jzeVar.v;
        int i2 = jzeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 26);
            jzeVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, jzeVar);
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
        kze kzeVar;
        if (la3Var instanceof kze) {
            kzeVar = (kze) la3Var;
            int i = kzeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kzeVar.x = i - Integer.MIN_VALUE;
            } else {
                kzeVar = new kze(this, la3Var);
            }
        } else {
            kzeVar = new kze(this, la3Var);
        }
        Object obj = kzeVar.v;
        int i2 = kzeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 27);
            kzeVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, kzeVar);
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
        lze lzeVar;
        if (la3Var instanceof lze) {
            lzeVar = (lze) la3Var;
            int i = lzeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lzeVar.x = i - Integer.MIN_VALUE;
            } else {
                lzeVar = new lze(this, la3Var);
            }
        } else {
            lzeVar = new lze(this, la3Var);
        }
        Object obj = lzeVar.v;
        int i2 = lzeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 28);
            lzeVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, lzeVar);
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
    public final Object g(r0e r0eVar, la3 la3Var) {
        mze mzeVar;
        if (la3Var instanceof mze) {
            mzeVar = (mze) la3Var;
            int i = mzeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mzeVar.x = i - Integer.MIN_VALUE;
            } else {
                mzeVar = new mze(this, la3Var);
            }
        } else {
            mzeVar = new mze(this, la3Var);
        }
        Object obj = mzeVar.v;
        int i2 = mzeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            t6a t6aVar = new t6a(r0eVar, ja3Var, (byte) 25);
            mzeVar.x = 1;
            Object objE = jn4.E(this.a, t6aVar, mzeVar);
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
        nze nzeVar;
        if (la3Var instanceof nze) {
            nzeVar = (nze) la3Var;
            int i = nzeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nzeVar.x = i - Integer.MIN_VALUE;
            } else {
                nzeVar = new nze(this, la3Var);
            }
        } else {
            nzeVar = new nze(this, la3Var);
        }
        Object obj = nzeVar.v;
        int i2 = nzeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 29);
            nzeVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, nzeVar);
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
        oze ozeVar;
        if (la3Var instanceof oze) {
            ozeVar = (oze) la3Var;
            int i = ozeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ozeVar.x = i - Integer.MIN_VALUE;
            } else {
                ozeVar = new oze(this, la3Var);
            }
        } else {
            ozeVar = new oze(this, la3Var);
        }
        Object obj = ozeVar.v;
        int i2 = ozeVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z, ja3Var, (byte) 0);
            ozeVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, ozeVar);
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
        qze qzeVar;
        if (la3Var instanceof qze) {
            qzeVar = (qze) la3Var;
            int i = qzeVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qzeVar.x = i - Integer.MIN_VALUE;
            } else {
                qzeVar = new qze(this, la3Var);
            }
        } else {
            qzeVar = new qze(this, la3Var);
        }
        Object obj = qzeVar.v;
        int i2 = qzeVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z, ja3Var, b);
            qzeVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, qzeVar);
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
