package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.LocaleList;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h70 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Context t;

    public /* synthetic */ h70(Context context, byte b) {
        this.q = b;
        this.t = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        Context context = this.t;
        switch (b) {
            case 0:
                if (Build.VERSION.SDK_INT >= 33) {
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (k70.c().c()) {
                            String strM = ihk.m(context);
                            Object systemService = context.getSystemService("locale");
                            if (systemService != null) {
                                i70.k(systemService, LocaleList.forLanguageTags(strM));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                k70.x = true;
                break;
            default:
                k70.q(context);
                break;
        }
    }
}
