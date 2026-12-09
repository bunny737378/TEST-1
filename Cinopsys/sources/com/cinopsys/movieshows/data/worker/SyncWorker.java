package com.cinopsys.movieshows.data.worker;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.cinopsys.movieshows.R;
import defpackage.aha;
import defpackage.bn1;
import defpackage.ctg;
import defpackage.cug;
import defpackage.d26;
import defpackage.ds;
import defpackage.e77;
import defpackage.ef8;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.k78;
import defpackage.kp5;
import defpackage.l78;
import defpackage.la3;
import defpackage.leg;
import defpackage.ln3;
import defpackage.lp6;
import defpackage.n78;
import defpackage.pug;
import defpackage.qp3;
import defpackage.vug;
import defpackage.wmg;
import defpackage.wv0;
import defpackage.zug;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SyncWorker extends CoroutineWorker {
    public static final ef8 i = new ef8("SyncWorker");
    public static final List j = bn1.O("trakt_sync_once", "trakt_sync_once_delayed", "trakt_sync_periodic");
    public final wv0 g;
    public final pug h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SyncWorker(wv0 wv0Var, Context context, WorkerParameters workerParameters, pug pugVar) {
        super(context, workerParameters);
        wv0Var.getClass();
        context.getClass();
        workerParameters.getClass();
        pugVar.getClass();
        this.g = wv0Var;
        this.h = pugVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // androidx.work.CoroutineWorker
    public final Object c(ja3 ja3Var) {
        vug vugVar;
        WorkerParameters workerParameters = this.b;
        ln3 ln3Var = workerParameters.b;
        if (ja3Var instanceof vug) {
            vugVar = (vug) ja3Var;
            int i2 = vugVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vugVar.x = i2 - Integer.MIN_VALUE;
            } else {
                vugVar = new vug(this, (la3) ja3Var);
            }
        } else {
            vugVar = new vug(this, (la3) ja3Var);
        }
        Object objC = vugVar.v;
        int i3 = vugVar.x;
        ja3 ja3Var2 = null;
        if (i3 == 0) {
            d26.N(objC);
            cug cugVar = new cug(ln3Var.a("user_initiated"), ln3Var.a("initial_sync"), ln3Var.a("force"), ln3Var.a("defer_on_lock"));
            int i4 = workerParameters.d;
            lp6 lp6Var = new lp6((byte) 3, ja3Var2, cugVar, this);
            vugVar.x = 1;
            objC = this.h.c(cugVar, i4, lp6Var, vugVar);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objC);
        }
        int iOrdinal = ((wmg) objC).ordinal();
        if (iOrdinal == 0) {
            return n78.a();
        }
        if (iOrdinal == 1) {
            return new l78();
        }
        if (iOrdinal == 2) {
            return new k78();
        }
        qp3.c();
        return null;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object e(ja3 ja3Var) {
        return g(null);
    }

    public final kp5 g(ctg ctgVar) {
        String string;
        int i2;
        wv0 wv0Var = this.g;
        Context context = this.a;
        String strM = e77.m(context, wv0Var);
        if (ctgVar == null) {
            string = context.getString(R.string.notification_syncing_desc);
        } else {
            int i3 = ctgVar.e;
            StringBuilder sb = new StringBuilder();
            sb.append(context.getString(e77.x(ctgVar.a)));
            if (i3 > 0) {
                sb.append(" · ");
                sb.append(context.getString(R.string.sync_items_progress, Integer.valueOf(ctgVar.d), Integer.valueOf(i3)));
            }
            string = sb.toString();
        }
        string.getClass();
        aha ahaVar = new aha(context, "trakt_sync_channel");
        ahaVar.e = aha.b(context.getString(R.string.notification_syncing_title, strM));
        ahaVar.f = aha.b(string);
        ahaVar.u.icon = R.drawable.app_icon_notification;
        ahaVar.c(2);
        ahaVar.i = -1;
        if (ctgVar == null || (i2 = ctgVar.e) <= 0) {
            ahaVar.m = 0;
            ahaVar.n = 0;
            ahaVar.o = true;
        } else {
            int i4 = ctgVar.d;
            ahaVar.m = i2;
            ahaVar.n = i4;
            ahaVar.o = false;
        }
        Notification notificationA = ahaVar.a();
        notificationA.getClass();
        return Build.VERSION.SDK_INT >= 29 ? new kp5(1001, notificationA, 1) : new kp5(1001, notificationA, 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(la3 la3Var) throws Throwable {
        zug zugVar;
        if (la3Var instanceof zug) {
            zugVar = (zug) la3Var;
            int i2 = zugVar.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zugVar.x = i2 - Integer.MIN_VALUE;
            } else {
                zugVar = new zug(this, la3Var);
            }
        } else {
            zugVar = new zug(this, la3Var);
        }
        Object obj = zugVar.v;
        int i3 = zugVar.x;
        boolean z = true;
        try {
            if (i3 == 0) {
                d26.N(obj);
                kp5 kp5VarG = g(null);
                zugVar.x = 1;
                Object objF = f(kp5VarG, zugVar);
                Object obj2 = jc3.q;
                if (objF == obj2) {
                    return obj2;
                }
            } else {
                if (i3 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
        } catch (ForegroundServiceStartNotAllowedException unused) {
            z = false;
            leg.X0(i.a, null, "Cannot start foreground service from background, continuing without notification", false);
        }
        return Boolean.valueOf(z);
    }
}
