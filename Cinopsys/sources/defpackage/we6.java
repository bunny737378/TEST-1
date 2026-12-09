package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class we6 {
    public static final ef8 a = new ef8("HistoryRemovalRating");

    public static final e5d a(wv0 wv0Var, boolean z, boolean z2, boolean z3) {
        wv0Var.getClass();
        e5d e5dVar = e5d.q;
        if (!z || !z2) {
            return e5dVar;
        }
        if (z3 && nsh.m(wv0Var)) {
            return e5d.t;
        }
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                return e5dVar;
            }
            if (iOrdinal != 3) {
                qp3.c();
                return null;
            }
        }
        return e5d.u;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object b(boolean z, gt5 gt5Var, gt5 gt5Var2, la3 la3Var) {
        ve6 ve6Var;
        gt5 gt5Var3;
        if (la3Var instanceof ve6) {
            ve6Var = (ve6) la3Var;
            int i = ve6Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                ve6Var.y = i - Integer.MIN_VALUE;
            } else {
                ve6Var = new ve6(la3Var);
            }
        } else {
            ve6Var = new ve6(la3Var);
        }
        Object obj = ve6Var.x;
        int i2 = ve6Var.y;
        woi woiVar = woi.a;
        Object obj2 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj);
                ve6Var.w = (ojg) gt5Var2;
                ve6Var.v = z;
                ve6Var.y = 1;
                gt5Var3 = gt5Var2;
                if (gt5Var.j(ve6Var) != obj2) {
                }
                return obj2;
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = ve6Var.v;
            gt5 gt5Var4 = (gt5) ve6Var.w;
            d26.N(obj);
            gt5Var3 = gt5Var4;
            if (z) {
                ve6Var.w = null;
                ve6Var.v = z;
                ve6Var.y = 2;
                if (gt5Var3.j(ve6Var) == obj2) {
                    return obj2;
                }
            }
            return woiVar;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            leg.X0(a.a, e2, "Rating removal after history removal failed", true);
            return woiVar;
        }
    }
}
