package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y0l implements Runnable {
    public final /* synthetic */ v0l q;
    public final /* synthetic */ v0l t;
    public final /* synthetic */ long u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ i1l w;

    public y0l(i1l i1lVar, v0l v0lVar, v0l v0lVar2, long j, boolean z) {
        this.q = v0lVar;
        this.t = v0lVar2;
        this.u = j;
        this.v = z;
        this.w = i1lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.w.h0(this.q, this.t, this.u, this.v, null);
    }
}
