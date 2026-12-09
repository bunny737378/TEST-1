package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y90 {
    public static final qpb d = new qpb("engagement_install_timestamp");
    public static final qpb e = new qpb("engagement_session_count");
    public static final qpb f = new qpb("engagement_total_actions_count");
    public static final qpb g = new qpb("engagement_last_review_prompt_timestamp");
    public static final qpb h = new qpb("engagement_last_review_prompt_version");
    public static final qpb i = new qpb("engagement_last_support_prompt_timestamp");
    public static final qpb j = new qpb("dismissed_banner_id");
    public final eo3 a;
    public final nj b;
    public final nj c;

    public y90(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new nj(eo3Var.b(), (byte) 5);
        this.c = new nj(eo3Var.b(), (byte) 6);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, la3 la3Var) {
        m90 m90Var;
        if (la3Var instanceof m90) {
            m90Var = (m90) la3Var;
            int i2 = m90Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                m90Var.x = i2 - Integer.MIN_VALUE;
            } else {
                m90Var = new m90(this, la3Var);
            }
        } else {
            m90Var = new m90(this, la3Var);
        }
        Object obj = m90Var.v;
        int i3 = m90Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 0);
            m90Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, m90Var);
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
    public final Object b(la3 la3Var) {
        o90 o90Var;
        if (la3Var instanceof o90) {
            o90Var = (o90) la3Var;
            int i2 = o90Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                o90Var.x = i2 - Integer.MIN_VALUE;
            } else {
                o90Var = new o90(this, la3Var);
            }
        } else {
            o90Var = new o90(this, la3Var);
        }
        Object obj = o90Var.v;
        int i3 = o90Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            p90 p90Var = new p90(2, ja3Var, (byte) 0);
            o90Var.x = 1;
            Object objE = jn4.E(this.a, p90Var, o90Var);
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
    public final Object c(ja3 ja3Var) {
        q90 q90Var;
        if (ja3Var instanceof q90) {
            q90Var = (q90) ja3Var;
            int i2 = q90Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                q90Var.x = i2 - Integer.MIN_VALUE;
            } else {
                q90Var = new q90(this, ja3Var);
            }
        } else {
            q90Var = new q90(this, ja3Var);
        }
        Object obj = q90Var.v;
        int i3 = q90Var.x;
        ja3 ja3Var2 = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(obj);
            p90 p90Var = new p90(2, ja3Var2, b);
            q90Var.x = 1;
            Object objE = jn4.E(this.a, p90Var, q90Var);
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
        r90 r90Var;
        if (la3Var instanceof r90) {
            r90Var = (r90) la3Var;
            int i2 = r90Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                r90Var.x = i2 - Integer.MIN_VALUE;
            } else {
                r90Var = new r90(this, la3Var);
            }
        } else {
            r90Var = new r90(this, la3Var);
        }
        Object obj = r90Var.v;
        int i3 = r90Var.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, b);
            r90Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, r90Var);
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
    public final Object e(la3 la3Var) {
        s90 s90Var;
        if (la3Var instanceof s90) {
            s90Var = (s90) la3Var;
            int i2 = s90Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                s90Var.x = i2 - Integer.MIN_VALUE;
            } else {
                s90Var = new s90(this, la3Var);
            }
        } else {
            s90Var = new s90(this, la3Var);
        }
        Object obj = s90Var.v;
        int i3 = s90Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            byte b = 2;
            p90 p90Var = new p90(b, ja3Var, b);
            s90Var.x = 1;
            Object objE = jn4.E(this.a, p90Var, s90Var);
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
    public final Object f(ja3 ja3Var) {
        t90 t90Var;
        if (ja3Var instanceof t90) {
            t90Var = (t90) ja3Var;
            int i2 = t90Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                t90Var.x = i2 - Integer.MIN_VALUE;
            } else {
                t90Var = new t90(this, ja3Var);
            }
        } else {
            t90Var = new t90(this, ja3Var);
        }
        Object obj = t90Var.v;
        int i3 = t90Var.x;
        byte b = 1;
        if (i3 == 0) {
            d26.N(obj);
            xc xcVar = new xc(b);
            t90Var.x = 1;
            Object objE = jn4.E(this.a, xcVar, t90Var);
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
