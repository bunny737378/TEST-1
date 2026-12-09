package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.cinopsys.movieshows.CinopsysApp;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cb2 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;

    public /* synthetic */ cb2(Context context, byte b) {
        this.q = b;
        this.t = context;
    }

    @Override // defpackage.et5
    public final Object b() {
        int largeMemoryClass;
        byte b = this.q;
        Context context = this.t;
        switch (b) {
            case 0:
                int i = CinopsysApp.J;
                xv2 xv2Var = new xv2();
                try {
                    Object systemService = context.getSystemService((Class<Object>) ActivityManager.class);
                    systemService.getClass();
                    ActivityManager activityManager = (ActivityManager) systemService;
                    largeMemoryClass = (context.getApplicationInfo().flags & 1048576) != 0 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
                    break;
                } catch (Exception unused) {
                    largeMemoryClass = 256;
                }
                return new fzc(new mzc((long) (0.3d * (((long) largeMemoryClass) << 20)), xv2Var), xv2Var);
            case 1:
                SharedPreferences sharedPreferences = context.getSharedPreferences("com_revenuecat_purchases_" + context.getPackageName() + "_preferences_diagnostics", 0);
                sharedPreferences.getClass();
                return sharedPreferences;
            case 2:
                try {
                    context.deleteSharedPreferences(context.getPackageName() + "_preferences_etags");
                    break;
                } catch (Exception e) {
                    Log.e("[Purchases] - ERROR", "Failed to delete the legacy ETag preferences file.", e);
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences(context.getPackageName() + "_preferences_etags_v2", 0);
                sharedPreferences2.getClass();
                return sharedPreferences2;
            case 3:
                File fileK = e9e.k(context, "firebaseSessions/sessionConfigsDataStore.data");
                xe5.b(fileK);
                return fileK;
            case 4:
                File fileK2 = e9e.k(context, "firebaseSessions/sessionDataStore.data");
                xe5.b(fileK2);
                return fileK2;
            case 5:
                return PreferenceManager.getDefaultSharedPreferences(context);
            default:
                ef8 ef8Var = t8k.a;
                context.getClass();
                t8k.h(context, t8k.d);
                return woi.a;
        }
    }
}
