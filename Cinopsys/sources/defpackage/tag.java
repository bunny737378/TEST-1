package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class tag {
    public static final Map a = jk8.S(new k3b(rag.t, new uag(3, "IMMEDIATE_WITHOUT_PRORATION", "INSTANT_NO_PRORATION", r46.WITHOUT_PRORATION)), new k3b(rag.u, new uag(1, "IMMEDIATE_WITH_TIME_PRORATION", "INSTANT_PRORATED_DATE", r46.WITH_TIME_PRORATION)), new k3b(rag.v, new uag(5, "IMMEDIATE_AND_CHARGE_FULL_PRICE", null, r46.CHARGE_FULL_PRICE)), new k3b(rag.w, new uag(2, "IMMEDIATE_AND_CHARGE_PRORATED_PRICE", "INSTANT_PRORATED_CHARGE", r46.CHARGE_PRORATED_PRICE)), new k3b(rag.x, new uag(6, "DEFERRED", "DEFERRED", r46.DEFERRED)));

    public static final rag a(r46 r46Var) {
        r46Var.getClass();
        int i = sag.b[r46Var.ordinal()];
        if (i == 1) {
            return rag.t;
        }
        if (i == 2) {
            return rag.u;
        }
        if (i == 3) {
            return rag.v;
        }
        if (i == 4) {
            return rag.w;
        }
        if (i == 5) {
            return rag.x;
        }
        qp3.c();
        return null;
    }

    public static final rag b(l9d l9dVar) {
        if (l9dVar == null) {
            return null;
        }
        if (l9dVar instanceof rag) {
            return (rag) l9dVar;
        }
        if (l9dVar instanceof r46) {
            return a((r46) l9dVar);
        }
        return null;
    }
}
