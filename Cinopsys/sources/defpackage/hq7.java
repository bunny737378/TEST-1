package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class hq7 extends b4 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jq7 b;

    public /* synthetic */ hq7(jq7 jq7Var, byte b) {
        this.a = b;
        this.b = jq7Var;
    }

    @Override // defpackage.b4
    public final void c(qgk qgkVar) {
        switch (this.a) {
            case 1:
                qgkVar.getClass();
                jq7 jq7Var = this.b;
                jq7Var.setYouTubePlayerReady$core_release(true);
                Iterator it = jq7Var.x.iterator();
                if (it.hasNext()) {
                    it.next().getClass();
                    w46.o();
                    return;
                }
                jq7Var.x.clear();
                wgk wgkVar = (wgk) qgkVar;
                synchronized (wgkVar.c) {
                    wgkVar.d.remove(this);
                }
                return;
            default:
                super.c(qgkVar);
                return;
        }
    }

    @Override // defpackage.b4
    public final void d(qgk qgkVar, xkb xkbVar) {
        switch (this.a) {
            case 0:
                qgkVar.getClass();
                if (xkbVar == xkb.v) {
                    jq7 jq7Var = this.b;
                    if (!jq7Var.y && !jq7Var.q.w) {
                        wgk wgkVar = (wgk) qgkVar;
                        wgkVar.b(wgkVar.a, "pauseVideo", new Object[0]);
                        break;
                    }
                }
                break;
            default:
                super.d(qgkVar, xkbVar);
                break;
        }
    }
}
