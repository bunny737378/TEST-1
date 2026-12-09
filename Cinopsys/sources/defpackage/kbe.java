package defpackage;

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public final class kbe {
    public final wf3 a;
    public final cg3 b;
    public final rp3 c;
    public final pe8 d;
    public final lb5 e;
    public final ws6 f;
    public final ai2 g;
    public final ocd h;

    public kbe(wf3 wf3Var, cg3 cg3Var, rp3 rp3Var, pe8 pe8Var, lb5 lb5Var, ws6 ws6Var, ai2 ai2Var, ocd ocdVar) {
        this.a = wf3Var;
        this.b = cg3Var;
        this.c = rp3Var;
        this.d = pe8Var;
        this.e = lb5Var;
        this.f = ws6Var;
        this.g = ai2Var;
        this.h = ocdVar;
    }

    public static ip0 a(ip0 ip0Var, pe8 pe8Var, lb5 lb5Var, Map map) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        Map mapUnmodifiableMap3;
        hp0 hp0VarA = ip0Var.a();
        String strD = ((cb5) pe8Var.t).d();
        if (strD != null) {
            hp0VarA.e = new wp0(strD);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean zIsEmpty = map.isEmpty();
        bc4 bc4Var = (bc4) lb5Var.w;
        if (zIsEmpty) {
            ce7 ce7Var = (ce7) ((AtomicMarkableReference) bc4Var.c).getReference();
            synchronized (ce7Var) {
                mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(ce7Var.a));
            }
        } else {
            ce7 ce7Var2 = (ce7) ((AtomicMarkableReference) bc4Var.c).getReference();
            synchronized (ce7Var2) {
                mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(ce7Var2.a));
            }
            HashMap map2 = new HashMap(mapUnmodifiableMap);
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strA = ce7.a(1024, (String) entry.getKey());
                if (map2.size() < 64 || map2.containsKey(strA)) {
                    map2.put(strA, ce7.a(1024, (String) entry.getValue()));
                } else {
                    i++;
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
        }
        List listG = g(mapUnmodifiableMap2);
        ce7 ce7Var3 = (ce7) ((AtomicMarkableReference) ((bc4) lb5Var.x).c).getReference();
        synchronized (ce7Var3) {
            mapUnmodifiableMap3 = Collections.unmodifiableMap(new HashMap(ce7Var3.a));
        }
        List listG2 = g(mapUnmodifiableMap3);
        if (!listG.isEmpty() || !listG2.isEmpty()) {
            jp0 jp0VarA = ip0Var.c.a();
            jp0VarA.b = listG;
            jp0VarA.c = listG2;
            hp0VarA.c = jp0VarA.a();
        }
        return hp0VarA.a();
    }

    public static rf3 b(ip0 ip0Var, lb5 lb5Var) {
        List listA = ((wx6) lb5Var.y).a();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listA.size(); i++) {
            arrayList.add(((jgd) listA.get(i)).c());
        }
        if (arrayList.isEmpty()) {
            return ip0Var;
        }
        hp0 hp0VarA = ip0Var.a();
        vjk vjkVar = new vjk((char) 0);
        vjkVar.C(arrayList);
        hp0VarA.f = vjkVar.k();
        return hp0VarA.a();
    }

    public static to0 c(ApplicationExitInfo applicationExitInfo) {
        String strD = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strD = d(traceInputStream);
            }
        } catch (IOException e) {
            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e, null);
        }
        so0 so0Var = new so0();
        so0Var.c(applicationExitInfo.getImportance());
        so0Var.e(applicationExitInfo.getProcessName());
        so0Var.g(applicationExitInfo.getReason());
        so0Var.i(applicationExitInfo.getTimestamp());
        so0Var.d(applicationExitInfo.getPid());
        so0Var.f(applicationExitInfo.getPss());
        so0Var.h(applicationExitInfo.getRss());
        so0Var.j(strD);
        return so0Var.a();
    }

    public static String d(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                    try {
                        bufferedInputStream.close();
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
            bufferedInputStream.close();
            throw th4;
        }
    }

    public static kbe e(Context context, ws6 ws6Var, lb5 lb5Var, l90 l90Var, pe8 pe8Var, lb5 lb5Var2, pq6 pq6Var, z23 z23Var, pq6 pq6Var2, ge3 ge3Var, ai2 ai2Var, ocd ocdVar) {
        wf3 wf3Var = new wf3(context, ws6Var, l90Var, pq6Var, z23Var);
        cg3 cg3Var = new cg3(lb5Var, z23Var, ge3Var);
        yf3 yf3Var = rp3.b;
        rhi.b(context);
        return new kbe(wf3Var, cg3Var, new rp3(new z9d(rhi.a().c(new bu1(rp3.c, iv2.a)).a("FIREBASE_CRASHLYTICS_REPORT", new bq4("json"), rp3.d), z23Var.e(), pq6Var2)), pe8Var, lb5Var2, ws6Var, ai2Var, ocdVar);
    }

    public static List g(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                vbd.s("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                vbd.s("Null value");
                return null;
            }
            arrayList.add(new vo0(str, str2));
        }
        Collections.sort(arrayList, new xw((byte) 9));
        return Collections.unmodifiableList(arrayList);
    }

    public final ApplicationExitInfo f(String str, List list, Predicate predicate) {
        long jLastModified = this.b.b.d(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoA = qp3.a(it.next());
            if (applicationExitInfoA.getTimestamp() >= jLastModified && predicate.test(applicationExitInfoA)) {
                return applicationExitInfoA;
            }
        }
        return null;
    }

    public final void h(Throwable th, Thread thread, String str, lz4 lz4Var, boolean z) {
        boolean zEquals = str.equals("crash");
        long j = lz4Var.b;
        wf3 wf3Var = this.a;
        Context context = wf3Var.a;
        int i = context.getResources().getConfiguration().orientation;
        pq6 pq6Var = wf3Var.d;
        Stack stack = new Stack();
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            stack.push(cause);
        }
        gy0 gy0Var = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            gy0Var = new gy0(th2.getLocalizedMessage(), th2.getClass().getName(), pq6Var.i(th2.getStackTrace()), gy0Var, (byte) 19);
        }
        gy0 gy0Var2 = gy0Var;
        hp0 hp0Var = new hp0();
        hp0Var.b = str;
        hp0Var.a = j;
        hp0Var.g = (byte) (hp0Var.g | 1);
        kf3 kf3VarB = ksb.a.b(context);
        int i2 = ((tp0) kf3VarB).c;
        Boolean boolValueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList arrayListA = ksb.a(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) gy0Var2.v;
        String name = thread.getName();
        if (name == null) {
            vbd.s("Null name");
            return;
        }
        List listE = wf3.e(stackTraceElementArr, 4);
        if (listE == null) {
            vbd.s("Null frames");
            return;
        }
        arrayList.add(new pp0(4, name, listE));
        if (z) {
            for (Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator(); it.hasNext(); it = it) {
                Map.Entry<Thread, StackTraceElement[]> next = it.next();
                Thread key = next.getKey();
                if (!key.equals(thread)) {
                    StackTraceElement[] stackTraceElementArrI = pq6Var.i(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        vbd.s("Null name");
                        return;
                    }
                    List listE2 = wf3.e(stackTraceElementArrI, 0);
                    if (listE2 == null) {
                        vbd.s("Null frames");
                        return;
                    }
                    arrayList.add(new pp0(0, name2, listE2));
                }
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        np0 np0VarD = wf3.d(gy0Var2, 0);
        op0 op0VarF = wf3.f();
        List listB = wf3Var.b();
        if (listB == null) {
            vbd.s("Null binaries");
            return;
        }
        hp0Var.c = new kp0(new lp0(listUnmodifiableList, np0VarD, null, null, op0VarF, listB), null, null, boolValueOf, kf3VarB, arrayListA, i);
        hp0Var.d = wf3Var.c(i);
        ip0 ip0VarA = hp0Var.a();
        Map map = lz4Var.c;
        pe8 pe8Var = this.d;
        lb5 lb5Var = this.e;
        rf3 rf3VarB = b(a(ip0VarA, pe8Var, lb5Var, map), lb5Var);
        if (z) {
            this.b.e(rf3VarB, lz4Var.a, zEquals);
        } else {
            ((eg3) this.g.u).a(new bob(this, rf3VarB, lz4Var, zEquals));
        }
    }

    public final nfl i(String str, Executor executor) {
        jyg jygVar;
        ArrayList arrayListC = this.b.c();
        ArrayList arrayList = new ArrayList();
        int size = arrayListC.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            File file = (File) arrayListC.get(i);
            try {
                yf3 yf3Var = cg3.g;
                String strF = cg3.f(file);
                yf3Var.getClass();
                arrayList.add(new ro0(yf3.j(strF), file.getName(), file));
            } catch (IOException e) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e);
                file.delete();
            }
            i = i2;
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            ro0 ro0Var = (ro0) obj;
            if (str == null || str.equals(ro0Var.b)) {
                rp3 rp3Var = this.c;
                if (ro0Var.a.f == null || ro0Var.a.g == null) {
                    sd5 sd5VarB = this.f.b(true);
                    qo0 qo0Var = ro0Var.a;
                    String str2 = sd5VarB.a;
                    po0 po0VarA = qo0Var.a();
                    po0VarA.e = str2;
                    qo0 qo0VarA = po0VarA.a();
                    String str3 = sd5VarB.b;
                    po0 po0VarA2 = qo0VarA.a();
                    po0VarA2.f = str3;
                    ro0Var = new ro0(po0VarA2.a(), ro0Var.b, ro0Var.c);
                }
                boolean z = str != null;
                z9d z9dVar = rp3Var.a;
                synchronized (z9dVar.f) {
                    jygVar = new jyg();
                    if (z) {
                        ((AtomicInteger) z9dVar.i.t).getAndIncrement();
                        if (z9dVar.f.size() < z9dVar.e) {
                            xe8 xe8Var = xe8.R;
                            xe8Var.w("Enqueueing report: " + ro0Var.b);
                            xe8Var.w("Queue size: " + z9dVar.f.size());
                            z9dVar.g.execute(new y9d(z9dVar, ro0Var, jygVar, (byte) 0));
                            xe8Var.w("Closing task for report: " + ro0Var.b);
                            jygVar.b(ro0Var);
                        } else {
                            z9dVar.a();
                            String str4 = "Dropping report due to queue being full: " + ro0Var.b;
                            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                Log.d("FirebaseCrashlytics", str4, null);
                            }
                            ((AtomicInteger) z9dVar.i.u).getAndIncrement();
                            jygVar.b(ro0Var);
                        }
                    } else {
                        z9dVar.b(ro0Var, jygVar);
                    }
                }
                arrayList2.add(jygVar.a.e(executor, new vbd(this)));
            }
        }
        return leg.Y0(arrayList2);
    }
}
