package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class myg extends gyg {
    public final Runnable u;

    public myg(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.u = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.u.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.u;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(bv3.x(runnable));
        sb.append(", ");
        sb.append(this.q);
        sb.append(", ");
        return tb2.p(sb, this.t ? "Blocking" : "Non-blocking", ']');
    }
}
