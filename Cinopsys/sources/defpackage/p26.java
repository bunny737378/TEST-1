package defpackage;

import android.R;
import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Region;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class p26 implements iq, co1, kfg, kgc, lg, wgg, koa, ucg {
    public static volatile p26 u;
    public static final c8b v = new c8b();
    public final /* synthetic */ byte q;
    public Object t;

    public p26(byte b) {
        this.q = b;
        switch (b) {
            case 3:
                this.t = new AtomicReference(null);
                break;
            case 9:
                this.t = o5g.a(coi.b);
                break;
            case 10:
                this.t = bn1.v(Looper.getMainLooper());
                break;
            case 11:
                this.t = new j1g(bf3.i);
                break;
            case 15:
                this.t = new bc4((byte) 2);
                break;
            case 16:
                this.t = new h4a(0, new ul7[16]);
                break;
            case 22:
                ufg ufgVarQ = jn4.q();
                ay3 ay3Var = xc4.a;
                this.t = bv3.a(i53.G(ufgVarQ, gx3.u));
                break;
            case 23:
                this.t = new Region();
                break;
            default:
                this.t = new HashSet();
                break;
        }
    }

    public static String B(String str, Bundle bundle) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    public static void k(p26 p26Var, float f, float f2, int i) {
        ai2 ai2Var = (ai2) p26Var.t;
        if ((i & 4) != 0) {
            f = Float.intBitsToFloat((int) (ai2Var.O() >> 32));
        }
        float f3 = f;
        if ((i & 8) != 0) {
            f2 = Float.intBitsToFloat((int) (ai2Var.O() & 4294967295L));
        }
        p26Var.h(0.0f, 0.0f, f3, f2, 1);
    }

    public final void A(float f, float f2, long j) {
        my1 my1VarH = ((ai2) this.t).H();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        my1VarH.p(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        my1VarH.a(f, f2);
        my1VarH.p(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public final void C(w47 w47Var) {
        ((Region) this.t).set(w47Var.a, w47Var.b, w47Var.c, w47Var.d);
    }

    public void D() {
        View viewFindViewById;
        View view = (View) this.t;
        if (view != null) {
            if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                view.requestFocus();
                viewFindViewById = view;
            } else {
                viewFindViewById = view.getRootView().findFocus();
            }
            if (viewFindViewById == null) {
                viewFindViewById = view.getRootView().findViewById(R.id.content);
            }
            if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
                return;
            }
            viewFindViewById.post(new cf(viewFindViewById, (byte) 10));
        }
    }

    public final void E(float f, float f2) {
        ((ai2) this.t).H().p(f, f2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003b  */
    public final c5g G(c5g c5gVar) {
        Object value;
        c5g c5gVar2;
        c5gVar.getClass();
        n5g n5gVar = (n5g) this.t;
        do {
            value = n5gVar.getValue();
            c5gVar2 = (c5g) value;
            if ((c5gVar2 instanceof jyc) || e77.i(c5gVar2, coi.b)) {
                c5gVar2 = c5gVar;
            } else if (c5gVar2 instanceof nn3) {
                if (c5gVar.a > ((nn3) c5gVar2).a) {
                    c5gVar2 = c5gVar;
                }
            } else if (!(c5gVar2 instanceof gd5)) {
                if (c5gVar2 instanceof wba) {
                    ds.r("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                    return null;
                }
                qp3.c();
                return null;
            }
        } while (!n5gVar.i(value, c5gVar2));
        return c5gVar2;
    }

    public final void H(int i, Object obj, sod sodVar) {
        p2 p2Var = (p2) obj;
        bz bzVar = (bz) this.t;
        bzVar.D(i, 2);
        bzVar.F(p2Var.a(sodVar));
        sodVar.i(p2Var, this);
    }

    @Override // defpackage.ucg
    public final Set a() {
        return ((vcg) ayc.u((ra6) this.t)).a();
    }

    @Override // defpackage.co1
    public final void b(pe3 pe3Var) {
        this.t = pe3Var;
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Registered Firebase Analytics event receiver for breadcrumbs", null);
        }
    }

    @Override // defpackage.lg
    public final void c(Object obj) {
        Map map = (Map) obj;
        wq5 wq5Var = (wq5) this.t;
        ArrayList arrayList = new ArrayList(map.values());
        int[] iArr = new int[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            iArr[i] = ((Boolean) arrayList.get(i)).booleanValue() ? 0 : -1;
        }
        tq5 tq5Var = (tq5) wq5Var.C.pollFirst();
        if (tq5Var == null) {
            Log.w("FragmentManager", "No permissions were requested for " + this);
        } else {
            String str = tq5Var.q;
            if (wq5Var.c.s(str) == null) {
                Log.w("FragmentManager", "Permission request result delivered for unknown Fragment " + str);
            }
        }
    }

    public final void d(ci7 ci7Var) {
        if (!ci7Var.J()) {
            j17.c("DepthSortedSet.add called on an unattached node");
        }
        ((j1g) this.t).add(ci7Var);
    }

    @Override // defpackage.koa
    public final void e(nfl nflVar) {
        Exception excG = nflVar.g();
        if (excG != null) {
            ((fy1) this.t).f(new acd(excG));
            return;
        }
        boolean z = nflVar.d;
        fy1 fy1Var = (fy1) this.t;
        if (z) {
            fy1Var.a(null);
        } else {
            fy1Var.f(nflVar.h());
        }
    }

    @Override // defpackage.ucg
    public final void f(String str, Iterable iterable) {
        str.getClass();
        iterable.getClass();
        ra6 ra6Var = (ra6) this.t;
        String strF = cj2.f(str, false);
        ArrayList arrayList = new ArrayList(rl2.t0(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            str2.getClass();
            arrayList.add(cj2.f(str2, true));
        }
        ra6Var.f(strF, arrayList);
    }

    public final void g(ew ewVar, int i) {
        ((ai2) this.t).H().d(ewVar, i);
    }

    @Override // defpackage.kgc
    public final Object get() {
        wd5 wd5Var = (wd5) ((gy0) this.t).u;
        s06.r(wd5Var);
        return wd5Var;
    }

    public final void h(float f, float f2, float f3, float f4, int i) {
        ((ai2) this.t).H().o(f, f2, f3, f4, i);
    }

    @Override // defpackage.iq
    public final void i(String str, Bundle bundle) {
        pe3 pe3Var = (pe3) this.t;
        if (pe3Var != null) {
            try {
                String str2 = "$A$:" + B(str, bundle);
                qe3 qe3Var = pe3Var.a;
                qe3Var.getClass();
                ((eg3) qe3Var.o.t).b(new oe3(qe3Var, System.currentTimeMillis() - qe3Var.d, str2));
            } catch (JSONException unused) {
                Log.w("FirebaseCrashlytics", "Unable to serialize Firebase Analytics event to breadcrumb.", null);
            }
        }
    }

    @Override // defpackage.wgg
    public final String j() {
        return ((ahg) this.t).u;
    }

    public final ij9 l(kv6 kv6Var, hj9 hj9Var, wsf wsfVar, vnd vndVar) {
        boolean z;
        int iAbs;
        ru1 ru1Var = kv6Var.i;
        bpb bpbVar = kv6Var.o;
        if (ru1Var.q) {
            fzc fzcVarC = ((bzc) this.t).c();
            ij9 ij9VarB = fzcVarC != null ? fzcVarC.b(hj9Var) : null;
            if (ij9VarB != null) {
                qt6 qt6Var = ij9VarB.a;
                ti1 ti1Var = qt6Var instanceof ti1 ? (ti1) qt6Var : null;
                if (ti1Var == null) {
                    z = true;
                } else {
                    Bitmap.Config config = ti1Var.a.getConfig();
                    if (config == null) {
                        config = Bitmap.Config.ARGB_8888;
                    }
                    z = pe8.z(kv6Var, config);
                }
                if (z) {
                    String str = (String) hj9Var.b.get("coil#size");
                    if (str == null) {
                        Object obj = ij9VarB.b.get("coil#is_sampled");
                        Boolean bool = obj instanceof Boolean ? (Boolean) obj : null;
                        if ((bool != null ? bool.booleanValue() : false) || (!e77.i(wsfVar, wsf.c) && bpbVar != bpb.t)) {
                            int iB = qt6Var.b();
                            int iA = qt6Var.a();
                            wsf wsfVar2 = qt6Var instanceof ti1 ? (wsf) leg.p0(kv6Var, mv6.b) : wsf.c;
                            s74 s74Var = wsfVar.a;
                            int i = s74Var instanceof j74 ? ((j74) s74Var).a : Integer.MAX_VALUE;
                            s74 s74Var2 = wsfVar2.a;
                            int iMin = Math.min(i, s74Var2 instanceof j74 ? ((j74) s74Var2).a : Integer.MAX_VALUE);
                            s74 s74Var3 = wsfVar.b;
                            int i2 = s74Var3 instanceof j74 ? ((j74) s74Var3).a : Integer.MAX_VALUE;
                            s74 s74Var4 = wsfVar2.b;
                            int iMin2 = Math.min(i2, s74Var4 instanceof j74 ? ((j74) s74Var4).a : Integer.MAX_VALUE);
                            double d = ((double) iMin) / ((double) iB);
                            double d2 = ((double) iMin2) / ((double) iA);
                            int iOrdinal = ((iMin == Integer.MAX_VALUE || iMin2 == Integer.MAX_VALUE) ? vnd.t : vndVar).ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    qp3.c();
                                    return null;
                                }
                                if (d < d2) {
                                    iAbs = Math.abs(iMin - iB);
                                } else {
                                    iAbs = Math.abs(iMin2 - iA);
                                    d = d2;
                                }
                            } else if (d > d2) {
                                iAbs = Math.abs(iMin - iB);
                            } else {
                                iAbs = Math.abs(iMin2 - iA);
                                d = d2;
                            }
                            if (iAbs > 1) {
                                int iOrdinal2 = bpbVar.ordinal();
                                if (iOrdinal2 != 0) {
                                    if (iOrdinal2 != 1) {
                                        qp3.c();
                                        return null;
                                    }
                                    if (d <= 1.0d) {
                                    }
                                } else if (d == 1.0d) {
                                }
                            }
                        }
                        return ij9VarB;
                    }
                    if (str.equals(wsfVar.toString())) {
                        return ij9VarB;
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.kfg
    public final nfl m(Object obj) {
        mce mceVar = (mce) obj;
        pe8 pe8Var = (pe8) this.t;
        if (mceVar == null) {
            Log.w("FirebaseCrashlytics", "Received null app settings at app startup. Cannot send cached reports", null);
            return leg.l0(null);
        }
        ne3 ne3Var = (ne3) pe8Var.t;
        fe3 fe3Var = ne3.u;
        ne3Var.h();
        ne3Var.m.i(null, (eg3) ne3Var.e.t);
        ne3Var.r.b(null);
        return leg.l0(null);
    }

    @Override // defpackage.wgg
    public final void n(vgg vggVar) {
        ahg ahgVar = (ahg) this.t;
        int length = ahgVar.w.length;
        for (int i = 1; i < length; i++) {
            int i2 = ahgVar.w[i];
            if (i2 == 1) {
                vggVar.e(i, ahgVar.x[i]);
            } else if (i2 == 2) {
                vggVar.h(ahgVar.y[i], i);
            } else if (i2 == 3) {
                String str = ahgVar.z[i];
                str.getClass();
                vggVar.o(i, str);
            } else if (i2 == 4) {
                byte[] bArr = ahgVar.A[i];
                bArr.getClass();
                vggVar.f(i, bArr);
            } else if (i2 == 5) {
                vggVar.j(i);
            }
        }
    }

    public final c5g o() {
        return (c5g) ((n5g) this.t).getValue();
    }

    public final void p() {
        lra.z(((cvg) this.t).getValue());
    }

    public void q() {
        View view = (View) this.t;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public final void r(float f, float f2, float f3, float f4) {
        ai2 ai2Var = (ai2) this.t;
        my1 my1VarH = ai2Var.H();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ai2Var.O() >> 32)) - (f3 + f);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ai2Var.O() & 4294967295L)) - (f4 + f2);
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
        if (Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)) < 0.0f || Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits)) < 0.0f) {
            i17.a("Width and height must be greater than or equal to zero");
        }
        ai2Var.j0(jFloatToRawIntBits);
        my1VarH.p(f, f2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d3  */
    public final hj9 s(kv6 kv6Var, Object obj, yra yraVar, pp6 pp6Var) {
        String str;
        String strB;
        ru1 ru1Var = kv6Var.i;
        Map map = kv6Var.d;
        if (ru1Var != ru1.v) {
            List list = ((bzc) this.t).d.c;
            int size = list.size();
            int i = 0;
            while (true) {
                if (i < size) {
                    k3b k3bVar = (k3b) list.get(i);
                    dx dxVar = (dx) k3bVar.q;
                    if (((kg2) k3bVar.t).e(obj)) {
                        dxVar.getClass();
                        switch (dxVar.a) {
                            case 0:
                                ksi ksiVar = (ksi) obj;
                                if (!e77.i(ksiVar.c, "android.resource")) {
                                    str = null;
                                } else {
                                    Configuration configuration = yraVar.a.getResources().getConfiguration();
                                    Bitmap.Config[] configArr = ewi.a;
                                    str = ksiVar + ":" + (configuration.uiMode & 48);
                                }
                                break;
                            case 1:
                                ksi ksiVar2 = (ksi) obj;
                                String str2 = ksiVar2.c;
                                if (!(str2 == null || str2.equals("file")) || ksiVar2.e == null) {
                                    str = null;
                                } else {
                                    Bitmap.Config[] configArr2 = ewi.a;
                                    if ((e77.i(ksiVar2.c, "file") && e77.i(ql2.M0(ul8.C(ksiVar2)), "android_asset")) || !((Boolean) leg.q0(yraVar, mv6.c)).booleanValue() || (strB = ul8.B(ksiVar2)) == null) {
                                        str = null;
                                    } else {
                                        mb5 mb5Var = yraVar.e;
                                        String str3 = p6b.t;
                                        str = ksiVar2 + "-" + ((Long) mb5Var.w(bg2.m(strB)).g);
                                    }
                                }
                                break;
                            default:
                                str = ((ksi) obj).a;
                                break;
                        }
                        if (str == null) {
                        }
                    }
                    i++;
                } else {
                    str = null;
                }
            }
            if (str != null) {
                if (((List) leg.p0(kv6Var, mv6.a)).isEmpty()) {
                    return new hj9(str, map);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(map);
                linkedHashMap.put("coil#size", yraVar.b.toString());
                return new hj9(str, linkedHashMap);
            }
        }
        return null;
    }

    public final void t(ujc ujcVar) {
        vkc vkcVar = (vkc) this.t;
        synchronized (vkcVar) {
            vkcVar.h();
            Iterator it = vkcVar.g().iterator();
            while (it.hasNext()) {
                vkcVar.d((vic) it.next(), ujcVar);
            }
        }
    }

    public final String toString() {
        switch (this.q) {
            case 11:
                return ((j1g) this.t).toString();
            case 19:
                return tb2.q(new StringBuilder("Phase('"), (String) this.t, "')");
            default:
                return super.toString();
        }
    }

    public final void u(List list) {
        boolean z;
        o1d o1dVar = new o1d();
        j1d j1dVar = new j1d();
        final vkc vkcVar = (vkc) this.t;
        synchronized (vkcVar) {
            final byte b = 0;
            final byte b2 = 1;
            if (list.isEmpty()) {
                z = true;
            } else {
                Iterator it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        List listB = ((wag) it.next()).b();
                        if (listB == null || !listB.isEmpty()) {
                            Iterator it2 = listB.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (vkcVar.M.a().a.containsKey((String) it2.next())) {
                                    }
                                }
                            }
                        }
                        z = false;
                    } else {
                        z = true;
                    }
                }
            }
            j1dVar.q = z;
            vkcVar.M.a();
            final Map map = vkcVar.M.a().a;
            o1dVar.q = new Pair(new ut5() { // from class: fkc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b;
                    woi woiVar = woi.a;
                    switch (b3) {
                        case 0:
                            wag wagVar = (wag) obj;
                            pl3 pl3Var = (pl3) obj2;
                            wagVar.getClass();
                            pl3Var.getClass();
                            vkc vkcVar2 = vkcVar;
                            vkcVar2.U.dataChanged();
                            vkcVar2.T.e(new t01((Object) vkcVar2, (Object) pl3Var, (Object) wagVar, (Object) map, (byte) 12));
                            break;
                        default:
                            wag wagVar2 = (wag) obj;
                            ujc ujcVar = (ujc) obj2;
                            wagVar2.getClass();
                            ujcVar.getClass();
                            String str = (String) wagVar2.t.get(0);
                            vic vicVar = (vic) map.get(str);
                            vkc vkcVar3 = vkcVar;
                            vic vicVarK = vkcVar3.k(str, vicVar);
                            if (vicVarK != null) {
                                vkcVar3.d(vicVarK, ujcVar);
                            }
                            break;
                    }
                    return woiVar;
                }
            }, new ut5() { // from class: fkc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    switch (b3) {
                        case 0:
                            wag wagVar = (wag) obj;
                            pl3 pl3Var = (pl3) obj2;
                            wagVar.getClass();
                            pl3Var.getClass();
                            vkc vkcVar2 = vkcVar;
                            vkcVar2.U.dataChanged();
                            vkcVar2.T.e(new t01((Object) vkcVar2, (Object) pl3Var, (Object) wagVar, (Object) map, (byte) 12));
                            break;
                        default:
                            wag wagVar2 = (wag) obj;
                            ujc ujcVar = (ujc) obj2;
                            wagVar2.getClass();
                            ujcVar.getClass();
                            String str = (String) wagVar2.t.get(0);
                            vic vicVar = (vic) map.get(str);
                            vkc vkcVar3 = vkcVar;
                            vic vicVarK = vkcVar3.k(str, vicVar);
                            if (vicVarK != null) {
                                vkcVar3.d(vicVarK, ujcVar);
                            }
                            break;
                    }
                    return woiVar;
                }
            });
        }
        vkc vkcVar2 = (vkc) this.t;
        gyb gybVar = new gyb(vkcVar2, list, j1dVar, o1dVar, false, (byte) 4);
        it6 it6Var = vkcVar2.w;
        i2b i2bVar = new i2b(vkcVar2, gybVar, (byte) 3);
        it6Var.getClass();
        i2bVar.j(Boolean.FALSE);
        ((vkc) this.t).e(lz3.NONE);
    }

    public final mce v(JSONObject jSONObject) throws JSONException {
        oge jy1Var;
        int i = jSONObject.getInt("settings_version");
        if (i != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.", null);
            jy1Var = new bg2((byte) 6);
        } else {
            jy1Var = new jy1((byte) 27);
        }
        return jy1Var.e((evg) this.t, jSONObject);
    }

    public final void w(ila ilaVar) {
        ilaVar.getClass();
        ((p26) this.t).p();
        se8 se8Var = se8.VERBOSE;
        if (m23.a.compareTo(se8Var) <= 0) {
            Log.v("[Purchases] - " + se8Var.name(), "OfferingImagePreDownloader won't pre-download images");
        }
    }

    public final void x(Activity activity) {
        bc4 bc4Var = (bc4) this.t;
        ArrayList arrayList = (ArrayList) bc4Var.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            WeakReference weakReference = (WeakReference) obj;
            if (weakReference.get() == activity) {
                arrayList.remove(weakReference);
                break;
            }
        }
        activity.getWindow().removeOnFrameMetricsAvailableListener((nr5) bc4Var.d);
    }

    public final boolean y(ci7 ci7Var) {
        if (!ci7Var.J()) {
            j17.c("DepthSortedSet.remove called on an unattached node");
        }
        return ((j1g) this.t).remove(ci7Var);
    }

    public final void z(float f, long j) {
        my1 my1VarH = ((ai2) this.t).H();
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        my1VarH.p(Float.intBitsToFloat(i), Float.intBitsToFloat(i2));
        my1VarH.b(f);
        my1VarH.p(-Float.intBitsToFloat(i), -Float.intBitsToFloat(i2));
    }

    public /* synthetic */ p26(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    public p26(Application application) {
        this.q = (byte) 1;
        this.t = new cvg(new x06((et5) new bt(0, v, c8b.class, "loadWarmer", "loadWarmer()Lcom/revenuecat/purchases/paywalls/PaywallAssetWarmer;", 0, (byte) 10), (byte) 3));
        new cvg(new n9a((byte) 7));
    }

    public p26(bzc bzcVar, pe8 pe8Var) {
        this.q = (byte) 17;
        this.t = bzcVar;
    }

    public /* synthetic */ p26(byte b, boolean z) {
        this.q = b;
    }

    public p26(bz bzVar) {
        this.q = (byte) 6;
        byte[] bArr = m67.a;
        if (bzVar != null) {
            this.t = bzVar;
            bzVar.c = this;
        } else {
            vbd.s("output");
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033 A[PHI: r11
      0x0033: PHI (r11v1 int) = (r11v0 int), (r11v3 int), (r11v4 int) binds: [B:5:0x0018, B:10:0x0021, B:12:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    public p26(int[] iArr, float[] fArr, float[][] fArr2) {
        int i;
        this.q = (byte) 2;
        int length = fArr.length - 1;
        xd0[][] xd0VarArr = new xd0[length][];
        int i2 = 1;
        int i3 = 1;
        int i4 = 0;
        while (i4 < length) {
            int i5 = iArr[i4];
            int i6 = 3;
            if (i5 == 0) {
                i = i6;
            } else if (i5 == 1) {
                i2 = 1;
                i = i2;
            } else {
                if (i5 != 2) {
                    if (i5 != 3) {
                        i6 = 4;
                        if (i5 != 4) {
                            i6 = 5;
                            if (i5 != 5) {
                                i = i3;
                            } else {
                                i = i6;
                            }
                        } else {
                            i = i6;
                        }
                    } else {
                        if (i2 != 1) {
                            i2 = 1;
                        }
                        i = i2;
                    }
                }
                i2 = 2;
                i = i2;
            }
            float[] fArr3 = fArr2[i4];
            int i7 = i4 + 1;
            float[] fArr4 = fArr2[i7];
            float f = fArr[i4];
            float f2 = fArr[i7];
            int length2 = (fArr3.length / 2) + (fArr3.length % 2);
            xd0[] xd0VarArr2 = new xd0[length2];
            int i8 = 0;
            while (i8 < length2) {
                int i9 = i8 << 1;
                float[] fArr5 = fArr3;
                int i10 = length2;
                float f3 = fArr5[i9];
                int i11 = i9 + 1;
                xd0[] xd0VarArr3 = xd0VarArr2;
                float f4 = fArr5[i11];
                float f5 = fArr4[i9];
                float f6 = fArr4[i11];
                int i12 = i8;
                xd0VarArr3[i12] = new xd0(f, f2, f3, f4, f5, f6, i);
                i8 = i12 + 1;
                fArr3 = fArr5;
                length2 = i10;
                xd0VarArr2 = xd0VarArr3;
            }
            xd0VarArr[i4] = xd0VarArr2;
            i3 = i;
            i4 = i7;
        }
        this.t = xd0VarArr;
    }
}
