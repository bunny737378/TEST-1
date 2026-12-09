package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class c1l implements Runnable {
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ long t;
    public final /* synthetic */ bzk u;

    public c1l(i1l i1lVar, long j) {
        this.t = j;
        Objects.requireNonNull(i1lVar);
        this.u = i1lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        bzk bzkVar = this.u;
        switch (b) {
            case 0:
                i1l i1lVar = (i1l) bzkVar;
                qwk qwkVar = ((f4l) i1lVar.q).F;
                f4l.j(qwkVar);
                qwkVar.c0(this.t);
                i1lVar.w = null;
                break;
            default:
                o1l o1lVar = (o1l) bzkVar;
                o1lVar.P();
                o1lVar.d0();
                f4l f4lVar = (f4l) o1lVar.q;
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                h2l h2lVar = k2lVar.F;
                long j = this.t;
                h2lVar.b("Activity paused, time", Long.valueOf(j));
                r0l r0lVar = o1lVar.y;
                f4l f4lVar2 = (f4l) r0lVar.q;
                f4lVar2.C.getClass();
                r0lVar.t = new p0l(r0lVar, System.currentTimeMillis(), j);
                o1l o1lVar2 = f4lVar2.z;
                f4l.l(o1lVar2);
                o1lVar2.P();
                o1lVar2.d0();
                o1lVar2.u.postDelayed(r0lVar.t, 2000L);
                if (f4lVar.v.n0()) {
                    o1lVar.x.v.d();
                }
                break;
        }
    }

    public c1l(o1l o1lVar, long j) {
        this.t = j;
        Objects.requireNonNull(o1lVar);
        this.u = o1lVar;
    }
}
