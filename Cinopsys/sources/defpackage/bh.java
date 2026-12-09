package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bh implements lg, yy3, vw2, ka3, bvg, qgg {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ bh(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.yy3
    public final void a(hgc hgcVar) {
        byte b = this.q;
        Object obj = this.t;
        byte b2 = 3;
        switch (b) {
            case 2:
                se3 se3Var = (se3) obj;
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Crashlytics native component now available.", null);
                }
                se3Var.b.set((se3) hgcVar.get());
                break;
            default:
                te3 te3Var = (te3) obj;
                gy0 gy0Var = ((o3d) ((se5) hgcVar.get())).b("firebase").k;
                ((Set) gy0Var.w).add(te3Var);
                nfl nflVarB = ((s23) gy0Var.t).b();
                nflVarB.d((Executor) gy0Var.v, new ne5(gy0Var, nflVarB, te3Var, b2));
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Registering RemoteConfig Rollouts subscriber", null);
                }
                break;
        }
    }

    public final j32 b(gy0 gy0Var) {
        String str;
        k32 k32Var = (k32) this.t;
        URL url = (URL) gy0Var.t;
        String strE = bki.E("CctTransportBackend");
        if (Log.isLoggable(strE, 4)) {
            Log.i(strE, String.format("Making request to: %s", url));
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(130000);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", "datatransport/5.0.0 android/");
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str2 = (String) gy0Var.v;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("Cookie", "NID=".concat(str2));
        }
        String str3 = (String) gy0Var.w;
        if (str3 != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str3);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    ehd ehdVar = k32Var.a;
                    lo0 lo0Var = (lo0) gy0Var.u;
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(gZIPOutputStream));
                    sa7 sa7Var = (sa7) ehdVar.q;
                    rc7 rc7Var = new rc7(bufferedWriter, sa7Var.a, sa7Var.b, sa7Var.c, sa7Var.d);
                    rc7Var.h(lo0Var);
                    rc7Var.j();
                    rc7Var.b.flush();
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Integer numValueOf = Integer.valueOf(responseCode);
                    String strE2 = bki.E("CctTransportBackend");
                    if (Log.isLoggable(strE2, 4)) {
                        Log.i(strE2, String.format("Status Code: %d", numValueOf));
                    }
                    bki.q(httpURLConnection.getHeaderField("Content-Type"), "CctTransportBackend", "Content-Type: %s");
                    bki.q(httpURLConnection.getHeaderField("Content-Encoding"), "CctTransportBackend", "Content-Encoding: %s");
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new j32(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L, null);
                    }
                    if (responseCode != 200) {
                        return new j32(responseCode, null, 0L, null);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream gZIPInputStream = "gzip".equals(httpURLConnection.getHeaderField("Content-Encoding")) ? new GZIPInputStream(inputStream) : inputStream;
                        try {
                            long jB = wq0.a(new BufferedReader(new InputStreamReader(gZIPInputStream))).b();
                            String headerField = httpURLConnection.getHeaderField("Set-Cookie");
                            if (headerField == null) {
                                str = null;
                                break;
                            }
                            String[] strArrSplit = headerField.split(";");
                            int length = strArrSplit.length;
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    str = null;
                                    break;
                                }
                                String[] strArrSplit2 = strArrSplit[i].trim().split("=", 2);
                                if (strArrSplit2.length == 2) {
                                    String str4 = strArrSplit2[0];
                                    str = strArrSplit2[1];
                                    if (str4.equals("NID")) {
                                        break;
                                    }
                                }
                                i++;
                            }
                            j32 j32Var = new j32(responseCode, null, jB, str);
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return j32Var;
                        } catch (Throwable th) {
                            if (gZIPInputStream == null) {
                                throw th;
                            }
                            try {
                                gZIPInputStream.close();
                                throw th;
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        if (inputStream == null) {
                            throw th3;
                        }
                        try {
                            inputStream.close();
                            throw th3;
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                            throw th3;
                        }
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                        throw th5;
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                if (outputStream == null) {
                    throw th7;
                }
                try {
                    outputStream.close();
                    throw th7;
                } catch (Throwable th8) {
                    th7.addSuppressed(th8);
                    throw th7;
                }
            }
        } catch (cq4 e) {
            e = e;
            bki.u("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new j32(400, null, 0L, null);
        } catch (ConnectException e2) {
            e = e2;
            bki.u("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new j32(500, null, 0L, null);
        } catch (UnknownHostException e3) {
            e = e3;
            bki.u("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new j32(500, null, 0L, null);
        } catch (IOException e4) {
            e = e4;
            bki.u("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new j32(400, null, 0L, null);
        }
    }

    @Override // defpackage.lg
    public final void c(Object obj) {
        ((gt5) ((e4a) this.t).getValue()).j(obj);
    }

    public final void d() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 8:
                zh1 zh1Var = (zh1) obj;
                synchronized (xyf.d) {
                    xyf.j = ql2.d1(xyf.j, zh1Var);
                }
                xyf.c();
                return;
            default:
                ut5 ut5Var = (ut5) obj;
                synchronized (xyf.d) {
                    xyf.i = ql2.d1(xyf.i, ut5Var);
                }
                return;
        }
    }

    @Override // defpackage.bvg
    public final Object f() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 10:
                ijd ijdVar = (ijd) obj;
                ijdVar.getClass();
                int i = yh2.e;
                gy0 gy0Var = new gy0((byte) 3, false);
                gy0Var.t = null;
                gy0Var.u = new ArrayList();
                gy0Var.v = null;
                gy0Var.w = "";
                HashMap map = new HashMap();
                SQLiteDatabase sQLiteDatabaseC = ijdVar.c();
                sQLiteDatabaseC.beginTransaction();
                try {
                    yh2 yh2Var = (yh2) ijd.v(sQLiteDatabaseC.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new c33(ijdVar, map, gy0Var, (byte) 4));
                    sQLiteDatabaseC.setTransactionSuccessful();
                    return yh2Var;
                } finally {
                    sQLiteDatabaseC.endTransaction();
                }
            default:
                ijd ijdVar2 = (ijd) ((tq0) obj).i;
                SQLiteDatabase sQLiteDatabaseC2 = ijdVar2.c();
                sQLiteDatabaseC2.beginTransaction();
                try {
                    sQLiteDatabaseC2.compileStatement("DELETE FROM log_event_dropped").execute();
                    sQLiteDatabaseC2.compileStatement("UPDATE global_log_event_state SET last_metrics_upload_ms=" + ijdVar2.t.c()).execute();
                    sQLiteDatabaseC2.setTransactionSuccessful();
                    return null;
                } finally {
                    sQLiteDatabaseC2.endTransaction();
                }
        }
    }

    @Override // defpackage.vw2
    public final Object g(v70 v70Var) {
        ai2 ai2Var;
        String str;
        int i;
        Throwable th;
        od5 od5Var;
        nfl nflVar;
        nfl nflVarK;
        NetworkInfo activeNetworkInfo;
        mce mceVarD;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.t;
        int i2 = CrashlyticsRegistrar.d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        nd5 nd5Var = (nd5) v70Var.a(nd5.class);
        wd5 wd5Var = (wd5) v70Var.a(wd5.class);
        wra wraVarQ = v70Var.q(se3.class);
        wra wraVarQ2 = v70Var.q(io.class);
        wra wraVarQ3 = v70Var.q(se5.class);
        ExecutorService executorService = (ExecutorService) v70Var.g(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) v70Var.g(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) v70Var.g(crashlyticsRegistrar.c);
        nd5Var.a();
        Context context = nd5Var.a;
        String packageName = context.getPackageName();
        Log.i("FirebaseCrashlytics", "Initializing Firebase Crashlytics 21.1.0 for " + packageName, null);
        ai2 ai2Var2 = new ai2(executorService, executorService2);
        lb5 lb5Var = new lb5(context);
        pn3 pn3Var = new pn3(nd5Var);
        ws6 ws6Var = new ws6(context, packageName, wd5Var, pn3Var);
        se3 se3Var = new se3(wraVarQ);
        lo loVar = new lo(wraVarQ2);
        ge3 ge3Var = new ge3(pn3Var, lb5Var);
        bf5 bf5Var = bf5.a;
        lbe lbeVar = lbe.q;
        bf5 bf5Var2 = bf5.a;
        ze5 ze5VarA = bf5.a(lbeVar);
        if (ze5VarA.b != null) {
            Log.d("FirebaseSessions", "Subscriber " + lbeVar + " already registered.");
        } else {
            ze5VarA.b = ge3Var;
            Log.d("FirebaseSessions", "Subscriber " + lbeVar + " registered.");
            ze5VarA.a.countDown();
        }
        qe3 qe3Var = new qe3(nd5Var, ws6Var, se3Var, pn3Var, new ko(loVar), new ko(loVar), lb5Var, ge3Var, new p26((Object) wraVarQ3, (byte) 21), ai2Var2);
        ai2 ai2Var3 = qe3Var.o;
        nd5Var.a();
        String str2 = nd5Var.c.b;
        int iE = iv2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (iE == 0) {
            iE = iv2.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = iE != 0 ? context.getResources().getString(iE) : null;
        ArrayList arrayList = new ArrayList();
        int iE2 = iv2.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int iE3 = iv2.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int iE4 = iv2.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (iE2 == 0 || iE3 == 0 || iE4 == 0) {
            ai2Var = ai2Var3;
            str = str2;
            String str3 = String.format("Could not find resources: %d %d %d", Integer.valueOf(iE2), Integer.valueOf(iE3), Integer.valueOf(iE4));
            i = 3;
            th = null;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        } else {
            String[] stringArray = context.getResources().getStringArray(iE2);
            String[] stringArray2 = context.getResources().getStringArray(iE3);
            String[] stringArray3 = context.getResources().getStringArray(iE4);
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i3 = 0;
                while (i3 < stringArray3.length) {
                    int i4 = i3;
                    arrayList.add(new zp1(stringArray[i4], stringArray2[i4], stringArray3[i4]));
                    i3 = i4 + 1;
                    str2 = str2;
                    ai2Var3 = ai2Var3;
                }
                ai2Var = ai2Var3;
                str = str2;
            } else {
                ai2Var = ai2Var3;
                str = str2;
                String str4 = String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length));
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str4, null);
                }
            }
            i = 3;
            th = null;
        }
        String strP = bjb.p("Mapping file ID is: ", string);
        if (Log.isLoggable("FirebaseCrashlytics", i)) {
            Log.d("FirebaseCrashlytics", strP, th);
        }
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            zp1 zp1Var = (zp1) obj;
            String strC = zp1Var.c();
            String strA = zp1Var.a();
            String strB = zp1Var.b();
            int i6 = size;
            StringBuilder sbT = tb2.t("Build id for ", strC, " on ", strA, ": ");
            sbT.append(strB);
            String string2 = sbT.toString();
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", string2, null);
            }
            size = i6;
        }
        String str5 = str;
        try {
            l90 l90VarA = l90.a(context, ws6Var, str5, string, arrayList, new pe8(context, (byte) 19));
            String str6 = "Installer package name is: " + l90VarA.d;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", str6, null);
            }
            jy1 jy1Var = new jy1((byte) 14);
            String str7 = l90VarA.f;
            String str8 = l90VarA.g;
            String strD = ws6Var.d();
            evg evgVar = new evg((byte) 1);
            p26 p26Var = new p26((Object) evgVar, (byte) 24);
            ehd ehdVar = new ehd();
            ehdVar.q = lb5Var.c("com.crashlytics.settings.json");
            Locale locale = Locale.US;
            mu5 mu5Var = new mu5(lra.p("https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/", str5, "/settings"), jy1Var);
            String str9 = Build.MANUFACTURER;
            String str10 = ws6.h;
            String strM = cg5.m(str9.replaceAll(str10, ""), "/", Build.MODEL.replaceAll(str10, ""));
            String strReplaceAll = Build.VERSION.INCREMENTAL.replaceAll(str10, "");
            String strReplaceAll2 = Build.VERSION.RELEASE.replaceAll(str10, "");
            int iE5 = iv2.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
            if (iE5 == 0) {
                iE5 = iv2.e(context, "com.crashlytics.android.build_id", "string");
            }
            String[] strArr = {iE5 != 0 ? context.getResources().getString(iE5) : null, str5, str8, str7};
            ArrayList arrayList2 = new ArrayList();
            int i7 = 0;
            while (i7 < 4) {
                String str11 = strArr[i7];
                String[] strArr2 = strArr;
                if (str11 != null) {
                    arrayList2.add(str11.replace("-", "").toLowerCase(Locale.US));
                }
                i7++;
                strArr = strArr2;
            }
            Collections.sort(arrayList2);
            StringBuilder sb = new StringBuilder();
            int size2 = arrayList2.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = arrayList2.get(i8);
                i8++;
                sb.append((String) obj2);
                arrayList2 = arrayList2;
            }
            String string3 = sb.toString();
            z23 z23Var = new z23(context, new sge(str5, strM, strReplaceAll, strReplaceAll2, ws6Var, string3.length() > 0 ? iv2.j(string3) : null, str8, str7, tb2.a(strD != null ? 4 : 1)), evgVar, p26Var, ehdVar, mu5Var, pn3Var);
            AtomicReference atomicReference = (AtomicReference) z23Var.h;
            AtomicReference atomicReference2 = (AtomicReference) z23Var.g;
            if (!((Context) z23Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).getString("existing_instance_identifier", "").equals(((sge) z23Var.b).f) || (mceVarD = z23Var.d(1)) == null) {
                mce mceVarD2 = z23Var.d(3);
                if (mceVarD2 != null) {
                    atomicReference2.set(mceVarD2);
                    ((jyg) atomicReference.get()).b(mceVarD2);
                }
                pn3 pn3Var2 = (pn3) z23Var.f;
                nfl nflVar2 = ((jyg) pn3Var2.h).a;
                synchronized (pn3Var2.f) {
                    nflVar = ((jyg) pn3Var2.g).a;
                }
                nflVarK = dok.f(nflVar2, nflVar).k((eg3) ai2Var2.t, new oj8(z23Var, ai2Var2));
            } else {
                atomicReference2.set(mceVarD);
                ((jyg) atomicReference.get()).b(mceVarD);
                nflVarK = leg.l0(null);
            }
            nflVarK.c(executorService3, new qp3((byte) 18));
            lb5 lb5Var2 = qe3Var.i;
            Context context2 = qe3Var.a;
            boolean zC = iv2.c(context2, "com.google.firebase.crashlytics.RequireBuildId", iv2.c(context2, "com.crashlytics.RequireBuildId", true));
            String str12 = l90VarA.b;
            if (zC) {
                if (TextUtils.isEmpty(str12)) {
                    Log.e("FirebaseCrashlytics", ".");
                    Log.e("FirebaseCrashlytics", ".     |  | ");
                    Log.e("FirebaseCrashlytics", ".     |  |");
                    Log.e("FirebaseCrashlytics", ".     |  |");
                    Log.e("FirebaseCrashlytics", ".   \\ |  | /");
                    Log.e("FirebaseCrashlytics", ".    \\    /");
                    Log.e("FirebaseCrashlytics", ".     \\  /");
                    Log.e("FirebaseCrashlytics", ".      \\/");
                    Log.e("FirebaseCrashlytics", ".");
                    Log.e("FirebaseCrashlytics", "The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    Log.e("FirebaseCrashlytics", ".");
                    Log.e("FirebaseCrashlytics", ".      /\\");
                    Log.e("FirebaseCrashlytics", ".     /  \\");
                    Log.e("FirebaseCrashlytics", ".    /    \\");
                    Log.e("FirebaseCrashlytics", ".   / |  | \\");
                    Log.e("FirebaseCrashlytics", ".     |  |");
                    Log.e("FirebaseCrashlytics", ".     |  |");
                    Log.e("FirebaseCrashlytics", ".     |  |");
                    Log.e("FirebaseCrashlytics", ".");
                    ds.r("The Crashlytics build ID is missing. This occurs when the Crashlytics Gradle plugin is missing from your app's build configuration. Please review the Firebase Crashlytics onboarding instructions at https://firebase.google.com/docs/crashlytics/get-started?platform=android#add-plugin");
                    return null;
                }
            } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Configured not to require a build ID.", null);
            }
            String str13 = new du1().a;
            try {
                boolean z = false;
                qe3Var.f = new pe8("crash_marker", lb5Var2, z);
                qe3Var.e = new pe8("initialization_marker", lb5Var2, z);
                ai2 ai2Var4 = ai2Var;
                lb5 lb5Var3 = new lb5(str13, lb5Var2, ai2Var4);
                pe8 pe8Var = new pe8(lb5Var2);
                pq6 pq6Var = new pq6(new j4g[]{new bg2((byte) 25)});
                ((wra) qe3Var.n.t).a(new bh(new te3(lb5Var3), (byte) 7));
                qe3Var.g = new ne3(qe3Var.a, qe3Var.h, qe3Var.b, qe3Var.i, qe3Var.f, l90VarA, lb5Var3, pe8Var, kbe.e(qe3Var.a, qe3Var.h, qe3Var.i, l90VarA, pe8Var, lb5Var3, pq6Var, z23Var, qe3Var.c, qe3Var.l, qe3Var.o, qe3Var.p), qe3Var.m, qe3Var.k, qe3Var.l, qe3Var.o, qe3Var.p);
                pe8 pe8Var2 = qe3Var.e;
                boolean zExists = ((lb5) pe8Var2.q).c((String) pe8Var2.t).exists();
                try {
                    Boolean.TRUE.equals((Boolean) ((eg3) ai2Var4.t).q.submit(new q23(qe3Var, (byte) 1)).get(3L, TimeUnit.SECONDS));
                } catch (Exception unused) {
                }
                ne3 ne3Var = qe3Var.g;
                Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
                ne3Var.o = z23Var;
                ((eg3) ne3Var.e.t).a(new xh1(ne3Var, str13, (byte) 4));
                dg3 dg3Var = new dg3(new ehd(ne3Var), z23Var, defaultUncaughtExceptionHandler, ne3Var.j);
                ne3Var.n = dg3Var;
                Thread.setDefaultUncaughtExceptionHandler(dg3Var);
                if (Build.VERSION.SDK_INT >= 37) {
                    qe3Var.g.c();
                }
                if (!zExists || (context2.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0 && ((activeNetworkInfo = ((ConnectivityManager) context2.getSystemService("connectivity")).getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnectedOrConnecting()))) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Successfully configured exception handler.", null);
                    }
                    ((eg3) ai2Var4.t).a(new xh1(qe3Var, z23Var, (byte) 5));
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Crashlytics did not finish previous background initialization. Initializing synchronously.", null);
                    }
                    qe3Var.b(z23Var);
                }
            } catch (Exception e) {
                Log.e("FirebaseCrashlytics", "Crashlytics was not started due to an exception during initialization", e);
                qe3Var.g = null;
            }
            od5Var = new od5(qe3Var);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.e("FirebaseCrashlytics", "Error retrieving app package info.", e2);
            od5Var = null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 16) {
            String strK = bjb.k(jCurrentTimeMillis2, "Initializing Crashlytics blocked main for ", " ms");
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strK, null);
            }
        }
        return od5Var;
    }

    @Override // defpackage.ka3
    public final Object h(nfl nflVar) {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 4:
                return (nfl) ((Callable) obj).call();
            default:
                ((Runnable) obj).run();
                return leg.l0(null);
        }
    }

    @Override // defpackage.qgg
    public final rgg m(b05 b05Var) {
        Context context = (Context) this.t;
        String str = (String) b05Var.d;
        xv2 xv2Var = (xv2) b05Var.e;
        xv2Var.getClass();
        if (str != null && str.length() != 0) {
            return new wr5(context, str, xv2Var, true, true);
        }
        ds.i("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }
}
