package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hsi implements Runnable {
    public final /* synthetic */ tq0 q;
    public final /* synthetic */ pr0 t;
    public final /* synthetic */ int u;
    public final /* synthetic */ Runnable v;

    public /* synthetic */ hsi(tq0 tq0Var, pr0 pr0Var, int i, Runnable runnable) {
        this.q = tq0Var;
        this.t = pr0Var;
        this.u = i;
        this.v = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final pr0 pr0Var = this.t;
        final int i = this.u;
        Runnable runnable = this.v;
        final tq0 tq0Var = this.q;
        ijd ijdVar = (ijd) tq0Var.f;
        try {
            try {
                ijd ijdVar2 = (ijd) tq0Var.c;
                Objects.requireNonNull(ijdVar2);
                ijdVar.p(new cc(ijdVar2, (byte) 15));
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) tq0Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                    ijdVar.p(new bvg() { // from class: isi
                        @Override // defpackage.bvg
                        public final Object f() {
                            ((ai2) tq0Var.d).e0(pr0Var, i + 1, false);
                            return null;
                        }
                    });
                } else {
                    tq0Var.e(pr0Var, i);
                }
            } catch (avg unused) {
                ((ai2) tq0Var.d).e0(pr0Var, i + 1, false);
            }
        } finally {
            runnable.run();
        }
    }
}
