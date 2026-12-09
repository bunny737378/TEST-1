package defpackage;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebSettings;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t01 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ t01(qnc qncVar, lk4 lk4Var, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 10;
        this.u = qncVar;
        this.t = lk4Var;
        this.v = e4aVar;
        this.w = e4aVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v6 */
    @Override // defpackage.et5
    public final Object b() throws JSONException, IOException {
        Object value;
        Object obj;
        String str;
        yhc yhcVarH0;
        List list;
        List list2;
        List list3;
        boolean z = false;
        boolean z2 = false;
        byte b = 1;
        ?? G = 0;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str2 = null;
        switch (this.q) {
            case 0:
                wv0 wv0Var = (wv0) this.u;
                e4a e4aVar = (e4a) this.v;
                x01 x01Var = (x01) this.t;
                e4a e4aVar2 = (e4a) this.w;
                e4aVar.setValue(null);
                hoe.i(x01Var, e4aVar2, wv0Var);
                return woi.a;
            case 1:
                et5 et5Var = (et5) this.w;
                x01 x01Var2 = (x01) this.t;
                wv0 wv0Var2 = (wv0) this.u;
                ((e4a) this.v).setValue(null);
                et5Var.b();
                x01Var2.e(wv0Var2);
                return woi.a;
            case 2:
                xqe xqeVar = (xqe) this.u;
                hc3 hc3Var = (hc3) this.v;
                yz yzVar = (yz) this.w;
                et5 et5Var2 = (et5) this.t;
                if (xqeVar.d() == yqe.t && xqeVar.e()) {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, G, b), 3);
                    i53.A(hc3Var, null, null, new om1(yzVar, G, z ? 1 : 0), 3);
                } else {
                    i53.A(hc3Var, null, null, new sa0(xqeVar, G, (byte) 2), 3).W(new im1(xqeVar, et5Var2, b));
                }
                return woi.a;
            case 3:
                Context context = (Context) this.u;
                b41 b41Var = (b41) this.w;
                ni4 ni4Var = (ni4) this.t;
                if (!((uj4) ((e4a) this.v).getValue()).g) {
                    b41Var.getClass();
                    String strD = b41.e.e(ni4Var.d()) ? ni4Var.d() : yy1.W(ni4Var.c(), tp4.q);
                    context.getClass();
                    File file = new File(context.getCacheDir(), "shared_backups");
                    yb5.j0(file);
                    file.mkdirs();
                    File file2 = new File(file, strD);
                    String str3 = ni4Var.a;
                    Uri uriFromFile = Uri.fromFile(file2);
                    uriFromFile.getClass();
                    m12 m12Var = new m12(context, file2, (byte) 17);
                    n5g n5gVar = b41Var.c;
                    if (!((uj4) n5gVar.getValue()).g) {
                        do {
                            value = n5gVar.getValue();
                        } while (!n5gVar.i(value, uj4.a((uj4) value, null, null, null, false, null, false, true, null, 191)));
                        i53.A(e9e.r(b41Var), null, null, new ii(b41Var, str3, uriFromFile, m12Var, null, (byte) 1), 3);
                    }
                }
                return woi.a;
            case 4:
                ni4 ni4Var2 = (ni4) this.u;
                ti8 ti8Var = (ti8) this.w;
                b41 b41Var2 = (b41) this.t;
                ((e4a) this.v).setValue(ni4Var2.a);
                b41Var2.getClass();
                ti8Var.P(b41.e.e(ni4Var2.d()) ? ni4Var2.d() : yy1.W(ni4Var2.c(), tp4.q), null);
                return woi.a;
            case 5:
                jq7 jq7Var = (jq7) this.u;
                hr6 hr6Var = (hr6) this.v;
                String str4 = (String) this.w;
                b4 b4Var = (b4) this.t;
                f9j f9jVar = jq7Var.q;
                or4 or4Var = new or4(b4Var, (byte) 24);
                f9jVar.getClass();
                f9jVar.v = or4Var;
                WebSettings settings = f9jVar.getSettings();
                settings.setJavaScriptEnabled(true);
                settings.setMediaPlaybackRequiresUserGesture(false);
                settings.setCacheMode(-1);
                f9jVar.addJavascriptInterface(f9jVar.x, "YouTubePlayerBridge");
                f9jVar.addJavascriptInterface(f9jVar.t, "YouTubePlayerCallbacks");
                InputStream inputStreamOpenRawResource = f9jVar.getResources().openRawResource(R.raw.ayp_youtube_player);
                inputStreamOpenRawResource.getClass();
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, "utf-8"));
                    try {
                        try {
                            String strR0 = ql2.R0(h7e.i0(bufferedReader), "\n", null, null, null, 62);
                            bufferedReader.close();
                            inputStreamOpenRawResource.close();
                            String strB0 = edg.B0(edg.B0(edg.B0(strR0, "<<injectedVideoId>>", str4 != null ? bjb.h('\'', "'", str4) : "undefined", false), "<<injectedPlayerVars>>", hr6Var.toString(), false), "<<injectedPrivacyEnhancedMode>>", String.valueOf(false), false);
                            String string = hr6Var.b.getString("origin");
                            string.getClass();
                            f9jVar.loadDataWithBaseURL(string, strB0, "text/html", "utf-8", null);
                            f9jVar.setWebChromeClient(new e9j(f9jVar));
                            return woi.a;
                        } catch (Exception unused) {
                            throw new RuntimeException("Can't parse HTML file.");
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            nal.g(bufferedReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        nal.g(inputStreamOpenRawResource, th3);
                        throw th4;
                    }
                }
            case 6:
                MainActivity mainActivity = (MainActivity) this.v;
                wv0 wv0Var3 = (wv0) this.u;
                cyf cyfVar = (cyf) this.w;
                String str5 = (String) this.t;
                int i = MainActivity.M0;
                i53.A(qt.B(mainActivity), null, null, new ii(mainActivity, wv0Var3, cyfVar, str5, null, (byte) 9), 3);
                return woi.a;
            case 7:
                Context context2 = (Context) this.u;
                e4a e4aVar3 = (e4a) this.v;
                nv9 nv9Var = (nv9) this.w;
                gt5 gt5Var = (gt5) this.t;
                woi woiVar = woi.a;
                wv0 wv0Var4 = ((nz9) e4aVar3.getValue()).f;
                context2.getClass();
                wv0Var4.getClass();
                if (yy1.q0(wv0Var4)) {
                    String str6 = bne.a;
                    ez1.P(context2, bne.f(wv0.v, gk7.A(nv9Var), nv9Var.a, nv9Var.u != null));
                } else {
                    gt5Var.j(nv9Var.a);
                }
                return woiVar;
            case 8:
                fj3 fj3Var = (fj3) this.u;
                String str7 = (String) this.v;
                snc sncVar = (snc) this.w;
                teb tebVar = (teb) this.t;
                if (str7 != null) {
                    String str8 = sncVar.c;
                    String str9 = sncVar.k;
                    G = tebVar != null ? dbb.G(tebVar) : 0;
                    Integer num = sncVar.q;
                    String str10 = sncVar.r;
                    String str11 = sncVar.s;
                    str8.getClass();
                    fj3Var.o(new nj3(r48.w, str7, str8, G, str9, null, null, null, str10, num, str11, null, null, null, null, null, null, null, 260320));
                }
                return woi.a;
            case 9:
                gt5 gt5Var2 = (gt5) this.u;
                th9 th9Var = (th9) this.v;
                t3c t3cVar = (t3c) this.w;
                cd5 cd5Var = (cd5) this.t;
                q7b.G(gt5Var2, th9Var, t3cVar, cd5Var != null ? cd5Var.c : null);
                return woi.a;
            case 10:
                qnc qncVar = (qnc) this.u;
                lk4 lk4Var = (lk4) this.t;
                e4a e4aVar4 = (e4a) this.v;
                e4a e4aVar5 = (e4a) this.w;
                String str12 = lk4Var.a;
                int i2 = lk4Var.h;
                qncVar.getClass();
                str12.getClass();
                i53.A(e9e.r(qncVar), null, null, new mnc(qncVar, str12, i2, null, (byte) 1), 3);
                e4aVar4.setValue(Boolean.FALSE);
                e4aVar5.setValue(null);
                return woi.a;
            case 11:
                i1f i1fVar = (i1f) this.u;
                th9 th9Var2 = (th9) this.v;
                gt5 gt5Var3 = (gt5) this.w;
                t3c t3cVar2 = (t3c) this.t;
                int iOrdinal = i1fVar.ordinal();
                if (iOrdinal != 0) {
                    obj = iOrdinal != 1 ? null : n2c.a;
                } else {
                    obj = th9Var2 == th9.u ? u1c.a : e2c.a;
                }
                q7b.G(gt5Var3, th9Var2, t3cVar2, obj != null ? new d8c(gt5Var3, obj, (byte) 6) : null);
                return woi.a;
            case 12:
                vkc vkcVar = (vkc) this.u;
                pl3 pl3Var = (pl3) this.v;
                wag wagVar = (wag) this.w;
                Map map = (Map) this.t;
                vkcVar.T.J(pl3Var);
                String str13 = (String) wagVar.t.get(0);
                vic vicVarK = vkcVar.k(str13, (vic) map.get(str13));
                if (vicVarK != null) {
                    k90 k90Var = vkcVar.y;
                    boolean z3 = (k90Var.c != kag.PLAY_STORE || !k90Var.k || e77.i(tag.b(wagVar.H), rag.x) || (yhcVarH0 = h6e.h0(wagVar)) == null || yhcVarH0.d()) ? false : true;
                    String str14 = wagVar.F;
                    if (str14 != null) {
                        if (!z3) {
                            str14 = null;
                        }
                        if (str14 != null) {
                            String strT1 = xcg.t1(str14, ':');
                            String str15 = (String) wagVar.t.get(0);
                            weg wegVar = (weg) ((Map) pl3Var.J.getValue()).get(str15);
                            if (wegVar != null) {
                                String str16 = wegVar.m;
                                if (str16 == null || !e77.i(str16, wagVar.q)) {
                                    wegVar = null;
                                }
                                if (wegVar != null && (str = wegVar.q) != null && !str.equals(strT1)) {
                                    synchronized (vkcVar) {
                                        Set set = (Set) vkcVar.g0.get(str15);
                                        b = (set == null || !set.contains(str)) ? (byte) 0 : (byte) 1;
                                    }
                                    if (b != 0) {
                                        str2 = str;
                                    }
                                }
                            }
                        }
                    }
                    if (str2 == null) {
                        vkcVar.c(new zi9(vicVarK, wagVar, pl3Var, (byte) 26));
                    } else {
                        ujc ujcVar = new ujc(wjc.ProductAlreadyPurchasedError, String.format("Google Play completed order %s for base plan %s of %s, not for the option being purchased (%s). Check CustomerInfo for the active subscription.", Arrays.copyOf(new Object[]{wagVar.q, str2, wagVar.t.get(0), wagVar.F}, 4)));
                        ayc.w(ujcVar);
                        vkcVar.d(vicVarK, ujcVar);
                    }
                }
                return woi.a;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                qnc qncVar2 = (qnc) this.u;
                snc sncVar2 = (snc) this.v;
                et5 et5Var3 = (et5) this.w;
                et5 et5Var4 = (et5) this.t;
                vbb.O0(qncVar2, sncVar2, true);
                et5Var3.b();
                et5Var4.b();
                return woi.a;
            case 14:
                qnc qncVar3 = (qnc) this.u;
                snc sncVar3 = (snc) this.w;
                et5 et5Var5 = (et5) this.t;
                e4a e4aVar6 = (e4a) this.v;
                vbb.O0(qncVar3, sncVar3, false);
                e4aVar6.setValue(Boolean.FALSE);
                et5Var5.b();
                return woi.a;
            case 15:
                List list4 = (List) this.u;
                qx3 qx3Var = (qx3) this.w;
                b8d b8dVar = (b8d) this.t;
                e4a e4aVar7 = (e4a) this.v;
                kcc kccVar = (kcc) ql2.N0(((c4b) qx3Var.e.u).h(), list4);
                if (kccVar == null) {
                    kccVar = ((w7d) e4aVar7.getValue()).a;
                }
                b8dVar.e(new k7d(kccVar));
                return woi.a;
            case 16:
                ((gt5) this.u).j(new jme((hc3) this.v, (cyf) this.w, (String) this.t, z2 ? 1 : 0));
                return woi.a;
            case 17:
                bze bzeVar = (bze) this.u;
                wt5 wt5Var = (wt5) this.v;
                nx4 nx4Var = (nx4) this.w;
                cte cteVar = (cte) this.t;
                bzeVar.V(zte.a);
                wt5Var.n(nx4Var.f, cteVar.b, Integer.valueOf(nx4Var.e), Integer.valueOf(nx4Var.a));
                return woi.a;
            case 18:
                bze bzeVar2 = (bze) this.u;
                wt5 wt5Var2 = (wt5) this.w;
                nx4 nx4Var2 = (nx4) this.t;
                e4a e4aVar8 = (e4a) this.v;
                List list5 = mp4.q;
                zfh zfhVar = ((nxe) e4aVar8.getValue()).W;
                bzeVar2.V(cve.a);
                if (zfhVar == null || (list = zfhVar.a) == null) {
                    list = list5;
                }
                if (zfhVar == null || (list2 = zfhVar.b) == null) {
                    list2 = list5;
                }
                if (zfhVar != null && (list3 = zfhVar.c) != null) {
                    list5 = list3;
                }
                wt5Var2.n(list, list2, list5, lt4.x(nx4Var2.e, nx4Var2.a));
                return woi.a;
            case 19:
                Context context3 = (Context) this.u;
                e4a e4aVar9 = (e4a) this.v;
                cte cteVar2 = (cte) this.w;
                gt5 gt5Var4 = (gt5) this.t;
                woi woiVar2 = woi.a;
                wv0 wv0Var5 = ((nxe) e4aVar9.getValue()).e;
                context3.getClass();
                wv0Var5.getClass();
                if (yy1.q0(wv0Var5)) {
                    ez1.P(context3, c6e.v0(cteVar2));
                } else {
                    gt5Var4.j(cteVar2.a);
                }
                return woiVar2;
            case 20:
                hc3 hc3Var2 = (hc3) this.u;
                e4a e4aVar10 = (e4a) this.v;
                xqe xqeVar2 = (xqe) this.w;
                et5 et5Var6 = (et5) this.t;
                if (!((Boolean) e4aVar10.getValue()).booleanValue()) {
                    e4aVar10.setValue(Boolean.TRUE);
                    i53.A(hc3Var2, null, null, new sa0(xqeVar2, G, (byte) 18), 3).W(new i4c(et5Var6, (byte) 22));
                }
                return woi.a;
            case 21:
                gt5 gt5Var5 = (gt5) this.u;
                List list6 = (List) this.w;
                qx3 qx3Var2 = (qx3) this.t;
                if (!((Boolean) ((e4a) this.v).getValue()).booleanValue()) {
                    gt5Var5.j(list6.get(((c4b) qx3Var2.e.u).h()));
                }
                return woi.a;
            default:
                vs3 vs3Var = (vs3) this.u;
                e4a e4aVar11 = (e4a) this.v;
                e4a e4aVar12 = (e4a) this.w;
                e4a e4aVar13 = (e4a) this.t;
                Long lB = vs3Var.b();
                if (lB != null) {
                    e4aVar11.setValue(Long.valueOf(lB.longValue()));
                    e4aVar12.setValue(Boolean.FALSE);
                    e4aVar13.setValue(Boolean.TRUE);
                }
                return woi.a;
        }
    }

    public /* synthetic */ t01(et5 et5Var, x01 x01Var, wv0 wv0Var, e4a e4aVar) {
        this.q = (byte) 1;
        this.w = et5Var;
        this.t = x01Var;
        this.u = wv0Var;
        this.v = e4aVar;
    }

    public /* synthetic */ t01(wv0 wv0Var, e4a e4aVar, x01 x01Var, e4a e4aVar2) {
        this.q = (byte) 0;
        this.u = wv0Var;
        this.v = e4aVar;
        this.t = x01Var;
        this.w = e4aVar2;
    }

    public /* synthetic */ t01(MainActivity mainActivity, wv0 wv0Var, cyf cyfVar, String str) {
        this.q = (byte) 6;
        this.v = mainActivity;
        this.u = wv0Var;
        this.w = cyfVar;
        this.t = str;
    }

    public /* synthetic */ t01(Object obj, Object obj2, Object obj3, e4a e4aVar, byte b) {
        this.q = b;
        this.u = obj;
        this.w = obj2;
        this.t = obj3;
        this.v = e4aVar;
    }

    public /* synthetic */ t01(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = obj4;
    }
}
