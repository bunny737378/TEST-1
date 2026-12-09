package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class yh6 {
    public static final qpb d = new qpb("last_tab_is_shows");
    public static final qpb e = new qpb("last_tab_index");
    public static final qpb f = new qpb("movie_type");
    public static final qpb g = new qpb("show_type");
    public static final qpb h = new qpb("discover_anime_type");
    public static final qpb i = new qpb("movie_genres");
    public static final qpb j = new qpb("show_genres");
    public static final qpb k = new qpb("show_network_ids");
    public static final qpb l = new qpb("has_dismissed_notification_prompt");
    public static final qpb m = new qpb("movie_advanced_filters");
    public static final qpb n = new qpb("show_advanced_filters");
    public static final qpb o = new qpb("list_sort_type");
    public static final qpb p = new qpb("list_filter_type");
    public static final qpb q = new qpb("simkl_movie_trending_window");
    public static final qpb r = new qpb("simkl_show_trending_window");
    public static final qpb s = new qpb("simkl_anime_trending_window");
    public static final qpb t = new qpb("last_discover_refresh_at");
    public final eo3 a;
    public final ba1 b;
    public final ba1 c;

    public yh6(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new ba1(eo3Var.b(), (byte) 17);
        this.c = new ba1(eo3Var.b(), (byte) 18);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, la3 la3Var) {
        dh6 dh6Var;
        if (la3Var instanceof dh6) {
            dh6Var = (dh6) la3Var;
            int i2 = dh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                dh6Var = new dh6(this, la3Var);
            }
        } else {
            dh6Var = new dh6(this, la3Var);
        }
        Object obj = dh6Var.v;
        int i3 = dh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 8);
            dh6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, dh6Var);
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
        eh6 eh6Var;
        if (la3Var instanceof eh6) {
            eh6Var = (eh6) la3Var;
            int i2 = eh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                eh6Var = new eh6(this, la3Var);
            }
        } else {
            eh6Var = new eh6(this, la3Var);
        }
        Object obj = eh6Var.v;
        int i3 = eh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 2);
            eh6Var.x = 1;
            Object objE = jn4.E(this.a, ab4Var, eh6Var);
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
    public final Object c(long j2, la3 la3Var) {
        fh6 fh6Var;
        if (la3Var instanceof fh6) {
            fh6Var = (fh6) la3Var;
            int i2 = fh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                fh6Var = new fh6(this, la3Var);
            }
        } else {
            fh6Var = new fh6(this, la3Var);
        }
        Object obj = fh6Var.v;
        int i3 = fh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j2, ja3Var, (byte) 8);
            fh6Var.x = 1;
            Object objE = jn4.E(this.a, w41Var, fh6Var);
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
    public final Object d(int i2, la3 la3Var) {
        gh6 gh6Var;
        if (la3Var instanceof gh6) {
            gh6Var = (gh6) la3Var;
            int i3 = gh6Var.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                gh6Var.x = i3 - Integer.MIN_VALUE;
            } else {
                gh6Var = new gh6(this, la3Var);
            }
        } else {
            gh6Var = new gh6(this, la3Var);
        }
        Object obj = gh6Var.v;
        int i4 = gh6Var.x;
        ja3 ja3Var = null;
        if (i4 == 0) {
            d26.N(obj);
            a7 a7Var = new a7(i2, ja3Var, (byte) 16);
            gh6Var.x = 1;
            Object objE = jn4.E(this.a, a7Var, gh6Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i4 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, la3 la3Var) {
        hh6 hh6Var;
        if (la3Var instanceof hh6) {
            hh6Var = (hh6) la3Var;
            int i2 = hh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                hh6Var = new hh6(this, la3Var);
            }
        } else {
            hh6Var = new hh6(this, la3Var);
        }
        Object obj = hh6Var.v;
        int i3 = hh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 9);
            hh6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, hh6Var);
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
    public final Object f(String str, la3 la3Var) {
        ih6 ih6Var;
        if (la3Var instanceof ih6) {
            ih6Var = (ih6) la3Var;
            int i2 = ih6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ih6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                ih6Var = new ih6(this, la3Var);
            }
        } else {
            ih6Var = new ih6(this, la3Var);
        }
        Object obj = ih6Var.v;
        int i3 = ih6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 10);
            ih6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, ih6Var);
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
    public final Object g(String str, la3 la3Var) {
        jh6 jh6Var;
        if (la3Var instanceof jh6) {
            jh6Var = (jh6) la3Var;
            int i2 = jh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                jh6Var = new jh6(this, la3Var);
            }
        } else {
            jh6Var = new jh6(this, la3Var);
        }
        Object obj = jh6Var.v;
        int i3 = jh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 11);
            jh6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, jh6Var);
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
    public final Object h(List list, la3 la3Var) {
        kh6 kh6Var;
        if (la3Var instanceof kh6) {
            kh6Var = (kh6) la3Var;
            int i2 = kh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                kh6Var = new kh6(this, la3Var);
            }
        } else {
            kh6Var = new kh6(this, la3Var);
        }
        Object obj = kh6Var.v;
        int i3 = kh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            lh6 lh6Var = new lh6(list, ja3Var, (byte) 0);
            kh6Var.x = 1;
            Object objE = jn4.E(this.a, lh6Var, kh6Var);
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
    public final Object i(String str, la3 la3Var) {
        mh6 mh6Var;
        if (la3Var instanceof mh6) {
            mh6Var = (mh6) la3Var;
            int i2 = mh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                mh6Var = new mh6(this, la3Var);
            }
        } else {
            mh6Var = new mh6(this, la3Var);
        }
        Object obj = mh6Var.v;
        int i3 = mh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 12);
            mh6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, mh6Var);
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
    public final Object j(String str, la3 la3Var) {
        nh6 nh6Var;
        if (la3Var instanceof nh6) {
            nh6Var = (nh6) la3Var;
            int i2 = nh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                nh6Var = new nh6(this, la3Var);
            }
        } else {
            nh6Var = new nh6(this, la3Var);
        }
        Object obj = nh6Var.v;
        int i3 = nh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 13);
            nh6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, nh6Var);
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
    public final Object k(List list, la3 la3Var) {
        oh6 oh6Var;
        if (la3Var instanceof oh6) {
            oh6Var = (oh6) la3Var;
            int i2 = oh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                oh6Var = new oh6(this, la3Var);
            }
        } else {
            oh6Var = new oh6(this, la3Var);
        }
        Object obj = oh6Var.v;
        int i3 = oh6Var.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(obj);
            lh6 lh6Var = new lh6(list, ja3Var, b);
            oh6Var.x = 1;
            Object objE = jn4.E(this.a, lh6Var, oh6Var);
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
    public final Object l(List list, la3 la3Var) {
        ph6 ph6Var;
        if (la3Var instanceof ph6) {
            ph6Var = (ph6) la3Var;
            int i2 = ph6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ph6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                ph6Var = new ph6(this, la3Var);
            }
        } else {
            ph6Var = new ph6(this, la3Var);
        }
        Object obj = ph6Var.v;
        int i3 = ph6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            lh6 lh6Var = new lh6(list, ja3Var, (byte) 2);
            ph6Var.x = 1;
            Object objE = jn4.E(this.a, lh6Var, ph6Var);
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
    public final Object m(String str, la3 la3Var) {
        qh6 qh6Var;
        if (la3Var instanceof qh6) {
            qh6Var = (qh6) la3Var;
            int i2 = qh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                qh6Var = new qh6(this, la3Var);
            }
        } else {
            qh6Var = new qh6(this, la3Var);
        }
        Object obj = qh6Var.v;
        int i3 = qh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 14);
            qh6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, qh6Var);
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
    public final Object n(String str, la3 la3Var) {
        rh6 rh6Var;
        if (la3Var instanceof rh6) {
            rh6Var = (rh6) la3Var;
            int i2 = rh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                rh6Var = new rh6(this, la3Var);
            }
        } else {
            rh6Var = new rh6(this, la3Var);
        }
        Object obj = rh6Var.v;
        int i3 = rh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 15);
            rh6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, rh6Var);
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
    public final Object o(String str, la3 la3Var) {
        sh6 sh6Var;
        if (la3Var instanceof sh6) {
            sh6Var = (sh6) la3Var;
            int i2 = sh6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sh6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                sh6Var = new sh6(this, la3Var);
            }
        } else {
            sh6Var = new sh6(this, la3Var);
        }
        Object obj = sh6Var.v;
        int i3 = sh6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 16);
            sh6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, sh6Var);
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
    public final Object p(String str, la3 la3Var) {
        th6 th6Var;
        if (la3Var instanceof th6) {
            th6Var = (th6) la3Var;
            int i2 = th6Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                th6Var.x = i2 - Integer.MIN_VALUE;
            } else {
                th6Var = new th6(this, la3Var);
            }
        } else {
            th6Var = new th6(this, la3Var);
        }
        Object obj = th6Var.v;
        int i3 = th6Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            pu4 pu4Var = new pu4(str, ja3Var, (byte) 17);
            th6Var.x = 1;
            Object objE = jn4.E(this.a, pu4Var, th6Var);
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
