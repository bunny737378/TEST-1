package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import com.cinopsys.movieshows.CinopsysApp;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class eb2 implements Application.ActivityLifecycleCallbacks {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ eb2(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    public final void c(xwk xwkVar, Bundle bundle) {
        Uri uri;
        f4l f4lVar = (f4l) ((u8l) this.t).q;
        try {
            try {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.F.a("onActivityCreated");
                Intent intent = xwkVar.u;
                if (intent != null) {
                    Uri data = intent.getData();
                    if (data == null || !data.isHierarchical()) {
                        Bundle extras = intent.getExtras();
                        if (extras != null) {
                            String string = extras.getString("com.android.vending.referral_url");
                            if (!TextUtils.isEmpty(string)) {
                                data = Uri.parse(string);
                                uri = data;
                            }
                        }
                        uri = null;
                    } else {
                        uri = data;
                    }
                    if (uri != null && uri.isHierarchical()) {
                        f4l.k(f4lVar.A);
                        String str = gcl.h1(intent) ? "gs" : "auto";
                        String queryParameter = uri.getQueryParameter("referrer");
                        boolean z = bundle == null;
                        n0l n0lVar = f4lVar.y;
                        f4l.m(n0lVar);
                        n0lVar.j0(new y6l(this, z, uri, str, queryParameter));
                    }
                }
            } catch (RuntimeException e) {
                k2l k2lVar2 = f4lVar.x;
                f4l.m(k2lVar2);
                k2lVar2.x.b("Throwable caught in onActivityCreated", e);
            }
        } finally {
            i1l i1lVar = f4lVar.D;
            f4l.l(i1lVar);
            i1lVar.j0(xwkVar, bundle);
        }
    }

    public final void d(xwk xwkVar) {
        i1l i1lVar = ((f4l) ((u8l) this.t).q).D;
        f4l.l(i1lVar);
        synchronized (i1lVar.D) {
            if (Objects.equals(i1lVar.y, xwkVar)) {
                i1lVar.y = null;
            }
        }
        if (((f4l) i1lVar.q).v.n0()) {
            i1lVar.x.remove(Integer.valueOf(xwkVar.q));
        }
    }

    public final void e(xwk xwkVar) {
        f4l f4lVar = (f4l) ((u8l) this.t).q;
        i1l i1lVar = f4lVar.D;
        f4l.l(i1lVar);
        synchronized (i1lVar.D) {
            i1lVar.C = false;
            i1lVar.z = true;
        }
        f4l f4lVar2 = (f4l) i1lVar.q;
        f4lVar2.C.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (f4lVar2.v.n0()) {
            v0l v0lVarF0 = i1lVar.f0(xwkVar);
            i1lVar.v = i1lVar.u;
            i1lVar.u = null;
            n0l n0lVar = f4lVar2.y;
            f4l.m(n0lVar);
            n0lVar.j0(new e1l(i1lVar, v0lVarF0, jElapsedRealtime));
        } else {
            i1lVar.u = null;
            n0l n0lVar2 = f4lVar2.y;
            f4l.m(n0lVar2);
            n0lVar2.j0(new c1l(i1lVar, jElapsedRealtime));
        }
        o1l o1lVar = f4lVar.z;
        f4l.l(o1lVar);
        f4l f4lVar3 = (f4l) o1lVar.q;
        f4lVar3.C.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        n0l n0lVar3 = f4lVar3.y;
        f4l.m(n0lVar3);
        n0lVar3.j0(new c1l(o1lVar, jElapsedRealtime2));
    }

    public final void f(xwk xwkVar) {
        f4l f4lVar = (f4l) ((u8l) this.t).q;
        o1l o1lVar = f4lVar.z;
        f4l.l(o1lVar);
        f4l f4lVar2 = (f4l) o1lVar.q;
        f4lVar2.C.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        n0l n0lVar = f4lVar2.y;
        f4l.m(n0lVar);
        n0lVar.j0(new puk(o1lVar, jElapsedRealtime));
        i1l i1lVar = f4lVar.D;
        f4l.l(i1lVar);
        Object obj = i1lVar.D;
        synchronized (obj) {
            i1lVar.C = true;
            if (!Objects.equals(xwkVar, i1lVar.y)) {
                synchronized (obj) {
                    try {
                        i1lVar.y = xwkVar;
                        i1lVar.z = false;
                        f4l f4lVar3 = (f4l) i1lVar.q;
                        if (f4lVar3.v.n0()) {
                            i1lVar.A = null;
                            n0l n0lVar2 = f4lVar3.y;
                            f4l.m(n0lVar2);
                            n0lVar2.j0(new dt(i1lVar));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        f4l f4lVar4 = (f4l) i1lVar.q;
        if (!f4lVar4.v.n0()) {
            i1lVar.u = i1lVar.A;
            n0l n0lVar3 = f4lVar4.y;
            f4l.m(n0lVar3);
            n0lVar3.j0(new m70(i1lVar));
            return;
        }
        i1lVar.d0(xwkVar.t, i1lVar.f0(xwkVar), false);
        qwk qwkVar = ((f4l) i1lVar.q).F;
        f4l.j(qwkVar);
        f4l f4lVar5 = (f4l) qwkVar.q;
        f4lVar5.C.getClass();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        n0l n0lVar4 = f4lVar5.y;
        f4l.m(n0lVar4);
        n0lVar4.j0(new puk(qwkVar, jElapsedRealtime2));
    }

    public final void g(xwk xwkVar, Bundle bundle) {
        v0l v0lVar;
        i1l i1lVar = ((f4l) ((u8l) this.t).q).D;
        f4l.l(i1lVar);
        if (!((f4l) i1lVar.q).v.n0() || bundle == null || (v0lVar = (v0l) i1lVar.x.get(Integer.valueOf(xwkVar.q))) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", v0lVar.c);
        bundle2.putString("name", v0lVar.a);
        bundle2.putString("referrer_name", v0lVar.b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        switch (this.q) {
            case 0:
                activity.getClass();
                break;
            case 1:
                ((uyk) this.t).c(new axk(this, bundle, xwk.d(activity)));
                break;
            default:
                c(xwk.d(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        switch (this.q) {
            case 0:
                activity.getClass();
                break;
            case 1:
                ((uyk) this.t).c(new qyk(this, xwk.d(activity), (byte) 2));
                break;
            default:
                d(xwk.d(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        switch (this.q) {
            case 0:
                activity.getClass();
                break;
            case 1:
                ((uyk) this.t).c(new qyk(this, xwk.d(activity), (byte) 0));
                break;
            default:
                e(xwk.d(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        switch (this.q) {
            case 0:
                activity.getClass();
                break;
            case 1:
                ((uyk) this.t).c(new oyk(this, xwk.d(activity), (byte) 1));
                break;
            default:
                f(xwk.d(activity));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        switch (this.q) {
            case 0:
                activity.getClass();
                bundle.getClass();
                break;
            case 1:
                xwk xwkVarD = xwk.d(activity);
                fvk fvkVar = new fvk();
                ((uyk) this.t).c(new wxk(this, xwkVarD, fvkVar));
                Bundle bundleH = fvkVar.H(50L);
                if (bundleH != null) {
                    bundle.putAll(bundleH);
                }
                break;
            default:
                g(xwk.d(activity), bundle);
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        byte b = this.q;
        Object obj = this.t;
        byte b2 = 0;
        switch (b) {
            case 0:
                activity.getClass();
                CinopsysApp cinopsysApp = (CinopsysApp) obj;
                cinopsysApp.unregisterActivityLifecycleCallbacks(this);
                i53.A(cinopsysApp.b(), null, null, new db2(cinopsysApp, null, b2), 3);
                break;
            case 1:
                ((uyk) obj).c(new oyk(this, xwk.d(activity), (byte) 0));
                break;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        switch (this.q) {
            case 0:
                activity.getClass();
                break;
            case 1:
                ((uyk) this.t).c(new qyk(this, xwk.d(activity), (byte) 1));
                break;
        }
    }

    private final void a(Activity activity) {
    }

    private final void b(Activity activity) {
    }
}
