package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tw1 {
    public static final qpb c = new qpb("calendar_media_type");
    public static final qpb d = new qpb("calendar_show_type");
    public static final qpb e = new qpb("calendar_anime_type");
    public static final qpb f = new qpb("calendar_movie_type");
    public static final qpb g = new qpb("calendar_date_filter");
    public static final qpb h = new qpb("calendar_show_genres");
    public static final qpb i = new qpb("calendar_anime_genres");
    public static final qpb j = new qpb("calendar_movie_genres");
    public static final qpb k = new qpb("calendar_show_network_ids");
    public static final qpb l = new qpb("calendar_anime_network_ids");
    public static final qpb m = new qpb("calendar_show_advanced_filters");
    public static final qpb n = new qpb("calendar_movie_advanced_filters");
    public final eo3 a;
    public final yj b;

    public tw1(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new yj(eo3Var.b(), (byte) 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(List list, List list2, la3 la3Var) {
        hw1 hw1Var;
        if (la3Var instanceof hw1) {
            hw1Var = (hw1) la3Var;
            int i2 = hw1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hw1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                hw1Var = new hw1(this, la3Var);
            }
        } else {
            hw1Var = new hw1(this, la3Var);
        }
        Object obj = hw1Var.v;
        int i3 = hw1Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            iw1 iw1Var = new iw1((byte) 0, ja3Var, (Object) list, (Object) list2);
            hw1Var.x = 1;
            Object objE = jn4.E(this.a, iw1Var, hw1Var);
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
    public final Object b(String str, la3 la3Var) {
        jw1 jw1Var;
        if (la3Var instanceof jw1) {
            jw1Var = (jw1) la3Var;
            int i2 = jw1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jw1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                jw1Var = new jw1(this, la3Var);
            }
        } else {
            jw1Var = new jw1(this, la3Var);
        }
        Object obj = jw1Var.v;
        int i3 = jw1Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 5);
            jw1Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, jw1Var);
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
    public final Object c(String str, la3 la3Var) {
        kw1 kw1Var;
        if (la3Var instanceof kw1) {
            kw1Var = (kw1) la3Var;
            int i2 = kw1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kw1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                kw1Var = new kw1(this, la3Var);
            }
        } else {
            kw1Var = new kw1(this, la3Var);
        }
        Object obj = kw1Var.v;
        int i3 = kw1Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 6);
            kw1Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, kw1Var);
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
    public final Object d(String str, la3 la3Var) {
        lw1 lw1Var;
        if (la3Var instanceof lw1) {
            lw1Var = (lw1) la3Var;
            int i2 = lw1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lw1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                lw1Var = new lw1(this, la3Var);
            }
        } else {
            lw1Var = new lw1(this, la3Var);
        }
        Object obj = lw1Var.v;
        int i3 = lw1Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 7);
            lw1Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, lw1Var);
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
    public final Object e(la3 la3Var, String str, List list) {
        mw1 mw1Var;
        if (la3Var instanceof mw1) {
            mw1Var = (mw1) la3Var;
            int i2 = mw1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mw1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                mw1Var = new mw1(this, la3Var);
            }
        } else {
            mw1Var = new mw1(this, la3Var);
        }
        Object obj = mw1Var.v;
        int i3 = mw1Var.x;
        if (i3 == 0) {
            d26.N(obj);
            nw1 nw1Var = new nw1(null, str, list);
            mw1Var.x = 1;
            Object objE = jn4.E(this.a, nw1Var, mw1Var);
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
        ow1 ow1Var;
        if (la3Var instanceof ow1) {
            ow1Var = (ow1) la3Var;
            int i2 = ow1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ow1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                ow1Var = new ow1(this, la3Var);
            }
        } else {
            ow1Var = new ow1(this, la3Var);
        }
        Object obj = ow1Var.v;
        int i3 = ow1Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 8);
            ow1Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, ow1Var);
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
    public final Object g(la3 la3Var, String str, List list, List list2) {
        pw1 pw1Var;
        if (la3Var instanceof pw1) {
            pw1Var = (pw1) la3Var;
            int i2 = pw1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pw1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                pw1Var = new pw1(this, la3Var);
            }
        } else {
            pw1Var = new pw1(this, la3Var);
        }
        Object obj = pw1Var.v;
        int i3 = pw1Var.x;
        if (i3 == 0) {
            d26.N(obj);
            xh xhVar = new xh((Object) list, (Object) list2, str, (ja3) null, (byte) 1);
            pw1Var.x = 1;
            Object objE = jn4.E(this.a, xhVar, pw1Var);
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
    public final Object h(String str, la3 la3Var) {
        qw1 qw1Var;
        if (la3Var instanceof qw1) {
            qw1Var = (qw1) la3Var;
            int i2 = qw1Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qw1Var.x = i2 - Integer.MIN_VALUE;
            } else {
                qw1Var = new qw1(this, la3Var);
            }
        } else {
            qw1Var = new qw1(this, la3Var);
        }
        Object obj = qw1Var.v;
        int i3 = qw1Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 9);
            qw1Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, qw1Var);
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
