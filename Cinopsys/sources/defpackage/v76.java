package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.LinearGradient;
import android.os.Build;
import android.util.Log;
import java.io.EOFException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.RandomAccess;
import java.util.ServiceLoader;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public abstract class v76 {
    public static final xw2 a = new xw2((byte) 9);
    public static final jy1 b = new jy1((byte) 6);
    public static final long[] c = new long[0];
    public static final a85 d;
    public static final a85 e;
    public static final a85 f;
    public static final a85[] g;

    static {
        a85 a85Var = new a85(-1, 1L, "commit_to_configuration_v2_api", true);
        d = a85Var;
        a85 a85Var2 = new a85(-1, 1L, "get_serving_version_api", true);
        a85 a85Var3 = new a85(-1, 1L, "get_experiment_tokens_api", true);
        a85 a85Var4 = new a85(-1, 2L, "register_flag_update_listener_api", true);
        e = a85Var4;
        a85 a85Var5 = new a85(-1, 1L, "sync_after_api", true);
        a85 a85Var6 = new a85(-1, 1L, "sync_after_for_application_api", true);
        a85 a85Var7 = new a85(-1, 1L, "set_app_wide_properties_api", true);
        a85 a85Var8 = new a85(-1, 1L, "set_runtime_properties_api", true);
        a85 a85Var9 = new a85(-1, 1L, "get_storage_info_api", true);
        f = a85Var9;
        g = new a85[]{a85Var, a85Var2, a85Var3, a85Var4, a85Var5, a85Var6, a85Var7, a85Var8, a85Var9, new a85(-1, 1L, "get_registered_packages_api", true)};
    }

    /* JADX WARN: Code duplicated, block: B:111:0x0242 A[Catch: all -> 0x0286, TryCatch #4 {, blocks: (B:104:0x0220, B:109:0x023c, B:111:0x0242, B:112:0x024b, B:113:0x0255, B:115:0x025b, B:122:0x026f, B:123:0x0274, B:119:0x0263, B:121:0x026e, B:108:0x0236, B:117:0x0261, B:105:0x0223), top: B:141:0x0220, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x025b A[Catch: all -> 0x0286, TRY_LEAVE, TryCatch #4 {, blocks: (B:104:0x0220, B:109:0x023c, B:111:0x0242, B:112:0x024b, B:113:0x0255, B:115:0x025b, B:122:0x026f, B:123:0x0274, B:119:0x0263, B:121:0x026e, B:108:0x0236, B:117:0x0261, B:105:0x0223), top: B:141:0x0220, inners: #1, #3 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0173 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0261 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x0220 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:0x01ed A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x014d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:146:0x0199 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x0182 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:151:0x026f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x014a  */
    /* JADX WARN: Code duplicated, block: B:74:0x01a2 A[Catch: all -> 0x020b, TryCatch #7 {, blocks: (B:72:0x0199, B:74:0x01a2, B:75:0x01a7), top: B:146:0x0199 }] */
    public static final void A() {
        kag kagVar;
        gs4 gs4Var;
        pjc pjcVarG;
        pjc pjcVar;
        y9e y9eVar;
        Object acdVar;
        Throwable thA;
        Iterator it;
        y9e y9eVar2;
        vkc vkcVar;
        byte b2;
        sc4 sc4Var;
        sc4 sc4Var2;
        g4d g4dVar;
        sv2 sv2Var;
        sjc sjcVar;
        if (xcg.X0("goog_YBoAgEbOCopTPNqovrtIvMWlQnW")) {
            return;
        }
        ojc ojcVar = ojc.b;
        if (pjc.v != null) {
            return;
        }
        fs4 fs4Var = fs4.INFORMATIONAL;
        vkc.n0 = new ejb("kmp", "4.2.1");
        Application application = ax.t;
        if (application == null) {
            ds.r("Purchases has no reference to the Application. Please make sure you have not removed the androidx.startup.InitializationProvider from your AndroidManifest.xml. If you need to remove specific initializers, such as androidx.work.WorkManagerInitializer, do so as follows:\n\n<provider\n    android:name=\"androidx.startup.InitializationProvider\"\n    android:exported=\"false\"\n    android:authorities=\"${applicationId}.androidx-startup\"\n    tools:node=\"merge\">\n\n    <meta-data\n        android:name=\"androidx.work.WorkManagerInitializer\"\n        android:value=\"androidx.startup\"\n        tools:node=\"remove\" />\n\n</provider>\n\nStack trace:");
            return;
        }
        tq0 tq0Var = new tq0(application, "goog_YBoAgEbOCopTPNqovrtIvMWlQnW");
        tq0Var.b = null;
        qjc qjcVar = qjc.REVENUECAT;
        qjcVar.getClass();
        tq0Var.c = qjcVar;
        jag jagVar = jag.PLAY_STORE;
        jagVar.getClass();
        switch (zag.b[jagVar.ordinal()]) {
            case 1:
                kagVar = kag.APP_STORE;
                break;
            case 2:
                kagVar = kag.MAC_APP_STORE;
                break;
            case 3:
                kagVar = kag.PLAY_STORE;
                break;
            case 4:
                kagVar = kag.STRIPE;
                break;
            case 5:
                kagVar = kag.PROMOTIONAL;
                break;
            case 6:
                kagVar = kag.UNKNOWN_STORE;
                break;
            case 7:
                kagVar = kag.AMAZON;
                break;
            case 8:
                kagVar = kag.RC_BILLING;
                break;
            case 9:
                kagVar = kag.EXTERNAL;
                break;
            case 10:
                kagVar = kag.PADDLE;
                break;
            case 11:
                kagVar = kag.TEST_STORE;
                break;
            case 12:
                kagVar = kag.GALAXY;
                break;
            default:
                qp3.c();
                return;
        }
        kagVar.getClass();
        tq0Var.e = kagVar;
        tq0Var.h = new jn3(true);
        fs4Var.getClass();
        int i = hs4.a[fs4Var.ordinal()];
        if (i == 1) {
            gs4Var = gs4.DISABLED;
        } else {
            if (i != 2) {
                qp3.c();
                return;
            }
            gs4Var = gs4.INFORMATIONAL;
        }
        gs4Var.getClass();
        tq0Var.f = gs4Var;
        sjc sjcVar2 = new sjc(tq0Var);
        pjc pjcVar2 = pjc.v;
        if (pjcVar2 == null) {
            pjcVarG = new vgl((Object) new ci1(sjcVar2.a), (byte) 21).g(sjcVar2, vkc.n0, new n9a((byte) 14));
            pjcVar = pjc.v;
            if (pjcVar != null) {
                y9eVar2 = pjc.u;
                synchronized (y9eVar2) {
                    y9eVar2.d();
                }
                vkcVar = pjcVar.q;
                synchronized (vkcVar) {
                    ykc ykcVarA = vkcVar.M.a();
                    Map map = Collections.EMPTY_MAP;
                    map.getClass();
                    b2 = 0;
                    vkcVar.m(ykc.a(ykcVarA, map, false, 29));
                }
                vv0 vv0Var = vkcVar.t;
                sc4Var = vv0Var.b;
                synchronized (((ExecutorService) sc4Var.b)) {
                    ((ExecutorService) sc4Var.b).shutdownNow();
                }
                sc4Var2 = vv0Var.f;
                synchronized (((ExecutorService) sc4Var2.b)) {
                    ((ExecutorService) sc4Var2.b).shutdownNow();
                }
                vkcVar.W.q();
                g4dVar = vkcVar.V;
                bv3.j(g4dVar.e, null);
                synchronized (g4dVar.o) {
                    g4dVar.m.set(false);
                    sv2Var = g4dVar.t;
                    if (sv2Var != null) {
                        sv2Var.g0(woi.a);
                    }
                    g4dVar.t = null;
                }
                bv3.j(vkcVar.R.c, null);
                bv3.j(vkcVar.X.b, null);
                bv3.j(vkcVar.Y.e, null);
                bv3.j(vkcVar.Z.c, null);
                bv3.j(vkcVar.a0.b, null);
                bv3.j(vkcVar.b0.b, null);
                bv3.j(vkcVar.c0.c, null);
                iph iphVar = vkcVar.d0;
                iphVar.c.d(null);
                bv3.j(iphVar.a, null);
                vkcVar.u.g();
                synchronized (vkcVar) {
                    vkcVar.A.H();
                }
                vkcVar.c(new kkc(vkcVar, b2));
                bv3.j((hc3) pjcVar.t.t, null);
                pjc.v = null;
            }
            pjc.v = pjcVarG;
            y9eVar = pjc.u;
            synchronized (y9eVar) {
                y9eVar.d();
                try {
                    ServiceLoader serviceLoaderLoad = ServiceLoader.load(xkc.class, xkc.class.getClassLoader());
                    serviceLoaderLoad.getClass();
                    acdVar = ql2.y1(serviceLoaderLoad);
                } catch (Throwable th) {
                    acdVar = new acd(th);
                }
                thA = dcd.a(acdVar);
                if (thA != null) {
                    Log.e("[Purchases] - ERROR", "Failed to load PurchasesService implementations.", thA);
                    acdVar = mp4.q;
                }
                List list = (List) acdVar;
                y9eVar.t = list;
                y9eVar.u = pjcVarG;
                it = list.iterator();
                while (it.hasNext()) {
                    if (it.next() == null) {
                        throw new ClassCastException();
                    }
                    try {
                        throw null;
                    } catch (Throwable th2) {
                        if (dcd.a(new acd(th2)) != null) {
                            throw null;
                        }
                    }
                }
            }
        } else {
            if (pjcVar2 != null) {
                vkc vkcVar2 = pjcVar2.q;
                sjcVar = vkcVar2.P;
                if (sjcVar.c != null) {
                    String strI = vkcVar2.i();
                    ExecutorService executorService = sjcVar.e;
                    tq0 tq0Var2 = new tq0(sjcVar.a, sjcVar.b);
                    tq0Var2.b = strI;
                    qjc qjcVar2 = sjcVar.d;
                    qjcVar2.getClass();
                    tq0Var2.c = qjcVar2;
                    kag kagVar2 = sjcVar.f;
                    kagVar2.getClass();
                    tq0Var2.e = kagVar2;
                    gs4 gs4Var2 = sjcVar.h;
                    gs4Var2.getClass();
                    tq0Var2.f = gs4Var2;
                    tq0Var2.h = sjcVar.g;
                    mu5 mu5Var = sjcVar.i;
                    mu5Var.getClass();
                    tq0Var2.i = mu5Var;
                    if (executorService != null) {
                        tq0Var2.d = executorService;
                    }
                    sjcVar = new sjc(tq0Var2);
                }
            } else {
                sjcVar = null;
            }
            boolean zI = e77.i(sjcVar, sjcVar2);
            se8 se8Var = se8.INFO;
            if (!zI) {
                if (m23.a.compareTo(se8Var) <= 0) {
                    Log.i("[Purchases] - " + se8Var.name(), "Purchases instance already set. Did you mean to configure two Purchases objects?");
                }
                pjcVarG = new vgl((Object) new ci1(sjcVar2.a), (byte) 21).g(sjcVar2, vkc.n0, new n9a((byte) 14));
                pjcVar = pjc.v;
                if (pjcVar != null) {
                    y9eVar2 = pjc.u;
                    synchronized (y9eVar2) {
                        y9eVar2.d();
                        vkcVar = pjcVar.q;
                        synchronized (vkcVar) {
                            ykc ykcVarA2 = vkcVar.M.a();
                            Map map2 = Collections.EMPTY_MAP;
                            map2.getClass();
                            b2 = 0;
                            vkcVar.m(ykc.a(ykcVarA2, map2, false, 29));
                            vv0 vv0Var2 = vkcVar.t;
                            sc4Var = vv0Var2.b;
                            synchronized (((ExecutorService) sc4Var.b)) {
                                ((ExecutorService) sc4Var.b).shutdownNow();
                                sc4Var2 = vv0Var2.f;
                                synchronized (((ExecutorService) sc4Var2.b)) {
                                    ((ExecutorService) sc4Var2.b).shutdownNow();
                                    vkcVar.W.q();
                                    g4dVar = vkcVar.V;
                                    bv3.j(g4dVar.e, null);
                                    synchronized (g4dVar.o) {
                                        g4dVar.m.set(false);
                                        sv2Var = g4dVar.t;
                                        if (sv2Var != null) {
                                            sv2Var.g0(woi.a);
                                        }
                                        g4dVar.t = null;
                                        bv3.j(vkcVar.R.c, null);
                                        bv3.j(vkcVar.X.b, null);
                                        bv3.j(vkcVar.Y.e, null);
                                        bv3.j(vkcVar.Z.c, null);
                                        bv3.j(vkcVar.a0.b, null);
                                        bv3.j(vkcVar.b0.b, null);
                                        bv3.j(vkcVar.c0.c, null);
                                        iph iphVar2 = vkcVar.d0;
                                        iphVar2.c.d(null);
                                        bv3.j(iphVar2.a, null);
                                        vkcVar.u.g();
                                        synchronized (vkcVar) {
                                            vkcVar.A.H();
                                            vkcVar.c(new kkc(vkcVar, b2));
                                            bv3.j((hc3) pjcVar.t.t, null);
                                            pjc.v = null;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                pjc.v = pjcVarG;
                y9eVar = pjc.u;
                synchronized (y9eVar) {
                    y9eVar.d();
                    ServiceLoader serviceLoaderLoad2 = ServiceLoader.load(xkc.class, xkc.class.getClassLoader());
                    serviceLoaderLoad2.getClass();
                    acdVar = ql2.y1(serviceLoaderLoad2);
                    thA = dcd.a(acdVar);
                    if (thA != null) {
                        Log.e("[Purchases] - ERROR", "Failed to load PurchasesService implementations.", thA);
                        acdVar = mp4.q;
                    }
                    List list2 = (List) acdVar;
                    y9eVar.t = list2;
                    y9eVar.u = pjcVarG;
                    it = list2.iterator();
                    while (it.hasNext()) {
                        if (it.next() == null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
                }
            }
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.i("[Purchases] - " + se8Var.name(), "Purchases instance already set with the same configuration. Ignoring duplicate call.");
            }
            bki.D();
        }
        y9e y9eVar3 = pjc.u;
        ojc.b = new ojc(bki.D());
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:41:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008c, code lost:
    
        if (r1.d(r6, r13) != r8) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b9, code lost:
    
        if (r0 != r8) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [zt1] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [zt1] */
    /* JADX WARN: Type inference failed for: r2v5, types: [zt1] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x00b9 -> B:36:0x00bb). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object B(defpackage.zs1 r17, defpackage.zt1 r18, long r19, defpackage.la3 r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v76.B(zs1, zt1, long, la3):java.lang.Object");
    }

    public static final int C(List list) {
        int i = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            return 0;
        }
        int iG = bn1.G(list);
        for (int i2 = 1; i2 < iG; i2++) {
            if (wl2.d(((wl2) list.get(i2)).a) == 0.0f) {
                i++;
            }
        }
        return i;
    }

    public static final hn5 D(Context context) {
        return new hn5(new bv(context, (byte) 0), new cv(Build.VERSION.SDK_INT >= 31 ? qo5.a.a(context) : 0));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004d -> B:26:0x006a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0060 -> B:25:0x0065). Please report as a decompilation issue!!! */
    public static final Object E(zs1 zs1Var, long j, la3 la3Var) {
        bt1 bt1Var;
        bt1 bt1Var2;
        long j2;
        zs1 zs1Var2;
        long j3;
        long j4;
        if (la3Var instanceof bt1) {
            bt1Var = (bt1) la3Var;
            int i = bt1Var.z;
            if ((i & Integer.MIN_VALUE) != 0) {
                bt1Var.z = i - Integer.MIN_VALUE;
            } else {
                bt1Var = new bt1(la3Var);
            }
        } else {
            bt1Var = new bt1(la3Var);
        }
        Object obj = bt1Var.y;
        int i2 = bt1Var.z;
        if (i2 == 0) {
            d26.N(obj);
            bt1Var2 = bt1Var;
            j2 = j;
            if (j > 0 || zs1Var.i()) {
                return new Long(j2 - j);
            }
            ep1 ep1VarH = zs1Var.h();
            ep1VarH.getClass();
            if (((int) ep1VarH.u) == 0) {
                bt1Var2.v = zs1Var;
                bt1Var2.w = j2;
                bt1Var2.x = j;
                bt1Var2.z = 1;
                Object objD = zs1Var.d(1, bt1Var2);
                jc3 jc3Var = jc3.q;
                if (objD == jc3Var) {
                    return jc3Var;
                }
                zs1Var2 = zs1Var;
                j3 = j;
                j4 = j2;
                bt1Var = bt1Var2;
            }
            long jMin = Math.min(j, e77.D(zs1Var.h()));
            e77.v(zs1Var.h(), jMin);
            j -= jMin;
            if (j > 0) {
            }
            return new Long(j2 - j);
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j3 = bt1Var.x;
        j4 = bt1Var.w;
        zs1Var2 = bt1Var.v;
        d26.N(obj);
        long j5 = j3;
        zs1Var = zs1Var2;
        j = j5;
        bt1Var2 = bt1Var;
        j2 = j4;
        long jMin2 = Math.min(j, e77.D(zs1Var.h()));
        e77.v(zs1Var.h(), jMin2);
        j -= jMin2;
        if (j > 0) {
        }
        return new Long(j2 - j);
    }

    public static final void F(a30 a30Var, long j, float f2, w20 w20Var, c30 c30Var, gt5 gt5Var) {
        long jC = f2 == 0.0f ? w20Var.c() : (long) ((j - a30Var.c) / f2);
        a30Var.g = j;
        a30Var.e.setValue(w20Var.g(jC));
        a30Var.f = w20Var.e(jC);
        if (w20Var.f(jC)) {
            a30Var.h = a30Var.g;
            a30Var.i.setValue(Boolean.FALSE);
        }
        h0(a30Var, c30Var);
        gt5Var.j(a30Var);
    }

    public static void G(ph4 ph4Var, uua uuaVar, long j, float f2, int i) {
        float f3 = (i & 4) != 0 ? 1.0f : f2;
        boolean z = uuaVar instanceof sua;
        zb5 zb5Var = zb5.a;
        if (z) {
            b1d b1dVar = ((sua) uuaVar).a;
            ph4Var.G(j, (((long) Float.floatToRawIntBits(b1dVar.a)) << 32) | (((long) Float.floatToRawIntBits(b1dVar.b)) & 4294967295L), a0(b1dVar), f3, zb5Var, 3);
            return;
        }
        if (!(uuaVar instanceof tua)) {
            if (uuaVar instanceof rua) {
                ph4Var.q(((rua) uuaVar).a, j, f3, zb5Var, 3);
                return;
            } else {
                qp3.c();
                return;
            }
        }
        tua tuaVar = (tua) uuaVar;
        ew ewVar = tuaVar.b;
        if (ewVar != null) {
            ph4Var.q(ewVar, j, f3, zb5Var, 3);
            return;
        }
        ghd ghdVar = tuaVar.a;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ghdVar.h >> 32));
        ph4Var.x0(j, (((long) Float.floatToRawIntBits(ghdVar.a)) << 32) | (((long) Float.floatToRawIntBits(ghdVar.b)) & 4294967295L), (((long) Float.floatToRawIntBits(ghdVar.b())) << 32) | (((long) Float.floatToRawIntBits(ghdVar.a())) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), zb5Var, f3);
    }

    public static final float H(yb3 yb3Var) {
        zs9 zs9Var = (zs9) yb3Var.R(xe8.S);
        float fG = zs9Var != null ? zs9Var.G() : 1.0f;
        if (fG >= 0.0f) {
            return fG;
        }
        ipb.b("negative scale factor");
        return fG;
    }

    public static final vg3 I(wzi wziVar) {
        return wziVar instanceof q76 ? ((q76) wziVar).c() : ug3.b;
    }

    /* JADX WARN: Code duplicated, block: B:110:0x0298 A[Catch: all -> 0x04b0, TRY_LEAVE, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x02a3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:114:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e9 A[Catch: all -> 0x0341, TryCatch #4 {all -> 0x0341, blocks: (B:73:0x01c0, B:80:0x01de, B:86:0x01f3, B:93:0x0216, B:98:0x022e, B:104:0x0259, B:124:0x02e3, B:126:0x02e9, B:128:0x02f1, B:123:0x02d2), top: B:221:0x022e }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0328  */
    /* JADX WARN: Code duplicated, block: B:135:0x0331  */
    /* JADX WARN: Code duplicated, block: B:139:0x033d  */
    /* JADX WARN: Code duplicated, block: B:149:0x035e A[Catch: all -> 0x04b0, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0370 A[Catch: all -> 0x04b0, TRY_ENTER, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0376 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:158:0x0378  */
    /* JADX WARN: Code duplicated, block: B:160:0x0381 A[Catch: all -> 0x04b0, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x0389 A[Catch: all -> 0x04b0, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:164:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:167:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:168:0x03b9 A[Catch: all -> 0x04b0, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:170:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:173:0x03e8 A[Catch: all -> 0x04b0, TRY_LEAVE, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03f8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:177:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:179:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:183:0x041a  */
    /* JADX WARN: Code duplicated, block: B:186:0x0423 A[Catch: all -> 0x04b0, TRY_LEAVE, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:191:0x0438  */
    /* JADX WARN: Code duplicated, block: B:194:0x0450 A[Catch: all -> 0x04b0, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0458  */
    /* JADX WARN: Code duplicated, block: B:198:0x045e A[Catch: all -> 0x04b0, TRY_LEAVE, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:201:0x0467 A[PHI: r0 r1
      0x0467: PHI (r0v40 java.lang.Long) = (r0v36 java.lang.Long), (r0v41 java.lang.Long) binds: [B:200:0x0465, B:153:0x036d] A[DONT_GENERATE, DONT_INLINE]
      0x0467: PHI (r1v40 java.lang.Object) = (r1v36 java.lang.Object), (r1v43 java.lang.Object) binds: [B:200:0x0465, B:153:0x036d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:203:0x0471 A[Catch: all -> 0x04b0, TRY_ENTER, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:205:0x0486 A[Catch: all -> 0x04b0, TryCatch #3 {all -> 0x04b0, blocks: (B:16:0x0046, B:184:0x041b, B:186:0x0423, B:192:0x0439, B:193:0x044f, B:165:0x03ac, B:171:0x03da, B:173:0x03e8, B:180:0x03ff, B:168:0x03b9, B:169:0x03d3, B:147:0x0358, B:149:0x035e, B:151:0x0364, B:155:0x0370, B:160:0x0381, B:162:0x0389, B:194:0x0450, B:195:0x0457, B:198:0x045e, B:203:0x0471, B:204:0x0485, B:205:0x0486, B:206:0x04af, B:108:0x0290, B:110:0x0298), top: B:220:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:213:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:237:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:238:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0148  */
    /* JADX WARN: Code duplicated, block: B:48:0x0150  */
    /* JADX WARN: Code duplicated, block: B:51:0x0161 A[Catch: all -> 0x04b2, TryCatch #5 {all -> 0x04b2, blocks: (B:49:0x015b, B:51:0x0161, B:53:0x0167), top: B:222:0x015b }] */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0333, code lost:
    
        r10 = r4;
        r9 = r6;
        r14 = r11;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:168:0x03b9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:203:0x0471, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:205:0x0486, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [zs1] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v13, types: [zs1] */
    /* JADX WARN: Type inference failed for: r0v29 */
    /* JADX WARN: Type inference failed for: r0v3, types: [zs1] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v59 */
    /* JADX WARN: Type inference failed for: r0v68 */
    /* JADX WARN: Type inference failed for: r0v7, types: [zs1] */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v81 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r10v23, types: [int, short] */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r13v4, types: [int, short] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v29, types: [ct1, la3] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v64 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [ct1, la3] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Appendable] */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v5, types: [ct1, la3] */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [ct1, la3] */
    /* JADX WARN: Type inference failed for: r32v2 */
    /* JADX WARN: Type inference failed for: r32v4, types: [o1d] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v23, types: [ct1, la3] */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v19, types: [int, short] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v2, types: [o1d] */
    /* JADX WARN: Type inference failed for: r5v31, types: [o1d] */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36, types: [o1d] */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v38, types: [o1d] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40, types: [o1d] */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v48 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v51 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r5v60 */
    /* JADX WARN: Type inference failed for: r5v61 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [o1d] */
    /* JADX WARN: Type inference failed for: r5v9, types: [o1d] */
    /* JADX WARN: Type inference failed for: r6v11, types: [int, short] */
    /* JADX WARN: Type inference failed for: r7v11, types: [zs1] */
    /* JADX WARN: Type inference failed for: r7v13, types: [zs1] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v2, types: [int, short] */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v24 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:130:0x031c -> B:230:0x0320). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object J(defpackage.zs1 r32, defpackage.n42 r33, long r34, boolean r36, boolean r37, defpackage.la3 r38) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v76.J(zs1, n42, long, boolean, boolean, la3):java.lang.Object");
    }

    public static final void K(o1d o1dVar, n42 n42Var, m1g m1gVar, n1d n1dVar, long j) throws EOFException {
        if (o1dVar.q != null) {
            L(o1dVar, m1gVar, n1dVar, j);
        } else if (j > 0) {
            n42Var.append(sqh.E(m1gVar, j));
            n1dVar.q += j;
        }
    }

    public static final void L(o1d o1dVar, m1g m1gVar, n1d n1dVar, long j) throws EOFException {
        if (j > 0) {
            if (o1dVar.q == null) {
                o1dVar.q = new ep1();
            }
            ep1 ep1Var = (ep1) o1dVar.q;
            ep1Var.getClass();
            m1gVar.getClass();
            if (j < 0) {
                ds.g(bjb.k(j, "byteCount (", ") < 0"));
                return;
            }
            long j2 = j;
            while (j2 > 0) {
                long jU = m1gVar.u(ep1Var, j2);
                if (jU == -1) {
                    throw new EOFException(cg5.q(bjb.u(j, "Source exhausted before reading ", " bytes. Only "), j - j2, " were read."));
                }
                j2 -= jU;
            }
            n1dVar.q += j;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0057 A[PHI: r9 r11
      0x0057: PHI (r9v4 m1g) = (r9v0 m1g), (r9v6 m1g) binds: [B:15:0x003d, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]
      0x0057: PHI (r11v2 boolean) = (r11v0 boolean), (r11v3 boolean) binds: [B:15:0x003d, B:20:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x006b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0071  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object M(m1g m1gVar, zs1 zs1Var, boolean z, la3 la3Var) {
        dt1 dt1Var;
        if (la3Var instanceof dt1) {
            dt1Var = (dt1) la3Var;
            int i = dt1Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                dt1Var.y = i - Integer.MIN_VALUE;
            } else {
                dt1Var = new dt1(la3Var);
            }
        } else {
            dt1Var = new dt1(la3Var);
        }
        Object objD = dt1Var.x;
        int i2 = dt1Var.y;
        if (i2 == 0) {
            d26.N(objD);
            if (e77.D(m1gVar) < 2) {
                dt1Var.v = m1gVar;
                dt1Var.w = z;
                dt1Var.y = 1;
                objD = zs1Var.d(2, dt1Var);
                Object obj = jc3.q;
                if (objD == obj) {
                    return obj;
                }
            } else if (m1gVar.b().c(1L) == 10) {
                e77.v(m1gVar, 2L);
                return Boolean.TRUE;
            }
            if (z) {
                return Boolean.FALSE;
            }
            e77.v(m1gVar, 1L);
            return Boolean.TRUE;
        }
        if (i2 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = dt1Var.w;
        m1gVar = dt1Var.v;
        d26.N(objD);
        if (((Boolean) objD).booleanValue()) {
            if (m1gVar.b().c(1L) == 10) {
                e77.v(m1gVar, 2L);
                return Boolean.TRUE;
            }
        }
        if (z) {
            return Boolean.FALSE;
        }
        e77.v(m1gVar, 1L);
        return Boolean.TRUE;
    }

    public static final int[] N(int i, List list) {
        int i2;
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            int size = list.size();
            int[] iArr = new int[size];
            while (i3 < size) {
                iArr[i3] = rn3.Y(((wl2) list.get(i3)).a);
                i3++;
            }
            return iArr;
        }
        int[] iArr2 = new int[list.size() + i];
        int size2 = list.size() - 1;
        int size3 = list.size();
        int i4 = 0;
        while (i3 < size3) {
            long j = ((wl2) list.get(i3)).a;
            if (wl2.d(j) == 0.0f) {
                if (i3 == 0) {
                    i2 = i4 + 1;
                    iArr2[i4] = rn3.Y(wl2.c(0.0f, ((wl2) list.get(1)).a));
                } else if (i3 == size2) {
                    i2 = i4 + 1;
                    iArr2[i4] = rn3.Y(wl2.c(0.0f, ((wl2) list.get(i3 - 1)).a));
                } else {
                    int i5 = i4 + 1;
                    iArr2[i4] = rn3.Y(wl2.c(0.0f, ((wl2) list.get(i3 - 1)).a));
                    i4 += 2;
                    iArr2[i5] = rn3.Y(wl2.c(0.0f, ((wl2) list.get(i3 + 1)).a));
                }
                i4 = i2;
            } else {
                iArr2[i4] = rn3.Y(j);
                i4++;
            }
            i3++;
        }
        return iArr2;
    }

    public static final float[] O(int i, List list, List list2) {
        if (i == 0) {
            if (list != null) {
                return ql2.v1(list);
            }
            return null;
        }
        float[] fArr = new float[list2.size() + i];
        fArr[0] = list != null ? ((Number) list.get(0)).floatValue() : 0.0f;
        int size = list2.size() - 1;
        int i2 = 1;
        for (int i3 = 1; i3 < size; i3++) {
            long j = ((wl2) list2.get(i3)).a;
            float fFloatValue = list != null ? ((Number) list.get(i3)).floatValue() : i3 / (list2.size() - 1);
            int i4 = i2 + 1;
            fArr[i2] = fFloatValue;
            if (wl2.d(j) == 0.0f) {
                i2 += 2;
                fArr[i4] = fFloatValue;
            } else {
                i2 = i4;
            }
        }
        fArr[i2] = list != null ? ((Number) list.get(list2.size() - 1)).floatValue() : 1.0f;
        return fArr;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Comparable P(zs1 zs1Var, int i, la3 la3Var) {
        et1 et1Var;
        if (la3Var instanceof et1) {
            et1Var = (et1) la3Var;
            int i2 = et1Var.y;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                et1Var.y = i2 - Integer.MIN_VALUE;
            } else {
                et1Var = new et1(la3Var);
            }
        } else {
            et1Var = new et1(la3Var);
        }
        Object objD = et1Var.x;
        int i3 = et1Var.y;
        if (i3 == 0) {
            d26.N(objD);
            if (!zs1Var.i()) {
                et1Var.v = zs1Var;
                et1Var.w = i;
                et1Var.y = 1;
                objD = zs1Var.d(i, et1Var);
                jc3 jc3Var = jc3.q;
                if (objD == jc3Var) {
                    return jc3Var;
                }
            }
            return null;
        }
        if (i3 != 1) {
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = et1Var.w;
        zs1Var = et1Var.v;
        d26.N(objD);
        if (((Boolean) objD).booleanValue()) {
            ep1 ep1VarH = zs1Var.h();
            ep1VarH.getClass();
            return k2g.N(sy1.w(new uab(ep1VarH)), i);
        }
        return null;
    }

    public static final e4a Q(rt6 rt6Var, w81 w81Var, Integer num, Boolean bool, ut5 ut5Var, uu5 uu5Var, int i) {
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(rt6Var);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        boolean z = (((57344 & i) ^ 24576) > 16384 && uu5Var.i(ut5Var)) || (i & 24576) == 16384;
        Object objT2 = uu5Var.T();
        if (z || objT2 == jy1Var) {
            objT2 = new izf(ut5Var, e4aVar, null, (byte) 2);
            uu5Var.t0(objT2);
        }
        jn4.j(w81Var, num, bool, (ut5) objT2, uu5Var);
        return e4aVar;
    }

    public static final e4a R(Object obj, ut5 ut5Var, uu5 uu5Var, int i) {
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(obj);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        boolean zI = uu5Var.i(ut5Var);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == jy1Var) {
            objT2 = new hzf(ut5Var, e4aVar, null, (byte) 0);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, woi.a);
        return e4aVar;
    }

    public static final e4a S(String str, Object obj, ut5 ut5Var, uu5 uu5Var, int i) {
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(str);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        boolean zI = uu5Var.i(ut5Var);
        Object objT2 = uu5Var.T();
        if (zI || objT2 == jy1Var) {
            objT2 = new izf(ut5Var, e4aVar, null, (byte) 1);
            uu5Var.t0(objT2);
        }
        jn4.h((ut5) objT2, uu5Var, obj);
        return e4aVar;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003e  */
    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX WARN: Code duplicated, block: B:21:0x0056 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0046 -> B:24:0x005b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0057 -> B:23:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object T(defpackage.zs1 r4, defpackage.la3 r5) {
        /*
            boolean r0 = r5 instanceof defpackage.ft1
            if (r0 == 0) goto L13
            r0 = r5
            ft1 r0 = (defpackage.ft1) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            ft1 r0 = new ft1
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.x
            int r1 = r0.y
            r2 = 1
            if (r1 == 0) goto L30
            if (r1 != r2) goto L29
            ep1 r4 = r0.w
            zs1 r1 = r0.v
            defpackage.d26.N(r5)
            goto L59
        L29:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r4)
            r4 = 0
            return r4
        L30:
            defpackage.d26.N(r5)
            ep1 r5 = new ep1
            r5.<init>()
        L38:
            boolean r1 = r4.i()
            if (r1 != 0) goto L63
            ep1 r1 = r4.h()
            boolean r1 = r1.t()
            if (r1 == 0) goto L5b
            r0.v = r4
            r0.w = r5
            r0.y = r2
            java.lang.Object r1 = r4.d(r2, r0)
            jc3 r3 = defpackage.jc3.q
            if (r1 != r3) goto L57
            return r3
        L57:
            r1 = r4
            r4 = r5
        L59:
            r5 = r4
            r4 = r1
        L5b:
            ep1 r1 = r4.h()
            r5.r(r1)
            goto L38
        L63:
            java.lang.Throwable r4 = r4.b()
            if (r4 != 0) goto L6a
            return r5
        L6a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v76.T(zs1, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0044  */
    /* JADX WARN: Code duplicated, block: B:19:0x004e  */
    /* JADX WARN: Code duplicated, block: B:21:0x005e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063 A[PHI: r10 r11 r12
      0x0063: PHI (r10v5 zs1) = (r10v11 zs1), (r10v7 zs1) binds: [B:18:0x004c, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r11v6 ep1) = (r11v5 ep1), (r11v7 ep1) binds: [B:18:0x004c, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]
      0x0063: PHI (r12v7 int) = (r12v6 int), (r12v8 int) binds: [B:18:0x004c, B:23:0x0061] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:28:0x007a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x004c -> B:24:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005f -> B:23:0x0061). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object U(defpackage.fd3 r10, int r11, defpackage.la3 r12) {
        /*
            boolean r0 = r12 instanceof defpackage.gt1
            if (r0 == 0) goto L13
            r0 = r12
            gt1 r0 = (defpackage.gt1) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            gt1 r0 = new gt1
            r0.<init>(r12)
        L18:
            java.lang.Object r12 = r0.y
            int r1 = r0.z
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2b
            int r10 = r0.x
            ep1 r11 = r0.w
            zs1 r1 = r0.v
            defpackage.d26.N(r12)
            goto L61
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r10)
            r10 = 0
            return r10
        L32:
            defpackage.d26.N(r12)
            ep1 r12 = new ep1
            r12.<init>()
            r9 = r12
            r12 = r11
            r11 = r9
        L3d:
            long r3 = r11.u
            long r5 = (long) r12
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 >= 0) goto L91
            ep1 r1 = r10.h()
            boolean r1 = r1.t()
            if (r1 == 0) goto L63
            r0.v = r10
            r0.w = r11
            r0.x = r12
            r0.z = r2
            java.lang.Object r1 = r10.d(r2, r0)
            jc3 r3 = defpackage.jc3.q
            if (r1 != r3) goto L5f
            return r3
        L5f:
            r1 = r10
            r10 = r12
        L61:
            r12 = r10
            r10 = r1
        L63:
            boolean r1 = r10.i()
            if (r1 != 0) goto L91
            ep1 r1 = r10.h()
            long r3 = defpackage.e77.D(r1)
            long r5 = (long) r12
            long r7 = r11.u
            long r7 = r5 - r7
            int r1 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r1 <= 0) goto L85
            ep1 r1 = r10.h()
            long r3 = r11.u
            long r5 = r5 - r3
            r1.i(r11, r5)
            goto L3d
        L85:
            ep1 r1 = r10.h()
            long r3 = r1.v(r11)
            defpackage.s06.l(r3)
            goto L3d
        L91:
            long r0 = r11.u
            long r2 = (long) r12
            int r10 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r10 < 0) goto L99
            return r11
        L99:
            java.io.EOFException r10 = new java.io.EOFException
            java.lang.String r0 = "Not enough data available, required "
            java.lang.String r1 = " bytes but only "
            java.lang.StringBuilder r12 = defpackage.lra.t(r12, r0, r1)
            long r0 = r11.u
            java.lang.String r11 = " available"
            java.lang.String r11 = defpackage.cg5.q(r12, r0, r11)
            r10.<init>(r11)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v76.U(fd3, int, la3):java.lang.Object");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final String V(skg skgVar, ezh ezhVar) {
        String str;
        skgVar.getClass();
        ysh yshVar = ezhVar.j;
        qzh qzhVar = ezhVar.g;
        cxh cxhVar = ezhVar.c;
        s8i s8iVar = ezhVar.e;
        o1i o1iVar = ezhVar.b;
        kai kaiVar = ezhVar.d;
        String str2 = null;
        switch (skgVar.ordinal()) {
            case 0:
                return o1iVar.a;
            case 1:
                return o1iVar.b;
            case 2:
                return o1iVar.c;
            case 3:
                return o1iVar.d;
            case 4:
                return kaiVar.a;
            case 5:
                return kaiVar.b;
            case 6:
                return cxhVar.a;
            case 7:
                return cxhVar.b;
            case 8:
                return cxhVar.c;
            case 9:
                return s8iVar.a;
            case 10:
                return s8iVar.b;
            case 11:
                kfi kfiVar = ezhVar.h;
                if (kfiVar != null) {
                    return kfiVar.a;
                }
                return null;
            case 12:
                oxh oxhVar = ezhVar.i;
                if (oxhVar != null) {
                    return oxhVar.a;
                }
                return null;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                buh buhVar = ezhVar.f;
                if (buhVar != null) {
                    String str3 = buhVar.a;
                    str2 = buhVar.b;
                    str = str3;
                } else {
                    str = null;
                }
                return (String) ql2.U0(ze0.M0(new String[]{str, str2}));
            case 14:
                return (String) ql2.U0(ze0.M0(new String[]{o1iVar.f, kaiVar.d, s8iVar.c, cxhVar.e, qzhVar != null ? qzhVar.d : null}));
            case 15:
                return o1iVar.h;
            case 16:
                return kaiVar.e;
            case 17:
                return kaiVar.e;
            case 18:
                return s8iVar.d;
            case 19:
                return kaiVar.f;
            case 20:
                y2i y2iVar = ezhVar.k;
                if (y2iVar != null) {
                    return y2iVar.a;
                }
                return null;
            case 21:
                if (qzhVar != null) {
                    return qzhVar.c;
                }
                return null;
            case 22:
            case 23:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            case 37:
            case 38:
            case 39:
            case 40:
            case 41:
            case 42:
            case 43:
            case 44:
            case 45:
            case 46:
            case 47:
            case 48:
            case 49:
            case 50:
            case 51:
            case 52:
            case 53:
            case 54:
            case 55:
            case 56:
            case 57:
            case 58:
            case 59:
                return null;
            case 24:
                if (qzhVar != null) {
                    return qzhVar.a;
                }
                return null;
            case 25:
                if (yshVar != null) {
                    return yshVar.c;
                }
                return null;
            case 26:
                if (yshVar != null) {
                    return yshVar.b;
                }
                return null;
            default:
                qp3.c();
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object W(ld8 ld8Var, nd3 nd3Var, la3 la3Var) {
        z54 z54Var;
        if (la3Var instanceof z54) {
            z54Var = (z54) la3Var;
            int i = z54Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                z54Var.x = i - Integer.MIN_VALUE;
            } else {
                z54Var = new z54(la3Var);
            }
        } else {
            z54Var = new z54(la3Var);
        }
        Object objV = z54Var.w;
        int i2 = z54Var.x;
        if (i2 == 0) {
            d26.N(objV);
            ba1 ba1Var = nd3Var.c;
            z54Var.v = ld8Var;
            z54Var.x = 1;
            objV = bf3.v(ba1Var, z54Var);
            jc3 jc3Var = jc3.q;
            if (objV == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ld8Var = z54Var.v;
            d26.N(objV);
        }
        return X(ld8Var, (String) objV);
    }

    public static final String X(ld8 ld8Var, String str) {
        ld8Var.getClass();
        if (str == null) {
            str = pp6.o(ld8Var.a);
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        upperCase.getClass();
        return upperCase;
    }

    public static List Y(lw3 lw3Var, mx3 mx3Var) {
        sm1 sm1Var;
        th9 th9Var;
        lw3Var.getClass();
        mx3Var.getClass();
        int iOrdinal = lw3Var.ordinal();
        if (iOrdinal == 0) {
            sm1Var = sm1.q;
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return null;
            }
            sm1Var = sm1.t;
        }
        int iOrdinal2 = mx3Var.ordinal();
        if (iOrdinal2 == 0) {
            th9Var = th9.q;
        } else if (iOrdinal2 == 1) {
            th9Var = th9.t;
        } else {
            if (iOrdinal2 != 2) {
                qp3.c();
                return null;
            }
            th9Var = th9.u;
        }
        return bn1.N(new ond(sm1Var, new dwg(th9Var)));
    }

    public static final String Z(uc2 uc2Var) {
        if (uc2Var instanceof ond) {
            sm1 sm1Var = ((ond) uc2Var).a;
            int i = sm1Var == null ? -1 : hpd.a[sm1Var.ordinal()];
            if (i == -1 || i == 1) {
                return "main";
            }
            if (i == 2) {
                return "progress";
            }
            if (i == 3) {
                return "search";
            }
            if (i == 4) {
                return "profile";
            }
            qp3.c();
            return null;
        }
        if (uc2Var instanceof l77) {
            return "intro";
        }
        if (uc2Var instanceof tx9) {
            return "movie_detail";
        }
        if (uc2Var instanceof owe) {
            return "show_detail";
        }
        if (uc2Var instanceof exd) {
            return "season_detail";
        }
        if (uc2Var instanceof bu9) {
            return "movie_comments";
        }
        if (uc2Var instanceof vre) {
            return "show_comments";
        }
        if (uc2Var instanceof gud) {
            return "season_comments";
        }
        if (uc2Var instanceof ot4) {
            return "episode_comments";
        }
        if (uc2Var instanceof vw7) {
            return "list_comments";
        }
        if (uc2Var instanceof qvb) {
            return "profile";
        }
        if (uc2Var instanceof pge) {
            return "settings";
        }
        if (uc2Var instanceof ekg) {
            return "sync_and_backup";
        }
        if (uc2Var instanceof g98) {
            return "local_backup_browser";
        }
        if (uc2Var instanceof q7a) {
            return "needs_attention";
        }
        if (uc2Var instanceof f6d) {
            return "reorder_actions";
        }
        if (uc2Var instanceof o7d) {
            return "reorder_progress_tabs";
        }
        if (uc2Var instanceof e7d) {
            return "reorder_profile_sections";
        }
        if (uc2Var instanceof c8d) {
            return "reorder_rating_sources";
        }
        if (uc2Var instanceof o6d) {
            return "reorder_detail_sections";
        }
        if (uc2Var instanceof d93) {
            return "content_types";
        }
        if (uc2Var instanceof qj1) {
            return "blocked_users";
        }
        if (uc2Var instanceof z5) {
            return "account_usage";
        }
        if (uc2Var instanceof ige) {
            String lowerCase = ((ige) uc2Var).a.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            return "settings_".concat(lowerCase);
        }
        if (uc2Var instanceof s3g) {
            return "spoilers_settings";
        }
        if (uc2Var instanceof hja) {
            return "notification_settings";
        }
        if (uc2Var instanceof xbg) {
            return "streaming_services";
        }
        if (uc2Var instanceof km5) {
            return "followed_people";
        }
        if (uc2Var instanceof sz7) {
            return "list_detail";
        }
        if (uc2Var instanceof lh) {
            return "add_from_lists";
        }
        if (uc2Var instanceof jfb) {
            return "person_detail";
        }
        if (uc2Var instanceof f44) {
            return "detailed_stats";
        }
        if (uc2Var instanceof sje) {
            return "share_card";
        }
        if (uc2Var instanceof ii9) {
            return "memories";
        }
        if (uc2Var instanceof mb) {
            return "achievements";
        }
        if (uc2Var instanceof oyb) {
            return "profile_see_all";
        }
        if (!(uc2Var instanceof yt6)) {
            if (uc2Var instanceof nf0) {
                return "artwork_picker";
            }
            if (uc2Var instanceof c0g) {
                return "social_list";
            }
            if (uc2Var instanceof bl5) {
                return "follow_requests";
            }
            if (uc2Var instanceof x84) {
                return "discover_calendar";
            }
            if (uc2Var instanceof w55) {
                return "favourites";
            }
            if (uc2Var instanceof vrc) {
                return "rated_media";
            }
            if (uc2Var instanceof dgg) {
                return "support";
            }
            if (uc2Var instanceof i12) {
                return "cast_crew";
            }
            if (!(uc2Var instanceof ll0)) {
                if (uc2Var instanceof uvf) {
                    return "smart_list_detail";
                }
                if (uc2Var instanceof wkd) {
                    return "saved_filter_detail";
                }
                if (uc2Var instanceof x4a) {
                    return "my_comments";
                }
                if (uc2Var instanceof xti) {
                    return "user_comments";
                }
                if (uc2Var instanceof tt7) {
                    return "liked_lists";
                }
                if (uc2Var instanceof sfa) {
                    return "notes";
                }
                if (uc2Var instanceof cs5) {
                    return "friend_activity";
                }
                qp3.c();
                return null;
            }
        }
        return null;
    }

    public static final LinearGradient a(long j, long j2, List list, List list2) {
        i0(list, list2);
        if (Build.VERSION.SDK_INT >= 29) {
            return b56.a.a(j, j2, f0(list), list2 != null ? ql2.v1(list2) : null, 0);
        }
        int iC = C(list);
        return new LinearGradient(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (4294967295L & j2)), N(iC, list), O(iC, list2, list), e77.Y(0));
    }

    public static final long a0(b1d b1dVar) {
        float f2 = b1dVar.c - b1dVar.a;
        float f3 = b1dVar.d - b1dVar.b;
        return (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L);
    }

    public static final CancellationException b(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        if (E(r6, r7, r0) == r5) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b0(defpackage.zs1 r6, defpackage.wt1 r7, defpackage.la3 r8) {
        /*
            boolean r0 = r8 instanceof defpackage.ht1
            if (r0 == 0) goto L13
            r0 = r8
            ht1 r0 = (defpackage.ht1) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            ht1 r0 = new ht1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.x
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L39
            if (r1 == r4) goto L31
            if (r1 != r3) goto L2b
            defpackage.d26.N(r8)
            goto L64
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L31:
            wt1 r7 = r0.w
            zs1 r6 = r0.v
            defpackage.d26.N(r8)
            goto L4c
        L39:
            defpackage.d26.N(r8)
            int r8 = r7.b()
            r0.v = r6
            r0.w = r7
            r0.y = r4
            java.lang.Comparable r8 = P(r6, r8, r0)
            if (r8 == r5) goto L63
        L4c:
            boolean r8 = defpackage.e77.i(r8, r7)
            if (r8 == 0) goto L67
            int r7 = r7.b()
            long r7 = (long) r7
            r0.v = r2
            r0.w = r2
            r0.y = r3
            java.lang.Object r6 = E(r6, r7, r0)
            if (r6 != r5) goto L64
        L63:
            return r5
        L64:
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L67:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v76.b0(zs1, wt1, la3):java.lang.Object");
    }

    public static final void c(rgi rgiVar, sr9 sr9Var, id5 id5Var, gt5 gt5Var, cz2 cz2Var, uu5 uu5Var, int i) {
        gt5 gt5Var2;
        znk znkVar = rgiVar.a;
        uu5Var.k0(-1877370462);
        int i2 = (i & 6) == 0 ? (uu5Var.g(rgiVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var.g(id5Var) : uu5Var.i(id5Var) ? 256 : 128;
        }
        int i3 = i2 | 3072;
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new n3((byte) 9);
                uu5Var.t0(objT);
            }
            gt5 gt5Var3 = (gt5) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = bn1.R(znkVar.q());
                uu5Var.t0(objT2);
            }
            List list = (List) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                long[] jArr = cod.a;
                objT3 = new y3a();
                uu5Var.t0(objT3);
            }
            y3a y3aVar = (y3a) objT3;
            Object value = rgiVar.c.getValue();
            if (e77.i(znkVar.q(), value)) {
                uu5Var.i0(321155112);
                if (list.size() == 1 && e77.i(list.get(0), value)) {
                    uu5Var.i0(321479744);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(321289466);
                    boolean zI = uu5Var.i(value);
                    Object objT4 = uu5Var.T();
                    if (zI || objT4 == jy1Var) {
                        objT4 = new d2(value, (byte) 10);
                        uu5Var.t0(objT4);
                    }
                    vl2.z0((gt5) objT4, list);
                    y3aVar.a();
                    uu5Var.r(false);
                }
                uu5Var.r(false);
            } else {
                uu5Var.i0(321485696);
                uu5Var.r(false);
            }
            if (y3aVar.b(value)) {
                uu5Var.i0(322297152);
                uu5Var.r(false);
            } else {
                uu5Var.i0(321546611);
                Iterator it = list.iterator();
                int i4 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i4 = -1;
                        break;
                    } else if (e77.i(gt5Var3.j(it.next()), gt5Var3.j(value))) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 == -1) {
                    list.add(value);
                } else {
                    list.set(i4, value);
                }
                y3aVar.a();
                int size = list.size();
                for (int i5 = 0; i5 < size; i5++) {
                    Object obj = list.get(i5);
                    y3aVar.m(obj, ul8.N(-934471669, new s01(rgiVar, id5Var, obj, cz2Var), uu5Var));
                }
                uu5Var.r(false);
            }
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, wa9VarC);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.t(uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(-1312707512);
            int size2 = list.size();
            for (int i6 = 0; i6 < size2; i6++) {
                Object obj2 = list.get(i6);
                uu5Var.f0(1171574969, gt5Var3.j(obj2));
                ut5 ut5Var = (ut5) y3aVar.g(obj2);
                if (ut5Var == null) {
                    uu5Var.i0(1959122128);
                } else {
                    uu5Var.i0(1171576145);
                    ut5Var.p(uu5Var, 0);
                }
                uu5Var.r(false);
                uu5Var.r(false);
            }
            uu5Var.r(false);
            uu5Var.r(true);
            gt5Var2 = gt5Var3;
        } else {
            uu5Var.b0();
            gt5Var2 = gt5Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zy2(rgiVar, sr9Var, id5Var, gt5Var2, cz2Var, i);
        }
    }

    public static final int c0(z2a z2aVar) {
        int iC;
        int i = z2aVar.b;
        int iC2 = z2aVar.c(0);
        while (z2aVar.b != 0 && z2aVar.c(0) == iC2) {
            z2aVar.g(0, z2aVar.d());
            z2aVar.e(z2aVar.b - 1);
            int i2 = z2aVar.b;
            int i3 = i2 >>> 1;
            int i4 = 0;
            while (i4 < i3) {
                int iC3 = z2aVar.c(i4);
                int i5 = (i4 + 1) << 1;
                int i6 = i5 - 1;
                int iC4 = z2aVar.c(i6);
                if (i5 < i2 && (iC = z2aVar.c(i5)) > iC4) {
                    if (iC <= iC3) {
                        break;
                    }
                    z2aVar.g(i4, iC);
                    z2aVar.g(i5, iC3);
                    i4 = i5;
                } else {
                    if (iC4 <= iC3) {
                        break;
                    }
                    z2aVar.g(i4, iC4);
                    z2aVar.g(i6, iC3);
                    i4 = i6;
                }
            }
        }
        return iC2;
    }

    public static final void d(Object obj, sr9 sr9Var, id5 id5Var, String str, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        String str2;
        uu5Var.k0(-513216493);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? uu5Var.g(obj) : uu5Var.i(obj) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? uu5Var.g(id5Var) : uu5Var.i(id5Var) ? 256 : 128;
        }
        int i5 = i2 & 8;
        if (i5 != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= uu5Var.g(str) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 16384 : 8192;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            if (i4 != 0) {
                sr9Var = pr9.q;
            }
            sr9 sr9Var3 = sr9Var;
            String str3 = i5 != 0 ? "Crossfade" : str;
            c(bki.f0(obj, str3, uu5Var, (i3 & 14) | ((i3 >> 6) & 112), 0), sr9Var3, id5Var, null, cz2Var, uu5Var, i3 & 58352);
            str2 = str3;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            str2 = str;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jh3(obj, sr9Var2, id5Var, str2, cz2Var, i, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r4v3, types: [byte[], java.io.Serializable] */
    public static final Serializable d0(zs1 zs1Var, la3 la3Var) {
        it1 it1Var;
        if (la3Var instanceof it1) {
            it1Var = (it1) la3Var;
            int i = it1Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                it1Var.w = i - Integer.MIN_VALUE;
            } else {
                it1Var = new it1(la3Var);
            }
        } else {
            it1Var = new it1(la3Var);
        }
        Object objT = it1Var.v;
        int i2 = it1Var.w;
        if (i2 == 0) {
            d26.N(objT);
            it1Var.w = 1;
            objT = T(zs1Var, it1Var);
            jc3 jc3Var = jc3.q;
            if (objT == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objT);
        }
        ep1 ep1Var = (ep1) objT;
        return ul8.L(ep1Var, (int) ep1Var.u);
    }

    public static final long e(int i) {
        if (!(i > 0)) {
            m17.a("The span value should be higher than 0");
        }
        return i;
    }

    public static final char[] e0(String str) {
        int length = str.length();
        char[] cArr = new char[length];
        for (int i = 0; i < length; i++) {
            cArr[i] = str.charAt(i);
        }
        return cArr;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0062  */
    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x0080  */
    /* JADX WARN: Code duplicated, block: B:40:0x0082  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Code duplicated, block: B:46:0x0092  */
    /* JADX WARN: Code duplicated, block: B:50:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:65:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:74:0x0105  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void f(final ml7 ml7Var, final int i, final Object[] objArr, et5 et5Var, final et5 et5Var2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        et5 et5Var3;
        et5 et5Var4;
        int i5;
        int i6;
        int i7;
        boolean z;
        final et5 et5Var5;
        f0d f0dVarW;
        jy1 jy1Var;
        boolean z2;
        Object objT;
        Object objT2;
        int i8;
        int i9;
        ml7Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-479609789);
        byte b2 = 2;
        int i10 = (i2 & 6) == 0 ? (uu5Var.g(ml7Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i4 = i;
            i10 |= uu5Var.e(i4) ? 32 : 16;
        } else {
            i4 = i;
        }
        int i11 = i3 & 8;
        if (i11 == 0) {
            if ((i2 & 3072) == 0) {
                et5Var3 = et5Var;
                i10 |= uu5Var.i(et5Var3) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                et5Var4 = et5Var2;
                if (uu5Var.i(et5Var4)) {
                    i9 = 16384;
                } else {
                    i9 = 8192;
                }
                i10 |= i9;
            } else {
                et5Var4 = et5Var2;
            }
            uu5Var.f0(-1343504300, Integer.valueOf(objArr.length));
            if (uu5Var.e(objArr.length)) {
                i5 = 256;
            } else {
                i5 = 0;
            }
            i6 = i10 | i5;
            for (Object obj : objArr) {
                if (uu5Var.i(obj)) {
                    i8 = 256;
                } else {
                    i8 = 0;
                }
                i6 |= i8;
            }
            uu5Var.r(false);
            if ((i6 & 896) == 0) {
                i6 |= 128;
            }
            if ((i6 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i6 & 1, z)) {
                jy1Var = a13.a;
                if (i11 != 0) {
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new my5((byte) 22);
                        uu5Var.t0(objT2);
                    }
                    et5Var3 = (et5) objT2;
                }
                int i12 = i6 & 14;
                z2 = i12 == 4;
                objT = uu5Var.T();
                if (z2 || objT == jy1Var) {
                    objT = new wi6(ml7Var, b2);
                    uu5Var.t0(objT);
                }
                et5 et5Var6 = et5Var3;
                i(ml7Var, objArr, i4, et5Var6, et5Var4, (et5) objT, uu5Var, i12 | ((i6 >> 3) & 112) | ((i6 << 3) & 896) | (i6 & 7168) | (i6 & 57344));
                et5Var5 = et5Var6;
            } else {
                uu5Var.b0();
                et5Var5 = et5Var3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: f88
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        v76.f(ml7Var, i, objArr, et5Var5, et5Var2, (uu5) obj2, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i10 |= 3072;
        et5Var3 = et5Var;
        if ((i2 & 24576) == 0) {
            et5Var4 = et5Var2;
            if (uu5Var.i(et5Var4)) {
                i9 = 16384;
            } else {
                i9 = 8192;
            }
            i10 |= i9;
        } else {
            et5Var4 = et5Var2;
        }
        uu5Var.f0(-1343504300, Integer.valueOf(objArr.length));
        if (uu5Var.e(objArr.length)) {
            i5 = 256;
        } else {
            i5 = 0;
        }
        i6 = i10 | i5;
        while (i7 < r11) {
            if (uu5Var.i(obj)) {
                i8 = 256;
            } else {
                i8 = 0;
            }
            i6 |= i8;
        }
        uu5Var.r(false);
        if ((i6 & 896) == 0) {
            i6 |= 128;
        }
        if ((i6 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i6 & 1, z)) {
            jy1Var = a13.a;
            if (i11 != 0) {
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = new my5((byte) 22);
                    uu5Var.t0(objT2);
                }
                et5Var3 = (et5) objT2;
            }
            int i13 = i6 & 14;
            if (i13 == 4) {
            }
            objT = uu5Var.T();
            if (z2) {
                objT = new wi6(ml7Var, b2);
                uu5Var.t0(objT);
            } else {
                objT = new wi6(ml7Var, b2);
                uu5Var.t0(objT);
            }
            et5 et5Var7 = et5Var3;
            i(ml7Var, objArr, i4, et5Var7, et5Var4, (et5) objT, uu5Var, i13 | ((i6 >> 3) & 112) | ((i6 << 3) & 896) | (i6 & 7168) | (i6 & 57344));
            et5Var5 = et5Var7;
        } else {
            uu5Var.b0();
            et5Var5 = et5Var3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: f88
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    v76.f(ml7Var, i, objArr, et5Var5, et5Var2, (uu5) obj2, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final long[] f0(List list) {
        int size = list.size();
        long[] jArr = new long[size];
        for (int i = 0; i < size; i++) {
            jArr[i] = s06.u0(((wl2) list.get(i)).a);
        }
        return jArr;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Code duplicated, block: B:33:0x005d  */
    /* JADX WARN: Code duplicated, block: B:35:0x0061  */
    /* JADX WARN: Code duplicated, block: B:38:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:44:0x0088  */
    /* JADX WARN: Code duplicated, block: B:45:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0096  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102  */
    /* JADX WARN: Code duplicated, block: B:79:? A[RETURN, SYNTHETIC] */
    public static final void g(final do7 do7Var, final int i, final Object[] objArr, et5 et5Var, final et5 et5Var2, uu5 uu5Var, final int i2, final int i3) {
        et5 et5Var3;
        et5 et5Var4;
        int i4;
        int i5;
        int i6;
        boolean z;
        final et5 et5Var5;
        f0d f0dVarW;
        jy1 jy1Var;
        et5 et5Var6;
        boolean z2;
        Object objT;
        Object objT2;
        int i7;
        int i8;
        do7Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1471197717);
        int i9 = (i2 & 6) == 0 ? (uu5Var.g(do7Var) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i9 |= uu5Var.e(i) ? 32 : 16;
        }
        int i10 = i3 & 8;
        if (i10 == 0) {
            if ((i2 & 3072) == 0) {
                et5Var3 = et5Var;
                i9 |= uu5Var.i(et5Var3) ? 2048 : 1024;
            }
            if ((i2 & 24576) == 0) {
                et5Var4 = et5Var2;
                if (uu5Var.i(et5Var4)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i9 |= i8;
            } else {
                et5Var4 = et5Var2;
            }
            uu5Var.f0(-776763396, Integer.valueOf(objArr.length));
            if (uu5Var.e(objArr.length)) {
                i4 = 256;
            } else {
                i4 = 0;
            }
            i5 = i9 | i4;
            for (Object obj : objArr) {
                if (uu5Var.i(obj)) {
                    i7 = 256;
                } else {
                    i7 = 0;
                }
                i5 |= i7;
            }
            uu5Var.r(false);
            if ((i5 & 896) == 0) {
                i5 |= 128;
            }
            if ((i5 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i5 & 1, z)) {
                jy1Var = a13.a;
                if (i10 != 0) {
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new n08((byte) 12);
                        uu5Var.t0(objT2);
                    }
                    et5Var6 = (et5) objT2;
                } else {
                    et5Var6 = et5Var3;
                }
                int i11 = i5 & 14;
                z2 = i11 == 4;
                objT = uu5Var.T();
                if (z2 || objT == jy1Var) {
                    objT = new i52(do7Var, (byte) 7);
                    uu5Var.t0(objT);
                }
                i(do7Var, objArr, i, et5Var6, et5Var4, (et5) objT, uu5Var, i11 | ((i5 >> 3) & 112) | ((i5 << 3) & 896) | (i5 & 7168) | (i5 & 57344));
                et5Var5 = et5Var6;
            } else {
                uu5Var.b0();
                et5Var5 = et5Var3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: e88
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        v76.g(do7Var, i, objArr, et5Var5, et5Var2, (uu5) obj2, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i9 |= 3072;
        et5Var3 = et5Var;
        if ((i2 & 24576) == 0) {
            et5Var4 = et5Var2;
            if (uu5Var.i(et5Var4)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i9 |= i8;
        } else {
            et5Var4 = et5Var2;
        }
        uu5Var.f0(-776763396, Integer.valueOf(objArr.length));
        if (uu5Var.e(objArr.length)) {
            i4 = 256;
        } else {
            i4 = 0;
        }
        i5 = i9 | i4;
        while (i6 < r9) {
            if (uu5Var.i(obj)) {
                i7 = 256;
            } else {
                i7 = 0;
            }
            i5 |= i7;
        }
        uu5Var.r(false);
        if ((i5 & 896) == 0) {
            i5 |= 128;
        }
        if ((i5 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i5 & 1, z)) {
            jy1Var = a13.a;
            if (i10 != 0) {
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = new n08((byte) 12);
                    uu5Var.t0(objT2);
                }
                et5Var6 = (et5) objT2;
            } else {
                et5Var6 = et5Var3;
            }
            int i12 = i5 & 14;
            if (i12 == 4) {
            }
            objT = uu5Var.T();
            if (z2) {
                objT = new i52(do7Var, (byte) 7);
                uu5Var.t0(objT);
            } else {
                objT = new i52(do7Var, (byte) 7);
                uu5Var.t0(objT);
            }
            i(do7Var, objArr, i, et5Var6, et5Var4, (et5) objT, uu5Var, i12 | ((i5 >> 3) & 112) | ((i5 << 3) & 896) | (i5 & 7168) | (i5 & 57344));
            et5Var5 = et5Var6;
        } else {
            uu5Var.b0();
            et5Var5 = et5Var3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: e88
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    v76.g(do7Var, i, objArr, et5Var5, et5Var2, (uu5) obj2, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final double g0(long j) {
        return ((j >>> 11) * 2048.0d) + (j & 2047);
    }

    public static final void h(fp7 fp7Var, Object[] objArr, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        et5 et5Var3;
        fp7Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-223619045);
        byte b2 = 2;
        int i2 = i | (uu5Var.g(fp7Var) ? 4 : 2) | 3072 | (uu5Var.i(et5Var2) ? 16384 : 8192);
        uu5Var.f0(-149534900, Integer.valueOf(objArr.length));
        int i3 = i2 | (uu5Var.e(objArr.length) ? 256 : 0);
        for (Object obj : objArr) {
            i3 |= uu5Var.i(obj) ? 256 : 0;
        }
        uu5Var.r(false);
        if ((i3 & 896) == 0) {
            i3 |= 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new n08((byte) 12);
                uu5Var.t0(objT);
            }
            et5 et5Var4 = (et5) objT;
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objT2 = uu5Var.T();
            if (z || objT2 == jy1Var) {
                objT2 = new ro7(fp7Var, b2);
                uu5Var.t0(objT2);
            }
            i(fp7Var, objArr, 6, et5Var4, et5Var2, (et5) objT2, uu5Var, i4 | ((i3 >> 3) & 112) | 3456 | (i3 & 57344));
            et5Var3 = et5Var4;
        } else {
            uu5Var.b0();
            et5Var3 = et5Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 7, i, (Object) fp7Var, (Object) objArr, (Object) et5Var3, (Object) et5Var2);
        }
    }

    public static final void h0(a30 a30Var, c30 c30Var) {
        c30Var.t.setValue(a30Var.e.getValue());
        j30 j30Var = c30Var.u;
        j30 j30Var2 = a30Var.f;
        int iB = j30Var.b();
        for (int i = 0; i < iB; i++) {
            j30Var.e(i, j30Var2.a(i));
        }
        c30Var.w = a30Var.h;
        c30Var.v = a30Var.g;
        c30Var.x = ((Boolean) a30Var.i.getValue()).booleanValue();
    }

    public static final void i(yqd yqdVar, Object[] objArr, int i, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(2010792612);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.i(yqdVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(objArr) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.e(i) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.i(et5Var2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var.i(et5Var3) ? 131072 : 65536;
        }
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            e4a e4aVarN = tl8.N(et5Var, uu5Var);
            e4a e4aVarN2 = tl8.N(et5Var2, uu5Var);
            q6b q6bVar = new q6b(2);
            q6bVar.a(yqdVar);
            q6bVar.b(objArr);
            ArrayList arrayList = q6bVar.a;
            Object[] array = arrayList.toArray(new Object[arrayList.size()]);
            boolean zG = ((458752 & i3) == 131072) | ((i3 & 896) == 256) | uu5Var.g(e4aVarN) | uu5Var.g(e4aVarN2);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                Object bc2Var = new bc2(et5Var3, i, e4aVarN, e4aVarN2, null);
                uu5Var.t0(bc2Var);
                objT = bc2Var;
            }
            jn4.l(array, (ut5) objT, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jh3(yqdVar, objArr, i, et5Var, et5Var2, et5Var3, i2);
        }
    }

    public static final void i0(List list, List list2) {
        if (list2 == null) {
            if (list.size() < 2) {
                ds.i("colors must have length of at least 2 if colorStops is omitted.");
            }
        } else {
            if (list.size() == list2.size()) {
                return;
            }
            ds.i("colors and colorStops arguments must have equal length.");
        }
    }

    public static final c3a j() {
        return new c3a();
    }

    public static final void j0(int i, int i2) {
        if (!(i > 0 && i2 > 0)) {
            m17.a("both minLines " + i + " and maxLines " + i2 + " must be greater than zero");
        }
        if (i <= i2) {
            return;
        }
        m17.a("minLines " + i + " must be less than or equal to maxLines " + i2);
    }

    /* JADX WARN: Code duplicated, block: B:115:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:213:0x051b A[PHI: r8
      0x051b: PHI (r8v19 ut5) = (r8v15 ut5), (r8v20 ut5) binds: [B:212:0x0519, B:208:0x0512] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:217:0x0531  */
    /* JADX WARN: Code duplicated, block: B:220:0x053a  */
    /* JADX WARN: Code duplicated, block: B:223:0x0540 A[PHI: r10
      0x0540: PHI (r10v32 gt5) = (r10v28 gt5), (r10v33 gt5) binds: [B:222:0x053e, B:218:0x0537] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:224:0x0543  */
    /* JADX WARN: Code duplicated, block: B:227:0x054d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0556  */
    /* JADX WARN: Code duplicated, block: B:233:0x055c  */
    /* JADX WARN: Code duplicated, block: B:236:0x0566 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:238:0x0571  */
    /* JADX WARN: Code duplicated, block: B:241:0x05a4  */
    /* JADX WARN: Code duplicated, block: B:244:0x05a9  */
    /* JADX WARN: Code duplicated, block: B:248:0x05bc  */
    /* JADX WARN: Code duplicated, block: B:251:0x05fb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:253:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:256:0x0629  */
    /* JADX WARN: Code duplicated, block: B:258:0x062f  */
    /* JADX WARN: Code duplicated, block: B:260:0x063f  */
    /* JADX WARN: Code duplicated, block: B:261:0x0642  */
    /* JADX WARN: Code duplicated, block: B:264:0x064f  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v48, types: [java.lang.Object, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v49 */
    /* JADX WARN: Type inference failed for: r9v2, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v79, types: [uu5] */
    /* JADX WARN: Type inference failed for: r9v89 */
    /* JADX WARN: Type inference failed for: r9v90 */
    public static final void k(lod lodVar, n6a n6aVar, sr9 sr9Var, rg1 rg1Var, gt5 gt5Var, gt5 gt5Var2, ut5 ut5Var, uu5 uu5Var, int i) {
        ?? r9;
        float fA;
        int iB;
        boolean z;
        Object next;
        float f2;
        Float fValueOf;
        float fFloatValue;
        Float fValueOf2;
        int i2;
        ja3 ja3Var;
        fsf fsfVar;
        final qgi qgiVar;
        boolean z2;
        ut5 ut5Var2;
        boolean z3;
        gt5 gt5Var3;
        boolean z4;
        gt5 gt5Var4;
        boolean z5;
        Object objT;
        boolean zG;
        Object objT2;
        jy1 jy1Var;
        Object objT3;
        ?? r10;
        boolean zG2;
        Object objT4;
        ?? r7;
        w2 w2Var;
        int size;
        ds7 ds7Var;
        uu5Var.k0(-303833701);
        int i3 = (i & 6) == 0 ? (uu5Var.g(lodVar) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(n6aVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.g(rg1Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(null) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i3 |= uu5Var.i(gt5Var2) ? 1048576 : 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 8388608 : 4194304;
        }
        boolean z6 = true;
        if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            fsf fsfVar2 = lodVar.c;
            ArrayList arrayList = lodVar.a;
            Object objT5 = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            if (objT5 == jy1Var2) {
                objT5 = new o5e(fsfVar2);
                uu5Var.t0(objT5);
            }
            o5e o5eVar = (o5e) objT5;
            int i4 = i3;
            qgi qgiVarV = bki.V(o5eVar, "scene", uu5Var, 56, 0);
            fsf fsfVar3 = (fsf) ql2.T0(lodVar.d);
            q6a q6aVar = (q6a) n6aVar.a.getValue();
            boolean z7 = q6aVar instanceof p6a;
            boolean z8 = z7 && fsfVar3 != null;
            boolean z9 = q6aVar instanceof o6a;
            if (z9) {
                fA = 0.0f;
            } else {
                if (z7 == 0) {
                    qp3.c();
                    return;
                }
                fA = ((p6a) q6aVar).a.a();
            }
            if (z9) {
                iB = 2;
            } else {
                if (!z7) {
                    qp3.c();
                    return;
                }
                iB = ((p6a) q6aVar).a.b();
            }
            Object objT6 = uu5Var.T();
            if (objT6 == jy1Var2) {
                ArrayList arrayList2 = new ArrayList(rl2.t0(arrayList, 10));
                int i5 = 0;
                for (int size2 = arrayList.size(); i5 < size2; size2 = size2) {
                    Object obj = arrayList.get(i5);
                    i5++;
                    arrayList2.add(((v5a) obj).b);
                }
                objT6 = tl8.B(arrayList2);
                uu5Var.t0(objT6);
            }
            e4a e4aVar = (e4a) objT6;
            boolean zG3 = uu5Var.g(arrayList);
            Object objT7 = uu5Var.T();
            if (zG3 || objT7 == jy1Var2) {
                List list = (List) e4aVar.getValue();
                ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList, 10));
                int i6 = 0;
                for (int size3 = arrayList.size(); i6 < size3; size3 = size3) {
                    Object obj2 = arrayList.get(i6);
                    i6++;
                    arrayList3.add(((v5a) obj2).b);
                }
                if (!e77.i(ql2.K0(list), ql2.K0(arrayList3)) || arrayList3.size() > list.size()) {
                    z = false;
                } else {
                    Iterator it = bn1.E(arrayList3).iterator();
                    while (true) {
                        t47 t47Var = (t47) it;
                        if (!t47Var.u) {
                            next = null;
                            break;
                        }
                        next = t47Var.next();
                        int iIntValue = ((Number) next).intValue();
                        Iterator it2 = it;
                        if (!e77.i(arrayList3.get(iIntValue), list.get(iIntValue))) {
                            break;
                        } else {
                            it = it2;
                        }
                    }
                    if (((Integer) next) != null || arrayList3.size() == list.size()) {
                        z = false;
                    } else {
                        z = true;
                    }
                }
                e4aVar.setValue(arrayList3);
                objT7 = Boolean.valueOf(z);
                uu5Var.t0(objT7);
            }
            final boolean zBooleanValue = ((Boolean) objT7).booleanValue();
            Object objT8 = uu5Var.T();
            if (objT8 == jy1Var2) {
                objT8 = new mzf();
                uu5Var.t0(objT8);
            }
            mzf mzfVar = (mzf) objT8;
            Object objT9 = uu5Var.T();
            if (objT9 == jy1Var2) {
                int i7 = pka.a;
                objT9 = new k3a(6);
                uu5Var.t0(objT9);
            }
            k3a k3aVar = (k3a) objT9;
            znk znkVar = qgiVarV.a;
            f4b f4bVar = qgiVarV.c;
            e10 e10Var = new e10((fsf) znkVar.q());
            e10 e10Var2 = new e10((fsf) f4bVar.getValue());
            int iB2 = k3aVar.b(e10Var);
            if (iB2 >= 0) {
                f2 = k3aVar.c[iB2];
            } else {
                k3aVar.e(e10Var, 0.0f);
                f2 = 0.0f;
            }
            if (k3aVar.b(e10Var2) >= 0) {
                fFloatValue = k3aVar.c(e10Var2);
                f2 = f2;
            } else if (zBooleanValue || z8) {
                f2 = f2;
                Object it3 = mzfVar.u.iterator();
                b2 b2Var = (b2) it3;
                if (b2Var.hasNext()) {
                    u5g u5gVar = (u5g) it3;
                    float fC = k3aVar.c((e10) u5gVar.next());
                    while (b2Var.hasNext()) {
                        fC = Math.min(fC, k3aVar.c((e10) u5gVar.next()));
                        b2Var = b2Var;
                    }
                    fValueOf = Float.valueOf(fC);
                } else {
                    fValueOf = null;
                }
                fFloatValue = (fValueOf != null ? fValueOf.floatValue() : f2) - 1.0f;
            } else {
                Object it4 = mzfVar.u.iterator();
                b2 b2Var2 = (b2) it4;
                if (b2Var2.hasNext()) {
                    u5g u5gVar2 = (u5g) it4;
                    float fC2 = k3aVar.c((e10) u5gVar2.next());
                    while (b2Var2.hasNext()) {
                        fC2 = Math.max(fC2, k3aVar.c((e10) u5gVar2.next()));
                        u5gVar2 = u5gVar2;
                    }
                    fValueOf2 = Float.valueOf(fC2);
                } else {
                    fValueOf2 = null;
                }
                fFloatValue = (fValueOf2 != null ? fValueOf2.floatValue() : f2) + 1.0f;
            }
            float f3 = fFloatValue;
            mzfVar.put(e10Var2, f4bVar.getValue());
            yyf yyfVar = mzfVar.t;
            k3aVar.e(e10Var2, f3);
            ArrayList arrayList4 = lodVar.b;
            Object objT10 = uu5Var.T();
            if (objT10 == jy1Var2) {
                objT10 = new kzf();
                uu5Var.t0(objT10);
            }
            final kzf kzfVar = (kzf) objT10;
            boolean zI = uu5Var.i(arrayList4);
            Object objT11 = uu5Var.T();
            if (zI || objT11 == jy1Var2) {
                objT11 = new vi((byte) 13, null, arrayList4, kzfVar);
                uu5Var.t0(objT11);
            }
            jn4.h((ut5) objT11, uu5Var, arrayList4);
            List listY1 = ql2.y1(yyfVar);
            kzfVar.getClass();
            boolean zG4 = uu5Var.g(listY1) | uu5Var.g(tl8.q(kzfVar).c) | uu5Var.g(k3aVar.toString()) | uu5Var.g((fsf) f4bVar.getValue());
            Object objT12 = uu5Var.T();
            if (zG4 || objT12 == jy1Var2) {
                zi8 zi8Var = new zi8();
                ArrayList arrayList5 = new ArrayList();
                List listN1 = ql2.n1(yyfVar, new s7(k3aVar, (byte) 18));
                ArrayList arrayList6 = new ArrayList(rl2.t0(listN1, 10));
                Iterator it5 = listN1.iterator();
                while (it5.hasNext()) {
                    arrayList6.add((fsf) ((Map.Entry) it5.next()).getValue());
                }
                int size4 = arrayList6.size();
                int i8 = 0;
                while (i8 < size4) {
                    Object obj3 = arrayList6.get(i8);
                    i8++;
                    int i9 = size4;
                    fsf fsfVar4 = (fsf) obj3;
                    if (!arrayList5.contains(fsfVar4)) {
                        arrayList5.add(fsfVar4);
                    }
                    size4 = i9;
                }
                boolean zI2 = e77.i(f4bVar.getValue(), ql2.K0(arrayList5));
                List listF1 = ql2.f1(kzfVar, arrayList5);
                if (!zI2) {
                    listF1 = ql2.j1(listF1);
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                int size5 = listF1.size();
                int i10 = 0;
                while (i10 < size5) {
                    List list2 = listF1;
                    fsf fsfVar5 = (fsf) listF1.get(i10);
                    int i11 = size5;
                    int i12 = i10;
                    zi8Var.put(new e10(fsfVar5), ql2.C1(linkedHashSet));
                    List list3 = fsfVar5.d;
                    ArrayList arrayList7 = new ArrayList(list3.size());
                    int size6 = list3.size();
                    zi8 zi8Var2 = zi8Var;
                    for (int i13 = 0; i13 < size6; i13++) {
                        arrayList7.add(((v5a) list3.get(i13)).b);
                    }
                    linkedHashSet.addAll(arrayList7);
                    i10 = i12 + 1;
                    size5 = i11;
                    listF1 = list2;
                    zi8Var = zi8Var2;
                }
                objT12 = zi8Var.b();
                uu5Var.t0(objT12);
            }
            final Map map = (Map) objT12;
            fsf fsfVar6 = f2 >= f3 ? (fsf) qgiVarV.a.q() : (fsf) f4bVar.getValue();
            if (z8) {
                uu5Var.i0(-2006433369);
                Float fValueOf3 = Float.valueOf(fA);
                boolean zI3 = uu5Var.i(o5eVar) | uu5Var.d(fA) | uu5Var.g(fsfVar3);
                Object objT13 = uu5Var.T();
                if (zI3 || objT13 == jy1Var2) {
                    float f4 = fA;
                    i2 = 131072;
                    ja3Var = null;
                    ya1 ya1Var = new ya1(o5eVar, f4, fsfVar3, ja3Var, (byte) 2);
                    uu5Var.t0(ya1Var);
                    objT13 = ya1Var;
                } else {
                    i2 = 131072;
                    ja3Var = null;
                }
                jn4.i(fsfVar3, fValueOf3, (ut5) objT13, uu5Var);
                z2 = false;
                uu5Var.r(false);
                qgiVar = qgiVarV;
            } else {
                i2 = 131072;
                ja3Var = null;
                uu5Var.i0(-2006176968);
                boolean zI4 = uu5Var.i(o5eVar) | uu5Var.g(fsfVar2) | uu5Var.g(qgiVarV);
                Object objT14 = uu5Var.T();
                if (zI4 || objT14 == jy1Var2) {
                    ji5 ji5Var = new ji5((Object) o5eVar, (Object) fsfVar2, (Object) qgiVarV, ja3Var, (byte) 3);
                    fsfVar = fsfVar2;
                    qgiVar = qgiVarV;
                    uu5Var.t0(ji5Var);
                    objT14 = ji5Var;
                } else {
                    qgiVar = qgiVarV;
                    fsfVar = fsfVar2;
                }
                jn4.h((ut5) objT14, uu5Var, fsfVar);
                z2 = false;
                uu5Var.r(false);
            }
            boolean zH = uu5Var.h(z8) | uu5Var.g(fsfVar6) | uu5Var.e(iB);
            if (((i4 & 29360128) ^ 12582912) > 8388608) {
                ut5Var2 = ut5Var;
                if (uu5Var.g(ut5Var2)) {
                    z3 = true;
                }
                boolean zH2 = zH | z3 | uu5Var.h(zBooleanValue);
                if (((i4 & 3670016) ^ 1572864) > 1048576) {
                    gt5Var3 = gt5Var2;
                    if (!uu5Var.g(gt5Var3)) {
                        z4 = true;
                    }
                    boolean z10 = zH2 | z4;
                    if (((i4 & 458752) ^ 196608) > i2) {
                        gt5Var4 = gt5Var;
                        if (!uu5Var.g(gt5Var4)) {
                        }
                        z5 = z10 | z6;
                        objT = uu5Var.T();
                        if (z5 || objT == jy1Var2) {
                            final boolean z11 = z8;
                            final fsf fsfVar7 = fsfVar6;
                            final ut5 ut5Var3 = ut5Var2;
                            final gt5 gt5Var5 = gt5Var3;
                            final gt5 gt5Var6 = gt5Var4;
                            final int i14 = iB;
                            gt5 gt5Var7 = new gt5() { // from class: o5a
                                @Override // defpackage.gt5
                                public final Object j(Object obj4) {
                                    j83 j83Var;
                                    Map map2;
                                    j83 j83Var2;
                                    Map map3;
                                    j83 j83Var3;
                                    Map map4;
                                    n00 n00Var = (n00) obj4;
                                    Map map5 = np4.q;
                                    boolean z12 = z11;
                                    fsf fsfVar8 = fsfVar7;
                                    if (z12) {
                                        fsfVar8.getClass();
                                        v5a v5aVar = (v5a) ql2.T0(fsfVar8.d);
                                        if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                            map5 = map4;
                                        }
                                        Object obj5 = map5.get(pp6.G.toString());
                                        if (obj5 == null) {
                                            obj5 = null;
                                        }
                                        ut5 ut5Var4 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                        int i15 = i14;
                                        return (ut5Var4 == null || (j83Var3 = (j83) ut5Var4.p(n00Var, Integer.valueOf(i15))) == null) ? (j83) ut5Var3.p(n00Var, Integer.valueOf(i15)) : j83Var3;
                                    }
                                    if (zBooleanValue) {
                                        ya6 ya6Var = ya6.E;
                                        fsfVar8.getClass();
                                        v5a v5aVar2 = (v5a) ql2.T0(fsfVar8.d);
                                        if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                            map5 = map3;
                                        }
                                        Object obj6 = map5.get(ya6Var.toString());
                                        if (obj6 == null) {
                                            obj6 = null;
                                        }
                                        gt5 gt5Var8 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                        return (gt5Var8 == null || (j83Var2 = (j83) gt5Var8.j(n00Var)) == null) ? (j83) gt5Var5.j(n00Var) : j83Var2;
                                    }
                                    xe8 xe8Var = xe8.T;
                                    fsfVar8.getClass();
                                    v5a v5aVar3 = (v5a) ql2.T0(fsfVar8.d);
                                    if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                        map5 = map2;
                                    }
                                    Object obj7 = map5.get(xe8Var.toString());
                                    if (obj7 == null) {
                                        obj7 = null;
                                    }
                                    gt5 gt5Var9 = bki.K(1, obj7) ? (gt5) obj7 : null;
                                    return (gt5Var9 == null || (j83Var = (j83) gt5Var9.j(n00Var)) == null) ? (j83) gt5Var6.j(n00Var) : j83Var;
                                }
                            };
                            uu5Var.t0(gt5Var7);
                            objT = gt5Var7;
                        }
                        gt5 gt5Var8 = (gt5) objT;
                        final o1d o1dVar = new o1d();
                        zG = uu5Var.g(gt5Var8) | uu5Var.d(r26) | uu5Var.i(ja3Var);
                        objT2 = uu5Var.T();
                        if (zG) {
                            jy1Var = jy1Var2;
                        } else {
                            jy1Var = jy1Var2;
                            if (objT2 == jy1Var) {
                            }
                            gt5 gt5Var9 = (gt5) objT2;
                            objT3 = uu5Var.T();
                            if (objT3 == jy1Var) {
                                objT3 = new mn6((byte) 27);
                                uu5Var.t0(objT3);
                            }
                            r10 = uu5Var;
                            jy1 jy1Var3 = jy1Var;
                            rn3.a(qgiVar, sr9Var, gt5Var9, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                                @Override // defpackage.wt5
                                public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                                    Object obj8 = (m00) obj4;
                                    fsf fsfVar8 = (fsf) obj5;
                                    uu5 uu5Var2 = (uu5) obj6;
                                    ((Integer) obj7).getClass();
                                    qgi qgiVar2 = qgiVar;
                                    e03 e03VarU = bn1.U((e77.i(qgiVar2.a.q(), qgiVar2.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                                    Object objT15 = uu5Var2.T();
                                    if (objT15 == a13.a) {
                                        uu5Var2.t0(obj8);
                                    } else {
                                        obj8 = objT15;
                                    }
                                    o1d o1dVar2 = o1dVar;
                                    o1dVar2.q = (m00) obj8;
                                    ggc ggcVarA = ua8.a.a(e03VarU);
                                    zk4 zk4Var = rb8.a;
                                    Object obj9 = o1dVar2.q;
                                    if (obj9 != null) {
                                        ick.d(new ggc[]{ggcVarA, zk4Var.a((m00) obj9), noe.a.a(fsfVar8), kod.a.a(jk8.R(new e10(fsfVar8), map))}, ul8.N(-1734941436, new om5(fsfVar8, (byte) 11), uu5Var2), uu5Var2, 56);
                                        return woi.a;
                                    }
                                    e77.X("animatedContentScope");
                                    throw null;
                                }
                            }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                            zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                            objT4 = r10.T();
                            if (!zG2 || objT4 == jy1Var3) {
                                qgi qgiVar2 = qgiVar;
                                ja3 ja3Var2 = ja3Var;
                                oy0 oy0Var = new oy0((Object) qgiVar2, (Object) mzfVar, (Object) k3aVar, ja3Var2, (byte) 17);
                                qgiVar = qgiVar2;
                                r7 = ja3Var2;
                                r10.t0(oy0Var);
                                objT4 = oy0Var;
                            } else {
                                r7 = ja3Var;
                            }
                            jn4.h((ut5) objT4, r10, qgiVar);
                            w2Var = tl8.q(kzfVar).c;
                            size = w2Var.size() - 1;
                            r9 = r10;
                            if (size >= 0) {
                                if (w2Var.get(size) == null) {
                                    w46.o();
                                    return;
                                }
                                r10.f0(43486632, r7);
                                if (e77.i(ql2.M0(arrayList4), r7)) {
                                    ds7Var = ds7.w;
                                } else {
                                    ds7Var = ds7.v;
                                }
                                bn1.U(ds7Var, r10);
                                ua8.a.getClass();
                                zk4 zk4Var = kod.a;
                                throw r7;
                            }
                        }
                        objT2 = new p5a(gt5Var8, f3, (byte) 0);
                        uu5Var.t0(objT2);
                        gt5 gt5Var10 = (gt5) objT2;
                        objT3 = uu5Var.T();
                        if (objT3 == jy1Var) {
                            objT3 = new mn6((byte) 27);
                            uu5Var.t0(objT3);
                        }
                        r10 = uu5Var;
                        jy1 jy1Var4 = jy1Var;
                        rn3.a(qgiVar, sr9Var, gt5Var10, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                            @Override // defpackage.wt5
                            public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                                Object obj8 = (m00) obj4;
                                fsf fsfVar8 = (fsf) obj5;
                                uu5 uu5Var2 = (uu5) obj6;
                                ((Integer) obj7).getClass();
                                qgi qgiVar3 = qgiVar;
                                e03 e03VarU = bn1.U((e77.i(qgiVar3.a.q(), qgiVar3.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                                Object objT15 = uu5Var2.T();
                                if (objT15 == a13.a) {
                                    uu5Var2.t0(obj8);
                                } else {
                                    obj8 = objT15;
                                }
                                o1d o1dVar2 = o1dVar;
                                o1dVar2.q = (m00) obj8;
                                ggc ggcVarA = ua8.a.a(e03VarU);
                                zk4 zk4Var2 = rb8.a;
                                Object obj9 = o1dVar2.q;
                                if (obj9 != null) {
                                    ick.d(new ggc[]{ggcVarA, zk4Var2.a((m00) obj9), noe.a.a(fsfVar8), kod.a.a(jk8.R(new e10(fsfVar8), map))}, ul8.N(-1734941436, new om5(fsfVar8, (byte) 11), uu5Var2), uu5Var2, 56);
                                    return woi.a;
                                }
                                e77.X("animatedContentScope");
                                throw null;
                            }
                        }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                        zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                        objT4 = r10.T();
                        if (zG2) {
                            qgi qgiVar3 = qgiVar;
                            ja3 ja3Var3 = ja3Var;
                            oy0 oy0Var2 = new oy0((Object) qgiVar3, (Object) mzfVar, (Object) k3aVar, ja3Var3, (byte) 17);
                            qgiVar = qgiVar3;
                            r7 = ja3Var3;
                            r10.t0(oy0Var2);
                            objT4 = oy0Var2;
                        } else {
                            qgi qgiVar4 = qgiVar;
                            ja3 ja3Var4 = ja3Var;
                            oy0 oy0Var3 = new oy0((Object) qgiVar4, (Object) mzfVar, (Object) k3aVar, ja3Var4, (byte) 17);
                            qgiVar = qgiVar4;
                            r7 = ja3Var4;
                            r10.t0(oy0Var3);
                            objT4 = oy0Var3;
                        }
                        jn4.h((ut5) objT4, r10, qgiVar);
                        w2Var = tl8.q(kzfVar).c;
                        size = w2Var.size() - 1;
                        r9 = r10;
                        if (size >= 0) {
                            if (w2Var.get(size) == null) {
                                w46.o();
                                return;
                            }
                            r10.f0(43486632, r7);
                            if (e77.i(ql2.M0(arrayList4), r7)) {
                                ds7Var = ds7.w;
                            } else {
                                ds7Var = ds7.v;
                            }
                            bn1.U(ds7Var, r10);
                            ua8.a.getClass();
                            zk4 zk4Var2 = kod.a;
                            throw r7;
                        }
                    } else {
                        gt5Var4 = gt5Var;
                    }
                    if ((i4 & 196608) != i2) {
                        z6 = false;
                    }
                    z5 = z10 | z6;
                    objT = uu5Var.T();
                    if (z5) {
                        final boolean z12 = z8;
                        final fsf fsfVar8 = fsfVar6;
                        final ut5 ut5Var4 = ut5Var2;
                        final gt5 gt5Var11 = gt5Var3;
                        final gt5 gt5Var12 = gt5Var4;
                        final int i15 = iB;
                        gt5 gt5Var13 = new gt5() { // from class: o5a
                            @Override // defpackage.gt5
                            public final Object j(Object obj4) {
                                j83 j83Var;
                                Map map2;
                                j83 j83Var2;
                                Map map3;
                                j83 j83Var3;
                                Map map4;
                                n00 n00Var = (n00) obj4;
                                Map map5 = np4.q;
                                boolean z13 = z12;
                                fsf fsfVar9 = fsfVar8;
                                if (z13) {
                                    fsfVar9.getClass();
                                    v5a v5aVar = (v5a) ql2.T0(fsfVar9.d);
                                    if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                        map5 = map4;
                                    }
                                    Object obj5 = map5.get(pp6.G.toString());
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    ut5 ut5Var5 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                    int i16 = i15;
                                    return (ut5Var5 == null || (j83Var3 = (j83) ut5Var5.p(n00Var, Integer.valueOf(i16))) == null) ? (j83) ut5Var4.p(n00Var, Integer.valueOf(i16)) : j83Var3;
                                }
                                if (zBooleanValue) {
                                    ya6 ya6Var = ya6.E;
                                    fsfVar9.getClass();
                                    v5a v5aVar2 = (v5a) ql2.T0(fsfVar9.d);
                                    if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                        map5 = map3;
                                    }
                                    Object obj6 = map5.get(ya6Var.toString());
                                    if (obj6 == null) {
                                        obj6 = null;
                                    }
                                    gt5 gt5Var14 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                    return (gt5Var14 == null || (j83Var2 = (j83) gt5Var14.j(n00Var)) == null) ? (j83) gt5Var11.j(n00Var) : j83Var2;
                                }
                                xe8 xe8Var = xe8.T;
                                fsfVar9.getClass();
                                v5a v5aVar3 = (v5a) ql2.T0(fsfVar9.d);
                                if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                    map5 = map2;
                                }
                                Object obj7 = map5.get(xe8Var.toString());
                                if (obj7 == null) {
                                    obj7 = null;
                                }
                                gt5 gt5Var15 = bki.K(1, obj7) ? (gt5) obj7 : null;
                                return (gt5Var15 == null || (j83Var = (j83) gt5Var15.j(n00Var)) == null) ? (j83) gt5Var12.j(n00Var) : j83Var;
                            }
                        };
                        uu5Var.t0(gt5Var13);
                        objT = gt5Var13;
                    } else {
                        final boolean z13 = z8;
                        final fsf fsfVar9 = fsfVar6;
                        final ut5 ut5Var5 = ut5Var2;
                        final gt5 gt5Var14 = gt5Var3;
                        final gt5 gt5Var15 = gt5Var4;
                        final int i16 = iB;
                        gt5 gt5Var16 = new gt5() { // from class: o5a
                            @Override // defpackage.gt5
                            public final Object j(Object obj4) {
                                j83 j83Var;
                                Map map2;
                                j83 j83Var2;
                                Map map3;
                                j83 j83Var3;
                                Map map4;
                                n00 n00Var = (n00) obj4;
                                Map map5 = np4.q;
                                boolean z14 = z13;
                                fsf fsfVar10 = fsfVar9;
                                if (z14) {
                                    fsfVar10.getClass();
                                    v5a v5aVar = (v5a) ql2.T0(fsfVar10.d);
                                    if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                        map5 = map4;
                                    }
                                    Object obj5 = map5.get(pp6.G.toString());
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    ut5 ut5Var6 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                    int i17 = i16;
                                    return (ut5Var6 == null || (j83Var3 = (j83) ut5Var6.p(n00Var, Integer.valueOf(i17))) == null) ? (j83) ut5Var5.p(n00Var, Integer.valueOf(i17)) : j83Var3;
                                }
                                if (zBooleanValue) {
                                    ya6 ya6Var = ya6.E;
                                    fsfVar10.getClass();
                                    v5a v5aVar2 = (v5a) ql2.T0(fsfVar10.d);
                                    if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                        map5 = map3;
                                    }
                                    Object obj6 = map5.get(ya6Var.toString());
                                    if (obj6 == null) {
                                        obj6 = null;
                                    }
                                    gt5 gt5Var17 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                    return (gt5Var17 == null || (j83Var2 = (j83) gt5Var17.j(n00Var)) == null) ? (j83) gt5Var14.j(n00Var) : j83Var2;
                                }
                                xe8 xe8Var = xe8.T;
                                fsfVar10.getClass();
                                v5a v5aVar3 = (v5a) ql2.T0(fsfVar10.d);
                                if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                    map5 = map2;
                                }
                                Object obj7 = map5.get(xe8Var.toString());
                                if (obj7 == null) {
                                    obj7 = null;
                                }
                                gt5 gt5Var18 = bki.K(1, obj7) ? (gt5) obj7 : null;
                                return (gt5Var18 == null || (j83Var = (j83) gt5Var18.j(n00Var)) == null) ? (j83) gt5Var15.j(n00Var) : j83Var;
                            }
                        };
                        uu5Var.t0(gt5Var16);
                        objT = gt5Var16;
                    }
                    gt5 gt5Var17 = (gt5) objT;
                    final o1d o1dVar2 = new o1d();
                    zG = uu5Var.g(gt5Var17) | uu5Var.d(r26) | uu5Var.i(ja3Var);
                    objT2 = uu5Var.T();
                    if (zG) {
                        jy1Var = jy1Var2;
                        if (objT2 == jy1Var) {
                        }
                        gt5 gt5Var18 = (gt5) objT2;
                        objT3 = uu5Var.T();
                        if (objT3 == jy1Var) {
                            objT3 = new mn6((byte) 27);
                            uu5Var.t0(objT3);
                        }
                        r10 = uu5Var;
                        jy1 jy1Var5 = jy1Var;
                        rn3.a(qgiVar, sr9Var, gt5Var18, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                            @Override // defpackage.wt5
                            public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                                Object obj8 = (m00) obj4;
                                fsf fsfVar10 = (fsf) obj5;
                                uu5 uu5Var2 = (uu5) obj6;
                                ((Integer) obj7).getClass();
                                qgi qgiVar5 = qgiVar;
                                e03 e03VarU = bn1.U((e77.i(qgiVar5.a.q(), qgiVar5.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                                Object objT15 = uu5Var2.T();
                                if (objT15 == a13.a) {
                                    uu5Var2.t0(obj8);
                                } else {
                                    obj8 = objT15;
                                }
                                o1d o1dVar3 = o1dVar2;
                                o1dVar3.q = (m00) obj8;
                                ggc ggcVarA = ua8.a.a(e03VarU);
                                zk4 zk4Var3 = rb8.a;
                                Object obj9 = o1dVar3.q;
                                if (obj9 != null) {
                                    ick.d(new ggc[]{ggcVarA, zk4Var3.a((m00) obj9), noe.a.a(fsfVar10), kod.a.a(jk8.R(new e10(fsfVar10), map))}, ul8.N(-1734941436, new om5(fsfVar10, (byte) 11), uu5Var2), uu5Var2, 56);
                                    return woi.a;
                                }
                                e77.X("animatedContentScope");
                                throw null;
                            }
                        }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                        zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                        objT4 = r10.T();
                        if (zG2) {
                            qgi qgiVar5 = qgiVar;
                            ja3 ja3Var5 = ja3Var;
                            oy0 oy0Var4 = new oy0((Object) qgiVar5, (Object) mzfVar, (Object) k3aVar, ja3Var5, (byte) 17);
                            qgiVar = qgiVar5;
                            r7 = ja3Var5;
                            r10.t0(oy0Var4);
                            objT4 = oy0Var4;
                        } else {
                            qgi qgiVar6 = qgiVar;
                            ja3 ja3Var6 = ja3Var;
                            oy0 oy0Var5 = new oy0((Object) qgiVar6, (Object) mzfVar, (Object) k3aVar, ja3Var6, (byte) 17);
                            qgiVar = qgiVar6;
                            r7 = ja3Var6;
                            r10.t0(oy0Var5);
                            objT4 = oy0Var5;
                        }
                        jn4.h((ut5) objT4, r10, qgiVar);
                        w2Var = tl8.q(kzfVar).c;
                        size = w2Var.size() - 1;
                        r9 = r10;
                        if (size >= 0) {
                            if (w2Var.get(size) == null) {
                                w46.o();
                                return;
                            }
                            r10.f0(43486632, r7);
                            if (e77.i(ql2.M0(arrayList4), r7)) {
                                ds7Var = ds7.w;
                            } else {
                                ds7Var = ds7.v;
                            }
                            bn1.U(ds7Var, r10);
                            ua8.a.getClass();
                            zk4 zk4Var3 = kod.a;
                            throw r7;
                        }
                    } else {
                        jy1Var = jy1Var2;
                    }
                    objT2 = new p5a(gt5Var17, f3, (byte) 0);
                    uu5Var.t0(objT2);
                    gt5 gt5Var19 = (gt5) objT2;
                    objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new mn6((byte) 27);
                        uu5Var.t0(objT3);
                    }
                    r10 = uu5Var;
                    jy1 jy1Var6 = jy1Var;
                    rn3.a(qgiVar, sr9Var, gt5Var19, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                        @Override // defpackage.wt5
                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                            Object obj8 = (m00) obj4;
                            fsf fsfVar10 = (fsf) obj5;
                            uu5 uu5Var2 = (uu5) obj6;
                            ((Integer) obj7).getClass();
                            qgi qgiVar7 = qgiVar;
                            e03 e03VarU = bn1.U((e77.i(qgiVar7.a.q(), qgiVar7.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                            Object objT15 = uu5Var2.T();
                            if (objT15 == a13.a) {
                                uu5Var2.t0(obj8);
                            } else {
                                obj8 = objT15;
                            }
                            o1d o1dVar3 = o1dVar2;
                            o1dVar3.q = (m00) obj8;
                            ggc ggcVarA = ua8.a.a(e03VarU);
                            zk4 zk4Var4 = rb8.a;
                            Object obj9 = o1dVar3.q;
                            if (obj9 != null) {
                                ick.d(new ggc[]{ggcVarA, zk4Var4.a((m00) obj9), noe.a.a(fsfVar10), kod.a.a(jk8.R(new e10(fsfVar10), map))}, ul8.N(-1734941436, new om5(fsfVar10, (byte) 11), uu5Var2), uu5Var2, 56);
                                return woi.a;
                            }
                            e77.X("animatedContentScope");
                            throw null;
                        }
                    }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                    zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                    objT4 = r10.T();
                    if (zG2) {
                        qgi qgiVar7 = qgiVar;
                        ja3 ja3Var7 = ja3Var;
                        oy0 oy0Var6 = new oy0((Object) qgiVar7, (Object) mzfVar, (Object) k3aVar, ja3Var7, (byte) 17);
                        qgiVar = qgiVar7;
                        r7 = ja3Var7;
                        r10.t0(oy0Var6);
                        objT4 = oy0Var6;
                    } else {
                        qgi qgiVar8 = qgiVar;
                        ja3 ja3Var8 = ja3Var;
                        oy0 oy0Var7 = new oy0((Object) qgiVar8, (Object) mzfVar, (Object) k3aVar, ja3Var8, (byte) 17);
                        qgiVar = qgiVar8;
                        r7 = ja3Var8;
                        r10.t0(oy0Var7);
                        objT4 = oy0Var7;
                    }
                    jn4.h((ut5) objT4, r10, qgiVar);
                    w2Var = tl8.q(kzfVar).c;
                    size = w2Var.size() - 1;
                    r9 = r10;
                    if (size >= 0) {
                        if (w2Var.get(size) == null) {
                            w46.o();
                            return;
                        }
                        r10.f0(43486632, r7);
                        if (e77.i(ql2.M0(arrayList4), r7)) {
                            ds7Var = ds7.w;
                        } else {
                            ds7Var = ds7.v;
                        }
                        bn1.U(ds7Var, r10);
                        ua8.a.getClass();
                        zk4 zk4Var4 = kod.a;
                        throw r7;
                    }
                } else {
                    gt5Var3 = gt5Var2;
                }
                if ((i4 & 1572864) == 1048576) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                boolean z14 = zH2 | z4;
                if (((i4 & 458752) ^ 196608) > i2) {
                    gt5Var4 = gt5Var;
                    if (!uu5Var.g(gt5Var4)) {
                    }
                    z5 = z14 | z6;
                    objT = uu5Var.T();
                    if (z5) {
                        final boolean z15 = z8;
                        final fsf fsfVar10 = fsfVar6;
                        final ut5 ut5Var6 = ut5Var2;
                        final gt5 gt5Var110 = gt5Var3;
                        final gt5 gt5Var111 = gt5Var4;
                        final int i17 = iB;
                        gt5 gt5Var112 = new gt5() { // from class: o5a
                            @Override // defpackage.gt5
                            public final Object j(Object obj4) {
                                j83 j83Var;
                                Map map2;
                                j83 j83Var2;
                                Map map3;
                                j83 j83Var3;
                                Map map4;
                                n00 n00Var = (n00) obj4;
                                Map map5 = np4.q;
                                boolean z16 = z15;
                                fsf fsfVar11 = fsfVar10;
                                if (z16) {
                                    fsfVar11.getClass();
                                    v5a v5aVar = (v5a) ql2.T0(fsfVar11.d);
                                    if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                        map5 = map4;
                                    }
                                    Object obj5 = map5.get(pp6.G.toString());
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    ut5 ut5Var7 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                    int i18 = i17;
                                    return (ut5Var7 == null || (j83Var3 = (j83) ut5Var7.p(n00Var, Integer.valueOf(i18))) == null) ? (j83) ut5Var6.p(n00Var, Integer.valueOf(i18)) : j83Var3;
                                }
                                if (zBooleanValue) {
                                    ya6 ya6Var = ya6.E;
                                    fsfVar11.getClass();
                                    v5a v5aVar2 = (v5a) ql2.T0(fsfVar11.d);
                                    if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                        map5 = map3;
                                    }
                                    Object obj6 = map5.get(ya6Var.toString());
                                    if (obj6 == null) {
                                        obj6 = null;
                                    }
                                    gt5 gt5Var113 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                    return (gt5Var113 == null || (j83Var2 = (j83) gt5Var113.j(n00Var)) == null) ? (j83) gt5Var110.j(n00Var) : j83Var2;
                                }
                                xe8 xe8Var = xe8.T;
                                fsfVar11.getClass();
                                v5a v5aVar3 = (v5a) ql2.T0(fsfVar11.d);
                                if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                    map5 = map2;
                                }
                                Object obj7 = map5.get(xe8Var.toString());
                                if (obj7 == null) {
                                    obj7 = null;
                                }
                                gt5 gt5Var114 = bki.K(1, obj7) ? (gt5) obj7 : null;
                                return (gt5Var114 == null || (j83Var = (j83) gt5Var114.j(n00Var)) == null) ? (j83) gt5Var111.j(n00Var) : j83Var;
                            }
                        };
                        uu5Var.t0(gt5Var112);
                        objT = gt5Var112;
                    } else {
                        final boolean z16 = z8;
                        final fsf fsfVar11 = fsfVar6;
                        final ut5 ut5Var7 = ut5Var2;
                        final gt5 gt5Var113 = gt5Var3;
                        final gt5 gt5Var114 = gt5Var4;
                        final int i18 = iB;
                        gt5 gt5Var115 = new gt5() { // from class: o5a
                            @Override // defpackage.gt5
                            public final Object j(Object obj4) {
                                j83 j83Var;
                                Map map2;
                                j83 j83Var2;
                                Map map3;
                                j83 j83Var3;
                                Map map4;
                                n00 n00Var = (n00) obj4;
                                Map map5 = np4.q;
                                boolean z17 = z16;
                                fsf fsfVar12 = fsfVar11;
                                if (z17) {
                                    fsfVar12.getClass();
                                    v5a v5aVar = (v5a) ql2.T0(fsfVar12.d);
                                    if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                        map5 = map4;
                                    }
                                    Object obj5 = map5.get(pp6.G.toString());
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    ut5 ut5Var8 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                    int i19 = i18;
                                    return (ut5Var8 == null || (j83Var3 = (j83) ut5Var8.p(n00Var, Integer.valueOf(i19))) == null) ? (j83) ut5Var7.p(n00Var, Integer.valueOf(i19)) : j83Var3;
                                }
                                if (zBooleanValue) {
                                    ya6 ya6Var = ya6.E;
                                    fsfVar12.getClass();
                                    v5a v5aVar2 = (v5a) ql2.T0(fsfVar12.d);
                                    if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                        map5 = map3;
                                    }
                                    Object obj6 = map5.get(ya6Var.toString());
                                    if (obj6 == null) {
                                        obj6 = null;
                                    }
                                    gt5 gt5Var116 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                    return (gt5Var116 == null || (j83Var2 = (j83) gt5Var116.j(n00Var)) == null) ? (j83) gt5Var113.j(n00Var) : j83Var2;
                                }
                                xe8 xe8Var = xe8.T;
                                fsfVar12.getClass();
                                v5a v5aVar3 = (v5a) ql2.T0(fsfVar12.d);
                                if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                    map5 = map2;
                                }
                                Object obj7 = map5.get(xe8Var.toString());
                                if (obj7 == null) {
                                    obj7 = null;
                                }
                                gt5 gt5Var117 = bki.K(1, obj7) ? (gt5) obj7 : null;
                                return (gt5Var117 == null || (j83Var = (j83) gt5Var117.j(n00Var)) == null) ? (j83) gt5Var114.j(n00Var) : j83Var;
                            }
                        };
                        uu5Var.t0(gt5Var115);
                        objT = gt5Var115;
                    }
                    gt5 gt5Var116 = (gt5) objT;
                    final o1d o1dVar3 = new o1d();
                    zG = uu5Var.g(gt5Var116) | uu5Var.d(r26) | uu5Var.i(ja3Var);
                    objT2 = uu5Var.T();
                    if (zG) {
                        jy1Var = jy1Var2;
                        if (objT2 == jy1Var) {
                        }
                        gt5 gt5Var117 = (gt5) objT2;
                        objT3 = uu5Var.T();
                        if (objT3 == jy1Var) {
                            objT3 = new mn6((byte) 27);
                            uu5Var.t0(objT3);
                        }
                        r10 = uu5Var;
                        jy1 jy1Var7 = jy1Var;
                        rn3.a(qgiVar, sr9Var, gt5Var117, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                            @Override // defpackage.wt5
                            public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                                Object obj8 = (m00) obj4;
                                fsf fsfVar12 = (fsf) obj5;
                                uu5 uu5Var2 = (uu5) obj6;
                                ((Integer) obj7).getClass();
                                qgi qgiVar9 = qgiVar;
                                e03 e03VarU = bn1.U((e77.i(qgiVar9.a.q(), qgiVar9.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                                Object objT15 = uu5Var2.T();
                                if (objT15 == a13.a) {
                                    uu5Var2.t0(obj8);
                                } else {
                                    obj8 = objT15;
                                }
                                o1d o1dVar4 = o1dVar3;
                                o1dVar4.q = (m00) obj8;
                                ggc ggcVarA = ua8.a.a(e03VarU);
                                zk4 zk4Var5 = rb8.a;
                                Object obj9 = o1dVar4.q;
                                if (obj9 != null) {
                                    ick.d(new ggc[]{ggcVarA, zk4Var5.a((m00) obj9), noe.a.a(fsfVar12), kod.a.a(jk8.R(new e10(fsfVar12), map))}, ul8.N(-1734941436, new om5(fsfVar12, (byte) 11), uu5Var2), uu5Var2, 56);
                                    return woi.a;
                                }
                                e77.X("animatedContentScope");
                                throw null;
                            }
                        }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                        zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                        objT4 = r10.T();
                        if (zG2) {
                            qgi qgiVar9 = qgiVar;
                            ja3 ja3Var9 = ja3Var;
                            oy0 oy0Var8 = new oy0((Object) qgiVar9, (Object) mzfVar, (Object) k3aVar, ja3Var9, (byte) 17);
                            qgiVar = qgiVar9;
                            r7 = ja3Var9;
                            r10.t0(oy0Var8);
                            objT4 = oy0Var8;
                        } else {
                            qgi qgiVar10 = qgiVar;
                            ja3 ja3Var10 = ja3Var;
                            oy0 oy0Var9 = new oy0((Object) qgiVar10, (Object) mzfVar, (Object) k3aVar, ja3Var10, (byte) 17);
                            qgiVar = qgiVar10;
                            r7 = ja3Var10;
                            r10.t0(oy0Var9);
                            objT4 = oy0Var9;
                        }
                        jn4.h((ut5) objT4, r10, qgiVar);
                        w2Var = tl8.q(kzfVar).c;
                        size = w2Var.size() - 1;
                        r9 = r10;
                        if (size >= 0) {
                            if (w2Var.get(size) == null) {
                                w46.o();
                                return;
                            }
                            r10.f0(43486632, r7);
                            if (e77.i(ql2.M0(arrayList4), r7)) {
                                ds7Var = ds7.w;
                            } else {
                                ds7Var = ds7.v;
                            }
                            bn1.U(ds7Var, r10);
                            ua8.a.getClass();
                            zk4 zk4Var5 = kod.a;
                            throw r7;
                        }
                    } else {
                        jy1Var = jy1Var2;
                    }
                    objT2 = new p5a(gt5Var116, f3, (byte) 0);
                    uu5Var.t0(objT2);
                    gt5 gt5Var118 = (gt5) objT2;
                    objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new mn6((byte) 27);
                        uu5Var.t0(objT3);
                    }
                    r10 = uu5Var;
                    jy1 jy1Var8 = jy1Var;
                    rn3.a(qgiVar, sr9Var, gt5Var118, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                        @Override // defpackage.wt5
                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                            Object obj8 = (m00) obj4;
                            fsf fsfVar12 = (fsf) obj5;
                            uu5 uu5Var2 = (uu5) obj6;
                            ((Integer) obj7).getClass();
                            qgi qgiVar11 = qgiVar;
                            e03 e03VarU = bn1.U((e77.i(qgiVar11.a.q(), qgiVar11.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                            Object objT15 = uu5Var2.T();
                            if (objT15 == a13.a) {
                                uu5Var2.t0(obj8);
                            } else {
                                obj8 = objT15;
                            }
                            o1d o1dVar4 = o1dVar3;
                            o1dVar4.q = (m00) obj8;
                            ggc ggcVarA = ua8.a.a(e03VarU);
                            zk4 zk4Var6 = rb8.a;
                            Object obj9 = o1dVar4.q;
                            if (obj9 != null) {
                                ick.d(new ggc[]{ggcVarA, zk4Var6.a((m00) obj9), noe.a.a(fsfVar12), kod.a.a(jk8.R(new e10(fsfVar12), map))}, ul8.N(-1734941436, new om5(fsfVar12, (byte) 11), uu5Var2), uu5Var2, 56);
                                return woi.a;
                            }
                            e77.X("animatedContentScope");
                            throw null;
                        }
                    }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                    zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                    objT4 = r10.T();
                    if (zG2) {
                        qgi qgiVar11 = qgiVar;
                        ja3 ja3Var11 = ja3Var;
                        oy0 oy0Var10 = new oy0((Object) qgiVar11, (Object) mzfVar, (Object) k3aVar, ja3Var11, (byte) 17);
                        qgiVar = qgiVar11;
                        r7 = ja3Var11;
                        r10.t0(oy0Var10);
                        objT4 = oy0Var10;
                    } else {
                        qgi qgiVar12 = qgiVar;
                        ja3 ja3Var12 = ja3Var;
                        oy0 oy0Var11 = new oy0((Object) qgiVar12, (Object) mzfVar, (Object) k3aVar, ja3Var12, (byte) 17);
                        qgiVar = qgiVar12;
                        r7 = ja3Var12;
                        r10.t0(oy0Var11);
                        objT4 = oy0Var11;
                    }
                    jn4.h((ut5) objT4, r10, qgiVar);
                    w2Var = tl8.q(kzfVar).c;
                    size = w2Var.size() - 1;
                    r9 = r10;
                    if (size >= 0) {
                        if (w2Var.get(size) == null) {
                            w46.o();
                            return;
                        }
                        r10.f0(43486632, r7);
                        if (e77.i(ql2.M0(arrayList4), r7)) {
                            ds7Var = ds7.w;
                        } else {
                            ds7Var = ds7.v;
                        }
                        bn1.U(ds7Var, r10);
                        ua8.a.getClass();
                        zk4 zk4Var6 = kod.a;
                        throw r7;
                    }
                } else {
                    gt5Var4 = gt5Var;
                }
                if ((i4 & 196608) != i2) {
                    z6 = false;
                }
                z5 = z14 | z6;
                objT = uu5Var.T();
                if (z5) {
                    final boolean z17 = z8;
                    final fsf fsfVar12 = fsfVar6;
                    final ut5 ut5Var8 = ut5Var2;
                    final gt5 gt5Var119 = gt5Var3;
                    final gt5 gt5Var1110 = gt5Var4;
                    final int i19 = iB;
                    gt5 gt5Var1111 = new gt5() { // from class: o5a
                        @Override // defpackage.gt5
                        public final Object j(Object obj4) {
                            j83 j83Var;
                            Map map2;
                            j83 j83Var2;
                            Map map3;
                            j83 j83Var3;
                            Map map4;
                            n00 n00Var = (n00) obj4;
                            Map map5 = np4.q;
                            boolean z18 = z17;
                            fsf fsfVar13 = fsfVar12;
                            if (z18) {
                                fsfVar13.getClass();
                                v5a v5aVar = (v5a) ql2.T0(fsfVar13.d);
                                if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                    map5 = map4;
                                }
                                Object obj5 = map5.get(pp6.G.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                ut5 ut5Var9 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                int i110 = i19;
                                return (ut5Var9 == null || (j83Var3 = (j83) ut5Var9.p(n00Var, Integer.valueOf(i110))) == null) ? (j83) ut5Var8.p(n00Var, Integer.valueOf(i110)) : j83Var3;
                            }
                            if (zBooleanValue) {
                                ya6 ya6Var = ya6.E;
                                fsfVar13.getClass();
                                v5a v5aVar2 = (v5a) ql2.T0(fsfVar13.d);
                                if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                    map5 = map3;
                                }
                                Object obj6 = map5.get(ya6Var.toString());
                                if (obj6 == null) {
                                    obj6 = null;
                                }
                                gt5 gt5Var1112 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                return (gt5Var1112 == null || (j83Var2 = (j83) gt5Var1112.j(n00Var)) == null) ? (j83) gt5Var119.j(n00Var) : j83Var2;
                            }
                            xe8 xe8Var = xe8.T;
                            fsfVar13.getClass();
                            v5a v5aVar3 = (v5a) ql2.T0(fsfVar13.d);
                            if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                map5 = map2;
                            }
                            Object obj7 = map5.get(xe8Var.toString());
                            if (obj7 == null) {
                                obj7 = null;
                            }
                            gt5 gt5Var1113 = bki.K(1, obj7) ? (gt5) obj7 : null;
                            return (gt5Var1113 == null || (j83Var = (j83) gt5Var1113.j(n00Var)) == null) ? (j83) gt5Var1110.j(n00Var) : j83Var;
                        }
                    };
                    uu5Var.t0(gt5Var1111);
                    objT = gt5Var1111;
                } else {
                    final boolean z18 = z8;
                    final fsf fsfVar13 = fsfVar6;
                    final ut5 ut5Var9 = ut5Var2;
                    final gt5 gt5Var1112 = gt5Var3;
                    final gt5 gt5Var1113 = gt5Var4;
                    final int i110 = iB;
                    gt5 gt5Var1114 = new gt5() { // from class: o5a
                        @Override // defpackage.gt5
                        public final Object j(Object obj4) {
                            j83 j83Var;
                            Map map2;
                            j83 j83Var2;
                            Map map3;
                            j83 j83Var3;
                            Map map4;
                            n00 n00Var = (n00) obj4;
                            Map map5 = np4.q;
                            boolean z19 = z18;
                            fsf fsfVar14 = fsfVar13;
                            if (z19) {
                                fsfVar14.getClass();
                                v5a v5aVar = (v5a) ql2.T0(fsfVar14.d);
                                if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                    map5 = map4;
                                }
                                Object obj5 = map5.get(pp6.G.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                ut5 ut5Var10 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                int i111 = i110;
                                return (ut5Var10 == null || (j83Var3 = (j83) ut5Var10.p(n00Var, Integer.valueOf(i111))) == null) ? (j83) ut5Var9.p(n00Var, Integer.valueOf(i111)) : j83Var3;
                            }
                            if (zBooleanValue) {
                                ya6 ya6Var = ya6.E;
                                fsfVar14.getClass();
                                v5a v5aVar2 = (v5a) ql2.T0(fsfVar14.d);
                                if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                    map5 = map3;
                                }
                                Object obj6 = map5.get(ya6Var.toString());
                                if (obj6 == null) {
                                    obj6 = null;
                                }
                                gt5 gt5Var1115 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                return (gt5Var1115 == null || (j83Var2 = (j83) gt5Var1115.j(n00Var)) == null) ? (j83) gt5Var1112.j(n00Var) : j83Var2;
                            }
                            xe8 xe8Var = xe8.T;
                            fsfVar14.getClass();
                            v5a v5aVar3 = (v5a) ql2.T0(fsfVar14.d);
                            if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                map5 = map2;
                            }
                            Object obj7 = map5.get(xe8Var.toString());
                            if (obj7 == null) {
                                obj7 = null;
                            }
                            gt5 gt5Var1116 = bki.K(1, obj7) ? (gt5) obj7 : null;
                            return (gt5Var1116 == null || (j83Var = (j83) gt5Var1116.j(n00Var)) == null) ? (j83) gt5Var1113.j(n00Var) : j83Var;
                        }
                    };
                    uu5Var.t0(gt5Var1114);
                    objT = gt5Var1114;
                }
                gt5 gt5Var1115 = (gt5) objT;
                final o1d o1dVar4 = new o1d();
                zG = uu5Var.g(gt5Var1115) | uu5Var.d(r26) | uu5Var.i(ja3Var);
                objT2 = uu5Var.T();
                if (zG) {
                    jy1Var = jy1Var2;
                    if (objT2 == jy1Var) {
                    }
                    gt5 gt5Var1116 = (gt5) objT2;
                    objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new mn6((byte) 27);
                        uu5Var.t0(objT3);
                    }
                    r10 = uu5Var;
                    jy1 jy1Var9 = jy1Var;
                    rn3.a(qgiVar, sr9Var, gt5Var1116, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                        @Override // defpackage.wt5
                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                            Object obj8 = (m00) obj4;
                            fsf fsfVar14 = (fsf) obj5;
                            uu5 uu5Var2 = (uu5) obj6;
                            ((Integer) obj7).getClass();
                            qgi qgiVar13 = qgiVar;
                            e03 e03VarU = bn1.U((e77.i(qgiVar13.a.q(), qgiVar13.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                            Object objT15 = uu5Var2.T();
                            if (objT15 == a13.a) {
                                uu5Var2.t0(obj8);
                            } else {
                                obj8 = objT15;
                            }
                            o1d o1dVar5 = o1dVar4;
                            o1dVar5.q = (m00) obj8;
                            ggc ggcVarA = ua8.a.a(e03VarU);
                            zk4 zk4Var7 = rb8.a;
                            Object obj9 = o1dVar5.q;
                            if (obj9 != null) {
                                ick.d(new ggc[]{ggcVarA, zk4Var7.a((m00) obj9), noe.a.a(fsfVar14), kod.a.a(jk8.R(new e10(fsfVar14), map))}, ul8.N(-1734941436, new om5(fsfVar14, (byte) 11), uu5Var2), uu5Var2, 56);
                                return woi.a;
                            }
                            e77.X("animatedContentScope");
                            throw null;
                        }
                    }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                    zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                    objT4 = r10.T();
                    if (zG2) {
                        qgi qgiVar13 = qgiVar;
                        ja3 ja3Var13 = ja3Var;
                        oy0 oy0Var12 = new oy0((Object) qgiVar13, (Object) mzfVar, (Object) k3aVar, ja3Var13, (byte) 17);
                        qgiVar = qgiVar13;
                        r7 = ja3Var13;
                        r10.t0(oy0Var12);
                        objT4 = oy0Var12;
                    } else {
                        qgi qgiVar14 = qgiVar;
                        ja3 ja3Var14 = ja3Var;
                        oy0 oy0Var13 = new oy0((Object) qgiVar14, (Object) mzfVar, (Object) k3aVar, ja3Var14, (byte) 17);
                        qgiVar = qgiVar14;
                        r7 = ja3Var14;
                        r10.t0(oy0Var13);
                        objT4 = oy0Var13;
                    }
                    jn4.h((ut5) objT4, r10, qgiVar);
                    w2Var = tl8.q(kzfVar).c;
                    size = w2Var.size() - 1;
                    r9 = r10;
                    if (size >= 0) {
                        if (w2Var.get(size) == null) {
                            w46.o();
                            return;
                        }
                        r10.f0(43486632, r7);
                        if (e77.i(ql2.M0(arrayList4), r7)) {
                            ds7Var = ds7.w;
                        } else {
                            ds7Var = ds7.v;
                        }
                        bn1.U(ds7Var, r10);
                        ua8.a.getClass();
                        zk4 zk4Var7 = kod.a;
                        throw r7;
                    }
                } else {
                    jy1Var = jy1Var2;
                }
                objT2 = new p5a(gt5Var1115, f3, (byte) 0);
                uu5Var.t0(objT2);
                gt5 gt5Var1117 = (gt5) objT2;
                objT3 = uu5Var.T();
                if (objT3 == jy1Var) {
                    objT3 = new mn6((byte) 27);
                    uu5Var.t0(objT3);
                }
                r10 = uu5Var;
                jy1 jy1Var10 = jy1Var;
                rn3.a(qgiVar, sr9Var, gt5Var1117, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                    @Override // defpackage.wt5
                    public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                        Object obj8 = (m00) obj4;
                        fsf fsfVar14 = (fsf) obj5;
                        uu5 uu5Var2 = (uu5) obj6;
                        ((Integer) obj7).getClass();
                        qgi qgiVar15 = qgiVar;
                        e03 e03VarU = bn1.U((e77.i(qgiVar15.a.q(), qgiVar15.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                        Object objT15 = uu5Var2.T();
                        if (objT15 == a13.a) {
                            uu5Var2.t0(obj8);
                        } else {
                            obj8 = objT15;
                        }
                        o1d o1dVar5 = o1dVar4;
                        o1dVar5.q = (m00) obj8;
                        ggc ggcVarA = ua8.a.a(e03VarU);
                        zk4 zk4Var8 = rb8.a;
                        Object obj9 = o1dVar5.q;
                        if (obj9 != null) {
                            ick.d(new ggc[]{ggcVarA, zk4Var8.a((m00) obj9), noe.a.a(fsfVar14), kod.a.a(jk8.R(new e10(fsfVar14), map))}, ul8.N(-1734941436, new om5(fsfVar14, (byte) 11), uu5Var2), uu5Var2, 56);
                            return woi.a;
                        }
                        e77.X("animatedContentScope");
                        throw null;
                    }
                }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                objT4 = r10.T();
                if (zG2) {
                    qgi qgiVar15 = qgiVar;
                    ja3 ja3Var15 = ja3Var;
                    oy0 oy0Var14 = new oy0((Object) qgiVar15, (Object) mzfVar, (Object) k3aVar, ja3Var15, (byte) 17);
                    qgiVar = qgiVar15;
                    r7 = ja3Var15;
                    r10.t0(oy0Var14);
                    objT4 = oy0Var14;
                } else {
                    qgi qgiVar16 = qgiVar;
                    ja3 ja3Var16 = ja3Var;
                    oy0 oy0Var15 = new oy0((Object) qgiVar16, (Object) mzfVar, (Object) k3aVar, ja3Var16, (byte) 17);
                    qgiVar = qgiVar16;
                    r7 = ja3Var16;
                    r10.t0(oy0Var15);
                    objT4 = oy0Var15;
                }
                jn4.h((ut5) objT4, r10, qgiVar);
                w2Var = tl8.q(kzfVar).c;
                size = w2Var.size() - 1;
                r9 = r10;
                if (size >= 0) {
                    if (w2Var.get(size) == null) {
                        w46.o();
                        return;
                    }
                    r10.f0(43486632, r7);
                    if (e77.i(ql2.M0(arrayList4), r7)) {
                        ds7Var = ds7.w;
                    } else {
                        ds7Var = ds7.v;
                    }
                    bn1.U(ds7Var, r10);
                    ua8.a.getClass();
                    zk4 zk4Var8 = kod.a;
                    throw r7;
                }
            } else {
                ut5Var2 = ut5Var;
            }
            if ((i4 & 12582912) == 8388608) {
                z3 = true;
            } else {
                z3 = z2;
            }
            boolean zH3 = zH | z3 | uu5Var.h(zBooleanValue);
            if (((i4 & 3670016) ^ 1572864) > 1048576) {
                gt5Var3 = gt5Var2;
                if (!uu5Var.g(gt5Var3)) {
                    z4 = true;
                }
                boolean z19 = zH3 | z4;
                if (((i4 & 458752) ^ 196608) > i2) {
                    gt5Var4 = gt5Var;
                    if (!uu5Var.g(gt5Var4)) {
                    }
                    z5 = z19 | z6;
                    objT = uu5Var.T();
                    if (z5) {
                        final boolean z110 = z8;
                        final fsf fsfVar14 = fsfVar6;
                        final ut5 ut5Var10 = ut5Var2;
                        final gt5 gt5Var1118 = gt5Var3;
                        final gt5 gt5Var1119 = gt5Var4;
                        final int i111 = iB;
                        gt5 gt5Var11110 = new gt5() { // from class: o5a
                            @Override // defpackage.gt5
                            public final Object j(Object obj4) {
                                j83 j83Var;
                                Map map2;
                                j83 j83Var2;
                                Map map3;
                                j83 j83Var3;
                                Map map4;
                                n00 n00Var = (n00) obj4;
                                Map map5 = np4.q;
                                boolean z111 = z110;
                                fsf fsfVar15 = fsfVar14;
                                if (z111) {
                                    fsfVar15.getClass();
                                    v5a v5aVar = (v5a) ql2.T0(fsfVar15.d);
                                    if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                        map5 = map4;
                                    }
                                    Object obj5 = map5.get(pp6.G.toString());
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    ut5 ut5Var11 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                    int i112 = i111;
                                    return (ut5Var11 == null || (j83Var3 = (j83) ut5Var11.p(n00Var, Integer.valueOf(i112))) == null) ? (j83) ut5Var10.p(n00Var, Integer.valueOf(i112)) : j83Var3;
                                }
                                if (zBooleanValue) {
                                    ya6 ya6Var = ya6.E;
                                    fsfVar15.getClass();
                                    v5a v5aVar2 = (v5a) ql2.T0(fsfVar15.d);
                                    if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                        map5 = map3;
                                    }
                                    Object obj6 = map5.get(ya6Var.toString());
                                    if (obj6 == null) {
                                        obj6 = null;
                                    }
                                    gt5 gt5Var11111 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                    return (gt5Var11111 == null || (j83Var2 = (j83) gt5Var11111.j(n00Var)) == null) ? (j83) gt5Var1118.j(n00Var) : j83Var2;
                                }
                                xe8 xe8Var = xe8.T;
                                fsfVar15.getClass();
                                v5a v5aVar3 = (v5a) ql2.T0(fsfVar15.d);
                                if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                    map5 = map2;
                                }
                                Object obj7 = map5.get(xe8Var.toString());
                                if (obj7 == null) {
                                    obj7 = null;
                                }
                                gt5 gt5Var11112 = bki.K(1, obj7) ? (gt5) obj7 : null;
                                return (gt5Var11112 == null || (j83Var = (j83) gt5Var11112.j(n00Var)) == null) ? (j83) gt5Var1119.j(n00Var) : j83Var;
                            }
                        };
                        uu5Var.t0(gt5Var11110);
                        objT = gt5Var11110;
                    } else {
                        final boolean z111 = z8;
                        final fsf fsfVar15 = fsfVar6;
                        final ut5 ut5Var11 = ut5Var2;
                        final gt5 gt5Var11111 = gt5Var3;
                        final gt5 gt5Var11112 = gt5Var4;
                        final int i112 = iB;
                        gt5 gt5Var11113 = new gt5() { // from class: o5a
                            @Override // defpackage.gt5
                            public final Object j(Object obj4) {
                                j83 j83Var;
                                Map map2;
                                j83 j83Var2;
                                Map map3;
                                j83 j83Var3;
                                Map map4;
                                n00 n00Var = (n00) obj4;
                                Map map5 = np4.q;
                                boolean z112 = z111;
                                fsf fsfVar16 = fsfVar15;
                                if (z112) {
                                    fsfVar16.getClass();
                                    v5a v5aVar = (v5a) ql2.T0(fsfVar16.d);
                                    if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                        map5 = map4;
                                    }
                                    Object obj5 = map5.get(pp6.G.toString());
                                    if (obj5 == null) {
                                        obj5 = null;
                                    }
                                    ut5 ut5Var12 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                    int i113 = i112;
                                    return (ut5Var12 == null || (j83Var3 = (j83) ut5Var12.p(n00Var, Integer.valueOf(i113))) == null) ? (j83) ut5Var11.p(n00Var, Integer.valueOf(i113)) : j83Var3;
                                }
                                if (zBooleanValue) {
                                    ya6 ya6Var = ya6.E;
                                    fsfVar16.getClass();
                                    v5a v5aVar2 = (v5a) ql2.T0(fsfVar16.d);
                                    if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                        map5 = map3;
                                    }
                                    Object obj6 = map5.get(ya6Var.toString());
                                    if (obj6 == null) {
                                        obj6 = null;
                                    }
                                    gt5 gt5Var11114 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                    return (gt5Var11114 == null || (j83Var2 = (j83) gt5Var11114.j(n00Var)) == null) ? (j83) gt5Var11111.j(n00Var) : j83Var2;
                                }
                                xe8 xe8Var = xe8.T;
                                fsfVar16.getClass();
                                v5a v5aVar3 = (v5a) ql2.T0(fsfVar16.d);
                                if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                    map5 = map2;
                                }
                                Object obj7 = map5.get(xe8Var.toString());
                                if (obj7 == null) {
                                    obj7 = null;
                                }
                                gt5 gt5Var11115 = bki.K(1, obj7) ? (gt5) obj7 : null;
                                return (gt5Var11115 == null || (j83Var = (j83) gt5Var11115.j(n00Var)) == null) ? (j83) gt5Var11112.j(n00Var) : j83Var;
                            }
                        };
                        uu5Var.t0(gt5Var11113);
                        objT = gt5Var11113;
                    }
                    gt5 gt5Var11114 = (gt5) objT;
                    final o1d o1dVar5 = new o1d();
                    zG = uu5Var.g(gt5Var11114) | uu5Var.d(r26) | uu5Var.i(ja3Var);
                    objT2 = uu5Var.T();
                    if (zG) {
                        jy1Var = jy1Var2;
                        if (objT2 == jy1Var) {
                        }
                        gt5 gt5Var11115 = (gt5) objT2;
                        objT3 = uu5Var.T();
                        if (objT3 == jy1Var) {
                            objT3 = new mn6((byte) 27);
                            uu5Var.t0(objT3);
                        }
                        r10 = uu5Var;
                        jy1 jy1Var11 = jy1Var;
                        rn3.a(qgiVar, sr9Var, gt5Var11115, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                            @Override // defpackage.wt5
                            public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                                Object obj8 = (m00) obj4;
                                fsf fsfVar16 = (fsf) obj5;
                                uu5 uu5Var2 = (uu5) obj6;
                                ((Integer) obj7).getClass();
                                qgi qgiVar17 = qgiVar;
                                e03 e03VarU = bn1.U((e77.i(qgiVar17.a.q(), qgiVar17.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                                Object objT15 = uu5Var2.T();
                                if (objT15 == a13.a) {
                                    uu5Var2.t0(obj8);
                                } else {
                                    obj8 = objT15;
                                }
                                o1d o1dVar6 = o1dVar5;
                                o1dVar6.q = (m00) obj8;
                                ggc ggcVarA = ua8.a.a(e03VarU);
                                zk4 zk4Var9 = rb8.a;
                                Object obj9 = o1dVar6.q;
                                if (obj9 != null) {
                                    ick.d(new ggc[]{ggcVarA, zk4Var9.a((m00) obj9), noe.a.a(fsfVar16), kod.a.a(jk8.R(new e10(fsfVar16), map))}, ul8.N(-1734941436, new om5(fsfVar16, (byte) 11), uu5Var2), uu5Var2, 56);
                                    return woi.a;
                                }
                                e77.X("animatedContentScope");
                                throw null;
                            }
                        }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                        zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                        objT4 = r10.T();
                        if (zG2) {
                            qgi qgiVar17 = qgiVar;
                            ja3 ja3Var17 = ja3Var;
                            oy0 oy0Var16 = new oy0((Object) qgiVar17, (Object) mzfVar, (Object) k3aVar, ja3Var17, (byte) 17);
                            qgiVar = qgiVar17;
                            r7 = ja3Var17;
                            r10.t0(oy0Var16);
                            objT4 = oy0Var16;
                        } else {
                            qgi qgiVar18 = qgiVar;
                            ja3 ja3Var18 = ja3Var;
                            oy0 oy0Var17 = new oy0((Object) qgiVar18, (Object) mzfVar, (Object) k3aVar, ja3Var18, (byte) 17);
                            qgiVar = qgiVar18;
                            r7 = ja3Var18;
                            r10.t0(oy0Var17);
                            objT4 = oy0Var17;
                        }
                        jn4.h((ut5) objT4, r10, qgiVar);
                        w2Var = tl8.q(kzfVar).c;
                        size = w2Var.size() - 1;
                        r9 = r10;
                        if (size >= 0) {
                            if (w2Var.get(size) == null) {
                                w46.o();
                                return;
                            }
                            r10.f0(43486632, r7);
                            if (e77.i(ql2.M0(arrayList4), r7)) {
                                ds7Var = ds7.w;
                            } else {
                                ds7Var = ds7.v;
                            }
                            bn1.U(ds7Var, r10);
                            ua8.a.getClass();
                            zk4 zk4Var9 = kod.a;
                            throw r7;
                        }
                    } else {
                        jy1Var = jy1Var2;
                    }
                    objT2 = new p5a(gt5Var11114, f3, (byte) 0);
                    uu5Var.t0(objT2);
                    gt5 gt5Var11116 = (gt5) objT2;
                    objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new mn6((byte) 27);
                        uu5Var.t0(objT3);
                    }
                    r10 = uu5Var;
                    jy1 jy1Var12 = jy1Var;
                    rn3.a(qgiVar, sr9Var, gt5Var11116, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                        @Override // defpackage.wt5
                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                            Object obj8 = (m00) obj4;
                            fsf fsfVar16 = (fsf) obj5;
                            uu5 uu5Var2 = (uu5) obj6;
                            ((Integer) obj7).getClass();
                            qgi qgiVar19 = qgiVar;
                            e03 e03VarU = bn1.U((e77.i(qgiVar19.a.q(), qgiVar19.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                            Object objT15 = uu5Var2.T();
                            if (objT15 == a13.a) {
                                uu5Var2.t0(obj8);
                            } else {
                                obj8 = objT15;
                            }
                            o1d o1dVar6 = o1dVar5;
                            o1dVar6.q = (m00) obj8;
                            ggc ggcVarA = ua8.a.a(e03VarU);
                            zk4 zk4Var10 = rb8.a;
                            Object obj9 = o1dVar6.q;
                            if (obj9 != null) {
                                ick.d(new ggc[]{ggcVarA, zk4Var10.a((m00) obj9), noe.a.a(fsfVar16), kod.a.a(jk8.R(new e10(fsfVar16), map))}, ul8.N(-1734941436, new om5(fsfVar16, (byte) 11), uu5Var2), uu5Var2, 56);
                                return woi.a;
                            }
                            e77.X("animatedContentScope");
                            throw null;
                        }
                    }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                    zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                    objT4 = r10.T();
                    if (zG2) {
                        qgi qgiVar19 = qgiVar;
                        ja3 ja3Var19 = ja3Var;
                        oy0 oy0Var18 = new oy0((Object) qgiVar19, (Object) mzfVar, (Object) k3aVar, ja3Var19, (byte) 17);
                        qgiVar = qgiVar19;
                        r7 = ja3Var19;
                        r10.t0(oy0Var18);
                        objT4 = oy0Var18;
                    } else {
                        qgi qgiVar110 = qgiVar;
                        ja3 ja3Var110 = ja3Var;
                        oy0 oy0Var19 = new oy0((Object) qgiVar110, (Object) mzfVar, (Object) k3aVar, ja3Var110, (byte) 17);
                        qgiVar = qgiVar110;
                        r7 = ja3Var110;
                        r10.t0(oy0Var19);
                        objT4 = oy0Var19;
                    }
                    jn4.h((ut5) objT4, r10, qgiVar);
                    w2Var = tl8.q(kzfVar).c;
                    size = w2Var.size() - 1;
                    r9 = r10;
                    if (size >= 0) {
                        if (w2Var.get(size) == null) {
                            w46.o();
                            return;
                        }
                        r10.f0(43486632, r7);
                        if (e77.i(ql2.M0(arrayList4), r7)) {
                            ds7Var = ds7.w;
                        } else {
                            ds7Var = ds7.v;
                        }
                        bn1.U(ds7Var, r10);
                        ua8.a.getClass();
                        zk4 zk4Var10 = kod.a;
                        throw r7;
                    }
                } else {
                    gt5Var4 = gt5Var;
                }
                if ((i4 & 196608) != i2) {
                    z6 = false;
                }
                z5 = z19 | z6;
                objT = uu5Var.T();
                if (z5) {
                    final boolean z112 = z8;
                    final fsf fsfVar16 = fsfVar6;
                    final ut5 ut5Var12 = ut5Var2;
                    final gt5 gt5Var11117 = gt5Var3;
                    final gt5 gt5Var11118 = gt5Var4;
                    final int i113 = iB;
                    gt5 gt5Var11119 = new gt5() { // from class: o5a
                        @Override // defpackage.gt5
                        public final Object j(Object obj4) {
                            j83 j83Var;
                            Map map2;
                            j83 j83Var2;
                            Map map3;
                            j83 j83Var3;
                            Map map4;
                            n00 n00Var = (n00) obj4;
                            Map map5 = np4.q;
                            boolean z113 = z112;
                            fsf fsfVar17 = fsfVar16;
                            if (z113) {
                                fsfVar17.getClass();
                                v5a v5aVar = (v5a) ql2.T0(fsfVar17.d);
                                if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                    map5 = map4;
                                }
                                Object obj5 = map5.get(pp6.G.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                ut5 ut5Var13 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                int i114 = i113;
                                return (ut5Var13 == null || (j83Var3 = (j83) ut5Var13.p(n00Var, Integer.valueOf(i114))) == null) ? (j83) ut5Var12.p(n00Var, Integer.valueOf(i114)) : j83Var3;
                            }
                            if (zBooleanValue) {
                                ya6 ya6Var = ya6.E;
                                fsfVar17.getClass();
                                v5a v5aVar2 = (v5a) ql2.T0(fsfVar17.d);
                                if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                    map5 = map3;
                                }
                                Object obj6 = map5.get(ya6Var.toString());
                                if (obj6 == null) {
                                    obj6 = null;
                                }
                                gt5 gt5Var111110 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                return (gt5Var111110 == null || (j83Var2 = (j83) gt5Var111110.j(n00Var)) == null) ? (j83) gt5Var11117.j(n00Var) : j83Var2;
                            }
                            xe8 xe8Var = xe8.T;
                            fsfVar17.getClass();
                            v5a v5aVar3 = (v5a) ql2.T0(fsfVar17.d);
                            if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                map5 = map2;
                            }
                            Object obj7 = map5.get(xe8Var.toString());
                            if (obj7 == null) {
                                obj7 = null;
                            }
                            gt5 gt5Var111111 = bki.K(1, obj7) ? (gt5) obj7 : null;
                            return (gt5Var111111 == null || (j83Var = (j83) gt5Var111111.j(n00Var)) == null) ? (j83) gt5Var11118.j(n00Var) : j83Var;
                        }
                    };
                    uu5Var.t0(gt5Var11119);
                    objT = gt5Var11119;
                } else {
                    final boolean z113 = z8;
                    final fsf fsfVar17 = fsfVar6;
                    final ut5 ut5Var13 = ut5Var2;
                    final gt5 gt5Var111110 = gt5Var3;
                    final gt5 gt5Var111111 = gt5Var4;
                    final int i114 = iB;
                    gt5 gt5Var111112 = new gt5() { // from class: o5a
                        @Override // defpackage.gt5
                        public final Object j(Object obj4) {
                            j83 j83Var;
                            Map map2;
                            j83 j83Var2;
                            Map map3;
                            j83 j83Var3;
                            Map map4;
                            n00 n00Var = (n00) obj4;
                            Map map5 = np4.q;
                            boolean z114 = z113;
                            fsf fsfVar18 = fsfVar17;
                            if (z114) {
                                fsfVar18.getClass();
                                v5a v5aVar = (v5a) ql2.T0(fsfVar18.d);
                                if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                    map5 = map4;
                                }
                                Object obj5 = map5.get(pp6.G.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                ut5 ut5Var14 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                int i115 = i114;
                                return (ut5Var14 == null || (j83Var3 = (j83) ut5Var14.p(n00Var, Integer.valueOf(i115))) == null) ? (j83) ut5Var13.p(n00Var, Integer.valueOf(i115)) : j83Var3;
                            }
                            if (zBooleanValue) {
                                ya6 ya6Var = ya6.E;
                                fsfVar18.getClass();
                                v5a v5aVar2 = (v5a) ql2.T0(fsfVar18.d);
                                if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                    map5 = map3;
                                }
                                Object obj6 = map5.get(ya6Var.toString());
                                if (obj6 == null) {
                                    obj6 = null;
                                }
                                gt5 gt5Var111113 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                return (gt5Var111113 == null || (j83Var2 = (j83) gt5Var111113.j(n00Var)) == null) ? (j83) gt5Var111110.j(n00Var) : j83Var2;
                            }
                            xe8 xe8Var = xe8.T;
                            fsfVar18.getClass();
                            v5a v5aVar3 = (v5a) ql2.T0(fsfVar18.d);
                            if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                map5 = map2;
                            }
                            Object obj7 = map5.get(xe8Var.toString());
                            if (obj7 == null) {
                                obj7 = null;
                            }
                            gt5 gt5Var111114 = bki.K(1, obj7) ? (gt5) obj7 : null;
                            return (gt5Var111114 == null || (j83Var = (j83) gt5Var111114.j(n00Var)) == null) ? (j83) gt5Var111111.j(n00Var) : j83Var;
                        }
                    };
                    uu5Var.t0(gt5Var111112);
                    objT = gt5Var111112;
                }
                gt5 gt5Var111113 = (gt5) objT;
                final o1d o1dVar6 = new o1d();
                zG = uu5Var.g(gt5Var111113) | uu5Var.d(r26) | uu5Var.i(ja3Var);
                objT2 = uu5Var.T();
                if (zG) {
                    jy1Var = jy1Var2;
                    if (objT2 == jy1Var) {
                    }
                    gt5 gt5Var111114 = (gt5) objT2;
                    objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new mn6((byte) 27);
                        uu5Var.t0(objT3);
                    }
                    r10 = uu5Var;
                    jy1 jy1Var13 = jy1Var;
                    rn3.a(qgiVar, sr9Var, gt5Var111114, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                        @Override // defpackage.wt5
                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                            Object obj8 = (m00) obj4;
                            fsf fsfVar18 = (fsf) obj5;
                            uu5 uu5Var2 = (uu5) obj6;
                            ((Integer) obj7).getClass();
                            qgi qgiVar111 = qgiVar;
                            e03 e03VarU = bn1.U((e77.i(qgiVar111.a.q(), qgiVar111.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                            Object objT15 = uu5Var2.T();
                            if (objT15 == a13.a) {
                                uu5Var2.t0(obj8);
                            } else {
                                obj8 = objT15;
                            }
                            o1d o1dVar7 = o1dVar6;
                            o1dVar7.q = (m00) obj8;
                            ggc ggcVarA = ua8.a.a(e03VarU);
                            zk4 zk4Var11 = rb8.a;
                            Object obj9 = o1dVar7.q;
                            if (obj9 != null) {
                                ick.d(new ggc[]{ggcVarA, zk4Var11.a((m00) obj9), noe.a.a(fsfVar18), kod.a.a(jk8.R(new e10(fsfVar18), map))}, ul8.N(-1734941436, new om5(fsfVar18, (byte) 11), uu5Var2), uu5Var2, 56);
                                return woi.a;
                            }
                            e77.X("animatedContentScope");
                            throw null;
                        }
                    }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                    zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                    objT4 = r10.T();
                    if (zG2) {
                        qgi qgiVar111 = qgiVar;
                        ja3 ja3Var111 = ja3Var;
                        oy0 oy0Var110 = new oy0((Object) qgiVar111, (Object) mzfVar, (Object) k3aVar, ja3Var111, (byte) 17);
                        qgiVar = qgiVar111;
                        r7 = ja3Var111;
                        r10.t0(oy0Var110);
                        objT4 = oy0Var110;
                    } else {
                        qgi qgiVar112 = qgiVar;
                        ja3 ja3Var112 = ja3Var;
                        oy0 oy0Var111 = new oy0((Object) qgiVar112, (Object) mzfVar, (Object) k3aVar, ja3Var112, (byte) 17);
                        qgiVar = qgiVar112;
                        r7 = ja3Var112;
                        r10.t0(oy0Var111);
                        objT4 = oy0Var111;
                    }
                    jn4.h((ut5) objT4, r10, qgiVar);
                    w2Var = tl8.q(kzfVar).c;
                    size = w2Var.size() - 1;
                    r9 = r10;
                    if (size >= 0) {
                        if (w2Var.get(size) == null) {
                            w46.o();
                            return;
                        }
                        r10.f0(43486632, r7);
                        if (e77.i(ql2.M0(arrayList4), r7)) {
                            ds7Var = ds7.w;
                        } else {
                            ds7Var = ds7.v;
                        }
                        bn1.U(ds7Var, r10);
                        ua8.a.getClass();
                        zk4 zk4Var11 = kod.a;
                        throw r7;
                    }
                } else {
                    jy1Var = jy1Var2;
                }
                objT2 = new p5a(gt5Var111113, f3, (byte) 0);
                uu5Var.t0(objT2);
                gt5 gt5Var111115 = (gt5) objT2;
                objT3 = uu5Var.T();
                if (objT3 == jy1Var) {
                    objT3 = new mn6((byte) 27);
                    uu5Var.t0(objT3);
                }
                r10 = uu5Var;
                jy1 jy1Var14 = jy1Var;
                rn3.a(qgiVar, sr9Var, gt5Var111115, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                    @Override // defpackage.wt5
                    public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                        Object obj8 = (m00) obj4;
                        fsf fsfVar18 = (fsf) obj5;
                        uu5 uu5Var2 = (uu5) obj6;
                        ((Integer) obj7).getClass();
                        qgi qgiVar113 = qgiVar;
                        e03 e03VarU = bn1.U((e77.i(qgiVar113.a.q(), qgiVar113.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                        Object objT15 = uu5Var2.T();
                        if (objT15 == a13.a) {
                            uu5Var2.t0(obj8);
                        } else {
                            obj8 = objT15;
                        }
                        o1d o1dVar7 = o1dVar6;
                        o1dVar7.q = (m00) obj8;
                        ggc ggcVarA = ua8.a.a(e03VarU);
                        zk4 zk4Var12 = rb8.a;
                        Object obj9 = o1dVar7.q;
                        if (obj9 != null) {
                            ick.d(new ggc[]{ggcVarA, zk4Var12.a((m00) obj9), noe.a.a(fsfVar18), kod.a.a(jk8.R(new e10(fsfVar18), map))}, ul8.N(-1734941436, new om5(fsfVar18, (byte) 11), uu5Var2), uu5Var2, 56);
                            return woi.a;
                        }
                        e77.X("animatedContentScope");
                        throw null;
                    }
                }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                objT4 = r10.T();
                if (zG2) {
                    qgi qgiVar113 = qgiVar;
                    ja3 ja3Var113 = ja3Var;
                    oy0 oy0Var112 = new oy0((Object) qgiVar113, (Object) mzfVar, (Object) k3aVar, ja3Var113, (byte) 17);
                    qgiVar = qgiVar113;
                    r7 = ja3Var113;
                    r10.t0(oy0Var112);
                    objT4 = oy0Var112;
                } else {
                    qgi qgiVar114 = qgiVar;
                    ja3 ja3Var114 = ja3Var;
                    oy0 oy0Var113 = new oy0((Object) qgiVar114, (Object) mzfVar, (Object) k3aVar, ja3Var114, (byte) 17);
                    qgiVar = qgiVar114;
                    r7 = ja3Var114;
                    r10.t0(oy0Var113);
                    objT4 = oy0Var113;
                }
                jn4.h((ut5) objT4, r10, qgiVar);
                w2Var = tl8.q(kzfVar).c;
                size = w2Var.size() - 1;
                r9 = r10;
                if (size >= 0) {
                    if (w2Var.get(size) == null) {
                        w46.o();
                        return;
                    }
                    r10.f0(43486632, r7);
                    if (e77.i(ql2.M0(arrayList4), r7)) {
                        ds7Var = ds7.w;
                    } else {
                        ds7Var = ds7.v;
                    }
                    bn1.U(ds7Var, r10);
                    ua8.a.getClass();
                    zk4 zk4Var12 = kod.a;
                    throw r7;
                }
            } else {
                gt5Var3 = gt5Var2;
            }
            if ((i4 & 1572864) == 1048576) {
                z4 = true;
            } else {
                z4 = false;
            }
            boolean z114 = zH3 | z4;
            if (((i4 & 458752) ^ 196608) > i2) {
                gt5Var4 = gt5Var;
                if (!uu5Var.g(gt5Var4)) {
                }
                z5 = z114 | z6;
                objT = uu5Var.T();
                if (z5) {
                    final boolean z115 = z8;
                    final fsf fsfVar18 = fsfVar6;
                    final ut5 ut5Var14 = ut5Var2;
                    final gt5 gt5Var111116 = gt5Var3;
                    final gt5 gt5Var111117 = gt5Var4;
                    final int i115 = iB;
                    gt5 gt5Var111118 = new gt5() { // from class: o5a
                        @Override // defpackage.gt5
                        public final Object j(Object obj4) {
                            j83 j83Var;
                            Map map2;
                            j83 j83Var2;
                            Map map3;
                            j83 j83Var3;
                            Map map4;
                            n00 n00Var = (n00) obj4;
                            Map map5 = np4.q;
                            boolean z116 = z115;
                            fsf fsfVar19 = fsfVar18;
                            if (z116) {
                                fsfVar19.getClass();
                                v5a v5aVar = (v5a) ql2.T0(fsfVar19.d);
                                if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                    map5 = map4;
                                }
                                Object obj5 = map5.get(pp6.G.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                ut5 ut5Var15 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                int i116 = i115;
                                return (ut5Var15 == null || (j83Var3 = (j83) ut5Var15.p(n00Var, Integer.valueOf(i116))) == null) ? (j83) ut5Var14.p(n00Var, Integer.valueOf(i116)) : j83Var3;
                            }
                            if (zBooleanValue) {
                                ya6 ya6Var = ya6.E;
                                fsfVar19.getClass();
                                v5a v5aVar2 = (v5a) ql2.T0(fsfVar19.d);
                                if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                    map5 = map3;
                                }
                                Object obj6 = map5.get(ya6Var.toString());
                                if (obj6 == null) {
                                    obj6 = null;
                                }
                                gt5 gt5Var111119 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                return (gt5Var111119 == null || (j83Var2 = (j83) gt5Var111119.j(n00Var)) == null) ? (j83) gt5Var111116.j(n00Var) : j83Var2;
                            }
                            xe8 xe8Var = xe8.T;
                            fsfVar19.getClass();
                            v5a v5aVar3 = (v5a) ql2.T0(fsfVar19.d);
                            if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                map5 = map2;
                            }
                            Object obj7 = map5.get(xe8Var.toString());
                            if (obj7 == null) {
                                obj7 = null;
                            }
                            gt5 gt5Var1111110 = bki.K(1, obj7) ? (gt5) obj7 : null;
                            return (gt5Var1111110 == null || (j83Var = (j83) gt5Var1111110.j(n00Var)) == null) ? (j83) gt5Var111117.j(n00Var) : j83Var;
                        }
                    };
                    uu5Var.t0(gt5Var111118);
                    objT = gt5Var111118;
                } else {
                    final boolean z116 = z8;
                    final fsf fsfVar19 = fsfVar6;
                    final ut5 ut5Var15 = ut5Var2;
                    final gt5 gt5Var111119 = gt5Var3;
                    final gt5 gt5Var1111110 = gt5Var4;
                    final int i116 = iB;
                    gt5 gt5Var1111111 = new gt5() { // from class: o5a
                        @Override // defpackage.gt5
                        public final Object j(Object obj4) {
                            j83 j83Var;
                            Map map2;
                            j83 j83Var2;
                            Map map3;
                            j83 j83Var3;
                            Map map4;
                            n00 n00Var = (n00) obj4;
                            Map map5 = np4.q;
                            boolean z117 = z116;
                            fsf fsfVar110 = fsfVar19;
                            if (z117) {
                                fsfVar110.getClass();
                                v5a v5aVar = (v5a) ql2.T0(fsfVar110.d);
                                if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                    map5 = map4;
                                }
                                Object obj5 = map5.get(pp6.G.toString());
                                if (obj5 == null) {
                                    obj5 = null;
                                }
                                ut5 ut5Var16 = bki.K(2, obj5) ? (ut5) obj5 : null;
                                int i117 = i116;
                                return (ut5Var16 == null || (j83Var3 = (j83) ut5Var16.p(n00Var, Integer.valueOf(i117))) == null) ? (j83) ut5Var15.p(n00Var, Integer.valueOf(i117)) : j83Var3;
                            }
                            if (zBooleanValue) {
                                ya6 ya6Var = ya6.E;
                                fsfVar110.getClass();
                                v5a v5aVar2 = (v5a) ql2.T0(fsfVar110.d);
                                if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                    map5 = map3;
                                }
                                Object obj6 = map5.get(ya6Var.toString());
                                if (obj6 == null) {
                                    obj6 = null;
                                }
                                gt5 gt5Var1111112 = bki.K(1, obj6) ? (gt5) obj6 : null;
                                return (gt5Var1111112 == null || (j83Var2 = (j83) gt5Var1111112.j(n00Var)) == null) ? (j83) gt5Var111119.j(n00Var) : j83Var2;
                            }
                            xe8 xe8Var = xe8.T;
                            fsfVar110.getClass();
                            v5a v5aVar3 = (v5a) ql2.T0(fsfVar110.d);
                            if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                                map5 = map2;
                            }
                            Object obj7 = map5.get(xe8Var.toString());
                            if (obj7 == null) {
                                obj7 = null;
                            }
                            gt5 gt5Var1111113 = bki.K(1, obj7) ? (gt5) obj7 : null;
                            return (gt5Var1111113 == null || (j83Var = (j83) gt5Var1111113.j(n00Var)) == null) ? (j83) gt5Var1111110.j(n00Var) : j83Var;
                        }
                    };
                    uu5Var.t0(gt5Var1111111);
                    objT = gt5Var1111111;
                }
                gt5 gt5Var1111112 = (gt5) objT;
                final o1d o1dVar7 = new o1d();
                zG = uu5Var.g(gt5Var1111112) | uu5Var.d(r26) | uu5Var.i(ja3Var);
                objT2 = uu5Var.T();
                if (zG) {
                    jy1Var = jy1Var2;
                    if (objT2 == jy1Var) {
                    }
                    gt5 gt5Var1111113 = (gt5) objT2;
                    objT3 = uu5Var.T();
                    if (objT3 == jy1Var) {
                        objT3 = new mn6((byte) 27);
                        uu5Var.t0(objT3);
                    }
                    r10 = uu5Var;
                    jy1 jy1Var15 = jy1Var;
                    rn3.a(qgiVar, sr9Var, gt5Var1111113, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                        @Override // defpackage.wt5
                        public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                            Object obj8 = (m00) obj4;
                            fsf fsfVar110 = (fsf) obj5;
                            uu5 uu5Var2 = (uu5) obj6;
                            ((Integer) obj7).getClass();
                            qgi qgiVar115 = qgiVar;
                            e03 e03VarU = bn1.U((e77.i(qgiVar115.a.q(), qgiVar115.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                            Object objT15 = uu5Var2.T();
                            if (objT15 == a13.a) {
                                uu5Var2.t0(obj8);
                            } else {
                                obj8 = objT15;
                            }
                            o1d o1dVar8 = o1dVar7;
                            o1dVar8.q = (m00) obj8;
                            ggc ggcVarA = ua8.a.a(e03VarU);
                            zk4 zk4Var13 = rb8.a;
                            Object obj9 = o1dVar8.q;
                            if (obj9 != null) {
                                ick.d(new ggc[]{ggcVarA, zk4Var13.a((m00) obj9), noe.a.a(fsfVar110), kod.a.a(jk8.R(new e10(fsfVar110), map))}, ul8.N(-1734941436, new om5(fsfVar110, (byte) 11), uu5Var2), uu5Var2, 56);
                                return woi.a;
                            }
                            e77.X("animatedContentScope");
                            throw null;
                        }
                    }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                    zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                    objT4 = r10.T();
                    if (zG2) {
                        qgi qgiVar115 = qgiVar;
                        ja3 ja3Var115 = ja3Var;
                        oy0 oy0Var114 = new oy0((Object) qgiVar115, (Object) mzfVar, (Object) k3aVar, ja3Var115, (byte) 17);
                        qgiVar = qgiVar115;
                        r7 = ja3Var115;
                        r10.t0(oy0Var114);
                        objT4 = oy0Var114;
                    } else {
                        qgi qgiVar116 = qgiVar;
                        ja3 ja3Var116 = ja3Var;
                        oy0 oy0Var115 = new oy0((Object) qgiVar116, (Object) mzfVar, (Object) k3aVar, ja3Var116, (byte) 17);
                        qgiVar = qgiVar116;
                        r7 = ja3Var116;
                        r10.t0(oy0Var115);
                        objT4 = oy0Var115;
                    }
                    jn4.h((ut5) objT4, r10, qgiVar);
                    w2Var = tl8.q(kzfVar).c;
                    size = w2Var.size() - 1;
                    r9 = r10;
                    if (size >= 0) {
                        if (w2Var.get(size) == null) {
                            w46.o();
                            return;
                        }
                        r10.f0(43486632, r7);
                        if (e77.i(ql2.M0(arrayList4), r7)) {
                            ds7Var = ds7.w;
                        } else {
                            ds7Var = ds7.v;
                        }
                        bn1.U(ds7Var, r10);
                        ua8.a.getClass();
                        zk4 zk4Var13 = kod.a;
                        throw r7;
                    }
                } else {
                    jy1Var = jy1Var2;
                }
                objT2 = new p5a(gt5Var1111112, f3, (byte) 0);
                uu5Var.t0(objT2);
                gt5 gt5Var1111114 = (gt5) objT2;
                objT3 = uu5Var.T();
                if (objT3 == jy1Var) {
                    objT3 = new mn6((byte) 27);
                    uu5Var.t0(objT3);
                }
                r10 = uu5Var;
                jy1 jy1Var16 = jy1Var;
                rn3.a(qgiVar, sr9Var, gt5Var1111114, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                    @Override // defpackage.wt5
                    public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                        Object obj8 = (m00) obj4;
                        fsf fsfVar110 = (fsf) obj5;
                        uu5 uu5Var2 = (uu5) obj6;
                        ((Integer) obj7).getClass();
                        qgi qgiVar117 = qgiVar;
                        e03 e03VarU = bn1.U((e77.i(qgiVar117.a.q(), qgiVar117.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                        Object objT15 = uu5Var2.T();
                        if (objT15 == a13.a) {
                            uu5Var2.t0(obj8);
                        } else {
                            obj8 = objT15;
                        }
                        o1d o1dVar8 = o1dVar7;
                        o1dVar8.q = (m00) obj8;
                        ggc ggcVarA = ua8.a.a(e03VarU);
                        zk4 zk4Var14 = rb8.a;
                        Object obj9 = o1dVar8.q;
                        if (obj9 != null) {
                            ick.d(new ggc[]{ggcVarA, zk4Var14.a((m00) obj9), noe.a.a(fsfVar110), kod.a.a(jk8.R(new e10(fsfVar110), map))}, ul8.N(-1734941436, new om5(fsfVar110, (byte) 11), uu5Var2), uu5Var2, 56);
                            return woi.a;
                        }
                        e77.X("animatedContentScope");
                        throw null;
                    }
                }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                objT4 = r10.T();
                if (zG2) {
                    qgi qgiVar117 = qgiVar;
                    ja3 ja3Var117 = ja3Var;
                    oy0 oy0Var116 = new oy0((Object) qgiVar117, (Object) mzfVar, (Object) k3aVar, ja3Var117, (byte) 17);
                    qgiVar = qgiVar117;
                    r7 = ja3Var117;
                    r10.t0(oy0Var116);
                    objT4 = oy0Var116;
                } else {
                    qgi qgiVar118 = qgiVar;
                    ja3 ja3Var118 = ja3Var;
                    oy0 oy0Var117 = new oy0((Object) qgiVar118, (Object) mzfVar, (Object) k3aVar, ja3Var118, (byte) 17);
                    qgiVar = qgiVar118;
                    r7 = ja3Var118;
                    r10.t0(oy0Var117);
                    objT4 = oy0Var117;
                }
                jn4.h((ut5) objT4, r10, qgiVar);
                w2Var = tl8.q(kzfVar).c;
                size = w2Var.size() - 1;
                r9 = r10;
                if (size >= 0) {
                    if (w2Var.get(size) == null) {
                        w46.o();
                        return;
                    }
                    r10.f0(43486632, r7);
                    if (e77.i(ql2.M0(arrayList4), r7)) {
                        ds7Var = ds7.w;
                    } else {
                        ds7Var = ds7.v;
                    }
                    bn1.U(ds7Var, r10);
                    ua8.a.getClass();
                    zk4 zk4Var14 = kod.a;
                    throw r7;
                }
            } else {
                gt5Var4 = gt5Var;
            }
            if ((i4 & 196608) != i2) {
                z6 = false;
            }
            z5 = z114 | z6;
            objT = uu5Var.T();
            if (z5) {
                final boolean z117 = z8;
                final fsf fsfVar110 = fsfVar6;
                final ut5 ut5Var16 = ut5Var2;
                final gt5 gt5Var1111115 = gt5Var3;
                final gt5 gt5Var1111116 = gt5Var4;
                final int i117 = iB;
                gt5 gt5Var1111117 = new gt5() { // from class: o5a
                    @Override // defpackage.gt5
                    public final Object j(Object obj4) {
                        j83 j83Var;
                        Map map2;
                        j83 j83Var2;
                        Map map3;
                        j83 j83Var3;
                        Map map4;
                        n00 n00Var = (n00) obj4;
                        Map map5 = np4.q;
                        boolean z118 = z117;
                        fsf fsfVar111 = fsfVar110;
                        if (z118) {
                            fsfVar111.getClass();
                            v5a v5aVar = (v5a) ql2.T0(fsfVar111.d);
                            if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                map5 = map4;
                            }
                            Object obj5 = map5.get(pp6.G.toString());
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            ut5 ut5Var17 = bki.K(2, obj5) ? (ut5) obj5 : null;
                            int i118 = i117;
                            return (ut5Var17 == null || (j83Var3 = (j83) ut5Var17.p(n00Var, Integer.valueOf(i118))) == null) ? (j83) ut5Var16.p(n00Var, Integer.valueOf(i118)) : j83Var3;
                        }
                        if (zBooleanValue) {
                            ya6 ya6Var = ya6.E;
                            fsfVar111.getClass();
                            v5a v5aVar2 = (v5a) ql2.T0(fsfVar111.d);
                            if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                map5 = map3;
                            }
                            Object obj6 = map5.get(ya6Var.toString());
                            if (obj6 == null) {
                                obj6 = null;
                            }
                            gt5 gt5Var1111118 = bki.K(1, obj6) ? (gt5) obj6 : null;
                            return (gt5Var1111118 == null || (j83Var2 = (j83) gt5Var1111118.j(n00Var)) == null) ? (j83) gt5Var1111115.j(n00Var) : j83Var2;
                        }
                        xe8 xe8Var = xe8.T;
                        fsfVar111.getClass();
                        v5a v5aVar3 = (v5a) ql2.T0(fsfVar111.d);
                        if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                            map5 = map2;
                        }
                        Object obj7 = map5.get(xe8Var.toString());
                        if (obj7 == null) {
                            obj7 = null;
                        }
                        gt5 gt5Var1111119 = bki.K(1, obj7) ? (gt5) obj7 : null;
                        return (gt5Var1111119 == null || (j83Var = (j83) gt5Var1111119.j(n00Var)) == null) ? (j83) gt5Var1111116.j(n00Var) : j83Var;
                    }
                };
                uu5Var.t0(gt5Var1111117);
                objT = gt5Var1111117;
            } else {
                final boolean z118 = z8;
                final fsf fsfVar111 = fsfVar6;
                final ut5 ut5Var17 = ut5Var2;
                final gt5 gt5Var1111118 = gt5Var3;
                final gt5 gt5Var1111119 = gt5Var4;
                final int i118 = iB;
                gt5 gt5Var11111110 = new gt5() { // from class: o5a
                    @Override // defpackage.gt5
                    public final Object j(Object obj4) {
                        j83 j83Var;
                        Map map2;
                        j83 j83Var2;
                        Map map3;
                        j83 j83Var3;
                        Map map4;
                        n00 n00Var = (n00) obj4;
                        Map map5 = np4.q;
                        boolean z119 = z118;
                        fsf fsfVar112 = fsfVar111;
                        if (z119) {
                            fsfVar112.getClass();
                            v5a v5aVar = (v5a) ql2.T0(fsfVar112.d);
                            if (v5aVar != null && (map4 = v5aVar.c) != null) {
                                map5 = map4;
                            }
                            Object obj5 = map5.get(pp6.G.toString());
                            if (obj5 == null) {
                                obj5 = null;
                            }
                            ut5 ut5Var18 = bki.K(2, obj5) ? (ut5) obj5 : null;
                            int i119 = i118;
                            return (ut5Var18 == null || (j83Var3 = (j83) ut5Var18.p(n00Var, Integer.valueOf(i119))) == null) ? (j83) ut5Var17.p(n00Var, Integer.valueOf(i119)) : j83Var3;
                        }
                        if (zBooleanValue) {
                            ya6 ya6Var = ya6.E;
                            fsfVar112.getClass();
                            v5a v5aVar2 = (v5a) ql2.T0(fsfVar112.d);
                            if (v5aVar2 != null && (map3 = v5aVar2.c) != null) {
                                map5 = map3;
                            }
                            Object obj6 = map5.get(ya6Var.toString());
                            if (obj6 == null) {
                                obj6 = null;
                            }
                            gt5 gt5Var11111111 = bki.K(1, obj6) ? (gt5) obj6 : null;
                            return (gt5Var11111111 == null || (j83Var2 = (j83) gt5Var11111111.j(n00Var)) == null) ? (j83) gt5Var1111118.j(n00Var) : j83Var2;
                        }
                        xe8 xe8Var = xe8.T;
                        fsfVar112.getClass();
                        v5a v5aVar3 = (v5a) ql2.T0(fsfVar112.d);
                        if (v5aVar3 != null && (map2 = v5aVar3.c) != null) {
                            map5 = map2;
                        }
                        Object obj7 = map5.get(xe8Var.toString());
                        if (obj7 == null) {
                            obj7 = null;
                        }
                        gt5 gt5Var11111112 = bki.K(1, obj7) ? (gt5) obj7 : null;
                        return (gt5Var11111112 == null || (j83Var = (j83) gt5Var11111112.j(n00Var)) == null) ? (j83) gt5Var1111119.j(n00Var) : j83Var;
                    }
                };
                uu5Var.t0(gt5Var11111110);
                objT = gt5Var11111110;
            }
            gt5 gt5Var11111111 = (gt5) objT;
            final o1d o1dVar8 = new o1d();
            zG = uu5Var.g(gt5Var11111111) | uu5Var.d(r26) | uu5Var.i(ja3Var);
            objT2 = uu5Var.T();
            if (zG) {
                jy1Var = jy1Var2;
                if (objT2 == jy1Var) {
                }
                gt5 gt5Var11111112 = (gt5) objT2;
                objT3 = uu5Var.T();
                if (objT3 == jy1Var) {
                    objT3 = new mn6((byte) 27);
                    uu5Var.t0(objT3);
                }
                r10 = uu5Var;
                jy1 jy1Var17 = jy1Var;
                rn3.a(qgiVar, sr9Var, gt5Var11111112, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                    @Override // defpackage.wt5
                    public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                        Object obj8 = (m00) obj4;
                        fsf fsfVar112 = (fsf) obj5;
                        uu5 uu5Var2 = (uu5) obj6;
                        ((Integer) obj7).getClass();
                        qgi qgiVar119 = qgiVar;
                        e03 e03VarU = bn1.U((e77.i(qgiVar119.a.q(), qgiVar119.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                        Object objT15 = uu5Var2.T();
                        if (objT15 == a13.a) {
                            uu5Var2.t0(obj8);
                        } else {
                            obj8 = objT15;
                        }
                        o1d o1dVar9 = o1dVar8;
                        o1dVar9.q = (m00) obj8;
                        ggc ggcVarA = ua8.a.a(e03VarU);
                        zk4 zk4Var15 = rb8.a;
                        Object obj9 = o1dVar9.q;
                        if (obj9 != null) {
                            ick.d(new ggc[]{ggcVarA, zk4Var15.a((m00) obj9), noe.a.a(fsfVar112), kod.a.a(jk8.R(new e10(fsfVar112), map))}, ul8.N(-1734941436, new om5(fsfVar112, (byte) 11), uu5Var2), uu5Var2, 56);
                            return woi.a;
                        }
                        e77.X("animatedContentScope");
                        throw null;
                    }
                }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
                zG2 = r10.g(qgiVar) | r10.i(k3aVar);
                objT4 = r10.T();
                if (zG2) {
                    qgi qgiVar119 = qgiVar;
                    ja3 ja3Var119 = ja3Var;
                    oy0 oy0Var118 = new oy0((Object) qgiVar119, (Object) mzfVar, (Object) k3aVar, ja3Var119, (byte) 17);
                    qgiVar = qgiVar119;
                    r7 = ja3Var119;
                    r10.t0(oy0Var118);
                    objT4 = oy0Var118;
                } else {
                    qgi qgiVar1110 = qgiVar;
                    ja3 ja3Var1110 = ja3Var;
                    oy0 oy0Var119 = new oy0((Object) qgiVar1110, (Object) mzfVar, (Object) k3aVar, ja3Var1110, (byte) 17);
                    qgiVar = qgiVar1110;
                    r7 = ja3Var1110;
                    r10.t0(oy0Var119);
                    objT4 = oy0Var119;
                }
                jn4.h((ut5) objT4, r10, qgiVar);
                w2Var = tl8.q(kzfVar).c;
                size = w2Var.size() - 1;
                r9 = r10;
                if (size >= 0) {
                    if (w2Var.get(size) == null) {
                        w46.o();
                        return;
                    }
                    r10.f0(43486632, r7);
                    if (e77.i(ql2.M0(arrayList4), r7)) {
                        ds7Var = ds7.w;
                    } else {
                        ds7Var = ds7.v;
                    }
                    bn1.U(ds7Var, r10);
                    ua8.a.getClass();
                    zk4 zk4Var15 = kod.a;
                    throw r7;
                }
            } else {
                jy1Var = jy1Var2;
            }
            objT2 = new p5a(gt5Var11111111, f3, (byte) 0);
            uu5Var.t0(objT2);
            gt5 gt5Var11111113 = (gt5) objT2;
            objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = new mn6((byte) 27);
                uu5Var.t0(objT3);
            }
            r10 = uu5Var;
            jy1 jy1Var18 = jy1Var;
            rn3.a(qgiVar, sr9Var, gt5Var11111113, rg1Var, (gt5) objT3, ul8.N(-1167420988, new wt5() { // from class: q5a
                @Override // defpackage.wt5
                public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                    Object obj8 = (m00) obj4;
                    fsf fsfVar112 = (fsf) obj5;
                    uu5 uu5Var2 = (uu5) obj6;
                    ((Integer) obj7).getClass();
                    qgi qgiVar1111 = qgiVar;
                    e03 e03VarU = bn1.U((e77.i(qgiVar1111.a.q(), qgiVar1111.c.getValue()) && kzfVar.isEmpty()) ? ds7.w : ds7.v, uu5Var2);
                    Object objT15 = uu5Var2.T();
                    if (objT15 == a13.a) {
                        uu5Var2.t0(obj8);
                    } else {
                        obj8 = objT15;
                    }
                    o1d o1dVar9 = o1dVar8;
                    o1dVar9.q = (m00) obj8;
                    ggc ggcVarA = ua8.a.a(e03VarU);
                    zk4 zk4Var16 = rb8.a;
                    Object obj9 = o1dVar9.q;
                    if (obj9 != null) {
                        ick.d(new ggc[]{ggcVarA, zk4Var16.a((m00) obj9), noe.a.a(fsfVar112), kod.a.a(jk8.R(new e10(fsfVar112), map))}, ul8.N(-1734941436, new om5(fsfVar112, (byte) 11), uu5Var2), uu5Var2, 56);
                        return woi.a;
                    }
                    e77.X("animatedContentScope");
                    throw null;
                }
            }, uu5Var), r10, ((i4 >> 3) & 112) | 221184 | (i4 & 7168));
            zG2 = r10.g(qgiVar) | r10.i(k3aVar);
            objT4 = r10.T();
            if (zG2) {
                qgi qgiVar1111 = qgiVar;
                ja3 ja3Var1111 = ja3Var;
                oy0 oy0Var1110 = new oy0((Object) qgiVar1111, (Object) mzfVar, (Object) k3aVar, ja3Var1111, (byte) 17);
                qgiVar = qgiVar1111;
                r7 = ja3Var1111;
                r10.t0(oy0Var1110);
                objT4 = oy0Var1110;
            } else {
                qgi qgiVar1112 = qgiVar;
                ja3 ja3Var1112 = ja3Var;
                oy0 oy0Var1111 = new oy0((Object) qgiVar1112, (Object) mzfVar, (Object) k3aVar, ja3Var1112, (byte) 17);
                qgiVar = qgiVar1112;
                r7 = ja3Var1112;
                r10.t0(oy0Var1111);
                objT4 = oy0Var1111;
            }
            jn4.h((ut5) objT4, r10, qgiVar);
            w2Var = tl8.q(kzfVar).c;
            size = w2Var.size() - 1;
            r9 = r10;
            if (size >= 0) {
                if (w2Var.get(size) == null) {
                    w46.o();
                    return;
                }
                r10.f0(43486632, r7);
                if (e77.i(ql2.M0(arrayList4), r7)) {
                    ds7Var = ds7.w;
                } else {
                    ds7Var = ds7.v;
                }
                bn1.U(ds7Var, r10);
                ua8.a.getClass();
                zk4 zk4Var16 = kod.a;
                throw r7;
            }
        } else {
            uu5 uu5Var2 = uu5Var;
            uu5Var2.b0();
            r9 = uu5Var2;
        }
        f0d f0dVarW = r9.w();
        if (f0dVarW != null) {
            f0dVarW.d = new i00(lodVar, n6aVar, sr9Var, rg1Var, gt5Var, gt5Var2, ut5Var, i);
        }
    }

    public static final apk k0(Object obj, Object obj2) {
        apk apkVarC = (apk) obj;
        apk apkVar = (apk) obj2;
        if (!apkVar.isEmpty()) {
            if (!apkVarC.f()) {
                apkVarC = apkVarC.c();
            }
            apkVarC.b(apkVar);
        }
        return apkVarC;
    }

    public static final void l(final ArrayList arrayList, final sr9 sr9Var, final rg1 rg1Var, final List list, final List list2, final gt5 gt5Var, final gt5 gt5Var2, final ut5 ut5Var, final et5 et5Var, uu5 uu5Var, final int i, final int i2) {
        int i3;
        int i4;
        uu5Var.k0(-1914095277);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(arrayList) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.g(rg1Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.i(list) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(list2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i3 |= uu5Var.g(null) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i3 |= uu5Var.i(null) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i3 |= uu5Var.i(gt5Var2) ? 67108864 : 33554432;
        }
        if ((805306368 & i) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (uu5Var.i(et5Var) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if (uu5Var.Y(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 3) == 2) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            if (arrayList.isEmpty()) {
                ds.i("NavDisplay entries cannot be empty");
                return;
            }
            int i5 = i3 >> 6;
            int i6 = (i3 & 14) | (i5 & 112) | (i5 & 896) | (i5 & 7168) | ((i4 << 12) & 57344);
            tl8.N(et5Var, uu5Var);
            uu5Var.i0(-984503628);
            uu5Var.r(false);
            zk4 zk4Var = kod.a;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                mzf mzfVar = new mzf();
                objT = new jod(new pn6(mzfVar, (byte) 29), new cz2(-1714993007, true, new gv0((Object) mzfVar, (byte) 7)));
                uu5Var.t0(objT);
            }
            char c2 = 3;
            ArrayList arrayListJ0 = s06.j0(arrayList, ze0.M0(new w5a[]{null, (jod) objT, new w5a(new mn6((byte) 28), ul8.N(1077673004, new gv0((Object) tl8.N(arrayList, uu5Var), (byte) 0), uu5Var))}), uu5Var, i6 & 14);
            boolean zG = uu5Var.g(ql2.y1(list)) | uu5Var.g(arrayListJ0);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                ArrayList arrayListR = bn1.R(bv3.H(arrayListJ0, list, list2));
                ql2.S0(arrayListR);
                List listH0 = ql2.H0(arrayListR);
                ArrayList arrayList2 = new ArrayList(listH0.size());
                if (listH0.size() > 0) {
                    ((fsf) listH0.get(0)).getClass();
                    w46.o();
                    return;
                }
                fsf fsfVar = (fsf) ql2.S0(arrayListR);
                ArrayList arrayListR2 = bn1.R(fsfVar);
                while (true) {
                    fsf fsfVar2 = (fsf) ql2.M0(arrayListR2);
                    List list3 = fsfVar2 != null ? fsfVar2.c : null;
                    if (list3 != null && !list3.isEmpty()) {
                        arrayListR2.add(0, bv3.H(list3, list, list2));
                    }
                    if (list3 == null || list3.isEmpty()) {
                        break;
                    } else {
                        c2 = c2;
                    }
                }
                arrayListR2.remove(fsfVar);
                Object lodVar = new lod(arrayListJ0, arrayList2, fsfVar, arrayListR2);
                uu5Var.t0(lodVar);
                objT2 = lodVar;
            }
            lod lodVar2 = (lod) objT2;
            n6a n6aVarK = i53.K(lodVar2, uu5Var);
            ul8.h(lodVar2, n6aVarK, null, et5Var, uu5Var, (i4 << 9) & 7168);
            k(lodVar2, n6aVarK, sr9Var, rg1Var, gt5Var, gt5Var2, ut5Var, uu5Var, ((i3 << 3) & 8064) | (i5 & 57344) | (i5 & 458752) | (i5 & 3670016) | (i5 & 29360128));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: n5a
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    v76.l(arrayList, sr9Var, rg1Var, list, list2, gt5Var, gt5Var2, ut5Var, et5Var, (uu5) obj2, nal.K(i | 1), nal.K(i2));
                    return woi.a;
                }
            };
        }
    }

    public static final void m(final List list, sr9 sr9Var, rg1 rg1Var, final et5 et5Var, final List list2, List list3, List list4, final gt5 gt5Var, final gt5 gt5Var2, final ut5 ut5Var, final ju0 ju0Var, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        final rg1 rg1Var2;
        final List list5;
        final List list6;
        int i2;
        rg1 rg1Var3;
        sr9 sr9Var3;
        List list7;
        List list8;
        ArrayList arrayList;
        uu5Var.k0(1398581072);
        int i3 = i | (uu5Var.i(list) ? 4 : 2) | 432 | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(list2) ? 16384 : 8192) | 114884608;
        int i4 = 54 | (uu5Var.i(ju0Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, ((306783379 & i3) == 306783378 && (i4 & 147) == 146) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                rg1 rg1Var4 = xe8.u;
                List listN = bn1.N(new gsf());
                i2 = i3 & (-458753);
                rg1Var3 = rg1Var4;
                sr9Var3 = pr9.q;
                list7 = listN;
                list8 = mp4.q;
            } else {
                uu5Var.b0();
                i2 = i3 & (-458753);
                sr9Var3 = sr9Var;
                rg1Var3 = rg1Var;
                list7 = list3;
                list8 = list4;
            }
            uu5Var.s();
            if (list.isEmpty()) {
                ds.i("NavDisplay backstack cannot be empty");
                return;
            }
            int i5 = i2 & 14;
            int i6 = i2 >> 9;
            int i7 = i5 | (i6 & 112) | (i4 & 896);
            boolean zG = uu5Var.g(ql2.y1(list));
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                if (list instanceof RandomAccess) {
                    arrayList = new ArrayList(list.size());
                    int size = list.size();
                    for (int i8 = 0; i8 < size; i8++) {
                        arrayList.add((v5a) ju0Var.j(list.get(i8)));
                    }
                } else {
                    arrayList = new ArrayList(rl2.t0(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add((v5a) ju0Var.j(it.next()));
                    }
                }
                objT = arrayList;
                uu5Var.t0(objT);
            }
            l(s06.j0((List) objT, list2, uu5Var, i7 & 112), sr9Var3, rg1Var3, list7, list8, gt5Var, gt5Var2, ut5Var, et5Var, uu5Var, 920347056, i6 & 14);
            sr9Var2 = sr9Var3;
            rg1Var2 = rg1Var3;
            list5 = list7;
            list6 = list8;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            rg1Var2 = rg1Var;
            list5 = list3;
            list6 = list4;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(list, sr9Var2, rg1Var2, et5Var, list2, list5, list6, gt5Var, gt5Var2, ut5Var, ju0Var, i) { // from class: m5a
                public final /* synthetic */ gt5 A;
                public final /* synthetic */ ut5 B;
                public final /* synthetic */ ju0 C;
                public final /* synthetic */ List q;
                public final /* synthetic */ sr9 t;
                public final /* synthetic */ rg1 u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ List w;
                public final /* synthetic */ List x;
                public final /* synthetic */ List y;
                public final /* synthetic */ gt5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(805306369);
                    v76.m(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void n(z2a z2aVar, int i) {
        if (z2aVar.b == 0 || !(z2aVar.c(0) == i || z2aVar.c(z2aVar.b - 1) == i)) {
            int i2 = z2aVar.b;
            z2aVar.a(i);
            while (i2 > 0) {
                int i3 = ((i2 + 1) >>> 1) - 1;
                int iC = z2aVar.c(i3);
                if (i <= iC) {
                    break;
                }
                z2aVar.g(i2, iC);
                i2 = i3;
            }
            z2aVar.g(i2, i);
        }
    }

    public static final void o(ew ewVar, uua uuaVar) {
        if (uuaVar instanceof sua) {
            ew.c(ewVar, ((sua) uuaVar).a);
            return;
        }
        if (uuaVar instanceof tua) {
            ew.d(ewVar, ((tua) uuaVar).a);
        } else if (uuaVar instanceof rua) {
            ew.b(ewVar, ((rua) uuaVar).a);
        } else {
            qp3.c();
        }
    }

    public static final Object p(float f2, float f3, float f4, b30 b30Var, ut5 ut5Var, ojg ojgVar) {
        zji zjiVar = ick.i;
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        Float f7 = new Float(f4);
        gt5 gt5Var = zjiVar.a;
        j30 j30VarC = (j30) gt5Var.j(f7);
        if (j30VarC == null) {
            j30VarC = ((j30) gt5Var.j(f5)).c();
        }
        j30 j30Var = j30VarC;
        Object objQ = q(new c30(zjiVar, f5, j30Var, 56), new cyg(b30Var, zjiVar, f5, f6, j30Var), Long.MIN_VALUE, new iqd((Object) ut5Var, (byte) 12), ojgVar);
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (objQ != jc3Var) {
            objQ = woiVar;
        }
        return objQ == jc3Var ? objQ : woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0144 A[Catch: CancellationException -> 0x019b, TryCatch #1 {CancellationException -> 0x019b, blocks: (B:52:0x012f, B:54:0x0144, B:56:0x0165, B:58:0x016f, B:59:0x017c, B:60:0x0181, B:61:0x0182), top: B:84:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0165 A[Catch: CancellationException -> 0x019b, TryCatch #1 {CancellationException -> 0x019b, blocks: (B:52:0x012f, B:54:0x0144, B:56:0x0165, B:58:0x016f, B:59:0x017c, B:60:0x0181, B:61:0x0182), top: B:84:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:58:0x016f A[Catch: CancellationException -> 0x019b, TryCatch #1 {CancellationException -> 0x019b, blocks: (B:52:0x012f, B:54:0x0144, B:56:0x0165, B:58:0x016f, B:59:0x017c, B:60:0x0181, B:61:0x0182), top: B:84:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0182 A[Catch: CancellationException -> 0x019b, TRY_LEAVE, TryCatch #1 {CancellationException -> 0x019b, blocks: (B:52:0x012f, B:54:0x0144, B:56:0x0165, B:58:0x016f, B:59:0x017c, B:60:0x0181, B:61:0x0182), top: B:84:0x012f }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0196 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x017c A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0066: MOVE (r5 I:??[OBJECT, ARRAY]) = (r7 I:??[OBJECT, ARRAY]) (LINE:103), block:B:22:0x0066 */
    public static final Object q(c30 c30Var, w20 w20Var, long j, final gt5 gt5Var, la3 la3Var) {
        ljg ljgVar;
        c30 c30Var2;
        final c30 c30Var3;
        o1d o1dVar;
        jc3 jc3Var;
        gt5 gt5Var2;
        w20 w20Var2;
        c30 c30Var4;
        final o1d o1dVar2;
        final w20 w20Var3;
        final gt5 gt5Var3;
        o1d o1dVar3;
        Object obj;
        gt5 gt5Var4;
        Object objK;
        Object objK2;
        o1d o1dVar4;
        final w20 w20Var4 = w20Var;
        long j2 = j;
        xe8 xe8Var = xe8.Q;
        if (la3Var instanceof ljg) {
            ljgVar = (ljg) la3Var;
            int i = ljgVar.B;
            if ((i & Integer.MIN_VALUE) != 0) {
                ljgVar.B = i - Integer.MIN_VALUE;
            } else {
                ljgVar = new ljg(la3Var);
            }
        } else {
            ljgVar = new ljg(la3Var);
        }
        ljg ljgVar2 = ljgVar;
        yb3 yb3Var = ljgVar2.t;
        Object obj2 = ljgVar2.A;
        int i2 = ljgVar2.B;
        byte b2 = 8;
        byte b3 = 0;
        jc3 jc3Var2 = jc3.q;
        if (i2 == 0) {
            d26.N(obj2);
            final Object objG = w20Var4.g(0L);
            final j30 j30VarE = w20Var4.e(0L);
            final o1d o1dVar5 = new o1d();
            if (j2 == Long.MIN_VALUE) {
                try {
                    yb3Var.getClass();
                    final float fH = H(yb3Var);
                    jc3Var = jc3Var2;
                    c30Var3 = c30Var;
                    try {
                        gt5 gt5Var5 = new gt5() { // from class: ijg
                            @Override // defpackage.gt5
                            public final Object j(Object obj3) {
                                long jLongValue = ((Long) obj3).longValue();
                                w20 w20Var5 = w20Var4;
                                zji zjiVarD = w20Var5.d();
                                Object objH = w20Var5.h();
                                c30 c30Var5 = c30Var3;
                                a30 a30Var = new a30(objG, zjiVarD, j30VarE, jLongValue, objH, jLongValue, new jjg(c30Var5, (byte) 1));
                                v76.F(a30Var, jLongValue, fH, w20Var5, c30Var5, gt5Var);
                                o1dVar5.q = a30Var;
                                return woi.a;
                            }
                        };
                        w20 w20Var5 = w20Var4;
                        c30Var4 = c30Var3;
                        try {
                            ljgVar2.v = c30Var4;
                            ljgVar2.w = w20Var5;
                            gt5Var2 = gt5Var;
                            ljgVar2.x = gt5Var2;
                            ljgVar2.y = o1dVar5;
                            ljgVar2.z = j2;
                            ljgVar2.B = 1;
                            if (!w20Var5.b()) {
                                objK2 = rn3.B(ljgVar2.s()).K(ljgVar2, new le2(gt5Var5, b2));
                            } else {
                                if (ljgVar2.s().R(xe8Var) != null) {
                                    throw new ClassCastException();
                                }
                                objK2 = rn3.B(ljgVar2.s()).K(ljgVar2, gt5Var5);
                            }
                            if (objK2 != jc3Var) {
                                o1dVar = o1dVar5;
                                w20Var2 = w20Var5;
                                c30Var3 = c30Var4;
                                o1dVar2 = o1dVar;
                                gt5Var3 = gt5Var2;
                                w20Var3 = w20Var2;
                                do {
                                    obj = o1dVar2.q;
                                    obj.getClass();
                                    if (!((Boolean) ((a30) obj).i.getValue()).booleanValue()) {
                                        return woi.a;
                                    }
                                    yb3 yb3Var2 = ljgVar2.t;
                                    yb3Var2.getClass();
                                    final float fH2 = H(yb3Var2);
                                    gt5Var4 = new gt5() { // from class: kjg
                                        @Override // defpackage.gt5
                                        public final Object j(Object obj3) {
                                            long jLongValue = ((Long) obj3).longValue();
                                            Object obj4 = o1dVar2.q;
                                            obj4.getClass();
                                            v76.F((a30) obj4, jLongValue, fH2, w20Var3, c30Var3, gt5Var3);
                                            return woi.a;
                                        }
                                    };
                                    ljgVar2.v = c30Var3;
                                    ljgVar2.w = w20Var3;
                                    ljgVar2.x = gt5Var3;
                                    ljgVar2.y = o1dVar2;
                                    ljgVar2.z = j2;
                                    ljgVar2.B = 2;
                                    if (!w20Var3.b()) {
                                        objK = rn3.B(ljgVar2.s()).K(ljgVar2, new le2(gt5Var4, b2));
                                    } else {
                                        if (ljgVar2.s().R(xe8Var) != null) {
                                            throw new ClassCastException();
                                        }
                                        objK = rn3.B(ljgVar2.s()).K(ljgVar2, gt5Var4);
                                    }
                                } while (objK != jc3Var);
                            }
                            return jc3Var;
                        } catch (CancellationException e2) {
                            e = e2;
                            o1dVar3 = o1dVar5;
                            c30Var3 = c30Var4;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                        o1dVar3 = o1dVar5;
                    }
                } catch (CancellationException e4) {
                    e = e4;
                    c30Var4 = c30Var;
                }
            } else {
                jc3Var = jc3Var2;
                try {
                    zji zjiVarD = w20Var.d();
                    Object objH = w20Var.h();
                    jjg jjgVar = new jjg(c30Var, b3);
                    o1dVar4 = o1dVar5;
                    try {
                        a30 a30Var = new a30(objG, zjiVarD, j30VarE, j, objH, j, jjgVar);
                        yb3Var.getClass();
                        F(a30Var, j, H(yb3Var), w20Var, c30Var, gt5Var);
                        o1dVar4.q = a30Var;
                        c30Var3 = c30Var;
                        w20Var3 = w20Var;
                        j2 = j;
                        gt5Var3 = gt5Var;
                        o1dVar2 = o1dVar4;
                        do {
                            obj = o1dVar2.q;
                            obj.getClass();
                            if (!((Boolean) ((a30) obj).i.getValue()).booleanValue()) {
                                return woi.a;
                            }
                            yb3 yb3Var3 = ljgVar2.t;
                            yb3Var3.getClass();
                            final float fH3 = H(yb3Var3);
                            gt5Var4 = new gt5() { // from class: kjg
                                @Override // defpackage.gt5
                                public final Object j(Object obj3) {
                                    long jLongValue = ((Long) obj3).longValue();
                                    Object obj4 = o1dVar2.q;
                                    obj4.getClass();
                                    v76.F((a30) obj4, jLongValue, fH3, w20Var3, c30Var3, gt5Var3);
                                    return woi.a;
                                }
                            };
                            ljgVar2.v = c30Var3;
                            ljgVar2.w = w20Var3;
                            ljgVar2.x = gt5Var3;
                            ljgVar2.y = o1dVar2;
                            ljgVar2.z = j2;
                            ljgVar2.B = 2;
                            if (!w20Var3.b()) {
                                objK = rn3.B(ljgVar2.s()).K(ljgVar2, new le2(gt5Var4, b2));
                            } else {
                                if (ljgVar2.s().R(xe8Var) != null) {
                                    throw new ClassCastException();
                                }
                                objK = rn3.B(ljgVar2.s()).K(ljgVar2, gt5Var4);
                            }
                        } while (objK != jc3Var);
                        return jc3Var;
                    } catch (CancellationException e5) {
                        e = e5;
                        c30Var3 = c30Var;
                        o1dVar3 = o1dVar4;
                    }
                } catch (CancellationException e6) {
                    e = e6;
                    o1dVar4 = o1dVar5;
                }
            }
            a30 a30Var2 = (a30) o1dVar3.q;
            if (a30Var2 != null) {
                a30Var2.i.setValue(Boolean.FALSE);
            }
            a30 a30Var3 = (a30) o1dVar3.q;
            if (a30Var3 != null && a30Var3.g == c30Var3.v) {
                c30Var3.x = false;
            }
            throw e;
        }
        try {
            if (i2 == 1) {
                long j3 = ljgVar2.z;
                o1dVar = ljgVar2.y;
                gt5 gt5Var6 = ljgVar2.x;
                w20 w20Var6 = ljgVar2.w;
                c30 c30Var5 = ljgVar2.v;
                d26.N(obj2);
                j2 = j3;
                jc3Var = jc3Var2;
                gt5Var2 = gt5Var6;
                w20Var2 = w20Var6;
                c30Var4 = c30Var5;
                c30Var3 = c30Var4;
                o1dVar2 = o1dVar;
                gt5Var3 = gt5Var2;
                w20Var3 = w20Var2;
            } else {
                if (i2 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                long j4 = ljgVar2.z;
                o1d o1dVar6 = ljgVar2.y;
                gt5 gt5Var7 = ljgVar2.x;
                w20 w20Var7 = ljgVar2.w;
                c30 c30Var6 = ljgVar2.v;
                d26.N(obj2);
                j2 = j4;
                o1dVar2 = o1dVar6;
                jc3Var = jc3Var2;
                w20Var3 = w20Var7;
                gt5Var3 = gt5Var7;
                c30Var3 = c30Var6;
            }
            do {
                try {
                    obj = o1dVar2.q;
                    obj.getClass();
                    if (!((Boolean) ((a30) obj).i.getValue()).booleanValue()) {
                        return woi.a;
                    }
                    yb3 yb3Var4 = ljgVar2.t;
                    yb3Var4.getClass();
                    final float fH4 = H(yb3Var4);
                    gt5Var4 = new gt5() { // from class: kjg
                        @Override // defpackage.gt5
                        public final Object j(Object obj3) {
                            long jLongValue = ((Long) obj3).longValue();
                            Object obj4 = o1dVar2.q;
                            obj4.getClass();
                            v76.F((a30) obj4, jLongValue, fH4, w20Var3, c30Var3, gt5Var3);
                            return woi.a;
                        }
                    };
                    ljgVar2.v = c30Var3;
                    ljgVar2.w = w20Var3;
                    ljgVar2.x = gt5Var3;
                    ljgVar2.y = o1dVar2;
                    ljgVar2.z = j2;
                    ljgVar2.B = 2;
                    if (!w20Var3.b()) {
                        objK = rn3.B(ljgVar2.s()).K(ljgVar2, new le2(gt5Var4, b2));
                    } else {
                        if (ljgVar2.s().R(xe8Var) != null) {
                            throw new ClassCastException();
                        }
                        objK = rn3.B(ljgVar2.s()).K(ljgVar2, gt5Var4);
                    }
                } catch (CancellationException e7) {
                    e = e7;
                    o1dVar3 = o1dVar2;
                }
            } while (objK != jc3Var);
            return jc3Var;
        } catch (CancellationException e8) {
            e = e8;
            c30Var3 = c30Var2;
            o1dVar3 = w20Var4;
        }
    }

    public static /* synthetic */ Object r(float f2, float f3, id5 id5Var, ut5 ut5Var, ojg ojgVar, int i) {
        if ((i & 8) != 0) {
            id5Var = ayc.e0(0.0f, 0.0f, null, 7);
        }
        return p(f2, f3, 0.0f, id5Var, ut5Var, ojgVar);
    }

    public static final Object s(c30 c30Var, ev3 ev3Var, boolean z, gt5 gt5Var, la3 la3Var) {
        Object objQ = q(c30Var, new dv3(ev3Var, c30Var.q, c30Var.t.getValue(), c30Var.u), z ? c30Var.v : Long.MIN_VALUE, gt5Var, la3Var);
        return objQ == jc3.q ? objQ : woi.a;
    }

    public static final Object t(c30 c30Var, Object obj, b30 b30Var, boolean z, gt5 gt5Var, la3 la3Var) {
        Object objQ = q(c30Var, new cyg(b30Var, c30Var.q, c30Var.t.getValue(), obj, c30Var.u), z ? c30Var.v : Long.MIN_VALUE, gt5Var, la3Var);
        return objQ == jc3.q ? objQ : woi.a;
    }

    public static /* synthetic */ Object u(c30 c30Var, Float f2, x3g x3gVar, boolean z, gt5 gt5Var, la3 la3Var, int i) {
        if ((i & 2) != 0) {
            x3gVar = ayc.e0(0.0f, 0.0f, null, 7);
        }
        x3g x3gVar2 = x3gVar;
        if ((i & 8) != 0) {
            gt5Var = new f9g((byte) 12);
        }
        return t(c30Var, f2, x3gVar2, z, gt5Var, la3Var);
    }

    public static sr9 v(sr9 sr9Var, xo1 xo1Var, jhd jhdVar, int i) {
        fje fjeVar = jhdVar;
        if ((i & 2) != 0) {
            fjeVar = qt.e;
        }
        return sr9Var.K(new z11(0L, xo1Var, fjeVar, 1));
    }

    public static final sr9 w(sr9 sr9Var, long j, fje fjeVar) {
        return sr9Var.K(new z11(j, null, fjeVar, 2));
    }

    public static sr9 x(sr9 sr9Var, long j) {
        return w(sr9Var, j, qt.e);
    }

    public static qv2 y(gt5... gt5VarArr) {
        if (gt5VarArr.length > 0) {
            return new qv2(gt5VarArr);
        }
        ds.i("Failed requirement.");
        return null;
    }

    public static int z(Comparable comparable, Comparable comparable2) {
        if (comparable == null) {
            return comparable2 == null ? 0 : -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }
}
