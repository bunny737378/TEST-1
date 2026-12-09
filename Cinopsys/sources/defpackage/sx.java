package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.data.worker.NotificationCheckWorker;

/* JADX INFO: loaded from: classes.dex */
public final class sx {
    public static final ef8 c = new ef8("SyncWorker");
    public final Context a;
    public final ey6 b;

    public sx(Context context, ey6 ey6Var) {
        this.a = context;
        this.b = ey6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, boolean z2, la3 la3Var) {
        rx rxVar;
        if (la3Var instanceof rx) {
            rxVar = (rx) la3Var;
            int i = rxVar.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                rxVar.y = i - Integer.MIN_VALUE;
            } else {
                rxVar = new rx(this, la3Var);
            }
        } else {
            rxVar = new rx(this, la3Var);
        }
        Object obj = rxVar.w;
        int i2 = rxVar.y;
        woi woiVar = woi.a;
        ey6 ey6Var = this.b;
        if (i2 == 0) {
            d26.N(obj);
            Context context = this.a;
            t8k.b(context);
            ef8 ef8Var = NotificationCheckWorker.p;
            bki.Y(context);
            c.getClass();
            if (z) {
                rxVar.v = z2;
                rxVar.y = 1;
                Object objC = ey6Var.b.c(rxVar);
                jc3 jc3Var = jc3.q;
                if (objC != jc3Var) {
                    objC = woiVar;
                }
                if (objC == jc3Var) {
                    return jc3Var;
                }
            }
            return woiVar;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z2 = rxVar.v;
        d26.N(obj);
        if (!z2) {
            vc7 vc7Var = ef8.b;
            fji fjiVar = fji.t;
            fjiVar.toString();
            ey6Var.e.n(null, fjiVar);
        }
        return woiVar;
    }
}
