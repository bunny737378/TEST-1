package defpackage;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.android.billingclient.api.ProxyBillingActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class xg1 {
    public final hi2 A;
    public wuk B;
    public ExecutorService C;
    public final Long D;
    public final ul8 E;
    public final String c;
    public final String d;
    public volatile ngl f;
    public final Context g;
    public final y9e h;
    public volatile jsk i;
    public volatile duk j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public boolean t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;
    public final Object a = new Object();
    public volatile byte b = 0;
    public final Handler e = new Handler(Looper.getMainLooper());
    public int l = 0;

    public xg1(hi2 hi2Var, Context context, ki1 ki1Var, lo loVar) {
        int i = wuk.u;
        this.B = kvk.B;
        long jNextLong = new Random().nextLong();
        this.D = Long.valueOf(jNextLong);
        this.E = ntk.a;
        this.c = "9.1.0";
        String strO = o();
        this.d = strO;
        this.g = context.getApplicationContext();
        h7l h7lVarA = l7l.A();
        h7lVarA.i();
        if (strO != null) {
            h7lVarA.b();
            l7l.z((l7l) h7lVarA.t, strO);
        }
        h7lVarA.h(this.g.getPackageName());
        h7lVarA.b();
        l7l.E((l7l) h7lVarA.t, jNextLong);
        h7lVarA.b();
        l7l.x((l7l) h7lVarA.t);
        h7lVarA.d(Build.VERSION.SDK_INT);
        h7lVarA.g();
        s(h7lVarA, context);
        try {
            h7lVarA.e(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            nuk.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new y9e(this.g, (l7l) h7lVarA.a());
        if (ki1Var == null) {
            nuk.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        }
        this.f = new ngl(this.g, ki1Var, this.h);
        this.A = hi2Var;
        this.g.getPackageName();
    }

    public static Future j(Callable callable, long j, Runnable runnable, Handler handler, ExecutorService executorService) {
        try {
            Future futureSubmit = executorService.submit(callable);
            handler.postDelayed(new zwk((Object) futureSubmit, (Object) runnable, (byte) 15), (long) (j * 0.95d));
            return futureSubmit;
        } catch (Exception e) {
            nuk.i("BillingClient", "Async task throws exception!", e);
            return null;
        }
    }

    public static String o() {
        try {
            return (String) Class.forName("com.android.billingclient.ktx.BuildConfig").getField("VERSION_NAME").get(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void q(xg1 xg1Var, int i) {
        xg1Var.l = i;
        xg1Var.z = i >= 28;
        xg1Var.y = i >= 26;
        xg1Var.x = i >= 24;
        xg1Var.w = i >= 21;
        xg1Var.v = i >= 20;
        xg1Var.u = i >= 19;
        xg1Var.t = i >= 18;
        xg1Var.s = i >= 17;
        xg1Var.r = i >= 16;
        xg1Var.q = i >= 15;
        xg1Var.p = i >= 14;
        xg1Var.o = i >= 12;
        xg1Var.n = i >= 9;
        xg1Var.m = i >= 6;
    }

    public static void r(xg1 xg1Var, int i) {
        if (i != 0) {
            xg1Var.F(0);
            return;
        }
        synchronized (xg1Var.a) {
            if (xg1Var.b == 3) {
                return;
            }
            xg1Var.F(2);
            ngl nglVar = xg1Var.f != null ? xg1Var.f : null;
            if (nglVar != null) {
                boolean z = xg1Var.w;
                IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.PURCHASES_UPDATED");
                IntentFilter intentFilter2 = new IntentFilter("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
                intentFilter2.addAction("com.android.vending.billing.ALTERNATIVE_BILLING");
                nglVar.f = z;
                zfl zflVar = nglVar.e;
                Context context = nglVar.a;
                zflVar.a(context, intentFilter2);
                boolean z2 = nglVar.f;
                zfl zflVar2 = nglVar.d;
                if (z2) {
                    zflVar2.b(context, intentFilter);
                } else {
                    zflVar2.a(context, intentFilter);
                }
            }
        }
    }

    public static final void s(h7l h7lVar, Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                int i = (int) (memoryInfo.totalMem / 1048576);
                h7lVar.b();
                l7l.w((l7l) h7lVar.t, i);
                String str = Build.BRAND;
                h7lVar.b();
                l7l.s((l7l) h7lVar.t);
                String str2 = Build.MODEL;
                h7lVar.b();
                l7l.v((l7l) h7lVar.t);
                String str3 = Build.MANUFACTURER;
                h7lVar.b();
                l7l.u((l7l) h7lVar.t);
                String str4 = Build.FINGERPRINT;
                h7lVar.b();
                l7l.t((l7l) h7lVar.t);
            }
        } catch (RuntimeException e) {
            nuk.i("BillingClient", "Runtime error while populating device info.", e);
        }
    }

    public final void A(x23 x23Var, ih1 ih1Var, int i, Exception exc) {
        nuk.i("BillingClient", "getBillingConfig got an exception.", exc);
        w(i, 13, ih1Var, wwk.a(exc));
        x23Var.d(ih1Var, null);
    }

    public final void B(int i, int i2, Exception exc) {
        y5l y5lVar;
        nuk.i("BillingClient", "showInAppMessages error.", exc);
        String strA = wwk.a(exc);
        try {
            e6l e6lVarR = l6l.r();
            e6lVarR.e(i);
            if (i2 != 0) {
                e6lVarR.d(i2);
            }
            if (strA != null) {
                e6lVarR.b();
                l6l.s((l6l) e6lVarR.t, strA);
            }
            v5l v5lVarT = y5l.t();
            v5lVarT.d(e6lVarR);
            v5lVarT.f(30);
            y5lVar = (y5l) v5lVarT.a();
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to create logging payload", th);
            y5lVar = null;
        }
        this.h.D(y5lVar);
    }

    public final void C(y5l y5lVar) {
        try {
            this.h.F(y5lVar, this.l);
        } catch (Throwable th) {
            nuk.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void D(d6l d6lVar) {
        try {
            y9e y9eVar = this.h;
            int i = this.l;
            y9eVar.getClass();
            try {
                h7l h7lVar = (h7l) ((l7l) y9eVar.t).l();
                h7lVar.b();
                l7l.D((l7l) h7lVar.t, i);
                l7l l7lVar = (l7l) h7lVar.a();
                y9eVar.t = l7lVar;
                try {
                    y9eVar.Q(d6lVar, l7lVar);
                } catch (Throwable th) {
                    nuk.i("BillingLogger", "Unable to log.", th);
                }
            } catch (Throwable th2) {
                nuk.i("BillingLogger", "Unable to log.", th2);
            }
        } catch (Throwable th3) {
            nuk.i("BillingClient", "Unable to log.", th3);
        }
    }

    public final void E(int i, ih1 ih1Var) {
        try {
            int i2 = wwk.a;
            v5l v5lVar = (v5l) wwk.b(i, 6, ih1Var, null, w6l.t).l();
            z8l z8lVarQ = c9l.q();
            z8lVarQ.d(false);
            z8lVarQ.e();
            v5lVar.e(z8lVarQ);
            C((y5l) v5lVar.a());
        } catch (Throwable th) {
            nuk.i("BillingClient", "Unable to log.", th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void F(int i) {
        String str;
        String str2;
        synchronized (this.a) {
            if (this.b == 3) {
                return;
            }
            byte b = this.b;
            if (b == 0) {
                str = "DISCONNECTED";
            } else if (b != 1) {
                str = b != 2 ? "CLOSED" : "CONNECTED";
            } else {
                str = "CONNECTING";
            }
            if (i == 0) {
                str2 = "DISCONNECTED";
            } else if (i != 1) {
                str2 = i != 2 ? "CLOSED" : "CONNECTED";
            } else {
                str2 = "CONNECTING";
            }
            nuk.g("BillingClient", "Setting clientState from " + str + " to " + str2);
            this.b = i;
        }
    }

    public final void G(yg1 yg1Var) {
        int i;
        ih1 ih1VarM;
        ih1 ih1Var;
        synchronized (this.a) {
            if (K()) {
                ih1VarM = m();
            } else {
                if (this.b == 1) {
                    nuk.h("BillingClient", "Client is already in the process of connecting to billing service.");
                    ih1Var = dxk.d;
                    E(37, ih1Var);
                } else if (this.b == 3) {
                    nuk.h("BillingClient", "Client was already closed and can't be reused. Please create another instance.");
                    ih1Var = dxk.j;
                    E(38, ih1Var);
                } else {
                    F(1);
                    H();
                    nuk.g("BillingClient", "Starting in-app billing setup.");
                    this.j = new duk(this, yg1Var);
                    duk dukVar = this.j;
                    synchronized (dukVar.v.a) {
                        try {
                            rtk rtkVar = dukVar.t;
                            rtkVar.c = 0L;
                            rtkVar.b = false;
                            rtkVar.a();
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    Intent intent = new Intent("com.android.vending.billing.InAppBillingService.BIND");
                    intent.setPackage("com.android.vending");
                    List<ResolveInfo> listQueryIntentServices = this.g.getPackageManager().queryIntentServices(intent, 0);
                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                        i = 41;
                    } else {
                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                        i = 40;
                        if (serviceInfo != null) {
                            String str = serviceInfo.packageName;
                            String str2 = serviceInfo.name;
                            if (!Objects.equals(str, "com.android.vending") || str2 == null) {
                                nuk.h("BillingClient", "The device doesn't have valid Play Store.");
                            } else {
                                ComponentName componentName = new ComponentName(str, str2);
                                Intent intent2 = new Intent(intent);
                                intent2.setComponent(componentName);
                                intent2.putExtra("playBillingLibraryVersion", this.c);
                                synchronized (this.a) {
                                    if (this.b == 2) {
                                        ih1VarM = m();
                                    } else if (this.b != 1) {
                                        nuk.h("BillingClient", "Client state no longer CONNECTING, returning service disconnected.");
                                        ih1Var = dxk.j;
                                        E(105, ih1Var);
                                    } else {
                                        duk dukVar2 = this.j;
                                        if (this.g.bindService(intent2, dukVar2, 1)) {
                                            nuk.g("BillingClient", "Service was bonded successfully.");
                                            ih1VarM = null;
                                        } else {
                                            nuk.h("BillingClient", "Connection to Billing service is blocked.");
                                            i = 39;
                                        }
                                    }
                                }
                            }
                        } else {
                            nuk.h("BillingClient", "The device doesn't have valid Play Store.");
                        }
                    }
                    F(0);
                    nuk.g("BillingClient", "Billing service unavailable on device.");
                    ih1 ih1Var2 = dxk.b;
                    E(i, ih1Var2);
                    ih1VarM = ih1Var2;
                }
                ih1VarM = ih1Var;
            }
        }
        if (ih1VarM != null) {
            yg1Var.d(ih1VarM);
        }
    }

    public final void H() {
        synchronized (this.a) {
            if (this.j != null) {
                try {
                    this.g.unbindService(this.j);
                    this.i = null;
                    this.j = null;
                } catch (Throwable th) {
                    try {
                        nuk.i("BillingClient", "There was an exception while unbinding service!", th);
                        this.i = null;
                        this.j = null;
                    } catch (Throwable th2) {
                        this.i = null;
                        this.j = null;
                        throw th2;
                    }
                }
            }
        }
    }

    public final boolean I(long j) {
        try {
            if (Build.VERSION.SDK_INT < 29) {
                j = 0;
            }
            nuk.g("BillingClient", "Already connected or not opted into auto reconnection.");
            int i = ((ih1) sqh.R(dxk.i).get(j, TimeUnit.MILLISECONDS)).a;
            if (i == 0) {
                nuk.g("BillingClient", "Reconnection succeeded with result: " + i);
            } else {
                nuk.h("BillingClient", "Reconnection failed with result: " + i);
            }
        } catch (Exception e) {
            if (e instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            nuk.i("BillingClient", "Error during reconnection attempt: ", e);
        }
        return K();
    }

    public final boolean J(long j) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        ul8 ul8Var = this.E;
        if (ul8Var == null) {
            vbd.s("ticker");
            return false;
        }
        long jJ0 = ul8Var.j0();
        int iK = xuh.K();
        long jJ1 = j;
        for (int i = 1; i <= iK; i++) {
            try {
                long jMax = Math.max(0L, jJ1);
                if (jMax <= 0) {
                    nuk.h("BillingClient", "No time remaining for reconnection attempt.");
                    return K();
                }
                nuk.g("BillingClient", "Already connected or not opted into auto reconnection.");
                int i2 = ((ih1) sqh.R(dxk.i).get(jMax, timeUnit)).a;
                if (i2 == 0) {
                    nuk.g("BillingClient", "Reconnection succeeded with result: " + i2);
                    return K();
                }
                nuk.h("BillingClient", "Reconnection failed with result: " + i2);
                jJ1 = j - (((ul8Var.j0() - jJ0) + 0) / 1000000);
                long jPow = ((long) Math.pow(2.0d, i - 1)) * 1000;
                if (jJ1 < jPow) {
                    nuk.h("BillingClient", "Reconnection failed due to timeout limit reached.");
                    return K();
                }
                if (i < iK && jPow > 0) {
                    try {
                        Thread.sleep(jPow);
                        jJ1 = j - (((ul8Var.j0() - jJ0) + 0) / 1000000);
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        nuk.i("BillingClient", "Error sleeping during reconnection attempt: ", e);
                    }
                }
            } catch (Exception e2) {
                if (e2 instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                nuk.i("BillingClient", "Error during reconnection attempt: ", e2);
            }
        }
        nuk.h("BillingClient", "Max retries reached.");
        return K();
    }

    public final boolean K() {
        boolean z;
        synchronized (this.a) {
            z = false;
            if (this.b == 2 && this.i != null && this.j != null) {
                z = true;
            }
        }
        return z;
    }

    public final void L(ih1 ih1Var) {
        if (Thread.interrupted()) {
            return;
        }
        this.e.post(new zwk((Object) this, (Object) ih1Var, (byte) 12));
    }

    public void a(v1 v1Var, cc ccVar) {
        if (j(new lok(this, ccVar, v1Var, (byte) 1), 30000L, new zwk((Object) this, (Object) ccVar, (byte) 13), k(), i()) == null) {
            ih1 ih1VarN = n();
            u(25, 3, ih1VarN);
            ccVar.j(ih1VarN);
        }
    }

    public void b(cc ccVar, zdl zdlVar) {
        if (j(new lok(this, ccVar, zdlVar, (byte) 2), 30000L, new y9d(this, ccVar, zdlVar, false, (byte) 2), k(), i()) == null) {
            ih1 ih1VarN = n();
            u(25, 4, ih1VarN);
            ccVar.k(ih1VarN, zdlVar.c());
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d A[Catch: all -> 0x0057, TRY_LEAVE, TryCatch #1 {, blocks: (B:20:0x0049, B:22:0x004d), top: B:43:0x0049, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void c() {
        ExecutorService executorService;
        try {
            int i = wwk.a;
            D(wwk.c(12, w6l.t));
        } catch (Throwable th) {
            nuk.i("BillingClient", "Unable to log.", th);
        }
        synchronized (this.a) {
            try {
                if (this.f != null) {
                    ngl nglVar = this.f;
                    zfl zflVar = nglVar.d;
                    Context context = nglVar.a;
                    zflVar.c(context);
                    nglVar.e.c(context);
                    try {
                        nuk.g("BillingClient", "Unbinding from service.");
                        H();
                    } catch (Throwable th2) {
                        nuk.i("BillingClient", "There was an exception while unbinding from the service while ending connection!", th2);
                    }
                    try {
                        synchronized (this) {
                            executorService = this.C;
                            if (executorService != null) {
                                executorService.shutdownNow();
                                this.C = null;
                            }
                        }
                    } catch (Throwable th3) {
                        try {
                            nuk.i("BillingClient", "There was an exception while shutting down the executor service while ending connection!", th3);
                        } catch (Throwable th4) {
                            F(3);
                            throw th4;
                        }
                    }
                    F(3);
                } else {
                    nuk.g("BillingClient", "Unbinding from service.");
                    H();
                    synchronized (this) {
                        executorService = this.C;
                        if (executorService != null) {
                            executorService.shutdownNow();
                            this.C = null;
                        }
                        F(3);
                    }
                }
            } catch (Throwable th5) {
                nuk.i("BillingClient", "There was an exception while shutting down broadcast manager while ending connection!", th5);
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:184:0x046a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [xg1] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v34 */
    /* JADX WARN: Type inference failed for: r4v35 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r5v1, types: [long] */
    /* JADX WARN: Type inference failed for: r5v2, types: [long] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v3, types: [boolean] */
    public ih1 d(Activity activity, final fh1 fh1Var) {
        long j;
        boolean z;
        Future futureJ;
        ?? r4;
        int iA;
        String string;
        String str;
        boolean z2;
        int i;
        long jNextLong = new Random().nextLong();
        if (this.f == null || this.f.b == null) {
            ih1 ih1Var = dxk.t;
            v(12, ih1Var, jNextLong);
            return ih1Var;
        }
        fh1Var.getClass();
        if (!I(xuh.R())) {
            ih1 ih1Var2 = dxk.j;
            v(2, ih1Var2, jNextLong);
            L(ih1Var2);
            return ih1Var2;
        }
        synchronized (this.a) {
            if (this.j != null) {
                this.j.getClass();
            }
        }
        ArrayList arrayListG = fh1Var.g();
        quk qukVarH = fh1Var.h();
        lra.z(sqh.P(arrayListG));
        eh1 eh1Var = (eh1) sqh.P(qukVarH);
        String strB = eh1Var.b().b();
        String strC = eh1Var.b().c();
        String str2 = strB;
        ?? r6 = 0;
        if (strC.equals("subs") && !this.k) {
            nuk.h("BillingClient", "Current client doesn't support subscriptions.");
            ih1 ih1Var3 = dxk.l;
            x(9, ih1Var3, jNextLong, false);
            L(ih1Var3);
            return ih1Var3;
        }
        if (fh1Var.j() && !this.m) {
            nuk.h("BillingClient", "Current client doesn't support extra params for buy intent.");
            ih1 ih1Var4 = dxk.f;
            x(18, ih1Var4, jNextLong, false);
            L(ih1Var4);
            return ih1Var4;
        }
        if (arrayListG.size() > 1 && !this.r) {
            nuk.h("BillingClient", "Current client doesn't support multi-item purchases.");
            ih1 ih1Var5 = dxk.m;
            x(19, ih1Var5, jNextLong, false);
            L(ih1Var5);
            return ih1Var5;
        }
        if (!qukVarH.isEmpty() && !this.s) {
            nuk.h("BillingClient", "Current client doesn't support purchases with ProductDetails.");
            ih1 ih1Var6 = dxk.p;
            x(20, ih1Var6, jNextLong, false);
            L(ih1Var6);
            return ih1Var6;
        }
        Iterator it = qukVarH.iterator();
        while (true) {
            buk bukVar = (buk) it;
            if (bukVar.hasNext()) {
                String strC2 = ((eh1) bukVar.next()).c();
                if (strC2 != null && strC2.contains(":") && !this.z) {
                    nuk.h("BillingClient", "Current Play Store version doesn't support gift code purchase.");
                    ih1 ih1Var7 = dxk.o;
                    x(143, ih1Var7, jNextLong, false);
                    L(ih1Var7);
                    return ih1Var7;
                }
            } else {
                ih1 ih1VarC = fh1Var.c();
                if (ih1VarC != dxk.i) {
                    x(108, ih1VarC, jNextLong, false);
                    L(ih1VarC);
                    return ih1VarC;
                }
                if (this.m) {
                    boolean z3 = this.n;
                    this.A.getClass();
                    this.A.getClass();
                    String str3 = this.d;
                    long jLongValue = this.D.longValue();
                    this.g.getPackageName();
                    int i2 = nuk.a;
                    Bundle bundle = new Bundle();
                    nuk.b(bundle, str3, jLongValue);
                    bundle.putLong("billingClientTransactionId", jNextLong);
                    if (fh1Var.b() != 0) {
                        bundle.putInt("prorationMode", fh1Var.b());
                    }
                    if (!TextUtils.isEmpty(fh1Var.d())) {
                        bundle.putString("accountId", fh1Var.d());
                    }
                    if (fh1Var.i()) {
                        bundle.putBoolean("isOfferPersonalizedByDeveloper", true);
                    }
                    if (!TextUtils.isEmpty(fh1Var.e())) {
                        bundle.putString("oldSkuPurchaseToken", fh1Var.e());
                    }
                    fh1Var.f();
                    if (z3) {
                        bundle.putBoolean("enablePendingPurchases", true);
                    }
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = fh1Var.h().iterator();
                    while (true) {
                        buk bukVar2 = (buk) it2;
                        if (!bukVar2.hasNext()) {
                            break;
                        }
                        ((eh1) bukVar2.next()).getClass();
                    }
                    if (!arrayList.isEmpty()) {
                        eyk eykVarQ = fyk.q();
                        eykVarQ.d(arrayList);
                        bundle.putByteArray("subscriptionProductReplacementParamsList", ((fyk) eykVarQ.a()).b());
                    }
                    if (arrayListG.isEmpty()) {
                        ArrayList<String> arrayList2 = new ArrayList<>(qukVarH.size() - 1);
                        ArrayList<String> arrayList3 = new ArrayList<>(qukVarH.size() - 1);
                        ArrayList<String> arrayList4 = new ArrayList<>();
                        ArrayList<String> arrayList5 = new ArrayList<>();
                        ArrayList<String> arrayList6 = new ArrayList<>();
                        ArrayList<Integer> arrayList7 = new ArrayList<>();
                        int i3 = 0;
                        while (i3 < qukVarH.size()) {
                            eh1 eh1Var2 = (eh1) qukVarH.get(i3);
                            String str4 = str2;
                            jtb jtbVarB = eh1Var2.b();
                            if (!jtbVarB.e().isEmpty()) {
                                arrayList4.add(jtbVarB.e());
                            }
                            String strC3 = eh1Var2.c();
                            arrayList5.add(strC3);
                            String strF = jtbVarB.f(strC3);
                            if (!TextUtils.isEmpty(strF)) {
                                arrayList6.add(strF);
                            }
                            if (i3 > 0) {
                                arrayList2.add(((eh1) qukVarH.get(i3)).b().b());
                                arrayList3.add(((eh1) qukVarH.get(i3)).b().c());
                            }
                            i3++;
                            str2 = str4;
                            jNextLong = jNextLong;
                        }
                        str = str2;
                        j = jNextLong;
                        bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList5);
                        if (!arrayList7.isEmpty()) {
                            bundle.putIntegerArrayList("autoPayBalanceThresholdList", arrayList7);
                        }
                        if (!arrayList4.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList4);
                        }
                        if (!arrayList6.isEmpty()) {
                            bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList6);
                        }
                        if (!arrayList2.isEmpty()) {
                            bundle.putStringArrayList("additionalSkus", arrayList2);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList3);
                        }
                    } else {
                        ArrayList<String> arrayList8 = new ArrayList<>();
                        Iterator it3 = arrayListG.iterator();
                        if (it3.hasNext()) {
                            lra.z(it3.next());
                            throw null;
                        }
                        if (!arrayList8.isEmpty()) {
                            bundle.putStringArrayList("skuDetailsTokens", arrayList8);
                        }
                        if (arrayListG.size() > 1) {
                            ArrayList<String> arrayList9 = new ArrayList<>(arrayListG.size() - 1);
                            ArrayList<String> arrayList10 = new ArrayList<>(arrayListG.size() - 1);
                            if (arrayListG.size() > 1) {
                                lra.z(arrayListG.get(1));
                                throw null;
                            }
                            bundle.putStringArrayList("additionalSkus", arrayList9);
                            bundle.putStringArrayList("additionalSkuTypes", arrayList10);
                        }
                        str = str2;
                        j = jNextLong;
                    }
                    if (bundle.containsKey("SKU_OFFER_ID_TOKEN_LIST") && !this.p) {
                        ih1 ih1Var8 = dxk.n;
                        x(21, ih1Var8, j, false);
                        L(ih1Var8);
                        return ih1Var8;
                    }
                    z = false;
                    if (TextUtils.isEmpty(eh1Var.b().d())) {
                        z2 = false;
                    } else {
                        bundle.putString("skuPackageName", eh1Var.b().d());
                        z2 = true;
                    }
                    Intent intent = activity.getIntent();
                    if (intent == null) {
                        nuk.h("BillingClient", "Activity's intent is null.");
                    } else if (!TextUtils.isEmpty(intent.getStringExtra("PROXY_PACKAGE"))) {
                        String stringExtra = intent.getStringExtra("PROXY_PACKAGE");
                        bundle.putString("proxyPackage", stringExtra);
                        try {
                            bundle.putString("proxyPackageVersion", this.g.getPackageManager().getPackageInfo(stringExtra, 0).versionName);
                        } catch (PackageManager.NameNotFoundException unused) {
                            bundle.putString("proxyPackageVersion", "package not found");
                        }
                    }
                    if (this.z) {
                        i = 28;
                    } else if (this.s && !qukVarH.isEmpty()) {
                        i = 17;
                    } else if (this.q && z2) {
                        i = 15;
                    } else {
                        i = this.n ? 9 : 6;
                    }
                    final int i4 = i;
                    final String str5 = strC;
                    final Bundle bundle2 = bundle;
                    final String str6 = str;
                    futureJ = j(new Callable(i4, str6, str5, fh1Var, bundle2) { // from class: xnk
                        public final /* synthetic */ byte b;
                        public final /* synthetic */ String c;
                        public final /* synthetic */ String d;
                        public final /* synthetic */ Bundle e;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.e = bundle2;
                        }

                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            Bundle bundleC;
                            jsk jskVar;
                            xg1 xg1Var = this.a;
                            byte b = this.b;
                            String str7 = this.c;
                            String str8 = this.d;
                            Bundle bundle3 = this.e;
                            try {
                                synchronized (xg1Var.a) {
                                    jskVar = xg1Var.i;
                                }
                                if (jskVar == null) {
                                    return nuk.c(107, dxk.j);
                                }
                                return ((esk) jskVar).N(b, xg1Var.g.getPackageName(), str7, str8, bundle3);
                            } catch (DeadObjectException e) {
                                ih1 ih1Var9 = dxk.j;
                                String strA = wwk.a(e);
                                bundleC = nuk.c(5, ih1Var9);
                                if (strA != null) {
                                    bundleC.putString("ADDITIONAL_LOG_DETAILS", strA);
                                }
                                return bundleC;
                            } catch (Exception e2) {
                                ih1 ih1Var10 = dxk.h;
                                String strA2 = wwk.a(e2);
                                bundleC = nuk.c(5, ih1Var10);
                                if (strA2 != null) {
                                    bundleC.putString("ADDITIONAL_LOG_DETAILS", strA2);
                                }
                                return bundleC;
                            }
                        }
                    }, 5000L, null, this.e, i());
                    r4 = str5;
                    r6 = bundle2;
                } else {
                    j = jNextLong;
                    z = false;
                    String str7 = strC;
                    futureJ = j(new lok(this, str2, str7, (byte) 0), 5000L, null, this.e, i());
                    r4 = str7;
                }
                try {
                    if (futureJ == null) {
                        try {
                            ih1 ih1Var9 = dxk.c;
                            x(25, ih1Var9, j, z);
                            L(ih1Var9);
                            return ih1Var9;
                        } catch (CancellationException e) {
                            e = e;
                            r6 = z;
                            r4 = j;
                            nuk.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            ih1 ih1Var10 = dxk.k;
                            y(4, ih1Var10, wwk.a(e), r4, r6);
                            L(ih1Var10);
                            return ih1Var10;
                        } catch (TimeoutException e2) {
                            e = e2;
                            r6 = z;
                            r4 = j;
                            nuk.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                            ih1 ih1Var11 = dxk.k;
                            y(4, ih1Var11, wwk.a(e), r4, r6);
                            L(ih1Var11);
                            return ih1Var11;
                        } catch (Exception e3) {
                            e = e3;
                            r6 = z;
                            r4 = j;
                            nuk.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                            ih1 ih1Var12 = dxk.j;
                            y(5, ih1Var12, wwk.a(e), r4, r6);
                            L(ih1Var12);
                            return ih1Var12;
                        }
                    }
                    boolean z4 = z;
                    long j2 = j;
                    Bundle bundle3 = (Bundle) futureJ.get(5000L, TimeUnit.MILLISECONDS);
                    int iA2 = nuk.a("BillingClient", bundle3);
                    String strF2 = nuk.f("BillingClient", bundle3);
                    if (iA2 == 0) {
                        Intent intent2 = new Intent(activity, (Class<?>) ProxyBillingActivity.class);
                        intent2.putExtra("BUY_INTENT", (PendingIntent) bundle3.getParcelable("BUY_INTENT"));
                        intent2.putExtra("billingClientTransactionId", j2);
                        intent2.putExtra("wasServiceAutoReconnected", z4);
                        activity.startActivity(intent2);
                        return dxk.i;
                    }
                    nuk.h("BillingClient", bjb.C(iA2, "Unable to buy item, Error response code: "));
                    ih1 ih1VarA = dxk.a(iA2, strF2);
                    if (bundle3 != null) {
                        try {
                            Object obj = bundle3.get("LOG_REASON");
                            if (obj == null) {
                                iA = 1;
                            } else if (obj instanceof Integer) {
                                iA = q8k.a(((Integer) obj).intValue());
                            } else {
                                nuk.h("BillingClient", "Unexpected type for bundle log reason: " + obj.getClass().getName());
                                iA = 1;
                            }
                        } catch (Throwable th) {
                            nuk.h("BillingClient", "Failed to get log reason from bundle: ".concat(String.valueOf(th.getMessage())));
                        }
                    } else {
                        iA = 1;
                    }
                    if (iA == 1) {
                        iA = 23;
                    }
                    int i5 = iA;
                    if (bundle3 != null) {
                        try {
                            string = bundle3.getString("ADDITIONAL_LOG_DETAILS");
                        } catch (Throwable th2) {
                            nuk.h("BillingClient", "Failed to get additional log details from bundle: ".concat(String.valueOf(th2.getMessage())));
                            string = null;
                        }
                    } else {
                        string = null;
                    }
                    try {
                        y(i5, ih1VarA, string, j2, z4);
                        L(ih1VarA);
                        return ih1VarA;
                    } catch (CancellationException e4) {
                        e = e4;
                        r4 = j2;
                        r6 = z4;
                        nuk.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        ih1 ih1Var13 = dxk.k;
                        y(4, ih1Var13, wwk.a(e), r4, r6);
                        L(ih1Var13);
                        return ih1Var13;
                    } catch (TimeoutException e5) {
                        e = e5;
                        r4 = j2;
                        r6 = z4;
                        nuk.i("BillingClient", "Time out while launching billing flow. Try to reconnect", e);
                        ih1 ih1Var14 = dxk.k;
                        y(4, ih1Var14, wwk.a(e), r4, r6);
                        L(ih1Var14);
                        return ih1Var14;
                    } catch (Exception e6) {
                        e = e6;
                        r4 = j2;
                        r6 = z4;
                        nuk.i("BillingClient", "Exception while launching billing flow. Try to reconnect", e);
                        ih1 ih1Var15 = dxk.j;
                        y(5, ih1Var15, wwk.a(e), r4, r6);
                        L(ih1Var15);
                        return ih1Var15;
                    }
                } catch (CancellationException e7) {
                    e = e7;
                } catch (TimeoutException e8) {
                    e = e8;
                } catch (Exception e9) {
                    e = e9;
                }
            }
        }
    }

    public void e(vmb vmbVar, tlc tlcVar) {
        if (j(new lok(this, tlcVar, vmbVar, (byte) 3), 30000L, new zwk((Object) this, (Object) tlcVar, (byte) 16), k(), i()) == null) {
            ih1 ih1VarN = n();
            u(25, 7, ih1VarN);
            tlcVar.a(ih1VarN, new slc(quk.p(), quk.p()));
        }
    }

    public final void f(v1 v1Var, wkc wkcVar) {
        if (j(new lok(this, wkcVar, v1Var.b()), 30000L, new zwk((Object) this, (Object) wkcVar, (byte) 11), k(), i()) == null) {
            ih1 ih1VarN = n();
            u(25, 9, ih1VarN);
            wkcVar.b(ih1VarN, quk.p());
        }
    }

    public final ih1 g(Activity activity, wx6 wx6Var, cc ccVar) {
        if (!I(xuh.R())) {
            nuk.h("BillingClient", "Service disconnected.");
            return dxk.j;
        }
        if (!this.o) {
            nuk.h("BillingClient", "Current client doesn't support showing in-app messages.");
            return dxk.q;
        }
        View viewFindViewById = activity.findViewById(R.id.content);
        IBinder windowToken = viewFindViewById.getWindowToken();
        if (windowToken == null) {
            nuk.h("BillingClient", "Could not retrieve the window token from the activity instance.");
        }
        Rect rect = new Rect();
        viewFindViewById.getGlobalVisibleRect(rect);
        Bundle bundle = new Bundle();
        hoe.T(bundle, windowToken);
        bundle.putInt("KEY_DIMEN_LEFT", rect.left);
        bundle.putInt("KEY_DIMEN_TOP", rect.top);
        bundle.putInt("KEY_DIMEN_RIGHT", rect.right);
        bundle.putInt("KEY_DIMEN_BOTTOM", rect.bottom);
        bundle.putString("playBillingLibraryVersion", this.c);
        String str = this.d;
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putIntegerArrayList("KEY_CATEGORY_IDS", wx6Var.q);
        Handler handler = this.e;
        j(new p4l(this, bundle, activity, new vtk(this, handler, ccVar)), 5000L, null, handler, i());
        return dxk.i;
    }

    public void h(j27 j27Var) {
        G(j27Var);
    }

    public final synchronized ExecutorService i() {
        ExecutorService executorServiceNewFixedThreadPool;
        executorServiceNewFixedThreadPool = this.C;
        if (executorServiceNewFixedThreadPool == null) {
            executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(nuk.a, new ttk(this));
            this.C = executorServiceNewFixedThreadPool;
        }
        return executorServiceNewFixedThreadPool;
    }

    public final Handler k() {
        return Looper.myLooper() == null ? this.e : new Handler(Looper.myLooper());
    }

    public final dx3 l(ih1 ih1Var, int i, String str, Exception exc) {
        nuk.i("BillingClient", str, exc);
        w(i, 7, ih1Var, wwk.a(exc));
        return new dx3(ih1Var.a, ih1Var.c, new ArrayList(), new ArrayList());
    }

    public final ih1 m() {
        nuk.g("BillingClient", "Service connection is valid. No need to re-initialize.");
        b6l b6lVarR = d6l.r();
        b6lVarR.g(6);
        z8l z8lVarQ = c9l.q();
        z8lVarQ.b();
        c9l.v((c9l) z8lVarQ.t);
        z8lVarQ.d(false);
        z8lVarQ.e();
        b6lVarR.f(z8lVarQ);
        D((d6l) b6lVarR.a());
        return dxk.i;
    }

    public final ih1 n() {
        int[] iArr = {0, 3};
        synchronized (this.a) {
            for (int i = 0; i < 2; i++) {
                if (this.b == iArr[i]) {
                    return dxk.j;
                }
            }
            return dxk.h;
        }
    }

    public final void p(cc ccVar, ih1 ih1Var, int i, Exception exc) {
        nuk.i("BillingClient", "Error in acknowledge purchase!", exc);
        w(i, 3, ih1Var, wwk.a(exc));
        ccVar.j(ih1Var);
    }

    public final fjk t(ih1 ih1Var, int i, String str, Exception exc) {
        w(i, 9, ih1Var, wwk.a(exc));
        nuk.i("BillingClient", str, exc);
        return new fjk(ih1Var, null, false);
    }

    public final void u(int i, int i2, ih1 ih1Var) {
        try {
            int i3 = wwk.a;
            C(wwk.b(i, i2, ih1Var, null, w6l.t));
        } catch (Throwable th) {
            nuk.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void v(int i, ih1 ih1Var, long j) {
        try {
            int i2 = wwk.a;
            try {
                this.h.G(wwk.b(i, 2, ih1Var, null, w6l.t), this.l, j);
            } catch (Throwable th) {
                nuk.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            nuk.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void w(int i, int i2, ih1 ih1Var, String str) {
        try {
            int i3 = wwk.a;
            C(wwk.b(i, i2, ih1Var, str, w6l.t));
        } catch (Throwable th) {
            nuk.i("BillingClient", "Unable to log.", th);
        }
    }

    public final void x(int i, ih1 ih1Var, long j, boolean z) {
        try {
            int i2 = wwk.a;
            try {
                this.h.J(wwk.b(i, 2, ih1Var, null, w6l.t), this.l, j, z);
            } catch (Throwable th) {
                nuk.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            nuk.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void y(int i, ih1 ih1Var, String str, long j, boolean z) {
        try {
            int i2 = wwk.a;
            try {
                this.h.J(wwk.b(i, 2, ih1Var, str, w6l.t), this.l, j, z);
            } catch (Throwable th) {
                nuk.i("BillingClient", "Unable to log.", th);
            }
        } catch (Throwable th2) {
            nuk.i("BillingClient", "Unable to log.", th2);
        }
    }

    public final void z(cc ccVar, String str, ih1 ih1Var, int i, String str2, Exception exc) {
        nuk.i("BillingClient", str2, exc);
        w(i, 4, ih1Var, wwk.a(exc));
        ccVar.k(ih1Var, str);
    }

    public xg1(hi2 hi2Var, Context context, lo loVar) {
        int i = wuk.u;
        this.B = kvk.B;
        long jNextLong = new Random().nextLong();
        this.D = Long.valueOf(jNextLong);
        this.E = ntk.a;
        this.c = "9.1.0";
        String strO = o();
        this.d = strO;
        this.g = context.getApplicationContext();
        h7l h7lVarA = l7l.A();
        h7lVarA.i();
        if (strO != null) {
            h7lVarA.b();
            l7l.z((l7l) h7lVarA.t, strO);
        }
        h7lVarA.h(this.g.getPackageName());
        h7lVarA.b();
        l7l.E((l7l) h7lVarA.t, jNextLong);
        h7lVarA.b();
        l7l.x((l7l) h7lVarA.t);
        h7lVarA.d(Build.VERSION.SDK_INT);
        h7lVarA.g();
        s(h7lVarA, context);
        try {
            h7lVarA.e(this.g.getPackageManager().getPackageInfo(this.g.getPackageName(), 0).versionCode);
        } catch (Throwable th) {
            nuk.i("BillingClient", "Error getting app version code.", th);
        }
        this.h = new y9e(this.g, (l7l) h7lVarA.a());
        nuk.h("BillingClient", "Billing client should have a valid listener but the provided is null.");
        this.f = new ngl(this.g, null, this.h);
        this.A = hi2Var;
        this.g.getPackageName();
    }
}
