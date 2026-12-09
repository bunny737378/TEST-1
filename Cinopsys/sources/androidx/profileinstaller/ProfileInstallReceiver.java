package androidx.profileinstaller;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Process;
import android.util.Log;
import defpackage.ehd;
import defpackage.h8e;
import defpackage.ual;
import defpackage.y54;
import defpackage.yd0;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class ProfileInstallReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Bundle extras;
        if (intent != null) {
            String action = intent.getAction();
            if ("androidx.profileinstaller.action.INSTALL_PROFILE".equals(action)) {
                ual.h0(context, new yd0((byte) 1), new ehd(this), true);
                return;
            }
            if ("androidx.profileinstaller.action.SKIP_FILE".equals(action)) {
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    String string = extras2.getString("EXTRA_SKIP_FILE_OPERATION");
                    if (!"WRITE_SKIP_FILE".equals(string)) {
                        if ("DELETE_SKIP_FILE".equals(string)) {
                            ehd ehdVar = new ehd(this);
                            new File(context.getFilesDir(), "profileinstaller_profileWrittenFor_lastUpdateTime.dat").delete();
                            new y54(ehdVar, 11, null, (byte) 1).run();
                            return;
                        }
                        return;
                    }
                    ehd ehdVar2 = new ehd(this);
                    try {
                        ual.S(context.getPackageManager().getPackageInfo(context.getApplicationContext().getPackageName(), 0), context.getFilesDir());
                        new y54(ehdVar2, 10, null, (byte) 1).run();
                        return;
                    } catch (PackageManager.NameNotFoundException e) {
                        new y54(ehdVar2, 7, e, (byte) 1).run();
                        return;
                    }
                }
                return;
            }
            if ("androidx.profileinstaller.action.SAVE_PROFILE".equals(action)) {
                Process.sendSignal(Process.myPid(), 10);
                Log.d("ProfileInstaller", "");
                setResultCode(12);
            } else {
                if (!"androidx.profileinstaller.action.BENCHMARK_OPERATION".equals(action) || (extras = intent.getExtras()) == null) {
                    return;
                }
                String string2 = extras.getString("EXTRA_BENCHMARK_OPERATION");
                ehd ehdVar3 = new ehd(this);
                if ("DROP_SHADER_CACHE".equals(string2)) {
                    h8e.y(context, ehdVar3);
                } else if (!"SAVE_PROFILE".equals(string2)) {
                    ehdVar3.a(16, null);
                } else {
                    Process.sendSignal(extras.getInt("EXTRA_PID", Process.myPid()), 10);
                    ehdVar3.a(12, null);
                }
            }
        }
    }
}
