package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o9a extends fu5 implements gt5 {
    public static final o9a z = new o9a(1, i53.class, "ConnectivityChecker", "ConnectivityChecker(Landroid/content/Context;)Lcoil3/network/ConnectivityChecker;", 1);

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        Context applicationContext = ((Context) obj).getApplicationContext();
        ConnectivityManager connectivityManager = (ConnectivityManager) applicationContext.getSystemService(ConnectivityManager.class);
        if (connectivityManager != null && es.b(applicationContext, "android.permission.ACCESS_NETWORK_STATE") == 0) {
            try {
                return new h53(connectivityManager);
            } catch (Exception unused) {
            }
        }
        return g53.a;
    }
}
