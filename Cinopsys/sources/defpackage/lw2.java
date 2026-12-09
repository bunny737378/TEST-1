package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class lw2 implements ViewTreeObserver.OnDrawListener, Runnable, Executor {
    public final long q = SystemClock.uptimeMillis() + 10000;
    public Runnable t;
    public boolean u;
    public final /* synthetic */ pw2 v;

    public lw2(pw2 pw2Var) {
        this.v = pw2Var;
    }

    public final void a(View view) {
        if (this.u) {
            return;
        }
        this.u = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        this.t = runnable;
        View decorView = this.v.getWindow().getDecorView();
        decorView.getClass();
        if (!this.u) {
            decorView.postOnAnimation(new n0(this, (byte) 5));
        } else if (e77.i(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z;
        pw2 pw2Var = this.v;
        Runnable runnable = this.t;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.q) {
                this.u = false;
                pw2Var.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.t = null;
        bt5 bt5Var = (bt5) pw2Var.y.getValue();
        synchronized (bt5Var.c) {
            z = bt5Var.f;
        }
        if (z) {
            this.u = false;
            pw2Var.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.v.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
