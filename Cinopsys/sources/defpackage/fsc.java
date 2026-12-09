package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import androidx.work.impl.foreground.SystemForegroundService;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.logging.Level;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class fsc implements gkd, lgc, igc, wnk {
    public static fsc w;
    public final /* synthetic */ byte q;
    public final Object t;
    public Object u;
    public Object v;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.ArrayList] */
    public fsc(List list, eqc eqcVar) {
        int iC;
        this.q = (byte) 14;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : list) {
            Integer numValueOf = Integer.valueOf(((i4d) obj).b);
            Object objV = linkedHashMap.get(numValueOf);
            if (objV == null) {
                objV = cg5.v(linkedHashMap, numValueOf);
            }
            ((List) objV).add(obj);
        }
        List listN1 = ql2.n1(linkedHashMap.entrySet(), new uoa((byte) 13));
        ArrayList arrayList = new ArrayList();
        Iterator it = listN1.iterator();
        while (it.hasNext()) {
            ?? arrayList2 = (List) ((Map.Entry) it.next()).getValue();
            arrayList2.getClass();
            if (arrayList2.size() > 1) {
                ArrayList arrayList3 = new ArrayList((Collection) arrayList2);
                arrayList2 = new ArrayList(arrayList3.size());
                while (arrayList3.size() > 1) {
                    ArrayList arrayList4 = new ArrayList(rl2.t0(arrayList3, 10));
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj2 = arrayList3.get(i);
                        i++;
                        arrayList4.add(Integer.valueOf(Math.max(0, ((i4d) obj2).c)));
                    }
                    int size2 = arrayList4.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < size2) {
                        Object obj3 = arrayList4.get(i3);
                        i3++;
                        long jIntValue = ((long) i2) + ((long) ((Number) obj3).intValue());
                        if (jIntValue > 2147483647L) {
                            jIntValue = 2147483647L;
                        }
                        i2 = (int) jIntValue;
                    }
                    if (i2 <= 0) {
                        iC = eqcVar.c(arrayList3.size());
                    } else {
                        int iC2 = eqcVar.c(i2);
                        int size3 = arrayList4.size() - 1;
                        int size4 = arrayList4.size();
                        int i4 = 0;
                        while (true) {
                            if (i4 >= size4) {
                                iC = size3;
                                break;
                            }
                            iC2 -= ((Number) arrayList4.get(i4)).intValue();
                            if (iC2 < 0) {
                                iC = i4;
                                break;
                            }
                            i4++;
                        }
                    }
                    arrayList2.add(arrayList3.remove(iC));
                }
                arrayList2.add(ql2.K0(arrayList3));
            }
            vl2.x0(arrayList, arrayList2);
        }
        this.t = arrayList;
        this.u = arrayList.iterator();
        this.v = m();
    }

    public static void e(File file) {
        try {
            if (file.delete()) {
                return;
            }
            Log.e("[Purchases] - ERROR", "Failed to delete unreferenced remote config blob '" + file.getName() + "'.");
        } catch (SecurityException e) {
            Log.e("[Purchases] - ERROR", "Failed to delete unreferenced remote config blob '" + file.getName() + "'.", e);
        }
    }

    public static fsc n(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new fsc(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static soh q(String str, yh1 yh1Var) {
        try {
            v66 v66Var = (v66) yh1Var.j(s6e.x(str));
            woh wohVarK = s6e.K(v66Var);
            if (wohVarK != null) {
                return new roh(wohVarK);
            }
            return new qoh(ul8.I(v66Var) ? new ujc(wjc.UnexpectedBackendResponseError, "No access token in refresh") : as4.d0(v66Var));
        } catch (IOException e) {
            Log.e("[Purchases] - ERROR", "IAM token refresh failed.", e);
            return new qoh(as4.e0(e));
        } catch (JSONException e2) {
            Log.e("[Purchases] - ERROR", "IAM token refresh failed.", e2);
            return new qoh(as4.e0(e2));
        }
    }

    public final boolean A() {
        ucl uclVarD = ((zal) this.t).f.d();
        return uclVarD.v() && uclVarD.A().contains(hnk.w);
    }

    @Override // defpackage.wnk
    public final Object a() {
        Object objA = ((wnk) this.t).a();
        euk eukVar = (euk) ((wnk) this.u).a();
        Context context = ((lo4) ((b0l) this.v).t).q;
        if (context != null) {
            return new g0l((sdl) objA, eukVar, context);
        }
        vbd.s("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    public final File b() {
        return new File(new File(((Context) this.t).getNoBackupFilesDir(), "RevenueCat"), "blobs");
    }

    public final void c() {
        File[] fileArrListFiles;
        synchronized (this.u) {
            File fileB = b();
            if (fileB.exists() && (fileArrListFiles = fileB.listFiles()) != null) {
                for (File file : fileArrListFiles) {
                    file.getClass();
                    e(file);
                }
            }
            this.v = new LinkedHashSet();
        }
    }

    public final boolean d(String str) {
        boolean zContains;
        str.getClass();
        synchronized (this.u) {
            zContains = j().contains(str);
        }
        return zContains;
    }

    public final ColorStateList f(int i) {
        int resourceId;
        ColorStateList colorStateListN;
        TypedArray typedArray = (TypedArray) this.u;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListN = rpe.N((Context) this.t, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListN;
    }

    public final Drawable g(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.u;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : rpe.O((Context) this.t, resourceId);
    }

    @Override // defpackage.kgc
    public final Object get() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 3:
                return new ai2(((vgl) obj).t, ((lgc) this.u).get(), ((hi2) this.v).get(), (byte) 21);
            case 4:
            case 5:
            default:
                return new rhi(new evg((byte) 5), new evg((byte) 4), (by3) ((bm2) obj).get(), (tq0) ((ty2) this.u).get(), (gy0) ((gy0) this.v).get());
            case 6:
                return new zfe((yb3) ((w25) obj).q, (sah) ((igc) this.u).get(), (eo3) ((igc) this.v).get());
            case 7:
                long jZ = bn1.z();
                if (jZ == g8h.a) {
                    return this.v;
                }
                c8h c8hVar = (c8h) ((AtomicReference) obj).get();
                int iA = c8hVar.a(jZ);
                if (iA >= 0) {
                    return c8hVar.c[iA];
                }
                return null;
        }
    }

    public final Drawable h(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.u).hasValue(i) || (resourceId = ((TypedArray) this.u).getResourceId(i, 0)) == 0) {
            return null;
        }
        w70 w70VarA = w70.a();
        Context context = (Context) this.t;
        synchronized (w70VarA) {
            drawableE = w70VarA.a.e(context, resourceId, true);
        }
        return drawableE;
    }

    public final Typeface i(int i, int i2, u80 u80Var) {
        int resourceId = ((TypedArray) this.u).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        TypedValue typedValue = (TypedValue) this.v;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.v = typedValue;
        }
        TypedValue typedValue2 = typedValue;
        Context context = (Context) this.t;
        ThreadLocal threadLocal = mbd.a;
        if (context.isRestricted()) {
            return null;
        }
        return mbd.a(context, resourceId, typedValue2, i2, u80Var, true);
    }

    public final Set j() {
        File[] fileArrListFiles;
        LinkedHashSet linkedHashSet = (LinkedHashSet) this.v;
        if (linkedHashSet == null) {
            File fileB = b();
            if (!fileB.exists()) {
                fileB = null;
            }
            if (fileB == null || (fileArrListFiles = fileB.listFiles()) == null) {
                linkedHashSet = new LinkedHashSet();
            } else {
                fd5 fd5Var = new fd5(ze0.s0(fileArrListFiles), true, new x5a((byte) 29));
                linkedHashSet = new LinkedHashSet();
                Iterator it = fd5Var.iterator();
                while (it.hasNext()) {
                    linkedHashSet.add(((File) it.next()).getName());
                }
            }
            this.v = linkedHashSet;
        }
        return linkedHashSet;
    }

    public final synchronized void k(String str, Map map, List list) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        str.getClass();
        if (list.isEmpty()) {
            str2 = "[Purchases] - ";
            str3 = "[Purchases] - ";
            str4 = "[Purchases] - ";
            str5 = "[Purchases] - ";
        } else {
            str2 = "[Purchases] - ";
            qe8 qe8Var = qe8.RC_ERROR;
            str3 = "[Purchases] - ";
            str4 = "[Purchases] - ";
            str5 = "[Purchases] - ";
            rkc rkcVar = new rkc((Object) qe8Var, (Object) list, (byte) 14);
            switch (ye8.a[qe8Var.ordinal()]) {
                case 1:
                    se8 se8Var = se8.DEBUG;
                    if (m23.a.compareTo(se8Var) <= 0) {
                        str6 = "[Purchases] - " + se8Var.name();
                        str7 = (String) rkcVar.b();
                        Log.d(str6, str7);
                        break;
                    }
                    throw th;
                case 2:
                    Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                    break;
                case 3:
                    se8 se8Var2 = se8.WARN;
                    if (m23.a.compareTo(se8Var2) <= 0) {
                        Log.w("[Purchases] - " + se8Var2.name(), (String) rkcVar.b());
                    }
                    break;
                case 4:
                    se8 se8Var3 = se8.INFO;
                    if (m23.a.compareTo(se8Var3) <= 0) {
                        Log.i("[Purchases] - " + se8Var3.name(), (String) rkcVar.b());
                    }
                    break;
                case 5:
                    se8 se8Var4 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var4) <= 0) {
                        str6 = "[Purchases] - " + se8Var4.name();
                        str7 = (String) rkcVar.b();
                        Log.d(str6, str7);
                        break;
                    }
                    throw th;
                case 6:
                    Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                    break;
                case 7:
                    se8 se8Var5 = se8.INFO;
                    if (m23.a.compareTo(se8Var5) <= 0) {
                        Log.i("[Purchases] - " + se8Var5.name(), (String) rkcVar.b());
                    }
                    break;
                case 8:
                    se8 se8Var6 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var6) <= 0) {
                        str6 = "[Purchases] - " + se8Var6.name();
                        str7 = (String) rkcVar.b();
                        Log.d(str6, str7);
                        break;
                    }
                    throw th;
                case 9:
                    se8 se8Var7 = se8.DEBUG;
                    if (m23.a.compareTo(se8Var7) <= 0) {
                        str6 = "[Purchases] - " + se8Var7.name();
                        str7 = (String) rkcVar.b();
                        Log.d(str6, str7);
                        break;
                    }
                    throw th;
                case 10:
                    se8 se8Var8 = se8.WARN;
                    if (m23.a.compareTo(se8Var8) <= 0) {
                        Log.w("[Purchases] - " + se8Var8.name(), (String) rkcVar.b());
                    }
                    break;
                case 11:
                    se8 se8Var9 = se8.WARN;
                    if (m23.a.compareTo(se8Var9) <= 0) {
                        Log.w("[Purchases] - " + se8Var9.name(), (String) rkcVar.b());
                    }
                    break;
                case 12:
                    Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                    break;
                case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                    se8 se8Var10 = se8.WARN;
                    if (m23.a.compareTo(se8Var10) <= 0) {
                        Log.w("[Purchases] - " + se8Var10.name(), (String) rkcVar.b());
                    }
                    break;
                case 14:
                    Log.e("[Purchases] - ERROR", (String) rkcVar.b());
                    break;
                default:
                    throw new wv2();
            }
        }
        if (map.isEmpty()) {
            return;
        }
        qe8 qe8Var2 = qe8.INFO;
        ah0 ah0Var = new ah0(qe8Var2, str, map, (byte) 24);
        switch (ye8.a[qe8Var2.ordinal()]) {
            case 1:
                se8 se8Var11 = se8.DEBUG;
                if (m23.a.compareTo(se8Var11) <= 0) {
                    Log.d("[Purchases] - " + se8Var11.name(), (String) ah0Var.b());
                }
                break;
            case 2:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                break;
            case 3:
                se8 se8Var12 = se8.WARN;
                if (m23.a.compareTo(se8Var12) <= 0) {
                    Log.w("[Purchases] - " + se8Var12.name(), (String) ah0Var.b());
                }
                break;
            case 4:
                se8 se8Var13 = se8.INFO;
                if (m23.a.compareTo(se8Var13) <= 0) {
                    Log.i("[Purchases] - " + se8Var13.name(), (String) ah0Var.b());
                }
                break;
            case 5:
                se8 se8Var14 = se8.DEBUG;
                if (m23.a.compareTo(se8Var14) <= 0) {
                    Log.d("[Purchases] - " + se8Var14.name(), (String) ah0Var.b());
                }
                break;
            case 6:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                break;
            case 7:
                se8 se8Var15 = se8.INFO;
                if (m23.a.compareTo(se8Var15) <= 0) {
                    Log.i("[Purchases] - " + se8Var15.name(), (String) ah0Var.b());
                }
                break;
            case 8:
                se8 se8Var16 = se8.DEBUG;
                if (m23.a.compareTo(se8Var16) <= 0) {
                    Log.d("[Purchases] - " + se8Var16.name(), (String) ah0Var.b());
                }
                break;
            case 9:
                se8 se8Var17 = se8.DEBUG;
                if (m23.a.compareTo(se8Var17) <= 0) {
                    Log.d(str2 + se8Var17.name(), (String) ah0Var.b());
                }
                break;
            case 10:
                se8 se8Var18 = se8.WARN;
                if (m23.a.compareTo(se8Var18) <= 0) {
                    Log.w(str3 + se8Var18.name(), (String) ah0Var.b());
                }
                break;
            case 11:
                se8 se8Var19 = se8.WARN;
                if (m23.a.compareTo(se8Var19) <= 0) {
                    Log.w(str4 + se8Var19.name(), (String) ah0Var.b());
                }
                break;
            case 12:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                se8 se8Var20 = se8.WARN;
                if (m23.a.compareTo(se8Var20) <= 0) {
                    Log.w(str5 + se8Var20.name(), (String) ah0Var.b());
                }
                break;
            case 14:
                Log.e("[Purchases] - ERROR", (String) ah0Var.b());
                break;
            default:
                throw new wv2();
        }
        Map mapL = ((y9e) this.t).l(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap(mapL);
        for (Map.Entry entry : map.entrySet()) {
            String str8 = (String) entry.getKey();
            beg begVar = (beg) entry.getValue();
            beg begVar2 = (beg) mapL.get(str8);
            if (begVar2 != null) {
                if (begVar2.c()) {
                    begVar2 = null;
                }
                if (begVar2 != null) {
                    if ((e77.i(begVar2.b(), begVar.b()) ? begVar2 : null) != null) {
                        linkedHashMap.put(str8, beg.a(begVar));
                    }
                }
            }
        }
        y9e y9eVar = (y9e) this.t;
        synchronized (y9eVar) {
            try {
                str.getClass();
                Map mapK = y9eVar.k();
                Map map2 = (Map) mapK.get(str);
                if (map2 == null) {
                    map2 = np4.q;
                }
                Map mapSingletonMap = Collections.singletonMap(str, jk8.W(map2, linkedHashMap));
                mapSingletonMap.getClass();
                y9eVar.s(jk8.W(mapK, mapSingletonMap));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void l(pl3 pl3Var, String str) {
        pl3Var.getClass();
        str.getClass();
        if (pl3Var.C == cm3.OFFLINE_ENTITLEMENTS) {
            return;
        }
        try {
            oj8 oj8VarL0 = aab.l0(pl3Var);
            if (oj8VarL0 == null) {
            } else {
                ((y9e) this.t).r(str, oj8VarL0);
            }
        } catch (Exception e) {
            Log.e("[Purchases] - ERROR", String.format("Couldn't merge the subscriber attributes in CustomerInfo into the cache for App User ID: %s", Arrays.copyOf(new Object[]{str}, 1)), e);
        }
    }

    public final i4d m() {
        if (((Iterator) this.u).hasNext()) {
            return (i4d) ((Iterator) this.u).next();
        }
        return null;
    }

    public final void o(cs7 cs7Var) {
        v9e v9eVar = (v9e) this.v;
        if (v9eVar != null) {
            v9eVar.run();
        }
        v9e v9eVar2 = new v9e((ss7) this.t, cs7Var);
        this.v = v9eVar2;
        ((Handler) this.u).postAtFrontOfQueue(v9eVar2);
    }

    public final void p() {
        ((TypedArray) this.u).recycle();
    }

    public final Object r() {
        Object obj;
        boolean z;
        long jZ = bn1.z();
        if (jZ == g8h.a) {
            Object obj2 = this.v;
            this.v = null;
            return obj2;
        }
        synchronized (this.u) {
            c8h c8hVar = (c8h) ((AtomicReference) this.t).get();
            int iA = c8hVar.a(jZ);
            obj = iA >= 0 ? c8hVar.c[iA] : null;
            int iA2 = c8hVar.a(jZ);
            if (iA2 < 0) {
                z = false;
            } else {
                c8hVar.c[iA2] = null;
                z = true;
            }
            if (!z) {
                ((AtomicReference) this.t).set(c8hVar.b(jZ, null));
            }
        }
        return obj;
    }

    public final void s(Object obj) {
        boolean z;
        long jZ = bn1.z();
        if (jZ == g8h.a) {
            this.v = obj;
            return;
        }
        synchronized (this.u) {
            c8h c8hVar = (c8h) ((AtomicReference) this.t).get();
            int iA = c8hVar.a(jZ);
            if (iA < 0) {
                z = false;
            } else {
                c8hVar.c[iA] = obj;
                z = true;
            }
            if (!z) {
                ((AtomicReference) this.t).set(c8hVar.b(jZ, obj));
            }
        }
    }

    public final void t() {
        y3a y3aVar = (y3a) this.t;
        String str = (String) this.u;
        List list = (List) y3aVar.k(str);
        if (list != null) {
            list.remove((et5) this.v);
            if (list.isEmpty()) {
                return;
            }
            y3aVar.m(str, list);
        }
    }

    public final boolean u(String str, byte[] bArr) {
        str.getClass();
        File file = m4d.a.e(str) ? new File(b(), str) : null;
        if (file == null) {
            Log.e("[Purchases] - ERROR", "Refusing to write remote config blob with malformed ref '" + str + "'.");
            return false;
        }
        try {
            ai2 ai2Var = new ai2(file);
            FileOutputStream fileOutputStreamK0 = ai2Var.k0();
            try {
                fileOutputStreamK0.write(bArr);
                ai2Var.G(fileOutputStreamK0);
                synchronized (this.u) {
                    j().add(str);
                }
                return true;
            } catch (IOException e) {
                ai2Var.F(fileOutputStreamK0);
                throw e;
            }
        } catch (IOException e2) {
            Log.e("[Purchases] - ERROR", "Failed to persist remote config blob '" + str + "' to disk.", e2);
            return false;
        }
    }

    public final vx v() {
        String strSubstring;
        int i;
        zcl zclVar;
        zcl zclVar2;
        String str = (String) this.v;
        zal zalVar = (zal) this.t;
        if (!nal.P(zalVar.b)) {
            return new vx(qel.B(), new oel(3, 17, false));
        }
        if (val.a()) {
            return new vx(qel.B(), new oel(3, 18, false));
        }
        mel melVarB = zalVar.f.b();
        onk onkVar = melVarB.c;
        hnk hnkVar = hnk.w;
        int iIndexOf = str.indexOf("#");
        if (iIndexOf >= 0) {
            strSubstring = str.substring(0, iIndexOf);
        } else {
            if (str.contains("@")) {
                ds.i("Invalid package name: ".concat(str));
                return null;
            }
            strSubstring = str;
        }
        if (!melVarB.h) {
            i = 14;
        } else if (!melVarB.a || !melVarB.b.contains(hnkVar)) {
            i = 3;
        } else if (onkVar.d() != 0) {
            nx6 nx6Var = melVarB.f;
            if (nx6Var.isEmpty() || nx6Var.contains(strSubstring)) {
                i = melVarB.g.contains(strSubstring) ? 6 : 0;
            } else {
                i = 5;
            }
        } else {
            i = 4;
        }
        if (i != 0) {
            zclVar2 = new zcl(null, new oel(i, true));
        } else {
            try {
                String str2 = melVarB.e;
                if (str2.isEmpty()) {
                    tra traVar = (tra) zalVar.g.get();
                    if (traVar.b()) {
                        str2 = ((ApplicationInfo) traVar.a()).dataDir;
                    } else {
                        dtk.J(Level.WARNING, zalVar.a(), null, "Unable to get GMS application info, using defaults.", new Object[0]);
                        zclVar = new zcl(rcl.a(), new oel(3, 7, false));
                        zclVar2 = zclVar;
                    }
                }
                qzk qzkVar = new qzk(onkVar, str);
                String str3 = File.separator;
                String str4 = melVarB.d;
                String string = qzkVar.b().toString();
                StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + String.valueOf(str3).length() + String.valueOf(str4).length() + String.valueOf(str3).length() + string.length());
                sb.append(str2);
                sb.append(str3);
                sb.append(str4);
                sb.append(str3);
                sb.append(string);
                try {
                    FileInputStream fileInputStream = new FileInputStream(sb.toString());
                    try {
                        zcl zclVar3 = new zcl(rcl.b(gj2.G(fileInputStream)), new oel(5, 2, false));
                        fileInputStream.close();
                        zclVar2 = zclVar3;
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (FileNotFoundException unused) {
                    dtk.J(Level.INFO, zalVar.a(), null, "Shared storage file not found for %s", str);
                    zclVar2 = new zcl(null, new oel(8, false));
                } catch (vok e) {
                    dtk.J(Level.SEVERE, zalVar.a(), e, "Failed to parse snapshot from shared storage for %s", str);
                    zclVar2 = new zcl(null, new oel(9, false));
                }
            } catch (Exception e2) {
                dtk.J(Level.WARNING, zalVar.a(), e2, "Failed to read shared file for %s", str);
                zclVar = new zcl(rcl.a(), new oel(3, 10, false));
            }
        }
        oel oelVar = zclVar2.b;
        boolean z = oelVar.a;
        rcl rclVar = zclVar2.a;
        if (rclVar != null) {
            return new vx(rclVar, oelVar);
        }
        try {
            FileInputStream fileInputStream2 = new FileInputStream((String) ((vfg) this.u).get());
            try {
                aok aokVar = aok.a;
                int i2 = knk.a;
                vx vxVar = new vx(qel.z(fileInputStream2, aok.b), new oel(4, oelVar.c, z));
                fileInputStream2.close();
                return vxVar;
            } catch (Throwable th3) {
                try {
                    fileInputStream2.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (IOException | RuntimeException unused2) {
            dtk.J(Level.INFO, zalVar.a(), null, "Unable to retrieve flag snapshot for %s, using defaults.", str);
            return z ? new vx(qel.B(), new oel(3, 11, true)) : new vx(rcl.a(), new oel(3, 16, false));
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00de A[Catch: NumberFormatException | JSONException -> 0x00eb, NumberFormatException | JSONException -> 0x00eb, TRY_LEAVE, TryCatch #0 {NumberFormatException | JSONException -> 0x00eb, blocks: (B:9:0x002d, B:22:0x005f, B:22:0x005f, B:24:0x0071, B:24:0x0071, B:25:0x007a, B:25:0x007a, B:45:0x00de, B:45:0x00de, B:29:0x0087, B:29:0x0087, B:31:0x0099, B:31:0x0099, B:32:0x00a2, B:32:0x00a2, B:36:0x00ae, B:36:0x00ae, B:40:0x00be, B:40:0x00be, B:44:0x00d2, B:44:0x00d2), top: B:57:0x002d, outer: #1 }] */
    public final Bundle w() {
        h3l h3lVar = (h3l) this.v;
        f4l f4lVar = (f4l) h3lVar.q;
        if (((Bundle) this.u) == null) {
            String string = h3lVar.e0().getString("default_event_parameters", null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals("la")) {
                                                JSONArray jSONArray2 = new JSONArray(jSONObject.getString("v"));
                                                int length = jSONArray2.length();
                                                long[] jArr = new long[length];
                                                for (int i2 = 0; i2 < length; i2++) {
                                                    jArr[i2] = jSONArray2.optLong(i2);
                                                }
                                                bundle.putLongArray(string2, jArr);
                                            } else {
                                                k2l k2lVar = f4lVar.x;
                                                f4l.m(k2lVar);
                                                k2lVar.x.b("Unrecognized persisted bundle type. Type", string3);
                                            }
                                        } else if (string3.equals("ia")) {
                                            JSONArray jSONArray3 = new JSONArray(jSONObject.getString("v"));
                                            int length2 = jSONArray3.length();
                                            int[] iArr = new int[length2];
                                            for (int i3 = 0; i3 < length2; i3++) {
                                                iArr[i3] = jSONArray3.optInt(i3);
                                            }
                                            bundle.putIntArray(string2, iArr);
                                        } else {
                                            k2l k2lVar2 = f4lVar.x;
                                            f4l.m(k2lVar2);
                                            k2lVar2.x.b("Unrecognized persisted bundle type. Type", string3);
                                        }
                                    } else if (string3.equals("s")) {
                                        bundle.putString(string2, jSONObject.getString("v"));
                                    } else {
                                        k2l k2lVar3 = f4lVar.x;
                                        f4l.m(k2lVar3);
                                        k2lVar3.x.b("Unrecognized persisted bundle type. Type", string3);
                                    }
                                } else if (string3.equals("l")) {
                                    bundle.putLong(string2, Long.parseLong(jSONObject.getString("v")));
                                } else {
                                    k2l k2lVar4 = f4lVar.x;
                                    f4l.m(k2lVar4);
                                    k2lVar4.x.b("Unrecognized persisted bundle type. Type", string3);
                                }
                            } else if (string3.equals("d")) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString("v")));
                            } else {
                                k2l k2lVar5 = f4lVar.x;
                                f4l.m(k2lVar5);
                                k2lVar5.x.b("Unrecognized persisted bundle type. Type", string3);
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            k2l k2lVar6 = f4lVar.x;
                            f4l.m(k2lVar6);
                            k2lVar6.x.a("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.u = bundle;
                } catch (JSONException unused2) {
                    k2l k2lVar7 = f4lVar.x;
                    f4l.m(k2lVar7);
                    k2lVar7.x.a("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (((Bundle) this.u) == null) {
                this.u = (Bundle) this.t;
            }
        }
        Bundle bundle2 = (Bundle) this.u;
        ual.p(bundle2);
        return new Bundle(bundle2);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:41:0x0031 A[EDGE_INSN: B:41:0x0031->B:39:0x0031 BREAK  A[LOOP:1: B:12:0x0056->B:44:?], SYNTHETIC] */
    public final void x(onk onkVar, j2d j2dVar, String str) {
        kdl[] kdlVarArr;
        if (!j2dVar.isEmpty() && !((AtomicBoolean) this.t).getAndSet(true)) {
            ztk.J().K(new j7k());
        }
        final byte[] bArrP = onkVar.p();
        ((ConcurrentHashMap) this.u).compute(str, new BiFunction() { // from class: jdl
            @Override // java.util.function.BiFunction
            public final /* synthetic */ Object apply(Object obj, Object obj2) {
                byte[] bArr = (byte[]) obj2;
                byte[] bArr2 = bArrP;
                return Arrays.equals(bArr, bArr2) ? bArr : bArr2;
            }
        });
        npi npiVarL = j2dVar.iterator();
        while (true) {
            fx6 fx6Var = (fx6) npiVarL;
            if (!fx6Var.hasNext()) {
                return;
            }
            AtomicReference atomicReference = (AtomicReference) ((ConcurrentHashMap) this.v).putIfAbsent((String) fx6Var.next(), new AtomicReference(new kdl(str, bArrP)));
            if (atomicReference != null) {
                while (true) {
                    Object obj = atomicReference.get();
                    if (!(obj instanceof kdl)) {
                        kdl[] kdlVarArr2 = (kdl[]) obj;
                        int iBinarySearch = Arrays.binarySearch(kdlVarArr2, str);
                        if (iBinarySearch < 0) {
                            int i = ~iBinarySearch;
                            int length = kdlVarArr2.length;
                            int i2 = length + 1;
                            int i3 = length - i;
                            if (i3 == 0) {
                                kdlVarArr = (kdl[]) Arrays.copyOf(kdlVarArr2, i2);
                            } else {
                                kdl[] kdlVarArr3 = new kdl[i2];
                                System.arraycopy(kdlVarArr2, 0, kdlVarArr3, 0, i);
                                System.arraycopy(kdlVarArr2, i, kdlVarArr3, i + 1, i3);
                                kdlVarArr = kdlVarArr3;
                            }
                            kdlVarArr[i] = new kdl(str, bArrP);
                            do {
                                if (!atomicReference.compareAndSet(obj, kdlVarArr)) {
                                    break;
                                    break;
                                }
                            } while (atomicReference.get() == obj);
                        } else {
                            kdlVarArr2[iBinarySearch].b(bArrP);
                            break;
                        }
                    } else {
                        kdl kdlVar = (kdl) obj;
                        if (!str.equals(kdlVar.a())) {
                            kdl kdlVar2 = new kdl(str, bArrP);
                            kdlVarArr = str.compareTo(kdlVar.a()) < 0 ? new kdl[]{kdlVar2, kdlVar} : new kdl[]{kdlVar, kdlVar2};
                            do {
                                if (!atomicReference.compareAndSet(obj, kdlVarArr)) {
                                    break;
                                }
                            } while (atomicReference.get() == obj);
                        } else {
                            kdlVar.b(bArrP);
                            break;
                        }
                    }
                }
            }
        }
    }

    public final synchronized void y(int i, int i2, long j, long j2) {
        ((f4l) this.t).C.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        AtomicLong atomicLong = (AtomicLong) this.v;
        if (atomicLong.get() == -1 || jElapsedRealtime - atomicLong.get() > 1800000) {
            nfl nflVarC = ((yik) this.u).c(new syg(0, Arrays.asList(new yl9(36301, i, 0, j, j2, null, null, 0, i2))));
            a2l a2lVar = new a2l(this, jElapsedRealtime);
            nflVarC.getClass();
            nflVarC.c(lyg.a, a2lVar);
        }
    }

    public final void z(Bundle bundle) {
        h3l h3lVar = (h3l) this.v;
        f4l f4lVar = (f4l) h3lVar.q;
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        SharedPreferences.Editor editorEdit = h3lVar.e0().edit();
        if (bundle2.size() == 0) {
            editorEdit.remove("default_event_parameters");
        } else {
            JSONArray jSONArray = new JSONArray();
            for (String str : bundle2.keySet()) {
                Object obj = bundle2.get(str);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str);
                        if (obj instanceof String) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "s");
                        } else if (obj instanceof Long) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "l");
                        } else if (obj instanceof int[]) {
                            jSONObject.put("v", Arrays.toString((int[]) obj));
                            jSONObject.put("t", "ia");
                        } else if (obj instanceof long[]) {
                            jSONObject.put("v", Arrays.toString((long[]) obj));
                            jSONObject.put("t", "la");
                        } else if (obj instanceof Double) {
                            jSONObject.put("v", obj.toString());
                            jSONObject.put("t", "d");
                        } else {
                            k2l k2lVar = f4lVar.x;
                            f4l.m(k2lVar);
                            k2lVar.x.b("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                        }
                        jSONArray.put(jSONObject);
                    } catch (JSONException e) {
                        k2l k2lVar2 = f4lVar.x;
                        f4l.m(k2lVar2);
                        k2lVar2.x.b("Cannot serialize bundle value to SharedPreferences", e);
                    }
                }
            }
            editorEdit.putString("default_event_parameters", jSONArray.toString());
        }
        editorEdit.apply();
        this.u = bundle2;
    }

    public /* synthetic */ fsc(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    public fsc(Context context, f4l f4lVar) {
        this.q = (byte) 16;
        this.v = new AtomicLong(-1L);
        this.u = new yik(context, yik.k, new tyg("measurement:api"), a36.c);
        this.t = f4lVar;
    }

    public fsc(h3l h3lVar) {
        this.q = (byte) 17;
        this.v = h3lVar;
        ual.m("default_event_parameters");
        this.t = new Bundle();
    }

    public fsc(zal zalVar, String str) {
        this.q = (byte) 19;
        this.t = zalVar;
        this.v = str;
        this.u = d26.F(new y9e((Object) zalVar, (Object) str, (byte) 24));
    }

    public fsc(nck nckVar, cja cjaVar, qz qzVar) {
        this.q = (byte) 5;
        cjaVar.getClass();
        this.t = nckVar;
        this.u = cjaVar;
        this.v = qzVar;
    }

    public fsc(iph iphVar, bkc bkcVar) {
        this.q = (byte) 11;
        this.t = iphVar;
        this.u = bkcVar;
        this.v = new Object();
    }

    public fsc(Context context) {
        this.q = (byte) 1;
        this.t = context;
        this.u = new Object();
    }

    public fsc(y9e y9eVar, p26 p26Var, x54 x54Var) {
        this.q = (byte) 8;
        this.t = y9eVar;
        this.u = p26Var;
        this.v = new keg();
    }

    public fsc(SystemForegroundService systemForegroundService) {
        this.q = (byte) 4;
        this.t = new ss7(systemForegroundService, true);
        this.u = new Handler(Looper.getMainLooper());
    }

    public fsc(n37 n37Var, ne4 ne4Var, c80 c80Var, c80 c80Var2, ir4 ir4Var) {
        this.q = (byte) 0;
        this.t = n37Var;
        this.u = ne4Var;
        this.v = ir4Var;
    }

    public fsc(byte b) {
        this.q = b;
        switch (b) {
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                this.t = new WeakHashMap();
                this.u = new WeakHashMap();
                this.v = new WeakHashMap();
                break;
            case 18:
                this.t = new AtomicBoolean(false);
                this.u = new ConcurrentHashMap();
                this.v = new ConcurrentHashMap();
                break;
            default:
                this.t = new AtomicReference(leg.h);
                this.u = new Object();
                break;
        }
    }

    public fsc(Context context, TypedArray typedArray) {
        this.q = (byte) 10;
        this.t = context;
        this.u = typedArray;
    }

    public fsc(int i) {
        this.q = (byte) 9;
        this.t = i != 1 ? new ch8(i) : null;
    }
}
