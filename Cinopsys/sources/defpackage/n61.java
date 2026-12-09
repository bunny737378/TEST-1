package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n61 {
    public static final qpb E;
    public static final qpb F;
    public final eo3 a;
    public final nj b;
    public final nj c;
    public final nj d;
    public final nj e;
    public final nj f;
    public final nj g;
    public final nj h;
    public final nj i;
    public final nj j;
    public final nj k;
    public final nj l;
    public final nj m;
    public final nj n;
    public final nj o;
    public static final qpb p = new qpb("drive_backup_enabled");
    public static final qpb q = new qpb("drive_backup_frequency");
    public static final qpb r = new qpb("drive_last_backup_time");
    public static final qpb s = new qpb("drive_last_backup_size");
    public static final qpb t = new qpb("google_account_email");
    public static final qpb u = new qpb("drive_last_attempt_at");
    public static final qpb v = new qpb("drive_last_result");
    public static final qpb w = new qpb("drive_consecutive_failures");
    public static final qpb x = new qpb("drive_last_notified_at");
    public static final qpb y = new qpb("local_backup_enabled");
    public static final qpb z = new qpb("local_backup_frequency");
    public static final qpb A = new qpb("local_backup_dir_uri");
    public static final qpb B = new qpb("local_last_backup_time");
    public static final qpb C = new qpb("local_last_backup_size");
    public static final qpb D = new qpb("backup_folder_prompt_shown");

    static {
        new qpb("local_last_attempt_time");
        E = new qpb("local_backup_folder_unavailable");
        F = new qpb("icloud_backup_enabled");
        new qpb("icloud_backup_frequency");
        new qpb("icloud_last_backup_time");
        new qpb("icloud_last_backup_size");
        new qpb("icloud_last_attempt_time");
        new qpb("icloud_unavailable");
    }

    public n61(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new nj(eo3Var.b(), (byte) 12);
        this.c = new nj(eo3Var.b(), (byte) 14);
        this.d = new nj(eo3Var.b(), (byte) 15);
        this.e = new nj(eo3Var.b(), (byte) 16);
        this.f = new nj(eo3Var.b(), (byte) 17);
        this.g = new nj(eo3Var.b(), (byte) 18);
        this.h = new nj(eo3Var.b(), (byte) 19);
        this.i = new nj(eo3Var.b(), (byte) 20);
        this.j = new nj(eo3Var.b(), (byte) 21);
        this.k = new nj(eo3Var.b(), (byte) 8);
        eo3Var.b();
        this.l = new nj(eo3Var.b(), (byte) 9);
        this.m = new nj(eo3Var.b(), (byte) 10);
        eo3Var.b();
        eo3Var.b();
        eo3Var.b();
        eo3Var.b();
        eo3Var.b();
        this.n = new nj(eo3Var.b(), (byte) 11);
        this.o = new nj(eo3Var.b(), (byte) 13);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        q41 q41Var;
        if (la3Var instanceof q41) {
            q41Var = (q41) la3Var;
            int i = q41Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                q41Var.x = i - Integer.MIN_VALUE;
            } else {
                q41Var = new q41(this, la3Var);
            }
        } else {
            q41Var = new q41(this, la3Var);
        }
        Object obj = q41Var.v;
        int i2 = q41Var.x;
        if (i2 == 0) {
            d26.N(obj);
            xc xcVar = new xc((byte) 5);
            q41Var.x = 1;
            Object objE = jn4.E(this.a, xcVar, q41Var);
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
        r41 r41Var;
        if (la3Var instanceof r41) {
            r41Var = (r41) la3Var;
            int i = r41Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                r41Var.x = i - Integer.MIN_VALUE;
            } else {
                r41Var = new r41(this, la3Var);
            }
        } else {
            r41Var = new r41(this, la3Var);
        }
        Object obj = r41Var.v;
        int i2 = r41Var.x;
        if (i2 == 0) {
            d26.N(obj);
            xc xcVar = new xc((byte) 6);
            r41Var.x = 1;
            Object objE = jn4.E(this.a, xcVar, r41Var);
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
    public final Object c(String str, la3 la3Var) {
        s41 s41Var;
        if (la3Var instanceof s41) {
            s41Var = (s41) la3Var;
            int i = s41Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                s41Var.x = i - Integer.MIN_VALUE;
            } else {
                s41Var = new s41(this, la3Var);
            }
        } else {
            s41Var = new s41(this, la3Var);
        }
        Object obj = s41Var.v;
        int i2 = s41Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 2);
            s41Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, s41Var);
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
    public final Object d(long j, la3 la3Var, String str) {
        t41 t41Var;
        if (la3Var instanceof t41) {
            t41Var = (t41) la3Var;
            int i = t41Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                t41Var.x = i - Integer.MIN_VALUE;
            } else {
                t41Var = new t41(this, la3Var);
            }
        } else {
            t41Var = new t41(this, la3Var);
        }
        Object obj = t41Var.v;
        int i2 = t41Var.x;
        if (i2 == 0) {
            d26.N(obj);
            u41 u41Var = new u41(j, str, (ja3) null, (byte) 0);
            t41Var.x = 1;
            Object objE = jn4.E(this.a, u41Var, t41Var);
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
    public final Object e(long j, la3 la3Var) {
        v41 v41Var;
        if (la3Var instanceof v41) {
            v41Var = (v41) la3Var;
            int i = v41Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                v41Var.x = i - Integer.MIN_VALUE;
            } else {
                v41Var = new v41(this, la3Var);
            }
        } else {
            v41Var = new v41(this, la3Var);
        }
        Object obj = v41Var.v;
        int i2 = v41Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j, ja3Var, (byte) 0);
            v41Var.x = 1;
            Object objE = jn4.E(this.a, w41Var, v41Var);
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
    public final Object f(la3 la3Var) {
        x41 x41Var;
        if (la3Var instanceof x41) {
            x41Var = (x41) la3Var;
            int i = x41Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                x41Var.x = i - Integer.MIN_VALUE;
            } else {
                x41Var = new x41(this, la3Var);
            }
        } else {
            x41Var = new x41(this, la3Var);
        }
        Object obj = x41Var.v;
        int i2 = x41Var.x;
        if (i2 == 0) {
            d26.N(obj);
            xc xcVar = new xc((byte) 7);
            x41Var.x = 1;
            Object objE = jn4.E(this.a, xcVar, x41Var);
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
    public final Object g(i41 i41Var, la3 la3Var) {
        y41 y41Var;
        if (la3Var instanceof y41) {
            y41Var = (y41) la3Var;
            int i = y41Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                y41Var.x = i - Integer.MIN_VALUE;
            } else {
                y41Var = new y41(this, la3Var);
            }
        } else {
            y41Var = new y41(this, la3Var);
        }
        Object obj = y41Var.v;
        int i2 = y41Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            z41 z41Var = new z41(i41Var, ja3Var, (byte) 0);
            y41Var.x = 1;
            Object objE = jn4.E(this.a, z41Var, y41Var);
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
    public final Object h(boolean z2, la3 la3Var) {
        a51 a51Var;
        if (la3Var instanceof a51) {
            a51Var = (a51) la3Var;
            int i = a51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                a51Var.x = i - Integer.MIN_VALUE;
            } else {
                a51Var = new a51(this, la3Var);
            }
        } else {
            a51Var = new a51(this, la3Var);
        }
        Object obj = a51Var.v;
        int i2 = a51Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z2, ja3Var, (byte) 7);
            a51Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, a51Var);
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
    public final Object i(long j, la3 la3Var) {
        b51 b51Var;
        if (la3Var instanceof b51) {
            b51Var = (b51) la3Var;
            int i = b51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                b51Var.x = i - Integer.MIN_VALUE;
            } else {
                b51Var = new b51(this, la3Var);
            }
        } else {
            b51Var = new b51(this, la3Var);
        }
        Object obj = b51Var.v;
        int i2 = b51Var.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j, ja3Var, b);
            b51Var.x = 1;
            Object objE = jn4.E(this.a, w41Var, b51Var);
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
    public final Object j(String str, la3 la3Var) {
        c51 c51Var;
        if (la3Var instanceof c51) {
            c51Var = (c51) la3Var;
            int i = c51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                c51Var.x = i - Integer.MIN_VALUE;
            } else {
                c51Var = new c51(this, la3Var);
            }
        } else {
            c51Var = new c51(this, la3Var);
        }
        Object obj = c51Var.v;
        int i2 = c51Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 3);
            c51Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, c51Var);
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
    public final Object k(long j, la3 la3Var) {
        d51 d51Var;
        if (la3Var instanceof d51) {
            d51Var = (d51) la3Var;
            int i = d51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                d51Var.x = i - Integer.MIN_VALUE;
            } else {
                d51Var = new d51(this, la3Var);
            }
        } else {
            d51Var = new d51(this, la3Var);
        }
        Object obj = d51Var.v;
        int i2 = d51Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j, ja3Var, (byte) 2);
            d51Var.x = 1;
            Object objE = jn4.E(this.a, w41Var, d51Var);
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
    public final Object l(long j, la3 la3Var) {
        e51 e51Var;
        if (la3Var instanceof e51) {
            e51Var = (e51) la3Var;
            int i = e51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                e51Var.x = i - Integer.MIN_VALUE;
            } else {
                e51Var = new e51(this, la3Var);
            }
        } else {
            e51Var = new e51(this, la3Var);
        }
        Object obj = e51Var.v;
        int i2 = e51Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j, ja3Var, (byte) 3);
            e51Var.x = 1;
            Object objE = jn4.E(this.a, w41Var, e51Var);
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
    public final Object m(String str, la3 la3Var) {
        f51 f51Var;
        if (la3Var instanceof f51) {
            f51Var = (f51) la3Var;
            int i = f51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                f51Var.x = i - Integer.MIN_VALUE;
            } else {
                f51Var = new f51(this, la3Var);
            }
        } else {
            f51Var = new f51(this, la3Var);
        }
        Object obj = f51Var.v;
        int i2 = f51Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            n90 n90Var = new n90(str, ja3Var, (byte) 4);
            f51Var.x = 1;
            Object objE = jn4.E(this.a, n90Var, f51Var);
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
    public final Object n(boolean z2, la3 la3Var) {
        g51 g51Var;
        if (la3Var instanceof g51) {
            g51Var = (g51) la3Var;
            int i = g51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                g51Var.x = i - Integer.MIN_VALUE;
            } else {
                g51Var = new g51(this, la3Var);
            }
        } else {
            g51Var = new g51(this, la3Var);
        }
        Object obj = g51Var.v;
        int i2 = g51Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z2, ja3Var, (byte) 8);
            g51Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, g51Var);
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
    public final Object o(boolean z2, la3 la3Var) {
        h51 h51Var;
        if (la3Var instanceof h51) {
            h51Var = (h51) la3Var;
            int i = h51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                h51Var.x = i - Integer.MIN_VALUE;
            } else {
                h51Var = new h51(this, la3Var);
            }
        } else {
            h51Var = new h51(this, la3Var);
        }
        Object obj = h51Var.v;
        int i2 = h51Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z2, ja3Var, (byte) 9);
            h51Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, h51Var);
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
    public final Object p(i41 i41Var, la3 la3Var) {
        i51 i51Var;
        if (la3Var instanceof i51) {
            i51Var = (i51) la3Var;
            int i = i51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                i51Var.x = i - Integer.MIN_VALUE;
            } else {
                i51Var = new i51(this, la3Var);
            }
        } else {
            i51Var = new i51(this, la3Var);
        }
        Object obj = i51Var.v;
        int i2 = i51Var.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            z41 z41Var = new z41(i41Var, ja3Var, b);
            i51Var.x = 1;
            Object objE = jn4.E(this.a, z41Var, i51Var);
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
    public final Object q(long j, la3 la3Var) {
        j51 j51Var;
        if (la3Var instanceof j51) {
            j51Var = (j51) la3Var;
            int i = j51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                j51Var.x = i - Integer.MIN_VALUE;
            } else {
                j51Var = new j51(this, la3Var);
            }
        } else {
            j51Var = new j51(this, la3Var);
        }
        Object obj = j51Var.v;
        int i2 = j51Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j, ja3Var, (byte) 4);
            j51Var.x = 1;
            Object objE = jn4.E(this.a, w41Var, j51Var);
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
    public final Object r(long j, la3 la3Var) {
        k51 k51Var;
        if (la3Var instanceof k51) {
            k51Var = (k51) la3Var;
            int i = k51Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                k51Var.x = i - Integer.MIN_VALUE;
            } else {
                k51Var = new k51(this, la3Var);
            }
        } else {
            k51Var = new k51(this, la3Var);
        }
        Object obj = k51Var.v;
        int i2 = k51Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j, ja3Var, (byte) 5);
            k51Var.x = 1;
            Object objE = jn4.E(this.a, w41Var, k51Var);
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
