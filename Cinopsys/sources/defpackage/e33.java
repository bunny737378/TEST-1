package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e33 {
    public static final int[] r = {2, 4, 8, 16, 32, 64, 128, 256};
    public static final Pattern s = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");
    public final CopyOnWriteArraySet a;
    public int c;
    public HttpURLConnection f;
    public p23 g;
    public final ScheduledExecutorService h;
    public final z23 i;
    public final nd5 j;
    public final wd5 k;
    public final s23 l;
    public final Context m;
    public final String n;
    public final g33 p;
    public boolean b = false;
    public final Random o = new Random();
    public boolean d = false;
    public boolean e = false;
    public final Object q = new Object();

    public e33(nd5 nd5Var, wd5 wd5Var, z23 z23Var, s23 s23Var, Context context, String str, CopyOnWriteArraySet copyOnWriteArraySet, g33 g33Var, ScheduledExecutorService scheduledExecutorService) {
        this.a = copyOnWriteArraySet;
        this.h = scheduledExecutorService;
        this.c = Math.max(8 - g33Var.c().t, 1);
        this.j = nd5Var;
        this.i = z23Var;
        this.k = wd5Var;
        this.l = s23Var;
        this.m = context;
        this.n = str;
        this.p = g33Var;
    }

    public static boolean d(int i) {
        return i == 408 || i == 429 || i == 502 || i == 503 || i == 504;
    }

    public static String f(InputStream inputStream) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
        } catch (IOException unused) {
            if (sb.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb.toString();
    }

    public final synchronized boolean a() {
        return (this.a.isEmpty() || this.b || this.d || this.e) ? false : true;
    }

    public final void b(InputStream inputStream, InputStream inputStream2) {
        HttpURLConnection httpURLConnection = this.f;
        if (httpURLConnection != null && !this.e) {
            httpURLConnection.disconnect();
        }
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e) {
                Log.d("FirebaseRemoteConfig", "Error closing connection stream.", e);
            }
        }
        if (inputStream2 != null) {
            try {
                inputStream2.close();
            } catch (IOException e2) {
                Log.d("FirebaseRemoteConfig", "Error closing connection stream.", e2);
            }
        }
    }

    public final String c(String str) {
        nd5 nd5Var = this.j;
        nd5Var.a();
        Matcher matcher = s.matcher(nd5Var.c.b);
        return bjb.q("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/", matcher.matches() ? matcher.group(1) : null, "/namespaces/", str, ":streamFetchInvalidations");
    }

    public final synchronized void e(long j) {
        if (a()) {
            int i = this.c;
            if (i > 0) {
                this.c = i - 1;
                this.h.schedule(new dt(this, (byte) 2), j, TimeUnit.MILLISECONDS);
            } else if (!this.e) {
                g(new pe5());
            }
        }
    }

    public final synchronized void g(qe5 qe5Var) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((l33) it.next()).b(qe5Var);
        }
    }

    public final synchronized void h() {
        e(Math.max(0L, ((Date) this.p.c().u).getTime() - new Date(System.currentTimeMillis()).getTime()));
    }

    public final void i(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        String strJ;
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str2);
        nd5 nd5Var = this.j;
        nd5Var.a();
        de5 de5Var = nd5Var.c;
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", de5Var.a);
        Context context = this.m;
        httpURLConnection.setRequestProperty("X-Android-Package", context.getPackageName());
        try {
            byte[] bArrP = tl8.p(context, context.getPackageName());
            if (bArrP == null) {
                Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + context.getPackageName());
                strJ = null;
            } else {
                strJ = pyk.j(bArrP);
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + context.getPackageName());
        }
        httpURLConnection.setRequestProperty("X-Android-Cert", strJ);
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", "true");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        HashMap map = new HashMap();
        nd5Var.a();
        Matcher matcher = s.matcher(de5Var.b);
        map.put("project", matcher.matches() ? matcher.group(1) : null);
        map.put("namespace", this.n);
        map.put("lastKnownVersionNumber", Long.toString(((g33) this.i.g).a.getLong("last_template_version", 0L)));
        nd5Var.a();
        map.put("appId", de5Var.b);
        map.put("sdkVersion", "24.0.1");
        map.put("appInstanceId", str);
        byte[] bytes = new JSONObject(map).toString().getBytes("utf-8");
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public final synchronized p23 j(HttpURLConnection httpURLConnection) {
        return new p23(httpURLConnection, this.i, this.l, this.a, new d33(this), this.h, this.p);
    }

    public final void k(Date date) {
        g33 g33Var = this.p;
        int i = g33Var.c().t + 1;
        long millis = TimeUnit.MINUTES.toMillis(r[(i < 8 ? i : 8) - 1]);
        g33Var.e(i, new Date(date.getTime() + (millis / 2) + ((long) this.o.nextInt((int) millis))));
    }
}
