package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public abstract class j8l {
    public final mu5 a;
    public final IntentFilter b;
    public final Context c;
    public final HashSet d = new HashSet();
    public q70 e = null;

    public j8l(mu5 mu5Var, IntentFilter intentFilter, Context context) {
        this.a = mu5Var;
        this.b = intentFilter;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext != null ? applicationContext : context;
    }

    public final void a() {
        q70 q70Var;
        HashSet hashSet = this.d;
        boolean zIsEmpty = hashSet.isEmpty();
        Context context = this.c;
        if (!zIsEmpty && this.e == null) {
            q70 q70Var2 = new q70(this, (byte) 2);
            this.e = q70Var2;
            int i = Build.VERSION.SDK_INT;
            IntentFilter intentFilter = this.b;
            if (i >= 33) {
                context.registerReceiver(q70Var2, intentFilter, 2);
            } else {
                context.registerReceiver(q70Var2, intentFilter);
            }
        }
        if (!hashSet.isEmpty() || (q70Var = this.e) == null) {
            return;
        }
        context.unregisterReceiver(q70Var);
        this.e = null;
    }
}
