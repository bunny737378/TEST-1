package defpackage;

import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class yia {
    public static final qpb k = new qpb("my_streaming_provider_ids");
    public static final qpb l = new qpb("notify_availability_my_services");
    public static final qpb m = new qpb("notify_person_skip_tracked");
    public static final qpb n = new qpb("notify_person_skip_self");
    public static final qpb o = new qpb("notify_availability_digital");
    public static final qpb p = new qpb("exact_alarm_prompted");
    public static final qpb q = new qpb("notification_last_check_at");
    public static final qpb r;
    public static final qpb s;
    public static final qpb t;
    public final eo3 a;
    public final bg9 b;
    public final bg9 c;
    public final bg9 d;
    public final bg9 e;
    public final bg9 f;
    public final bg9 g;
    public final bg9 h;
    public final bg9 i;
    public final bg9 j;

    static {
        new qpb("ios_scheduled_release_alerts");
        r = new qpb("followed_people_sort");
        s = new qpb("notify_person_tmdb_ids");
        t = new qpb("notify_person_last_check_at");
    }

    public yia(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new bg9(eo3Var.b(), (byte) 19);
        this.c = new bg9(eo3Var.b(), (byte) 20);
        this.d = new bg9(eo3Var.b(), (byte) 21);
        this.e = new bg9(eo3Var.b(), (byte) 22);
        this.f = new bg9(eo3Var.b(), (byte) 23);
        this.g = new bg9(eo3Var.b(), (byte) 24);
        this.h = new bg9(eo3Var.b(), (byte) 25);
        this.i = new bg9(eo3Var.b(), (byte) 26);
        this.j = new bg9(eo3Var.b(), (byte) 27);
        eo3Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        qha qhaVar;
        if (la3Var instanceof qha) {
            qhaVar = (qha) la3Var;
            int i = qhaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qhaVar.x = i - Integer.MIN_VALUE;
            } else {
                qhaVar = new qha(this, la3Var);
            }
        } else {
            qhaVar = new qha(this, la3Var);
        }
        Object objV = qhaVar.v;
        int i2 = qhaVar.x;
        if (i2 == 0) {
            d26.N(objV);
            rg5 rg5VarB = this.a.b();
            qhaVar.x = 1;
            objV = bf3.v(rg5VarB, qhaVar);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        return ((t3a) objV).c(r);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(la3 la3Var) {
        vha vhaVar;
        if (la3Var instanceof vha) {
            vhaVar = (vha) la3Var;
            int i = vhaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vhaVar.x = i - Integer.MIN_VALUE;
            } else {
                vhaVar = new vha(this, la3Var);
            }
        } else {
            vhaVar = new vha(this, la3Var);
        }
        Object obj = vhaVar.v;
        int i2 = vhaVar.x;
        if (i2 == 0) {
            d26.N(obj);
            fv9 fv9Var = new fv9((byte) 3);
            vhaVar.x = 1;
            Object objE = jn4.E(this.a, fv9Var, vhaVar);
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
        wha whaVar;
        if (la3Var instanceof wha) {
            whaVar = (wha) la3Var;
            int i = whaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                whaVar.x = i - Integer.MIN_VALUE;
            } else {
                whaVar = new wha(this, la3Var);
            }
        } else {
            whaVar = new wha(this, la3Var);
        }
        Object obj = whaVar.v;
        int i2 = whaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            kb8 kb8Var = new kb8(str, ja3Var, (byte) 18);
            whaVar.x = 1;
            Object objE = jn4.E(this.a, kb8Var, whaVar);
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
    public final Object d(long j, la3 la3Var) {
        xha xhaVar;
        if (la3Var instanceof xha) {
            xhaVar = (xha) la3Var;
            int i = xhaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xhaVar.x = i - Integer.MIN_VALUE;
            } else {
                xhaVar = new xha(this, la3Var);
            }
        } else {
            xhaVar = new xha(this, la3Var);
        }
        Object obj = xhaVar.v;
        int i2 = xhaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j, ja3Var, (byte) 12);
            xhaVar.x = 1;
            Object objE = jn4.E(this.a, w41Var, xhaVar);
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
    public final Object e(LinkedHashSet linkedHashSet, la3 la3Var) {
        yha yhaVar;
        if (la3Var instanceof yha) {
            yhaVar = (yha) la3Var;
            int i = yhaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                yhaVar.x = i - Integer.MIN_VALUE;
            } else {
                yhaVar = new yha(this, la3Var);
            }
        } else {
            yhaVar = new yha(this, la3Var);
        }
        Object obj = yhaVar.v;
        int i2 = yhaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            t6a t6aVar = new t6a(linkedHashSet, ja3Var, (byte) 3);
            yhaVar.x = 1;
            Object objE = jn4.E(this.a, t6aVar, yhaVar);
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
        zha zhaVar;
        if (la3Var instanceof zha) {
            zhaVar = (zha) la3Var;
            int i = zhaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zhaVar.x = i - Integer.MIN_VALUE;
            } else {
                zhaVar = new zha(this, la3Var);
            }
        } else {
            zhaVar = new zha(this, la3Var);
        }
        Object obj = zhaVar.v;
        int i2 = zhaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 8);
            zhaVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, zhaVar);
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
        aia aiaVar;
        if (la3Var instanceof aia) {
            aiaVar = (aia) la3Var;
            int i = aiaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                aiaVar.x = i - Integer.MIN_VALUE;
            } else {
                aiaVar = new aia(this, la3Var);
            }
        } else {
            aiaVar = new aia(this, la3Var);
        }
        Object obj = aiaVar.v;
        int i2 = aiaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 9);
            aiaVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, aiaVar);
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
    public final Object h(long j, la3 la3Var) {
        bia biaVar;
        if (la3Var instanceof bia) {
            biaVar = (bia) la3Var;
            int i = biaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                biaVar.x = i - Integer.MIN_VALUE;
            } else {
                biaVar = new bia(this, la3Var);
            }
        } else {
            biaVar = new bia(this, la3Var);
        }
        Object obj = biaVar.v;
        int i2 = biaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            w41 w41Var = new w41(j, ja3Var, (byte) 13);
            biaVar.x = 1;
            Object objE = jn4.E(this.a, w41Var, biaVar);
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
    public final Object i(int i, boolean z, long j, la3 la3Var) {
        cia ciaVar;
        if (la3Var instanceof cia) {
            ciaVar = (cia) la3Var;
            int i2 = ciaVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ciaVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ciaVar = new cia(this, la3Var);
            }
        } else {
            ciaVar = new cia(this, la3Var);
        }
        Object obj = ciaVar.v;
        int i3 = ciaVar.x;
        if (i3 == 0) {
            d26.N(obj);
            dia diaVar = new dia(z, i, j, null);
            ciaVar.x = 1;
            Object objE = jn4.E(this.a, diaVar, ciaVar);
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
    public final Object j(boolean z, la3 la3Var) {
        eia eiaVar;
        if (la3Var instanceof eia) {
            eiaVar = (eia) la3Var;
            int i = eiaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                eiaVar.x = i - Integer.MIN_VALUE;
            } else {
                eiaVar = new eia(this, la3Var);
            }
        } else {
            eiaVar = new eia(this, la3Var);
        }
        Object obj = eiaVar.v;
        int i2 = eiaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 10);
            eiaVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, eiaVar);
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
        fia fiaVar;
        if (la3Var instanceof fia) {
            fiaVar = (fia) la3Var;
            int i = fiaVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                fiaVar.x = i - Integer.MIN_VALUE;
            } else {
                fiaVar = new fia(this, la3Var);
            }
        } else {
            fiaVar = new fia(this, la3Var);
        }
        Object obj = fiaVar.v;
        int i2 = fiaVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ab4 ab4Var = new ab4(z, ja3Var, (byte) 11);
            fiaVar.x = 1;
            Object objE = jn4.E(this.a, ab4Var, fiaVar);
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
