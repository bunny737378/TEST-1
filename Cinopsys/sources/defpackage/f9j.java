package defpackage;

import android.content.Context;
import android.webkit.WebView;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class f9j extends WebView {
    public final ygk q;
    public final vgk t;
    public final wgk u;
    public or4 v;
    public boolean w;
    public final tgk x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9j(Context context, ygk ygkVar) {
        super(context, null, 0);
        context.getClass();
        this.q = ygkVar;
        vgk vgkVar = new vgk();
        this.t = vgkVar;
        this.u = new wgk(this, vgkVar);
        this.x = new tgk(this);
    }

    @Override // android.webkit.WebView
    public final void destroy() {
        wgk wgkVar = this.u;
        synchronized (wgkVar.c) {
            wgkVar.d.clear();
        }
        wgkVar.b.removeCallbacksAndMessages(null);
        super.destroy();
    }

    public qgk getInstance() {
        return this.u;
    }

    public Collection<b4> getListeners() {
        List listY1;
        wgk wgkVar = this.u;
        synchronized (wgkVar.c) {
            listY1 = ql2.y1(wgkVar.d);
        }
        return listY1;
    }

    public final qgk getYoutubePlayer$core_release() {
        return this.u;
    }

    @Override // android.webkit.WebView, android.view.View
    public final void onWindowVisibilityChanged(int i) {
        if (this.w && (i == 8 || i == 4)) {
            return;
        }
        super.onWindowVisibilityChanged(i);
    }

    public final void setBackgroundPlaybackEnabled$core_release(boolean z) {
        this.w = z;
    }
}
