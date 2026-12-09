package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tvk implements Runnable {
    public final jxk q;
    public final gxk t;

    public tvk(jxk jxkVar, gxk gxkVar) {
        this.q = jxkVar;
        this.t = gxkVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.q.q == this) {
            gxk gxkVar = this.t;
            if (awk.y.V(this.q, this, jxk.h(gxkVar))) {
                jxk.j(this.q);
            }
        }
    }
}
