package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes.dex */
public final class d9l extends x5l {
    public static final byte[] u = new byte[0];

    @Override // defpackage.x5l
    public final boolean a0() {
        return false;
    }

    public final boolean d0() {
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
}
