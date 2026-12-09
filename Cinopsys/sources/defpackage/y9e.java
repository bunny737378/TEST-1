package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.SystemClock;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class y9e implements koa, ywk, ka3, c3d, wnk, vfg {
    public final /* synthetic */ byte q;
    public Object t;
    public Object u;

    public y9e(byte b) {
        this.q = b;
        switch (b) {
            case 12:
                this.t = new h4a(0, new Reference[16]);
                this.u = new ReferenceQueue();
                break;
            case 16:
                this.t = Collections.synchronizedMap(new WeakHashMap());
                this.u = Collections.synchronizedMap(new WeakHashMap());
                break;
            default:
                this.t = new fvg((byte) 0);
                this.u = new ch8(16);
                break;
        }
    }

    public static LinkedHashMap j(String str, Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (!((beg) entry.getValue()).c()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        qe8 qe8Var = qe8.DEBUG;
        ah0 ah0Var = new ah0(qe8Var, linkedHashMap, str, (byte) 23);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                }
                return linkedHashMap;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                return linkedHashMap;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    return linkedHashMap;
                }
                return linkedHashMap;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    return linkedHashMap;
                }
                return linkedHashMap;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    return linkedHashMap;
                }
                return linkedHashMap;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                return linkedHashMap;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    return linkedHashMap;
                }
                return linkedHashMap;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    return linkedHashMap;
                }
                return linkedHashMap;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    return linkedHashMap;
                }
                return linkedHashMap;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    return linkedHashMap;
                }
                return linkedHashMap;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    return linkedHashMap;
                }
                return linkedHashMap;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                return linkedHashMap;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) ah0Var.b());
                    return linkedHashMap;
                }
                return linkedHashMap;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                return linkedHashMap;
            default:
                qp3.c();
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00e4  */
    public final o2f A(String str, String str2, String str3, String str4, String str5, String str6, String str7, et5 et5Var) {
        String strF1;
        String str8 = str7;
        ztk ztkVarY = ((e77) this.t).y();
        if (ztkVarY == null || !ztkVarY.r()) {
            return m2f.a;
        }
        if (str2 == null) {
            Log.e("[Purchases] - ERROR", String.format("Verification: Request to '%s' requires a signature but none provided.", Arrays.copyOf(new Object[]{str}, 1)));
            return new k2f(l2f.MISSING_SIGNATURE);
        }
        if (str4 == null) {
            Log.e("[Purchases] - ERROR", String.format("Verification: Request to '%s' requires a request time but none provided.", Arrays.copyOf(new Object[]{str}, 1)));
            return new k2f(l2f.MISSING_REQUEST_TIME);
        }
        ccd ccdVar = (ccd) et5Var.b();
        if (!(ccdVar instanceof bcd)) {
            if (ccdVar instanceof zbd) {
                return new k2f((l2f) ((zbd) ccdVar).a());
            }
            qp3.c();
            return null;
        }
        byte[] bArr = (byte[]) ((bcd) ccdVar).a;
        if (bArr == null && str5 == null) {
            Log.e("[Purchases] - ERROR", String.format("Verification: Request to '%s' requires a body or etag but none provided.", Arrays.copyOf(new Object[]{str}, 1)));
            return new k2f(l2f.MISSING_SIGNED_PAYLOAD);
        }
        try {
            f2f f2fVarR0 = a7e.R0(str2);
            ccd ccdVarS = ztkVarY.s(f2fVarR0);
            if (ccdVarS instanceof zbd) {
                zbd zbdVar = (zbd) ccdVarS;
                Log.e("[Purchases] - ERROR", String.format("Verification: Request to '%s' provided an intermediate key that did not verify correctly. Reason %s", Arrays.copyOf(new Object[]{str, ((l2f) zbdVar.a()).name()}, 2)));
                return new k2f((l2f) zbdVar.a());
            }
            if (!(ccdVarS instanceof bcd)) {
                qp3.c();
                return null;
            }
            ey3 ey3Var = (ey3) ((bcd) ccdVarS).a;
            byte[] bArrB = f2fVarR0.b();
            if (str8 == null) {
                strF1 = (String) this.u;
            } else {
                if (!edg.E0(str8, "Bearer ", false)) {
                    str8 = null;
                }
                if (str8 != null) {
                    strF1 = xcg.f1(str8, "Bearer ");
                } else {
                    strF1 = (String) this.u;
                }
            }
            if (!ey3Var.a(f2fVarR0.a(), new q2f(bArrB, strF1, str3, str, str6, str4, str5, bArr).a())) {
                Log.e("[Purchases] - ERROR", String.format("Verification: Request to '%s' failed verification.", Arrays.copyOf(new Object[]{str}, 1)));
                return new k2f(l2f.PAYLOAD_SIGNATURE_MISMATCH);
            }
            se8 se8Var = se8.VERBOSE;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), String.format("Verification: Request to '%s' verified successfully.", Arrays.copyOf(new Object[]{str}, 1)));
            }
            return n2f.a;
        } catch (IllegalArgumentException e) {
            Log.e("[Purchases] - ERROR", String.format("Verification: Request to '%s' has a signature that could not be decoded. '%s'", Arrays.copyOf(new Object[]{str, e.getMessage()}, 2)));
            return new k2f(l2f.INVALID_SIGNATURE_FORMAT);
        } catch (r87 e2) {
            Log.e("[Purchases] - ERROR", String.format("Verification: Request to '%s' has signature with wrong size. '%s'", Arrays.copyOf(new Object[]{str, e2.getMessage()}, 2)));
            return new k2f(l2f.INVALID_SIGNATURE_FORMAT);
        }
    }

    public final void B(boolean z, Status status) {
        HashMap map;
        HashMap map2;
        synchronized (((Map) this.t)) {
            map = new HashMap((Map) this.t);
        }
        synchronized (((Map) this.u)) {
            map2 = new HashMap((Map) this.u);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).c(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z || ((Boolean) entry2.getValue()).booleanValue()) {
                ((jyg) entry2.getKey()).a(new h60(status));
            }
        }
    }

    public final idl C(int i, String str, boolean z) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.t;
        idl idlVar = (idl) atomicReferenceArray.get(i);
        if (idlVar != null) {
            return idlVar;
        }
        adl adlVarB = ((b0l) this.u).b(str, z);
        while (!atomicReferenceArray.compareAndSet(i, null, adlVarB)) {
            if (atomicReferenceArray.get(i) != null) {
                idl idlVar2 = (idl) atomicReferenceArray.get(i);
                idlVar2.getClass();
                return idlVar2;
            }
        }
        return adlVarB;
    }

    public final void D(y5l y5lVar) {
        try {
            P(y5lVar, (l7l) this.t);
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final idl E(int i, long j, String str) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.t;
        idl idlVar = (idl) atomicReferenceArray.get(i);
        if (idlVar != null) {
            return idlVar;
        }
        gdl gdlVar = new gdl(str, (u93) ((b0l) this.u).t, j);
        while (!atomicReferenceArray.compareAndSet(i, null, gdlVar)) {
            if (atomicReferenceArray.get(i) != null) {
                idl idlVar2 = (idl) atomicReferenceArray.get(i);
                idlVar2.getClass();
                return idlVar2;
            }
        }
        return gdlVar;
    }

    public final void F(y5l y5lVar, int i) {
        try {
            h7l h7lVar = (h7l) ((l7l) this.t).l();
            h7lVar.b();
            l7l.D((l7l) h7lVar.t, i);
            this.t = (l7l) h7lVar.a();
            D(y5lVar);
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void G(y5l y5lVar, int i, long j) {
        try {
            h7l h7lVar = (h7l) ((l7l) this.t).l();
            h7lVar.b();
            l7l.D((l7l) h7lVar.t, i);
            l7l l7lVar = (l7l) h7lVar.a();
            this.t = l7lVar;
            if (j != 0) {
                h7l h7lVar2 = (h7l) l7lVar.l();
                h7lVar2.f(j);
                l7lVar = (l7l) h7lVar2.a();
            }
            P(y5lVar, l7lVar);
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final idl H(int i, String str, String str2) {
        AtomicReferenceArray atomicReferenceArray = (AtomicReferenceArray) this.t;
        idl idlVar = (idl) atomicReferenceArray.get(i);
        idl idlVar2 = idlVar;
        if (idlVar == null) {
            hdl hdlVar = new hdl(str, (u93) ((b0l) this.u).t, str2);
            boolean zG = vck.g(atomicReferenceArray, i, hdlVar);
            idlVar2 = hdlVar;
            if (!zG) {
                idl idlVar3 = (idl) atomicReferenceArray.get(i);
                idlVar3.getClass();
                return idlVar3;
            }
        }
        return idlVar2;
    }

    public final void I(y5l y5lVar, long j, boolean z) {
        try {
            v5l v5lVar = (v5l) y5lVar.l();
            w7l w7lVar = (w7l) y5lVar.v().l();
            w7lVar.d(z);
            v5lVar.b();
            y5l.q((y5l) v5lVar.t, (z7l) w7lVar.a());
            y5l y5lVar2 = (y5l) v5lVar.a();
            l7l l7lVar = (l7l) this.t;
            if (j != 0) {
                h7l h7lVar = (h7l) l7lVar.l();
                h7lVar.f(j);
                l7lVar = (l7l) h7lVar.a();
            }
            P(y5lVar2, l7lVar);
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void J(y5l y5lVar, int i, long j, boolean z) {
        try {
            h7l h7lVar = (h7l) ((l7l) this.t).l();
            h7lVar.b();
            l7l.D((l7l) h7lVar.t, i);
            this.t = (l7l) h7lVar.a();
            v5l v5lVar = (v5l) y5lVar.l();
            w7l w7lVar = (w7l) y5lVar.v().l();
            w7lVar.d(z);
            v5lVar.b();
            y5l.q((y5l) v5lVar.t, (z7l) w7lVar.a());
            y5l y5lVar2 = (y5l) v5lVar.a();
            l7l l7lVar = (l7l) this.t;
            if (j != 0) {
                h7l h7lVar2 = (h7l) l7lVar.l();
                h7lVar2.f(j);
                l7lVar = (l7l) h7lVar2.a();
            }
            P(y5lVar2, l7lVar);
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void K(r6l r6lVar) {
        try {
            a8l a8lVarS = d8l.s();
            a8lVarS.d((l7l) this.t);
            a8lVarS.b();
            d8l.v((d8l) a8lVarS.t, r6lVar);
            ((b13) this.u).o((d8l) a8lVarS.a());
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void L(ih1 ih1Var, long j) {
        try {
            b7l b7lVarQ = f7l.q();
            b7lVarQ.h(4);
            b7lVarQ.d(w6l.x);
            if (ih1Var != null) {
                e6l e6lVarR = l6l.r();
                e6lVarR.e(ih1Var.a);
                String str = ih1Var.c;
                e6lVarR.b();
                l6l.t((l6l) e6lVarR.t, str);
                b7lVarQ.e(e6lVarR);
            }
            a8l a8lVarS = d8l.s();
            l7l l7lVar = (l7l) this.t;
            if (j != 0) {
                h7l h7lVar = (h7l) l7lVar.l();
                h7lVar.f(j);
                l7lVar = (l7l) h7lVar.a();
            }
            a8lVarS.d(l7lVar);
            a8lVarS.b();
            d8l.w((d8l) a8lVarS.t, (f7l) b7lVarQ.a());
            ((b13) this.u).o((d8l) a8lVarS.a());
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void M(p8l p8lVar) {
        try {
            a8l a8lVarS = d8l.s();
            a8lVarS.d((l7l) this.t);
            b7l b7lVarQ = f7l.q();
            b7lVarQ.f();
            b7lVarQ.h(2);
            b7lVarQ.g(p8lVar);
            a8lVarS.b();
            d8l.w((d8l) a8lVarS.t, (f7l) b7lVarQ.a());
            ((b13) this.u).o((d8l) a8lVarS.a());
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void N(r8l r8lVar) {
        try {
            b13 b13Var = (b13) this.u;
            a8l a8lVarS = d8l.s();
            a8lVarS.d((l7l) this.t);
            a8lVarS.b();
            d8l.q((d8l) a8lVarS.t, r8lVar);
            b13Var.o((d8l) a8lVarS.a());
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void O(x8l x8lVar) {
        if (x8lVar == null) {
            return;
        }
        try {
            a8l a8lVarS = d8l.s();
            a8lVarS.d((l7l) this.t);
            a8lVarS.b();
            d8l.r((d8l) a8lVarS.t, x8lVar);
            ((b13) this.u).o((d8l) a8lVarS.a());
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void P(y5l y5lVar, l7l l7lVar) {
        if (y5lVar == null) {
            return;
        }
        try {
            a8l a8lVarS = d8l.s();
            a8lVarS.d(l7lVar);
            a8lVarS.b();
            d8l.t((d8l) a8lVarS.t, y5lVar);
            ((b13) this.u).o((d8l) a8lVarS.a());
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    public final void Q(d6l d6lVar, l7l l7lVar) {
        if (d6lVar == null) {
            return;
        }
        try {
            a8l a8lVarS = d8l.s();
            a8lVarS.d(l7lVar);
            a8lVarS.b();
            d8l.u((d8l) a8lVarS.t, d6lVar);
            ((b13) this.u).o((d8l) a8lVarS.a());
        } catch (Throwable th) {
            nuk.i("BillingLogger", "Unable to log.", th);
        }
    }

    @Override // defpackage.wnk
    public final Object a() {
        Context context = ((lo4) ((b0l) this.t).t).q;
        if (context != null) {
            return new sdl(context, (wel) ((wnk) this.u).a());
        }
        vbd.s("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    @Override // defpackage.c3d
    public final void accept(Object obj, Object obj2) {
        int i = y9l.k;
        x9l x9lVar = new x9l((jyg) obj2);
        bal balVar = (bal) ((cal) obj).u();
        String[] strArr = (String[]) this.u;
        String str = (String) this.t;
        Parcel parcelG = balVar.g();
        stk.c(parcelG, x9lVar);
        parcelG.writeString(str);
        parcelG.writeInt(0);
        parcelG.writeStringArray(strArr);
        parcelG.writeByteArray(null);
        balVar.H(parcelG, 1);
    }

    public final synchronized void b(String str, SharedPreferences.Editor editor) {
        synchronized (leg.class) {
            try {
                LinkedHashMap linkedHashMapM0 = leg.m0(this);
                if (linkedHashMapM0.isEmpty()) {
                    linkedHashMapM0 = null;
                }
                if (linkedHashMapM0 != null) {
                    leg.B0(this, linkedHashMapM0, editor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g(str, editor);
    }

    public final synchronized void c(String str) {
        String str2;
        String str3;
        str.getClass();
        qe8 qe8Var = qe8.DEBUG;
        fc fcVar = new fc(qe8Var, str, (byte) 6);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    str2 = "[Purchases] - " + se8Var.name();
                    str3 = (String) fcVar.b();
                    Log.d(str2, str3);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(k());
                linkedHashMap.remove(str);
                s(jk8.c0(linkedHashMap));
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) fcVar.b());
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(k());
                linkedHashMap2.remove(str);
                s(jk8.c0(linkedHashMap2));
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w("[Purchases] - " + se8Var2.name(), (String) fcVar.b());
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(k());
                linkedHashMap3.remove(str);
                s(jk8.c0(linkedHashMap3));
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i("[Purchases] - " + se8Var3.name(), (String) fcVar.b());
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap(k());
                linkedHashMap4.remove(str);
                s(jk8.c0(linkedHashMap4));
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    str2 = "[Purchases] - " + se8Var4.name();
                    str3 = (String) fcVar.b();
                    Log.d(str2, str3);
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap(k());
                linkedHashMap5.remove(str);
                s(jk8.c0(linkedHashMap5));
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) fcVar.b());
                LinkedHashMap linkedHashMap6 = new LinkedHashMap(k());
                linkedHashMap6.remove(str);
                s(jk8.c0(linkedHashMap6));
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i("[Purchases] - " + se8Var5.name(), (String) fcVar.b());
                }
                LinkedHashMap linkedHashMap7 = new LinkedHashMap(k());
                linkedHashMap7.remove(str);
                s(jk8.c0(linkedHashMap7));
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    str2 = "[Purchases] - " + se8Var6.name();
                    str3 = (String) fcVar.b();
                    Log.d(str2, str3);
                }
                LinkedHashMap linkedHashMap8 = new LinkedHashMap(k());
                linkedHashMap8.remove(str);
                s(jk8.c0(linkedHashMap8));
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    str2 = "[Purchases] - " + se8Var7.name();
                    str3 = (String) fcVar.b();
                    Log.d(str2, str3);
                }
                LinkedHashMap linkedHashMap9 = new LinkedHashMap(k());
                linkedHashMap9.remove(str);
                s(jk8.c0(linkedHashMap9));
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w("[Purchases] - " + se8Var8.name(), (String) fcVar.b());
                }
                LinkedHashMap linkedHashMap10 = new LinkedHashMap(k());
                linkedHashMap10.remove(str);
                s(jk8.c0(linkedHashMap10));
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w("[Purchases] - " + se8Var9.name(), (String) fcVar.b());
                }
                LinkedHashMap linkedHashMap11 = new LinkedHashMap(k());
                linkedHashMap11.remove(str);
                s(jk8.c0(linkedHashMap11));
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) fcVar.b());
                LinkedHashMap linkedHashMap12 = new LinkedHashMap(k());
                linkedHashMap12.remove(str);
                s(jk8.c0(linkedHashMap12));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w("[Purchases] - " + se8Var10.name(), (String) fcVar.b());
                }
                LinkedHashMap linkedHashMap13 = new LinkedHashMap(k());
                linkedHashMap13.remove(str);
                s(jk8.c0(linkedHashMap13));
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) fcVar.b());
                LinkedHashMap linkedHashMap14 = new LinkedHashMap(k());
                linkedHashMap14.remove(str);
                s(jk8.c0(linkedHashMap14));
                break;
            default:
                throw new wv2();
        }
    }

    public final void d() {
        if (((pjc) this.u) == null) {
            return;
        }
        Iterator it = ((List) this.t).iterator();
        while (it.hasNext()) {
            if (it.next() != null) {
                w46.o();
                return;
            }
            try {
                throw null;
            } catch (Throwable th) {
                if (dcd.a(new acd(th)) != null) {
                    throw null;
                }
            }
        }
        this.t = mp4.q;
        this.u = null;
    }

    @Override // defpackage.koa
    public final void e(nfl nflVar) {
        switch (this.q) {
            case 15:
                ((Map) ((y9e) this.u).u).remove((jyg) this.t);
                return;
            default:
                sfl sflVar = (sfl) this.t;
                jyg jygVar = (jyg) this.u;
                synchronized (sflVar.f) {
                    sflVar.e.remove(jygVar);
                    break;
                }
                return;
        }
    }

    public final boolean f(bck bckVar) {
        boolean zContainsKey;
        synchronized (this.u) {
            zContainsKey = ((LinkedHashMap) ((vgl) this.t).t).containsKey(bckVar);
        }
        return zContainsKey;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x01e1 A[Catch: all -> 0x0288, TryCatch #0 {, blocks: (B:4:0x0015, B:5:0x0025, B:6:0x0028, B:7:0x002d, B:8:0x002e, B:43:0x01c6, B:44:0x01db, B:46:0x01e1, B:48:0x01f9, B:49:0x0206, B:51:0x020c, B:53:0x021e, B:54:0x022a, B:56:0x0236, B:55:0x0230, B:57:0x023a, B:58:0x024b, B:60:0x0251, B:62:0x0263, B:63:0x026f, B:9:0x003b, B:11:0x0045, B:12:0x0060, B:13:0x006d, B:15:0x0077, B:16:0x0092, B:18:0x009c, B:19:0x00b7, B:21:0x00c1, B:42:0x01c3, B:22:0x00d9, B:24:0x00e3, B:25:0x00fb, B:27:0x0105, B:28:0x0120, B:29:0x012d, B:31:0x0137, B:32:0x014f, B:34:0x0159, B:35:0x0173, B:37:0x017d, B:38:0x0197, B:39:0x01a3, B:41:0x01ad), top: B:70:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x01f9 A[Catch: all -> 0x0288, TryCatch #0 {, blocks: (B:4:0x0015, B:5:0x0025, B:6:0x0028, B:7:0x002d, B:8:0x002e, B:43:0x01c6, B:44:0x01db, B:46:0x01e1, B:48:0x01f9, B:49:0x0206, B:51:0x020c, B:53:0x021e, B:54:0x022a, B:56:0x0236, B:55:0x0230, B:57:0x023a, B:58:0x024b, B:60:0x0251, B:62:0x0263, B:63:0x026f, B:9:0x003b, B:11:0x0045, B:12:0x0060, B:13:0x006d, B:15:0x0077, B:16:0x0092, B:18:0x009c, B:19:0x00b7, B:21:0x00c1, B:42:0x01c3, B:22:0x00d9, B:24:0x00e3, B:25:0x00fb, B:27:0x0105, B:28:0x0120, B:29:0x012d, B:31:0x0137, B:32:0x014f, B:34:0x0159, B:35:0x0173, B:37:0x017d, B:38:0x0197, B:39:0x01a3, B:41:0x01ad), top: B:70:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x020c A[Catch: all -> 0x0288, TryCatch #0 {, blocks: (B:4:0x0015, B:5:0x0025, B:6:0x0028, B:7:0x002d, B:8:0x002e, B:43:0x01c6, B:44:0x01db, B:46:0x01e1, B:48:0x01f9, B:49:0x0206, B:51:0x020c, B:53:0x021e, B:54:0x022a, B:56:0x0236, B:55:0x0230, B:57:0x023a, B:58:0x024b, B:60:0x0251, B:62:0x0263, B:63:0x026f, B:9:0x003b, B:11:0x0045, B:12:0x0060, B:13:0x006d, B:15:0x0077, B:16:0x0092, B:18:0x009c, B:19:0x00b7, B:21:0x00c1, B:42:0x01c3, B:22:0x00d9, B:24:0x00e3, B:25:0x00fb, B:27:0x0105, B:28:0x0120, B:29:0x012d, B:31:0x0137, B:32:0x014f, B:34:0x0159, B:35:0x0173, B:37:0x017d, B:38:0x0197, B:39:0x01a3, B:41:0x01ad), top: B:70:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0230 A[Catch: all -> 0x0288, TryCatch #0 {, blocks: (B:4:0x0015, B:5:0x0025, B:6:0x0028, B:7:0x002d, B:8:0x002e, B:43:0x01c6, B:44:0x01db, B:46:0x01e1, B:48:0x01f9, B:49:0x0206, B:51:0x020c, B:53:0x021e, B:54:0x022a, B:56:0x0236, B:55:0x0230, B:57:0x023a, B:58:0x024b, B:60:0x0251, B:62:0x0263, B:63:0x026f, B:9:0x003b, B:11:0x0045, B:12:0x0060, B:13:0x006d, B:15:0x0077, B:16:0x0092, B:18:0x009c, B:19:0x00b7, B:21:0x00c1, B:42:0x01c3, B:22:0x00d9, B:24:0x00e3, B:25:0x00fb, B:27:0x0105, B:28:0x0120, B:29:0x012d, B:31:0x0137, B:32:0x014f, B:34:0x0159, B:35:0x0173, B:37:0x017d, B:38:0x0197, B:39:0x01a3, B:41:0x01ad), top: B:70:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0251 A[Catch: all -> 0x0288, TryCatch #0 {, blocks: (B:4:0x0015, B:5:0x0025, B:6:0x0028, B:7:0x002d, B:8:0x002e, B:43:0x01c6, B:44:0x01db, B:46:0x01e1, B:48:0x01f9, B:49:0x0206, B:51:0x020c, B:53:0x021e, B:54:0x022a, B:56:0x0236, B:55:0x0230, B:57:0x023a, B:58:0x024b, B:60:0x0251, B:62:0x0263, B:63:0x026f, B:9:0x003b, B:11:0x0045, B:12:0x0060, B:13:0x006d, B:15:0x0077, B:16:0x0092, B:18:0x009c, B:19:0x00b7, B:21:0x00c1, B:42:0x01c3, B:22:0x00d9, B:24:0x00e3, B:25:0x00fb, B:27:0x0105, B:28:0x0120, B:29:0x012d, B:31:0x0137, B:32:0x014f, B:34:0x0159, B:35:0x0173, B:37:0x017d, B:38:0x0197, B:39:0x01a3, B:41:0x01ad), top: B:70:0x0015 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x021e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x0206 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:0x024b A[SYNTHETIC] */
    public final synchronized void g(String str, SharedPreferences.Editor editor) {
        String str2;
        String str3;
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        String str4;
        Map map;
        k3b k3bVar;
        LinkedHashMap linkedHashMap2;
        qe8 qe8Var = qe8.DEBUG;
        ii1 ii1Var = new ii1(qe8Var, str, (byte) 2);
        switch (ye8.a[qe8Var.ordinal()]) {
            case 1:
                se8 se8Var = se8.DEBUG;
                if (m23.a.compareTo(se8Var) <= 0) {
                    str2 = "[Purchases] - " + se8Var.name();
                    str3 = (String) ii1Var.b();
                    Log.d(str2, str3);
                }
                Map mapK = k();
                arrayList = new ArrayList(mapK.size());
                for (Map.Entry entry : mapK.entrySet()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        k3bVar = new k3b(str4, map);
                    } else {
                        linkedHashMap2 = new LinkedHashMap();
                        for (Map.Entry entry2 : map.entrySet()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB0 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry3 : mapB0.entrySet()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                Map mapK2 = k();
                arrayList = new ArrayList(mapK2.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB1 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 3:
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w("[Purchases] - " + se8Var2.name(), (String) ii1Var.b());
                }
                Map mapK3 = k();
                arrayList = new ArrayList(mapK3.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB2 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 4:
                se8 se8Var3 = se8.INFO;
                if (m23.a.compareTo(se8Var3) <= 0) {
                    Log.i("[Purchases] - " + se8Var3.name(), (String) ii1Var.b());
                }
                Map mapK4 = k();
                arrayList = new ArrayList(mapK4.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB3 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 5:
                se8 se8Var4 = se8.DEBUG;
                if (m23.a.compareTo(se8Var4) <= 0) {
                    str2 = "[Purchases] - " + se8Var4.name();
                    str3 = (String) ii1Var.b();
                    Log.d(str2, str3);
                }
                Map mapK5 = k();
                arrayList = new ArrayList(mapK5.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB4 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                Map mapK6 = k();
                arrayList = new ArrayList(mapK6.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB5 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 7:
                se8 se8Var5 = se8.INFO;
                if (m23.a.compareTo(se8Var5) <= 0) {
                    Log.i("[Purchases] - " + se8Var5.name(), (String) ii1Var.b());
                }
                Map mapK7 = k();
                arrayList = new ArrayList(mapK7.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB6 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 8:
                se8 se8Var6 = se8.DEBUG;
                if (m23.a.compareTo(se8Var6) <= 0) {
                    str2 = "[Purchases] - " + se8Var6.name();
                    str3 = (String) ii1Var.b();
                    Log.d(str2, str3);
                }
                Map mapK8 = k();
                arrayList = new ArrayList(mapK8.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB7 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 9:
                se8 se8Var7 = se8.DEBUG;
                if (m23.a.compareTo(se8Var7) <= 0) {
                    str2 = "[Purchases] - " + se8Var7.name();
                    str3 = (String) ii1Var.b();
                    Log.d(str2, str3);
                }
                Map mapK9 = k();
                arrayList = new ArrayList(mapK9.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB8 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 10:
                se8 se8Var8 = se8.WARN;
                if (m23.a.compareTo(se8Var8) <= 0) {
                    Log.w("[Purchases] - " + se8Var8.name(), (String) ii1Var.b());
                }
                Map mapK10 = k();
                arrayList = new ArrayList(mapK10.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB9 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 11:
                se8 se8Var9 = se8.WARN;
                if (m23.a.compareTo(se8Var9) <= 0) {
                    Log.w("[Purchases] - " + se8Var9.name(), (String) ii1Var.b());
                }
                Map mapK11 = k();
                arrayList = new ArrayList(mapK11.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB10 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                Map mapK12 = k();
                arrayList = new ArrayList(mapK12.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB11 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var10 = se8.WARN;
                if (m23.a.compareTo(se8Var10) <= 0) {
                    Log.w("[Purchases] - " + se8Var10.name(), (String) ii1Var.b());
                }
                Map mapK13 = k();
                arrayList = new ArrayList(mapK13.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB12 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ii1Var.b());
                Map mapK14 = k();
                arrayList = new ArrayList(mapK14.size());
                while (r0.hasNext()) {
                    str4 = (String) entry.getKey();
                    map = (Map) entry.getValue();
                    if (str.equals(str4)) {
                        linkedHashMap2 = new LinkedHashMap();
                        while (r2.hasNext()) {
                            if (!((beg) entry2.getValue()).c()) {
                                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        k3bVar = new k3b(str4, linkedHashMap2);
                    } else {
                        k3bVar = new k3b(str4, map);
                    }
                    arrayList.add(k3bVar);
                }
                Map mapB13 = jk8.b0(arrayList);
                linkedHashMap = new LinkedHashMap();
                while (r14.hasNext()) {
                    if (!((Map) entry3.getValue()).isEmpty()) {
                        linkedHashMap.put(entry3.getKey(), entry3.getValue());
                    }
                }
                editor.putString((String) ((cvg) this.u).getValue(), e9e.I(linkedHashMap).toString());
                break;
            default:
                throw new wv2();
        }
    }

    @Override // defpackage.vfg
    public final Object get() {
        switch (this.q) {
            case 24:
                Context context = ((zal) this.t).b;
                Boolean bool = val.a;
                File filesDir = context.getFilesDir();
                if (filesDir == null) {
                    SystemClock.sleep(100L);
                    filesDir = context.getFilesDir();
                    if (filesDir == null) {
                        ds.r("getFilesDir returned null twice.");
                        return null;
                    }
                }
                String strValueOf = String.valueOf(filesDir);
                String str = File.separator;
                int length = strValueOf.length();
                int length2 = String.valueOf(str).length();
                int length3 = String.valueOf(str).length();
                int length4 = String.valueOf(str).length();
                String str2 = (String) this.u;
                StringBuilder sb = new StringBuilder(length + length2 + 9 + length3 + 6 + length4 + String.valueOf(str2).length() + 3);
                tb2.A(sb, strValueOf, str, "phenotype", str);
                tb2.A(sb, "shared", str, "", str2);
                sb.append(".pb");
                return sb.toString();
            default:
                Context context2 = (Context) this.t;
                Boolean bool2 = val.a;
                File filesDir2 = context2.getFilesDir();
                if (filesDir2 == null) {
                    SystemClock.sleep(100L);
                    filesDir2 = context2.getFilesDir();
                    if (filesDir2 == null) {
                        ds.r("getFilesDir returned null twice.");
                        return null;
                    }
                }
                String strValueOf2 = String.valueOf(filesDir2);
                String str3 = File.separator;
                int length5 = strValueOf2.length();
                int length6 = String.valueOf(str3).length();
                int length7 = String.valueOf(str3).length();
                int length8 = String.valueOf(str3).length();
                String str4 = (String) this.u;
                StringBuilder sb2 = new StringBuilder(str4.length() + length5 + length6 + 22 + length7 + 6 + length8);
                tb2.A(sb2, strValueOf2, str3, "phenotype_storage_info", str3);
                return bjb.t(sb2, "shared", str3, str4);
        }
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        Exception excG = nflVar.g();
        if (excG != null) {
            int i = 0;
            while (true) {
                Object[] objArr = {lqi.class, h60.class, h60.class};
                while (i < 3) {
                    Object obj = objArr[i];
                    if (!(obj instanceof Class)) {
                        if (obj.equals(excG)) {
                            break;
                        }
                        i++;
                    } else {
                        if (((Class) obj).isInstance(excG)) {
                            break;
                        }
                        i++;
                    }
                }
                ubl ublVar = (ubl) this.u;
                y9l y9lVar = (y9l) this.t;
                if (i == 0) {
                    return y9lVar.c(ublVar.t());
                }
                if (i != 1) {
                    if (i == 2) {
                        Status status = ((h60) excG).q;
                        if (status.q != 17) {
                            i = 3;
                        } else {
                            x43 x43Var = status.v;
                            if (x43Var != null && x43Var.t == 26) {
                                return y9lVar.c(ublVar.t());
                            }
                        }
                    }
                } else {
                    if (((h60) excG).q.q == 29514) {
                        return y9lVar.c(ublVar.t());
                    }
                    i = 2;
                }
            }
        }
        return nflVar;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0552  */
    /* JADX WARN: Code duplicated, block: B:156:0x0556  */
    /* JADX WARN: Code duplicated, block: B:157:0x0561  */
    /* JADX WARN: Code duplicated, block: B:159:0x056b  */
    /* JADX WARN: Code duplicated, block: B:160:0x057f  */
    /* JADX WARN: Code duplicated, block: B:161:0x058a  */
    /* JADX WARN: Code duplicated, block: B:163:0x0594  */
    /* JADX WARN: Code duplicated, block: B:164:0x05a8  */
    /* JADX WARN: Code duplicated, block: B:166:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:167:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:169:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:170:0x05e4  */
    /* JADX WARN: Code duplicated, block: B:172:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:173:0x0602  */
    /* JADX WARN: Code duplicated, block: B:175:0x060c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0620  */
    /* JADX WARN: Code duplicated, block: B:177:0x062b  */
    /* JADX WARN: Code duplicated, block: B:179:0x0635  */
    /* JADX WARN: Code duplicated, block: B:180:0x0648  */
    /* JADX WARN: Code duplicated, block: B:182:0x0652  */
    /* JADX WARN: Code duplicated, block: B:183:0x0665  */
    /* JADX WARN: Code duplicated, block: B:185:0x066f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0682  */
    /* JADX WARN: Code duplicated, block: B:187:0x068c  */
    /* JADX WARN: Code duplicated, block: B:189:0x0696  */
    /* JADX WARN: Code duplicated, block: B:200:0x0338 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:201:0x0346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:202:0x0332 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:203:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:204:0x0354 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:205:0x034a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:206:0x0362 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:207:0x0358 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0370 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0366 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x037a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0374 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x038e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x039e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x03ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x03f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x0418 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x043a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x045c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x0481 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x048c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x04ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x04d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x04f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x0502 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x0394 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x03a8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x03d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:229:0x03fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:230:0x0422 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x0444 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:232:0x0466 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0496 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:234:0x04b7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x04dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x050c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:239:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:242:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:246:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:258:0x0320 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:55:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:58:0x01db  */
    /* JADX WARN: Code duplicated, block: B:59:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:62:0x0204  */
    /* JADX WARN: Code duplicated, block: B:63:0x0218  */
    /* JADX WARN: Code duplicated, block: B:65:0x0222  */
    /* JADX WARN: Code duplicated, block: B:66:0x0236  */
    /* JADX WARN: Code duplicated, block: B:68:0x0240  */
    /* JADX WARN: Code duplicated, block: B:69:0x0254  */
    /* JADX WARN: Code duplicated, block: B:71:0x025e  */
    /* JADX WARN: Code duplicated, block: B:72:0x0272  */
    /* JADX WARN: Code duplicated, block: B:74:0x027c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0290  */
    /* JADX WARN: Code duplicated, block: B:76:0x029b  */
    /* JADX WARN: Code duplicated, block: B:78:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:79:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:81:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:82:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:84:0x02df  */
    /* JADX WARN: Code duplicated, block: B:85:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:86:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:88:0x0306  */
    /* JADX WARN: Code duplicated, block: B:91:0x0322  */
    public final void i() {
        int i;
        String strL;
        String str;
        rkc rkcVar;
        se8 se8Var;
        se8 se8Var2;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        SharedPreferences.Editor editorEdit;
        int size;
        qe8 qe8Var;
        skc skcVar;
        se8 se8Var11;
        se8 se8Var12;
        se8 se8Var13;
        se8 se8Var14;
        se8 se8Var15;
        se8 se8Var16;
        se8 se8Var17;
        se8 se8Var18;
        se8 se8Var19;
        se8 se8Var20;
        String str2;
        Object obj;
        qe8 qe8Var2;
        ah0 ah0Var;
        se8 se8Var21;
        String str3;
        String str4;
        se8 se8Var22;
        se8 se8Var23;
        se8 se8Var24;
        se8 se8Var25;
        se8 se8Var26;
        se8 se8Var27;
        se8 se8Var28;
        se8 se8Var29;
        se8 se8Var30;
        SharedPreferences sharedPreferences = (SharedPreferences) this.t;
        if (sharedPreferences.contains("com.revenuecat.purchases.shared_preferences_version")) {
            return;
        }
        Map<String, ?> all = ((SharedPreferences) ((zj7) this.u).getValue()).getAll();
        Set<String> setKeySet = all.keySet();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = setKeySet.iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str5 = (String) next;
            str5.getClass();
            if (edg.E0(str5, "com.revenuecat.purchases.", false)) {
                arrayList.add(next);
            }
        }
        if (!arrayList.isEmpty()) {
            qe8 qe8Var3 = qe8.DEBUG;
            skc skcVar2 = new skc(qe8Var3, (byte) 10);
            int[] iArr = ye8.a;
            switch (iArr[qe8Var3.ordinal()]) {
                case 1:
                    se8 se8Var31 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var31) <= 0) {
                        strL = bjb.l(se8Var31, new StringBuilder("[Purchases] - "));
                        str = (String) skcVar2.b();
                        Log.d(strL, str);
                        rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                        switch (iArr[qe8Var3.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                        editorEdit = sharedPreferences.edit();
                        size = arrayList.size();
                        while (i < size) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            str2 = (String) obj2;
                            obj = all.get(str2);
                            try {
                                if (obj instanceof String) {
                                    editorEdit.putString(str2, (String) obj);
                                } else if (obj instanceof Boolean) {
                                    editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                                } else if (obj instanceof Integer) {
                                    editorEdit.putInt(str2, ((Number) obj).intValue());
                                } else if (obj instanceof Long) {
                                    editorEdit.putLong(str2, ((Number) obj).longValue());
                                } else if (obj instanceof Float) {
                                    editorEdit.putFloat(str2, ((Number) obj).floatValue());
                                } else if (obj instanceof Set) {
                                    editorEdit.putStringSet(str2, (Set) obj);
                                } else {
                                    qe8Var2 = qe8.WARNING;
                                    ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                                    switch (ye8.a[qe8Var2.ordinal()]) {
                                        case 1:
                                            se8Var21 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var21) <= 0) {
                                                str3 = "[Purchases] - " + se8Var21.name();
                                                str4 = (String) ah0Var.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 2:
                                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                            break;
                                        case 3:
                                            se8Var22 = se8.WARN;
                                            if (m23.a.compareTo(se8Var22) <= 0) {
                                                Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                            }
                                            break;
                                        case 4:
                                            se8Var23 = se8.INFO;
                                            if (m23.a.compareTo(se8Var23) <= 0) {
                                                Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                            }
                                            break;
                                        case 5:
                                            se8Var24 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var24) <= 0) {
                                                str3 = "[Purchases] - " + se8Var24.name();
                                                str4 = (String) ah0Var.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 6:
                                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                            break;
                                        case 7:
                                            se8Var25 = se8.INFO;
                                            if (m23.a.compareTo(se8Var25) <= 0) {
                                                Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                            }
                                            break;
                                        case 8:
                                            se8Var26 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var26) <= 0) {
                                                str3 = "[Purchases] - " + se8Var26.name();
                                                str4 = (String) ah0Var.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 9:
                                            se8Var27 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var27) <= 0) {
                                                str3 = "[Purchases] - " + se8Var27.name();
                                                str4 = (String) ah0Var.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 10:
                                            se8Var28 = se8.WARN;
                                            if (m23.a.compareTo(se8Var28) <= 0) {
                                                Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                            }
                                            break;
                                        case 11:
                                            se8Var29 = se8.WARN;
                                            if (m23.a.compareTo(se8Var29) <= 0) {
                                                Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                            }
                                            break;
                                        case 12:
                                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                            break;
                                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                            se8Var30 = se8.WARN;
                                            if (m23.a.compareTo(se8Var30) <= 0) {
                                                Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                            }
                                            break;
                                        case 14:
                                            Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                            break;
                                        default:
                                            throw new wv2();
                                    }
                                }
                            } catch (ClassCastException e) {
                                Log.e("[Purchases] - ERROR", "Failed to migrate preference with key due to type casting: " + str2, e);
                            }
                        }
                        editorEdit.apply();
                        qe8Var = qe8.DEBUG;
                        skcVar = new skc(qe8Var, (byte) 11);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                    } else {
                        rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                        switch (iArr[qe8Var3.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                        editorEdit = sharedPreferences.edit();
                        size = arrayList.size();
                        while (i < size) {
                            Object obj3 = arrayList.get(i);
                            i++;
                            str2 = (String) obj3;
                            obj = all.get(str2);
                            if (obj instanceof String) {
                                editorEdit.putString(str2, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Integer) {
                                editorEdit.putInt(str2, ((Number) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(str2, ((Number) obj).longValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(str2, ((Number) obj).floatValue());
                            } else if (obj instanceof Set) {
                                editorEdit.putStringSet(str2, (Set) obj);
                            } else {
                                qe8Var2 = qe8.WARNING;
                                ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            str3 = "[Purchases] - " + se8Var21.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            str3 = "[Purchases] - " + se8Var24.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            str3 = "[Purchases] - " + se8Var26.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            str3 = "[Purchases] - " + se8Var27.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                        }
                        editorEdit.apply();
                        qe8Var = qe8.DEBUG;
                        skcVar = new skc(qe8Var, (byte) 11);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                    }
                    break;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj4 = arrayList.get(i);
                        i++;
                        str2 = (String) obj4;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                case 3:
                    se8 se8Var32 = se8.WARN;
                    if (m23.a.compareTo(se8Var32) <= 0) {
                        Log.w(bjb.l(se8Var32, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                    }
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj5 = arrayList.get(i);
                        i++;
                        str2 = (String) obj5;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                case 4:
                    se8 se8Var33 = se8.INFO;
                    if (m23.a.compareTo(se8Var33) <= 0) {
                        Log.i(bjb.l(se8Var33, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                    }
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj6 = arrayList.get(i);
                        i++;
                        str2 = (String) obj6;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                case 5:
                    se8 se8Var34 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var34) <= 0) {
                        strL = bjb.l(se8Var34, new StringBuilder("[Purchases] - "));
                        str = (String) skcVar2.b();
                        Log.d(strL, str);
                        rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                        switch (iArr[qe8Var3.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                        editorEdit = sharedPreferences.edit();
                        size = arrayList.size();
                        while (i < size) {
                            Object obj7 = arrayList.get(i);
                            i++;
                            str2 = (String) obj7;
                            obj = all.get(str2);
                            if (obj instanceof String) {
                                editorEdit.putString(str2, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Integer) {
                                editorEdit.putInt(str2, ((Number) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(str2, ((Number) obj).longValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(str2, ((Number) obj).floatValue());
                            } else if (obj instanceof Set) {
                                editorEdit.putStringSet(str2, (Set) obj);
                            } else {
                                qe8Var2 = qe8.WARNING;
                                ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            str3 = "[Purchases] - " + se8Var21.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            str3 = "[Purchases] - " + se8Var24.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            str3 = "[Purchases] - " + se8Var26.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            str3 = "[Purchases] - " + se8Var27.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                        }
                        editorEdit.apply();
                        qe8Var = qe8.DEBUG;
                        skcVar = new skc(qe8Var, (byte) 11);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                    } else {
                        rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                        switch (iArr[qe8Var3.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                        editorEdit = sharedPreferences.edit();
                        size = arrayList.size();
                        while (i < size) {
                            Object obj8 = arrayList.get(i);
                            i++;
                            str2 = (String) obj8;
                            obj = all.get(str2);
                            if (obj instanceof String) {
                                editorEdit.putString(str2, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Integer) {
                                editorEdit.putInt(str2, ((Number) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(str2, ((Number) obj).longValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(str2, ((Number) obj).floatValue());
                            } else if (obj instanceof Set) {
                                editorEdit.putStringSet(str2, (Set) obj);
                            } else {
                                qe8Var2 = qe8.WARNING;
                                ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            str3 = "[Purchases] - " + se8Var21.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            str3 = "[Purchases] - " + se8Var24.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            str3 = "[Purchases] - " + se8Var26.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            str3 = "[Purchases] - " + se8Var27.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                        }
                        editorEdit.apply();
                        qe8Var = qe8.DEBUG;
                        skcVar = new skc(qe8Var, (byte) 11);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                    }
                    break;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj9 = arrayList.get(i);
                        i++;
                        str2 = (String) obj9;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                case 7:
                    se8 se8Var35 = se8.INFO;
                    if (m23.a.compareTo(se8Var35) <= 0) {
                        Log.i(bjb.l(se8Var35, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                    }
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj10 = arrayList.get(i);
                        i++;
                        str2 = (String) obj10;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                case 8:
                    se8 se8Var36 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var36) <= 0) {
                        strL = bjb.l(se8Var36, new StringBuilder("[Purchases] - "));
                        str = (String) skcVar2.b();
                        Log.d(strL, str);
                        rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                        switch (iArr[qe8Var3.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                        editorEdit = sharedPreferences.edit();
                        size = arrayList.size();
                        while (i < size) {
                            Object obj11 = arrayList.get(i);
                            i++;
                            str2 = (String) obj11;
                            obj = all.get(str2);
                            if (obj instanceof String) {
                                editorEdit.putString(str2, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Integer) {
                                editorEdit.putInt(str2, ((Number) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(str2, ((Number) obj).longValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(str2, ((Number) obj).floatValue());
                            } else if (obj instanceof Set) {
                                editorEdit.putStringSet(str2, (Set) obj);
                            } else {
                                qe8Var2 = qe8.WARNING;
                                ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            str3 = "[Purchases] - " + se8Var21.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            str3 = "[Purchases] - " + se8Var24.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            str3 = "[Purchases] - " + se8Var26.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            str3 = "[Purchases] - " + se8Var27.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                        }
                        editorEdit.apply();
                        qe8Var = qe8.DEBUG;
                        skcVar = new skc(qe8Var, (byte) 11);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                    } else {
                        rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                        switch (iArr[qe8Var3.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                        editorEdit = sharedPreferences.edit();
                        size = arrayList.size();
                        while (i < size) {
                            Object obj12 = arrayList.get(i);
                            i++;
                            str2 = (String) obj12;
                            obj = all.get(str2);
                            if (obj instanceof String) {
                                editorEdit.putString(str2, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Integer) {
                                editorEdit.putInt(str2, ((Number) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(str2, ((Number) obj).longValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(str2, ((Number) obj).floatValue());
                            } else if (obj instanceof Set) {
                                editorEdit.putStringSet(str2, (Set) obj);
                            } else {
                                qe8Var2 = qe8.WARNING;
                                ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            str3 = "[Purchases] - " + se8Var21.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            str3 = "[Purchases] - " + se8Var24.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            str3 = "[Purchases] - " + se8Var26.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            str3 = "[Purchases] - " + se8Var27.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                        }
                        editorEdit.apply();
                        qe8Var = qe8.DEBUG;
                        skcVar = new skc(qe8Var, (byte) 11);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                    }
                    break;
                case 9:
                    se8 se8Var37 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var37) <= 0) {
                        strL = bjb.l(se8Var37, new StringBuilder("[Purchases] - "));
                        str = (String) skcVar2.b();
                        Log.d(strL, str);
                        rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                        switch (iArr[qe8Var3.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                        editorEdit = sharedPreferences.edit();
                        size = arrayList.size();
                        while (i < size) {
                            Object obj13 = arrayList.get(i);
                            i++;
                            str2 = (String) obj13;
                            obj = all.get(str2);
                            if (obj instanceof String) {
                                editorEdit.putString(str2, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Integer) {
                                editorEdit.putInt(str2, ((Number) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(str2, ((Number) obj).longValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(str2, ((Number) obj).floatValue());
                            } else if (obj instanceof Set) {
                                editorEdit.putStringSet(str2, (Set) obj);
                            } else {
                                qe8Var2 = qe8.WARNING;
                                ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            str3 = "[Purchases] - " + se8Var21.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            str3 = "[Purchases] - " + se8Var24.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            str3 = "[Purchases] - " + se8Var26.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            str3 = "[Purchases] - " + se8Var27.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                        }
                        editorEdit.apply();
                        qe8Var = qe8.DEBUG;
                        skcVar = new skc(qe8Var, (byte) 11);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                    } else {
                        rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                        switch (iArr[qe8Var3.ordinal()]) {
                            case 1:
                                se8Var = se8.DEBUG;
                                if (m23.a.compareTo(se8Var) <= 0) {
                                    Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 3:
                                se8Var2 = se8.WARN;
                                if (m23.a.compareTo(se8Var2) <= 0) {
                                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 4:
                                se8Var3 = se8.INFO;
                                if (m23.a.compareTo(se8Var3) <= 0) {
                                    Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 5:
                                se8Var4 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var4) <= 0) {
                                    Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case 7:
                                se8Var5 = se8.INFO;
                                if (m23.a.compareTo(se8Var5) <= 0) {
                                    Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 8:
                                se8Var6 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var6) <= 0) {
                                    Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 9:
                                se8Var7 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var7) <= 0) {
                                    Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 10:
                                se8Var8 = se8.WARN;
                                if (m23.a.compareTo(se8Var8) <= 0) {
                                    Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 11:
                                se8Var9 = se8.WARN;
                                if (m23.a.compareTo(se8Var9) <= 0) {
                                    Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var10 = se8.WARN;
                                if (m23.a.compareTo(se8Var10) <= 0) {
                                    Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                        editorEdit = sharedPreferences.edit();
                        size = arrayList.size();
                        while (i < size) {
                            Object obj14 = arrayList.get(i);
                            i++;
                            str2 = (String) obj14;
                            obj = all.get(str2);
                            if (obj instanceof String) {
                                editorEdit.putString(str2, (String) obj);
                            } else if (obj instanceof Boolean) {
                                editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                            } else if (obj instanceof Integer) {
                                editorEdit.putInt(str2, ((Number) obj).intValue());
                            } else if (obj instanceof Long) {
                                editorEdit.putLong(str2, ((Number) obj).longValue());
                            } else if (obj instanceof Float) {
                                editorEdit.putFloat(str2, ((Number) obj).floatValue());
                            } else if (obj instanceof Set) {
                                editorEdit.putStringSet(str2, (Set) obj);
                            } else {
                                qe8Var2 = qe8.WARNING;
                                ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                                switch (ye8.a[qe8Var2.ordinal()]) {
                                    case 1:
                                        se8Var21 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var21) <= 0) {
                                            str3 = "[Purchases] - " + se8Var21.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 3:
                                        se8Var22 = se8.WARN;
                                        if (m23.a.compareTo(se8Var22) <= 0) {
                                            Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var23 = se8.INFO;
                                        if (m23.a.compareTo(se8Var23) <= 0) {
                                            Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var24 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var24) <= 0) {
                                            str3 = "[Purchases] - " + se8Var24.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case 7:
                                        se8Var25 = se8.INFO;
                                        if (m23.a.compareTo(se8Var25) <= 0) {
                                            Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var26 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var26) <= 0) {
                                            str3 = "[Purchases] - " + se8Var26.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var27 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var27) <= 0) {
                                            str3 = "[Purchases] - " + se8Var27.name();
                                            str4 = (String) ah0Var.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var28 = se8.WARN;
                                        if (m23.a.compareTo(se8Var28) <= 0) {
                                            Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var29 = se8.WARN;
                                        if (m23.a.compareTo(se8Var29) <= 0) {
                                            Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var30 = se8.WARN;
                                        if (m23.a.compareTo(se8Var30) <= 0) {
                                            Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                        }
                        editorEdit.apply();
                        qe8Var = qe8.DEBUG;
                        skcVar = new skc(qe8Var, (byte) 11);
                        switch (ye8.a[qe8Var.ordinal()]) {
                            case 1:
                                se8Var11 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var11) <= 0) {
                                    Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 2:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 3:
                                se8Var12 = se8.WARN;
                                if (m23.a.compareTo(se8Var12) <= 0) {
                                    Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 4:
                                se8Var13 = se8.INFO;
                                if (m23.a.compareTo(se8Var13) <= 0) {
                                    Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 5:
                                se8Var14 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var14) <= 0) {
                                    Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 6:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case 7:
                                se8Var15 = se8.INFO;
                                if (m23.a.compareTo(se8Var15) <= 0) {
                                    Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 8:
                                se8Var16 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var16) <= 0) {
                                    Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 9:
                                se8Var17 = se8.DEBUG;
                                if (m23.a.compareTo(se8Var17) <= 0) {
                                    Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 10:
                                se8Var18 = se8.WARN;
                                if (m23.a.compareTo(se8Var18) <= 0) {
                                    Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 11:
                                se8Var19 = se8.WARN;
                                if (m23.a.compareTo(se8Var19) <= 0) {
                                    Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 12:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                se8Var20 = se8.WARN;
                                if (m23.a.compareTo(se8Var20) <= 0) {
                                    Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                                }
                                break;
                            case 14:
                                Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                    }
                    break;
                case 10:
                    se8 se8Var38 = se8.WARN;
                    if (m23.a.compareTo(se8Var38) <= 0) {
                        Log.w(bjb.l(se8Var38, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                    }
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj15 = arrayList.get(i);
                        i++;
                        str2 = (String) obj15;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                case 11:
                    se8 se8Var39 = se8.WARN;
                    if (m23.a.compareTo(se8Var39) <= 0) {
                        Log.w(bjb.l(se8Var39, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                    }
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj16 = arrayList.get(i);
                        i++;
                        str2 = (String) obj16;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj17 = arrayList.get(i);
                        i++;
                        str2 = (String) obj17;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var40 = se8.WARN;
                    if (m23.a.compareTo(se8Var40) <= 0) {
                        Log.w(bjb.l(se8Var40, new StringBuilder("[Purchases] - ")), (String) skcVar2.b());
                    }
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj18 = arrayList.get(i);
                        i++;
                        str2 = (String) obj18;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) skcVar2.b());
                    rkcVar = new rkc((Object) qe8Var3, (Object) arrayList, (byte) 8);
                    switch (iArr[qe8Var3.ordinal()]) {
                        case 1:
                            se8Var = se8.DEBUG;
                            if (m23.a.compareTo(se8Var) <= 0) {
                                Log.d(bjb.l(se8Var, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 3:
                            se8Var2 = se8.WARN;
                            if (m23.a.compareTo(se8Var2) <= 0) {
                                Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 4:
                            se8Var3 = se8.INFO;
                            if (m23.a.compareTo(se8Var3) <= 0) {
                                Log.i(bjb.l(se8Var3, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 5:
                            se8Var4 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var4) <= 0) {
                                Log.d(bjb.l(se8Var4, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case 7:
                            se8Var5 = se8.INFO;
                            if (m23.a.compareTo(se8Var5) <= 0) {
                                Log.i(bjb.l(se8Var5, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 8:
                            se8Var6 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var6) <= 0) {
                                Log.d(bjb.l(se8Var6, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 9:
                            se8Var7 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var7) <= 0) {
                                Log.d(bjb.l(se8Var7, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 10:
                            se8Var8 = se8.WARN;
                            if (m23.a.compareTo(se8Var8) <= 0) {
                                Log.w(bjb.l(se8Var8, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 11:
                            se8Var9 = se8.WARN;
                            if (m23.a.compareTo(se8Var9) <= 0) {
                                Log.w(bjb.l(se8Var9, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var10 = se8.WARN;
                            if (m23.a.compareTo(se8Var10) <= 0) {
                                Log.w(bjb.l(se8Var10, new StringBuilder("[Purchases] - ")), (String) rkcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    editorEdit = sharedPreferences.edit();
                    size = arrayList.size();
                    while (i < size) {
                        Object obj19 = arrayList.get(i);
                        i++;
                        str2 = (String) obj19;
                        obj = all.get(str2);
                        if (obj instanceof String) {
                            editorEdit.putString(str2, (String) obj);
                        } else if (obj instanceof Boolean) {
                            editorEdit.putBoolean(str2, ((Boolean) obj).booleanValue());
                        } else if (obj instanceof Integer) {
                            editorEdit.putInt(str2, ((Number) obj).intValue());
                        } else if (obj instanceof Long) {
                            editorEdit.putLong(str2, ((Number) obj).longValue());
                        } else if (obj instanceof Float) {
                            editorEdit.putFloat(str2, ((Number) obj).floatValue());
                        } else if (obj instanceof Set) {
                            editorEdit.putStringSet(str2, (Set) obj);
                        } else {
                            qe8Var2 = qe8.WARNING;
                            ah0Var = new ah0(qe8Var2, str2, obj, (byte) 20);
                            switch (ye8.a[qe8Var2.ordinal()]) {
                                case 1:
                                    se8Var21 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var21) <= 0) {
                                        str3 = "[Purchases] - " + se8Var21.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 2:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 3:
                                    se8Var22 = se8.WARN;
                                    if (m23.a.compareTo(se8Var22) <= 0) {
                                        Log.w("[Purchases] - " + se8Var22.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 4:
                                    se8Var23 = se8.INFO;
                                    if (m23.a.compareTo(se8Var23) <= 0) {
                                        Log.i("[Purchases] - " + se8Var23.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 5:
                                    se8Var24 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var24) <= 0) {
                                        str3 = "[Purchases] - " + se8Var24.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 6:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case 7:
                                    se8Var25 = se8.INFO;
                                    if (m23.a.compareTo(se8Var25) <= 0) {
                                        Log.i("[Purchases] - " + se8Var25.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 8:
                                    se8Var26 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var26) <= 0) {
                                        str3 = "[Purchases] - " + se8Var26.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 9:
                                    se8Var27 = se8.DEBUG;
                                    if (m23.a.compareTo(se8Var27) <= 0) {
                                        str3 = "[Purchases] - " + se8Var27.name();
                                        str4 = (String) ah0Var.b();
                                        Log.d(str3, str4);
                                    }
                                    break;
                                case 10:
                                    se8Var28 = se8.WARN;
                                    if (m23.a.compareTo(se8Var28) <= 0) {
                                        Log.w("[Purchases] - " + se8Var28.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 11:
                                    se8Var29 = se8.WARN;
                                    if (m23.a.compareTo(se8Var29) <= 0) {
                                        Log.w("[Purchases] - " + se8Var29.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 12:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                    se8Var30 = se8.WARN;
                                    if (m23.a.compareTo(se8Var30) <= 0) {
                                        Log.w("[Purchases] - " + se8Var30.name(), (String) ah0Var.b());
                                    }
                                    break;
                                case 14:
                                    Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                                    break;
                                default:
                                    throw new wv2();
                            }
                        }
                    }
                    editorEdit.apply();
                    qe8Var = qe8.DEBUG;
                    skcVar = new skc(qe8Var, (byte) 11);
                    switch (ye8.a[qe8Var.ordinal()]) {
                        case 1:
                            se8Var11 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var11) <= 0) {
                                Log.d(bjb.l(se8Var11, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 2:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 3:
                            se8Var12 = se8.WARN;
                            if (m23.a.compareTo(se8Var12) <= 0) {
                                Log.w(bjb.l(se8Var12, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 4:
                            se8Var13 = se8.INFO;
                            if (m23.a.compareTo(se8Var13) <= 0) {
                                Log.i(bjb.l(se8Var13, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 5:
                            se8Var14 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var14) <= 0) {
                                Log.d(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 6:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case 7:
                            se8Var15 = se8.INFO;
                            if (m23.a.compareTo(se8Var15) <= 0) {
                                Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 8:
                            se8Var16 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var16) <= 0) {
                                Log.d(bjb.l(se8Var16, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 9:
                            se8Var17 = se8.DEBUG;
                            if (m23.a.compareTo(se8Var17) <= 0) {
                                Log.d(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 10:
                            se8Var18 = se8.WARN;
                            if (m23.a.compareTo(se8Var18) <= 0) {
                                Log.w(bjb.l(se8Var18, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 11:
                            se8Var19 = se8.WARN;
                            if (m23.a.compareTo(se8Var19) <= 0) {
                                Log.w(bjb.l(se8Var19, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 12:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                            se8Var20 = se8.WARN;
                            if (m23.a.compareTo(se8Var20) <= 0) {
                                Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) skcVar.b());
                            }
                            break;
                        case 14:
                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                            break;
                        default:
                            qp3.c();
                            return;
                    }
                    break;
                default:
                    qp3.c();
                    return;
            }
        }
        SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
        editorEdit2.putInt("com.revenuecat.purchases.shared_preferences_version", 1);
        editorEdit2.apply();
    }

    public final synchronized Map k() {
        Map mapA0;
        JSONObject jSONObjectM = ((u54) this.t).m((String) ((cvg) this.u).getValue());
        if (jSONObjectM != null) {
            JSONObject jSONObject = jSONObjectM.getJSONObject("attributes");
            Iterator<String> itKeys = jSONObject.keys();
            itKeys.getClass();
            mapA0 = jk8.a0(new hgi(d9e.O(itKeys), new iqd((Object) jSONObject, (byte) 11)));
        } else {
            mapA0 = np4.q;
        }
        return mapA0;
    }

    public final synchronized Map l(String str) {
        Map map;
        str.getClass();
        map = (Map) k().get(str);
        if (map == null) {
            map = np4.q;
        }
        return map;
    }

    public final String m(t tVar, List list) {
        tVar.getClass();
        if (list == null || list.isEmpty() || !w(tVar)) {
            return null;
        }
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            k3b k3bVar = (k3b) obj;
            if (i > 0) {
                messageDigest.update((byte) 0);
            }
            byte[] bytes = ((String) k3bVar.t).getBytes(g52.a);
            bytes.getClass();
            messageDigest.update(bytes);
            arrayList.add(woi.a);
            i = i2;
        }
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        String strConcat = "";
        for (byte b : bArrDigest) {
            strConcat = strConcat.concat(String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
        }
        return ql2.R0(bn1.O(ql2.R0(list, ",", null, null, new rne((byte) 23), 30), "sha256", strConcat), ":", null, null, null, 62);
    }

    public final String n(String str) {
        String str2 = (String) this.u;
        Resources resources = (Resources) this.t;
        int identifier = resources.getIdentifier(str, "string", str2);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    public final synchronized LinkedHashMap o(String str) {
        str.getClass();
        return j(str, l(str));
    }

    public void p() {
        int i;
        TypedValue typedValue = new TypedValue();
        MainActivity mainActivity = (MainActivity) this.t;
        Resources.Theme theme = mainActivity.getTheme();
        theme.resolveAttribute(R.attr.windowSplashScreenBackground, typedValue, true);
        if (theme.resolveAttribute(R.attr.windowSplashScreenAnimatedIcon, typedValue, true)) {
            rpe.O(mainActivity, typedValue.resourceId);
        }
        theme.resolveAttribute(R.attr.splashScreenIconSize, typedValue, true);
        if (!theme.resolveAttribute(R.attr.postSplashScreenTheme, typedValue, true) || (i = typedValue.resourceId) == 0) {
            return;
        }
        mainActivity.setTheme(i);
    }

    public final nfl q(Activity activity, xdd xddVar) {
        if (xddVar.b()) {
            return leg.l0(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", xddVar.a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        jyg jygVar = new jyg();
        intent.putExtra("result_receiver", new vtk((Handler) this.u, jygVar));
        activity.startActivity(intent);
        return jygVar.a;
    }

    public final synchronized void r(String str, oj8 oj8Var) {
        Map mapSingletonMap;
        str.getClass();
        Map mapK = k();
        Map map = (Map) mapK.get(str);
        if (map == null) {
            map = np4.q;
        }
        LinkedHashMap linkedHashMapX0 = oj8Var.x0(map);
        if (linkedHashMapX0.equals(map)) {
            return;
        }
        if (linkedHashMapX0.isEmpty()) {
            mapSingletonMap = jk8.T(str, mapK);
        } else if (mapK.isEmpty()) {
            mapSingletonMap = Collections.singletonMap(str, linkedHashMapX0);
            mapSingletonMap.getClass();
        } else {
            LinkedHashMap linkedHashMap = new LinkedHashMap(mapK);
            linkedHashMap.put(str, linkedHashMapX0);
            mapSingletonMap = linkedHashMap;
        }
        s(mapSingletonMap);
    }

    public final void s(Map map) {
        u54 u54Var = (u54) this.t;
        String str = (String) ((cvg) this.u).getValue();
        String string = e9e.I(map).toString();
        string.getClass();
        u54Var.u(str, string);
    }

    public final v4g t(bck bckVar) {
        v4g v4gVarQ;
        bckVar.getClass();
        synchronized (this.u) {
            v4gVarQ = ((vgl) this.t).q(bckVar);
        }
        return v4gVarQ;
    }

    public final nfl u() {
        u3l u3lVar = (u3l) this.t;
        String str = u3lVar.b;
        m37 m37Var = u3l.c;
        m37Var.a("requestInAppReview (%s)", str);
        yel yelVar = u3lVar.a;
        if (yelVar == null) {
            Object[] objArr = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", m37.c(m37Var.a, "Play Store app is either not installed or not the official version", objArr));
            }
            return leg.k0(new wdd());
        }
        jyg jygVar = new jyg();
        vyk vykVar = new vyk(u3lVar, jygVar, jygVar);
        yelVar.a().post(new r9l(yelVar, vykVar.b(), jygVar, vykVar));
        return jygVar.a;
    }

    public void v(th8 th8Var) {
        this.u = th8Var;
        View viewFindViewById = ((MainActivity) this.t).findViewById(android.R.id.content);
        viewFindViewById.getViewTreeObserver().addOnPreDrawListener(new m2g(this, viewFindViewById));
    }

    public final boolean w(t tVar) {
        tVar.getClass();
        if ((tVar instanceof jq4) || tVar.equals(lq4.x) || tVar.equals(lq4.y) || (tVar instanceof kq4) || tVar.equals(lq4.w) || tVar.equals(lq4.z) || tVar.equals(lq4.A) || (tVar instanceof mq4) || (tVar instanceof nq4)) {
            e77 e77Var = (e77) this.t;
            if (!e77Var.equals(i2f.h)) {
                if (e77Var instanceof j2f) {
                    return true;
                }
                qp3.c();
                return false;
            }
        } else if (!(tVar instanceof iq4) && !(tVar instanceof oq4) && !tVar.equals(pq4.x) && !tVar.equals(pq4.y) && !tVar.equals(pq4.w) && !(tVar instanceof qq4) && !(tVar instanceof hq4) && !tVar.equals(pq4.z) && !tVar.equals(pq4.B) && !tVar.equals(pq4.A)) {
            qp3.c();
            return false;
        }
        return false;
    }

    public final void x(v4g v4gVar, dvg dvgVar) {
        v4gVar.getClass();
        pck pckVar = (pck) this.u;
        pckVar.a.execute(new dy1(this, v4gVar, dvgVar, (byte) 9));
    }

    public final void y(v4g v4gVar, int i) {
        v4gVar.getClass();
        pck pckVar = (pck) this.u;
        pckVar.a.execute(new dag((ssb) this.t, v4gVar, false, i));
    }

    public final v4g z(bck bckVar) {
        v4g v4gVarV;
        synchronized (this.u) {
            v4gVarV = ((vgl) this.t).v(bckVar);
        }
        return v4gVarV;
    }

    public y9e(y9e y9eVar, jyg jygVar) {
        this.q = (byte) 15;
        this.u = y9eVar;
        this.t = jygVar;
    }

    public /* synthetic */ y9e(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    public y9e(Context context, l7l l7lVar) {
        this.q = (byte) 18;
        b13 b13Var = new b13();
        try {
            rhi.b(context);
            b13Var.b = rhi.a().c(bu1.e).a("PLAY_BILLING_LIBRARY", new bq4("proto"), new dvg((byte) 25));
        } catch (Throwable unused) {
            b13Var.a = true;
        }
        this.u = b13Var;
        this.t = l7lVar;
    }

    public y9e(b0l b0lVar, int i) {
        this.q = (byte) 22;
        this.u = b0lVar;
        this.t = new AtomicReferenceArray(i);
    }

    public y9e(u3l u3lVar) {
        this.q = (byte) 17;
        this.u = new Handler(Looper.getMainLooper());
        this.t = u3lVar;
    }

    public y9e(e77 e77Var, k90 k90Var, String str) {
        this.q = (byte) 3;
        str.getClass();
        this.t = e77Var;
        this.u = str;
    }

    public y9e(Context context, byte b) {
        this.q = b;
        switch (b) {
            case 6:
                ual.p(context);
                Resources resources = context.getResources();
                this.t = resources;
                this.u = resources.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
                break;
            default:
                SharedPreferences sharedPreferences = context.getSharedPreferences("com_revenuecat_purchases_preferences", 0);
                sharedPreferences.getClass();
                cvg cvgVar = new cvg(new cb2(context, (byte) 5));
                this.t = sharedPreferences;
                this.u = cvgVar;
                break;
        }
    }

    public y9e(u54 u54Var, byte b) {
        this.q = b;
        switch (b) {
            case 8:
                this.t = u54Var;
                this.u = new Object();
                break;
            default:
                this.t = u54Var;
                this.u = new cvg(new qs7(this, (byte) 28));
                break;
        }
    }

    public y9e(ssb ssbVar, pck pckVar) {
        this.q = (byte) 13;
        ssbVar.getClass();
        pckVar.getClass();
        this.t = ssbVar;
        this.u = pckVar;
    }

    public y9e(vgl vglVar) {
        this.q = (byte) 10;
        this.t = vglVar;
        this.u = new Object();
    }

    public /* synthetic */ y9e(byte b, boolean z) {
        this.q = b;
    }

    public y9e(MainActivity mainActivity) {
        this.q = (byte) 5;
        this.t = mainActivity;
        this.u = new vbd((byte) 10);
    }
}
