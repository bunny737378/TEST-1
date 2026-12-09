package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o72 {
    public static final qpb e = new qpb("checkin_backend");
    public static final qpb f = new qpb("checkin_backend_id");
    public static final qpb g = new qpb("checkin_media_type");
    public static final qpb h = new qpb("checkin_title");
    public static final qpb i = new qpb("checkin_poster_url");
    public static final qpb j = new qpb("checkin_backdrop_url");
    public static final qpb k = new qpb("checkin_started_at");
    public static final qpb l = new qpb("checkin_expires_at");
    public static final qpb m = new qpb("checkin_runtime");
    public static final qpb n = new qpb("checkin_show_backend_id");
    public static final qpb o = new qpb("checkin_season_number");
    public static final qpb p = new qpb("checkin_episode_number");
    public static final qpb q = new qpb("checkin_tmdb_id");
    public static final qpb r = new qpb("checkin_origin");
    public static final qpb s = new qpb("checkin_history_id");
    public static final qpb t = new qpb("checkin_action");
    public static final qpb u = new qpb("show_checkin_notification");
    public final eo3 a;
    public final ba1 b;
    public final oyc c;
    public final rg5 d;

    public o72(hc3 hc3Var, eo3 eo3Var, zsg zsgVar) {
        eo3Var.getClass();
        zsgVar.getClass();
        hc3Var.getClass();
        this.a = eo3Var;
        this.b = new ba1(eo3Var.b(), (byte) 1);
        oyc oycVarW = rn3.W(new c83(eo3Var.b(), zsgVar.f, new g72(this, null, (byte) 0), (byte) 1), hc3Var, nqe.a, null);
        this.c = oycVarW;
        this.d = cz1.y0(oycVarW);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00d1  */
    public static ze c(t3a t3aVar) {
        Object acdVar;
        String str;
        Long l2;
        long jA;
        Object acdVar2;
        y62 y62Var;
        String str2 = (String) t3aVar.c(e);
        if (str2 != null) {
            try {
                acdVar = wv0.valueOf(str2);
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            wv0 wv0Var = (wv0) acdVar;
            if (wv0Var != null && (str = (String) t3aVar.c(f)) != null && (l2 = (Long) t3aVar.c(l)) != null) {
                long jLongValue = l2.longValue();
                String str3 = (String) t3aVar.c(g);
                if (str3 == null) {
                    str3 = "movie";
                }
                String str4 = str3;
                String str5 = (String) t3aVar.c(h);
                if (str5 == null) {
                    str5 = "";
                }
                String str6 = str5;
                String str7 = (String) t3aVar.c(i);
                String str8 = (String) t3aVar.c(j);
                Long l3 = (Long) t3aVar.c(k);
                if (l3 != null) {
                    jA = l3.longValue();
                } else {
                    gu3 gu3Var = gu3.a;
                    jA = gu3.A();
                }
                Integer num = (Integer) t3aVar.c(m);
                String str9 = (String) t3aVar.c(n);
                Integer num2 = (Integer) t3aVar.c(o);
                Integer num3 = (Integer) t3aVar.c(p);
                Integer num4 = (Integer) t3aVar.c(q);
                String str10 = (String) t3aVar.c(r);
                if (str10 != null) {
                    try {
                        acdVar2 = y62.valueOf(str10);
                    } catch (Throwable th2) {
                        acdVar2 = new acd(th2);
                    }
                    y62Var = (y62) (acdVar2 instanceof acd ? null : acdVar2);
                    if (y62Var == null) {
                        y62Var = y62.q;
                    }
                } else {
                    y62Var = y62.q;
                }
                return new ze(wv0Var, str, str4, str6, str7, str8, jA, jLongValue, num, str9, num2, num3, num4, y62Var, (Long) t3aVar.c(s), (String) t3aVar.c(t));
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(wv0 wv0Var, la3 la3Var) {
        h72 h72Var;
        if (la3Var instanceof h72) {
            h72Var = (h72) la3Var;
            int i2 = h72Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                h72Var.y = i2 - Integer.MIN_VALUE;
            } else {
                h72Var = new h72(this, la3Var);
            }
        } else {
            h72Var = new h72(this, la3Var);
        }
        Object objF = h72Var.w;
        int i3 = h72Var.y;
        if (i3 == 0) {
            d26.N(objF);
            h72Var.v = wv0Var;
            h72Var.y = 1;
            objF = f(h72Var);
            Object obj = jc3.q;
            if (objF == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            wv0Var = h72Var.v;
            d26.N(objF);
        }
        ze zeVar = (ze) objF;
        if (zeVar == null || zeVar.a != wv0Var) {
            return null;
        }
        return zeVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        i72 i72Var;
        if (la3Var instanceof i72) {
            i72Var = (i72) la3Var;
            int i2 = i72Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                i72Var.x = i2 - Integer.MIN_VALUE;
            } else {
                i72Var = new i72(this, la3Var);
            }
        } else {
            i72Var = new i72(this, la3Var);
        }
        Object obj = i72Var.v;
        int i3 = i72Var.x;
        if (i3 == 0) {
            d26.N(obj);
            xc xcVar = new xc((byte) 8);
            i72Var.x = 1;
            Object objE = jn4.E(this.a, xcVar, i72Var);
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
    public final Object d(ze zeVar, la3 la3Var) {
        j72 j72Var;
        if (la3Var instanceof j72) {
            j72Var = (j72) la3Var;
            int i2 = j72Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                j72Var.x = i2 - Integer.MIN_VALUE;
            } else {
                j72Var = new j72(this, la3Var);
            }
        } else {
            j72Var = new j72(this, la3Var);
        }
        Object obj = j72Var.v;
        int i3 = j72Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            p6 p6Var = new p6(zeVar, ja3Var, (byte) 11);
            j72Var.x = 1;
            Object objE = jn4.E(this.a, p6Var, j72Var);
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
        k72 k72Var;
        if (la3Var instanceof k72) {
            k72Var = (k72) la3Var;
            int i2 = k72Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                k72Var.x = i2 - Integer.MIN_VALUE;
            } else {
                k72Var = new k72(this, la3Var);
            }
        } else {
            k72Var = new k72(this, la3Var);
        }
        Object obj = k72Var.v;
        int i3 = k72Var.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            fj fjVar = new fj(z, ja3Var, (byte) 19);
            k72Var.x = 1;
            Object objE = jn4.E(this.a, fjVar, k72Var);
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
    public final Object f(la3 la3Var) {
        n72 n72Var;
        if (la3Var instanceof n72) {
            n72Var = (n72) la3Var;
            int i2 = n72Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                n72Var.y = i2 - Integer.MIN_VALUE;
            } else {
                n72Var = new n72(this, la3Var);
            }
        } else {
            n72Var = new n72(this, la3Var);
        }
        Object objV = n72Var.w;
        int i3 = n72Var.y;
        if (i3 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            n72Var.v = this;
            n72Var.y = 1;
            objV = bf3.v(rg5VarB, n72Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = n72Var.v;
            d26.N(objV);
        }
        this.getClass();
        return c((t3a) objV);
    }
}
