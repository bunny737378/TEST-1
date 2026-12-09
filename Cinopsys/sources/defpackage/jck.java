package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.data.worker.MirrorWorker;
import java.util.LinkedHashSet;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class jck {
    public final Context a;

    public jck(Context context) {
        context.getClass();
        this.a = context;
    }

    public final void a(wv0 wv0Var, ym9 ym9Var, dp9 dp9Var) {
        wv0Var.getClass();
        ym9Var.getClass();
        dp9Var.getClass();
        lpa lpaVar = new lpa(MirrorWorker.class);
        lpaVar.c.j = new f63(new eaa(null), taa.t, false, false, false, false, -1L, -1L, ql2.D1(new LinkedHashSet()));
        k3b[] k3bVarArr = {new k3b("key", dp9Var.c()), new k3b("version", dp9Var.j())};
        kn3 kn3Var = new kn3((byte) 0);
        for (int i = 0; i < 2; i++) {
            k3b k3bVar = k3bVarArr[i];
            kn3Var.c((String) k3bVar.q, k3bVar.t);
        }
        lpa lpaVar2 = (lpa) lpaVar.h(kn3Var.b());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        mpa mpaVar = (mpa) ((lpa) ((lpa) ((lpa) ((lpa) lpaVar2.g(5L, timeUnit)).e(k31.q, 30L, timeUnit)).a("cinopsys_mirror")).a(dp9Var.c())).b();
        k3b k3bVar2 = (ym9Var.d() == bn9.t || ym9Var.d() == bn9.u) ? new k3b(ym9Var.a(wv0Var), y05.v) : new k3b(dp9Var.c(), y05.q);
        String str = (String) k3bVar2.q;
        y05 y05Var = (y05) k3bVar2.t;
        Context context = this.a;
        context.getClass();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.d(str, y05Var, mpaVar);
    }
}
