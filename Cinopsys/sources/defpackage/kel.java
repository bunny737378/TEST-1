package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class kel extends BroadcastReceiver {
    public static volatile mxi a;
    public static volatile jel b;

    public static void a(Context context, mxi mxiVar, jel jelVar) {
        if (b == null) {
            synchronized (kel.class) {
                if (b == null) {
                    if (mxiVar != null && !Objects.equals(context.getPackageName(), "com.google.android.gms")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                            context.registerReceiver(new kel(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"), 2);
                        } else {
                            context.registerReceiver(new kel(), new IntentFilter("com.google.android.gms.phenotype.UPDATE"));
                        }
                        a = mxiVar;
                    }
                    b = jelVar;
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String stringExtra = intent.getStringExtra("com.google.android.gms.phenotype.PACKAGE_NAME");
        if (stringExtra != null) {
            if (stringExtra.contains("../") || stringExtra.contains("/..")) {
                StringBuilder sb = new StringBuilder(stringExtra.length() + 68);
                sb.append("Got an invalid config package for P/H that includes '..': ");
                sb.append(stringExtra);
                sb.append(". Exiting.");
                Log.w("PhUpdateBroadcastRecv", sb.toString());
                return;
            }
            mxi mxiVar = a;
            if (mxiVar == null) {
                Log.w("PhUpdateBroadcastRecv", "No callback registered for P/H UPDATE broadcast. Exiting.");
                return;
            }
            mdl mdlVar = (mdl) ((n14) mxiVar.t).a.get(stringExtra);
            if (mdlVar != null) {
                mdlVar.a.b();
            }
        }
    }
}
