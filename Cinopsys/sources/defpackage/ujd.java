package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ujd implements Runnable {
    public final /* synthetic */ byte q;
    public final Runnable t;

    public /* synthetic */ ujd(Runnable runnable, byte b) {
        this.q = b;
        this.t = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        Runnable runnable = this.t;
        switch (b) {
            case 0:
                try {
                    runnable.run();
                } catch (Exception e) {
                    bki.u("Executor", "Background execution failure.", e);
                    return;
                }
                break;
            default:
                runnable.run();
                break;
        }
    }

    public final String toString() {
        switch (this.q) {
            case 1:
                return this.t.toString();
            default:
                return super.toString();
        }
    }
}
