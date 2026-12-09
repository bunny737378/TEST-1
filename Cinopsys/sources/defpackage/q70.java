package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.android.play.core.install.zza;
import com.revenuecat.purchases.amazon.purchasing.ProxyAmazonBillingActivity;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class q70 extends BroadcastReceiver {
    public static final /* synthetic */ int c = 0;
    public final /* synthetic */ byte a;
    public final Object b;

    public q70(ProxyAmazonBillingActivity proxyAmazonBillingActivity) {
        this.a = (byte) 1;
        this.b = new WeakReference(proxyAmazonBillingActivity);
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        switch (this.a) {
            case 0:
                ((p4) this.b).p();
                return;
            case 1:
                context.getClass();
                intent.getClass();
                Activity activity = (Activity) ((WeakReference) this.b).get();
                if (activity != null) {
                    activity.finish();
                    return;
                }
                return;
            case 2:
                euk eukVar = (euk) ((j8l) this.b);
                boolean zEquals = context.getPackageName().equals(intent.getStringExtra("package.name"));
                mu5 mu5Var = eukVar.a;
                if (!zEquals) {
                    mu5Var.d("ListenerRegistryBroadcastReceiver received broadcast for third party app: %s", intent.getStringExtra("package.name"));
                    return;
                }
                mu5Var.d("List of extras in received intent:", new Object[0]);
                for (String str : intent.getExtras().keySet()) {
                    eukVar.a.d("Key: %s; value: %s", str, intent.getExtras().get(str));
                }
                mu5 mu5Var2 = eukVar.a;
                mu5Var2.d("List of extras in received intent needed by fromUpdateIntent:", new Object[0]);
                mu5Var2.d("Key: %s; value: %s", "install.status", Integer.valueOf(intent.getIntExtra("install.status", 0)));
                mu5Var2.d("Key: %s; value: %s", "error.code", Integer.valueOf(intent.getIntExtra("error.code", 0)));
                zza zzaVar = new zza(intent.getIntExtra("install.status", 0), intent.getLongExtra("bytes.downloaded", 0L), intent.getLongExtra("total.bytes.to.download", 0L), intent.getIntExtra("error.code", 0), intent.getStringExtra("package.name"));
                eukVar.a.d("ListenerRegistryBroadcastReceiver.onReceive: %s", zzaVar);
                synchronized (eukVar) {
                    Iterator it = new HashSet(eukVar.d).iterator();
                    while (it.hasNext()) {
                        ((jy6) it.next()).a(zzaVar);
                    }
                }
                return;
            default:
                f4l f4lVar = (f4l) this.b;
                if (intent == null) {
                    k2l k2lVar = f4lVar.x;
                    f4l.m(k2lVar);
                    k2lVar.A.a("App receiver called with null intent");
                    return;
                }
                String action = intent.getAction();
                if (action == null) {
                    k2l k2lVar2 = f4lVar.x;
                    f4l.m(k2lVar2);
                    k2lVar2.A.a("App receiver called with null action");
                    return;
                } else if (action.hashCode() != 1279883384 || !action.equals("com.google.android.gms.measurement.BATCHES_AVAILABLE")) {
                    k2l k2lVar3 = f4lVar.x;
                    f4l.m(k2lVar3);
                    k2lVar3.A.a("App receiver called with unknown action");
                    return;
                } else {
                    k2l k2lVar4 = f4lVar.x;
                    f4l.m(k2lVar4);
                    k2lVar4.F.a("[sgtm] App Receiver notified batches are available");
                    n0l n0lVar = f4lVar.y;
                    f4l.m(n0lVar);
                    n0lVar.j0(new m70((Object) this, (byte) 29));
                    return;
                }
        }
    }

    public q70(f4l f4lVar) {
        this.a = (byte) 3;
        this.b = f4lVar;
    }

    public /* synthetic */ q70(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }
}
