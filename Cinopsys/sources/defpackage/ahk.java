package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.net.ConnectivityManager;
import android.view.View;
import android.widget.FrameLayout;
import java.io.IOException;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class ahk extends tsf implements ls7 {
    public final ArrayList q;
    public final jq7 t;
    public boolean u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahk(Context context) throws JSONException, IOException {
        super(context, null, 0);
        context.getClass();
        byte b = 0;
        this.q = new ArrayList();
        jq7 jq7Var = new jq7(context, new ygk(this));
        this.t = jq7Var;
        addView(jq7Var, new FrameLayout.LayoutParams(-1, -1));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, opc.a, 0, 0);
        typedArrayObtainStyledAttributes.getClass();
        this.u = typedArrayObtainStyledAttributes.getBoolean(1, true);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        String string = typedArrayObtainStyledAttributes.getString(3);
        typedArrayObtainStyledAttributes.recycle();
        if (z && string == null) {
            ds.r("YouTubePlayerView: videoId is not set but autoPlay is set to true. This combination is not allowed.");
            throw null;
        }
        zgk zgkVar = new zgk(string, this, z);
        if (this.u) {
            vjk vjkVar = new vjk(context, (byte) 20);
            vjkVar.j(1, "controls");
            jq7Var.a(zgkVar, z2, new hr6((JSONObject) vjkVar.q, b), string);
        }
    }

    @Override // defpackage.ls7
    public final void c(ns7 ns7Var, cs7 cs7Var) {
        int i = xgk.a[cs7Var.ordinal()];
        jq7 jq7Var = this.t;
        switch (i) {
            case 1:
                jq7Var.u.a = true;
                jq7Var.y = true;
                break;
            case 2:
                wgk wgkVar = (wgk) jq7Var.q.getYoutubePlayer$core_release();
                wgkVar.b(wgkVar.a, "pauseVideo", new Object[0]);
                jq7Var.u.a = false;
                jq7Var.y = false;
                break;
            case 3:
                w1 w1Var = jq7Var.t;
                caa caaVar = (caa) w1Var.v;
                if (caaVar != null) {
                    ((ConnectivityManager) w1Var.u).unregisterNetworkCallback(caaVar);
                }
                w1Var.v = null;
                ((ArrayList) w1Var.t).clear();
                f9j f9jVar = jq7Var.q;
                jq7Var.removeView(f9jVar);
                f9jVar.removeAllViews();
                f9jVar.destroy();
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                break;
            default:
                qp3.c();
                break;
        }
    }

    public final boolean getEnableAutomaticInitialization() {
        return this.u;
    }

    public final void setCustomPlayerUi(View view) {
        view.getClass();
        this.t.setCustomPlayerUi(view);
    }

    public final void setEnableAutomaticInitialization(boolean z) {
        this.u = z;
    }
}
