package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class bjg {
    public static final qpb m = new qpb("is_supporter");
    public static final qpb n = new qpb("is_subscriber");
    public static final qpb o = new qpb("is_lifetime");
    public static final qpb p = new qpb("premium_lost");
    public static final qpb q = new qpb("premium_missing_since");
    public static final qpb r = new qpb("supporter_medal_revealed");
    public static final qpb s = new qpb("purchases_synced");
    public static final qpb t = new qpb("subscription_product_id");
    public static final qpb u = new qpb("total_tip_count");
    public static final qpb v = new qpb("last_tip_product_id");
    public static final qpb w = new qpb("stats_unlocked");
    public static final qpb x = new qpb("stats_unlock_migrated");
    public static final Set y = ze0.f1(new String[]{"tip_popcorn", "tip_movie_ticket"});
    public final eo3 a;
    public final xrb b;
    public final xrb c;
    public final xrb d;
    public final ph5 e;
    public final xrb f;
    public final xrb g;
    public final n5g h;
    public final oyc i;
    public final xrb j;
    public final xrb k;
    public final nwf l;

    public bjg(eo3 eo3Var) {
        eo3Var.getClass();
        this.a = eo3Var;
        this.b = new xrb(eo3Var.b(), (byte) 16);
        this.c = new xrb(eo3Var.b(), (byte) 17);
        this.d = new xrb(eo3Var.b(), (byte) 18);
        this.e = new ph5(eo3Var.b(), this, (byte) 8);
        this.f = new xrb(eo3Var.b(), (byte) 19);
        this.g = new xrb(eo3Var.b(), (byte) 20);
        n5g n5gVarA = o5g.a(null);
        this.h = n5gVarA;
        this.i = rn3.s(n5gVarA);
        this.j = new xrb(eo3Var.b(), (byte) 21);
        this.k = new xrb(eo3Var.b(), (byte) 22);
        this.l = new nwf(eo3Var.b(), (byte) 2);
    }

    public static boolean c(t3a t3aVar) {
        Object objC = t3aVar.c(o);
        Boolean bool = Boolean.TRUE;
        return e77.i(objC, bool) || e77.i(t3aVar.c(n), bool);
    }

    public static void h(t3a t3aVar, boolean z, String str) {
        t3aVar.e(o, Boolean.valueOf(z));
        qpb qpbVar = t;
        qpb qpbVar2 = n;
        if (str == null) {
            t3aVar.e(qpbVar2, Boolean.FALSE);
            t3aVar.d(qpbVar);
        } else {
            Boolean bool = Boolean.TRUE;
            t3aVar.e(qpbVar2, bool);
            t3aVar.e(m, bool);
            t3aVar.e(qpbVar, str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ja3 ja3Var) {
        cig cigVar;
        if (ja3Var instanceof cig) {
            cigVar = (cig) ja3Var;
            int i = cigVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cigVar.x = i - Integer.MIN_VALUE;
            } else {
                cigVar = new cig(this, ja3Var);
            }
        } else {
            cigVar = new cig(this, ja3Var);
        }
        Object obj = cigVar.v;
        int i2 = cigVar.x;
        if (i2 == 0) {
            d26.N(obj);
            pse pseVar = new pse((byte) 20);
            cigVar.x = 1;
            Object objE = jn4.E(this.a, pseVar, cigVar);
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
    public final Object b(big bigVar, la3 la3Var) {
        dig digVar;
        if (la3Var instanceof dig) {
            digVar = (dig) la3Var;
            int i = digVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                digVar.x = i - Integer.MIN_VALUE;
            } else {
                digVar = new dig(this, la3Var);
            }
        } else {
            digVar = new dig(this, la3Var);
        }
        Object obj = digVar.v;
        int i2 = digVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            dc1 dc1Var = new dc1((byte) 10, ja3Var, (Object) this, (Object) bigVar);
            digVar.x = 1;
            Object objE = jn4.E(this.a, dc1Var, digVar);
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
    public final Object d(la3 la3Var) {
        eig eigVar;
        if (la3Var instanceof eig) {
            eigVar = (eig) la3Var;
            int i = eigVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                eigVar.x = i - Integer.MIN_VALUE;
            } else {
                eigVar = new eig(this, la3Var);
            }
        } else {
            eigVar = new eig(this, la3Var);
        }
        Object obj = eigVar.v;
        int i2 = eigVar.x;
        if (i2 == 0) {
            d26.N(obj);
            pse pseVar = new pse((byte) 21);
            eigVar.x = 1;
            Object objE = jn4.E(this.a, pseVar, eigVar);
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
        fig figVar;
        if (la3Var instanceof fig) {
            figVar = (fig) la3Var;
            int i = figVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                figVar.x = i - Integer.MIN_VALUE;
            } else {
                figVar = new fig(this, la3Var);
            }
        } else {
            figVar = new fig(this, la3Var);
        }
        Object obj = figVar.v;
        int i2 = figVar.x;
        if (i2 == 0) {
            d26.N(obj);
            pse pseVar = new pse((byte) 22);
            figVar.x = 1;
            Object objE = jn4.E(this.a, pseVar, figVar);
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
    public final Object f(String str, la3 la3Var) {
        gig gigVar;
        if (la3Var instanceof gig) {
            gigVar = (gig) la3Var;
            int i = gigVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                gigVar.x = i - Integer.MIN_VALUE;
            } else {
                gigVar = new gig(this, la3Var);
            }
        } else {
            gigVar = new gig(this, la3Var);
        }
        Object obj = gigVar.v;
        int i2 = gigVar.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            sse sseVar = new sse(str, ja3Var, (byte) 15);
            gigVar.x = 1;
            Object objE = jn4.E(this.a, sseVar, gigVar);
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
    public final Object g(la3 la3Var) {
        ajg ajgVar;
        if (la3Var instanceof ajg) {
            ajgVar = (ajg) la3Var;
            int i = ajgVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ajgVar.x = i - Integer.MIN_VALUE;
            } else {
                ajgVar = new ajg(this, la3Var);
            }
        } else {
            ajgVar = new ajg(this, la3Var);
        }
        Object obj = ajgVar.v;
        int i2 = ajgVar.x;
        if (i2 == 0) {
            d26.N(obj);
            pse pseVar = new pse((byte) 23);
            ajgVar.x = 1;
            Object objE = jn4.E(this.a, pseVar, ajgVar);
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
