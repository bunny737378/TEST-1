package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class i37 {
    public byte a = 0;
    public final Context b;
    public kr6 c;
    public h37 d;

    public i37(Context context) {
        this.b = context.getApplicationContext();
    }

    public final vmb a() throws RemoteException {
        if (this.a != 2 || this.c == null || this.d == null) {
            ds.r("Service not connected. Please start a connection before using the service.");
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("package_name", this.b.getPackageName());
        try {
            return new vmb(((ir6) this.c).a(bundle), (byte) 3);
        } catch (RemoteException e) {
            as4.T("RemoteException getting install referrer information");
            this.a = (byte) 0;
            throw e;
        }
    }

    public final void b(oj8 oj8Var) {
        ServiceInfo serviceInfo;
        byte b = this.a;
        if (b == 2 && this.c != null && this.d != null) {
            as4.S("Service connection is valid. No need to re-initialize.");
            oj8Var.D0(0);
            return;
        }
        if (b == 1) {
            as4.T("Client is already in the process of connecting to the service.");
            oj8Var.D0(3);
            return;
        }
        if (b == 3) {
            as4.T("Client was already closed and can't be reused. Please create another instance.");
            oj8Var.D0(3);
            return;
        }
        as4.S("Starting install referrer service setup.");
        Intent intent = new Intent("com.google.android.finsky.BIND_GET_INSTALL_REFERRER_SERVICE");
        intent.setComponent(new ComponentName("com.android.vending", "com.google.android.finsky.externalreferrer.GetInstallReferrerService"));
        Context context = this.b;
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty() || (serviceInfo = listQueryIntentServices.get(0).serviceInfo) == null) {
            this.a = (byte) 0;
            as4.S("Install Referrer service unavailable on device.");
            oj8Var.D0(2);
            return;
        }
        String str = serviceInfo.packageName;
        String str2 = serviceInfo.name;
        if ("com.android.vending".equals(str) && str2 != null) {
            try {
                if (context.getPackageManager().getPackageInfo("com.android.vending", 128).versionCode >= 80837300) {
                    Intent intent2 = new Intent(intent);
                    h37 h37Var = new h37(this, oj8Var);
                    this.d = h37Var;
                    try {
                        if (context.bindService(intent2, h37Var, 1)) {
                            as4.S("Service was bonded successfully.");
                            return;
                        }
                        as4.T("Connection to service is blocked.");
                        this.a = (byte) 0;
                        oj8Var.D0(1);
                        return;
                    } catch (SecurityException unused) {
                        as4.T("No permission to connect to service.");
                        this.a = (byte) 0;
                        oj8Var.D0(4);
                        return;
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
            }
        }
        as4.T("Play Store missing or incompatible. Version 8.3.73 or later required.");
        this.a = (byte) 0;
        oj8Var.D0(2);
    }
}
