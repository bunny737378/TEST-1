package defpackage;

import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class vd5 implements wd5 {
    public static final Object l = new Object();
    public final nd5 a;
    public final td5 b;
    public final pq6 c;
    public final wvi d;
    public final ak7 e;
    public final Object f;
    public final ExecutorService g;
    public final h9e h;
    public String i;
    public final HashSet j;
    public final ArrayList k;

    static {
        new AtomicInteger(1);
    }

    public vd5(nd5 nd5Var, hgc hgcVar, ExecutorService executorService, h9e h9eVar) {
        nd5Var.a();
        td5 td5Var = new td5(nd5Var.a, hgcVar);
        pq6 pq6Var = new pq6(nd5Var);
        uug uugVar = uug.t;
        if (uugVar == null) {
            uugVar = new uug((byte) 1);
            uug.t = uugVar;
        }
        wvi wviVar = wvi.c;
        if (wviVar == null) {
            wviVar = new wvi(uugVar);
            wvi.c = wviVar;
        }
        ak7 ak7Var = new ak7(new uw2(nd5Var, (byte) 2));
        this.f = new Object();
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = nd5Var;
        this.b = td5Var;
        this.c = pq6Var;
        this.d = wviVar;
        this.e = ak7Var;
        this.g = executorService;
        this.h = h9eVar;
    }

    public static vd5 d() {
        return (vd5) nd5.c().b(wd5.class);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003d A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:5:0x000e, B:11:0x0021, B:13:0x0030, B:20:0x0058, B:21:0x005c, B:15:0x003d, B:17:0x0041, B:19:0x0053), top: B:35:0x000e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:17:0x0041 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:5:0x000e, B:11:0x0021, B:13:0x0030, B:20:0x0058, B:21:0x005c, B:15:0x003d, B:17:0x0041, B:19:0x0053), top: B:35:0x000e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0053 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:5:0x000e, B:11:0x0021, B:13:0x0030, B:20:0x0058, B:21:0x005c, B:15:0x003d, B:17:0x0041, B:19:0x0053), top: B:35:0x000e, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x0058 A[Catch: all -> 0x0082, TryCatch #0 {all -> 0x0082, blocks: (B:5:0x000e, B:11:0x0021, B:13:0x0030, B:20:0x0058, B:21:0x005c, B:15:0x003d, B:17:0x0041, B:19:0x0053), top: B:35:0x000e, outer: #1 }] */
    public final void a() {
        ar0 ar0VarG;
        byte b;
        String strA;
        synchronized (l) {
            nd5 nd5Var = this.a;
            nd5Var.a();
            pe8 pe8VarA = pe8.a(nd5Var.a);
            try {
                ar0VarG = this.c.G();
                int i = ar0VarG.b;
                b = 2;
                if (i == 2 || i == 1) {
                    nd5 nd5Var2 = this.a;
                    nd5Var2.a();
                    if (!nd5Var2.b.equals("CHIME_ANDROID_SDK")) {
                        nd5Var2.a();
                        if (!"[DEFAULT]".equals(nd5Var2.b)) {
                            strA = bg2.h();
                        } else if (ar0VarG.b == 1) {
                            strA = ((ot6) this.e.get()).a();
                            if (TextUtils.isEmpty(strA)) {
                                strA = bg2.h();
                            }
                        } else {
                            strA = bg2.h();
                        }
                    } else if (ar0VarG.b == 1) {
                        strA = ((ot6) this.e.get()).a();
                        if (TextUtils.isEmpty(strA)) {
                            strA = bg2.h();
                        }
                    } else {
                        strA = bg2.h();
                    }
                    pq6 pq6Var = this.c;
                    zq0 zq0VarA = ar0VarG.a();
                    zq0VarA.a = strA;
                    zq0VarA.b = 3;
                    ar0VarG = zq0VarA.a();
                    pq6Var.A(ar0VarG);
                }
                if (pe8VarA != null) {
                    pe8VarA.D();
                }
            } catch (Throwable th) {
                if (pe8VarA != null) {
                    pe8VarA.D();
                }
                throw th;
            }
        }
        i(ar0VarG);
        this.h.execute(new ud5(this, b));
    }

    public final ar0 b(ar0 ar0Var) throws xd5 {
        HttpURLConnection httpURLConnectionC;
        nr0 nr0VarF;
        td5 td5Var = this.b;
        nd5 nd5Var = this.a;
        nd5Var.a();
        String str = nd5Var.c.a;
        String str2 = ar0Var.a;
        nd5 nd5Var2 = this.a;
        nd5Var2.a();
        String str3 = nd5Var2.c.h;
        String str4 = ar0Var.d;
        jad jadVar = td5Var.c;
        if (!jadVar.a()) {
            throw new xd5("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = td5.a("projects/" + str3 + "/installations/" + str2 + "/authTokens:generate");
        int i = 0;
        while (true) {
            if (i > 1) {
                throw new xd5("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32771);
            httpURLConnectionC = td5Var.c(urlA, str);
            try {
                httpURLConnectionC.setRequestMethod("POST");
                httpURLConnectionC.addRequestProperty("Authorization", "FIS_v2 " + str4);
                httpURLConnectionC.setDoOutput(true);
                td5.h(httpURLConnectionC);
                int responseCode = httpURLConnectionC.getResponseCode();
                jadVar.b(responseCode);
                if (responseCode >= 200 && responseCode < 300) {
                    nr0VarF = td5.f(httpURLConnectionC);
                    break;
                }
                td5.b(httpURLConnectionC, null, str, str3);
                if (responseCode == 401 || responseCode == 404) {
                    mr0 mr0VarA = nr0.a();
                    mr0VarA.b(3);
                    nr0VarF = mr0VarA.a();
                    break;
                }
                if (responseCode == 429) {
                    throw new xd5("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                }
                if (responseCode < 500 || responseCode >= 600) {
                    Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                    mr0 mr0VarA2 = nr0.a();
                    mr0VarA2.b(2);
                    nr0VarF = mr0VarA2.a();
                    break;
                }
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                i++;
            } catch (IOException | AssertionError unused) {
            } catch (Throwable th) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int iE = lra.E(nr0VarF.b());
        if (iE == 0) {
            String strC = nr0VarF.c();
            long jD = nr0VarF.d();
            this.d.a.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            zq0 zq0VarA = ar0Var.a();
            zq0VarA.c = strC;
            zq0VarA.e = jD;
            byte b = (byte) (zq0VarA.h | 1);
            zq0VarA.f = jCurrentTimeMillis;
            zq0VarA.h = (byte) (b | 2);
            return zq0VarA.a();
        }
        if (iE == 1) {
            zq0 zq0VarA2 = ar0Var.a();
            zq0VarA2.g = "BAD CONFIG";
            zq0VarA2.b = 5;
            return zq0VarA2.a();
        }
        if (iE != 2) {
            throw new xd5("Firebase Installations Service is unavailable. Please try again later.");
        }
        synchronized (this) {
            this.i = null;
        }
        zq0 zq0VarA3 = ar0Var.a();
        zq0VarA3.b = 2;
        return zq0VarA3.a();
    }

    public final nfl c() {
        String str;
        f();
        synchronized (this) {
            str = this.i;
        }
        if (str != null) {
            return leg.l0(str);
        }
        jyg jygVar = new jyg();
        mw5 mw5Var = new mw5(jygVar);
        synchronized (this.f) {
            this.k.add(mw5Var);
        }
        nfl nflVar = jygVar.a;
        this.g.execute(new ud5(this, (byte) 0));
        return nflVar;
    }

    public final nfl e() {
        f();
        jyg jygVar = new jyg();
        kw5 kw5Var = new kw5(this.d, jygVar);
        synchronized (this.f) {
            this.k.add(kw5Var);
        }
        nfl nflVar = jygVar.a;
        this.g.execute(new ud5(this, (byte) 1));
        return nflVar;
    }

    public final void f() {
        nd5 nd5Var = this.a;
        nd5Var.a();
        ual.n(nd5Var.c.b, "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        nd5Var.a();
        ual.n(nd5Var.c.h, "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        nd5Var.a();
        ual.n(nd5Var.c.a, "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        nd5Var.a();
        String str = nd5Var.c.b;
        Pattern pattern = wvi.b;
        ual.j("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        nd5Var.a();
        ual.j("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", wvi.b.matcher(nd5Var.c.a).matches());
    }

    public final ar0 g(ar0 ar0Var) throws xd5 {
        HttpURLConnection httpURLConnectionC;
        qq0 qq0VarE;
        String str = ar0Var.a;
        String strB = (str == null || str.length() != 11) ? null : ((ot6) this.e.get()).b();
        nd5 nd5Var = this.a;
        nd5Var.a();
        String str2 = nd5Var.c.a;
        nd5Var.a();
        String str3 = nd5Var.c.h;
        nd5Var.a();
        String str4 = nd5Var.c.b;
        td5 td5Var = this.b;
        jad jadVar = td5Var.c;
        if (!jadVar.a()) {
            throw new xd5("Firebase Installations Service is unavailable. Please try again later.");
        }
        URL urlA = td5.a("projects/" + str3 + "/installations");
        int i = 0;
        while (true) {
            if (i > 1) {
                throw new xd5("Firebase Installations Service is unavailable. Please try again later.");
            }
            TrafficStats.setThreadStatsTag(32769);
            httpURLConnectionC = td5Var.c(urlA, str2);
            try {
                try {
                    httpURLConnectionC.setRequestMethod("POST");
                    httpURLConnectionC.setDoOutput(true);
                    if (strB != null) {
                        httpURLConnectionC.addRequestProperty("x-goog-fis-android-iid-migration-auth", strB);
                    }
                    td5.g(httpURLConnectionC, str, str4);
                    int responseCode = httpURLConnectionC.getResponseCode();
                    jadVar.b(responseCode);
                    if (responseCode >= 200 && responseCode < 300) {
                        qq0VarE = td5.e(httpURLConnectionC);
                        break;
                    }
                    td5.b(httpURLConnectionC, str4, str2, str3);
                    if (responseCode == 429) {
                        throw new xd5("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                    }
                    if (responseCode < 500 || responseCode >= 600) {
                        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
                        pq0 pq0VarA = qq0.a();
                        pq0VarA.g(2);
                        qq0VarE = pq0VarA.a();
                        break;
                    }
                    httpURLConnectionC.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    i++;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th) {
                httpURLConnectionC.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        httpURLConnectionC.disconnect();
        TrafficStats.clearThreadStatsTag();
        int iE = lra.E(qq0VarE.e());
        if (iE != 0) {
            if (iE != 1) {
                throw new xd5("Firebase Installations Service is unavailable. Please try again later.");
            }
            zq0 zq0VarA = ar0Var.a();
            zq0VarA.g = "BAD CONFIG";
            zq0VarA.b = 5;
            return zq0VarA.a();
        }
        String strC = qq0VarE.c();
        String strD = qq0VarE.d();
        this.d.a.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strC2 = qq0VarE.b().c();
        long jD = qq0VarE.b().d();
        zq0 zq0VarA2 = ar0Var.a();
        zq0VarA2.a = strC;
        zq0VarA2.b = 4;
        zq0VarA2.c = strC2;
        zq0VarA2.d = strD;
        zq0VarA2.e = jD;
        byte b = (byte) (zq0VarA2.h | 1);
        zq0VarA2.f = jCurrentTimeMillis;
        zq0VarA2.h = (byte) (b | 2);
        return zq0VarA2.a();
    }

    public final void h(Exception exc) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((t5g) it.next()).a(exc)) {
                    it.remove();
                }
            }
        }
    }

    public final void i(ar0 ar0Var) {
        synchronized (this.f) {
            Iterator it = this.k.iterator();
            while (it.hasNext()) {
                if (((t5g) it.next()).b(ar0Var)) {
                    it.remove();
                }
            }
        }
    }
}
