package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.PersistableBundle;
import android.os.SystemClock;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import com.google.firebase.perf.metrics.AppStartTrace;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class m70 implements Runnable {
    public final /* synthetic */ byte q;
    public Object t;

    public m70(i1l i1lVar) {
        this.q = (byte) 18;
        Objects.requireNonNull(i1lVar);
        this.t = i1lVar;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x02a2  */
    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        View viewFindFocus;
        ge geVar;
        gxk gxkVar;
        uvk uvkVar;
        byte b = 1;
        Boolean bool = null;
        byte b2 = 0;
        switch (this.q) {
            case 0:
                t70 t70Var = (t70) this.t;
                t70Var.N.showAtLocation(t70Var.M, 55, 0, 0);
                e0j e0jVar = t70Var.P;
                if (e0jVar != null) {
                    e0jVar.b();
                }
                if (!t70Var.Q || (viewGroup = t70Var.R) == null || !viewGroup.isLaidOut()) {
                    t70Var.M.setAlpha(1.0f);
                    t70Var.M.setVisibility(0);
                    return;
                }
                t70Var.M.setAlpha(0.0f);
                e0j e0jVarA = dzi.a(t70Var.M);
                e0jVarA.a(1.0f);
                t70Var.P = e0jVarA;
                e0jVarA.d(new l70(this, b2));
                return;
            case 1:
                AppStartTrace appStartTrace = (AppStartTrace) this.t;
                if (appStartTrace.A == null) {
                    appStartTrace.B = new qbh();
                    return;
                }
                return;
            case 2:
                b78 b78Var = (b78) this.t;
                dk4 dk4Var = b78Var.u;
                bo0 bo0Var = b78Var.q;
                if (b78Var.F) {
                    if (b78Var.D) {
                        b78Var.D = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        bo0Var.d = jCurrentAnimationTimeMillis;
                        bo0Var.f = -1L;
                        bo0Var.e = jCurrentAnimationTimeMillis;
                        bo0Var.g = 0.5f;
                    }
                    if ((bo0Var.f > 0 && AnimationUtils.currentAnimationTimeMillis() > bo0Var.f + ((long) bo0Var.h)) || !b78Var.e()) {
                        b78Var.F = false;
                        return;
                    }
                    if (b78Var.E) {
                        b78Var.E = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        dk4Var.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (bo0Var.e == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = bo0Var.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - bo0Var.e;
                    bo0Var.e = jCurrentAnimationTimeMillis2;
                    b78Var.H.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * bo0Var.c));
                    WeakHashMap weakHashMap = dzi.a;
                    dk4Var.postOnAnimation(this);
                    return;
                }
                return;
            case 3:
                t64 t64Var = (t64) this.t;
                t64Var.l0.onDismiss(t64Var.t0);
                return;
            case 4:
                dk4 dk4Var2 = (dk4) this.t;
                dk4Var2.D = null;
                dk4Var2.drawableStateChanged();
                return;
            case 5:
                iq5 iq5Var = (iq5) this.t;
                if (iq5Var.Y != null) {
                    iq5Var.i();
                    return;
                }
                return;
            case 6:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.t;
                if (searchView$SearchAutoComplete.x) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.x = false;
                    return;
                }
                return;
            case 7:
                l4h l4hVar = (l4h) this.t;
                ai2 ai2Var = l4hVar.b;
                if (l4hVar.o == this) {
                    l4hVar.o = null;
                    l4hVar.p = false;
                    h4a h4aVar = l4hVar.n;
                    gt gtVar = l4hVar.a;
                    if (!gtVar.isFocused() && (viewFindFocus = gtVar.getRootView().findFocus()) != null && viewFindFocus.onCheckIsTextEditor()) {
                        h4aVar.i();
                        return;
                    }
                    Object[] objArr = h4aVar.q;
                    int i = h4aVar.u;
                    Boolean boolValueOf = null;
                    for (int i2 = 0; i2 < i; i2++) {
                        k4h k4hVar = (k4h) objArr[i2];
                        int iOrdinal = k4hVar.ordinal();
                        if (iOrdinal != 0) {
                            if (iOrdinal == 1) {
                                bool = Boolean.FALSE;
                            } else if (iOrdinal != 2 && iOrdinal != 3) {
                                qp3.c();
                                return;
                            } else if (!e77.i(bool, Boolean.FALSE)) {
                                boolValueOf = Boolean.valueOf(k4hVar == k4h.v);
                            }
                        } else {
                            bool = Boolean.TRUE;
                        }
                        boolValueOf = bool;
                    }
                    h4aVar.i();
                    if (e77.i(bool, Boolean.TRUE)) {
                        ((InputMethodManager) ((zj7) ai2Var.u).getValue()).restartInput((gt) ai2Var.t);
                    }
                    if (boolValueOf != null) {
                        if (boolValueOf.booleanValue()) {
                            ((p26) ((vgl) ai2Var.v).t).D();
                        } else {
                            ((p26) ((vgl) ai2Var.v).t).q();
                        }
                    }
                    if (e77.i(bool, Boolean.FALSE)) {
                        ((InputMethodManager) ((zj7) ai2Var.u).getValue()).restartInput((gt) ai2Var.t);
                        return;
                    }
                    return;
                }
                return;
            case 8:
                ActionMenuView actionMenuView = ((Toolbar) this.t).q;
                if (actionMenuView == null || (geVar = actionMenuView.L) == null) {
                    return;
                }
                geVar.l();
                return;
            case 9:
                ((xhk) this.t).i();
                return;
            case 10:
                f50 f50Var = ((xhk) ((z8a) this.t).t).g;
                f50Var.b(f50Var.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 11:
                ((jik) this.t).m.b(new x43(4, null, null));
                return;
            case 12:
                duk dukVar = (duk) this.t;
                xg1 xg1Var = dukVar.v;
                xg1Var.F(0);
                ih1 ih1Var = dxk.k;
                xg1Var.E(24, ih1Var);
                dukVar.d(ih1Var);
                return;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                jxk jxkVar = (jxk) this.t;
                if (jxkVar == null || (gxkVar = jxkVar.z) == null) {
                    return;
                }
                this.t = null;
                if (gxkVar.isDone()) {
                    Object obj = jxkVar.q;
                    if (obj == null) {
                        if (gxkVar.isDone()) {
                            if (awk.y.V(jxkVar, null, jxk.h(gxkVar))) {
                                jxk.j(jxkVar);
                                return;
                            }
                            return;
                        }
                        tvk tvkVar = new tvk(jxkVar, gxkVar);
                        if (awk.y.V(jxkVar, null, tvkVar)) {
                            try {
                                gxkVar.b(tvkVar, twk.q);
                                return;
                            } catch (Throwable th) {
                                try {
                                    uvkVar = new uvk(th);
                                    break;
                                } catch (Error | Exception unused) {
                                    uvkVar = uvk.b;
                                }
                                awk.y.V(jxkVar, tvkVar, uvkVar);
                                return;
                            }
                        }
                        obj = jxkVar.q;
                    }
                    if (obj instanceof svk) {
                        gxkVar.cancel(((svk) obj).a);
                        return;
                    }
                    return;
                }
                try {
                    ScheduledFuture scheduledFuture = jxkVar.A;
                    jxkVar.A = null;
                    String str = "Timed out";
                    if (scheduledFuture != null) {
                        try {
                            long jAbs = Math.abs(scheduledFuture.getDelay(TimeUnit.MILLISECONDS));
                            if (jAbs > 10) {
                                str = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                            }
                        } catch (Throwable th2) {
                            if (awk.y.V(jxkVar, null, new uvk(new ixk(str)))) {
                                jxk.j(jxkVar);
                            }
                            throw th2;
                        }
                    }
                    if (awk.y.V(jxkVar, null, new uvk(new ixk(str + ": " + gxkVar.toString())))) {
                        jxk.j(jxkVar);
                    }
                    gxkVar.cancel(true);
                    return;
                } catch (Throwable th3) {
                    gxkVar.cancel(true);
                    throw th3;
                }
            case 14:
                wzk wzkVar = (wzk) this.t;
                try {
                    SQLiteDatabase sQLiteDatabaseS0 = wzkVar.S0();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("elapsed_time", (Long) 0L);
                    sQLiteDatabaseS0.update("raw_events", contentValues, null, null);
                    return;
                } catch (SQLiteException e) {
                    k2l k2lVar = ((f4l) wzkVar.q).x;
                    f4l.m(k2lVar);
                    k2lVar.x.b("Failed to remove elapsed times from raw events table", e);
                    return;
                }
            case 15:
                ((pq0) this.t).l();
                return;
            case 16:
                x1l x1lVar = (x1l) this.t;
                synchronized (x1lVar.u) {
                    ((joa) x1lVar.v).l();
                    break;
                }
                return;
            case 17:
                p0l p0lVar = (p0l) this.t;
                r0l r0lVar = p0lVar.u;
                long j2 = p0lVar.q;
                long j3 = p0lVar.t;
                r0lVar.P();
                f4l f4lVar = (f4l) r0lVar.q;
                k2l k2lVar2 = f4lVar.x;
                Context context = f4lVar.q;
                f4l.m(k2lVar2);
                k2lVar2.E.a("Application going to the background");
                o1l o1lVar = f4lVar.z;
                f4l.l(o1lVar);
                o1lVar.P();
                o1lVar.v = true;
                zrk zrkVar = f4lVar.v;
                if (!zrkVar.n0()) {
                    f4l.l(o1lVar);
                    t0l t0lVar = o1lVar.x;
                    t0lVar.a0(j3, false, false);
                    f4l.l(o1lVar);
                    t0lVar.v.d();
                }
                k2l k2lVar3 = f4lVar.x;
                f4l.m(k2lVar3);
                k2lVar3.D.b("Application backgrounded at: timestamp_millis", Long.valueOf(j2));
                u8l u8lVar = f4lVar.E;
                f4l.l(u8lVar);
                u8lVar.P();
                u8lVar.a0();
                f4l f4lVar2 = (f4l) u8lVar.q;
                eal ealVarO = f4lVar2.o();
                ealVarO.P();
                ealVarO.a0();
                if (ealVarO.g0()) {
                    gcl gclVar = ((f4l) ealVarO.q).A;
                    f4l.k(gclVar);
                    if (gclVar.N0() >= 242600) {
                        eal ealVarO2 = f4lVar2.o();
                        ealVarO2.P();
                        ealVarO2.a0();
                        ealVarO2.o0(new k9l(ealVarO2, ealVarO2.q0(true), b));
                    }
                } else {
                    eal ealVarO3 = f4lVar2.o();
                    ealVarO3.P();
                    ealVarO3.a0();
                    ealVarO3.o0(new k9l(ealVarO3, ealVarO3.q0(true), b));
                }
                if (f4lVar.r().g0() == 2) {
                    gcl gclVar2 = f4lVar.A;
                    f4l.k(gclVar2);
                    long jG0 = gclVar2.H0(context.getPackageName(), zrkVar.u) ? 10000L : zrkVar.g0(context.getPackageName(), z0l.H);
                    b2l b2lVarR = f4lVar.r();
                    f4l f4lVar3 = (f4l) b2lVarR.q;
                    b2lVarR.a0();
                    b2lVarR.P();
                    int iG0 = b2lVarR.g0();
                    if (iG0 != 2) {
                        k2l k2lVar4 = f4lVar3.x;
                        f4l.m(k2lVar4);
                        k2lVar4.F.b("[sgtm] Not eligible for Scion upload", q8k.k(iG0));
                        return;
                    }
                    JobScheduler jobScheduler = b2lVarR.u;
                    if (jobScheduler != null && jobScheduler.getPendingJob(b2lVarR.f0() + 1) != null) {
                        k2l k2lVar5 = f4lVar3.x;
                        f4l.m(k2lVar5);
                        k2lVar5.F.a("[sgtm] There's a pending background upload job, override it.");
                    }
                    k2l k2lVar6 = f4lVar3.x;
                    f4l.m(k2lVar6);
                    k2lVar6.F.c(Long.valueOf(jG0), Integer.valueOf(b2lVarR.f0() + 1), "[sgtm] Scheduling background upload: delay millis, jobId");
                    PersistableBundle persistableBundle = new PersistableBundle();
                    persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
                    JobInfo jobInfoBuild = new JobInfo.Builder(b2lVarR.f0() + 1, new ComponentName(f4lVar3.q, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(jG0).setExtras(persistableBundle).build();
                    JobScheduler jobScheduler2 = b2lVarR.u;
                    ual.p(jobScheduler2);
                    int iSchedule = jobScheduler2.schedule(jobInfoBuild);
                    k2l k2lVar7 = f4lVar3.x;
                    f4l.m(k2lVar7);
                    k2lVar7.F.b("[sgtm] Background upload job scheduled with result", iSchedule == 1 ? "SUCCESS" : "FAILURE");
                    return;
                }
                return;
            case 18:
                i1l i1lVar = (i1l) this.t;
                i1lVar.w = i1lVar.B;
                return;
            case 19:
                ((b2l) ((a0l) this.t).f).d().F.a("[sgtm] Finished client uploading job from DelayedRunnable.");
                return;
            case 20:
                ((z2l) this.t).a.O();
                return;
            case 21:
                eal ealVar = ((aal) this.t).u;
                ealVar.l0(new ComponentName(((f4l) ealVar.q).q, "com.google.android.gms.measurement.AppMeasurementService"));
                return;
            case 22:
                eal ealVar2 = ((aal) ((zwk) this.t).u).u;
                n0l n0lVar = ((f4l) ealVar2.q).y;
                f4l.m(n0lVar);
                n0lVar.j0(new z9l(ealVar2, b2));
                return;
            case 23:
                sbl sblVar = (sbl) this.t;
                sblVar.g().P();
                sblVar.D = new l3l(sblVar);
                wzk wzkVar2 = new wzk(sblVar);
                wzkVar2.c0();
                sblVar.u = wzkVar2;
                c4l c4lVar = sblVar.q;
                zrk zrkVarG0 = sblVar.g0();
                ual.p(c4lVar);
                zrkVarG0.v = c4lVar;
                oal oalVar = new oal(sblVar);
                oalVar.c0();
                sblVar.A = oalVar;
                lmk lmkVar = new lmk(sblVar);
                lmkVar.c0();
                sblVar.x = lmkVar;
                u2l u2lVar = new u2l(sblVar, b);
                u2lVar.c0();
                sblVar.z = u2lVar;
                j2l j2lVar = new j2l(sblVar);
                j2lVar.c0();
                sblVar.w = j2lVar;
                sblVar.v = new z2l(sblVar);
                if (sblVar.K != sblVar.L) {
                    sblVar.d().x.c(Integer.valueOf(sblVar.K), Integer.valueOf(sblVar.L), "Not all upload components initialized");
                }
                sblVar.F.set(true);
                sblVar.d().F.a("UploadController is now fully initialized");
                sblVar.g().P();
                int iH0 = sblVar.g0().h0(null, z0l.b1);
                if (iH0 > 0) {
                    c4l c4lVar2 = sblVar.q;
                    sbl.W(c4lVar2);
                    c4lVar2.P();
                    o3l o3lVar = c4lVar2.C;
                    o3lVar.getClass();
                    if (iH0 <= 0) {
                        ds.i("maxSize <= 0");
                        return;
                    } else {
                        synchronized (o3lVar.c) {
                            o3lVar.a = iH0;
                        }
                        o3lVar.f(iH0);
                    }
                }
                wzk wzkVar3 = sblVar.u;
                sbl.W(wzkVar3);
                wzkVar3.n0();
                wzk wzkVar4 = sblVar.u;
                sbl.W(wzkVar4);
                wzkVar4.P();
                wzkVar4.b0();
                if (wzkVar4.O0()) {
                    x0l x0lVar = z0l.w0;
                    if (((Long) x0lVar.a(null)).longValue() != 0) {
                        SQLiteDatabase sQLiteDatabaseS1 = wzkVar4.S0();
                        f4l f4lVar4 = (f4l) wzkVar4.q;
                        f4lVar4.C.getClass();
                        int iDelete = sQLiteDatabaseS1.delete("trigger_uris", "abs(timestamp_millis - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(x0lVar.a(null))});
                        if (iDelete > 0) {
                            k2l k2lVar8 = f4lVar4.x;
                            f4l.m(k2lVar8);
                            k2lVar8.F.b("Deleted stale trigger uris. rowsDeleted", Integer.valueOf(iDelete));
                        }
                    }
                }
                if (sblVar.A.z.a() == 0) {
                    e3l e3lVar = sblVar.A.z;
                    sblVar.e().getClass();
                    e3lVar.b(System.currentTimeMillis());
                }
                sblVar.O();
                return;
            case 24:
                u8l u8lVar2 = ((f4l) this.t).E;
                f4l.l(u8lVar2);
                u8lVar2.z0("legacy_log_event");
                return;
            case 25:
                throw new RuntimeException(((ExecutionException) this.t).getCause());
            case 26:
                try {
                    leg.o0((h78) this.t);
                    return;
                } catch (ExecutionException e2) {
                    tl8.Y().post(new m70((Object) e2, (byte) 25));
                    return;
                }
            case 27:
                try {
                    leg.o0((bj5) this.t);
                    return;
                } catch (Exception e3) {
                    Log.i("PhFlagUpdateRegistry", "Failed to register flag update listener which may lead to stale flags.", e3);
                    return;
                }
            case 28:
                try {
                    leg.o0((cj5) this.t);
                    return;
                } catch (Exception e4) {
                    if (Log.isLoggable("StorageInfoHandler", 3)) {
                        Log.d("StorageInfoHandler", "Failed to get storage info from GMS", e4);
                        return;
                    }
                    return;
                }
            default:
                ((f4l) ((q70) this.t).b).r().e0(((Long) z0l.G.a(null)).longValue());
                return;
        }
    }

    public /* synthetic */ m70(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    public /* synthetic */ m70() {
        this.q = (byte) 13;
    }

    public m70(z2l z2lVar, boolean z) {
        this.q = (byte) 20;
        this.t = z2lVar;
    }

    public m70(sbl sblVar, is isVar) {
        this.q = (byte) 23;
        this.t = sblVar;
    }
}
