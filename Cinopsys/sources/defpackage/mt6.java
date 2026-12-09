package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.PowerManager;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class mt6 extends BroadcastReceiver {
    public static final List b;
    public static final IntentFilter c;
    public final ik5 a;

    static {
        List listO = bn1.O("android.os.action.DEVICE_IDLE_MODE_CHANGED", "android.os.action.LIGHT_DEVICE_IDLE_MODE_CHANGED", "android.os.action.LOW_POWER_STANDBY_ENABLED_CHANGED");
        b = listO;
        IntentFilter intentFilter = new IntentFilter();
        Iterator it = listO.iterator();
        while (it.hasNext()) {
            intentFilter.addAction((String) it.next());
        }
        c = intentFilter;
    }

    public mt6(ik5 ik5Var) {
        this.a = ik5Var;
    }

    public final void a(Context context) throws FileNotFoundException {
        Object systemService = context.getSystemService("power");
        systemService.getClass();
        PowerManager powerManager = (PowerManager) systemService;
        boolean zIsDeviceIdleMode = powerManager.isDeviceIdleMode();
        if (Build.VERSION.SDK_INT >= 33) {
            zIsDeviceIdleMode = zIsDeviceIdleMode || x4.e(powerManager);
        }
        if (zIsDeviceIdleMode) {
            this.a.b();
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) throws FileNotFoundException {
        if (ql2.E0(b, intent.getAction())) {
            a(context);
        }
    }
}
