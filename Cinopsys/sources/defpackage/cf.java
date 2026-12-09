package defpackage;

import android.app.Activity;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.view.ActionMode;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class cf implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ cf(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [android.app.Application] */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        String str;
        String str2;
        ehd ehdVar;
        byte b = this.q;
        ?? application = null;
        ig igVar = 1;
        igVar = 1;
        Object obj2 = this.t;
        switch (b) {
            case 0:
                Activity activity = (Activity) obj2;
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = jg.g;
                Method method = jg.f;
                int i = Build.VERSION.SDK_INT;
                if (i >= 28) {
                    activity.recreate();
                    return;
                }
                if (((i != 26 && i != 27) || method != null) && (jg.e != null || jg.d != null)) {
                    try {
                        Object obj3 = jg.c.get(activity);
                        if (obj3 != null && (obj = jg.b.get(activity)) != null) {
                            application = activity.getApplication();
                            igVar = new ig(activity);
                            application.registerActivityLifecycleCallbacks(igVar);
                            handler.post(new zwk((Object) igVar, obj3, (byte) 2));
                            if (i != 26 && i != 27) {
                                igVar = 0;
                            }
                            byte b2 = 3;
                            try {
                                if (igVar != 0) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj3, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        application = application;
                                        igVar = igVar;
                                        handler.post(new zwk((Object) application, (Object) igVar, b2));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new zwk((Object) application, igVar, b2));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 1:
                ((vn) obj2).B();
                return;
            case 2:
                ActionMode actionMode = ((fy) obj2).h;
                if (actionMode != null) {
                    actionMode.finish();
                    return;
                }
                return;
            case 3:
                ((fz) obj2).b();
                return;
            case 4:
                ((fz) obj2).b();
                return;
            case 5:
                ki1 ki1Var = (ki1) obj2;
                synchronized (ki1Var) {
                    xg1 xg1Var = ki1Var.F;
                    if (xg1Var != null) {
                        qe8 qe8Var = qe8.DEBUG;
                        zh zhVar = new zh(qe8Var, xg1Var, (byte) 4);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8 se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    str = "[Purchases] - " + se8Var.name();
                                    str2 = (String) zhVar.b();
                                    Log.d(str, str2);
                                }
                                xg1Var.c();
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                                xg1Var.c();
                                break;
                            case 3:
                                se8 se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w("[Purchases] - " + se8Var2.name(), (String) zhVar.b());
                                }
                                xg1Var.c();
                                break;
                            case 4:
                                se8 se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i("[Purchases] - " + se8Var3.name(), (String) zhVar.b());
                                }
                                xg1Var.c();
                                break;
                            case 5:
                                se8 se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    str = "[Purchases] - " + se8Var4.name();
                                    str2 = (String) zhVar.b();
                                    Log.d(str, str2);
                                }
                                xg1Var.c();
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                                xg1Var.c();
                                break;
                            case 7:
                                se8 se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i("[Purchases] - " + se8Var5.name(), (String) zhVar.b());
                                }
                                xg1Var.c();
                                break;
                            case 8:
                                se8 se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    str = "[Purchases] - " + se8Var6.name();
                                    str2 = (String) zhVar.b();
                                    Log.d(str, str2);
                                }
                                xg1Var.c();
                                break;
                            case 9:
                                se8 se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    str = "[Purchases] - " + se8Var7.name();
                                    str2 = (String) zhVar.b();
                                    Log.d(str, str2);
                                }
                                xg1Var.c();
                                break;
                            case 10:
                                se8 se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w("[Purchases] - " + se8Var8.name(), (String) zhVar.b());
                                }
                                xg1Var.c();
                                break;
                            case 11:
                                se8 se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w("[Purchases] - " + se8Var9.name(), (String) zhVar.b());
                                }
                                xg1Var.c();
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                                xg1Var.c();
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8 se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w("[Purchases] - " + se8Var10.name(), (String) zhVar.b());
                                }
                                xg1Var.c();
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) zhVar.b());
                                xg1Var.c();
                                break;
                            default:
                                throw new wv2();
                        }
                    }
                    ki1Var.F = null;
                }
                return;
            case 6:
                tw2.d((tw2) obj2);
                return;
            case 7:
                ((pla) obj2).d();
                return;
            case 8:
                qfd.setRippleState$lambda$1((qfd) obj2);
                return;
            case 9:
                yrf yrfVar = (yrf) obj2;
                se8 se8Var11 = se8.DEBUG;
                if (m23.a.compareTo(se8Var11) <= 0) {
                    q8k.i(se8Var11, new StringBuilder("[Purchases] - "), "SimulatedStoreBillingAbstract: Starting connection");
                }
                synchronized (yrfVar) {
                    ehdVar = yrfVar.t;
                }
                if (ehdVar != null) {
                    ehdVar.y();
                    return;
                }
                return;
            case 10:
                View view = (View) obj2;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 11:
                qhi qhiVar = (qhi) obj2;
                rqc rqcVar = qhiVar.D;
                boolean z = qhiVar.I;
                rqcVar.d.a(z);
                rqcVar.e.a(z);
                return;
            default:
                ((AtomicBoolean) obj2).set(true);
                return;
        }
    }
}
