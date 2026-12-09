package com.cinopsys.movieshows.data.worker;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.cinopsys.movieshows.R;
import defpackage.aha;
import defpackage.d26;
import defpackage.dp9;
import defpackage.ds;
import defpackage.e77;
import defpackage.ef8;
import defpackage.en9;
import defpackage.hn9;
import defpackage.ip9;
import defpackage.ja3;
import defpackage.jc3;
import defpackage.jp9;
import defpackage.kp5;
import defpackage.l78;
import defpackage.la3;
import defpackage.leg;
import defpackage.ln3;
import defpackage.n78;
import defpackage.nq6;
import defpackage.woi;
import defpackage.wv0;
import defpackage.xp9;
import defpackage.yp9;
import defpackage.zp9;

/* JADX INFO: loaded from: classes.dex */
public final class MirrorWorker extends CoroutineWorker {
    public static final ef8 i = new ef8("MirrorWorker");
    public final hn9 g;
    public final ip9 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MirrorWorker(Context context, WorkerParameters workerParameters, hn9 hn9Var, ip9 ip9Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        hn9Var.getClass();
        ip9Var.getClass();
        this.g = hn9Var;
        this.h = ip9Var;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // androidx.work.CoroutineWorker
    public final Object c(ja3 ja3Var) {
        xp9 xp9Var;
        WorkerParameters workerParameters = this.b;
        ln3 ln3Var = workerParameters.b;
        if (ja3Var instanceof xp9) {
            xp9Var = (xp9) ja3Var;
            int i2 = xp9Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xp9Var.x = i2 - Integer.MIN_VALUE;
            } else {
                xp9Var = new xp9(this, (la3) ja3Var);
            }
        } else {
            xp9Var = new xp9(this, (la3) ja3Var);
        }
        xp9 xp9Var2 = xp9Var;
        Object objC = xp9Var2.v;
        int i3 = xp9Var2.x;
        ja3 ja3Var2 = null;
        if (i3 == 0) {
            d26.N(objC);
            String strB = ln3Var.b("key");
            String strB2 = ln3Var.b("version");
            if (strB == null || strB2 == null) {
                return n78.a();
            }
            int i4 = workerParameters.d;
            nq6 nq6Var = new nq6(this, ja3Var2, (byte) 15);
            xp9Var2.x = 1;
            objC = this.h.c(strB, strB2, i4, nq6Var, xp9Var2);
            Object obj = jc3.q;
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i3 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objC);
        }
        return ((jp9) objC) == jp9.t ? new l78() : n78.a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object e(ja3 ja3Var) {
        yp9 yp9Var;
        if (ja3Var instanceof yp9) {
            yp9Var = (yp9) ja3Var;
            int i2 = yp9Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yp9Var.x = i2 - Integer.MIN_VALUE;
            } else {
                yp9Var = new yp9(this, (la3) ja3Var);
            }
        } else {
            yp9Var = new yp9(this, (la3) ja3Var);
        }
        Object objG = yp9Var.v;
        int i3 = yp9Var.x;
        wv0 wv0VarI = null;
        byte b = 1;
        if (i3 == 0) {
            d26.N(objG);
            String strB = this.b.b.b("key");
            if (strB != null) {
                yp9Var.x = 1;
                hn9 hn9Var = this.g;
                hn9Var.getClass();
                objG = hn9Var.g(new en9(hn9Var, strB, b), yp9Var);
                jc3 jc3Var = jc3.q;
                if (objG == jc3Var) {
                    return jc3Var;
                }
            }
            return g(wv0VarI);
        }
        if (i3 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objG);
        dp9 dp9Var = (dp9) objG;
        if (dp9Var != null) {
            wv0VarI = dp9Var.i();
        }
        return g(wv0VarI);
    }

    public final kp5 g(wv0 wv0Var) {
        Context context = this.a;
        aha ahaVar = new aha(context, "trakt_sync_channel");
        String strM = wv0Var != null ? e77.m(context, wv0Var) : null;
        if (strM == null) {
            strM = "";
        }
        ahaVar.e = aha.b(context.getString(R.string.notification_syncing_title, strM));
        ahaVar.f = aha.b(context.getString(R.string.notification_syncing_desc));
        ahaVar.u.icon = R.drawable.app_icon_notification;
        ahaVar.c(2);
        ahaVar.i = -1;
        ahaVar.m = 0;
        ahaVar.n = 0;
        ahaVar.o = true;
        Notification notificationA = ahaVar.a();
        notificationA.getClass();
        int iOrdinal = (wv0Var != null ? wv0Var.ordinal() : 0) + 1100;
        return Build.VERSION.SDK_INT >= 29 ? new kp5(iOrdinal, notificationA, 1) : new kp5(iOrdinal, notificationA, 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(wv0 wv0Var, la3 la3Var) throws Throwable {
        zp9 zp9Var;
        if (la3Var instanceof zp9) {
            zp9Var = (zp9) la3Var;
            int i2 = zp9Var.x;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zp9Var.x = i2 - Integer.MIN_VALUE;
            } else {
                zp9Var = new zp9(this, la3Var);
            }
        } else {
            zp9Var = new zp9(this, la3Var);
        }
        Object obj = zp9Var.v;
        int i3 = zp9Var.x;
        try {
            if (i3 == 0) {
                d26.N(obj);
                kp5 kp5VarG = g(wv0Var);
                zp9Var.x = 1;
                Object objF = f(kp5VarG, zp9Var);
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
            leg.X0(i.a, null, "Cannot start foreground service from background, continuing without notification", false);
        }
        return woi.a;
    }
}
