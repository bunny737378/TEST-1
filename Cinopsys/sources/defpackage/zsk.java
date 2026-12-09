package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.cinopsys.movieshows.data.worker.CleanupWorker;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class zsk {
    public static g5l a;
    public static final cz2 b = new cz2(-978452112, false, new e00(16));
    public static final cz2 c = new cz2(960530026, false, new hz2(1));
    public static final cz2 d = new cz2(612066005, false, new hz2(2));
    public static final xw2 e = new xw2((byte) 14);
    public static final i9e[] f = new i9e[0];
    public static final uug g = new uug(5);
    public static fm4 h;
    public static jw6 i;

    public static final e4a A(rg5 rg5Var, Object obj, ss7 ss7Var, uu5 uu5Var, int i2) {
        ds7 ds7Var = ds7.v;
        Object obj2 = ip4.q;
        Object[] objArr = {rg5Var, ss7Var, ds7Var, obj2};
        byte b2 = 0;
        boolean zI = uu5Var.i(ss7Var) | ((((i2 & 7168) ^ 3072) > 2048 && uu5Var.e(ds7Var.ordinal())) || (i2 & 3072) == 2048) | uu5Var.i(obj2) | uu5Var.i(rg5Var);
        Object objT = uu5Var.T();
        ja3 ja3Var = null;
        Object obj3 = a13.a;
        if (zI || objT == obj3) {
            objT = new oy0((byte) 10, ja3Var, (Object) ss7Var, (Object) rg5Var);
            uu5Var.t0(objT);
        }
        ut5 ut5Var = (ut5) objT;
        Object objT2 = uu5Var.T();
        if (objT2 == obj3) {
            objT2 = tl8.B(obj);
            uu5Var.t0(objT2);
        }
        e4a e4aVar = (e4a) objT2;
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 4);
        boolean zI2 = uu5Var.i(ut5Var);
        Object objT3 = uu5Var.T();
        if (zI2 || objT3 == obj3) {
            objT3 = new izf(ut5Var, e4aVar, ja3Var, b2);
            uu5Var.t0(objT3);
        }
        jn4.l(objArrCopyOf, (ut5) objT3, uu5Var);
        return e4aVar;
    }

    public static final e4a B(l5g l5gVar, uu5 uu5Var) {
        return A(l5gVar, l5gVar.getValue(), ((ns7) uu5Var.k(ua8.a)).h(), uu5Var, 0);
    }

    public static final i9e[] C(List list) {
        i9e[] i9eVarArr;
        if (list == null || list.isEmpty()) {
            list = null;
        }
        return (list == null || (i9eVarArr = (i9e[]) list.toArray(new i9e[0])) == null) ? f : i9eVarArr;
    }

    public static final boolean D(int i2, int i3) {
        return (i2 & i3) == i3;
    }

    public static s47 E(int i2, int i3) {
        return new s47(i2, i3, -1);
    }

    public static final LinkedHashMap F(Map map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap;
    }

    public static final String G(String str, int i2, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        if (i2 >= 0) {
            sb.append("Unexpected JSON token at offset " + i2 + ": ");
        }
        sb.append(str);
        if (str2 != null && !xcg.X0(str2)) {
            sb.append(" at path: ");
            sb.append(str2);
        }
        if (str3 != null && !xcg.X0(str3)) {
            sb.append("\n".concat(str3));
        }
        if (str4 != null) {
            sb.append("\nJSON input: ");
            sb.append(str4);
        }
        return sb.toString();
    }

    public static final yb3 H(da3 da3Var) {
        yb3 yb3Var = da3Var.q;
        return yb3Var.R(akd.H) == null ? yb3Var.O(ick.i()) : yb3Var;
    }

    public static final jw6 I() {
        jw6 jw6Var = i;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Rounded.PlayArrow", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(8.0f, 6.82f));
        arrayList.add(new j7b(10.36f));
        arrayList.add(new c7b(0.0f, 0.79f, 0.87f, 1.27f, 1.54f, 0.84f));
        arrayList.add(new e7b(8.14f, -5.18f));
        arrayList.add(new c7b(0.62f, -0.39f, 0.62f, -1.29f, 0.0f, -1.69f));
        arrayList.add(new w6b(9.54f, 5.98f));
        arrayList.add(new u6b(8.87f, 5.55f, 8.0f, 6.03f, 8.0f, 6.82f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        i = jw6VarB;
        return jw6VarB;
    }

    public static final int J(bjd bjdVar) {
        bjdVar.getClass();
        jjd jjdVarF0 = bjdVar.f0("SELECT changes()");
        try {
            jjdVarF0.Z();
            int i2 = (int) jjdVarF0.getLong(0);
            bv3.l(jjdVarF0, null);
            return i2;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                bv3.l(jjdVarF0, th);
                throw th2;
            }
        }
    }

    public static final int K(int i2, int i3) {
        return (i2 >> i3) & 31;
    }

    public static final void L(b2 b2Var, String str) {
        b2Var.s(b2Var.t - 1, "Trailing comma before the end of JSON ".concat(str), "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingComma = true' in 'Json {}' builder to support them.");
        throw null;
    }

    public static Handler M() {
        return Build.VERSION.SDK_INT >= 28 ? n50.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper());
    }

    public static final CharSequence N(CharSequence charSequence, int i2) {
        charSequence.getClass();
        if (charSequence.length() >= 200) {
            if (i2 != -1) {
                int i3 = i2 - 30;
                int i4 = i2 + 30;
                String str = i3 <= 0 ? "" : ".....";
                String str2 = i4 >= charSequence.length() ? "" : ".....";
                StringBuilder sb = new StringBuilder(str);
                if (i3 < 0) {
                    i3 = 0;
                }
                int length = charSequence.length();
                if (i4 > length) {
                    i4 = length;
                }
                sb.append(charSequence.subSequence(i3, i4).toString());
                sb.append(str2);
                return sb.toString();
            }
            int length2 = charSequence.length() - 60;
            if (length2 > 0) {
                return "....." + charSequence.subSequence(length2, charSequence.length()).toString();
            }
        }
        return charSequence;
    }

    public static final String O(Number number, String str) {
        StringBuilder sb = new StringBuilder("Unexpected special floating-point value ");
        sb.append(number);
        return tb2.q(sb, str != null ? lra.p(" with key ", str, ". ") : ". ", "By default, non-finite floating point values are prohibited because they do not conform JSON specification.");
    }

    public static final int R(int i2, String str) {
        return (str.charAt(i2) << 7) + str.charAt(i2 + 1);
    }

    public static final c5h S(int i2, int i3, uu5 uu5Var) {
        boolean z = true;
        int i4 = (i3 & 1) != 0 ? 8 : 1;
        fn5 fn5Var = (fn5) uu5Var.k(x13.g);
        pd8 pd8Var = (pd8) uu5Var.k(x13.k);
        w04 w04Var = (w04) uu5Var.k(x13.e);
        eh7 eh7Var = (eh7) uu5Var.k(x13.j);
        boolean zG = uu5Var.g(fn5Var) | uu5Var.g(pd8Var) | uu5Var.g(w04Var) | uu5Var.e(eh7Var.ordinal());
        if ((((i2 & 14) ^ 6) <= 4 || !uu5Var.e(i4)) && (i2 & 6) != 4) {
            z = false;
        }
        boolean z2 = zG | z;
        Object objT = uu5Var.T();
        if (z2 || objT == a13.a) {
            Object c5hVar = new c5h(fn5Var, pd8Var, w04Var, eh7Var, i4);
            uu5Var.t0(c5hVar);
            objT = c5hVar;
        }
        return (c5h) objT;
    }

    public static final k3b T(String str, String str2) {
        Object obj;
        Object next;
        ws4 ws4Var = lv1.y;
        g2 g2VarE = tb2.e(ws4Var, ws4Var);
        do {
            obj = null;
            if (!g2VarE.hasNext()) {
                next = null;
                break;
            }
            next = g2VarE.next();
        } while (!e77.i(((lv1) next).name(), str));
        lv1 lv1Var = (lv1) next;
        if (lv1Var == null) {
            lv1Var = lv1.v;
        }
        ws4 ws4Var2 = kv1.v;
        g2 g2VarE2 = tb2.e(ws4Var2, ws4Var2);
        while (g2VarE2.hasNext()) {
            Object next2 = g2VarE2.next();
            if (e77.i(((kv1) next2).name(), str2)) {
                obj = next2;
                break;
            }
        }
        kv1 kv1Var = (kv1) obj;
        if (kv1Var == null) {
            kv1Var = lv1Var == lv1.w ? kv1.t : kv1.q;
        }
        if (lv1Var == lv1.w) {
            lv1Var = lv1.v;
        }
        return new k3b(lv1Var, kv1Var);
    }

    public static final zy5 U(p06 p06Var, jz5 jz5Var, iz5 iz5Var) {
        float f2;
        jy5 jy5Var = p06Var.a;
        jz5Var.getClass();
        float f3 = jz5Var.b;
        long j = jz5Var.a;
        if (!iz5Var.a && !iz5Var.b) {
            return null;
        }
        if (f3 > 0.0f && Math.abs(f3) <= Float.MAX_VALUE) {
            int i2 = (int) (j >> 32);
            if (Math.abs(Float.intBitsToFloat(i2)) <= Float.MAX_VALUE) {
                int i3 = (int) (j & 4294967295L);
                if (Math.abs(Float.intBitsToFloat(i3)) <= Float.MAX_VALUE) {
                    long j2 = jy5Var.a;
                    if (!s06.Z(j2)) {
                        return null;
                    }
                    long jL = l(p06Var, f3 / ysf.b(jy5Var.c), iz5Var);
                    int i4 = (int) (j2 >> 32);
                    int iIntBitsToFloat = (int) Float.intBitsToFloat(i4);
                    int i5 = (int) (j2 & 4294967295L);
                    int iIntBitsToFloat2 = (int) Float.intBitsToFloat(i5);
                    int i6 = (int) (jL >> 32);
                    int iU = u((int) Math.floor(Float.intBitsToFloat(i2) - ((i6 - 1) / 2.0f)), 0, iIntBitsToFloat - i6);
                    int i7 = (int) (jL & 4294967295L);
                    int iU2 = u((int) Math.floor(Float.intBitsToFloat(i3) - ((i7 - 1) / 2.0f)), 0, iIntBitsToFloat2 - i7);
                    w47 w47Var = new w47(iU, iU2, i6 + iU, i7 + iU2);
                    w47 w47Var2 = new w47(u((int) Math.floor(Float.intBitsToFloat(i2) - f3), 0, (int) Float.intBitsToFloat(i4)), u((int) Math.floor(Float.intBitsToFloat(i3) - f3), 0, (int) Float.intBitsToFloat(i5)), u((int) Math.ceil(Float.intBitsToFloat(i2) + f3), 0, (int) Float.intBitsToFloat(i4)), u((int) Math.ceil(Float.intBitsToFloat(i3) + f3), 0, (int) Float.intBitsToFloat(i5)));
                    if (w47Var.e() <= 0 || w47Var.b() <= 0 || w47Var2.e() <= 0 || w47Var2.b() <= 0) {
                        return null;
                    }
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(iU)) << 32) | (((long) Float.floatToRawIntBits(iU2)) & 4294967295L);
                    float fE = w47Var.e();
                    jy5 jy5VarA = jy5.a(jy5Var, (((long) Float.floatToRawIntBits(w47Var.b())) & 4294967295L) | (Float.floatToRawIntBits(fE) << 32), rma.h(jy5Var.b, jFloatToRawIntBits), 12);
                    long jH = rma.h(j, jFloatToRawIntBits);
                    float f4 = jz5Var.d;
                    float f5 = iz5Var.c;
                    if (f5 < 0.0f) {
                        f5 = 0.0f;
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    return new zy5(w47Var, w47Var2, jy5VarA, new jz5(jz5Var.b, jz5Var.c, t(f4, f2, f5), jz5Var.e, jH));
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x005a  */
    /* JADX WARN: Code duplicated, block: B:31:0x005c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x0036 A[SYNTHETIC] */
    public static final iz5 V(fz5 fz5Var) {
        boolean z;
        t06 t06Var;
        boolean z2;
        fz5Var.getClass();
        ez5 ez5Var = fz5Var.a;
        Float fValueOf = null;
        bz5 bz5Var = ez5Var != null ? ez5Var.b : null;
        ez5 ez5Var2 = fz5Var.b;
        bz5 bz5Var2 = ez5Var2 != null ? ez5Var2.b : null;
        ez5 ez5Var3 = fz5Var.c;
        ArrayList arrayList = (ArrayList) ze0.M0(new bz5[]{bz5Var, bz5Var2, ez5Var3 != null ? ez5Var3.b : null});
        boolean z3 = false;
        if (arrayList.isEmpty()) {
            z = false;
        } else {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    bz5 bz5Var3 = (bz5) obj;
                    t06 t06Var2 = bz5Var3.b;
                    if (t06Var2 == null) {
                        t06Var = bz5Var3.c;
                        if (t06Var == null) {
                            if (t06Var.a == 0.0f) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (!z2) {
                            }
                        }
                    } else {
                        if (!(!(t06Var2.a == 1.0f))) {
                            t06Var = bz5Var3.c;
                            if (t06Var == null) {
                                if (t06Var.a == 0.0f) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (!z2) {
                                }
                            }
                        }
                    }
                    z = true;
                } else {
                    z = false;
                }
            }
        }
        if (!arrayList.isEmpty()) {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                t06 t06Var3 = ((bz5) obj2).a;
                if (t06Var3 != null && t06Var3.a > 0.0f) {
                    z3 = true;
                    break;
                }
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            t06 t06Var4 = ((bz5) it.next()).b;
            float fMax = t06Var4 != null ? t06Var4.a : 1.0f;
            while (it.hasNext()) {
                t06 t06Var5 = ((bz5) it.next()).b;
                fMax = Math.max(fMax, t06Var5 != null ? t06Var5.a : 1.0f);
            }
            fValueOf = Float.valueOf(fMax);
        }
        return new iz5(Math.max(1.0f, fValueOf != null ? fValueOf.floatValue() : 1.0f), z, z3);
    }

    public static s47 W(u47 u47Var) {
        return new s47(u47Var.t, u47Var.q, -u47Var.u);
    }

    public static void X(Context context) {
        ncb ncbVar = (ncb) ((mcb) new mcb(CleanupWorker.class, 1L, TimeUnit.DAYS).g(1L, TimeUnit.HOURS)).b();
        gck gckVarE = gck.e(context);
        gckVarE.getClass();
        gckVarE.c("database_cleanup", x05.q, ncbVar);
        CleanupWorker.h.getClass();
    }

    public static s47 Y(u47 u47Var, int i2) {
        u47Var.getClass();
        boolean z = i2 > 0;
        Integer numValueOf = Integer.valueOf(i2);
        if (!z) {
            w46.t("Step must be positive, was: ", numValueOf);
            return null;
        }
        int i3 = u47Var.q;
        int i4 = u47Var.t;
        if (u47Var.u <= 0) {
            i2 = -i2;
        }
        return new s47(i3, i4, i2);
    }

    public static final d37 Z(u27 u27Var) {
        return new d37(u27Var.a, u27Var.b, u27Var.c, u27Var.d);
    }

    public static final void a(et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        uu5Var.k0(409923189);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | (uu5Var.i(et5Var2) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            xqe xqeVarJ = i53.J(6, 2, null, uu5Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            Object obj2 = (hc3) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) objT2;
            boolean zI = uu5Var.i(obj2) | uu5Var.g(xqeVarJ);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                objT3 = new f5(obj2, (Object) e4aVar, (Object) xqeVarJ, (byte) 10);
                uu5Var.t0(objT3);
            }
            gt5 gt5Var = (gt5) objT3;
            boolean z = (i3 & 112) == 32;
            Object objT4 = uu5Var.T();
            if (z || objT4 == obj) {
                objT4 = new pa0(et5Var2, e4aVar, b2);
                uu5Var.t0(objT4);
            }
            qf2.a((et5) objT4, null, xqeVarJ, 0L, null, null, null, ul8.N(1075470972, new qa0(gt5Var, et5Var, et5Var2, b2), uu5Var), uu5Var, 12582912, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ra0(b2, i2, et5Var, et5Var2);
        }
    }

    public static final jag a0(kag kagVar) {
        kagVar.getClass();
        switch (zag.a[kagVar.ordinal()]) {
            case 1:
                return jag.APP_STORE;
            case 2:
                return jag.MAC_APP_STORE;
            case 3:
                return jag.PLAY_STORE;
            case 4:
                return jag.STRIPE;
            case 5:
                return jag.PROMOTIONAL;
            case 6:
                return jag.UNKNOWN_STORE;
            case 7:
                return jag.AMAZON;
            case 8:
                return jag.RC_BILLING;
            case 9:
                return jag.EXTERNAL;
            case 10:
                return jag.PADDLE;
            case 11:
                return jag.TEST_STORE;
            case 12:
                return jag.GALAXY;
            default:
                qp3.c();
                return null;
        }
    }

    public static final void b(la0 la0Var, et5 et5Var, uu5 uu5Var, int i2) {
        et5Var.getClass();
        uu5Var.k0(917416342);
        int i3 = (uu5Var.i(la0Var) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16);
        byte b2 = 1;
        byte b3 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            e4a e4aVarB = B(la0Var.c, uu5Var);
            boolean zH = uu5Var.h(((Boolean) e4aVarB.getValue()).booleanValue());
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zH || objT == obj) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            if (!((Boolean) e4aVarB.getValue()).booleanValue() || ((Boolean) e4aVar.getValue()).booleanValue()) {
                uu5Var.i0(1874002732);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1873712510);
                int i4 = i3 & 14;
                boolean zG = uu5Var.g(e4aVar) | (i4 == 4 || uu5Var.i(la0Var)) | ((i3 & 112) == 32);
                Object objT2 = uu5Var.T();
                if (zG || objT2 == obj) {
                    objT2 = new ma0(la0Var, et5Var, e4aVar, b3);
                    uu5Var.t0(objT2);
                }
                et5 et5Var2 = (et5) objT2;
                boolean zG2 = uu5Var.g(e4aVar) | (i4 == 4 || uu5Var.i(la0Var));
                Object objT3 = uu5Var.T();
                if (zG2 || objT3 == obj) {
                    objT3 = new tt(la0Var, e4aVar, b2);
                    uu5Var.t0(objT3);
                }
                a(et5Var2, (et5) objT3, uu5Var, 0);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new oa0(b3, i2, et5Var, la0Var);
        }
    }

    public static u47 b0(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new u47(i2, i3 - 1, 1);
        }
        u47 u47Var = u47.v;
        return u47.v;
    }

    public static final db7 c(Number number, String str) {
        return new db7(O(number, str), null, 2);
    }

    public static final wa7 c0(ha7 ha7Var, Object obj, id7 id7Var) {
        ha7Var.getClass();
        id7Var.getClass();
        o1d o1dVar = new o1d();
        new kc7(ha7Var, new sz4(o1dVar, (byte) 3), (byte) 0).g(id7Var, obj);
        Object obj2 = o1dVar.q;
        if (obj2 != null) {
            return (wa7) obj2;
        }
        e77.X("result");
        throw null;
    }

    public static final db7 d(i9e i9eVar) {
        i9eVar.getClass();
        String str = "Value of type '" + i9eVar.a() + "' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '" + i9eVar.e() + '\'';
        i9eVar.a();
        return new db7(str, "Use 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
    }

    public static String d0(Context context, String str) {
        ual.p(context);
        Resources resources = context.getResources();
        if (TextUtils.isEmpty(str)) {
            str = ick.N0(context);
        }
        int identifier = resources.getIdentifier("google_app_id", "string", str);
        if (identifier == 0) {
            return null;
        }
        try {
            return resources.getString(identifier);
        } catch (Resources.NotFoundException unused) {
            return null;
        }
    }

    public static final crb e(String str, zqb zqbVar) {
        if (xcg.X0(str)) {
            ds.i("Blank serial names are prohibited");
            return null;
        }
        Object it = ((bj8) drb.a.values()).iterator();
        while (((yi8) it).hasNext()) {
            id7 id7Var = (id7) ((wi8) it).next();
            if (str.equals(id7Var.e().a())) {
                StringBuilder sbU = lra.u("\n                The name of serial descriptor should uniquely identify associated serializer.\n                For serial name ", str, " there already exists ");
                sbU.append(r1d.a(id7Var.getClass()).d());
                sbU.append(".\n                Please refer to SerialDescriptor documentation for additional information.\n            ");
                ds.i(ycg.m0(sbU.toString()));
                return null;
            }
        }
        return new crb(str, zqbVar);
    }

    public static String e0(String str, String[] strArr, String[] strArr2) {
        int iMin = Math.min(strArr.length, strArr2.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            String str2 = strArr[i2];
            if (str == null) {
                if (str2 == null) {
                    return strArr2[i2];
                }
            } else {
                if (str.equals(str2)) {
                    return strArr2[i2];
                }
            }
        }
        return null;
    }

    public static final boolean f(int i2, int i3) {
        return (i3 & i2) != 0;
    }

    public static final List g(hi2 hi2Var, int i2, int i3, ArrayList arrayList, z2a z2aVar, int i4, int i5, int i6, boolean z, gt5 gt5Var) {
        int i7;
        z2a z2aVar2;
        int i8;
        Object obj;
        int i9;
        if (hi2Var == null || arrayList.isEmpty() || (i7 = z2aVar.b) == 0) {
            return mp4.q;
        }
        int i10 = -1;
        int i11 = 0;
        if (i3 - i2 < 0 || i7 == 0) {
            z2aVar2 = m47.a;
        } else {
            u47 u47VarB0 = b0(0, i7);
            int i12 = u47VarB0.q;
            int i13 = u47VarB0.t;
            int iC = -1;
            if (i12 <= i13) {
                while (z2aVar.c(i12) <= i2) {
                    iC = z2aVar.c(i12);
                    if (i12 == i13) {
                        break;
                    }
                    i12++;
                }
            }
            if (iC == -1) {
                z2aVar2 = m47.a;
            } else {
                z2a z2aVar3 = m47.a;
                z2aVar2 = new z2a(1);
                z2aVar2.a(iC);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i14 = 0;
        while (i14 < size) {
            Object obj2 = arrayList.get(i14);
            int index = ((pm7) obj2).getIndex();
            int[] iArr = z2aVar.a;
            int i15 = z2aVar.b;
            for (int i16 = i11; i16 < i15; i16++) {
                if (iArr[i16] == index) {
                    arrayList3.add(obj2);
                    break;
                }
            }
            i14++;
            i11 = 0;
        }
        int[] iArr2 = z2aVar2.a;
        int i17 = z2aVar2.b;
        int i18 = 0;
        while (i18 < i17) {
            int i19 = iArr2[i18];
            int size2 = arrayList.size();
            int i20 = 0;
            int i21 = 0;
            while (true) {
                if (i21 >= size2) {
                    i20 = i10;
                    break;
                }
                Object obj3 = arrayList.get(i21);
                i21++;
                if (((pm7) obj3).getIndex() == i19) {
                    break;
                }
                i20++;
            }
            pm7 pm7Var = i20 == i10 ? (pm7) gt5Var.j(Integer.valueOf(i19)) : (pm7) arrayList.remove(i20);
            int iQ = bf3.Q(pm7Var, z);
            if (i20 == i10) {
                i8 = Integer.MIN_VALUE;
            } else {
                long jG = pm7Var.g(0);
                i8 = (int) (z ? jG & 4294967295L : jG >> 32);
            }
            int size3 = arrayList3.size();
            int i22 = 0;
            while (true) {
                if (i22 >= size3) {
                    obj = null;
                    break;
                }
                obj = arrayList3.get(i22);
                if (((pm7) obj).getIndex() != i19) {
                    break;
                }
                i22++;
            }
            pm7 pm7Var2 = (pm7) obj;
            if (pm7Var2 != null) {
                long jG2 = pm7Var2.g(0);
                i9 = (int) (z ? jG2 & 4294967295L : jG2 >> 32);
            } else {
                i9 = Integer.MIN_VALUE;
            }
            int iMax = i8 == Integer.MIN_VALUE ? -i4 : Math.max(-i4, i8);
            if (i9 != Integer.MIN_VALUE) {
                iMax = Math.min(iMax, i9 - iQ);
            }
            pm7Var.j();
            pm7Var.k(iMax, 0, i5, i6);
            arrayList2.add(pm7Var);
            i18++;
            i10 = -1;
        }
        return arrayList2;
    }

    public static final k9e h(String str, i9e[] i9eVarArr, gt5 gt5Var) {
        if (xcg.X0(str)) {
            ds.i("Blank serial names are prohibited");
            return null;
        }
        lg2 lg2Var = new lg2(str);
        gt5Var.j(lg2Var);
        return new k9e(str, idg.E, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    public static final k9e i(String str, dtk dtkVar, i9e[] i9eVarArr, gt5 gt5Var) {
        if (xcg.X0(str)) {
            ds.i("Blank serial names are prohibited");
            return null;
        }
        if (dtkVar.equals(idg.E)) {
            ds.i("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        lg2 lg2Var = new lg2(str);
        gt5Var.j(lg2Var);
        return new k9e(str, dtkVar, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    public static k9e j(String str, dtk dtkVar, i9e[] i9eVarArr) {
        if (xcg.X0(str)) {
            ds.i("Blank serial names are prohibited");
            return null;
        }
        if (dtkVar.equals(idg.E)) {
            ds.i("For StructureKind.CLASS please use 'buildClassSerialDescriptor' instead");
            return null;
        }
        lg2 lg2Var = new lg2(str);
        return new k9e(str, dtkVar, lg2Var.c.size(), ze0.e1(i9eVarArr), lg2Var);
    }

    public static final Set k(i9e i9eVar) {
        i9eVar.getClass();
        if (i9eVar instanceof bv1) {
            return ((bv1) i9eVar).b();
        }
        HashSet hashSet = new HashSet(i9eVar.f());
        int iF = i9eVar.f();
        for (int i2 = 0; i2 < iF; i2++) {
            hashSet.add(i9eVar.g(i2));
        }
        return hashSet;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    public static final long l(p06 p06Var, float f2, iz5 iz5Var) {
        float fFloatValue;
        jy5 jy5Var = p06Var.a;
        iz5Var.getClass();
        boolean z = iz5Var.a;
        if (!z && !iz5Var.b) {
            return 0L;
        }
        float f3 = 0.0f;
        if (f2 <= 0.0f || Math.abs(f2) > Float.MAX_VALUE) {
            return 0L;
        }
        float fB = ysf.b(jy5Var.c) * f2;
        Float fValueOf = Float.valueOf(fB);
        if (Math.abs(fB) > Float.MAX_VALUE) {
            fValueOf = null;
        }
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
            if (fFloatValue < 0.0f) {
                fFloatValue = 0.0f;
            }
        } else {
            fFloatValue = 0.0f;
        }
        if (z) {
            float fMax = Math.max(p06Var.j, p06Var.z) + lra.D(p06Var.n, 0.5f, 1.0f, p06Var.t * p06Var.b * iz5Var.c);
            Float fValueOf2 = Math.abs(fMax) <= Float.MAX_VALUE ? Float.valueOf(fMax) : null;
            if (fValueOf2 != null) {
                float fFloatValue2 = fValueOf2.floatValue();
                if (fFloatValue2 >= 0.0f) {
                    f3 = fFloatValue2;
                }
            }
        }
        int iCeil = ((int) Math.ceil((fFloatValue + f3) * 2.0f)) + 1;
        if (iCeil < 0) {
            iCeil = 0;
        }
        long j = jy5Var.a;
        int iIntBitsToFloat = (int) Float.intBitsToFloat((int) (j >> 32));
        if (iIntBitsToFloat < 0) {
            iIntBitsToFloat = 0;
        }
        int iMin = Math.min(iCeil, iIntBitsToFloat);
        int iIntBitsToFloat2 = (int) Float.intBitsToFloat((int) (j & 4294967295L));
        return (((long) iMin) << 32) | (((long) Math.min(iCeil, iIntBitsToFloat2 >= 0 ? iIntBitsToFloat2 : 0)) & 4294967295L);
    }

    public static void p(int i2, Object[] objArr) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                vbd.s(bjb.C(i3, "at index "));
                return;
            }
        }
    }

    public static int q(int i2, int i3) {
        return i2 < i3 ? i3 : i2;
    }

    public static Comparable r(cf4 cf4Var, cf4 cf4Var2) {
        return cf4Var.compareTo(cf4Var2) < 0 ? cf4Var2 : cf4Var;
    }

    public static double s(double d2, double d3, double d4) {
        if (d3 <= d4) {
            if (d2 < d3) {
                return d3;
            }
            return d2 > d4 ? d4 : d2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d4 + " is less than minimum " + d3 + '.');
    }

    public static float t(float f2, float f3, float f4) {
        if (f3 <= f4) {
            if (f2 < f3) {
                return f3;
            }
            return f2 > f4 ? f4 : f2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f4 + " is less than minimum " + f3 + '.');
    }

    public static int u(int i2, int i3, int i4) {
        if (i3 <= i4) {
            if (i2 < i3) {
                return i3;
            }
            return i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    public static long v(long j, long j2, long j3) {
        if (j2 <= j3) {
            if (j < j2) {
                return j2;
            }
            return j > j3 ? j3 : j;
        }
        StringBuilder sbU = bjb.u(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum ");
        sbU.append(j2);
        sbU.append('.');
        throw new IllegalArgumentException(sbU.toString());
    }

    public static long w(long j, gg8 gg8Var) {
        if (gg8Var.isEmpty()) {
            w46.t("Cannot coerce value to an empty range: ", gg8Var);
            return 0L;
        }
        if (j < ((Number) gg8Var.d()).longValue()) {
            return ((Number) gg8Var.d()).longValue();
        }
        return j > ((Number) gg8Var.b()).longValue() ? ((Number) gg8Var.b()).longValue() : j;
    }

    public static Comparable x(cf4 cf4Var, cf4 cf4Var2, cf4 cf4Var3) {
        if (cf4Var2.compareTo(cf4Var3) <= 0) {
            if (cf4Var.compareTo(cf4Var2) < 0) {
                return cf4Var2;
            }
            return cf4Var.compareTo(cf4Var3) > 0 ? cf4Var3 : cf4Var;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + cf4Var3 + " is less than minimum " + cf4Var2 + '.');
    }

    public static Comparable y(Comparable comparable, ti2 ti2Var) {
        float f2 = ti2Var.b;
        float f3 = ti2Var.a;
        if (f3 > f2) {
            w46.t("Cannot coerce value to an empty range: ", ti2Var);
            return null;
        }
        if (!ti2.a(comparable, Float.valueOf(f3)) || ti2.a(Float.valueOf(f3), comparable)) {
            return (!ti2.a(Float.valueOf(f2), comparable) || ti2.a(comparable, Float.valueOf(f2))) ? comparable : Float.valueOf(f2);
        }
        return Float.valueOf(f3);
    }

    public static final e4a z(rg5 rg5Var, Object obj, uu5 uu5Var, int i2) {
        return A(rg5Var, obj, ((ns7) uu5Var.k(ua8.a)).h(), uu5Var, (i2 & 14) | (((i2 >> 3) & 8) << 3) | (i2 & 112) | (i2 & 7168) | (i2 & 57344));
    }

    public void P(i3 i3Var, i3 i3Var2) {
        i3Var.b = i3Var2;
    }

    public void Q(i3 i3Var, Thread thread) {
        i3Var.a = thread;
    }

    public boolean m(j3 j3Var, f3 f3Var, f3 f3Var2) {
        synchronized (j3Var) {
            if (j3Var.t != f3Var) {
                return false;
            }
            j3Var.t = f3Var2;
            return true;
        }
    }

    public boolean n(j3 j3Var, Object obj, Object obj2) {
        synchronized (j3Var) {
            if (j3Var.q != obj) {
                return false;
            }
            j3Var.q = obj2;
            return true;
        }
    }

    public boolean o(j3 j3Var, i3 i3Var, i3 i3Var2) {
        synchronized (j3Var) {
            if (j3Var.u != i3Var) {
                return false;
            }
            j3Var.u = i3Var2;
            return true;
        }
    }
}
