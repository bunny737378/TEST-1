package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Paint;
import android.os.Build;
import android.os.Trace;
import android.util.Log;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public abstract class d26 {
    public static final hi2 a = new hi2((byte) 9);
    public static final xw2 b = new xw2((byte) 16);
    public static final k8e c = new k8e("TestTagsAsResourceId", false, new g8e(3));
    public static final k8e d = new k8e("AccessibilityClassName", true, new gnd(25));
    public static final k8e e = new k8e("CredentialRequest", false, new g8e(4));
    public static final String[] f = {"firebase_last_notification", "first_open_time", "first_visit_time", "last_deep_link_referrer", "user_id", "last_advertising_id_reset", "first_open_after_install", "lifetime_user_engagement", "session_user_engagement", "non_personalized_ads", "ga_session_number", "ga_session_id", "last_gclid", "session_number", "session_id"};
    public static final String[] g = {"_ln", "_fot", "_fvt", "_ldl", "_id", "_lair", "_fi", "_lte", "_se", "_npa", "_sno", "_sid", "_lgclid", "_sno", "_sid"};
    public static Boolean h;
    public static Boolean i;
    public static Boolean j;
    public static Boolean k;
    public static long l;
    public static Method m;
    public static Method n;
    public static Method o;

    public static void A(Exception exc, String str) throws Throwable {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = ((InvocationTargetException) exc).getCause();
            if (cause instanceof RuntimeException) {
                throw cause;
            }
            w46.n(cause);
            return;
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static sr9 B(sr9 sr9Var, ea6 ea6Var, float f2, int i2) {
        if ((i2 & 2) != 0) {
            f2 = 0.0f;
        }
        sr9Var.getClass();
        ea6Var.getClass();
        return sr9Var.K(new v96(ea6Var, f2));
    }

    public static final boolean C() throws Throwable {
        if (Build.VERSION.SDK_INT >= 29) {
            return es.f();
        }
        try {
            Method method = m;
            if (method == null) {
                l = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                method = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                m = method;
            }
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Object objInvoke = method.invoke(null, Long.valueOf(l));
            objInvoke.getClass();
            return ((Boolean) objInvoke).booleanValue();
        } catch (Exception e2) {
            A(e2, "isTagEnabled");
            return false;
        }
    }

    public static final boolean D(int i2, int i3, long j2) {
        int iJ = g63.j(j2);
        if (i2 > g63.h(j2) || iJ > i2) {
            return false;
        }
        return i3 <= g63.g(j2) && g63.i(j2) <= i3;
    }

    public static boolean E(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (h == null) {
            h = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        Boolean boolValueOf = i;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
            i = boolValueOf;
        }
        if (boolValueOf.booleanValue()) {
            return !e9e.t() || Build.VERSION.SDK_INT >= 30;
        }
        return false;
    }

    public static vfg F(vfg vfgVar) {
        if ((vfgVar instanceof xfg) || (vfgVar instanceof wfg)) {
            return vfgVar;
        }
        return vfgVar instanceof Serializable ? new wfg(vfgVar) : new xfg(vfgVar);
    }

    public static gy0 G(lo4 lo4Var) {
        return new gy0(lo4Var, "RevenueCat/paywall_event_store/paywall_event_store.jsonl", uz4.z, new b0(1, jab.Companion, iab.class, "fromString", "fromString(Ljava/lang/String;)Lcom/revenuecat/purchases/paywalls/events/PaywallStoredEvent;", 0, (byte) 3), (byte) 6);
    }

    public static final boolean H(y3a y3aVar, Object obj, Object obj2) {
        Object objG = y3aVar.g(obj);
        if (objG == null) {
            return false;
        }
        if (!(objG instanceof z3a)) {
            if (!objG.equals(obj2)) {
                return false;
            }
            y3aVar.k(obj);
            return true;
        }
        z3a z3aVar = (z3a) objG;
        boolean zL = z3aVar.l(obj2);
        if (zL && z3aVar.g()) {
            y3aVar.k(obj);
        }
        return zL;
    }

    public static final void I(y3a y3aVar, Object obj) {
        boolean zG;
        long[] jArr = y3aVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j2 = jArr[i2];
            if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = 8 - ((~(i2 - length)) >>> 31);
                for (int i4 = 0; i4 < i3; i4++) {
                    if ((255 & j2) < 128) {
                        int i5 = (i2 << 3) + i4;
                        Object obj2 = y3aVar.b[i5];
                        Object obj3 = y3aVar.c[i5];
                        if (obj3 instanceof z3a) {
                            z3a z3aVar = (z3a) obj3;
                            z3aVar.l(obj);
                            zG = z3aVar.g();
                        } else {
                            zG = obj3 == obj;
                        }
                        if (zG) {
                            y3aVar.l(i5);
                        }
                    }
                    j2 >>= 8;
                }
                if (i3 != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public static final void J(s76 s76Var) {
        s76Var.getClass();
        s76Var.b = null;
        s76Var.c = null;
        s76Var.d = null;
        pe8 pe8Var = s76Var.a;
        bjb.w(9205357640488583168L, (f4b) pe8Var.q);
        bjb.w(9205357640488583168L, (f4b) pe8Var.t);
        s76Var.g.setValue(new ysf(9205357640488583168L));
        s76Var.o.setValue(null);
        s76Var.k = null;
        s76Var.p = false;
    }

    public static List K(List list) {
        if (list instanceof nx6) {
            return ((nx6) list).q();
        }
        if (list instanceof x78) {
            return ((x78) list).b();
        }
        return list instanceof RandomAccess ? new v78(list) : new x78(list);
    }

    public static final long L(long j2) {
        return (((long) Math.round(Float.intBitsToFloat((int) (j2 >> 32)))) << 32) | (((long) Math.round(Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    public static final obd M(obd obdVar) {
        obdVar.getClass();
        nbd nbdVarG = obdVar.g();
        sbd sbdVar = obdVar.y;
        nbdVarG.g = new spi(sbdVar.g(), sbdVar.c());
        return nbdVarG.a();
    }

    public static final void N(Object obj) {
        if (obj instanceof acd) {
            throw ((acd) obj).q;
        }
    }

    public static final long O(long j2) {
        return (((long) ((int) Float.intBitsToFloat((int) (j2 >> 32)))) << 32) | (((long) ((int) Float.intBitsToFloat((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    public static final long P(long j2) {
        return (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L);
    }

    public static String Q(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }

    public static final pzi R(kg2 kg2Var, wzi wziVar, String str, szi sziVar, vg3 vg3Var, uu5 uu5Var) {
        if (sziVar == null) {
            sziVar = wziVar instanceof q76 ? ((q76) wziVar).a() : wy3.b;
        }
        wziVar.getClass();
        sziVar.getClass();
        vg3Var.getClass();
        uzi uziVarE = wziVar.e();
        uziVarE.getClass();
        gy0 gy0Var = new gy0(uziVarE, sziVar, vg3Var);
        if (str != null) {
            return gy0Var.x(kg2Var, str);
        }
        String strC = kg2Var.c();
        if (strC != null) {
            return gy0Var.x(kg2Var, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
        }
        ds.i("Local and anonymous classes can not be ViewModels");
        return null;
    }

    public static final sok S(long j2, Object obj) {
        sok sokVar = (sok) vpk.e(j2, obj);
        if (((jnk) sokVar).q) {
            return sokVar;
        }
        int size = sokVar.size();
        sok sokVarN = sokVar.n(size == 0 ? 10 : size << 1);
        vpk.f(obj, j2, sokVarN);
        return sokVarN;
    }

    public static final void a(final int i2, final int i3, final et5 et5Var, uu5 uu5Var, boolean z) {
        int i4;
        final boolean z2;
        uu5Var.k0(-361453782);
        int i5 = i3 & 1;
        byte b2 = 2;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else {
            i4 = (uu5Var.h(z) ? 4 : 2) | i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        byte b3 = 1;
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            z2 = i5 != 0 ? true : z;
            Object objA = sb8.a(uu5Var);
            if (objA == null) {
                uu5Var.i0(535274673);
                objA = tb8.a(uu5Var);
            } else {
                uu5Var.i0(535271790);
            }
            uu5Var.r(false);
            if (objA == null) {
                ds.r("No NavigationEventDispatcherOwner was provided via LocalNavigationEventDispatcherOwner and no OnBackPressedDispatcherOwner was provided via LocalOnBackPressedDispatcherOwner. Please provide one of the two.");
                return;
            }
            boolean zG = uu5Var.g(objA);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                d6a d6aVar = objA instanceof d6a ? (d6a) objA : null;
                c6a navigationEventDispatcher = d6aVar != null ? d6aVar.getNavigationEventDispatcher() : null;
                ioa ioaVar = objA instanceof ioa ? (ioa) objA : null;
                objT = new xu0(navigationEventDispatcher, ioaVar != null ? ioaVar.b() : null);
                uu5Var.t0(objT);
            }
            Object obj2 = (xu0) objT;
            int i6 = i4;
            long j2 = uu5Var.U;
            boolean zG2 = uu5Var.g(obj2) | uu5Var.f(j2);
            Object objT2 = uu5Var.T();
            Object obj3 = objT2;
            if (zG2 || objT2 == obj) {
                a03 a03Var = new a03(new yu0(j2, objA));
                a03Var.c = new np2(b3);
                uu5Var.t0(a03Var);
                obj3 = a03Var;
            }
            a03 a03Var2 = (a03) obj3;
            uu5Var.i0(-585307852);
            boolean zI = uu5Var.i(a03Var2) | ((i6 & 112) == 32);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                objT3 = new tt(a03Var2, et5Var, b2);
                uu5Var.t0(objT3);
            }
            jn4.p((et5) objT3, uu5Var);
            Boolean boolValueOf = Boolean.valueOf(z2);
            int i7 = i6 & 14;
            boolean zI2 = uu5Var.i(a03Var2) | (i7 == 4);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == obj) {
                objT4 = new zu0(a03Var2, z2, (byte) 0);
                uu5Var.t0(objT4);
            }
            qgl.c(boolValueOf, a03Var2, null, (gt5) objT4, uu5Var, i7);
            boolean zI3 = uu5Var.i(obj2) | uu5Var.i(a03Var2);
            Object objT5 = uu5Var.T();
            if (zI3 || objT5 == obj) {
                objT5 = new ju0(obj2, a03Var2, b3);
                uu5Var.t0(objT5);
            }
            jn4.d(obj2, a03Var2, (gt5) objT5, uu5Var);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
            z2 = z;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: av0
                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iK = nal.K(i2 | 1);
                    boolean z3 = i3;
                    et5 et5Var2 = et5Var;
                    boolean z4 = z2;
                    d26.a(iK, z3 ? 1 : 0, et5Var2, (uu5) obj4, z4);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(sr9 sr9Var, ml7 ml7Var, final y56 y56Var, final s1b s1bVar, final vw3 vw3Var, final boolean z, final vu vuVar, final ge0 ge0Var, final de0 de0Var, final ix3 ix3Var, final gt5 gt5Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        int i5;
        sr9 sr9Var2;
        ml7 ml7Var2;
        Object vk7Var;
        ml7 ml7Var3;
        ym7 ym7Var;
        int i6;
        fd7 fd7Var;
        sr9 sr9VarC0;
        uu5Var.k0(-225647110);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(sr9Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(ml7Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= (i2 & 512) == 0 ? uu5Var.g(y56Var) : uu5Var.i(y56Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.g(s1bVar) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.h(false) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= uu5Var.h(true) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= uu5Var.g(vw3Var) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= uu5Var.h(z) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= uu5Var.g(vuVar) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= uu5Var.g(ge0Var) ? 536870912 : 268435456;
        }
        int i7 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (uu5Var.g(de0Var) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= uu5Var.g(ix3Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if (uu5Var.Y(i7 & 1, ((i7 & 306783379) == 306783378 && (i5 & 147) == 146) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            int i8 = i7 >> 3;
            int i9 = i8 & 14;
            int i10 = i9 | ((i5 >> 3) & 112);
            e4a e4aVarN = tl8.N(gt5Var, uu5Var);
            boolean z2 = (((i10 & 14) ^ 6) > 4 && uu5Var.g(ml7Var)) || (i10 & 6) == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z2 || objT == obj) {
                xe8 xe8Var = xe8.W;
                sl1 sl1Var = new sl1(e4aVarN, (byte) 27);
                fsc fscVar = gzf.a;
                objT = new pk7(new m14(new tt(new m14(sl1Var, xe8Var), ml7Var, (byte) 26), xe8Var), d5g.class, "value", "getValue()Ljava/lang/Object;", 0, (byte) 0);
                uu5Var.t0(objT);
            }
            fd7 fd7Var2 = (fd7) objT;
            int i11 = i9 | ((i7 >> 9) & 112);
            boolean z3 = ((((i11 & 14) ^ 6) > 4 && uu5Var.g(ml7Var)) || (i11 & 6) == 4) | ((((i11 & 112) ^ 48) > 32 && uu5Var.h(false)) || (i11 & 48) == 32);
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == obj) {
                objT2 = new io7(ml7Var);
                uu5Var.t0(objT2);
            }
            io7 io7Var = (io7) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = jn4.B(uu5Var);
                uu5Var.t0(objT3);
            }
            hc3 hc3Var = (hc3) objT3;
            f56 f56Var = (f56) uu5Var.k(x13.d);
            boolean zBooleanValue = ((Boolean) uu5Var.k(x13.t)).booleanValue();
            int i12 = i7 & 112;
            boolean z4 = (i12 == 32) | ((i5 & 112) == 32);
            Object objT4 = uu5Var.T();
            if (z4 || objT4 == obj) {
                ml7Var.getClass();
                if (ix3Var == null && ix3Var == null) {
                    qp3.c();
                    return;
                } else {
                    objT4 = new ik7(ix3Var);
                    uu5Var.t0(objT4);
                }
            }
            cl7 cl7Var = (cl7) objT4;
            boolean zG = (i12 == 32) | uu5Var.g(cl7Var);
            Object objT5 = uu5Var.T();
            if (zG || objT5 == obj) {
                ml7Var.getClass();
                cl7Var.getClass();
                objT5 = new ym7(new fu6((Object) cl7Var, (Object) ml7Var, (byte) 5));
                uu5Var.t0(objT5);
            }
            ym7 ym7Var2 = (ym7) objT5;
            hi2 hi2Var = !zBooleanValue ? bag.a : null;
            int i13 = (i7 & 524272) | ((i5 << 18) & 3670016) | ((i7 >> 6) & 29360128);
            boolean zG2 = ((((i13 & 112) ^ 48) > 32 && uu5Var.g(ml7Var)) || (i13 & 48) == 32) | ((((i13 & 896) ^ 384) > 256 && uu5Var.g(y56Var)) || (i13 & 384) == 256) | ((((i13 & 7168) ^ 3072) > 2048 && uu5Var.g(s1bVar)) || (i13 & 3072) == 2048) | ((((57344 & i13) ^ 24576) > 16384 && uu5Var.h(false)) || (i13 & 24576) == 16384) | ((((458752 & i13) ^ 196608) > 131072 && uu5Var.h(true)) || (i13 & 196608) == 131072) | ((((i13 & 3670016) ^ 1572864) > 1048576 && uu5Var.g(de0Var)) || (i13 & 1572864) == 1048576) | ((((i13 & 29360128) ^ 12582912) > 8388608 && uu5Var.g(ge0Var)) || (i13 & 12582912) == 8388608) | uu5Var.g(f56Var) | uu5Var.g(ym7Var2) | uu5Var.g(cl7Var);
            Object objT6 = uu5Var.T();
            if (zG2 || objT6 == obj) {
                ml7Var3 = ml7Var;
                ym7Var = ym7Var2;
                i6 = 32;
                vk7Var = new vk7(ml7Var3, s1bVar, fd7Var2, y56Var, ge0Var, de0Var, hc3Var, f56Var, hi2Var, ym7Var, cl7Var);
                fd7Var = fd7Var2;
                uu5Var.t0(vk7Var);
            } else {
                vk7Var = objT6;
                ym7Var = ym7Var2;
                fd7Var = fd7Var2;
                i6 = 32;
                ml7Var3 = ml7Var;
            }
            nm7 nm7Var = (nm7) vk7Var;
            boolean z5 = i12 == i6;
            Object objT7 = uu5Var.T();
            if (z5 || objT7 == obj) {
                objT7 = new rk7(ml7Var3, (byte) 0);
                uu5Var.t0(objT7);
            }
            aag aagVarO = ul8.O((i7 >> 12) & 126, (et5) objT7, uu5Var, true);
            dsa dsaVar = dsa.q;
            if (z) {
                uu5Var.i0(-624784261);
                boolean z6 = ((i9 ^ 6) > 4 && uu5Var.g(ml7Var3)) || (i8 & 6) == 4;
                Object objT8 = uu5Var.T();
                if (z6 || objT8 == obj) {
                    objT8 = new hk7(ml7Var3);
                    uu5Var.t0(objT8);
                }
                sr9VarC0 = s06.c0((hk7) objT8, ml7Var3.m, dsaVar);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-624488056);
                uu5Var.r(false);
                sr9VarC0 = pr9.q;
            }
            sr9Var2 = sr9Var;
            ml7Var2 = ml7Var3;
            bki.b(fd7Var, i53.B(rn3.V(rn3.F(sr9Var2.K(ml7Var3.j).K(ml7Var3.k), fd7Var, io7Var, dsaVar, z).K(sr9VarC0), ml7Var3, dsaVar, vuVar, z, vw3Var, ml7Var3.e, aagVarO), ml7Var2.l), ym7Var, nm7Var, uu5Var, 0);
        } else {
            sr9Var2 = sr9Var;
            ml7Var2 = ml7Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final ml7 ml7Var4 = ml7Var2;
            final sr9 sr9Var3 = sr9Var2;
            f0dVarW.d = new ut5() { // from class: sk7
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(i2 | 1);
                    int iK2 = nal.K(i3);
                    d26.b(sr9Var3, ml7Var4, y56Var, s1bVar, vw3Var, z, vuVar, ge0Var, de0Var, ix3Var, gt5Var, (uu5) obj2, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final xv c() {
        return new xv(new Paint(7));
    }

    public static gy0 d(lo4 lo4Var) {
        return new gy0(lo4Var, "RevenueCat/event_store/ad_event_store.jsonl", new qz4((byte) 1), new qz4((byte) 2), (byte) 6);
    }

    public static final void e(y3a y3aVar, Object obj, Object obj2) {
        int iF = y3aVar.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : y3aVar.c[iF];
        if (obj3 != null) {
            if (obj3 instanceof z3a) {
                ((z3a) obj3).a(obj2);
            } else if (obj3 != obj2) {
                z3a z3aVar = new z3a();
                z3aVar.a(obj3);
                z3aVar.a(obj2);
                obj2 = z3aVar;
            }
            obj2 = obj3;
        }
        if (!z) {
            y3aVar.c[iF] = obj2;
            return;
        }
        int i2 = ~iF;
        y3aVar.b[i2] = obj;
        y3aVar.c[i2] = obj2;
    }

    public static final sr9 f(float f2, sr9 sr9Var, boolean z) {
        return sr9Var.K(new fh0(f2, z));
    }

    public static gy0 g(lo4 lo4Var) {
        return new gy0(lo4Var, "RevenueCat/event_store/event_store.jsonl", new qz4((byte) 3), new qz4((byte) 4), (byte) 6);
    }

    public static final void h(int i2, String str) throws Throwable {
        if (Build.VERSION.SDK_INT >= 29) {
            es.a(i2, Q(str));
            return;
        }
        String strQ = Q(str);
        try {
            Method method = n;
            if (method == null) {
                method = Trace.class.getMethod("asyncTraceBegin", Long.TYPE, String.class, Integer.TYPE);
                n = method;
            }
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            method.invoke(null, Long.valueOf(l), strQ, Integer.valueOf(i2));
        } catch (Exception e2) {
            A(e2, "asyncTraceBegin");
        }
    }

    public static final int i(long[] jArr, long j2) {
        int length = jArr.length - 1;
        int i2 = 0;
        while (i2 <= length) {
            int i3 = (i2 + length) >>> 1;
            long j3 = jArr[i3];
            if (j2 > j3) {
                i2 = i3 + 1;
            } else {
                if (j2 >= j3) {
                    return i3;
                }
                length = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static void j(long j2, dp1 dp1Var, int i2, ArrayList arrayList, int i3, int i4, ArrayList arrayList2) {
        int i5;
        int i6;
        ArrayList arrayList3;
        long j3;
        int i7;
        int i8 = i2;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i3 >= i4) {
            ds.i("Failed requirement.");
            return;
        }
        for (int i9 = i3; i9 < i4; i9++) {
            if (((xt1) arrayList4.get(i9)).d() < i8) {
                ds.i("Failed requirement.");
                return;
            }
        }
        xt1 xt1Var = (xt1) arrayList.get(i3);
        xt1 xt1Var2 = (xt1) arrayList4.get(i4 - 1);
        if (i8 == xt1Var.d()) {
            int iIntValue = ((Number) arrayList5.get(i3)).intValue();
            int i10 = i3 + 1;
            xt1 xt1Var3 = (xt1) arrayList4.get(i10);
            i5 = i10;
            i6 = iIntValue;
            xt1Var = xt1Var3;
        } else {
            i5 = i3;
            i6 = -1;
        }
        if (xt1Var.i(i8) == xt1Var2.i(i8)) {
            int iMin = Math.min(xt1Var.d(), xt1Var2.d());
            int i11 = 0;
            for (int i12 = i8; i12 < iMin && xt1Var.i(i12) == xt1Var2.i(i12); i12++) {
                i11++;
            }
            long j4 = (dp1Var.t / 4) + j2 + 2 + ((long) i11) + 1;
            dp1Var.m0(-i11);
            dp1Var.m0(i6);
            int i13 = i8 + i11;
            while (i8 < i13) {
                dp1Var.m0(xt1Var.i(i8) & 255);
                i8++;
            }
            if (i5 + 1 == i4) {
                if (i13 == ((xt1) arrayList4.get(i5)).d()) {
                    dp1Var.m0(((Number) arrayList5.get(i5)).intValue());
                    return;
                } else {
                    ds.r("Check failed.");
                    return;
                }
            }
            dp1 dp1Var2 = new dp1();
            dp1Var.m0(((int) ((dp1Var2.t / 4) + j4)) * (-1));
            j(j4, dp1Var2, i13, arrayList4, i5, i4, arrayList5);
            dp1Var.i0(dp1Var2);
            return;
        }
        int i14 = 1;
        for (int i15 = i5 + 1; i15 < i4; i15++) {
            if (((xt1) arrayList4.get(i15 - 1)).i(i8) != ((xt1) arrayList4.get(i15)).i(i8)) {
                i14++;
            }
        }
        long j5 = (dp1Var.t / 4) + j2 + 2 + ((long) (i14 << 1));
        dp1Var.m0(i14);
        dp1Var.m0(i6);
        for (int i16 = i5; i16 < i4; i16++) {
            int i17 = ((xt1) arrayList4.get(i16)).i(i8);
            if (i16 == i5 || i17 != ((xt1) arrayList4.get(i16 - 1)).i(i8)) {
                dp1Var.m0(i17 & 255);
            }
        }
        dp1 dp1Var3 = new dp1();
        int i18 = i5;
        while (i18 < i4) {
            byte bI = ((xt1) arrayList4.get(i18)).i(i8);
            int i19 = i18 + 1;
            int i20 = i19;
            while (true) {
                if (i20 >= i4) {
                    i20 = i4;
                    break;
                } else if (bI != ((xt1) arrayList4.get(i20)).i(i8)) {
                    break;
                } else {
                    i20++;
                }
            }
            if (i19 == i20 && i8 + 1 == ((xt1) arrayList4.get(i18)).d()) {
                dp1Var.m0(((Number) arrayList5.get(i18)).intValue());
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i20;
            } else {
                dp1Var.m0(((int) ((dp1Var3.t / 4) + j5)) * (-1));
                arrayList3 = arrayList5;
                j3 = j5;
                i7 = i20;
                j(j3, dp1Var3, i8 + 1, arrayList, i18, i7, arrayList3);
                arrayList4 = arrayList;
            }
            j5 = j3;
            i18 = i7;
            arrayList5 = arrayList3;
        }
        dp1Var.i0(dp1Var3);
    }

    public static final void k(zs1 zs1Var) {
        zs1Var.getClass();
        zs1Var.a(new IOException("Channel was cancelled"));
    }

    public static final e4a l(c3a c3aVar, uu5 uu5Var, int i2) {
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(Boolean.FALSE);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        boolean z = (((i2 & 14) ^ 6) > 4 && uu5Var.g(c3aVar)) || (i2 & 6) == 4;
        Object objT2 = uu5Var.T();
        if (z || objT2 == jy1Var) {
            objT2 = new vt((byte) 17, (ja3) null, (Object) c3aVar, (Object) e4aVar);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, c3aVar);
        return e4aVar;
    }

    public static final Object m(ja3 ja3Var, sg5 sg5Var, et5 et5Var, vt5 vt5Var, rg5[] rg5VarArr) {
        io2 io2Var = new io2(null, sg5Var, et5Var, vt5Var, rg5VarArr);
        ug5 ug5Var = new ug5(ja3Var, ja3Var.s());
        Object objF0 = jn4.f0(ug5Var, true, ug5Var, io2Var);
        return objF0 == jc3.q ? objF0 : woi.a;
    }

    public static y3a n() {
        long[] jArr = cod.a;
        return new y3a();
    }

    public static final ai2 o(et5 et5Var, gt5 gt5Var, String str) {
        et5Var.getClass();
        return new ai2(et5Var, gt5Var, str);
    }

    public static final ai2 p(String str, gt5 gt5Var) {
        return new ai2(new np2((byte) 10), gt5Var, str);
    }

    public static final acd q(Throwable th) {
        th.getClass();
        return new acd(th);
    }

    public static final aj5 r(ugd ugdVar, boolean z, String[] strArr, gt5 gt5Var) {
        y87 y87VarF = ugdVar.f();
        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
        eji ejiVar = y87VarF.b;
        ejiVar.getClass();
        ybe ybeVar = new ybe();
        for (String str : strArr2) {
            LinkedHashMap linkedHashMap = (LinkedHashMap) ejiVar.d;
            String lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Set set = (Set) linkedHashMap.get(lowerCase);
            if (set != null) {
                ybeVar.addAll(set);
            } else {
                ybeVar.add(str);
            }
        }
        String[] strArr3 = (String[]) ual.f(ybeVar).toArray(new String[0]);
        int length = strArr3.length;
        int[] iArr = new int[length];
        for (int i2 = 0; i2 < length; i2++) {
            String str2 = strArr3[i2];
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) ejiVar.e;
            String lowerCase2 = str2.toLowerCase(Locale.ROOT);
            lowerCase2.getClass();
            Integer num = (Integer) linkedHashMap2.get(lowerCase2);
            if (num == null) {
                ds.i("There is no table with name ".concat(str2));
                return null;
            }
            iArr[i2] = num.intValue();
        }
        return new aj5(qgl.l(new ba0(new ji5((Object) ejiVar, (Object) iArr, (Object) strArr3, (ja3) null, (byte) 6), (byte) 11), -1), ugdVar, z, gt5Var);
    }

    public static final byte[] s(CharsetEncoder charsetEncoder, CharSequence charSequence, int i2, int i3) throws CharacterCodingException {
        charsetEncoder.getClass();
        if (charSequence instanceof String) {
            if (i2 == 0) {
                String str = (String) charSequence;
                if (i3 == str.length()) {
                    byte[] bytes = str.getBytes(charsetEncoder.charset());
                    bytes.getClass();
                    return bytes;
                }
            }
            byte[] bytes2 = ((String) charSequence).substring(i2, i3).getBytes(charsetEncoder.charset());
            bytes2.getClass();
            return bytes2;
        }
        ByteBuffer byteBufferEncode = charsetEncoder.encode(CharBuffer.wrap(charSequence, i2, i3));
        byte[] bArr = null;
        if (byteBufferEncode.hasArray() && byteBufferEncode.arrayOffset() == 0) {
            byte[] bArrArray = byteBufferEncode.array();
            if (bArrArray.length == byteBufferEncode.remaining()) {
                bArr = bArrArray;
            }
        }
        if (bArr != null) {
            return bArr;
        }
        byte[] bArr2 = new byte[byteBufferEncode.remaining()];
        byteBufferEncode.get(bArr2);
        return bArr2;
    }

    public static final void t(int i2, String str) throws Throwable {
        if (Build.VERSION.SDK_INT >= 29) {
            es.c(i2, Q(str));
            return;
        }
        String strQ = Q(str);
        try {
            Method method = o;
            if (method == null) {
                method = Trace.class.getMethod("asyncTraceEnd", Long.TYPE, String.class, Integer.TYPE);
                o = method;
            }
            if (method == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            method.invoke(null, Long.valueOf(l), strQ, Integer.valueOf(i2));
        } catch (Exception e2) {
            A(e2, "asyncTraceEnd");
        }
    }

    public static final int u(int i2, List list) {
        int i3;
        byte b2;
        int i4 = ((o3b) ql2.S0(list)).c;
        if (i2 > ((o3b) ql2.S0(list)).c) {
            k17.a("Index " + i2 + " should be less or equal than last line's end " + i4);
        }
        if (i2 == ((o3b) ql2.S0(list)).c) {
            return list.size() - 1;
        }
        int size = list.size() - 1;
        int i5 = 0;
        while (true) {
            if (i5 > size) {
                i3 = -(i5 + 1);
                break;
            }
            i3 = (i5 + size) >>> 1;
            o3b o3bVar = (o3b) list.get(i3);
            if (o3bVar.b > i2) {
                b2 = 1;
            } else {
                b2 = o3bVar.c <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 >= 0) {
                if (b2 <= 0) {
                    break;
                }
                size = i3 - 1;
            } else {
                i5 = i3 + 1;
            }
        }
        if (i3 >= 0 && i3 < list.size()) {
            return i3;
        }
        int size2 = list.size();
        String strA = a78.a(list, null, new md9((byte) 22), 31);
        StringBuilder sbS = cg5.s(i3, size2, "Found paragraph index ", " should be in range [0, ", ").\nDebug info: index=");
        sbS.append(i2);
        sbS.append(", paragraphs=[");
        sbS.append(strA);
        sbS.append("]");
        k17.a(sbS.toString());
        return i3;
    }

    public static final int v(int i2, List list) {
        byte b2;
        int size = list.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            o3b o3bVar = (o3b) list.get(i4);
            if (o3bVar.d > i2) {
                b2 = 1;
            } else {
                b2 = o3bVar.e <= i2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i3 = i4 + 1;
            } else {
                if (b2 <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }

    public static final int w(ArrayList arrayList, float f2) {
        byte b2;
        if (f2 <= 0.0f) {
            return 0;
        }
        if (f2 >= ((o3b) ql2.S0(arrayList)).g) {
            return arrayList.size() - 1;
        }
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            o3b o3bVar = (o3b) arrayList.get(i3);
            if (o3bVar.f > f2) {
                b2 = 1;
            } else {
                b2 = o3bVar.g <= f2 ? (byte) -1 : (byte) 0;
            }
            if (b2 < 0) {
                i2 = i3 + 1;
            } else {
                if (b2 <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final void x(ArrayList arrayList, long j2, gt5 gt5Var) {
        int size = arrayList.size();
        for (int iU = u(h5h.g(j2), arrayList); iU < size; iU++) {
            o3b o3bVar = (o3b) arrayList.get(iU);
            if (o3bVar.b >= h5h.f(j2)) {
                return;
            }
            if (o3bVar.b != o3bVar.c) {
                gt5Var.j(o3bVar);
            }
        }
    }

    public static final long y(long j2) {
        return ((j2 >> 33) << 32) | (((j2 << 32) >> 33) & 4294967295L);
    }

    public static final Paint z(xv xvVar) {
        if (xvVar == null) {
            i17.a("Extracting native reference is only supported from androidx.compose.ui.graphics.AndroidPaint instances but received " + r1d.a(xvVar.getClass()).c());
        }
        return xvVar.a;
    }
}
