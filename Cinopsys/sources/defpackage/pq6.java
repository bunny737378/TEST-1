package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class pq6 implements zdg, xzc, lgc, j4g, ix1, imc, fnd {
    public final /* synthetic */ byte q;
    public Object t;
    public Object u;

    public pq6(byte b) {
        this.q = b;
        switch (b) {
            case 7:
                this.u = new v4a();
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                this.t = new y3a();
                this.u = new y3a();
                break;
            case 16:
                this.t = new AtomicInteger();
                this.u = new AtomicInteger();
                break;
            case 17:
                this.t = new h4a(0, new ci7[16]);
                break;
            default:
                zji zjiVar = ick.i;
                Float fValueOf = Float.valueOf(0.0f);
                this.u = new c30(zjiVar, fValueOf, (j30) zjiVar.a.j(fValueOf), Long.MIN_VALUE, Long.MIN_VALUE, false);
                break;
        }
    }

    public static Object l(up6 up6Var, Throwable th, mq6 mq6Var) {
        Object acdVar;
        CancellationException cancellationExceptionB;
        w97 w97Var = (w97) ick.X(up6Var.i());
        try {
            al0 al0Var = se4.a;
            j23 attributes = up6Var.N().getAttributes();
            al0 al0Var2 = se4.b;
            attributes.getClass();
            al0Var2.getClass();
            if (attributes.c().containsKey(al0Var2)) {
                zs1.a.getClass();
                acdVar = ys1.b;
            } else {
                while (up6Var instanceof qz3) {
                    up6Var = null;
                }
                if (up6Var instanceof cx3) {
                    acdVar = ((cx3) up6Var).y;
                } else if (up6Var instanceof rmd) {
                    zs1.a.getClass();
                    acdVar = ys1.b;
                } else {
                    acdVar = null;
                }
            }
        } catch (Throwable th2) {
            acdVar = new acd(th2);
        }
        if (acdVar instanceof acd) {
            acdVar = null;
        }
        zs1 zs1Var = (zs1) acdVar;
        woi woiVar = woi.a;
        if (th == null) {
            boolean z = false;
            if (zs1Var != null && zs1Var.i()) {
                z = true;
            }
            Throwable thB = zs1Var != null ? zs1Var.b() : null;
            if (z && thB == null) {
                w97Var.g0(woiVar);
            } else {
                cancellationExceptionB = thB instanceof CancellationException ? (CancellationException) thB : null;
                if (cancellationExceptionB == null) {
                    cancellationExceptionB = v76.b("Response body was abandoned", thB);
                }
                w97Var.H(cancellationExceptionB);
            }
        } else {
            cancellationExceptionB = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionB == null) {
                cancellationExceptionB = v76.b("Exception occurred during request execution", th);
            }
            w97Var.H(cancellationExceptionB);
        }
        if (zs1Var != null) {
            try {
                d26.k(zs1Var);
            } catch (Throwable unused) {
            }
        }
        Object objV = w97Var.v(mq6Var);
        return objV == jc3.q ? objV : woiVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [rr9] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [h4a] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public static void q(ci7 ci7Var) {
        if (ci7Var.i0 > 0) {
            if (ci7Var.Z.d == yh7.w && !ci7Var.q() && !ci7Var.r() && !ci7Var.j0 && ci7Var.K()) {
                rr9 rr9Var = (rr9) ci7Var.Y.g;
                if ((rr9Var.v & 256) != 0) {
                    while (rr9Var != null) {
                        if ((rr9Var.u & 256) != 0) {
                            ?? K = rr9Var;
                            ?? h4aVar = 0;
                            while (K != 0) {
                                if (K instanceof r26) {
                                    r26 r26Var = (r26) K;
                                    r26Var.h(rn3.P(r26Var, 256));
                                } else if ((K.u & 256) != 0 && (K instanceof sz3)) {
                                    rr9 rr9Var2 = ((sz3) K).H;
                                    int i = 0;
                                    K = K;
                                    h4aVar = h4aVar;
                                    while (rr9Var2 != null) {
                                        if ((rr9Var2.u & 256) != 0) {
                                            i++;
                                            h4aVar = h4aVar;
                                            if (i == 1) {
                                                K = rr9Var2;
                                            } else {
                                                if (h4aVar == 0) {
                                                    h4aVar = new h4a(0, new rr9[16]);
                                                }
                                                if (K != 0) {
                                                    h4aVar.b(K);
                                                    K = 0;
                                                }
                                                h4aVar.b(rr9Var2);
                                            }
                                        }
                                        rr9Var2 = rr9Var2.x;
                                        K = K;
                                        h4aVar = h4aVar;
                                    }
                                    if (i != 1) {
                                    }
                                }
                                K = rn3.K(h4aVar);
                            }
                        }
                        if ((rr9Var.v & 256) == 0) {
                            break;
                        } else {
                            rr9Var = rr9Var.x;
                        }
                    }
                }
            }
            ci7Var.h0 = false;
            h4a h4aVarA = ci7Var.A();
            Object[] objArr = h4aVarA.q;
            int i2 = h4aVarA.u;
            for (int i3 = 0; i3 < i2; i3++) {
                q((ci7) objArr[i3]);
            }
        }
    }

    public final void A(ar0 ar0Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", ar0Var.a);
            jSONObject.put("Status", lra.E(ar0Var.b));
            jSONObject.put("AuthToken", ar0Var.c);
            jSONObject.put("RefreshToken", ar0Var.d);
            jSONObject.put("TokenCreationEpochInSecs", ar0Var.f);
            jSONObject.put("ExpiresInSecs", ar0Var.e);
            jSONObject.put("FisError", ar0Var.g);
            nd5 nd5Var = (nd5) this.u;
            nd5Var.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", nd5Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(w())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public final boolean B() {
        return !(((Number) ((c30) this.u).t.getValue()).floatValue() == 0.0f);
    }

    public final void C(Bundle bundle) {
        bnd bndVar = (bnd) this.t;
        cnd cndVar = bndVar.a;
        if (!bndVar.e) {
            bndVar.a();
        }
        if (cndVar.h().i.compareTo(ds7.v) >= 0) {
            w46.r("performRestore cannot be called when owner is ", cndVar.h().i);
            return;
        }
        if (bndVar.g) {
            ds.r("SavedStateRegistry was already restored.");
            return;
        }
        Bundle bundle2 = null;
        if (bundle != null && bundle.containsKey("androidx.lifecycle.BundlableSavedStateRegistry.key")) {
            Bundle bundle3 = bundle.getBundle("androidx.lifecycle.BundlableSavedStateRegistry.key");
            if (bundle3 == null) {
                n7b.W("androidx.lifecycle.BundlableSavedStateRegistry.key");
                throw null;
            }
            bundle2 = bundle3;
        }
        bndVar.f = bundle2;
        bndVar.g = true;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x006d A[LOOP:0: B:10:0x002b->B:20:0x006d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:32:0x0070 A[EDGE_INSN: B:32:0x0070->B:21:0x0070 BREAK  A[LOOP:0: B:10:0x002b->B:20:0x006d], SYNTHETIC] */
    public final void D(Bundle bundle) {
        bnd bndVar = (bnd) this.t;
        Bundle bundleV = jn4.v((k3b[]) Arrays.copyOf(new k3b[0], 0));
        Bundle bundle2 = bndVar.f;
        if (bundle2 != null) {
            bundleV.putAll(bundle2);
        }
        synchronized (bndVar.c) {
            y3a y3aVar = bndVar.d;
            Object[] objArr = y3aVar.b;
            Object[] objArr2 = y3aVar.c;
            long[] jArr = y3aVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                int i4 = (i << 3) + i3;
                                String str = (String) objArr[i4];
                                Bundle bundleA = ((and) objArr2[i4]).a();
                                str.getClass();
                                bundleV.putBundle(str, bundleA);
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        if (bundleV.isEmpty()) {
            return;
        }
        bundle.putBundle("androidx.lifecycle.BundlableSavedStateRegistry.key", bundleV);
    }

    public final void E(List list, boolean z, String str, kob kobVar, boolean z2, ut5 ut5Var, ut5 ut5Var2) {
        kobVar.getClass();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            wag wagVar = (wag) it.next();
            ((vg1) this.t).o(wagVar.g(), ql2.D1(wagVar.b()), new wob(wagVar, this, z, str, kobVar, z2, ut5Var, ut5Var2), new wob(this, wagVar, z, str, kobVar, z2, ut5Var, ut5Var2));
        }
    }

    @Override // defpackage.xzc
    public final void F(ujc ujcVar) {
        ujcVar.getClass();
    }

    public final ar0 G() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(w());
            while (true) {
                try {
                    int i = fileInputStream.read(bArr, 0, 16384);
                    if (i < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        int iOptInt = jSONObject.optInt("Status", 0);
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i2 = ar0.h;
        byte b = (byte) (((byte) (0 | 2)) | 1);
        int i3 = lra.F(5)[iOptInt];
        if (i3 == 0) {
            vbd.s("Null registrationStatus");
            return null;
        }
        byte b2 = (byte) (((byte) (b | 2)) | 1);
        if (b2 == 3 && i3 != 0) {
            return new ar0(i3, jOptLong2, jOptLong, strOptString, strOptString2, strOptString3, strOptString4);
        }
        StringBuilder sb = new StringBuilder();
        if (i3 == 0) {
            sb.append(" registrationStatus");
        }
        if ((b2 & 1) == 0) {
            sb.append(" expiresInSecs");
        }
        if ((b2 & 2) == 0) {
            sb.append(" tokenCreationEpochInSecs");
        }
        ds.r(tb2.o("Missing required properties:", sb));
        return null;
    }

    public final void H(String str, and andVar) {
        bnd bndVar = (bnd) this.t;
        synchronized (bndVar.c) {
            if (bndVar.d.b(str)) {
                throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
            }
            bndVar.d.m(str, andVar);
        }
    }

    public final void I(f56 f56Var) {
        j56 j56Var = (j56) this.t;
        f56 f56Var2 = (f56) this.u;
        if (f56Var2 != null) {
            f56Var = f56Var2;
        }
        v06[] v06VarArr = kz5.a;
        if (j56Var != null && !j56Var.s && f56Var != null) {
            f56Var.a(j56Var);
        }
        this.t = null;
        this.u = null;
    }

    public final void J() {
        if (!((bnd) this.t).h) {
            ds.r("Can not perform this action after onSaveInstanceState");
            return;
        }
        z0d z0dVar = (z0d) this.u;
        if (z0dVar == null) {
            z0dVar = new z0d(this);
        }
        this.u = z0dVar;
        try {
            cq7.class.getDeclaredConstructor(null);
            z0d z0dVar2 = (z0d) this.u;
            if (z0dVar2 != null) {
                z0dVar2.b(cq7.class.getName());
            }
        } catch (NoSuchMethodException e) {
            throw new IllegalArgumentException("Class " + cq7.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e);
        }
    }

    public final void K() {
        p4g p4gVar = (p4g) this.t;
        j30 j30Var = null;
        if (p4gVar != null) {
            p4gVar.l(null);
        }
        this.u = new c30(ick.i, Float.valueOf(0.0f), j30Var, 60);
    }

    public final void L(kg2 kg2Var, id7 id7Var) {
        id7Var.getClass();
        ((ArrayList) this.u).add(new k3b(kg2Var, id7Var));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void M(float f, w04 w04Var, hc3 hc3Var) {
        if (f <= w04Var.y0(1.0f)) {
            return;
        }
        syf syfVarR = xw2.r();
        ja3 ja3Var = null;
        Object[] objArr = 0;
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            float fFloatValue = ((Number) ((c30) this.u).t.getValue()).floatValue();
            p4g p4gVar = (p4g) this.t;
            if (p4gVar != null) {
                p4gVar.l(null);
            }
            c30 c30Var = (c30) this.u;
            if (c30Var.x) {
                this.u = leg.X(c30Var, fFloatValue - f, 0.0f, 30);
            } else {
                this.u = new c30(ick.i, Float.valueOf(-f), objArr == true ? 1 : 0, 60);
            }
            this.t = i53.A(hc3Var, null, null, new l26(this, ja3Var, (byte) 9), 3);
        } finally {
            xw2.x(syfVarR, syfVarU, gt5VarE);
        }
    }

    public final void N(ut9 ut9Var) {
        y3a y3aVar = (y3a) this.t;
        Object objG = ((y3a) this.u).g(ut9Var);
        if (objG != null) {
            byte b = 6;
            if (!(objG instanceof p3a)) {
                f2a.c(y3aVar, (st9) objG, new o69(ut9Var, b));
                return;
            }
            p3a p3aVar = (p3a) objG;
            Object[] objArr = p3aVar.a;
            int i = p3aVar.b;
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                obj.getClass();
                f2a.c(y3aVar, (st9) obj, new o69(ut9Var, b));
            }
        }
    }

    @Override // defpackage.imc
    public final void a(hmc hmcVar, int i) throws IOException {
        int[] iArr = (int[]) this.u;
        try {
            hmcVar.read((byte[]) this.t, iArr[0], i);
            iArr[0] = iArr[0] + i;
        } finally {
            hmcVar.close();
        }
    }

    @Override // defpackage.zdg
    public final void b(ydg ydgVar) {
        l3a l3aVar = (l3a) this.u;
        l3aVar.a();
        q3a q3aVar = ydgVar.q;
        Object[] objArr = q3aVar.b;
        long[] jArr = q3aVar.c;
        int i = q3aVar.e;
        while (i != Integer.MAX_VALUE) {
            int i2 = (int) ((jArr[i] >> 31) & 2147483647L);
            Object obj = objArr[i];
            Object objB = ((km7) this.t).b(obj);
            int iD = l3aVar.d(objB);
            int i3 = iD >= 0 ? l3aVar.c[iD] : 0;
            if (i3 == 7) {
                ydgVar.remove(obj);
            } else {
                l3aVar.g(i3 + 1, objB);
            }
            i = i2;
        }
    }

    @Override // defpackage.fnd
    public final Object c(Object obj) {
        return ((gt5) this.u).j(obj);
    }

    public final void d(String str, Object obj) {
        int length = str.length();
        String strValueOf = String.valueOf(obj);
        ((ArrayList) this.t).add(bjb.t(new StringBuilder(length + 1 + strValueOf.length()), str, "=", strValueOf));
    }

    @Override // defpackage.fnd
    public final Object e(bkd bkdVar, Object obj) {
        return ((ut5) this.t).p(bkdVar, obj);
    }

    @Override // defpackage.ix1
    public final void f(cx1 cx1Var, obd obdVar) {
        if (((uyc) cx1Var).J) {
            return;
        }
        ((fy1) this.u).f(obdVar);
    }

    public final void g(bm2 bm2Var) {
        Object next;
        kg2 kg2Var;
        ArrayList arrayList = (ArrayList) this.u;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            k3b k3bVar = (k3b) obj;
            kg2 kg2Var2 = (kg2) k3bVar.q;
            id7 id7Var = (id7) k3bVar.t;
            kg2 kg2Var3 = (kg2) this.t;
            kg2Var2.getClass();
            id7Var.getClass();
            id7Var.getClass();
            String strA = id7Var.e().a();
            HashMap map = (HashMap) bm2Var.u;
            Object map2 = map.get(kg2Var3);
            if (map2 == null) {
                map2 = new HashMap();
                map.put(kg2Var3, map2);
            }
            Map map3 = (Map) map2;
            HashMap map4 = (HashMap) bm2Var.w;
            Object map5 = map4.get(kg2Var3);
            if (map5 == null) {
                map5 = new HashMap();
                map4.put(kg2Var3, map5);
            }
            Map map6 = (Map) map5;
            id7 id7Var2 = (id7) map3.get(kg2Var2);
            if (id7Var2 != null && !id7Var2.equals(id7Var)) {
                throw new pt3(kg2Var3, kg2Var2);
            }
            id7 id7Var3 = (id7) map6.get(strA);
            if (id7Var3 == null || id7Var3.equals(id7Var)) {
                map3.put(kg2Var2, id7Var);
                map6.put(strA, id7Var);
            } else {
                Iterator it = ((Iterable) ql2.C0(map3.entrySet()).b).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((Map.Entry) next).getValue() != id7Var3);
                Map.Entry entry = (Map.Entry) next;
                if (entry != null && (kg2Var = (kg2) entry.getKey()) != null) {
                    throw new IllegalArgumentException("Multiple polymorphic serializers in a scope of '" + kg2Var3 + "' have the same serial name '" + strA + "': " + id7Var + " for '" + kg2Var2 + "' and " + id7Var3 + " for '" + kg2Var + '\'');
                }
                w46.i(strA, " is registered in the module but no Kotlin class is associated with it.", "Name ");
            }
        }
    }

    @Override // defpackage.kgc
    public final Object get() {
        switch (this.q) {
            case 9:
                return new kl9((Context) ((vgl) this.t).t, (ai2) ((tg3) this.u).get());
            default:
                evg evgVar = new evg((byte) 5);
                evg evgVar2 = new evg((byte) 4);
                Object obj = ((tg3) this.t).get();
                lgc lgcVar = (lgc) this.u;
                return new ijd(evgVar, evgVar2, jq0.f, (xod) obj, lgcVar);
        }
    }

    @Override // defpackage.ix1
    public final void h(cx1 cx1Var, IOException iOException) {
        fy1 fy1Var = (fy1) this.u;
        if (fy1Var.v() instanceof iy1) {
            return;
        }
        ty2 ty2Var = (ty2) this.t;
        if (iOException instanceof qbg) {
            Throwable cause = iOException.getCause();
            if (cause != null) {
                iOException = cause;
            }
        } else if (iOException instanceof SocketTimeoutException) {
            String message = iOException.getMessage();
            iOException = (message == null || !xcg.K0(message, "connect", true)) ? xq6.b(ty2Var, iOException) : xq6.a(ty2Var, iOException);
        }
        fy1Var.f(new acd(iOException));
    }

    @Override // defpackage.j4g
    public final StackTraceElement[] i(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        j4g[] j4gVarArr = (j4g[]) this.t;
        StackTraceElement[] stackTraceElementArrI = stackTraceElementArr;
        for (int i = 0; i < 1; i++) {
            j4g j4gVar = j4gVarArr[i];
            if (stackTraceElementArrI.length <= 1024) {
                break;
            }
            stackTraceElementArrI = j4gVar.i(stackTraceElementArr);
        }
        return stackTraceElementArrI.length > 1024 ? ((xw2) this.u).i(stackTraceElementArrI) : stackTraceElementArrI;
    }

    @Override // defpackage.zdg
    public final boolean j(Object obj, Object obj2) {
        km7 km7Var = (km7) this.t;
        return e77.i(km7Var.b(obj), km7Var.b(obj2));
    }

    public final synchronized void k(String str, id8 id8Var) {
        str.getClass();
        String strB0 = ual.b0(str);
        if (((SharedPreferences) this.t).contains("local_transaction_metadata_".concat(strB0))) {
            se8 se8Var = se8.DEBUG;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.d("[Purchases] - " + se8Var.name(), "Purchase data already cached for token: " + str + ". Skipping cache.");
            }
            return;
        }
        try {
            String strConcat = "local_transaction_metadata_".concat(strB0);
            String strC = ((ha7) this.u).c(id8.Companion.serializer(), id8Var);
            SharedPreferences.Editor editorEdit = ((SharedPreferences) this.t).edit();
            editorEdit.putString(strConcat, strC);
            editorEdit.apply();
            se8 se8Var2 = se8.DEBUG;
            if (m23.a.compareTo(se8Var2) <= 0) {
                Log.d("[Purchases] - " + se8Var2.name(), "Local transaction metadata cache updated");
            }
        } catch (o9e e) {
            Log.e("[Purchases] - ERROR", "Failed to serialize local transaction metadata", e);
        }
    }

    @Override // defpackage.xzc
    public final void m(pl3 pl3Var) {
        pl3Var.getClass();
    }

    public final synchronized void n(Set set) {
        if (set.isEmpty()) {
            return;
        }
        Set set2 = set;
        ArrayList arrayList = new ArrayList(rl2.t0(set2, 10));
        Iterator it = set2.iterator();
        while (it.hasNext()) {
            arrayList.add(ual.b0((String) it.next()));
        }
        SharedPreferences.Editor editorEdit = ((SharedPreferences) this.t).edit();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = "local_transaction_metadata_" + ((String) obj);
            if (((SharedPreferences) this.t).contains(str)) {
                editorEdit.remove(str);
                i++;
            }
        }
        editorEdit.apply();
        if (i > 0) {
            se8 se8Var = se8.VERBOSE;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.v("[Purchases] - " + se8Var.name(), "Cleared local transaction metadata for " + i + " token(s)");
            }
        } else {
            se8 se8Var2 = se8.DEBUG;
            if (m23.a.compareTo(se8Var2) <= 0) {
                Log.d("[Purchases] - " + se8Var2.name(), "No transaction metadata found to clear from local cache.");
            }
        }
    }

    public final Bundle o(String str) {
        Bundle bundle;
        bnd bndVar = (bnd) this.t;
        if (!bndVar.g) {
            ds.r("You can 'consumeRestoredStateForKey' only after the corresponding component has moved to the 'CREATED' state");
            return null;
        }
        Bundle bundle2 = bndVar.f;
        if (bundle2 == null) {
            return null;
        }
        if (bundle2.containsKey(str)) {
            bundle = bundle2.getBundle(str);
            if (bundle == null) {
                n7b.W(str);
                throw null;
            }
        } else {
            bundle = null;
        }
        bundle2.remove(str);
        if (bundle2.isEmpty()) {
            bndVar.f = null;
        }
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p() {
        Object[] objArr;
        h4a h4aVar = (h4a) this.t;
        Arrays.sort(h4aVar.q, 0, h4aVar.u, uoa.t);
        int i = h4aVar.u;
        ci7[] ci7VarArr = (ci7[]) this.u;
        if (ci7VarArr != null) {
            int length = ci7VarArr.length;
            objArr = ci7VarArr;
            if (length < i) {
                objArr = new ci7[Math.max(16, i)];
            }
        } else {
            objArr = new ci7[Math.max(16, i)];
        }
        this.u = null;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = h4aVar.q[i2];
        }
        h4aVar.i();
        while (true) {
            i--;
            if (-1 >= i) {
                this.u = objArr;
                return;
            }
            ci7 ci7Var = objArr[i];
            ci7Var.getClass();
            if (ci7Var.h0) {
                q(ci7Var);
            }
            objArr[i] = 0;
        }
    }

    public final void r(yh2 yh2Var, ByteArrayOutputStream byteArrayOutputStream) {
        HashMap map = (HashMap) this.t;
        bgc bgcVar = new bgc(byteArrayOutputStream, map, (HashMap) this.u);
        nka nkaVar = (nka) map.get(yh2.class);
        if (nkaVar != null) {
            nkaVar.a(yh2Var, bgcVar);
        } else {
            throw new cq4("No encoder for " + yh2.class);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0093 A[Catch: CancellationException -> 0x00b8, PHI: r9 r11
      0x0093: PHI (r9v8 up6) = (r9v7 up6), (r9v7 up6), (r9v10 up6) binds: [B:39:0x0091, B:36:0x0084, B:24:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x0093: PHI (r11v10 java.lang.Object) = (r11v6 java.lang.Object), (r11v9 java.lang.Object), (r11v1 java.lang.Object) binds: [B:39:0x0091, B:36:0x0084, B:24:0x0049] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00b8, blocks: (B:18:0x003c, B:50:0x00b7, B:21:0x0043, B:40:0x0093, B:46:0x00a5, B:27:0x004f, B:32:0x0060, B:30:0x0056, B:24:0x0049, B:33:0x0063, B:35:0x0067, B:38:0x0087, B:44:0x00a3), top: B:54:0x0024, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [pq6] */
    /* JADX WARN: Type inference failed for: r9v3, types: [up6] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Object] */
    public final Object s(c60 c60Var, la3 la3Var) throws Throwable {
        mq6 mq6Var;
        up6 up6Var;
        if (la3Var instanceof mq6) {
            mq6Var = (mq6) la3Var;
            int i = mq6Var.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                mq6Var.B = i - Integer.MIN_VALUE;
            } else {
                mq6Var = new mq6(this, la3Var);
            }
        } else {
            mq6Var = new mq6(this, la3Var);
        }
        Object objT = mq6Var.z;
        int i2 = mq6Var.B;
        ja3 ja3Var = null;
        jc3 jc3Var = jc3.q;
        try {
            try {
                if (i2 == 0) {
                    d26.N(objT);
                    mq6Var.v = c60Var;
                    mq6Var.B = 1;
                    objT = t(mq6Var);
                    if (objT != jc3Var) {
                    }
                    return jc3Var;
                }
                if (i2 == 1) {
                    c60Var = mq6Var.v;
                    d26.N(objT);
                } else {
                    if (i2 != 2 && i2 != 3) {
                        if (i2 == 4) {
                            Object obj = mq6Var.x;
                            d26.N(objT);
                            return obj;
                        }
                        if (i2 != 5) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        Throwable th = mq6Var.y;
                        d26.N(objT);
                        throw th;
                    }
                    up6Var = mq6Var.w;
                    d26.N(objT);
                }
                mq6Var.v = null;
                mq6Var.w = null;
                mq6Var.x = objT;
                mq6Var.B = 4;
                this = l(up6Var, null, mq6Var);
                if (this != jc3Var) {
                    return objT;
                }
                return jc3Var;
                up6Var = (up6) objT;
                if (wc4.a) {
                    wb3 wb3VarR = up6Var.i().R(xe8.L);
                    wb3VarR.getClass();
                    nq6 nq6Var = new nq6((byte) 0, ja3Var, (Object) c60Var, (Object) up6Var);
                    mq6Var.v = null;
                    mq6Var.w = up6Var;
                    mq6Var.B = 2;
                    objT = i53.T(wb3VarR, nq6Var, mq6Var);
                    if (objT != jc3Var) {
                        mq6Var.v = null;
                        mq6Var.w = null;
                        mq6Var.x = objT;
                        mq6Var.B = 4;
                        this = l(up6Var, null, mq6Var);
                        if (this != jc3Var) {
                            return objT;
                        }
                    }
                } else {
                    mq6Var.v = null;
                    mq6Var.w = up6Var;
                    mq6Var.B = 3;
                    objT = c60Var.p(up6Var, mq6Var);
                    if (objT != jc3Var) {
                        mq6Var.v = null;
                        mq6Var.w = null;
                        mq6Var.x = objT;
                        mq6Var.B = 4;
                        this = l(up6Var, null, mq6Var);
                        if (this != jc3Var) {
                            return objT;
                        }
                    }
                }
                return jc3Var;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    mq6Var.v = null;
                    mq6Var.w = null;
                    mq6Var.x = null;
                    mq6Var.y = th3;
                    mq6Var.B = 5;
                    if (l(this, th2, mq6Var) != jc3Var) {
                        throw th3;
                    }
                }
            }
        } catch (CancellationException e) {
            throw lt4.P(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(la3 la3Var) throws Throwable {
        oq6 oq6Var;
        if (la3Var instanceof oq6) {
            oq6Var = (oq6) la3Var;
            int i = oq6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                oq6Var.x = i - Integer.MIN_VALUE;
            } else {
                oq6Var = new oq6(this, la3Var);
            }
        } else {
            oq6Var = new oq6(this, la3Var);
        }
        Object objC = oq6Var.v;
        int i2 = oq6Var.x;
        try {
            if (i2 == 0) {
                d26.N(objC);
                ip6 ip6Var = new ip6();
                ip6 ip6Var2 = (ip6) this.t;
                ip6Var.e = ip6Var2.e;
                ip6Var.b(ip6Var2);
                al0 al0Var = se4.a;
                ip6Var.f.e(se4.a, woi.a);
                jn6 jn6Var = (jn6) this.u;
                oq6Var.x = 1;
                objC = jn6Var.c(ip6Var, oq6Var);
                jc3 jc3Var = jc3.q;
                if (objC == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (i2 != 1) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(objC);
            }
            return ((ln6) objC).d();
        } catch (CancellationException e) {
            throw lt4.P(e);
        }
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                return "HttpStatement[" + ((ip6) this.t).a + ']';
            case 14:
                StringBuilder sb = new StringBuilder(100);
                sb.append(this.u.getClass().getSimpleName());
                sb.append('{');
                ArrayList arrayList = (ArrayList) this.t;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    sb.append((String) arrayList.get(i));
                    if (i < size - 1) {
                        sb.append(", ");
                    }
                }
                sb.append('}');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    /* JADX WARN: Code duplicated, block: B:17:0x0046  */
    /* JADX WARN: Code duplicated, block: B:20:0x0059  */
    public final CctBackendFactory u(String str) {
        Bundle bundle;
        Object obj;
        Map map = (Map) this.u;
        if (map == null) {
            Context context = (Context) this.t;
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager == null) {
                    Log.w("BackendRegistry", "Context has no PackageManager.");
                } else {
                    ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128);
                    if (serviceInfo == null) {
                        Log.w("BackendRegistry", "TransportBackendDiscovery has no service info.");
                    } else {
                        bundle = serviceInfo.metaData;
                    }
                    if (bundle == null) {
                        Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                        map = Collections.EMPTY_MAP;
                    } else {
                        HashMap map2 = new HashMap();
                        for (String str2 : bundle.keySet()) {
                            obj = bundle.get(str2);
                            if (!(obj instanceof String) && str2.startsWith("backend:")) {
                                for (String str3 : ((String) obj).split(",", -1)) {
                                    String strTrim = str3.trim();
                                    if (!strTrim.isEmpty()) {
                                        map2.put(strTrim, str2.substring(8));
                                    }
                                }
                            }
                        }
                        map = map2;
                    }
                    this.u = map;
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.w("BackendRegistry", "Application info not found.");
            }
            bundle = null;
            if (bundle == null) {
                Log.w("BackendRegistry", "Could not retrieve metadata, returning empty list of transport backends.");
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map3 = new HashMap();
                while (r6.hasNext()) {
                    obj = bundle.get(str2);
                    if (!(obj instanceof String)) {
                    }
                }
                map = map3;
            }
            this.u = map;
        }
        String str4 = (String) map.get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.w("BackendRegistry", "Class " + str4 + " is not found.", e);
            return null;
        } catch (IllegalAccessException e2) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e2);
            return null;
        } catch (InstantiationException e3) {
            Log.w("BackendRegistry", "Could not instantiate " + str4 + ".", e3);
            return null;
        } catch (NoSuchMethodException e4) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e4);
            return null;
        } catch (InvocationTargetException e5) {
            Log.w("BackendRegistry", "Could not instantiate ".concat(str4), e5);
            return null;
        }
    }

    public final er0 v(u23 u23Var) throws pe5 {
        String string;
        JSONArray jSONArray = u23Var.g;
        long j = u23Var.f;
        HashSet hashSet = new HashSet();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string2 = jSONObject.getString("rolloutId");
                JSONArray jSONArray2 = jSONObject.getJSONArray("affectedParameterKeys");
                if (jSONArray2.length() > 1) {
                    Log.w("FirebaseRemoteConfig", String.format("Rollout has multiple affected parameter keys.Only the first key will be included in RolloutsState. rolloutId: %s, affectedParameterKeys: %s", string2, jSONArray2));
                }
                String strOptString = jSONArray2.optString(0, "");
                u23 u23VarC = ((s23) this.t).c();
                String string3 = null;
                if (u23VarC != null) {
                    try {
                        string = u23VarC.b.getString(strOptString);
                    } catch (JSONException unused) {
                        string = null;
                    }
                } else {
                    string = null;
                }
                if (string == null) {
                    u23 u23VarC2 = ((s23) this.u).c();
                    if (u23VarC2 != null) {
                        try {
                            string3 = u23VarC2.b.getString(strOptString);
                        } catch (JSONException unused2) {
                        }
                    }
                    string = string3 != null ? string3 : "";
                }
                br0 br0VarA = igd.a();
                br0VarA.d(string2);
                br0VarA.f(jSONObject.getString("variantId"));
                br0VarA.b(strOptString);
                br0VarA.c(string);
                br0VarA.e(j);
                hashSet.add(br0VarA.a());
            } catch (JSONException e) {
                throw new pe5(e, "Exception parsing rollouts metadata to create RolloutsState.");
            }
        }
        return new er0(hashSet);
    }

    public final File w() {
        if (((File) this.t) == null) {
            synchronized (this) {
                if (((File) this.t) == null) {
                    String str = "PersistedInstallation." + ((nd5) this.u).d() + ".json";
                    nd5 nd5Var = (nd5) this.u;
                    nd5Var.a();
                    File file = new File(nd5Var.a.getNoBackupFilesDir(), str);
                    this.t = file;
                    if (file.exists()) {
                        return (File) this.t;
                    }
                    nd5 nd5Var2 = (nd5) this.u;
                    nd5Var2.a();
                    File file2 = new File(nd5Var2.a.getFilesDir(), str);
                    if (file2.exists() && !file2.renameTo((File) this.t)) {
                        Log.e("PersistedInstallation", "Unable to move the file from back up to non back up directory", new IOException("Unable to move the file from back up to non back up directory"));
                        return file2;
                    }
                }
            }
        }
        return (File) this.t;
    }

    public final id8 x(String str) {
        str.getClass();
        String strConcat = "local_transaction_metadata_".concat(ual.b0(str));
        SharedPreferences sharedPreferences = (SharedPreferences) this.t;
        String string = sharedPreferences.getString(strConcat, null);
        if (string == null) {
            return null;
        }
        try {
            return (id8) ((ha7) this.u).b(id8.Companion.serializer(), string);
        } catch (o9e e) {
            Log.e("[Purchases] - ERROR", "Failed to deserialize local transaction metadata. Clearing cache.", e);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.remove(strConcat);
            editorEdit.apply();
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object y(gt5 gt5Var, la3 la3Var) throws Throwable {
        jj9 jj9Var;
        v4a v4aVar;
        gt5 gt5Var2;
        v4a v4aVar2;
        Object obj;
        if (la3Var instanceof jj9) {
            jj9Var = (jj9) la3Var;
            int i = jj9Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                jj9Var.z = i - Integer.MIN_VALUE;
            } else {
                jj9Var = new jj9(this, la3Var);
            }
        } else {
            jj9Var = new jj9(this, la3Var);
        }
        Object obj2 = jj9Var.x;
        int i2 = jj9Var.z;
        Object obj3 = jc3.q;
        try {
            if (i2 == 0) {
                d26.N(obj2);
                v4aVar = (v4a) this.u;
                jj9Var.v = (ojg) gt5Var;
                jj9Var.w = v4aVar;
                jj9Var.z = 1;
                gt5Var2 = gt5Var;
                if (v4aVar.c(jj9Var) != obj3) {
                }
                return obj3;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                v4aVar2 = jj9Var.w;
                try {
                    d26.N(obj2);
                    this.t = obj2;
                    obj = obj2;
                    v4aVar = v4aVar2;
                    v4aVar.g(null);
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    v4aVar2.g(null);
                    throw th;
                }
            }
            v4a v4aVar3 = jj9Var.w;
            gt5 gt5Var3 = (gt5) jj9Var.v;
            d26.N(obj2);
            v4aVar = v4aVar3;
            gt5Var2 = gt5Var3;
            obj = this.t;
            if (obj == null) {
                jj9Var.v = null;
                jj9Var.w = v4aVar;
                jj9Var.z = 2;
                Object objJ = gt5Var2.j(jj9Var);
                if (objJ != obj3) {
                    v4a v4aVar4 = v4aVar;
                    obj2 = objJ;
                    v4aVar2 = v4aVar4;
                    this.t = obj2;
                    obj = obj2;
                    v4aVar = v4aVar2;
                }
                return obj3;
            }
            v4aVar.g(null);
            return obj;
        } catch (Throwable th2) {
            th = th2;
            v4aVar2 = v4aVar;
            v4aVar2.g(null);
            throw th;
        }
    }

    public final and z(String str) {
        and andVar;
        bnd bndVar = (bnd) this.t;
        synchronized (bndVar.c) {
            andVar = (and) bndVar.d.g(str);
        }
        return andVar;
    }

    public pq6(Context context, String str) {
        this.q = (byte) 6;
        str.getClass();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.revenuecat.purchases.transaction_metadata.".concat(str), 0);
        sharedPreferences.getClass();
        hb7 hb7Var = hc7.a;
        str.getClass();
        hb7Var.getClass();
        this.t = sharedPreferences;
        this.u = hb7Var;
    }

    public /* synthetic */ pq6(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    public /* synthetic */ pq6(Object obj) {
        this.q = (byte) 14;
        this.u = obj;
        this.t = new ArrayList();
    }

    public pq6(kg2 kg2Var) {
        this.q = (byte) 20;
        this.t = kg2Var;
        this.u = new ArrayList();
    }

    public pq6(bnd bndVar, byte b) {
        this.q = b;
        switch (b) {
            case 28:
                this.t = bndVar;
                this.u = new pq6(bndVar, (byte) 27);
                break;
            default:
                this.t = bndVar;
                break;
        }
    }

    public pq6(j4g[] j4gVarArr) {
        this.q = (byte) 10;
        this.t = j4gVarArr;
        this.u = new xw2((byte) 18);
    }

    public pq6(ip6 ip6Var, jn6 jn6Var) {
        this.q = (byte) 0;
        jn6Var.getClass();
        this.t = ip6Var;
        this.u = jn6Var;
    }

    public pq6(ty2 ty2Var, fy1 fy1Var) {
        this.q = (byte) 15;
        ty2Var.getClass();
        this.t = ty2Var;
        this.u = fy1Var;
    }

    public /* synthetic */ pq6(byte b, boolean z) {
        this.q = b;
    }

    public pq6(hgc hgcVar) {
        this.q = (byte) 19;
        this.u = Collections.synchronizedMap(new HashMap());
        this.t = hgcVar;
    }

    public pq6(nd5 nd5Var) {
        this.q = (byte) 18;
        this.u = nd5Var;
    }

    public pq6(Context context) {
        this.q = (byte) 8;
        this.u = null;
        this.t = context;
    }

    public pq6(km7 km7Var) {
        this.q = (byte) 2;
        this.t = km7Var;
        l3a l3aVar = qka.a;
        this.u = new l3a();
    }
}
