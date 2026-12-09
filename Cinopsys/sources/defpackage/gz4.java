package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class gz4 extends hz4 {
    public final Runnable u;

    public gz4(long j, Runnable runnable) {
        super(j);
        this.u = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.u.run();
    }

    @Override // defpackage.hz4
    public final String toString() {
        return super.toString() + this.u;
    }
}
