package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final class jq7 extends tsf {
    public final f9j q;
    public final w1 t;
    public final tkb u;
    public boolean v;
    public et5 w;
    public final LinkedHashSet x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq7(Context context, ygk ygkVar) {
        super(context, null, 0);
        context.getClass();
        f9j f9jVar = new f9j(context, ygkVar);
        this.q = f9jVar;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        w1 w1Var = new w1(applicationContext);
        this.t = w1Var;
        tkb tkbVar = new tkb();
        this.u = tkbVar;
        this.w = new rm5((byte) 25);
        this.x = new LinkedHashSet();
        this.y = true;
        addView(f9jVar, new FrameLayout.LayoutParams(-1, -1));
        wgk wgkVar = f9jVar.u;
        wgkVar.a(tkbVar);
        wgkVar.a(new hq7(this, (byte) 0));
        wgkVar.a(new hq7(this, (byte) 1));
        ((ArrayList) w1Var.t).add(new iq7(this));
    }

    public final void a(b4 b4Var, boolean z, hr6 hr6Var, String str) throws JSONException, IOException {
        if (this.v) {
            ds.r("This YouTubePlayerView has already been initialized.");
            return;
        }
        if (z) {
            w1 w1Var = this.t;
            caa caaVar = (caa) w1Var.v;
            ConnectivityManager connectivityManager = (ConnectivityManager) w1Var.u;
            if (caaVar != null) {
                connectivityManager.unregisterNetworkCallback(caaVar);
            }
            w1Var.v = null;
            caa caaVar2 = new caa(w1Var);
            connectivityManager.registerDefaultNetworkCallback(caaVar2);
            w1Var.v = caaVar2;
        }
        t01 t01Var = new t01((Object) this, (Object) hr6Var, (Object) str, (Object) b4Var, (byte) 5);
        this.w = t01Var;
        if (z) {
            return;
        }
        t01Var.b();
    }

    public final boolean getCanPlay$core_release() {
        return this.y;
    }

    public final f9j getWebViewYouTubePlayer$core_release() {
        return this.q;
    }

    public final void setCustomPlayerUi(View view) {
        view.getClass();
        removeViews(1, getChildCount() - 1);
        addView(view);
    }

    public final void setYouTubePlayerReady$core_release(boolean z) {
        this.v = z;
    }
}
