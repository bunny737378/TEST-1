package defpackage;

import java.util.Locale;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class zsg {
    public final eo3 a;
    public final xrb b;
    public final xrb c;
    public final xrb d;
    public final oyc e;
    public final nsg f;
    public final nsg g;
    public final ksg h;
    public final ksg i;
    public final ksg j;
    public final xrb k;
    public final xrb l;
    public final qpb m;
    public final qpb n;
    public final xrb o;
    public static final qpb p = new qpb("trakt_data_removal");
    public static final qpb q = new qpb("date_selection_mode");
    public static final qpb r = new qpb("metadata_source");
    public static final qpb s = new qpb("use_24_hour_time");
    public static final qpb t = new qpb("active_backend");
    public static final qpb u = new qpb("simkl_dst_airtime_backfill_done");
    public static final qpb v = new qpb("refresh_ckpt_inflation_reset_done");
    public static final qpb w = new qpb("simkl_status_filter_backfill_done");
    public static final qpb x = new qpb("simkl_episode_runtime_backfill_done");
    public static final qpb y = new qpb("trakt_watched_at_reconcile_done");
    public static final qpb z = new qpb("simkl_title_entity_repair_done");
    public static final qpb A = new qpb("session_expired_backend");
    public static final qpb B = new qpb("session_expired_backends");
    public static final qpb C = new qpb("copy_activity_consent_seen");

    public zsg(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new xrb(eo3Var.b(), (byte) 27);
        this.c = new xrb(eo3Var.b(), (byte) 28);
        this.d = new xrb(eo3Var.b(), (byte) 29);
        byte b = 0;
        ksg ksgVar = new ksg(eo3Var.b(), b);
        ay3 ay3Var = xc4.a;
        this.e = rn3.W(qgl.K(ksgVar, gx3.u), hc3Var, nqe.a, Boolean.FALSE);
        this.f = new nsg(eo3Var.b(), this, b);
        byte b2 = 1;
        this.g = new nsg(eo3Var.b(), this, b2);
        this.h = new ksg(eo3Var.b(), b2);
        this.i = new ksg(eo3Var.b(), (byte) 2);
        this.j = new ksg(eo3Var.b(), (byte) 3);
        this.k = new xrb(eo3Var.b(), (byte) 24);
        this.l = new xrb(eo3Var.b(), (byte) 25);
        this.m = new qpb("sync_retry_budget_used");
        this.n = new qpb("sync_retry_budget_spent_at");
        this.o = new xrb(eo3Var.b(), (byte) 26);
    }

    public static qpb A(wv0 wv0Var) {
        wv0Var.getClass();
        String lowerCase = wv0Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new qpb("discover_" + lowerCase + "_include_adult");
    }

    public static qpb A0(wv0 wv0Var) {
        return new qpb(bjb.p("watched_confirmed_backfill_done_", wv0Var.name()));
    }

    public static qpb I(wv0 wv0Var) {
        return new qpb(bjb.p("library_held_", wv0Var.name()));
    }

    public static qpb K(wv0 wv0Var) {
        return new qpb(bjb.p("pre_seed_deferrals_", wv0Var.name()));
    }

    public static qpb L(wv0 wv0Var) {
        return new qpb(bjb.p("pull_after_prune_attempts_", wv0Var.name()));
    }

    public static qpb M(wv0 wv0Var) {
        return new qpb(bjb.p("pull_before_seed_", wv0Var.name()));
    }

    public static qpb N(wv0 wv0Var) {
        return new qpb(bjb.p("reconcile_failures_", wv0Var.name()));
    }

    public static qpb O(wv0 wv0Var, String str) {
        return new qpb(bjb.q("refresh_ckpt_", wv0Var.name(), "_", str, "_done"));
    }

    public static qpb P(wv0 wv0Var, String str) {
        return new qpb(bjb.q("refresh_ckpt_", wv0Var.name(), "_", str, "_total"));
    }

    public static qpb S(wv0 wv0Var) {
        return new qpb(bjb.p("seed_ledger_", wv0Var.name()));
    }

    public static qpb T(wv0 wv0Var) {
        return new qpb(bjb.p("seed_ledger_stamped_at_", wv0Var.name()));
    }

    public static qpb n(wv0 wv0Var) {
        return new qpb(bjb.p("deletions_skipped_since_", wv0Var.name()));
    }

    public static qpb p(wv0 wv0Var) {
        return new qpb(bjb.p("forced_pre_pull_deferrals_", wv0Var.name()));
    }

    public static qpb q(wv0 wv0Var) {
        return new qpb(bjb.p("forced_pre_pull_", wv0Var.name()));
    }

    public static qpb v(wv0 wv0Var) {
        return new qpb(bjb.p("history_hole_rewalk_attempts_", wv0Var.name()));
    }

    public static qpb w(wv0 wv0Var) {
        return new qpb(bjb.p("history_walk_end_at_", wv0Var.name()));
    }

    public static qpb x(wv0 wv0Var) {
        return new qpb(bjb.p("history_walk_incomplete_", wv0Var.name()));
    }

    public static qpb y(wv0 wv0Var) {
        return new qpb(bjb.p("history_walk_next_page_", wv0Var.name()));
    }

    public static qpb z(wv0 wv0Var) {
        return new qpb(bjb.p("history_walk_start_at_", wv0Var.name()));
    }

    public static qpb z0(wv0 wv0Var) {
        wv0Var.getClass();
        String lowerCase = wv0Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        return new qpb("sync_" + lowerCase + "_deletions");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(wv0 wv0Var, la3 la3Var) {
        kpg kpgVar;
        if (la3Var instanceof kpg) {
            kpgVar = (kpg) la3Var;
            int i = kpgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kpgVar.x = i - Integer.MIN_VALUE;
            } else {
                kpgVar = new kpg(this, la3Var);
            }
        } else {
            kpgVar = new kpg(this, la3Var);
        }
        Object obj = kpgVar.v;
        int i2 = kpgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 4);
            kpgVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, kpgVar);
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
    public final Object B0(wv0 wv0Var, la3 la3Var) {
        ysg ysgVar;
        if (la3Var instanceof ysg) {
            ysgVar = (ysg) la3Var;
            int i = ysgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ysgVar.x = i - Integer.MIN_VALUE;
            } else {
                ysgVar = new ysg(this, la3Var);
            }
        } else {
            ysgVar = new ysg(this, la3Var);
        }
        Object obj = ysgVar.v;
        int i2 = ysgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 12);
            ysgVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, ysgVar);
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
    public final Object C(wv0 wv0Var, la3 la3Var) {
        lpg lpgVar;
        if (la3Var instanceof lpg) {
            lpgVar = (lpg) la3Var;
            int i = lpgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lpgVar.x = i - Integer.MIN_VALUE;
            } else {
                lpgVar = new lpg(this, la3Var);
            }
        } else {
            lpgVar = new lpg(this, la3Var);
        }
        Object obj = lpgVar.v;
        int i2 = lpgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 5);
            lpgVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, lpgVar);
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
    public final Object D(wv0 wv0Var, la3 la3Var) {
        mpg mpgVar;
        if (la3Var instanceof mpg) {
            mpgVar = (mpg) la3Var;
            int i = mpgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mpgVar.x = i - Integer.MIN_VALUE;
            } else {
                mpgVar = new mpg(this, la3Var);
            }
        } else {
            mpgVar = new mpg(this, la3Var);
        }
        Object obj = mpgVar.v;
        int i2 = mpgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 6);
            mpgVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, mpgVar);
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
    public final Object E(long j, la3 la3Var) {
        npg npgVar;
        if (la3Var instanceof npg) {
            npgVar = (npg) la3Var;
            int i = npgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                npgVar.x = i - Integer.MIN_VALUE;
            } else {
                npgVar = new npg(this, la3Var);
            }
        } else {
            npgVar = new npg(this, la3Var);
        }
        Object obj = npgVar.v;
        int i2 = npgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            ib8 ib8Var = new ib8(this, j, null);
            npgVar.x = 1;
            Object objE = jn4.E(this.a, ib8Var, npgVar);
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

    public final jog F(wv0 wv0Var) {
        wv0Var.getClass();
        return new jog(this.a.b(), this, wv0Var, (byte) 6);
    }

    public final Object G(wv0 wv0Var, ja3 ja3Var) {
        return bf3.v(new aog(this.a.b(), this, wv0Var, (byte) 6), ja3Var);
    }

    public final jog H(wv0 wv0Var) {
        wv0Var.getClass();
        return new jog(this.a.b(), this, wv0Var, (byte) 12);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object J(wv0 wv0Var, ja3 ja3Var) {
        gqg gqgVar;
        if (ja3Var instanceof gqg) {
            gqgVar = (gqg) ja3Var;
            int i = gqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                gqgVar.x = i - Integer.MIN_VALUE;
            } else {
                gqgVar = new gqg(this, ja3Var);
            }
        } else {
            gqgVar = new gqg(this, ja3Var);
        }
        Object obj = gqgVar.v;
        int i2 = gqgVar.x;
        ja3 ja3Var2 = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var2, (byte) 7);
            gqgVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, gqgVar);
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
    public final Object Q(wv0 wv0Var, la3 la3Var) {
        jqg jqgVar;
        if (la3Var instanceof jqg) {
            jqgVar = (jqg) la3Var;
            int i = jqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                jqgVar.x = i - Integer.MIN_VALUE;
            } else {
                jqgVar = new jqg(this, la3Var);
            }
        } else {
            jqgVar = new jqg(this, la3Var);
        }
        Object obj = jqgVar.v;
        int i2 = jqgVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            lng lngVar = new lng(this, wv0Var, ja3Var, b);
            jqgVar.x = 1;
            Object objE = jn4.E(this.a, lngVar, jqgVar);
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
    public final Object R(boolean z2, la3 la3Var) {
        kqg kqgVar;
        if (la3Var instanceof kqg) {
            kqgVar = (kqg) la3Var;
            int i = kqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kqgVar.x = i - Integer.MIN_VALUE;
            } else {
                kqgVar = new kqg(this, la3Var);
            }
        } else {
            kqgVar = new kqg(this, la3Var);
        }
        Object obj = kqgVar.v;
        int i2 = kqgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z2, ja3Var, (byte) 13);
            kqgVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, kqgVar);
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
    public final Object U(wv0 wv0Var, la3 la3Var) {
        lqg lqgVar;
        if (la3Var instanceof lqg) {
            lqgVar = (lqg) la3Var;
            int i = lqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lqgVar.x = i - Integer.MIN_VALUE;
            } else {
                lqgVar = new lqg(this, la3Var);
            }
        } else {
            lqgVar = new lqg(this, la3Var);
        }
        Object obj = lqgVar.v;
        int i2 = lqgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            cw0 cw0Var = new cw0(wv0Var, ja3Var, (byte) 2);
            lqgVar.x = 1;
            Object objE = jn4.E(this.a, cw0Var, lqgVar);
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
    public final Object V(wv0 wv0Var, la3 la3Var) {
        mqg mqgVar;
        if (la3Var instanceof mqg) {
            mqgVar = (mqg) la3Var;
            int i = mqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mqgVar.x = i - Integer.MIN_VALUE;
            } else {
                mqgVar = new mqg(this, la3Var);
            }
        } else {
            mqgVar = new mqg(this, la3Var);
        }
        Object obj = mqgVar.v;
        int i2 = mqgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 8);
            mqgVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, mqgVar);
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
    public final Object W(wv0 wv0Var, boolean z2, la3 la3Var) {
        nqg nqgVar;
        if (la3Var instanceof nqg) {
            nqgVar = (nqg) la3Var;
            int i = nqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nqgVar.x = i - Integer.MIN_VALUE;
            } else {
                nqgVar = new nqg(this, la3Var);
            }
        } else {
            nqgVar = new nqg(this, la3Var);
        }
        Object obj = nqgVar.v;
        int i2 = nqgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            oqg oqgVar = new oqg(this, wv0Var, z2, null, (byte) 0);
            nqgVar.x = 1;
            Object objE = jn4.E(this.a, oqgVar, nqgVar);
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
    public final Object X(la3 la3Var) {
        pqg pqgVar;
        if (la3Var instanceof pqg) {
            pqgVar = (pqg) la3Var;
            int i = pqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                pqgVar.x = i - Integer.MIN_VALUE;
            } else {
                pqgVar = new pqg(this, la3Var);
            }
        } else {
            pqgVar = new pqg(this, la3Var);
        }
        Object obj = pqgVar.v;
        int i2 = pqgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            pse pseVar = new pse((byte) 26);
            pqgVar.x = 1;
            Object objE = jn4.E(this.a, pseVar, pqgVar);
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
    public final Object Y(ws3 ws3Var, la3 la3Var) {
        qqg qqgVar;
        if (la3Var instanceof qqg) {
            qqgVar = (qqg) la3Var;
            int i = qqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qqgVar.x = i - Integer.MIN_VALUE;
            } else {
                qqgVar = new qqg(this, la3Var);
            }
        } else {
            qqgVar = new qqg(this, la3Var);
        }
        Object obj = qqgVar.v;
        int i2 = qqgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            lhg lhgVar = new lhg(ws3Var, ja3Var, (byte) 4);
            qqgVar.x = 1;
            Object objE = jn4.E(this.a, lhgVar, qqgVar);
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
    public final Object Z(wv0 wv0Var, long j, la3 la3Var) {
        rqg rqgVar;
        if (la3Var instanceof rqg) {
            rqgVar = (rqg) la3Var;
            int i = rqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rqgVar.x = i - Integer.MIN_VALUE;
            } else {
                rqgVar = new rqg(this, la3Var);
            }
        } else {
            rqgVar = new rqg(this, la3Var);
        }
        Object obj = rqgVar.v;
        int i2 = rqgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            su9 su9Var = new su9(this, wv0Var, j, null);
            rqgVar.x = 1;
            Object objE = jn4.E(this.a, su9Var, rqgVar);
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object a(wv0 wv0Var, Set set, long j, la3 la3Var) {
        ing ingVar;
        if (la3Var instanceof ing) {
            ingVar = (ing) la3Var;
            int i = ingVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ingVar.x = i - Integer.MIN_VALUE;
            } else {
                ingVar = new ing(this, la3Var);
            }
        } else {
            ingVar = new ing(this, la3Var);
        }
        ing ingVar2 = ingVar;
        Object obj = ingVar2.v;
        int i2 = ingVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            cm8 cm8Var = new cm8(this, wv0Var, set, j, null, (byte) 2);
            ingVar2.x = 1;
            Object objE = jn4.E(this.a, cm8Var, ingVar2);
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
    public final Object a0(wv0 wv0Var, String str, la3 la3Var) {
        sqg sqgVar;
        if (la3Var instanceof sqg) {
            sqgVar = (sqg) la3Var;
            int i = sqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                sqgVar.x = i - Integer.MIN_VALUE;
            } else {
                sqgVar = new sqg(this, la3Var);
            }
        } else {
            sqgVar = new sqg(this, la3Var);
        }
        Object obj = sqgVar.v;
        int i2 = sqgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            tqg tqgVar = new tqg(str, this, wv0Var, (ja3) null);
            sqgVar.x = 1;
            Object objE = jn4.E(this.a, tqgVar, sqgVar);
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
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0057, code lost:
    
        if (k0(r7, r0) == r5) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.wv0 r7, defpackage.la3 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.jng
            if (r0 == 0) goto L13
            r0 = r8
            jng r0 = (defpackage.jng) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            jng r0 = new jng
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L37
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r8)
            goto L5a
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            wv0 r7 = r0.v
            defpackage.d26.N(r8)
            goto L44
        L37:
            defpackage.d26.N(r8)
            r0.v = r7
            r0.y = r4
            java.lang.Object r8 = r6.G(r7, r0)
            if (r8 == r5) goto L59
        L44:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L4f
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L4f:
            r0.v = r2
            r0.y = r3
            java.lang.Object r6 = r6.k0(r7, r0)
            if (r6 != r5) goto L5a
        L59:
            return r5
        L5a:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zsg.b(wv0, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b0(wv0 wv0Var, boolean z2, la3 la3Var) {
        uqg uqgVar;
        if (la3Var instanceof uqg) {
            uqgVar = (uqg) la3Var;
            int i = uqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                uqgVar.x = i - Integer.MIN_VALUE;
            } else {
                uqgVar = new uqg(this, la3Var);
            }
        } else {
            uqgVar = new uqg(this, la3Var);
        }
        Object obj = uqgVar.v;
        int i2 = uqgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            oqg oqgVar = new oqg(this, wv0Var, z2, null, (byte) 1);
            uqgVar.x = 1;
            Object objE = jn4.E(this.a, oqgVar, uqgVar);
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
    public final Object c(wv0 wv0Var, la3 la3Var) {
        kng kngVar;
        if (la3Var instanceof kng) {
            kngVar = (kng) la3Var;
            int i = kngVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                kngVar.x = i - Integer.MIN_VALUE;
            } else {
                kngVar = new kng(this, la3Var);
            }
        } else {
            kngVar = new kng(this, la3Var);
        }
        Object obj = kngVar.v;
        int i2 = kngVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            lng lngVar = new lng(this, wv0Var, ja3Var, (byte) 0);
            kngVar.x = 1;
            Object objE = jn4.E(this.a, lngVar, kngVar);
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
    public final Object c0(wv0 wv0Var, int i, String str, String str2, la3 la3Var) {
        vqg vqgVar;
        if (la3Var instanceof vqg) {
            vqgVar = (vqg) la3Var;
            int i2 = vqgVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vqgVar.x = i2 - Integer.MIN_VALUE;
            } else {
                vqgVar = new vqg(this, la3Var);
            }
        } else {
            vqgVar = new vqg(this, la3Var);
        }
        Object obj = vqgVar.v;
        int i3 = vqgVar.x;
        if (i3 == 0) {
            d26.N(obj);
            wqg wqgVar = new wqg(this, wv0Var, i, str, str2, null);
            vqgVar.x = 1;
            Object objE = jn4.E(this.a, wqgVar, vqgVar);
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
    public final Object d(wv0 wv0Var, la3 la3Var) {
        mng mngVar;
        if (la3Var instanceof mng) {
            mngVar = (mng) la3Var;
            int i = mngVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mngVar.x = i - Integer.MIN_VALUE;
            } else {
                mngVar = new mng(this, la3Var);
            }
        } else {
            mngVar = new mng(this, la3Var);
        }
        Object obj = mngVar.v;
        int i2 = mngVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 0);
            mngVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, mngVar);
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
    public final Object d0(wv0 wv0Var, la3 la3Var) {
        xqg xqgVar;
        if (la3Var instanceof xqg) {
            xqgVar = (xqg) la3Var;
            int i = xqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xqgVar.x = i - Integer.MIN_VALUE;
            } else {
                xqgVar = new xqg(this, la3Var);
            }
        } else {
            xqgVar = new xqg(this, la3Var);
        }
        Object obj = xqgVar.v;
        int i2 = xqgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 9);
            xqgVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, xqgVar);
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
    public final Object e(la3 la3Var) {
        qng qngVar;
        if (la3Var instanceof qng) {
            qngVar = (qng) la3Var;
            int i = qngVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qngVar.x = i - Integer.MIN_VALUE;
            } else {
                qngVar = new qng(this, la3Var);
            }
        } else {
            qngVar = new qng(this, la3Var);
        }
        Object objV = qngVar.v;
        int i2 = qngVar.x;
        woi woiVar = woi.a;
        eo3 eo3Var = this.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            xrb xrbVar = new xrb(eo3Var.b(), (byte) 23);
            qngVar.x = 1;
            objV = bf3.v(xrbVar, qngVar);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objV);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objV);
        if (!((Boolean) objV).booleanValue()) {
            pse pseVar = new pse((byte) 25);
            qngVar.x = 2;
            if (jn4.E(eo3Var, pseVar, qngVar) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e0(wv0 wv0Var, boolean z2, la3 la3Var) {
        yqg yqgVar;
        if (la3Var instanceof yqg) {
            yqgVar = (yqg) la3Var;
            int i = yqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                yqgVar.x = i - Integer.MIN_VALUE;
            } else {
                yqgVar = new yqg(this, la3Var);
            }
        } else {
            yqgVar = new yqg(this, la3Var);
        }
        Object obj = yqgVar.v;
        int i2 = yqgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            oqg oqgVar = new oqg(this, wv0Var, z2, null, (byte) 2);
            yqgVar.x = 1;
            Object objE = jn4.E(this.a, oqgVar, yqgVar);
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
    public final Object f(wv0 wv0Var, la3 la3Var) {
        rng rngVar;
        if (la3Var instanceof rng) {
            rngVar = (rng) la3Var;
            int i = rngVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rngVar.x = i - Integer.MIN_VALUE;
            } else {
                rngVar = new rng(this, la3Var);
            }
        } else {
            rngVar = new rng(this, la3Var);
        }
        Object obj = rngVar.v;
        int i2 = rngVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, b);
            rngVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, rngVar);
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
    public final Object f0(wv0 wv0Var, boolean z2, la3 la3Var) {
        zqg zqgVar;
        if (la3Var instanceof zqg) {
            zqgVar = (zqg) la3Var;
            int i = zqgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zqgVar.x = i - Integer.MIN_VALUE;
            } else {
                zqgVar = new zqg(this, la3Var);
            }
        } else {
            zqgVar = new zqg(this, la3Var);
        }
        Object obj = zqgVar.v;
        int i2 = zqgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            oqg oqgVar = new oqg(this, wv0Var, z2, null, (byte) 3);
            zqgVar.x = 1;
            Object objE = jn4.E(this.a, oqgVar, zqgVar);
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
    public final Object g(wv0 wv0Var, la3 la3Var) {
        sng sngVar;
        if (la3Var instanceof sng) {
            sngVar = (sng) la3Var;
            int i = sngVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                sngVar.x = i - Integer.MIN_VALUE;
            } else {
                sngVar = new sng(this, la3Var);
            }
        } else {
            sngVar = new sng(this, la3Var);
        }
        Object obj = sngVar.v;
        int i2 = sngVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 2);
            sngVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, sngVar);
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
    public final Object g0(wv0 wv0Var, long j, la3 la3Var) {
        arg argVar;
        if (la3Var instanceof arg) {
            argVar = (arg) la3Var;
            int i = argVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                argVar.x = i - Integer.MIN_VALUE;
            } else {
                argVar = new arg(this, la3Var);
            }
        } else {
            argVar = new arg(this, la3Var);
        }
        Object obj = argVar.v;
        int i2 = argVar.x;
        if (i2 == 0) {
            d26.N(obj);
            brg brgVar = new brg(this, wv0Var, j, null);
            argVar.x = 1;
            Object objE = jn4.E(this.a, brgVar, argVar);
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
    public final Object h(wv0 wv0Var, String str, la3 la3Var) {
        tng tngVar;
        if (la3Var instanceof tng) {
            tngVar = (tng) la3Var;
            int i = tngVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                tngVar.x = i - Integer.MIN_VALUE;
            } else {
                tngVar = new tng(this, la3Var);
            }
        } else {
            tngVar = new tng(this, la3Var);
        }
        Object obj = tngVar.v;
        int i2 = tngVar.x;
        if (i2 == 0) {
            d26.N(obj);
            oc6 oc6Var = new oc6(this, wv0Var, str, null, (byte) 1);
            tngVar.x = 1;
            Object objE = jn4.E(this.a, oc6Var, tngVar);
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
    public final Object h0(wv0 wv0Var, boolean z2, la3 la3Var) {
        crg crgVar;
        if (la3Var instanceof crg) {
            crgVar = (crg) la3Var;
            int i = crgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                crgVar.x = i - Integer.MIN_VALUE;
            } else {
                crgVar = new crg(this, la3Var);
            }
        } else {
            crgVar = new crg(this, la3Var);
        }
        Object obj = crgVar.v;
        int i2 = crgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            oqg oqgVar = new oqg(z2, this, wv0Var, null);
            crgVar.x = 1;
            Object objE = jn4.E(this.a, oqgVar, crgVar);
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

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object i(wv0 wv0Var, long j, q21 q21Var, la3 la3Var) {
        ung ungVar;
        if (la3Var instanceof ung) {
            ungVar = (ung) la3Var;
            int i = ungVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ungVar.x = i - Integer.MIN_VALUE;
            } else {
                ungVar = new ung(this, la3Var);
            }
        } else {
            ungVar = new ung(this, la3Var);
        }
        ung ungVar2 = ungVar;
        Object obj = ungVar2.v;
        int i2 = ungVar2.x;
        if (i2 == 0) {
            d26.N(obj);
            cm8 cm8Var = new cm8(this, wv0Var, q21Var, j, null, (byte) 3);
            ungVar2.x = 1;
            Object objE = jn4.E(this.a, cm8Var, ungVar2);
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
    public final Object i0(tl9 tl9Var, la3 la3Var) {
        drg drgVar;
        if (la3Var instanceof drg) {
            drgVar = (drg) la3Var;
            int i = drgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                drgVar.x = i - Integer.MIN_VALUE;
            } else {
                drgVar = new drg(this, la3Var);
            }
        } else {
            drgVar = new drg(this, la3Var);
        }
        Object obj = drgVar.v;
        int i2 = drgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            lhg lhgVar = new lhg(tl9Var, ja3Var, (byte) 5);
            drgVar.x = 1;
            Object objE = jn4.E(this.a, lhgVar, drgVar);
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
    public final Object j(wv0 wv0Var, la3 la3Var) {
        vng vngVar;
        if (la3Var instanceof vng) {
            vngVar = (vng) la3Var;
            int i = vngVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                vngVar.x = i - Integer.MIN_VALUE;
            } else {
                vngVar = new vng(this, la3Var);
            }
        } else {
            vngVar = new vng(this, la3Var);
        }
        Object obj = vngVar.v;
        int i2 = vngVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i2 == 0) {
            d26.N(obj);
            cw0 cw0Var = new cw0(wv0Var, ja3Var, b);
            vngVar.x = 1;
            Object objE = jn4.E(this.a, cw0Var, vngVar);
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
    public final Object j0(wv0 wv0Var, int i, la3 la3Var) {
        erg ergVar;
        if (la3Var instanceof erg) {
            ergVar = (erg) la3Var;
            int i2 = ergVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ergVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ergVar = new erg(this, la3Var);
            }
        } else {
            ergVar = new erg(this, la3Var);
        }
        Object obj = ergVar.v;
        int i3 = ergVar.x;
        if (i3 == 0) {
            d26.N(obj);
            g16 g16Var = new g16(i, (Object) this, (Enum) wv0Var, (ja3) null, (byte) 3);
            ergVar.x = 1;
            Object objE = jn4.E(this.a, g16Var, ergVar);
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
    public final Object k(la3 la3Var) {
        wng wngVar;
        if (la3Var instanceof wng) {
            wngVar = (wng) la3Var;
            int i = wngVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                wngVar.x = i - Integer.MIN_VALUE;
            } else {
                wngVar = new wng(this, la3Var);
            }
        } else {
            wngVar = new wng(this, la3Var);
        }
        Object obj = wngVar.v;
        int i2 = wngVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            vi viVar = new vi(this, ja3Var, (byte) 21);
            wngVar.x = 1;
            Object objE = jn4.E(this.a, viVar, wngVar);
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
    public final Object k0(wv0 wv0Var, la3 la3Var) {
        frg frgVar;
        if (la3Var instanceof frg) {
            frgVar = (frg) la3Var;
            int i = frgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                frgVar.x = i - Integer.MIN_VALUE;
            } else {
                frgVar = new frg(this, la3Var);
            }
        } else {
            frgVar = new frg(this, la3Var);
        }
        Object obj = frgVar.v;
        int i2 = frgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 10);
            frgVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, frgVar);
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
    public final Object l(wv0 wv0Var, la3 la3Var) {
        xng xngVar;
        if (la3Var instanceof xng) {
            xngVar = (xng) la3Var;
            int i = xngVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                xngVar.x = i - Integer.MIN_VALUE;
            } else {
                xngVar = new xng(this, la3Var);
            }
        } else {
            xngVar = new xng(this, la3Var);
        }
        Object obj = xngVar.v;
        int i2 = xngVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 3);
            xngVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, xngVar);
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
    public final Object l0(wv0 wv0Var, Set set, la3 la3Var) {
        grg grgVar;
        if (la3Var instanceof grg) {
            grgVar = (grg) la3Var;
            int i = grgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                grgVar.x = i - Integer.MIN_VALUE;
            } else {
                grgVar = new grg(this, la3Var);
            }
        } else {
            grgVar = new grg(this, la3Var);
        }
        Object obj = grgVar.v;
        int i2 = grgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            hrg hrgVar = new hrg(set, this, wv0Var, null, (byte) 0);
            grgVar.x = 1;
            Object objE = jn4.E(this.a, hrgVar, grgVar);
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

    public final aog m(wv0 wv0Var) {
        wv0Var.getClass();
        return new aog(this.a.b(), this, wv0Var, (byte) 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m0(wv0 wv0Var, String str, int i, int i2, ja3 ja3Var) {
        irg irgVar;
        if (ja3Var instanceof irg) {
            irgVar = (irg) ja3Var;
            int i3 = irgVar.x;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                irgVar.x = i3 - Integer.MIN_VALUE;
            } else {
                irgVar = new irg(this, ja3Var);
            }
        } else {
            irgVar = new irg(this, ja3Var);
        }
        Object obj = irgVar.v;
        int i4 = irgVar.x;
        if (i4 == 0) {
            d26.N(obj);
            jrg jrgVar = new jrg(this, wv0Var, str, i, i2, (ja3) null);
            irgVar.x = 1;
            Object objE = jn4.E(this.a, jrgVar, irgVar);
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
    public final Object n0(wv0 wv0Var, la3 la3Var) {
        krg krgVar;
        if (la3Var instanceof krg) {
            krgVar = (krg) la3Var;
            int i = krgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                krgVar.x = i - Integer.MIN_VALUE;
            } else {
                krgVar = new krg(this, la3Var);
            }
        } else {
            krgVar = new krg(this, la3Var);
        }
        Object obj = krgVar.v;
        int i2 = krgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            cw0 cw0Var = new cw0(wv0Var, ja3Var, (byte) 3);
            krgVar.x = 1;
            Object objE = jn4.E(this.a, cw0Var, krgVar);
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
    public final Object o(wv0 wv0Var, wfb wfbVar, ja3 ja3Var) {
        bog bogVar;
        if (ja3Var instanceof bog) {
            bogVar = (bog) ja3Var;
            int i = bogVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                bogVar.x = i - Integer.MIN_VALUE;
            } else {
                bogVar = new bog(this, ja3Var);
            }
        } else {
            bogVar = new bog(this, ja3Var);
        }
        Object obj = bogVar.v;
        int i2 = bogVar.x;
        if (i2 == 0) {
            d26.N(obj);
            xh xhVar = new xh((Object) this, (Object) wv0Var, (Object) wfbVar, (ja3) null, (byte) 29);
            bogVar.x = 1;
            Object objE = jn4.E(this.a, xhVar, bogVar);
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
    public final Object o0(boolean z2, la3 la3Var) {
        lrg lrgVar;
        if (la3Var instanceof lrg) {
            lrgVar = (lrg) la3Var;
            int i = lrgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                lrgVar.x = i - Integer.MIN_VALUE;
            } else {
                lrgVar = new lrg(this, la3Var);
            }
        } else {
            lrgVar = new lrg(this, la3Var);
        }
        Object obj = lrgVar.v;
        int i2 = lrgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z2, ja3Var, (byte) 14);
            lrgVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, lrgVar);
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
    public final Object p0(boolean z2, la3 la3Var) {
        mrg mrgVar;
        if (la3Var instanceof mrg) {
            mrgVar = (mrg) la3Var;
            int i = mrgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                mrgVar.x = i - Integer.MIN_VALUE;
            } else {
                mrgVar = new mrg(this, la3Var);
            }
        } else {
            mrgVar = new mrg(this, la3Var);
        }
        Object obj = mrgVar.v;
        int i2 = mrgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z2, ja3Var, (byte) 15);
            mrgVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, mrgVar);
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
    public final Object q0(boolean z2, la3 la3Var) {
        nrg nrgVar;
        if (la3Var instanceof nrg) {
            nrgVar = (nrg) la3Var;
            int i = nrgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                nrgVar.x = i - Integer.MIN_VALUE;
            } else {
                nrgVar = new nrg(this, la3Var);
            }
        } else {
            nrgVar = new nrg(this, la3Var);
        }
        Object obj = nrgVar.v;
        int i2 = nrgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z2, ja3Var, (byte) 16);
            nrgVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, nrgVar);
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

    public final Object r(wv0 wv0Var, la3 la3Var) {
        return bf3.v(new aog(this.a.b(), this, wv0Var, (byte) 2), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object r0(boolean z2, la3 la3Var) {
        org orgVar;
        if (la3Var instanceof org) {
            orgVar = (org) la3Var;
            int i = orgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                orgVar.x = i - Integer.MIN_VALUE;
            } else {
                orgVar = new org(this, la3Var);
            }
        } else {
            orgVar = new org(this, la3Var);
        }
        Object obj = orgVar.v;
        int i2 = orgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z2, ja3Var, (byte) 17);
            orgVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, orgVar);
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

    public final Object s(wv0 wv0Var, o2j o2jVar) {
        return bf3.v(new jog(this.a.b(), this, wv0Var, (byte) 1), o2jVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s0(wv0 wv0Var, boolean z2, la3 la3Var) {
        prg prgVar;
        if (la3Var instanceof prg) {
            prgVar = (prg) la3Var;
            int i = prgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                prgVar.x = i - Integer.MIN_VALUE;
            } else {
                prgVar = new prg(this, la3Var);
            }
        } else {
            prgVar = new prg(this, la3Var);
        }
        Object obj = prgVar.v;
        int i2 = prgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            oqg oqgVar = new oqg(this, wv0Var, z2, null, (byte) 5);
            prgVar.x = 1;
            Object objE = jn4.E(this.a, oqgVar, prgVar);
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

    public final Object t(wv0 wv0Var, o2j o2jVar) {
        return bf3.v(new aog(this.a.b(), this, wv0Var, (byte) 3), o2jVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t0(boolean z2, la3 la3Var) {
        qrg qrgVar;
        if (la3Var instanceof qrg) {
            qrgVar = (qrg) la3Var;
            int i = qrgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                qrgVar.x = i - Integer.MIN_VALUE;
            } else {
                qrgVar = new qrg(this, la3Var);
            }
        } else {
            qrgVar = new qrg(this, la3Var);
        }
        Object obj = qrgVar.v;
        int i2 = qrgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z2, ja3Var, (byte) 18);
            qrgVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, qrgVar);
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

    public final Object u(wv0 wv0Var, la3 la3Var) {
        return bf3.v(new jog(this.a.b(), this, wv0Var, (byte) 5), la3Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u0(boolean z2, la3 la3Var) {
        rrg rrgVar;
        if (la3Var instanceof rrg) {
            rrgVar = (rrg) la3Var;
            int i = rrgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                rrgVar.x = i - Integer.MIN_VALUE;
            } else {
                rrgVar = new rrg(this, la3Var);
            }
        } else {
            rrgVar = new rrg(this, la3Var);
        }
        Object obj = rrgVar.v;
        int i2 = rrgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z2, ja3Var, (byte) 19);
            rrgVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, rrgVar);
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
    public final Object v0(boolean z2, la3 la3Var) {
        srg srgVar;
        if (la3Var instanceof srg) {
            srgVar = (srg) la3Var;
            int i = srgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                srgVar.x = i - Integer.MIN_VALUE;
            } else {
                srgVar = new srg(this, la3Var);
            }
        } else {
            srgVar = new srg(this, la3Var);
        }
        Object obj = srgVar.v;
        int i2 = srgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            pze pzeVar = new pze(z2, ja3Var, (byte) 20);
            srgVar.x = 1;
            Object objE = jn4.E(this.a, pzeVar, srgVar);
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
    public final Object w0(wv0 wv0Var, la3 la3Var) {
        trg trgVar;
        if (la3Var instanceof trg) {
            trgVar = (trg) la3Var;
            int i = trgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                trgVar.x = i - Integer.MIN_VALUE;
            } else {
                trgVar = new trg(this, la3Var);
            }
        } else {
            trgVar = new trg(this, la3Var);
        }
        Object obj = trgVar.v;
        int i2 = trgVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            nng nngVar = new nng(this, wv0Var, ja3Var, (byte) 11);
            trgVar.x = 1;
            Object objE = jn4.E(this.a, nngVar, trgVar);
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
    public final Object x0(wv0 wv0Var, String str, la3 la3Var) {
        urg urgVar;
        if (la3Var instanceof urg) {
            urgVar = (urg) la3Var;
            int i = urgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                urgVar.x = i - Integer.MIN_VALUE;
            } else {
                urgVar = new urg(this, la3Var);
            }
        } else {
            urgVar = new urg(this, la3Var);
        }
        Object obj = urgVar.v;
        int i2 = urgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            tqg tqgVar = new tqg(this, wv0Var, str, (ja3) null);
            urgVar.x = 1;
            Object objE = jn4.E(this.a, tqgVar, urgVar);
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

    public final jog y0(wv0 wv0Var) {
        wv0Var.getClass();
        return new jog(this.a.b(), this, wv0Var, (byte) 13);
    }
}
