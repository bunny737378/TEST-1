package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.LocaleList;
import android.telephony.TelephonyManager;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class pp6 implements vh2, yp1, vw2, fzf, bn5, de0, ge0 {
    public static final pp6 t;
    public static final pp6 u;
    public static final cu w;
    public static final cu x;
    public final /* synthetic */ byte q;
    public static final cu v = new cu(0);
    public static final pp6 y = new pp6(5);
    public static final eh7 z = eh7.q;
    public static final z04 A = new z04(1.0f, 1.0f);
    public static final pp6 B = new pp6(6);
    public static final pp6 C = new pp6(7);
    public static final pp6 D = new pp6(8);
    public static final pp6 E = new pp6(9);
    public static final pp6 F = new pp6(10);
    public static final pp6 G = new pp6(12);
    public static final pp6 H = new pp6(13);
    public static final /* synthetic */ pp6 I = new pp6(14);
    public static final pp6 J = new pp6(15);
    public static final pp6 K = new pp6(16);
    public static final pp6 L = new pp6(17);
    public static final pp6 M = new pp6(18);
    public static final pp6 N = new pp6(19);
    public static final yak O = new yak();

    static {
        byte b = 1;
        t = new pp6(b);
        byte b2 = 2;
        u = new pp6(b2);
        w = new cu(b);
        x = new cu(b2);
    }

    public /* synthetic */ pp6(byte b) {
        this.q = b;
    }

    public static fv7 A(float f, List list) {
        return new fv7(list, null, ((long) Float.floatToRawIntBits(f)) & 4294967295L, ((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L);
    }

    public static fv7 B(k3b[] k3bVarArr) {
        return r((k3b[]) Arrays.copyOf(k3bVarArr, k3bVarArr.length), ((long) Float.floatToRawIntBits(0.0f)) & 4294967295L, ((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) & 4294967295L);
    }

    public static pl3 d(v66 v66Var) {
        v66Var.getClass();
        return f(v66Var.a(), v66Var.d, v66Var.e.a(), v66Var.f ? cm3.LOAD_SHEDDER : cm3.MAIN, false, tp4.q);
    }

    public static pl3 f(JSONObject jSONObject, Date date, yxi yxiVar, cm3 cm3Var, boolean z2, Set set) throws JSONException {
        ds4 ds4Var;
        Date dateD;
        jSONObject.getClass();
        yxiVar.getClass();
        cm3Var.getClass();
        JSONObject jSONObject2 = jSONObject.getJSONObject("subscriber");
        JSONObject jSONObject3 = jSONObject2.getJSONObject("non_subscriptions");
        JSONObject jSONObject4 = new JSONObject();
        Iterator<String> itKeys = jSONObject3.keys();
        itKeys.getClass();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONArray jSONArray = jSONObject3.getJSONArray(next);
            int length = jSONArray.length();
            if (length > 0) {
                jSONObject4.put(next, jSONArray.getJSONObject(length - 1));
            }
        }
        JSONObject jSONObject5 = jSONObject2.getJSONObject("subscriptions");
        jSONObject5.getClass();
        HashMap mapW = w("expires_date", jSONObject5);
        LinkedHashMap linkedHashMapW = jk8.W(w("purchase_date", jSONObject5), w("purchase_date", jSONObject4));
        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("entitlements");
        Date dateD2 = date == null ? b97.d(jSONObject.getString("request_date")) : date;
        Date dateD3 = b97.d(jSONObject2.getString("first_seen"));
        if (jSONObjectOptJSONObject != null) {
            dateD2.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<String> itKeys2 = jSONObjectOptJSONObject.keys();
            itKeys2.getClass();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                JSONObject jSONObject6 = jSONObjectOptJSONObject.getJSONObject(next2);
                String strOptString = jSONObject6.optString("product_identifier");
                strOptString.getClass();
                if (strOptString.length() <= 0) {
                    strOptString = null;
                }
                if (strOptString != null) {
                    if (jSONObject5.has(strOptString)) {
                        next2.getClass();
                        JSONObject jSONObject7 = jSONObject5.getJSONObject(strOptString);
                        jSONObject7.getClass();
                        linkedHashMap.put(next2, zr4.w(jSONObject6, next2, jSONObject7, dateD2, yxiVar));
                    } else if (jSONObject4.has(strOptString)) {
                        next2.getClass();
                        JSONObject jSONObject8 = jSONObject4.getJSONObject(strOptString);
                        jSONObject8.getClass();
                        linkedHashMap.put(next2, zr4.w(jSONObject6, next2, jSONObject8, dateD2, yxiVar));
                    }
                }
            }
            ds4Var = new ds4(linkedHashMap, yxiVar);
        } else {
            Map map = Collections.EMPTY_MAP;
            map.getClass();
            ds4Var = new ds4(map, yxiVar);
        }
        String strJ0 = v7h.j0("management_url", jSONObject2);
        String strJ1 = v7h.j0("original_purchase_date", jSONObject2);
        if (strJ1 == null || (dateD = b97.d(strJ1)) == null) {
            dateD = null;
        }
        dateD2.getClass();
        int iOptInt = jSONObject.optInt("schema_version", 3);
        dateD3.getClass();
        String strOptString2 = jSONObject2.optString("original_app_user_id");
        strOptString2.getClass();
        return new pl3(ds4Var, mapW, linkedHashMapW, dateD2, iOptInt, dateD3, strOptString2, strJ0 != null ? Uri.parse(strJ0) : null, dateD, jSONObject, cm3Var, z2, set);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d1 A[RETURN] */
    public static xt1 h(String str) {
        int i;
        char cCharAt;
        str.getClass();
        byte[] bArr = a.a;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArrCopyOf = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i3 >= length) {
                int i7 = i4 % 4;
                if (i7 != 1) {
                    if (i7 == 2) {
                        bArrCopyOf[i6] = (byte) ((i5 << 12) >> 16);
                        i6++;
                    } else if (i7 == 3) {
                        int i8 = i5 << 6;
                        int i9 = i6 + 1;
                        bArrCopyOf[i6] = (byte) (i8 >> 16);
                        i6 += 2;
                        bArrCopyOf[i9] = (byte) (i8 >> 8);
                    }
                    if (i6 != i2) {
                        bArrCopyOf = Arrays.copyOf(bArrCopyOf, i6);
                    }
                }
                if (bArrCopyOf != null) {
                    return new xt1(bArrCopyOf);
                }
                return null;
            }
            char cCharAt2 = str.charAt(i3);
            if ('A' <= cCharAt2 && cCharAt2 < '[') {
                i = cCharAt2 - 'A';
            } else if ('a' <= cCharAt2 && cCharAt2 < '{') {
                i = cCharAt2 - 'G';
            } else if ('0' <= cCharAt2 && cCharAt2 < ':') {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else {
                if (cCharAt2 != '/' && cCharAt2 != '_') {
                    if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                        break;
                    }
                } else {
                    i = 63;
                }
                i3++;
            }
            i5 = (i5 << 6) | i;
            i4++;
            if (i4 % 4 == 0) {
                bArrCopyOf[i6] = (byte) (i5 >> 16);
                int i10 = i6 + 2;
                bArrCopyOf[i6 + 1] = (byte) (i5 >> 8);
                i6 += 3;
                bArrCopyOf[i10] = (byte) i5;
            }
            i3++;
        }
        bArrCopyOf = null;
        if (bArrCopyOf != null) {
            return new xt1(bArrCopyOf);
        }
        return null;
    }

    public static xt1 j(String str) {
        if (str.length() % 2 != 0) {
            ds.g("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i << 1;
            bArr[i] = (byte) (ul8.v(str.charAt(i2 + 1)) + (ul8.v(str.charAt(i2)) << 4));
        }
        return new xt1(bArr);
    }

    public static xt1 m(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(g52.a);
        bytes.getClass();
        xt1 xt1Var = new xt1(bytes);
        xt1Var.u = str;
        return xt1Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0029  */
    public static String o(Context context) {
        String upperCase;
        String country;
        String networkCountryIso;
        String simCountryIso;
        context.getClass();
        Object systemService = context.getSystemService("phone");
        String str = null;
        TelephonyManager telephonyManager = systemService instanceof TelephonyManager ? (TelephonyManager) systemService : null;
        if (telephonyManager == null || (simCountryIso = telephonyManager.getSimCountryIso()) == null) {
            upperCase = null;
        } else {
            upperCase = simCountryIso.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            if (upperCase.length() <= 0) {
                upperCase = null;
            }
        }
        if (upperCase != null) {
            return upperCase;
        }
        Object systemService2 = context.getSystemService("phone");
        TelephonyManager telephonyManager2 = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
        if (telephonyManager2 != null && (networkCountryIso = telephonyManager2.getNetworkCountryIso()) != null) {
            String upperCase2 = networkCountryIso.toUpperCase(Locale.ROOT);
            upperCase2.getClass();
            if (upperCase2.length() > 0) {
                str = upperCase2;
            }
        }
        if (str != null) {
            return str;
        }
        qd8 qd8VarC = k70.c();
        qd8VarC.getClass();
        if (qd8VarC.c()) {
            String country2 = Locale.getDefault().getCountry();
            return country2 == null ? "en" : country2;
        }
        Locale localeB = qd8VarC.b(0);
        return (localeB == null || (country = localeB.getCountry()) == null) ? "en" : country;
    }

    public static fv7 q(k3b[] k3bVarArr) {
        return r((k3b[]) Arrays.copyOf(k3bVarArr, k3bVarArr.length), ((long) Float.floatToRawIntBits(0.0f)) << 32, ((long) Float.floatToRawIntBits(Float.POSITIVE_INFINITY)) << 32);
    }

    public static fv7 r(k3b[] k3bVarArr, long j, long j2) {
        ArrayList arrayList = new ArrayList(k3bVarArr.length);
        for (k3b k3bVar : k3bVarArr) {
            wl2 wl2Var = (wl2) k3bVar.t;
            long j3 = wl2Var.a;
            arrayList.add(wl2Var);
        }
        ArrayList arrayList2 = new ArrayList(k3bVarArr.length);
        for (k3b k3bVar2 : k3bVarArr) {
            arrayList2.add(Float.valueOf(((Number) k3bVar2.q).floatValue()));
        }
        return new fv7(arrayList, arrayList2, j, j2);
    }

    public static Context s(Context context, kb0 kb0Var) {
        context.getClass();
        kb0Var.getClass();
        Locale localeForLanguageTag = Locale.forLanguageTag(kb0Var.t);
        gu3 gu3Var = gu3.a;
        localeForLanguageTag.getClass();
        hu huVar = hu.a;
        hu.b = localeForLanguageTag;
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(localeForLanguageTag);
        configuration.setLocales(new LocaleList(localeForLanguageTag));
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        contextCreateConfigurationContext.getClass();
        return contextCreateConfigurationContext;
    }

    public static xt1 v(byte[] bArr) {
        int length = bArr.length;
        ayc.n(bArr.length, 0L, length);
        return new xt1(ze0.E0(bArr, 0, length));
    }

    public static HashMap w(String str, JSONObject jSONObject) throws JSONException {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.getJSONObject(next).optString("product_plan_identifier");
            strOptString.getClass();
            if (strOptString.length() <= 0) {
                strOptString = null;
            }
            JSONObject jSONObject2 = jSONObject.getJSONObject(next);
            if (strOptString != null) {
                next = next + ':' + strOptString;
            }
            jSONObject2.getClass();
            map.put(next, v7h.i0(str, jSONObject2));
        }
        return map;
    }

    public static xpc x(k3b[] k3bVarArr, long j, float f, int i) {
        if ((i & 2) != 0) {
            j = 9205357640488583168L;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            f = Float.POSITIVE_INFINITY;
        }
        float f2 = f;
        ArrayList arrayList = new ArrayList(k3bVarArr.length);
        for (k3b k3bVar : k3bVarArr) {
            wl2 wl2Var = (wl2) k3bVar.t;
            long j3 = wl2Var.a;
            arrayList.add(wl2Var);
        }
        ArrayList arrayList2 = new ArrayList(k3bVarArr.length);
        for (k3b k3bVar2 : k3bVarArr) {
            arrayList2.add(Float.valueOf(((Number) k3bVar2.q).floatValue()));
        }
        return new xpc(arrayList, arrayList2, j2, f2);
    }

    public static void y(kb0 kb0Var) {
        qd8 qd8VarA = qd8.a(kb0Var.t);
        qd8VarA.getClass();
        j70 j70Var = k70.q;
        if (Build.VERSION.SDK_INT >= 33) {
            Object objD = k70.d();
            if (objD != null) {
                i70.k(objD, LocaleList.forLanguageTags(qd8VarA.d()));
            }
        } else if (!qd8VarA.equals(k70.u)) {
            synchronized (k70.z) {
                k70.u = qd8VarA;
                k70.a();
            }
        }
        gu3 gu3Var = gu3.a;
        Locale localeForLanguageTag = Locale.forLanguageTag(kb0Var.t);
        localeForLanguageTag.getClass();
        hu huVar = hu.a;
        hu.b = localeForLanguageTag;
    }

    public static tji z() {
        return ayc.o0(200, 0, null, 6);
    }

    @Override // defpackage.de0, defpackage.ge0
    public final float a() {
        return 0.0f;
    }

    @Override // defpackage.yp1
    public final w04 b() {
        return A;
    }

    public final void c(sr9 sr9Var, float f, float f2, jhd jhdVar, long j, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        final float f3;
        final float f4;
        final jhd jhdVar2;
        final long j2;
        sr9 sr9Var3;
        float f5;
        long j3;
        jhd jhdVar3;
        float f6;
        uu5Var.k0(-1364277227);
        int i2 = i | 9366;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                jhd jhdVar4 = ((pl8) uu5Var.k(sl8.a)).c.e;
                long jE = dn2.e(18, uu5Var);
                sr9Var3 = pr9.q;
                f5 = 32.0f;
                j3 = jE;
                jhdVar3 = jhdVar4;
                f6 = 4.0f;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var;
                f5 = f;
                f6 = f2;
                jhdVar3 = jhdVar;
                j3 = j;
            }
            uu5Var.s();
            String strA = bv3.A(R.string.m3c_bottom_sheet_drag_handle_description, uu5Var);
            int i3 = uqe.a;
            sr9 sr9VarH0 = leg.H0(sr9Var3, 0.0f, 22.0f, 1);
            boolean zG = uu5Var.g(strA);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new u6(strA, (byte) 15);
                uu5Var.t0(objT);
            }
            long j4 = j3;
            gjg.a(a8e.b(sr9VarH0, false, (gt5) objT), jhdVar3, j4, 0L, 0.0f, 0.0f, null, ul8.N(-1039573072, new fm1(f5, f6), uu5Var), uu5Var, 12582912, 120);
            jhdVar2 = jhdVar3;
            j2 = j4;
            sr9Var2 = sr9Var3;
            f3 = f5;
            f4 = f6;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            f3 = f;
            f4 = f2;
            jhdVar2 = jhdVar;
            j2 = j;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(sr9Var2, f3, f4, jhdVar2, j2, i) { // from class: gm1
                public final /* synthetic */ sr9 t;
                public final /* synthetic */ float u;
                public final /* synthetic */ float v;
                public final /* synthetic */ jhd w;
                public final /* synthetic */ long x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(196609);
                    this.q.c(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    @Override // defpackage.de0
    public final void e(w04 w04Var, int i, int[] iArr, eh7 eh7Var, int[] iArr2) {
        if (eh7Var == eh7.q) {
            jn4.V(i, iArr, iArr2, false);
        } else {
            jn4.V(i, iArr, iArr2, true);
        }
    }

    @Override // defpackage.vw2
    public final Object g(v70 v70Var) {
        Object objG = v70Var.g(new plc(boi.class, Executor.class));
        objG.getClass();
        return e77.w((Executor) objG);
    }

    @Override // defpackage.yp1
    public final eh7 getLayoutDirection() {
        return z;
    }

    @Override // defpackage.yp1
    public final long i() {
        return 9205357640488583168L;
    }

    @Override // defpackage.fzf
    public final boolean k(Object obj, Object obj2) {
        return false;
    }

    @Override // defpackage.ge0
    public final void l(w04 w04Var, int i, int[] iArr, int[] iArr2) {
        jn4.V(i, iArr, iArr2, false);
    }

    public final bpi n(Object obj) {
        rv5 rv5Var = (rv5) obj;
        bpi bpiVar = rv5Var.unknownFields;
        if (bpiVar != bpi.f) {
            return bpiVar;
        }
        bpi bpiVar2 = new bpi(0, new int[8], new Object[8], true);
        rv5Var.unknownFields = bpiVar2;
        return bpiVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.vh2
    public final void p(jn6 jn6Var, ojg ojgVar) throws z0 {
        byte b = 0;
        byte b2 = 19;
        byte b3 = 1;
        byte b4 = 2;
        ja3 ja3Var = null;
        switch (this.q) {
            case 1:
                vt5 vt5Var = (vt5) ojgVar;
                p26 p26Var = new p26("ObservableContent", b2);
                ap6 ap6Var = jn6Var.v;
                p26 p26Var2 = ap6.l;
                ArrayList arrayList = ap6Var.a;
                p26Var2.getClass();
                if (!ap6Var.e(p26Var)) {
                    int iC = ap6Var.c(p26Var2);
                    if (iC == -1) {
                        throw new z0("Phase " + p26Var2 + " was not registered for this pipeline", (byte) 2);
                    }
                    int i = iC + 1;
                    int size = arrayList.size() - 1;
                    if (i <= size) {
                        while (true) {
                            Object obj = arrayList.get(i);
                            uhb uhbVar = obj instanceof uhb ? (uhb) obj : null;
                            if (uhbVar != null) {
                                bki bkiVar = uhbVar.b;
                                fib fibVar = bkiVar instanceof fib ? (fib) bkiVar : null;
                                if (fibVar != null && fibVar.h == p26Var2) {
                                    iC = i;
                                }
                                if (i != size) {
                                    i++;
                                }
                            }
                        }
                    }
                    arrayList.add(iC + 1, new uhb(p26Var, new fib(p26Var2)));
                }
                ap6Var.f(p26Var, new kl(vt5Var, ja3Var, b));
                return;
            case 15:
                vt5 vt5Var2 = (vt5) ojgVar;
                p26 p26Var3 = new p26("BeforeReceive", b2);
                ap6 ap6Var2 = jn6Var.w;
                p26 p26Var4 = ap6.n;
                ap6Var2.getClass();
                p26Var4.getClass();
                if (!ap6Var2.e(p26Var3)) {
                    int iC2 = ap6Var2.c(p26Var4);
                    if (iC2 == -1) {
                        throw new z0("Phase " + p26Var4 + " was not registered for this pipeline", (byte) 2);
                    }
                    ap6Var2.a.add(iC2, new uhb(p26Var3, new gib()));
                }
                ap6Var2.f(p26Var3, new yzc(vt5Var2, ja3Var, b));
                return;
            case 16:
                jn6Var.v.f(ap6.i, new yzc((vt5) ojgVar, ja3Var, b3));
                return;
            case 17:
                vt5 vt5Var3 = (vt5) ojgVar;
                hi2 hi2Var = lq6.b;
                al0 al0Var = xn6.a;
                j23 j23Var = (j23) jn6Var.z.d(xn6.a);
                Object objD = j23Var != null ? j23Var.d(lq6.c) : null;
                if (objD != null) {
                    ((lq6) objD).a.add(new lp6(b4, ja3Var, vt5Var3, jn6Var));
                    return;
                }
                StringBuilder sb = new StringBuilder("Plugin ");
                sb.append(hi2Var);
                al0 al0Var2 = lq6.c;
                sb.append(" is not installed. Consider using `install(");
                sb.append(al0Var2);
                sb.append(")` in client config first.");
                throw new IllegalStateException(sb.toString());
            default:
                jn6Var.v.f(ap6.i, new sy3(ojgVar, ja3Var, (byte) 5));
                return;
        }
    }

    public final void t(String str) {
        yib yibVar = yib.a;
        yib.a.j(4, str, null);
    }

    public final String toString() {
        switch (this.q) {
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return "NeverEqualPolicy";
            case 25:
                return "Arrangement#Center";
            default:
                return super.toString();
        }
    }

    public final boolean u(int i, hj2 hj2Var, Object obj) throws p87 {
        gj2 gj2Var = (gj2) hj2Var.d;
        int i2 = hj2Var.a;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            hj2Var.y(0);
            ((bpi) obj).c(i3 << 3, Long.valueOf(gj2Var.n()));
            return true;
        }
        if (i4 == 1) {
            hj2Var.y(1);
            ((bpi) obj).c((i3 << 3) | 1, Long.valueOf(gj2Var.k()));
            return true;
        }
        if (i4 == 2) {
            ((bpi) obj).c((i3 << 3) | 2, hj2Var.g());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                if (i != 0) {
                    return false;
                }
                throw new p87("Protocol message end-group tag did not match expected tag.");
            }
            if (i4 != 5) {
                throw p87.b();
            }
            hj2Var.y(5);
            ((bpi) obj).c((i3 << 3) | 5, Integer.valueOf(gj2Var.j()));
            return true;
        }
        bpi bpiVar = new bpi(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new p87("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (hj2Var.a() != Integer.MAX_VALUE && u(i7, hj2Var, bpiVar)) {
        }
        if (i6 != hj2Var.a) {
            throw new p87("Protocol message end-group tag did not match expected tag.");
        }
        if (bpiVar.e) {
            bpiVar.e = false;
        }
        ((bpi) obj).c(i5 | 3, bpiVar);
        return true;
    }
}
