package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rs9 extends g1 implements Runnable {
    public final Runnable z;

    public rs9(Runnable runnable) {
        runnable.getClass();
        this.z = runnable;
    }

    @Override // defpackage.i1
    public final String m() {
        return "task=[" + this.z + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.z.run();
        } catch (Throwable th) {
            o(th);
            throw th;
        }
    }
}
