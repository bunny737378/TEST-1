package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class u2l extends bbl {
    public final /* synthetic */ byte v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u2l(sbl sblVar, byte b) {
        super(sblVar);
        this.v = b;
    }

    @Override // defpackage.bbl
    public final void d0() {
        byte b = this.v;
    }

    public final boolean e0() {
        b0();
        ConnectivityManager connectivityManager = (ConnectivityManager) ((f4l) this.q).q.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public final void h0(String str, dbl dblVar, g7l g7lVar, o2l o2lVar) {
        String str2;
        String str3 = dblVar.a;
        f4l f4lVar = (f4l) this.q;
        P();
        b0();
        try {
            URL url = new URI(str3).toURL();
            this.t.l0();
            byte[] bArrA = g7lVar.a();
            n0l n0lVar = f4lVar.y;
            f4l.m(n0lVar);
            Map map = dblVar.b;
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            str2 = str;
            try {
                n0lVar.m0(new s2l(this, str2, url, bArrA, map, o2lVar));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.x.c(k2l.d0(str2), str3, "Failed to parse URL. Not uploading MeasurementBatch. appId");
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            str2 = str;
        }
    }

    private final void f0() {
    }

    private final void g0() {
    }
}
