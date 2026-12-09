package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import j$.time.Instant;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final class ne3 {
    public static final fe3 u = new fe3((byte) 1);
    public static final Charset v = Charset.forName("UTF-8");
    public final Context a;
    public final pn3 b;
    public final pe8 c;
    public final lb5 d;
    public final ai2 e;
    public final ws6 f;
    public final lb5 g;
    public final l90 h;
    public final pe8 i;
    public final se3 j;
    public final ko k;
    public final ge3 l;
    public final kbe m;
    public dg3 n;
    public z23 o = null;
    public final jyg p = new jyg();
    public final jyg q = new jyg();
    public final jyg r = new jyg();
    public final ocd s;
    public final fpd t;

    public ne3(Context context, ws6 ws6Var, pn3 pn3Var, lb5 lb5Var, pe8 pe8Var, l90 l90Var, lb5 lb5Var2, pe8 pe8Var2, kbe kbeVar, se3 se3Var, ko koVar, ge3 ge3Var, ai2 ai2Var, ocd ocdVar) {
        new AtomicBoolean(false);
        this.a = context;
        this.f = ws6Var;
        this.b = pn3Var;
        this.g = lb5Var;
        this.c = pe8Var;
        this.h = l90Var;
        this.d = lb5Var2;
        this.i = pe8Var2;
        this.j = se3Var;
        this.k = koVar;
        this.l = ge3Var;
        this.m = kbeVar;
        this.e = ai2Var;
        this.s = ocdVar;
        this.t = new fpd(l90Var.b, lb5Var, fpd.c((eg3) ai2Var.v));
    }

    public static void g(ProfilingResult profilingResult) {
        if (profilingResult.getErrorCode() != 0) {
            String strC = bjb.C(profilingResult.getErrorCode(), "Profiling failed; ");
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strC, null);
                return;
            }
            return;
        }
        String str = String.format("Got trigger %d, path: %s", Integer.valueOf(profilingResult.getTriggerType()), profilingResult.getResultFilePath());
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", str, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:104:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:107:0x0308  */
    /* JADX WARN: Code duplicated, block: B:108:0x030a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0311  */
    /* JADX WARN: Code duplicated, block: B:114:0x0321  */
    /* JADX WARN: Code duplicated, block: B:175:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:83:0x0273  */
    /* JADX WARN: Code duplicated, block: B:85:0x0280  */
    /* JADX WARN: Code duplicated, block: B:86:0x0285  */
    /* JADX WARN: Code duplicated, block: B:99:0x02db  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r22v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    public final void a(boolean z, z23 z23Var, boolean z2) {
        ArrayList arrayList;
        int i;
        Throwable th;
        ne3 ne3Var;
        boolean z3;
        String str;
        String strSubstring;
        String str2;
        boolean z4;
        String[] list;
        final jbe jbeVar;
        Throwable th2;
        byte b;
        File file;
        Optional optionalEmpty;
        Object obj;
        String str3;
        ApplicationExitInfo applicationExitInfo;
        String strP;
        List listB;
        FileInputStream fileInputStream;
        se3 se3Var = this.j;
        Context context = this.a;
        ai2.q();
        final kbe kbeVar = this.m;
        ArrayList arrayList2 = new ArrayList(kbeVar.b.d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str4 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && z23Var.e().b.b) {
            lb5 lb5Var = this.g;
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) context.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    pe8 pe8Var = new pe8(lb5Var);
                    pe8Var.t = pe8.u;
                    if (str4 != null) {
                        pe8Var.t = new kmc(lb5Var.d(str4, "userlog"));
                    }
                    ai2 ai2Var = this.e;
                    jl9 jl9Var = new jl9(lb5Var);
                    lb5 lb5Var2 = new lb5(str4, lb5Var, ai2Var);
                    ((ce7) ((AtomicMarkableReference) ((bc4) lb5Var2.w).c).getReference()).c(jl9Var.c(str4, false));
                    ((ce7) ((AtomicMarkableReference) ((bc4) lb5Var2.x).c).getReference()).c(jl9Var.c(str4, true));
                    ((AtomicMarkableReference) lb5Var2.z).set(jl9Var.d(str4), false);
                    wx6 wx6Var = (wx6) lb5Var2.y;
                    File fileD = lb5Var.d(str4, "rollouts-state");
                    if (!fileD.exists() || fileD.length() == 0) {
                        arrayList = arrayList2;
                        jl9.g(fileD, "The file has a length of zero for session: " + str4);
                        listB = Collections.EMPTY_LIST;
                    } else {
                        arrayList = arrayList2;
                        try {
                            fileInputStream = new FileInputStream(fileD);
                            try {
                                try {
                                    listB = jl9.b(iv2.k(fileInputStream));
                                    String str5 = "Loaded rollouts state:\n" + listB + "\nfor session " + str4;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str5, null);
                                    }
                                    iv2.b(fileInputStream, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    jl9.f(fileD);
                                    iv2.b(fileInputStream, "Failed to close rollouts state file.");
                                    listB = Collections.EMPTY_LIST;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                iv2.b(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream = null;
                        } catch (Throwable th4) {
                            th = th4;
                            fileInputStream = null;
                            iv2.b(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    wx6Var.b(listB);
                    ApplicationExitInfo applicationExitInfoF = kbeVar.f(str4, historicalProcessExitReasons, new fbe());
                    if (applicationExitInfoF == null) {
                        String strP2 = bjb.p("No relevant ApplicationExitInfo occurred during session: ", str4);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", strP2, null);
                        }
                    } else {
                        ip0 ip0VarA = kbeVar.a.a("anr", kbe.c(applicationExitInfoF));
                        String strP3 = bjb.p("Persisting anr for session ", str4);
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", strP3, null);
                        }
                        kbeVar.b.e(kbe.b(kbe.a(ip0VarA, pe8Var, lb5Var2, Collections.EMPTY_MAP), lb5Var2), str4, true);
                    }
                    i = 2;
                    th = null;
                } else {
                    arrayList = arrayList2;
                    String strP4 = bjb.p("No ApplicationExitInfo available. Session: ", str4);
                    i = 2;
                    th = null;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", strP4, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                th = null;
                i = 2;
                String strC = bjb.C(i2, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strC, null);
                }
            }
        } else {
            arrayList = arrayList2;
            i = 2;
            th = null;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "ANR feature disabled.", null);
            }
        }
        if (z2 && se3Var.c(str4)) {
            String strP5 = bjb.p("Finalizing native report for session ", str4);
            if (Log.isLoggable("FirebaseCrashlytics", i)) {
                Log.v("FirebaseCrashlytics", strP5, th);
            }
            se3Var.a(str4).getClass();
            Log.w("FirebaseCrashlytics", "No minidump data found for session " + str4, th);
            Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str4, th);
            Log.w("FirebaseCrashlytics", "No native core present", th);
        }
        if (Build.VERSION.SDK_INT < 37 || !z2) {
            ne3Var = this;
        } else {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            String strP6 = bjb.p("Collecting ProfilingManager info for session: ", str4);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strP6, null);
            }
            List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            File filesDir = context.getFilesDir();
            ne3Var = this;
            pe8 pe8Var2 = ne3Var.i;
            lb5 lb5Var3 = ne3Var.d;
            boolean z5 = ne3Var.o.e().g.q;
            cg3 cg3Var = kbeVar.b;
            final byte b2 = 1;
            ApplicationExitInfo applicationExitInfoF2 = kbeVar.f(str4, historicalProcessExitReasons2, new Predicate() { // from class: hbe
                @Override // java.util.function.Predicate
                public final boolean test(Object obj2) {
                    ApplicationExitInfo applicationExitInfo2 = (ApplicationExitInfo) obj2;
                    switch (b2) {
                        case 0:
                            return (applicationExitInfo2.getReason() == 13 && applicationExitInfo2.getDescription() != null && applicationExitInfo2.getDescription().contains("MemoryLimiter:AnonSwap")) || (ms.a() >= 3700002 && applicationExitInfo2.getReason() == 17);
                        default:
                            return applicationExitInfo2.getReason() == 4 && applicationExitInfo2.getProcessStateSummary() != null && applicationExitInfo2.getProcessStateSummary().length != 0 && Arrays.equals(applicationExitInfo2.getProcessStateSummary(), "OOM, Java Heap".getBytes());
                    }
                }
            });
            if (applicationExitInfoF2 != null) {
                jbeVar = new jbe(7, applicationExitInfoF2);
            } else {
                final byte b3 = 0;
                ApplicationExitInfo applicationExitInfoF3 = kbeVar.f(str4, historicalProcessExitReasons2, new Predicate() { // from class: hbe
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj2) {
                        ApplicationExitInfo applicationExitInfo2 = (ApplicationExitInfo) obj2;
                        switch (b3) {
                            case 0:
                                return (applicationExitInfo2.getReason() == 13 && applicationExitInfo2.getDescription() != null && applicationExitInfo2.getDescription().contains("MemoryLimiter:AnonSwap")) || (ms.a() >= 3700002 && applicationExitInfo2.getReason() == 17);
                            default:
                                return applicationExitInfo2.getReason() == 4 && applicationExitInfo2.getProcessStateSummary() != null && applicationExitInfo2.getProcessStateSummary().length != 0 && Arrays.equals(applicationExitInfo2.getProcessStateSummary(), "OOM, Java Heap".getBytes());
                        }
                    }
                });
                if (applicationExitInfoF3 != null) {
                    jbeVar = new jbe(8, applicationExitInfoF3);
                } else {
                    th2 = null;
                    jbeVar = new jbe(0, null);
                }
                b = jbeVar.a;
                if (b == 0) {
                    strP = bjb.p("No trigger present for session: ", str4);
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", strP, th2);
                    }
                } else {
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(cg3Var.b.d(str4, "start-time").lastModified());
                    file = new File(filesDir, "profiling");
                    if (file.exists() || !file.isDirectory()) {
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", "Directory profiling/ doesn't exit", null);
                        }
                        optionalEmpty = Optional.empty();
                    } else {
                        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: ibe
                            @Override // java.io.FilenameFilter
                            public final boolean accept(File file2, String str6) {
                                boolean z6 = str6.toLowerCase().endsWith(".hprof") || str6.toLowerCase().contains(".perfetto-java-heap-dump");
                                if (ms.a() >= 3700002) {
                                    return z6 && str6.contains("profile_trigger-");
                                }
                                return z6;
                            }
                        });
                        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", "No heap dumps present", null);
                            }
                            optionalEmpty = Optional.empty();
                        } else {
                            optionalEmpty = Arrays.stream(fileArrListFiles).filter(new gcd(instantOfEpochMilli, (byte) 3)).findFirst();
                        }
                    }
                    if (z5) {
                        optionalEmpty.map(new t17((byte) 5)).ifPresent(new Consumer() { // from class: gbe
                            @Override // java.util.function.Consumer
                            public final void accept(Object obj2) {
                                String str6 = (String) obj2;
                                String str7 = str4;
                                Log.i("FirebaseCrashlytics", cg5.n("Queueing ", str6, " for upload for session: ", str7), null);
                                kbeVar.h.a(jbeVar.a, str7, str6);
                            }
                        });
                    }
                    Integer numValueOf = Integer.valueOf(b);
                    if (z5) {
                        obj = "yes";
                    } else {
                        obj = "no";
                    }
                    str3 = String.format("Trigger present; %d, heap dump collection enabled? %s, heap dump generated? %s", numValueOf, obj, optionalEmpty.isPresent() ? "yes" : "no");
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str3, null);
                    }
                    if (b == 8 && (applicationExitInfo = jbeVar.b) != null) {
                        kbeVar.b.e(kbe.b(kbe.a(kbeVar.a.a("crash", kbe.c(applicationExitInfo)), pe8Var2, lb5Var3, Collections.EMPTY_MAP), lb5Var3), str4, true);
                    }
                    ztk ztkVar = new ztk((byte) 8, false);
                    zo0 zo0Var = new zo0();
                    zo0Var.c(b);
                    zo0Var.b(z5);
                    zo0Var.d(optionalEmpty.isPresent());
                    ztkVar.G(zo0Var.a());
                    yo0 yo0VarO = ztkVar.o();
                    try {
                        cg3.g.getClass();
                        cg3.g(cg3Var.b.d(str4, "profiling-manager-info"), yf3.a.s(yo0VarO));
                    } catch (IOException e3) {
                        Log.w("FirebaseCrashlytics", "Could not persist Profiling Manager info " + str4, e3);
                    }
                }
            }
            th2 = null;
            b = jbeVar.a;
            if (b == 0) {
                strP = bjb.p("No trigger present for session: ", str4);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", strP, th2);
                }
            } else {
                Instant instantOfEpochMilli2 = Instant.ofEpochMilli(cg3Var.b.d(str4, "start-time").lastModified());
                file = new File(filesDir, "profiling");
                if (file.exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Directory profiling/ doesn't exit", null);
                    }
                    optionalEmpty = Optional.empty();
                } else {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Directory profiling/ doesn't exit", null);
                    }
                    optionalEmpty = Optional.empty();
                }
                if (z5) {
                    optionalEmpty.map(new t17((byte) 5)).ifPresent(new Consumer() { // from class: gbe
                        @Override // java.util.function.Consumer
                        public final void accept(Object obj2) {
                            String str6 = (String) obj2;
                            String str7 = str4;
                            Log.i("FirebaseCrashlytics", cg5.n("Queueing ", str6, " for upload for session: ", str7), null);
                            kbeVar.h.a(jbeVar.a, str7, str6);
                        }
                    });
                }
                Integer numValueOf2 = Integer.valueOf(b);
                if (z5) {
                    obj = "yes";
                } else {
                    obj = "no";
                }
                str3 = String.format("Trigger present; %d, heap dump collection enabled? %s, heap dump generated? %s", numValueOf2, obj, optionalEmpty.isPresent() ? "yes" : "no");
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", str3, null);
                }
                if (b == 8) {
                    kbeVar.b.e(kbe.b(kbe.a(kbeVar.a.a("crash", kbe.c(applicationExitInfo)), pe8Var2, lb5Var3, Collections.EMPTY_MAP), lb5Var3), str4, true);
                }
                ztk ztkVar2 = new ztk((byte) 8, false);
                zo0 zo0Var2 = new zo0();
                zo0Var2.c(b);
                zo0Var2.b(z5);
                zo0Var2.d(optionalEmpty.isPresent());
                ztkVar2.G(zo0Var2.a());
                yo0 yo0VarO2 = ztkVar2.o();
                cg3.g.getClass();
                cg3.g(cg3Var.b.d(str4, "profiling-manager-info"), yf3.a.s(yo0VarO2));
            }
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            ne3Var.l.a(null);
            str = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        cg3 cg3Var2 = kbeVar.b;
        lb5 lb5Var4 = cg3Var2.b;
        lb5Var4.b(".com.google.firebase.crashlytics");
        lb5Var4.b(".com.google.firebase.crashlytics-ndk");
        if (!((String) lb5Var4.t).isEmpty()) {
            lb5Var4.b(".com.google.firebase.crashlytics.files.v1");
            final String str6 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) lb5Var4.u;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: kb5
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str7) {
                    return str7.startsWith(str6);
                }
            })) != null) {
                int length = list.length;
                for (?? r8 = z3; r8 < length; r8++) {
                    lb5Var4.b(list[r8]);
                }
            }
        }
        NavigableSet<String> navigableSetD = cg3Var2.d();
        if (str != null) {
            navigableSetD.remove(str);
        }
        if (navigableSetD.size() > 8) {
            while (navigableSetD.size() > 8) {
                String str7 = (String) navigableSetD.last();
                String strP7 = bjb.p("Removing session over cap: ", str7);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", strP7, null);
                }
                lb5.g(new File((File) lb5Var4.w, str7));
                navigableSetD.remove(str7);
            }
        }
        for (String str8 : navigableSetD) {
            String strP8 = bjb.p("Finalizing report for session ", str8);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strP8, null);
            }
            yf3 yf3Var = cg3.g;
            fe3 fe3Var = cg3.i;
            File file3 = new File((File) lb5Var4.w, str8);
            file3.mkdirs();
            List<File> listI = lb5.i(file3.listFiles(fe3Var));
            if (listI.isEmpty()) {
                String strP9 = lra.p("Session ", str8, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strP9, null);
                }
            } else {
                Collections.sort(listI);
                ArrayList arrayList3 = new ArrayList();
                boolean z6 = z3;
                for (File file4 : listI) {
                    try {
                        String strF = cg3.f(file4);
                        yf3Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(strF));
                            try {
                                ip0 ip0VarD = yf3.d(jsonReader);
                                jsonReader.close();
                                arrayList3.add(cg3Var2.a(str8, ip0VarD));
                                if (z6) {
                                    z4 = true;
                                } else {
                                    String name = file4.getName();
                                    if (name.startsWith("event") && name.endsWith("_")) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                                z6 = z4;
                            } catch (Throwable th5) {
                                try {
                                    jsonReader.close();
                                } catch (Throwable th6) {
                                    th5.addSuppressed(th6);
                                }
                                throw th5;
                            }
                        } catch (IllegalStateException e4) {
                            throw new IOException(e4);
                        }
                    } catch (IOException e5) {
                        Log.w("FirebaseCrashlytics", "Could not add event to report for " + file4, e5);
                    }
                }
                if (arrayList3.isEmpty()) {
                    Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str8, null);
                } else {
                    String strD = new jl9(lb5Var4).d(str8);
                    ai2 ai2Var2 = cg3Var2.d.b;
                    synchronized (ai2Var2) {
                        if (Objects.equals((String) ai2Var2.u, str8)) {
                            str2 = (String) ai2Var2.v;
                        } else {
                            lb5 lb5Var5 = (lb5) ai2Var2.t;
                            fe3 fe3Var2 = ai2.y;
                            File file5 = new File((File) lb5Var5.w, str8);
                            file5.mkdirs();
                            List listI2 = lb5.i(file5.listFiles(fe3Var2));
                            if (listI2.isEmpty()) {
                                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
                                strSubstring = null;
                            } else {
                                strSubstring = ((File) Collections.min(listI2, ai2.z)).getName().substring(4);
                            }
                            str2 = strSubstring;
                        }
                    }
                    File fileD2 = lb5Var4.d(str8, "report");
                    try {
                        String strF2 = cg3.f(fileD2);
                        yf3Var.getClass();
                        qo0 qo0VarJ = yf3.j(strF2);
                        po0 po0VarA = qo0VarJ.a();
                        cp0 cp0Var = qo0VarJ.k;
                        if (cp0Var != null) {
                            bp0 bp0VarA = cp0Var.a();
                            bp0VarA.e = Long.valueOf(jCurrentTimeMillis);
                            bp0VarA.f = z6;
                            bp0VarA.m = (byte) (bp0VarA.m | 2);
                            if (strD != null) {
                                bp0VarA.h = new dq0(strD);
                            }
                            po0VarA.j = bp0VarA.a();
                        }
                        qo0 qo0VarA = po0VarA.a();
                        po0 po0VarA2 = qo0VarA.a();
                        po0VarA2.g = str2;
                        cp0 cp0Var2 = qo0VarA.k;
                        if (cp0Var2 != null) {
                            bp0 bp0VarA2 = cp0Var2.a();
                            bp0VarA2.c = str2;
                            po0VarA2.j = bp0VarA2.a();
                        }
                        qo0 qo0VarA2 = po0VarA2.a();
                        cp0 cp0Var3 = qo0VarA2.k;
                        if (cp0Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        po0 po0VarA3 = qo0VarA2.a();
                        bp0 bp0VarA3 = cp0Var3.a();
                        bp0VarA3.k = arrayList3;
                        po0VarA3.j = bp0VarA3.a();
                        qo0 qo0VarA3 = po0VarA3.a();
                        cp0 cp0Var4 = qo0VarA3.k;
                        if (cp0Var4 != null) {
                            String str9 = "appQualitySessionId: " + str2;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str9, null);
                            }
                            cg3.g(z6 ? new File((File) lb5Var4.y, cp0Var4.b) : new File((File) lb5Var4.x, cp0Var4.b), yf3.a.s(qo0VarA3));
                        }
                    } catch (IOException e6) {
                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileD2, e6);
                    }
                }
            }
            lb5.g(new File((File) lb5Var4.w, str8));
            z3 = false;
        }
        xb0 xb0Var = cg3Var2.c.e().a;
        ArrayList arrayListC = cg3Var2.c();
        int size = arrayListC.size();
        if (size > 4) {
            Iterator it = arrayListC.subList(4, size).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
    }

    public final void b(final String str, Boolean bool) {
        Integer num;
        final Map mapUnmodifiableMap;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strP = bjb.p("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strP, null);
        }
        Locale locale = Locale.US;
        ws6 ws6Var = this.f;
        l90 l90Var = this.h;
        jr0 jr0Var = new jr0(ws6Var.c, l90Var.f, l90Var.g, ws6Var.c().a, tb2.a(l90Var.d != null ? 4 : 1), l90Var.h);
        String str2 = Build.VERSION.RELEASE;
        String str3 = Build.VERSION.CODENAME;
        lr0 lr0Var = new lr0(iv2.h());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        hv2 hv2Var = hv2.q;
        String str4 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str4)) {
            hv2 hv2Var2 = (hv2) hv2.t.get(str4.toLowerCase(locale));
            if (hv2Var2 != null) {
                hv2Var = hv2Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int iOrdinal = hv2Var.ordinal();
        String str5 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jA = iv2.a(context);
        boolean zG = iv2.g();
        int iD = iv2.d();
        String str6 = Build.MANUFACTURER;
        String str7 = Build.PRODUCT;
        this.j.d(str, jCurrentTimeMillis, new ir0(jr0Var, lr0Var, new kr0(iOrdinal, iAvailableProcessors, jA, blockCount, zG, iD)));
        if (bool.booleanValue() && str != null) {
            final lb5 lb5Var = this.d;
            synchronized (((String) lb5Var.t)) {
                lb5Var.t = str;
                ce7 ce7Var = (ce7) ((AtomicMarkableReference) ((bc4) lb5Var.w).c).getReference();
                synchronized (ce7Var) {
                    try {
                        mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(ce7Var.a));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                final List listA = ((wx6) lb5Var.y).a();
                ((eg3) ((ai2) lb5Var.v).u).a(new Runnable() { // from class: qui
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        lb5 lb5Var2 = lb5Var;
                        jl9 jl9Var = (jl9) lb5Var2.u;
                        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) lb5Var2.z;
                        String str8 = (String) atomicMarkableReference.getReference();
                        String str9 = str;
                        if (str8 != null) {
                            jl9Var.j(str9, (String) atomicMarkableReference.getReference());
                        }
                        Map map = mapUnmodifiableMap;
                        if (!map.isEmpty()) {
                            jl9Var.h(str9, map, false);
                        }
                        List list = listA;
                        if (list.isEmpty()) {
                            return;
                        }
                        jl9Var.i(str9, list);
                    }
                });
            }
        }
        pe8 pe8Var = this.i;
        ((cb5) pe8Var.t).a();
        pe8Var.t = pe8.u;
        if (str != null) {
            pe8Var.t = new kmc(((lb5) pe8Var.q).d(str, "userlog"));
        }
        this.l.a(str);
        kbe kbeVar = this.m;
        wf3 wf3Var = kbeVar.a;
        Charset charset = vf3.a;
        po0 po0Var = new po0();
        po0Var.a = "21.1.0";
        l90 l90Var2 = wf3Var.c;
        String str8 = l90Var2.a;
        if (str8 == null) {
            vbd.s("Null gmpAppId");
            return;
        }
        po0Var.b = str8;
        ws6 ws6Var2 = wf3Var.b;
        String str9 = ws6Var2.c().a;
        if (str9 == null) {
            vbd.s("Null installationUuid");
            return;
        }
        po0Var.d = str9;
        po0Var.e = ws6Var2.c().b;
        po0Var.f = ws6Var2.c().c;
        String str10 = l90Var2.f;
        if (str10 == null) {
            vbd.s("Null buildVersion");
            return;
        }
        po0Var.h = str10;
        String str11 = l90Var2.g;
        if (str11 == null) {
            vbd.s("Null displayVersion");
            return;
        }
        po0Var.i = str11;
        po0Var.c = 4;
        po0Var.m = (byte) (po0Var.m | 1);
        bp0 bp0Var = new bp0();
        bp0Var.f = false;
        byte b = (byte) (bp0Var.m | 2);
        bp0Var.d = jCurrentTimeMillis;
        bp0Var.m = (byte) (b | 1);
        if (str == null) {
            vbd.s("Null identifier");
            return;
        }
        bp0Var.b = str;
        String str12 = wf3.g;
        if (str12 == null) {
            vbd.s("Null generator");
            return;
        }
        bp0Var.a = str12;
        String str13 = ws6Var2.c;
        if (str13 == null) {
            vbd.s("Null identifier");
            return;
        }
        pe8 pe8Var2 = l90Var2.h;
        String str14 = ws6Var2.c().a;
        pe8 pe8Var3 = (pe8) pe8Var2.t;
        if (pe8Var3 == null) {
            pe8Var3 = new pe8(pe8Var2);
            pe8Var2.t = pe8Var3;
        }
        pe8 pe8Var4 = pe8Var3;
        String str15 = (String) pe8Var3.q;
        if (pe8Var4 == null) {
            pe8Var4 = new pe8(pe8Var2);
            pe8Var2.t = pe8Var4;
        }
        bp0Var.g = new dp0(str13, str10, str11, str14, str15, (String) pe8Var4.t);
        bq0 bq0Var = new bq0();
        bq0Var.a = 3;
        bq0Var.e = (byte) (bq0Var.e | 1);
        if (str2 == null) {
            vbd.s("Null version");
            return;
        }
        bq0Var.b = str2;
        if (str3 == null) {
            vbd.s("Null buildVersion");
            return;
        }
        bq0Var.c = str3;
        bq0Var.d = iv2.h();
        bq0Var.e = (byte) (bq0Var.e | 2);
        bp0Var.i = bq0Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int iIntValue = 7;
        if (!TextUtils.isEmpty(str4) && (num = (Integer) wf3.f.get(str4.toLowerCase(locale))) != null) {
            iIntValue = num.intValue();
        }
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jA2 = iv2.a(wf3Var.a);
        long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
        boolean zG2 = iv2.g();
        int iD2 = iv2.d();
        fp0 fp0Var = new fp0();
        fp0Var.a = iIntValue;
        byte b2 = (byte) (fp0Var.j | 1);
        fp0Var.j = b2;
        if (str5 == null) {
            vbd.s("Null model");
            return;
        }
        fp0Var.b = str5;
        fp0Var.c = iAvailableProcessors2;
        fp0Var.d = jA2;
        fp0Var.e = blockCount2;
        fp0Var.f = zG2;
        fp0Var.g = iD2;
        fp0Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        if (str6 == null) {
            vbd.s("Null manufacturer");
            return;
        }
        fp0Var.h = str6;
        if (str7 == 0) {
            vbd.s("Null modelClass");
            return;
        }
        fp0Var.i = str7;
        bp0Var.j = fp0Var.a();
        bp0Var.l = 3;
        bp0Var.m = (byte) (bp0Var.m | 4);
        po0Var.j = bp0Var.a();
        qo0 qo0VarA = po0Var.a();
        lb5 lb5Var2 = kbeVar.b.b;
        cp0 cp0Var = qo0VarA.k;
        if (cp0Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str16 = cp0Var.b;
        try {
            cg3.g.getClass();
            cg3.g(lb5Var2.d(str16, "report"), yf3.a.s(qo0VarA));
            File fileD = lb5Var2.d(str16, "start-time");
            long j = cp0Var.d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileD), cg3.e);
            try {
                outputStreamWriter.write("");
                fileD.setLastModified(j * 1000);
                outputStreamWriter.close();
            } catch (Throwable th2) {
                try {
                    outputStreamWriter.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (IOException e) {
            String strP2 = bjb.p("Could not persist report for session ", str16);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strP2, e);
            }
        }
    }

    public final void c() {
        ExecutorService executorService = ((eg3) this.e.u).q;
        ProfilingManager profilingManagerF = z4.f(this.a.getSystemService(z4.p()));
        Log.i("FirebaseCrashlytics", "Registering with ProfilingManager; heap dump collection is ".concat(this.o.e().g.q ? "enabled" : "disabled"), null);
        profilingManagerF.addProfilingTriggers(fk2.q(he3.a().build(), he3.b().build()));
        profilingManagerF.registerForAllProfilingResults(executorService, new Consumer() { // from class: ie3
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                ne3.g((ProfilingResult) obj);
            }
        });
    }

    public final boolean d(z23 z23Var) {
        ai2.q();
        dg3 dg3Var = this.n;
        byte b = 0;
        boolean z = dg3Var != null && dg3Var.e.get();
        xe8 xe8Var = xe8.R;
        if (z) {
            xe8Var.F(null, "Skipping session finalization because a crash has already occurred.");
            return false;
        }
        xe8Var.E("Finalizing previously open sessions.");
        try {
            a(true, z23Var, true);
            xe8Var.E("Closed all previously open sessions.");
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) this.a.getSystemService("connectivity");
                if (connectivityManager != null && !connectivityManager.isActiveNetworkMetered()) {
                    this.s.c().ifPresent(new je3(this, b));
                    return true;
                }
            } catch (Exception e) {
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", "Can't figure out if network is metered, defaulting to yes; ", e);
                }
            }
            Log.i("FirebaseCrashlytics", "Won't upload heap dumps due to metered network", null);
            return true;
        } catch (Exception e2) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e2);
            return false;
        }
    }

    public final String e() {
        NavigableSet navigableSetD = this.m.b.d();
        if (navigableSetD.isEmpty()) {
            return null;
        }
        return (String) navigableSetD.first();
    }

    public final String f() throws IOException {
        InputStream resourceAsStream;
        Context context = this.a;
        int iE = iv2.e(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = iE == 0 ? null : context.getResources().getString(iE);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(v), 0);
        }
        ClassLoader classLoader = ne3.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            Log.i("FirebaseCrashlytics", "No version control information found", null);
            return null;
        }
        try {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from file", null);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = resourceAsStream.read(bArr);
                    if (i == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String strEncodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return strEncodeToString;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            resourceAsStream.close();
            throw th4;
        }
    }

    public final nfl h() {
        nfl nflVarV;
        ArrayList arrayList = new ArrayList();
        for (File file : lb5.i(((File) this.g.v).listFiles(u))) {
            try {
                long j = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    nflVarV = leg.l0(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    nflVarV = leg.V(new ScheduledThreadPoolExecutor(1), new me3(this, j));
                }
                arrayList.add(nflVarV);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return leg.Y0(arrayList);
    }

    public final void i() {
        try {
            String strF = f();
            if (strF != null) {
                try {
                    this.d.j(strF);
                } catch (IllegalArgumentException e) {
                    Context context = this.a;
                    if (context != null) {
                        String str = iv2.a;
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            throw e;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e2);
        }
    }

    public final void j(nfl nflVar) {
        nfl nflVar2;
        nfl nflVarF;
        jyg jygVar = this.p;
        lb5 lb5Var = this.m.b.b;
        if (lb5.i(((File) lb5Var.x).listFiles()).isEmpty() && lb5.i(((File) lb5Var.y).listFiles()).isEmpty() && lb5.i(((File) lb5Var.z).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            jygVar.b(Boolean.FALSE);
            return;
        }
        xe8 xe8Var = xe8.R;
        xe8Var.E("Crash reports are available to be sent.");
        pn3 pn3Var = this.b;
        if (pn3Var.k()) {
            xe8Var.w("Automatic data collection is enabled. Allowing upload.");
            jygVar.b(Boolean.FALSE);
            nflVarF = leg.l0(Boolean.TRUE);
        } else {
            xe8Var.w("Automatic data collection is disabled.");
            xe8Var.E("Notifying that unsent reports are available.");
            jygVar.b(Boolean.TRUE);
            synchronized (pn3Var.f) {
                nflVar2 = ((jyg) pn3Var.g).a;
            }
            ae0 ae0Var = new ae0((byte) 15);
            nflVar2.getClass();
            vjd vjdVar = lyg.a;
            nfl nflVar3 = new nfl();
            nflVar2.b.c(new x1l(vjdVar, ae0Var, nflVar3));
            nflVar2.p();
            xe8Var.w("Waiting for send/deleteUnsentReports to be called.");
            nflVarF = dok.f(nflVar3, this.q.a);
        }
        nflVarF.k((eg3) this.e.t, new pe8((Object) this, (Object) nflVar, false));
    }
}
