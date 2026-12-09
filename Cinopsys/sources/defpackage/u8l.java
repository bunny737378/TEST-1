package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import java.io.Serializable;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class u8l extends bzk {
    public pq0 A;
    public lzk B;
    public final AtomicLong C;
    public long D;
    public final j6l E;
    public boolean F;
    public a0l G;
    public n8l H;
    public s0l I;
    public volatile ExecutorService J;
    public final AtomicBoolean K;
    public final mxi L;
    public eb2 u;
    public iik v;
    public final CopyOnWriteArraySet w;
    public boolean x;
    public final AtomicReference y;
    public final Object z;

    public u8l(f4l f4lVar) {
        super(f4lVar);
        this.w = new CopyOnWriteArraySet();
        this.z = new Object();
        this.F = true;
        this.K = new AtomicBoolean(false);
        this.L = new mxi((Object) this, (byte) 5);
        this.y = new AtomicReference();
        this.B = lzk.c;
        this.D = -1L;
        this.C = new AtomicLong(0L);
        this.E = new j6l(f4lVar);
    }

    public final pq0 A0() {
        pq0 pq0Var;
        synchronized (this) {
            pq0Var = this.A;
            if (pq0Var == null) {
                pq0Var = new pq0(this);
                this.A = pq0Var;
            }
        }
        return pq0Var;
    }

    public final void B0(String str, long j) {
        P();
        if (((f4l) this.q).v.j0(null, z0l.S0)) {
            pq0 pq0VarA0 = A0();
            pq0VarA0.m(str, j);
            pq0VarA0.l();
        }
    }

    public final void C0() {
        f4l f4lVar = (f4l) this.q;
        if (!(f4lVar.q.getApplicationContext() instanceof Application) || this.u == null) {
            return;
        }
        ((Application) f4lVar.q.getApplicationContext()).unregisterActivityLifecycleCallbacks(this.u);
    }

    public final void D0(Bundle bundle, int i, long j) {
        Object obj;
        izk izkVar;
        String string;
        f4l f4lVar = (f4l) this.q;
        a0();
        lzk lzkVar = lzk.c;
        kzk[] kzkVarArr = jzk.STORAGE.q;
        int length = kzkVarArr.length;
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= length) {
                break;
            }
            String str = kzkVarArr[i2].q;
            if (bundle.containsKey(str) && (string = bundle.getString(str)) != null) {
                if (string.equals("granted")) {
                    obj = Boolean.TRUE;
                } else if (string.equals("denied")) {
                    obj = Boolean.FALSE;
                }
                if (obj == null) {
                    obj = string;
                    break;
                }
            }
            i2++;
        }
        if (obj != null) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.C.b("Ignoring invalid consent setting", obj);
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.C.a("Valid consent values are 'granted', 'denied'");
        }
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        boolean zG0 = n0lVar.g0();
        lzk lzkVarB = lzk.b(i, bundle);
        Iterator it = lzkVarB.a.values().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            izkVar = izk.t;
            if (!zHasNext) {
                break;
            } else if (((izk) it.next()) != izkVar) {
                e0(lzkVarB, zG0);
                break;
            }
        }
        hzk hzkVarC = hzk.c(i, bundle);
        Iterator it2 = hzkVarC.e.values().iterator();
        while (it2.hasNext()) {
            if (((izk) it2.next()) != izkVar) {
                d0(hzkVarC, zG0);
                break;
            }
        }
        Boolean boolD = hzk.d(bundle);
        if (boolD != null) {
            String str2 = i == -30 ? "tcf" : "app";
            if (zG0) {
                o0(j, boolD.toString(), str2, "allow_personalized_ads");
            } else {
                n0(str2, "allow_personalized_ads", boolD.toString(), false, j);
            }
        }
    }

    @Override // defpackage.bzk
    public final boolean c0() {
        return false;
    }

    public final void d0(hzk hzkVar, boolean z) {
        zwk zwkVar = new zwk(this, hzkVar, false, (byte) 20);
        if (z) {
            P();
            zwkVar.run();
        } else {
            n0l n0lVar = ((f4l) this.q).y;
            f4l.m(n0lVar);
            n0lVar.j0(zwkVar);
        }
    }

    public final void e0(lzk lzkVar, boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        lzk lzkVar2;
        a0();
        int i = lzkVar.b;
        if (i != -10) {
            izk izkVar = (izk) lzkVar.a.get(kzk.t);
            if (izkVar == null) {
                izkVar = izk.t;
            }
            izk izkVar2 = izk.t;
            if (izkVar == izkVar2) {
                izk izkVar3 = (izk) lzkVar.a.get(kzk.u);
                if (izkVar3 == null) {
                    izkVar3 = izkVar2;
                }
                if (izkVar3 == izkVar2) {
                    k2l k2lVar = ((f4l) this.q).x;
                    f4l.m(k2lVar);
                    k2lVar.C.a("Ignoring empty consent settings");
                    return;
                }
            }
        }
        synchronized (this.z) {
            z2 = false;
            if (lzk.l(i, this.B.b)) {
                lzk lzkVar3 = this.B;
                EnumMap enumMap = lzkVar.a;
                kzk[] kzkVarArr = (kzk[]) enumMap.keySet().toArray(new kzk[0]);
                int length = kzkVarArr.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z3 = false;
                        break;
                    }
                    kzk kzkVar = kzkVarArr[i2];
                    izk izkVar4 = (izk) enumMap.get(kzkVar);
                    izk izkVar5 = (izk) lzkVar3.a.get(kzkVar);
                    izk izkVar6 = izk.v;
                    if (izkVar4 == izkVar6 && izkVar5 != izkVar6) {
                        z3 = true;
                        break;
                    }
                    i2++;
                }
                kzk kzkVar2 = kzk.u;
                if (lzkVar.i(kzkVar2) && !this.B.i(kzkVar2)) {
                    z2 = true;
                }
                lzkVar = lzkVar.k(this.B);
                this.B = lzkVar;
                z4 = z2;
                z2 = true;
            } else {
                z3 = false;
                z4 = false;
            }
            lzkVar2 = lzkVar;
        }
        if (!z2) {
            k2l k2lVar2 = ((f4l) this.q).x;
            f4l.m(k2lVar2);
            k2lVar2.D.b("Ignoring lower-priority consent settings, proposed settings", lzkVar2);
            return;
        }
        long andIncrement = this.C.getAndIncrement();
        if (z3) {
            this.y.set(null);
            y7l y7lVar = new y7l(this, lzkVar2, andIncrement, z4, (byte) 0);
            if (z) {
                P();
                y7lVar.run();
                return;
            } else {
                n0l n0lVar = ((f4l) this.q).y;
                f4l.m(n0lVar);
                n0lVar.l0(y7lVar);
                return;
            }
        }
        y7l y7lVar2 = new y7l(this, lzkVar2, andIncrement, z4, (byte) 1);
        if (z) {
            P();
            y7lVar2.run();
        } else if (i == 30 || i == -10) {
            n0l n0lVar2 = ((f4l) this.q).y;
            f4l.m(n0lVar2);
            n0lVar2.l0(y7lVar2);
        } else {
            n0l n0lVar3 = ((f4l) this.q).y;
            f4l.m(n0lVar3);
            n0lVar3.j0(y7lVar2);
        }
    }

    public final ask f0() {
        P();
        eal ealVarO = ((f4l) this.q).o();
        f4l f4lVar = (f4l) ealVarO.q;
        ealVarO.P();
        ealVarO.a0();
        f1l f1lVar = ealVarO.v;
        if (f1lVar == null) {
            ealVarO.f0();
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.E.a("Failed to get consents; not connected to service yet.");
            return null;
        }
        try {
            ask askVarI = f1lVar.i(ealVarO.q0(false));
            ealVarO.n0();
            return askVarI;
        } catch (RemoteException e) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.b("Failed to get consents; remote exception", e);
            return null;
        }
    }

    public final void g0(Runnable runnable) {
        a0();
        f4l f4lVar = (f4l) this.q;
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.F.b("[sgtm] retrieveAndUploadBatches called from", Thread.currentThread().getName());
        if (!f4lVar.v.j0(null, z0l.L)) {
            u0(runnable);
            return;
        }
        if (!this.K.compareAndSet(false, true)) {
            k2l k2lVar2 = ((f4l) this.q).x;
            f4l.m(k2lVar2);
            k2lVar2.F.b("[sgtm] Already retrieving batches, skip this call from", Thread.currentThread().getName());
            runnable.run();
            return;
        }
        try {
            ExecutorService executorServiceUnconfigurableExecutorService = this.J;
            if (executorServiceUnconfigurableExecutorService == null) {
                synchronized (this) {
                    try {
                        executorServiceUnconfigurableExecutorService = this.J;
                        if (executorServiceUnconfigurableExecutorService == null) {
                            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new o6l(this));
                            threadPoolExecutor.allowCoreThreadTimeOut(true);
                            executorServiceUnconfigurableExecutorService = Executors.unconfigurableExecutorService(threadPoolExecutor);
                            this.J = executorServiceUnconfigurableExecutorService;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            executorServiceUnconfigurableExecutorService.execute(new zwk((Object) this, (Object) runnable, (byte) 21));
        } catch (RejectedExecutionException e) {
            k2l k2lVar3 = ((f4l) this.q).x;
            f4l.m(k2lVar3);
            k2lVar3.A.b("[sgtm] Failed to schedule batch upload", e);
            this.K.set(false);
            runnable.run();
        }
    }

    public final void h0(lzk lzkVar) {
        P();
        boolean z = (lzkVar.i(kzk.u) && lzkVar.i(kzk.t)) || ((f4l) this.q).o().i0();
        f4l f4lVar = (f4l) this.q;
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        n0lVar.P();
        if (z != f4lVar.S) {
            n0l n0lVar2 = f4lVar.y;
            f4l.m(n0lVar2);
            n0lVar2.P();
            f4lVar.S = z;
            h3l h3lVar = ((f4l) this.q).w;
            f4l.k(h3lVar);
            h3lVar.P();
            Boolean boolValueOf = h3lVar.e0().contains("measurement_enabled_from_api") ? Boolean.valueOf(h3lVar.e0().getBoolean("measurement_enabled_from_api", true)) : null;
            if (!z || boolValueOf == null || boolValueOf.booleanValue()) {
                v0(Boolean.valueOf(z), false);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0054, code lost:
    
        if (r4 > 500) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        if (r6 > 500) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i0(java.lang.String r15, java.lang.String r16, android.os.Bundle r17, boolean r18, boolean r19, long r20, long r22) {
        /*
            Method dump skipped, instruction units count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8l.i0(java.lang.String, java.lang.String, android.os.Bundle, boolean, boolean, long, long):void");
    }

    public final void j0() {
        String str;
        String str2;
        i2d i2dVarB;
        k2l k2lVar;
        int i;
        mzk mzkVar;
        P();
        f4l f4lVar = (f4l) this.q;
        k2l k2lVar2 = f4lVar.x;
        f4l.m(k2lVar2);
        k2lVar2.E.a("Handle tcf update.");
        h3l h3lVar = f4lVar.w;
        f4l.k(h3lVar);
        pzk pzkVar = new pzk(h3lVar.f0());
        if (pzkVar.o) {
            i2d i2dVar = pzkVar.b;
            bnk bnkVar = bnk.t;
            cnk cnkVar = (cnk) i2dVar.get(bnkVar);
            bnk bnkVar2 = bnk.v;
            cnk cnkVar2 = (cnk) i2dVar.get(bnkVar2);
            bnk bnkVar3 = bnk.w;
            cnk cnkVar3 = (cnk) i2dVar.get(bnkVar3);
            str = "0";
            bnk bnkVar4 = bnk.x;
            cnk cnkVar4 = (cnk) i2dVar.get(bnkVar4);
            px6 px6Var = new px6(4);
            px6Var.g("Version", "2");
            str2 = "1";
            px6Var.g("VendorConsent", true != pzkVar.m ? str : str2);
            px6Var.g("VendorLegitimateInterest", true != pzkVar.n ? str : str2);
            px6Var.g("gdprApplies", pzkVar.g != 1 ? str : str2);
            px6Var.g("EnableAdvertiserConsentMode", pzkVar.f != 1 ? str : str2);
            px6Var.g("PolicyVersion", String.valueOf(pzkVar.h));
            px6Var.g("CmpSdkID", String.valueOf(pzkVar.e));
            px6Var.g("PurposeOneTreatment", pzkVar.i != 1 ? str : str2);
            px6Var.g("PublisherCC", pzkVar.j);
            cnk cnkVar5 = cnk.w;
            px6Var.g("PublisherRestrictions1", String.valueOf(cnkVar != null ? cnkVar.a() : cnkVar5.a()));
            px6Var.g("PublisherRestrictions3", String.valueOf(cnkVar2 != null ? cnkVar2.a() : cnkVar5.a()));
            px6Var.g("PublisherRestrictions4", String.valueOf(cnkVar3 != null ? cnkVar3.a() : cnkVar5.a()));
            px6Var.g("PublisherRestrictions7", String.valueOf(cnkVar4 != null ? cnkVar4.a() : cnkVar5.a()));
            px6Var.h(i2d.a(4, new Object[]{"Purpose1", pzkVar.c(bnkVar), "Purpose3", pzkVar.c(bnkVar2), "Purpose4", pzkVar.c(bnkVar3), "Purpose7", pzkVar.c(bnkVar4)}, null));
            px6Var.h(i2d.a(5, new Object[]{"AuthorizePurpose1", true != pzkVar.a(bnkVar) ? str : str2, "AuthorizePurpose3", true != pzkVar.a(bnkVar2) ? str : str2, "AuthorizePurpose4", true != pzkVar.a(bnkVar3) ? str : str2, "AuthorizePurpose7", true != pzkVar.a(bnkVar4) ? str : str2, "PurposeDiagnostics", new String(pzkVar.d)}, null));
            i2dVarB = px6Var.b(true);
        } else {
            i2dVarB = i2d.z;
            str2 = "1";
            str = "0";
        }
        mzk mzkVar2 = new mzk(i2dVarB);
        f4l.m(k2lVar2);
        h2l h2lVar = k2lVar2.F;
        h2lVar.b("Tcf preferences read", mzkVar2);
        h3lVar.P();
        String string = h3lVar.e0().getString("stored_tcf_param", "");
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(string)) {
            mzkVar = new mzk(map);
            k2lVar = k2lVar2;
            i = 0;
        } else {
            String[] strArrSplit = string.split(";");
            int length = strArrSplit.length;
            int i2 = 0;
            while (i2 < length) {
                String[] strArrSplit2 = strArrSplit[i2].split("=");
                k2l k2lVar3 = k2lVar2;
                if (strArrSplit2.length >= 2 && pzk.p.contains(strArrSplit2[0])) {
                    map.put(strArrSplit2[0], strArrSplit2[1]);
                }
                i2++;
                k2lVar2 = k2lVar3;
            }
            k2lVar = k2lVar2;
            i = 0;
            mzkVar = new mzk(map);
        }
        h3lVar.P();
        String string2 = h3lVar.e0().getString("stored_tcf_param", "");
        String strA = mzkVar2.a();
        if (strA.equals(string2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = h3lVar.e0().edit();
        editorEdit.putString("stored_tcf_param", strA);
        editorEdit.apply();
        Bundle bundleB = mzkVar2.b();
        f4l.m(k2lVar);
        h2lVar.b("Consent generated from Tcf", bundleB);
        if (bundleB != Bundle.EMPTY) {
            f4lVar.C.getClass();
            D0(bundleB, -30, System.currentTimeMillis());
        }
        Bundle bundle = new Bundle();
        HashMap map2 = mzkVar.a;
        String str3 = (map2.isEmpty() || ((String) map2.get("Version")) != null) ? str : str2;
        Bundle bundleB2 = mzkVar2.b();
        Bundle bundleB3 = mzkVar.b();
        bundle.putString("_tcfm", str3.concat((bundleB2.size() == bundleB3.size() && Objects.equals(bundleB2.getString("ad_storage"), bundleB3.getString("ad_storage")) && Objects.equals(bundleB2.getString("ad_personalization"), bundleB3.getString("ad_personalization")) && Objects.equals(bundleB2.getString("ad_user_data"), bundleB3.getString("ad_user_data"))) ? str : str2));
        HashMap map3 = mzkVar2.a;
        String str4 = (String) map3.get("PurposeDiagnostics");
        if (TextUtils.isEmpty(str4)) {
            str4 = "200000";
        }
        bundle.putString("_tcfd2", str4);
        String str5 = str2;
        StringBuilder sb = new StringBuilder(str5);
        int i3 = -1;
        try {
            String str6 = (String) map3.get("CmpSdkID");
            if (!TextUtils.isEmpty(str6)) {
                i3 = Integer.parseInt(str6);
            }
        } catch (NumberFormatException unused) {
        }
        if (i3 < 0 || i3 > 4095) {
            sb.append("00");
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i3 >> 6));
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i3 & 63));
        }
        int iC = mzkVar2.c();
        if (iC < 0 || iC > 63) {
            sb.append('0');
        } else {
            sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iC));
        }
        int i4 = true != str5.equals(map3.get("gdprApplies")) ? i : 2;
        int i5 = i4 | 4;
        if (str5.equals(map3.get("EnableAdvertiserConsentMode"))) {
            i5 = i4 | 12;
        }
        sb.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i5));
        bundle.putString("_tcfd", sb.toString());
        k0("auto", "_tcf", bundle);
    }

    public final void k0(String str, String str2, Bundle bundle) {
        P();
        f4l f4lVar = (f4l) this.q;
        f4lVar.C.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        f4lVar.C.getClass();
        l0(jCurrentTimeMillis, SystemClock.elapsedRealtime(), bundle, str, str2);
    }

    public final void l0(long j, long j2, Bundle bundle, String str, String str2) {
        P();
        boolean z = true;
        if (this.v != null && !gcl.G0(str2)) {
            z = false;
        }
        m0(str, str2, j, j2, bundle, true, z, true);
    }

    public final void m0(String str, String str2, long j, long j2, Bundle bundle, boolean z, boolean z2, boolean z3) {
        boolean z4;
        long j3;
        ArrayList arrayList;
        long j4;
        long j5;
        int length;
        boolean zG0;
        Bundle[] bundleArr;
        String str3 = str;
        ual.m(str3);
        ual.p(bundle);
        P();
        a0();
        f4l f4lVar = (f4l) this.q;
        boolean zB = f4lVar.b();
        f4l f4lVar2 = (f4l) this.q;
        if (!zB) {
            k2l k2lVar = f4lVar2.x;
            f4l.m(k2lVar);
            k2lVar.E.a("Event not sent since app measurement is disabled");
            return;
        }
        List list = f4lVar2.q().C;
        if (list != null && !list.contains(str2)) {
            f4l f4lVar3 = (f4l) this.q;
            k2l k2lVar2 = f4lVar3.x;
            f4l.m(k2lVar2);
            k2lVar2.E.c(str2, str3, "Dropping non-safelisted event. event name, origin");
            if (f4lVar3.v.j0(null, z0l.R0) && f4lVar3.v.j0(null, z0l.V0)) {
                if (!f4lVar3.v.j0(null, z0l.S0)) {
                    f4lVar2.o().s0(Collections.singletonList(new msk(1, 0L, "event_dropped_count", "not_safelisted")));
                    return;
                } else {
                    A0().i("not_safelisted");
                    A0().l();
                    return;
                }
            }
            return;
        }
        if (!this.x) {
            this.x = true;
            try {
                try {
                    (!f4lVar.t ? Class.forName("com.google.android.gms.tagmanager.TagManagerService", true, ((f4l) this.q).q.getClassLoader()) : Class.forName("com.google.android.gms.tagmanager.TagManagerService")).getDeclaredMethod("initialize", Context.class).invoke(null, ((f4l) this.q).q);
                } catch (Exception e) {
                    k2l k2lVar3 = ((f4l) this.q).x;
                    f4l.m(k2lVar3);
                    k2lVar3.A.b("Failed to invoke Tag Manager's initialize() method", e);
                }
            } catch (ClassNotFoundException unused) {
                k2l k2lVar4 = ((f4l) this.q).x;
                f4l.m(k2lVar4);
                k2lVar4.D.a("Tag Manager is not found and thus will not be used");
            }
        }
        f4l f4lVar4 = (f4l) this.q;
        if (!f4lVar4.v.j0(null, z0l.O0) && "_cmp".equals(str2) && bundle.containsKey("gclid")) {
            String string = bundle.getString("gclid");
            f4lVar4.C.getClass();
            o0(System.currentTimeMillis(), string, "auto", "_lgclid");
        }
        if (z) {
            String[] strArr = gcl.A;
            int length2 = strArr.length;
            if (!strArr[0].equals(str2)) {
                gcl gclVar = f4lVar4.A;
                f4l.k(gclVar);
                h3l h3lVar = f4lVar4.w;
                f4l.k(h3lVar);
                gclVar.p0(bundle, h3lVar.O.w());
            }
        }
        if (!z3 && !"_iap".equals(str2)) {
            f4l f4lVar5 = (f4l) this.q;
            gcl gclVar2 = f4lVar5.A;
            f4l.k(gclVar2);
            int i = 2;
            if (gclVar2.i1("event", str2)) {
                if (gclVar2.k1("event", jn4.k, jn4.l, str2)) {
                    zrk zrkVar = ((f4l) gclVar2.q).v;
                    if (gclVar2.l1(40, "event", str2)) {
                        i = 0;
                    }
                } else {
                    i = 13;
                }
            }
            if (i != 0) {
                k2l k2lVar5 = f4lVar4.x;
                f4l.m(k2lVar5);
                k2lVar5.z.b("Invalid public event name. Event will not be logged (FE)", f4lVar4.B.a(str2));
                f4l.k(f4lVar5.A);
                String strJ0 = gcl.j0(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                f4l.k(f4lVar5.A);
                gcl.t0(this.L, null, i, "_ev", strJ0, length);
                x0();
                return;
            }
        }
        f4l f4lVar6 = (f4l) this.q;
        i1l i1lVar = f4lVar6.D;
        f4l.l(i1lVar);
        v0l v0lVarG0 = i1lVar.g0(false);
        if (v0lVarG0 != null && !bundle.containsKey("_sc")) {
            v0lVarG0.d = true;
        }
        gcl.b1(v0lVarG0, bundle, z && !z3);
        boolean zEquals = "am".equals(str3);
        boolean zG1 = gcl.G0(str2);
        if (!z || this.v == null || zG1) {
            z4 = zEquals;
        } else {
            if (!zEquals) {
                k2l k2lVar6 = f4lVar4.x;
                f4l.m(k2lVar6);
                k2lVar6.E.c(f4lVar4.B.a(str2), f4lVar4.B.e(bundle), "Passing event to registered event handler (FE)");
                ual.p(this.v);
                this.v.b(str3, str2, bundle, j);
                return;
            }
            z4 = true;
        }
        f4l f4lVar7 = (f4l) this.q;
        if (f4lVar7.i()) {
            gcl gclVar3 = f4lVar4.A;
            f4l.k(gclVar3);
            int iM1 = gclVar3.m1(str2);
            if (iM1 != 0) {
                k2l k2lVar7 = f4lVar4.x;
                f4l.m(k2lVar7);
                k2lVar7.z.b("Invalid event name. Event will not be logged (FE)", f4lVar4.B.a(str2));
                f4l.k(f4lVar4.A);
                String strJ1 = gcl.j0(40, str2, true);
                length = str2 != null ? str2.length() : 0;
                f4l.k(f4lVar7.A);
                gcl.t0(this.L, null, iM1, "_ev", strJ1, length);
                x0();
                return;
            }
            List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList("_o", "_sn", "_sc", "_si"));
            zrk zrkVar2 = f4lVar4.v;
            x0l x0lVar = z0l.S0;
            h0l h0lVarA0 = zrkVar2.j0(null, x0lVar) ? A0() : h0l.s;
            gcl gclVar4 = f4lVar4.A;
            f4l.k(gclVar4);
            String str4 = "_o";
            Bundle bundleM0 = gclVar4.m0(null, str2, bundle, listUnmodifiableList, z3, h0lVarA0);
            if (f4lVar4.v.j0(null, x0lVar)) {
                A0().l();
            }
            ual.p(bundleM0);
            i1l i1lVar2 = f4lVar6.D;
            f4l.l(i1lVar2);
            if (i1lVar2.g0(false) == null || !"_ae".equals(str2)) {
                j3 = 0;
            } else {
                o1l o1lVar = f4lVar6.z;
                f4l.l(o1lVar);
                t0l t0lVar = o1lVar.x;
                ((f4l) t0lVar.q).C.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                j3 = 0;
                long j6 = jElapsedRealtime - t0lVar.u;
                t0lVar.u = jElapsedRealtime;
                if (j6 > 0) {
                    gcl gclVar5 = f4lVar4.A;
                    f4l.k(gclVar5);
                    gclVar5.O0(bundleM0, j6);
                }
            }
            if (!"auto".equals(str3) && "_ssr".equals(str2)) {
                gcl gclVar6 = f4lVar4.A;
                f4l.k(gclVar6);
                String string2 = bundleM0.getString("_ffr");
                int i2 = wcg.a;
                if (string2 == null || string2.trim().isEmpty()) {
                    string2 = null;
                } else if (string2 != null) {
                    string2 = string2.trim();
                }
                f4l f4lVar8 = (f4l) gclVar6.q;
                h3l h3lVar2 = f4lVar8.w;
                f4l.k(h3lVar2);
                if (Objects.equals(string2, h3lVar2.L.h())) {
                    k2l k2lVar8 = f4lVar8.x;
                    f4l.m(k2lVar8);
                    k2lVar8.E.a("Not logging duplicate session_start_with_rollout event");
                    return;
                } else {
                    h3l h3lVar3 = f4lVar8.w;
                    f4l.k(h3lVar3);
                    h3lVar3.L.i(string2);
                }
            } else if ("_ae".equals(str2)) {
                gcl gclVar7 = f4lVar4.A;
                f4l.k(gclVar7);
                h3l h3lVar4 = ((f4l) gclVar7.q).w;
                f4l.k(h3lVar4);
                String strH = h3lVar4.L.h();
                if (!TextUtils.isEmpty(strH)) {
                    bundleM0.putString("_ffr", strH);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(bundleM0);
            o1l o1lVar2 = f4lVar6.z;
            f4l.l(o1lVar2);
            o1lVar2.P();
            boolean z5 = o1lVar2.v;
            h3l h3lVar5 = f4lVar4.w;
            f4l.k(h3lVar5);
            if (h3lVar5.G.a() > j3) {
                h3l h3lVar6 = f4lVar4.w;
                f4l.k(h3lVar6);
                if (h3lVar6.i0(j) && z5) {
                    k2l k2lVar9 = f4lVar4.x;
                    f4l.m(k2lVar9);
                    k2lVar9.F.a("Current session is expired, remove the session number, ID, and engagement time");
                    f4lVar4.C.getClass();
                    arrayList = arrayList2;
                    j4 = j3;
                    j5 = j;
                    o0(System.currentTimeMillis(), null, "auto", "_sid");
                    f4lVar4.C.getClass();
                    o0(System.currentTimeMillis(), null, "auto", "_sno");
                    f4lVar4.C.getClass();
                    o0(System.currentTimeMillis(), null, "auto", "_se");
                    h3l h3lVar7 = f4lVar4.w;
                    f4l.k(h3lVar7);
                    h3lVar7.H.b(j4);
                } else {
                    arrayList = arrayList2;
                    j4 = j3;
                    j5 = j;
                }
            } else {
                arrayList = arrayList2;
                j4 = j3;
                j5 = j;
            }
            if (bundleM0.getLong("extend_session", j4) == 1) {
                k2l k2lVar10 = f4lVar4.x;
                f4l.m(k2lVar10);
                k2lVar10.F.a("EXTEND_SESSION param attached: initiate a new session or extend the current active session");
                o1l o1lVar3 = f4lVar7.z;
                f4l.l(o1lVar3);
                o1lVar3.w.b0(j5, j2);
            }
            ArrayList arrayList3 = new ArrayList(bundleM0.keySet());
            Collections.sort(arrayList3);
            int size = arrayList3.size();
            for (int i3 = length; i3 < size; i3++) {
                String str5 = (String) arrayList3.get(i3);
                if (str5 != null) {
                    f4l.k(f4lVar4.A);
                    Object obj = bundleM0.get(str5);
                    if (obj instanceof Bundle) {
                        bundleArr = new Bundle[]{(Bundle) obj};
                    } else if (obj instanceof Parcelable[]) {
                        Parcelable[] parcelableArr = (Parcelable[]) obj;
                        bundleArr = (Bundle[]) Arrays.copyOf(parcelableArr, parcelableArr.length, Bundle[].class);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList4 = (ArrayList) obj;
                        bundleArr = (Bundle[]) arrayList4.toArray(new Bundle[arrayList4.size()]);
                    } else {
                        bundleArr = null;
                    }
                    if (bundleArr != null) {
                        bundleM0.putParcelableArray(str5, bundleArr);
                    }
                }
            }
            int i4 = length;
            while (i4 < arrayList.size()) {
                ArrayList arrayList5 = arrayList;
                Bundle bundleI0 = (Bundle) arrayList5.get(i4);
                String str6 = i4 != 0 ? "_ep" : str2;
                String str7 = str4;
                bundleI0.putString(str7, str3);
                if (z2) {
                    gcl gclVar8 = f4lVar4.A;
                    f4l.k(gclVar8);
                    bundleI0 = gclVar8.I0(bundleI0);
                }
                Bundle bundle2 = bundleI0;
                itk itkVar = new itk(str6, new wsk(bundleI0), str3, j5, j2);
                eal ealVarO = f4lVar6.o();
                ealVarO.getClass();
                ealVarO.P();
                ealVarO.a0();
                ealVarO.m0();
                zzk zzkVarN = ((f4l) ealVarO.q).n();
                zzkVarN.getClass();
                Parcel parcelObtain = Parcel.obtain();
                itkVar.writeToParcel(parcelObtain, length);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                if (bArrMarshall.length > 131072) {
                    k2l k2lVar11 = ((f4l) zzkVarN.q).x;
                    f4l.m(k2lVar11);
                    k2lVar11.y.a("Event is too long for local database. Sending event directly to service");
                    zG0 = false;
                } else {
                    zG0 = zzkVarN.g0(0, bArrMarshall);
                }
                ealVarO.o0(new j9l(ealVarO, ealVarO.q0(true), zG0, itkVar, (byte) 1));
                if (!z4) {
                    Iterator it = this.w.iterator();
                    while (it.hasNext()) {
                        ((h6l) it.next()).a(str, str2, new Bundle(bundle2), j);
                    }
                }
                i4++;
                str3 = str;
                j5 = j;
                arrayList = arrayList5;
                str4 = str7;
                length = 0;
            }
            i1l i1lVar3 = f4lVar6.D;
            f4l.l(i1lVar3);
            if (i1lVar3.g0(false) == null || !"_ae".equals(str2)) {
                return;
            }
            o1l o1lVar4 = f4lVar6.z;
            f4l.l(o1lVar4);
            f4lVar4.C.getClass();
            o1lVar4.x.a0(SystemClock.elapsedRealtime(), true, true);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003b  */
    public final void n0(String str, String str2, Object obj, boolean z, long j) {
        int iO1;
        int length;
        f4l f4lVar = (f4l) this.q;
        if (z) {
            gcl gclVar = f4lVar.A;
            f4l.k(gclVar);
            iO1 = gclVar.o1(str2);
        } else {
            gcl gclVar2 = f4lVar.A;
            f4l.k(gclVar2);
            if (!gclVar2.i1("user property", str2)) {
                iO1 = 6;
            } else if (gclVar2.k1("user property", d26.f, null, str2)) {
                zrk zrkVar = ((f4l) gclVar2.q).v;
                if (gclVar2.l1(24, "user property", str2)) {
                    iO1 = 0;
                } else {
                    iO1 = 6;
                }
            } else {
                iO1 = 15;
            }
        }
        mxi mxiVar = this.L;
        if (iO1 != 0) {
            f4l.k(f4lVar.A);
            String strJ0 = gcl.j0(24, str2, true);
            length = str2 != null ? str2.length() : 0;
            f4l.k(f4lVar.A);
            gcl.t0(mxiVar, null, iO1, "_ev", strJ0, length);
            return;
        }
        String str3 = str == null ? "app" : str;
        if (obj == null) {
            n0l n0lVar = f4lVar.y;
            f4l.m(n0lVar);
            n0lVar.j0(new w0l(this, str3, str2, (Object) null, j));
            return;
        }
        gcl gclVar3 = f4lVar.A;
        f4l.k(gclVar3);
        int iQ0 = gclVar3.q0(str2, obj);
        if (iQ0 == 0) {
            f4l.k(gclVar3);
            Object objR0 = gclVar3.r0(str2, obj);
            if (objR0 != null) {
                n0l n0lVar2 = f4lVar.y;
                f4l.m(n0lVar2);
                n0lVar2.j0(new w0l(this, str3, str2, objR0, j));
                return;
            }
            return;
        }
        if ("_id".equals(str2) && f4lVar.v.j0(null, z0l.i1)) {
            n0l n0lVar3 = f4lVar.y;
            f4l.m(n0lVar3);
            n0lVar3.j0(new s6l(this, (byte) 2));
        }
        f4l.k(gclVar3);
        String strJ1 = gcl.j0(24, str2, true);
        length = ((obj instanceof String) || (obj instanceof CharSequence)) ? obj.toString().length() : 0;
        f4l.k(f4lVar.A);
        gcl.t0(mxiVar, null, iQ0, "_ev", strJ1, length);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x0057  */
    /* JADX WARN: Code duplicated, block: B:18:0x0064  */
    public final void o0(long j, Object obj, String str, String str2) {
        String str3;
        Object objValueOf = obj;
        f4l f4lVar = (f4l) this.q;
        ual.m(str);
        ual.m(str2);
        P();
        a0();
        if ("allow_personalized_ads".equals(str2)) {
            String str4 = "_npa";
            if (objValueOf instanceof String) {
                String str5 = (String) objValueOf;
                if (!TextUtils.isEmpty(str5)) {
                    long j2 = true != "false".equals(str5.toLowerCase(Locale.ENGLISH)) ? 0L : 1L;
                    objValueOf = Long.valueOf(j2);
                    h3l h3lVar = f4lVar.w;
                    f4l.k(h3lVar);
                    h3lVar.E.i(j2 == 1 ? "true" : "false");
                } else if (objValueOf == null) {
                    h3l h3lVar2 = f4lVar.w;
                    f4l.k(h3lVar2);
                    h3lVar2.E.i("unset");
                } else {
                    str4 = str2;
                }
            } else if (objValueOf == null) {
                h3l h3lVar3 = f4lVar.w;
                f4l.k(h3lVar3);
                h3lVar3.E.i("unset");
            } else {
                str4 = str2;
            }
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.F.c("non_personalized_ads(_npa)", objValueOf, "Setting user property(FE)");
            str3 = str4;
        } else {
            str3 = str2;
        }
        Object obj2 = objValueOf;
        if (!f4lVar.b()) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.F.a("User property not set since app measurement is disabled");
            return;
        }
        if (f4lVar.i()) {
            acl aclVar = new acl(j, obj2, str3, str);
            eal ealVarO = f4lVar.o();
            ealVarO.P();
            ealVarO.a0();
            ealVarO.m0();
            zzk zzkVarN = ((f4l) ealVarO.q).n();
            zzkVarN.getClass();
            Parcel parcelObtain = Parcel.obtain();
            boolean zG0 = false;
            aclVar.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            if (bArrMarshall.length > 131072) {
                k2l k2lVar3 = ((f4l) zzkVarN.q).x;
                f4l.m(k2lVar3);
                k2lVar3.y.a("User property too long for local database. Sending directly to service");
            } else {
                zG0 = zzkVarN.g0(1, bArrMarshall);
            }
            ealVarO.o0(new j9l(ealVarO, ealVarO.q0(true), zG0, aclVar, (byte) 0));
        }
    }

    public final void p0() {
        P();
        a0();
        f4l f4lVar = (f4l) this.q;
        if (f4lVar.i()) {
            zrk zrkVar = f4lVar.v;
            ((f4l) zrkVar.q).getClass();
            Boolean boolL0 = zrkVar.l0("google_analytics_deferred_deep_link_enabled");
            byte b = 3;
            if (boolL0 != null && boolL0.booleanValue()) {
                k2l k2lVar = f4lVar.x;
                f4l.m(k2lVar);
                k2lVar.E.a("Deferred Deep Link feature enabled.");
                n0l n0lVar = f4lVar.y;
                f4l.m(n0lVar);
                n0lVar.j0(new s6l(this, b));
            }
            eal ealVarO = f4lVar.o();
            ealVarO.P();
            ealVarO.a0();
            vel velVarQ0 = ealVarO.q0(true);
            ealVarO.m0();
            f4l f4lVar2 = (f4l) ealVarO.q;
            f4lVar2.v.j0(null, z0l.N0);
            f4lVar2.n().g0(3, new byte[0]);
            ealVarO.o0(new n9l(ealVarO, velVarQ0, (byte) 0));
            this.F = false;
            h3l h3lVar = f4lVar.w;
            f4l.k(h3lVar);
            h3lVar.P();
            String string = h3lVar.e0().getString("previous_os_version", null);
            ((f4l) h3lVar.q).p().b0();
            String str = Build.VERSION.RELEASE;
            if (!TextUtils.isEmpty(str) && !str.equals(string)) {
                SharedPreferences.Editor editorEdit = h3lVar.e0().edit();
                editorEdit.putString("previous_os_version", str);
                editorEdit.apply();
            }
            if (TextUtils.isEmpty(string)) {
                return;
            }
            f4lVar.p().b0();
            if (string.equals(str)) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("_po", string);
            k0("auto", "_ou", bundle);
        }
    }

    public final void q0(Bundle bundle, long j) {
        f4l f4lVar = (f4l) this.q;
        ual.p(bundle);
        Bundle bundle2 = new Bundle(bundle);
        if (!TextUtils.isEmpty(bundle2.getString("app_id"))) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.A.a("Package name should be null when calling setConditionalUserProperty");
        }
        bundle2.remove("app_id");
        rqh.P(bundle2, "app_id", String.class, null);
        rqh.P(bundle2, "origin", String.class, null);
        rqh.P(bundle2, "name", String.class, null);
        rqh.P(bundle2, "value", Object.class, null);
        rqh.P(bundle2, "trigger_event_name", String.class, null);
        rqh.P(bundle2, "trigger_timeout", Long.class, 0L);
        rqh.P(bundle2, "timed_out_event_name", String.class, null);
        rqh.P(bundle2, "timed_out_event_params", Bundle.class, null);
        rqh.P(bundle2, "triggered_event_name", String.class, null);
        rqh.P(bundle2, "triggered_event_params", Bundle.class, null);
        rqh.P(bundle2, "time_to_live", Long.class, 0L);
        rqh.P(bundle2, "expired_event_name", String.class, null);
        rqh.P(bundle2, "expired_event_params", Bundle.class, null);
        ual.m(bundle2.getString("name"));
        ual.m(bundle2.getString("origin"));
        ual.p(bundle2.get("value"));
        bundle2.putLong("creation_timestamp", j);
        String string = bundle2.getString("name");
        Object obj = bundle2.get("value");
        gcl gclVar = f4lVar.A;
        r1l r1lVar = f4lVar.B;
        k2l k2lVar2 = f4lVar.x;
        f4l.k(gclVar);
        if (gclVar.o1(string) != 0) {
            f4l.m(k2lVar2);
            k2lVar2.x.b("Invalid conditional user property name", r1lVar.c(string));
            return;
        }
        f4l.k(gclVar);
        if (gclVar.q0(string, obj) != 0) {
            f4l.m(k2lVar2);
            k2lVar2.x.c(r1lVar.c(string), obj, "Invalid conditional user property value");
            return;
        }
        Object objR0 = gclVar.r0(string, obj);
        if (objR0 == null) {
            f4l.m(k2lVar2);
            k2lVar2.x.c(r1lVar.c(string), obj, "Unable to normalize conditional user property value");
            return;
        }
        rqh.N(bundle2, objR0);
        long j2 = bundle2.getLong("trigger_timeout");
        if (!TextUtils.isEmpty(bundle2.getString("trigger_event_name")) && (j2 > 15552000000L || j2 < 1)) {
            f4l.m(k2lVar2);
            k2lVar2.x.c(r1lVar.c(string), Long.valueOf(j2), "Invalid conditional user property timeout");
            return;
        }
        long j3 = bundle2.getLong("time_to_live");
        if (j3 > 15552000000L || j3 < 1) {
            f4l.m(k2lVar2);
            k2lVar2.x.c(r1lVar.c(string), Long.valueOf(j3), "Invalid conditional user property time to live");
        } else {
            n0l n0lVar = f4lVar.y;
            f4l.m(n0lVar);
            n0lVar.j0(new m7l(this, bundle2, (byte) 0));
        }
    }

    public final void r0(String str, String str2, Bundle bundle) {
        f4l f4lVar = (f4l) this.q;
        f4lVar.C.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ual.m(str);
        Bundle bundle2 = new Bundle();
        bundle2.putString("name", str);
        bundle2.putLong("creation_timestamp", jCurrentTimeMillis);
        if (str2 != null) {
            bundle2.putString("expired_event_name", str2);
            bundle2.putBundle("expired_event_params", bundle);
        }
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        n0lVar.j0(new m7l(this, bundle2, (byte) 1));
    }

    public final String s0() {
        f4l f4lVar = (f4l) this.q;
        try {
            return zsk.d0(f4lVar.q, f4lVar.H);
        } catch (IllegalStateException e) {
            k2l k2lVar = f4lVar.x;
            f4l.m(k2lVar);
            k2lVar.x.b("getGoogleAppId failed with exception", e);
            return null;
        }
    }

    public final void t0(lzk lzkVar, long j, boolean z) {
        int i = lzkVar.b;
        P();
        a0();
        f4l f4lVar = (f4l) this.q;
        h3l h3lVar = f4lVar.w;
        k2l k2lVar = f4lVar.x;
        f4l.k(h3lVar);
        lzk lzkVarG0 = h3lVar.g0();
        if (j <= this.D && lzk.l(lzkVarG0.b, i)) {
            f4l.m(k2lVar);
            k2lVar.D.b("Dropped out-of-date consent setting, proposed settings", lzkVar);
            return;
        }
        h3l h3lVar2 = f4lVar.w;
        f4l.k(h3lVar2);
        h3lVar2.P();
        if (!lzk.l(i, h3lVar2.e0().getInt("consent_source", 100))) {
            f4l.m(k2lVar);
            k2lVar.D.b("Lower precedence consent source ignored, proposed source", Integer.valueOf(i));
            return;
        }
        SharedPreferences.Editor editorEdit = h3lVar2.e0().edit();
        editorEdit.putString("consent_settings", lzkVar.g());
        editorEdit.putInt("consent_source", i);
        editorEdit.apply();
        f4l.m(k2lVar);
        k2lVar.F.b("Setting storage consent(FE)", lzkVar);
        this.D = j;
        if (f4lVar.o().k0()) {
            eal ealVarO = f4lVar.o();
            ealVarO.P();
            ealVarO.a0();
            ealVarO.o0(new z9l(ealVarO, (byte) 2));
        } else {
            eal ealVarO2 = f4lVar.o();
            ealVarO2.P();
            ealVarO2.a0();
            if (ealVarO2.i0()) {
                ealVarO2.o0(new k9l(ealVarO2, ealVarO2.q0(false)));
            }
        }
        if (z) {
            f4lVar.o().d0(new AtomicReference());
        }
    }

    public final void u0(Runnable runnable) {
        int i;
        d2l d2lVar;
        a0();
        f4l f4lVar = (f4l) this.q;
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.F.b("[sgtm] retrieveAndUploadBatchesBlocking called from", Thread.currentThread().getName());
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        if (n0lVar.g0()) {
            k2l k2lVar2 = f4lVar.x;
            f4l.m(k2lVar2);
            k2lVar2.x.a("Cannot retrieve and upload batches from analytics worker thread");
            return;
        }
        n0l n0lVar2 = f4lVar.y;
        f4l.m(n0lVar2);
        if (Thread.currentThread() == n0lVar2.v) {
            k2l k2lVar3 = f4lVar.x;
            f4l.m(k2lVar3);
            k2lVar3.x.a("Cannot retrieve and upload batches from analytics network thread");
            return;
        }
        boolean zB = dvg.b();
        k2l k2lVar4 = f4lVar.x;
        if (zB) {
            f4l.m(k2lVar4);
            k2lVar4.x.a("Cannot retrieve and upload batches from main thread");
            return;
        }
        f4l.m(k2lVar4);
        k2lVar4.F.a("[sgtm] Started client-side batch upload work.");
        boolean z = false;
        int size = 0;
        int i2 = 0;
        while (!z) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            k2l k2lVar5 = f4lVar.x;
            f4l.m(k2lVar5);
            k2lVar5.F.a("[sgtm] Getting upload batches from service (FE)");
            long jLongValue = ((Long) z0l.D.a(null)).longValue();
            AtomicReference atomicReference = new AtomicReference();
            n0l n0lVar3 = f4lVar.y;
            f4l.m(n0lVar3);
            n0lVar3.k0(atomicReference, jLongValue, "[sgtm] Getting upload batches", new j7l(this, atomicReference, (byte) 5));
            abl ablVar = (abl) atomicReference.get();
            if (f4lVar.v.j0(null, z0l.Q0) && f4lVar.v.j0(null, z0l.a1)) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                k2l k2lVar6 = f4lVar.x;
                f4l.m(k2lVar6);
                k2lVar6.F.c(Integer.valueOf(ablVar == null ? -1 : ablVar.q.size()), Long.valueOf(jElapsedRealtime2), "[sgtm] Recording batch retrieval diagnostics. batch count, duration millis");
                n0l n0lVar4 = f4lVar.y;
                f4l.m(n0lVar4);
                n0lVar4.j0(new e1l(this, jElapsedRealtime2, ablVar));
            } else {
                k2l k2lVar7 = f4lVar.x;
                f4l.m(k2lVar7);
                k2lVar7.F.a("[sgtm] Diagnostics not enabled, skipping batch retrieval diagnostics recording");
            }
            if (ablVar == null) {
                break;
            }
            ArrayList arrayList = ablVar.q;
            if (arrayList.isEmpty()) {
                break;
            }
            k2l k2lVar8 = f4lVar.x;
            f4l.m(k2lVar8);
            k2lVar8.F.b("[sgtm] Retrieved upload batches. count", Integer.valueOf(arrayList.size()));
            size += arrayList.size();
            int size2 = arrayList.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    z = false;
                    break;
                }
                int i4 = i3 + 1;
                xal xalVar = (xal) arrayList.get(i3);
                try {
                    URL url = new URI(xalVar.u).toURL();
                    AtomicReference atomicReference2 = new AtomicReference();
                    p1l p1lVarQ = ((f4l) this.q).q();
                    p1lVarQ.a0();
                    ual.p(p1lVarQ.y);
                    String str = p1lVarQ.y;
                    f4l f4lVar2 = (f4l) this.q;
                    k2l k2lVar9 = f4lVar2.x;
                    f4l.m(k2lVar9);
                    h2l h2lVar = k2lVar9.F;
                    i = size;
                    Long lValueOf = Long.valueOf(xalVar.q);
                    h2lVar.d("[sgtm] Uploading data from app. row_id, url, uncompressed size", lValueOf, xalVar.u, Integer.valueOf(xalVar.t.length));
                    if (!TextUtils.isEmpty(xalVar.y)) {
                        k2l k2lVar10 = f4lVar2.x;
                        f4l.m(k2lVar10);
                        k2lVar10.F.c(lValueOf, xalVar.y, "[sgtm] Uploading data from app. row_id");
                    }
                    HashMap map = new HashMap();
                    Bundle bundle = xalVar.v;
                    for (String str2 : bundle.keySet()) {
                        String string = bundle.getString(str2);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(str2, string);
                        }
                    }
                    d9l d9lVar = f4lVar2.G;
                    f4l.m(d9lVar);
                    byte[] bArr = xalVar.t;
                    qzk qzkVar = new qzk((Object) this, (Serializable) atomicReference2, (Object) xalVar, (byte) 2);
                    d9lVar.b0();
                    ual.p(url);
                    ual.p(bArr);
                    n0l n0lVar5 = ((f4l) d9lVar.q).y;
                    f4l.m(n0lVar5);
                    n0lVar5.m0(new s2l(d9lVar, str, url, bArr, map, qzkVar));
                    try {
                        gcl gclVar = f4lVar2.A;
                        f4l.k(gclVar);
                        f4l f4lVar3 = (f4l) gclVar.q;
                        f4lVar3.C.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis() + 60000;
                        synchronized (atomicReference2) {
                            for (long jCurrentTimeMillis2 = 60000; atomicReference2.get() == null && jCurrentTimeMillis2 > 0; jCurrentTimeMillis2 = jCurrentTimeMillis - System.currentTimeMillis()) {
                                try {
                                    atomicReference2.wait(jCurrentTimeMillis2);
                                    f4lVar3.C.getClass();
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    } catch (InterruptedException unused) {
                        k2l k2lVar11 = ((f4l) this.q).x;
                        f4l.m(k2lVar11);
                        k2lVar11.A.a("[sgtm] Interrupted waiting for uploading batch");
                    }
                    d2lVar = atomicReference2.get() == null ? d2l.t : (d2l) atomicReference2.get();
                } catch (MalformedURLException | URISyntaxException e) {
                    i = size;
                    k2l k2lVar12 = ((f4l) this.q).x;
                    f4l.m(k2lVar12);
                    k2lVar12.x.d("[sgtm] Bad upload url for row_id", xalVar.u, Long.valueOf(xalVar.q), e);
                    d2lVar = d2l.v;
                }
                if (d2lVar != d2l.u) {
                    if (d2lVar == d2l.w) {
                        z = true;
                        size = i;
                        break;
                    }
                } else {
                    i2++;
                }
                i3 = i4;
                size = i;
            }
        }
        k2l k2lVar13 = f4lVar.x;
        f4l.m(k2lVar13);
        k2lVar13.F.c(Integer.valueOf(size), Integer.valueOf(i2), "[sgtm] Completed client-side batch upload work. total, success");
        runnable.run();
    }

    public final void v0(Boolean bool, boolean z) {
        P();
        a0();
        f4l f4lVar = (f4l) this.q;
        k2l k2lVar = f4lVar.x;
        f4l.m(k2lVar);
        k2lVar.E.b("Setting app measurement enabled (FE)", bool);
        h3l h3lVar = f4lVar.w;
        f4l.k(h3lVar);
        h3lVar.P();
        SharedPreferences.Editor editorEdit = h3lVar.e0().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
        if (z) {
            h3lVar.P();
            SharedPreferences.Editor editorEdit2 = h3lVar.e0().edit();
            if (bool != null) {
                editorEdit2.putBoolean("measurement_enabled_from_api", bool.booleanValue());
            } else {
                editorEdit2.remove("measurement_enabled_from_api");
            }
            editorEdit2.apply();
        }
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        n0lVar.P();
        if (f4lVar.S || !(bool == null || bool.booleanValue())) {
            w0();
        }
    }

    public final void w0() {
        P();
        f4l f4lVar = (f4l) this.q;
        h3l h3lVar = f4lVar.w;
        k2l k2lVar = f4lVar.x;
        xe8 xe8Var = f4lVar.C;
        f4l.k(h3lVar);
        String strH = h3lVar.E.h();
        byte b = 1;
        if (strH != null) {
            if ("unset".equals(strH)) {
                xe8Var.getClass();
                o0(System.currentTimeMillis(), null, "app", "_npa");
            } else {
                Long lValueOf = Long.valueOf(true != "true".equals(strH) ? 0L : 1L);
                xe8Var.getClass();
                o0(System.currentTimeMillis(), lValueOf, "app", "_npa");
            }
        }
        if (!f4lVar.b() || !this.F) {
            f4l.m(k2lVar);
            k2lVar.E.a("Updating Scion state (FE)");
            eal ealVarO = f4lVar.o();
            ealVarO.P();
            ealVarO.a0();
            ealVarO.o0(new n9l(ealVarO, ealVarO.q0(true), b));
            return;
        }
        f4l.m(k2lVar);
        k2lVar.E.a("Recording app launch after enabling measurement for the first time (FE)");
        p0();
        o1l o1lVar = f4lVar.z;
        f4l.l(o1lVar);
        o1lVar.w.a0();
        n0l n0lVar = f4lVar.y;
        f4l.m(n0lVar);
        n0lVar.j0(new s6l(this, (byte) 0));
    }

    public final void x0() {
        f4l f4lVar = (f4l) this.q;
        zrk zrkVar = f4lVar.v;
        if (zrkVar.j0(null, z0l.R0) && zrkVar.j0(null, z0l.Z0)) {
            if (!zrkVar.j0(null, z0l.S0)) {
                f4lVar.o().s0(Collections.singletonList(new msk(1, 0L, "event_dropped_count", "invalid_event_name")));
            } else {
                A0().i("invalid_event_name");
                A0().l();
            }
        }
    }

    public final void y0(String str, Map map) {
        P();
        f4l f4lVar = (f4l) this.q;
        if (f4lVar.v.j0(null, z0l.S0)) {
            pq0 pq0VarA0 = A0();
            for (Map.Entry entry : map.entrySet()) {
                pq0VarA0.j(((Integer) entry.getValue()).intValue(), str, (String) entry.getKey());
            }
            pq0VarA0.l();
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry2 : map.entrySet()) {
            arrayList.add(new msk(((Integer) entry2.getValue()).intValue(), 0L, str, (String) entry2.getKey()));
        }
        f4lVar.o().s0(arrayList);
    }

    public final void z0(String str) {
        y0(str, Collections.singletonMap("", 1));
    }
}
