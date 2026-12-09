package com.google.firebase.perf.metrics;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.firebase.perf.session.SessionManager;
import com.google.firebase.perf.session.gauges.GaugeManager;
import defpackage.bae;
import defpackage.bc0;
import defpackage.cc0;
import defpackage.ds;
import defpackage.f33;
import defpackage.hd3;
import defpackage.hi2;
import defpackage.in3;
import defpackage.lra;
import defpackage.pbb;
import defpackage.pv;
import defpackage.qbh;
import defpackage.qhi;
import defpackage.sbb;
import defpackage.z8a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public class Trace extends cc0 implements Parcelable, bae {
    public final qhi A;
    public final hi2 B;
    public qbh C;
    public qbh D;
    public final WeakReference q;
    public final Trace t;
    public final GaugeManager u;
    public final String v;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final List y;
    public final ArrayList z;
    public static final pv E = pv.d();
    public static final Parcelable.Creator<Trace> CREATOR = new in3((byte) 8);

    public Trace(Parcel parcel, boolean z) {
        super(z ? null : bc0.a());
        this.q = new WeakReference(this);
        this.t = (Trace) parcel.readParcelable(Trace.class.getClassLoader());
        this.v = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.z = arrayList;
        parcel.readList(arrayList, Trace.class.getClassLoader());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.w = concurrentHashMap;
        this.x = new ConcurrentHashMap();
        parcel.readMap(concurrentHashMap, hd3.class.getClassLoader());
        this.C = (qbh) parcel.readParcelable(qbh.class.getClassLoader());
        this.D = (qbh) parcel.readParcelable(qbh.class.getClassLoader());
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        this.y = listSynchronizedList;
        parcel.readList(listSynchronizedList, sbb.class.getClassLoader());
        if (z) {
            this.A = null;
            this.B = null;
            this.u = null;
        } else {
            this.A = qhi.K;
            this.B = new hi2((byte) 0);
            this.u = GaugeManager.getInstance();
        }
    }

    @Override // defpackage.bae
    public final void a(sbb sbbVar) {
        if (sbbVar == null) {
            E.f("Unable to add new SessionId to the Trace. Continuing without it.");
        } else {
            if (this.C == null || b()) {
                return;
            }
            this.y.add(sbbVar);
        }
    }

    public final boolean b() {
        return this.D != null;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final void finalize() throws Throwable {
        try {
            if ((this.C != null) && !b()) {
                E.g("Trace '%s' is started but not stopped when it is destructed!", this.v);
                incrementTsnsCount(1);
            }
        } finally {
            super.finalize();
        }
    }

    public String getAttribute(String str) {
        return (String) this.x.get(str);
    }

    public Map<String, String> getAttributes() {
        return new HashMap(this.x);
    }

    public long getLongMetric(String str) {
        hd3 hd3Var = str != null ? (hd3) this.w.get(str.trim()) : null;
        if (hd3Var == null) {
            return 0L;
        }
        return hd3Var.a();
    }

    public void incrementMetric(String str, long j) {
        String strC = pbb.c(str);
        pv pvVar = E;
        if (strC != null) {
            pvVar.c("Cannot increment metric '%s'. Metric name is invalid.(%s)", str, strC);
            return;
        }
        qbh qbhVar = this.C;
        String str2 = this.v;
        if (qbhVar == null) {
            pvVar.g("Cannot increment metric '%s' for trace '%s' because it's not started", str, str2);
            return;
        }
        if (b()) {
            pvVar.g("Cannot increment metric '%s' for trace '%s' because it's been stopped", str, str2);
            return;
        }
        String strTrim = str.trim();
        ConcurrentHashMap concurrentHashMap = this.w;
        hd3 hd3Var = (hd3) concurrentHashMap.get(strTrim);
        if (hd3Var == null) {
            hd3Var = new hd3(strTrim);
            concurrentHashMap.put(strTrim, hd3Var);
        }
        hd3Var.b(j);
        if (pvVar.b) {
            StringBuilder sbU = lra.u("Incrementing metric '", str, "' to ");
            sbU.append(hd3Var.a());
            sbU.append(" on trace '");
            sbU.append(str2);
            sbU.append("'");
            pvVar.a(sbU.toString());
        }
    }

    public void putAttribute(String str, String str2) {
        boolean z;
        ConcurrentHashMap concurrentHashMap = this.x;
        pv pvVar = E;
        try {
            str = str.trim();
            str2 = str2.trim();
            boolean zB = b();
            String str3 = this.v;
            if (zB) {
                Locale locale = Locale.ENGLISH;
                ds.i(lra.p("Trace '", str3, "' has been stopped"));
            } else if (concurrentHashMap.containsKey(str) || concurrentHashMap.size() < 5) {
                pbb.b(str, str2);
            } else {
                Locale locale2 = Locale.ENGLISH;
                ds.i("Exceeds max limit of number of attributes - 5");
            }
            pvVar.b("Setting attribute '%s' to '%s' on trace '%s'", str, str2, str3);
            z = true;
        } catch (Exception e) {
            pvVar.c("Can not set attribute '%s' with value '%s' (%s)", str, str2, e.getMessage());
            z = false;
        }
        if (z) {
            concurrentHashMap.put(str, str2);
        }
    }

    public void putMetric(String str, long j) {
        String strC = pbb.c(str);
        pv pvVar = E;
        if (strC != null) {
            pvVar.c("Cannot set value for metric '%s'. Metric name is invalid.(%s)", str, strC);
            return;
        }
        qbh qbhVar = this.C;
        String str2 = this.v;
        if (qbhVar == null) {
            pvVar.g("Cannot set value for metric '%s' for trace '%s' because it's not started", str, str2);
            return;
        }
        if (b()) {
            pvVar.g("Cannot set value for metric '%s' for trace '%s' because it's been stopped", str, str2);
            return;
        }
        String strTrim = str.trim();
        ConcurrentHashMap concurrentHashMap = this.w;
        hd3 hd3Var = (hd3) concurrentHashMap.get(strTrim);
        if (hd3Var == null) {
            hd3Var = new hd3(strTrim);
            concurrentHashMap.put(strTrim, hd3Var);
        }
        hd3Var.c(j);
        pvVar.b("Setting metric '%s' to '%s' on trace '%s'", str, Long.valueOf(j), str2);
    }

    public void removeAttribute(String str) {
        if (!b()) {
            this.x.remove(str);
            return;
        }
        pv pvVar = E;
        if (pvVar.b) {
            pvVar.a.getClass();
            Log.e("FirebasePerformance", "Can't remove a attribute from a Trace that's stopped.");
        }
    }

    public void start() {
        String str;
        String str2;
        boolean zN = f33.e().n();
        pv pvVar = E;
        if (!zN) {
            pvVar.a("Trace feature is disabled.");
            return;
        }
        Pattern pattern = pbb.a;
        String str3 = this.v;
        if (str3 == null) {
            str = "Trace name must not be null";
        } else if (str3.length() > 100) {
            Locale locale = Locale.US;
            str = "Trace name must not exceed 100 characters";
        } else if (str3.startsWith("_")) {
            int[] iArrF = lra.F(6);
            int length = iArrF.length;
            int i = 0;
            while (true) {
                if (i < length) {
                    switch (iArrF[i]) {
                        case 1:
                            str2 = "_as";
                            break;
                        case 2:
                            str2 = "_astui";
                            break;
                        case 3:
                            str2 = "_astfd";
                            break;
                        case 4:
                            str2 = "_asti";
                            break;
                        case 5:
                            str2 = "_fs";
                            break;
                        case 6:
                            str2 = "_bs";
                            break;
                        default:
                            throw null;
                    }
                    if (!str2.equals(str3)) {
                        i++;
                    }
                } else if (!str3.startsWith("_st_")) {
                    str = "Trace name must not start with '_'";
                }
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            pvVar.c("Cannot start trace '%s'. Trace name is invalid.(%s)", str3, str);
            return;
        }
        if (this.C != null) {
            pvVar.c("Trace '%s' has already started, should not start again!", str3);
            return;
        }
        this.B.getClass();
        this.C = new qbh();
        registerForAppState();
        sbb sbbVarPerfSession = SessionManager.getInstance().perfSession();
        SessionManager.getInstance().registerForSessionUpdates(this.q);
        a(sbbVarPerfSession);
        if (sbbVarPerfSession.u) {
            this.u.collectGaugeMetricOnce(sbbVarPerfSession.t);
        }
    }

    public void stop() {
        qbh qbhVar = this.C;
        String str = this.v;
        pv pvVar = E;
        if (qbhVar == null) {
            pvVar.c("Trace '%s' has not been started so unable to stop!", str);
            return;
        }
        if (b()) {
            pvVar.c("Trace '%s' has already stopped, should not stop again!", str);
            return;
        }
        SessionManager.getInstance().unregisterForSessionUpdates(this.q);
        unregisterForAppState();
        this.B.getClass();
        qbh qbhVar2 = new qbh();
        this.D = qbhVar2;
        if (this.t == null) {
            ArrayList arrayList = this.z;
            if (!arrayList.isEmpty()) {
                Trace trace = (Trace) lra.m(1, arrayList);
                if (trace.D == null) {
                    trace.D = qbhVar2;
                }
            }
            if (str.isEmpty()) {
                if (pvVar.b) {
                    pvVar.a.getClass();
                    Log.e("FirebasePerformance", "Trace name is empty, no log is sent to server");
                    return;
                }
                return;
            }
            this.A.c(new z8a(this, (byte) 10).f(), getAppState());
            if (SessionManager.getInstance().perfSession().u) {
                this.u.collectGaugeMetricOnce(SessionManager.getInstance().perfSession().t);
            }
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.t, 0);
        parcel.writeString(this.v);
        parcel.writeList(this.z);
        parcel.writeMap(this.w);
        parcel.writeParcelable(this.C, 0);
        parcel.writeParcelable(this.D, 0);
        synchronized (this.y) {
            parcel.writeList(this.y);
        }
    }

    public Trace(String str, qhi qhiVar, hi2 hi2Var, bc0 bc0Var, GaugeManager gaugeManager) {
        super(bc0Var);
        this.q = new WeakReference(this);
        this.t = null;
        this.v = str.trim();
        this.z = new ArrayList();
        this.w = new ConcurrentHashMap();
        this.x = new ConcurrentHashMap();
        this.B = hi2Var;
        this.A = qhiVar;
        this.y = Collections.synchronizedList(new ArrayList());
        this.u = gaugeManager;
    }

    public Trace(String str, qhi qhiVar, hi2 hi2Var, bc0 bc0Var) {
        this(str, qhiVar, hi2Var, bc0Var, GaugeManager.getInstance());
    }
}
