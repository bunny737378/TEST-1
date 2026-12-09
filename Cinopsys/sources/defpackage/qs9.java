package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qs9 extends f1 implements Runnable {
    public final Runnable y;

    public qs9(Runnable runnable) {
        runnable.getClass();
        this.y = runnable;
    }

    @Override // defpackage.h1
    public final String k() {
        return "task=[" + this.y + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.y.run();
        } catch (Throwable th) {
            if (s1.x.r(this, null, new a1(th))) {
                h1.i(this);
            }
            throw th;
        }
    }
}
