package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class nuc {
    public static final qpb f = new qpb("rating_source_order");
    public static final qpb g = new qpb("rating_source_disabled");
    public static final qpb h = new qpb("episode_ratings_source");
    public static final qpb i = new qpb("episode_ratings_view");
    public final eo3 a;
    public final oyc b;
    public final oyc c;
    public final oyc d;
    public final oyc e;

    public nuc(hc3 hc3Var, eo3 eo3Var) {
        hc3Var.getClass();
        eo3Var.getClass();
        this.a = eo3Var;
        guc gucVar = new guc(eo3Var.b(), this, (byte) 0);
        ay3 ay3Var = xc4.a;
        gx3 gx3Var = gx3.u;
        rg5 rg5VarK = qgl.K(gucVar, gx3Var);
        ws4 ws4Var = ytc.a;
        jy1 jy1Var = nqe.a;
        this.b = rn3.W(rg5VarK, hc3Var, jy1Var, ws4Var);
        this.c = rn3.W(qgl.K(new guc(eo3Var.b(), this, (byte) 1), gx3Var), hc3Var, jy1Var, tp4.q);
        this.d = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 3), gx3Var), hc3Var, jy1Var, null);
        this.e = rn3.W(qgl.K(new xrb(eo3Var.b(), (byte) 4), gx3Var), hc3Var, jy1Var, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        ztc ztcVar;
        if (la3Var instanceof ztc) {
            ztcVar = (ztc) la3Var;
            int i2 = ztcVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ztcVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ztcVar = new ztc(this, la3Var);
            }
        } else {
            ztcVar = new ztc(this, la3Var);
        }
        Object obj = ztcVar.v;
        int i3 = ztcVar.x;
        if (i3 == 0) {
            d26.N(obj);
            fv9 fv9Var = new fv9((byte) 13);
            ztcVar.x = 1;
            Object objE = jn4.E(this.a, fv9Var, ztcVar);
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
    public final Object b(deb debVar, la3 la3Var) {
        auc aucVar;
        if (la3Var instanceof auc) {
            aucVar = (auc) la3Var;
            int i2 = aucVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aucVar.x = i2 - Integer.MIN_VALUE;
            } else {
                aucVar = new auc(this, la3Var);
            }
        } else {
            aucVar = new auc(this, la3Var);
        }
        Object obj = aucVar.v;
        int i3 = aucVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(obj);
            zc zcVar = new zc(debVar, ja3Var, b);
            aucVar.x = 1;
            Object objE = jn4.E(this.a, zcVar, aucVar);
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
        buc bucVar;
        if (la3Var instanceof buc) {
            bucVar = (buc) la3Var;
            int i2 = bucVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bucVar.x = i2 - Integer.MIN_VALUE;
            } else {
                bucVar = new buc(this, la3Var);
            }
        } else {
            bucVar = new buc(this, la3Var);
        }
        Object obj = bucVar.v;
        int i3 = bucVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            rbc rbcVar = new rbc(str, ja3Var, (byte) 8);
            bucVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, bucVar);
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
        cuc cucVar;
        if (la3Var instanceof cuc) {
            cucVar = (cuc) la3Var;
            int i2 = cucVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cucVar.x = i2 - Integer.MIN_VALUE;
            } else {
                cucVar = new cuc(this, la3Var);
            }
        } else {
            cucVar = new cuc(this, la3Var);
        }
        Object obj = cucVar.v;
        int i3 = cucVar.x;
        ja3 ja3Var = null;
        if (i3 == 0) {
            d26.N(obj);
            rbc rbcVar = new rbc(str, ja3Var, (byte) 9);
            cucVar.x = 1;
            Object objE = jn4.E(this.a, rbcVar, cucVar);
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
    public final Object e(ArrayList arrayList, la3 la3Var) {
        duc ducVar;
        if (la3Var instanceof duc) {
            ducVar = (duc) la3Var;
            int i2 = ducVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ducVar.x = i2 - Integer.MIN_VALUE;
            } else {
                ducVar = new duc(this, la3Var);
            }
        } else {
            ducVar = new duc(this, la3Var);
        }
        Object obj = ducVar.v;
        int i3 = ducVar.x;
        ja3 ja3Var = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(obj);
            bd bdVar = new bd(arrayList, ja3Var, b);
            ducVar.x = 1;
            Object objE = jn4.E(this.a, bdVar, ducVar);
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
