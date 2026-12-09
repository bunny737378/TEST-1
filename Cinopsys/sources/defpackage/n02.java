package defpackage;

import android.animation.ValueAnimator;
import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class n02 implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public n02(u8l u8lVar, AtomicReference atomicReference, String str, String str2) {
        this.q = (byte) 5;
        this.t = atomicReference;
        this.u = str;
        this.v = str2;
        Objects.requireNonNull(u8lVar);
        this.w = u8lVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        int i;
        xal xalVar;
        int i2 = 1;
        byte[] bArrG = null;
        byte b = 0;
        switch (this.q) {
            case 0:
                p02 p02Var = (p02) ((vjk) this.w).q;
                zj9 zj9Var = (zj9) this.u;
                o02 o02Var = (o02) this.t;
                if (o02Var != null) {
                    p02Var.R = true;
                    o02Var.b.d(false);
                    p02Var.R = false;
                }
                if (zj9Var.isEnabled() && zj9Var.hasSubMenu()) {
                    ((uj9) this.v).r(zj9Var, null, 4);
                    return;
                }
                return;
            case 1:
                i9k.h((View) this.t, (n9k) this.u, (j27) this.v);
                ((ValueAnimator) this.w).start();
                return;
            case 2:
                eal ealVarO = ((AppMeasurementDynamiteService) this.w).f.o();
                pvk pvkVar = (pvk) this.t;
                itk itkVar = (itk) this.u;
                String str = (String) this.v;
                ealVarO.P();
                ealVarO.a0();
                f4l f4lVar = (f4l) ealVarO.q;
                gcl gclVar = f4lVar.A;
                f4l.k(gclVar);
                if (e36.b.b(((f4l) gclVar.q).q, 12451000) == 0) {
                    ealVarO.o0(new n02(ealVarO, itkVar, str, pvkVar, (byte) 7));
                    return;
                }
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.A.a("Not bundling data. Service unavailable or out of date");
                gcl gclVar2 = f4lVar.A;
                f4l.k(gclVar2);
                gclVar2.S0(pvkVar, new byte[0]);
                return;
            case 3:
                w5l w5lVar = (w5l) this.t;
                String str2 = (String) this.u;
                yal yalVar = (yal) this.v;
                n1l n1lVar = (n1l) this.w;
                sbl sblVar = w5lVar.f;
                sblVar.X();
                sblVar.g().P();
                sblVar.n0();
                if (sblVar.g0().j0(str2, z0l.M)) {
                    sblVar.g().j0(new pbl(sblVar, str2, b));
                }
                wzk wzkVar = sblVar.u;
                sbl.W(wzkVar);
                List<wbl> listJ0 = wzkVar.j0(str2, yalVar, ((Integer) z0l.C.a(null)).intValue());
                ArrayList arrayList = new ArrayList();
                for (wbl wblVar : listJ0) {
                    String str3 = wblVar.d;
                    long j = wblVar.i;
                    long j2 = wblVar.a;
                    if (sblVar.t(str2, str3)) {
                        int i3 = wblVar.j;
                        try {
                            if (i3 <= 0) {
                                i = i2;
                            } else {
                                int iIntValue = ((Integer) z0l.A.a(null)).intValue();
                                if (iIntValue <= 0 || i3 <= iIntValue) {
                                    long jLongValue = ((Long) z0l.y.a(null)).longValue();
                                    i = i2;
                                    long jLongValue2 = ((Long) z0l.z.a(null)).longValue();
                                    int i4 = i;
                                    while (true) {
                                        if (i4 < i3) {
                                            jLongValue <<= i;
                                            if (jLongValue < jLongValue2 && jLongValue >= 0) {
                                                i4++;
                                            }
                                        } else {
                                            jLongValue2 = jLongValue;
                                        }
                                    }
                                    sblVar.e().getClass();
                                    if (System.currentTimeMillis() >= j + jLongValue2) {
                                    }
                                    i2 = i;
                                } else {
                                    i = i2;
                                }
                                sblVar.d().F.d("[sgtm] batch skipped waiting for next retry. appId, rowId, lastUploadMillis", str2, Long.valueOf(j2), Long.valueOf(j));
                                i2 = i;
                            }
                            e7l e7lVar = (e7l) ybl.L0(g7l.A(), xalVar.t);
                            for (int i5 = 0; i5 < ((g7l) e7lVar.t).u(); i5++) {
                                i7l i7lVar = (i7l) ((g7l) e7lVar.t).v(i5).k();
                                sblVar.e().getClass();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                i7lVar.c();
                                ((k7l) i7lVar.t).k0(jCurrentTimeMillis);
                                e7lVar.c();
                                ((g7l) e7lVar.t).C(i5, (k7l) i7lVar.e());
                            }
                            xalVar.t = ((g7l) e7lVar.e()).a();
                            if (Log.isLoggable(sblVar.d().f0(), 2)) {
                                ybl yblVar = sblVar.y;
                                sbl.W(yblVar);
                                xalVar.y = yblVar.B0((g7l) e7lVar.e());
                            }
                            arrayList.add(xalVar);
                        } catch (vok unused) {
                            sblVar.d().A.b("Failed to parse queued batch. appId", str2);
                        }
                        Bundle bundle = new Bundle();
                        for (Map.Entry entry : wblVar.e.entrySet()) {
                            bundle.putString((String) entry.getKey(), (String) entry.getValue());
                        }
                        xalVar = new xal(wblVar.a, wblVar.c.a(), wblVar.d, bundle, wblVar.f.q, wblVar.h, "");
                        i2 = i;
                    } else {
                        sblVar.d().F.d("[sgtm] batch skipped due to destination in backoff. appId, rowId, url", str2, Long.valueOf(j2), wblVar.d);
                    }
                }
                try {
                    n1lVar.B(new abl(arrayList));
                    sblVar.d().F.c(str2, Integer.valueOf(arrayList.size()), "[sgtm] Sending queued upload batches to client. appId, count");
                    return;
                } catch (RemoteException e) {
                    sblVar.d().x.c(str2, e, "[sgtm] Failed to return upload batches for app");
                    return;
                }
            case 4:
                w5l w5lVar2 = (w5l) this.t;
                Bundle bundle2 = (Bundle) this.u;
                String str4 = (String) this.v;
                vel velVar = (vel) this.w;
                boolean zIsEmpty = bundle2.isEmpty();
                sbl sblVar2 = w5lVar2.f;
                if (zIsEmpty) {
                    wzk wzkVar2 = sblVar2.u;
                    sbl.W(wzkVar2);
                    wzkVar2.P();
                    wzkVar2.b0();
                    try {
                        wzkVar2.S0().execSQL("delete from default_event_params where app_id=?", new String[]{str4});
                        return;
                    } catch (SQLiteException e2) {
                        k2l k2lVar2 = ((f4l) wzkVar2.q).x;
                        f4l.m(k2lVar2);
                        k2lVar2.x.b("Error clearing default event params", e2);
                        return;
                    }
                }
                wzk wzkVar3 = sblVar2.u;
                sbl.W(wzkVar3);
                f4l f4lVar2 = (f4l) wzkVar3.q;
                wzkVar3.P();
                wzkVar3.b0();
                rsk rskVar = new rsk((f4l) wzkVar3.q, "", str4, "dep", 0L, 0L, 0L, bundle2);
                ybl yblVar2 = wzkVar3.t.y;
                sbl.W(yblVar2);
                byte[] bArrA = yblVar2.z0(rskVar).a();
                k2l k2lVar3 = f4lVar2.x;
                f4l.m(k2lVar3);
                k2lVar3.F.c(str4, Integer.valueOf(bArrA.length), "Saving default event parameters, appId, data size");
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", str4);
                contentValues.put("parameters", bArrA);
                try {
                    if (wzkVar3.S0().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                        f4l.m(k2lVar3);
                        k2lVar3.x.b("Failed to insert default event parameters (got -1). appId", k2l.d0(str4));
                    }
                } catch (SQLiteException e3) {
                    f4l.m(k2lVar3);
                    k2lVar3.x.c(k2l.d0(str4), e3, "Error storing default event parameters. appId");
                }
                wzk wzkVar4 = sblVar2.u;
                sbl.W(wzkVar4);
                long j3 = velVar.V;
                try {
                    if (wzkVar4.v0("select count(*) from raw_events where app_id=? and timestamp >= ? and name not like '!_%' escape '!' limit 1;", new String[]{str4, String.valueOf(j3)}, 0L) > 0 || wzkVar4.v0("select count(*) from raw_events where app_id=? and timestamp >= ? and name like '!_%' escape '!' limit 1;", new String[]{str4, String.valueOf(j3)}, 0L) <= 0) {
                        return;
                    }
                    wzk wzkVar5 = sblVar2.u;
                    sbl.W(wzkVar5);
                    wzkVar5.H0(str4, Long.valueOf(j3), null, bundle2);
                    return;
                } catch (SQLiteException e4) {
                    k2l k2lVar4 = ((f4l) wzkVar4.q).x;
                    f4l.m(k2lVar4);
                    k2lVar4.x.b("Error checking backfill conditions", e4);
                    return;
                }
            case 5:
                String str5 = (String) this.u;
                String str6 = (String) this.v;
                eal ealVarO2 = ((f4l) ((u8l) this.w).q).o();
                AtomicReference atomicReference = (AtomicReference) this.t;
                ealVarO2.P();
                ealVarO2.a0();
                ealVarO2.o0(new w9l(ealVarO2, atomicReference, str5, str6, ealVarO2.q0(false)));
                return;
            case 6:
                eal ealVarO3 = ((AppMeasurementDynamiteService) this.w).f.o();
                pvk pvkVar2 = (pvk) this.t;
                String str7 = (String) this.u;
                String str8 = (String) this.v;
                ealVarO3.P();
                ealVarO3.a0();
                ealVarO3.o0(new w9l(ealVarO3, str7, str8, ealVarO3.q0(false), pvkVar2));
                return;
            case 7:
                pvk pvkVar3 = (pvk) this.v;
                eal ealVar = (eal) this.w;
                f4l f4lVar3 = (f4l) ealVar.q;
                try {
                    try {
                        f1l f1lVar = ealVar.v;
                        if (f1lVar != null) {
                            bArrG = f1lVar.G((String) this.u, (itk) this.t);
                            ealVar.n0();
                            return;
                        } else {
                            k2l k2lVar5 = f4lVar3.x;
                            f4l.m(k2lVar5);
                            k2lVar5.x.a("Discarding data. Failed to send event to service to bundle");
                            return;
                        }
                    } catch (RemoteException e5) {
                        k2l k2lVar6 = f4lVar3.x;
                        f4l.m(k2lVar6);
                        k2lVar6.x.b("Failed to send event to the service to bundle", e5);
                    }
                } finally {
                    gcl gclVar3 = f4lVar3.A;
                    f4l.k(gclVar3);
                    gclVar3.S0(pvkVar3, null);
                }
                break;
            case 8:
                eal ealVar2 = (eal) this.t;
                AtomicReference atomicReference2 = (AtomicReference) this.u;
                vel velVar2 = (vel) this.v;
                yal yalVar2 = (yal) this.w;
                synchronized (atomicReference2) {
                    try {
                        f1l f1lVar2 = ealVar2.v;
                        if (f1lVar2 != null) {
                            f1lVar2.o(velVar2, yalVar2, new h9l(ealVar2, atomicReference2));
                            ealVar2.n0();
                            return;
                        } else {
                            k2l k2lVar7 = ((f4l) ealVar2.q).x;
                            f4l.m(k2lVar7);
                            k2lVar7.x.a("[sgtm] Failed to get upload batches; not connected to service");
                            return;
                        }
                    } catch (RemoteException e6) {
                        k2l k2lVar8 = ((f4l) ealVar2.q).x;
                        f4l.m(k2lVar8);
                        k2lVar8.x.b("[sgtm] Failed to get upload batches; remote exception", e6);
                        atomicReference2.notifyAll();
                    }
                }
                break;
            case 9:
                dce dceVar = (dce) this.t;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.u;
                Context context = (Context) this.v;
                dal dalVar = (dal) this.w;
                if ((dceVar.q instanceof x0) && atomicBoolean.compareAndSet(false, true)) {
                    try {
                        context.unregisterReceiver(dalVar);
                        return;
                    } catch (IllegalArgumentException e7) {
                        Log.w("DirectBootUtils", "Failed to unregister receiver", e7);
                        return;
                    }
                }
                return;
            default:
                sbl sblVar3 = (sbl) ((vmb) this.w).t;
                h0l h0lVar = sblVar3.g0().j0(null, z0l.S0) ? sblVar3.C : h0l.s;
                gcl gclVarM0 = sblVar3.m0();
                String str9 = (String) this.t;
                String str10 = (String) this.u;
                Bundle bundle3 = (Bundle) this.v;
                sblVar3.e().getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                sblVar3.e().getClass();
                itk itkVarJ0 = gclVarM0.J0(str9, str10, bundle3, "auto", jCurrentTimeMillis2, SystemClock.elapsedRealtime(), false, h0lVar);
                ual.p(itkVarJ0);
                sblVar3.f(str9, itkVarJ0);
                return;
        }
    }

    public /* synthetic */ n02(Object obj, Object obj2, Object obj3, Object obj4, boolean z, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
    }

    public /* synthetic */ n02(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.w = obj;
        this.t = obj2;
        this.u = obj3;
        this.v = obj4;
    }
}
