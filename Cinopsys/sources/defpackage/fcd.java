package defpackage;

import android.util.Log;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class fcd implements tfi {
    public final hz3 a;
    public final String b;
    public final String c;
    public final String d;
    public String e;
    public final xa5 f;
    public final ztk g;
    public double h;
    public long i;
    public final Random j;
    public epd k;
    public int l;
    public short m;

    public fcd(String str, String str2, hz3 hz3Var, xa5 xa5Var, String str3, ztk ztkVar, boolean z) {
        if (z) {
            this.e = str;
        } else {
            this.b = str;
            this.c = str2;
            this.d = str3;
        }
        this.a = hz3Var == null ? new hz3((byte) 1) : hz3Var;
        this.g = ztkVar;
        this.f = xa5Var;
        this.h = 0.0d;
        this.i = 1L;
        this.j = new Random();
    }

    public static boolean e(iv ivVar) {
        String strB;
        hz3 hz3Var = (hz3) ivVar.b;
        return (hz3Var == null || (strB = hz3Var.b("X-Goog-Upload-Status")) == null || !dbg.P("final", strB)) ? false : true;
    }

    public static boolean f(iv ivVar) {
        String strB;
        hz3 hz3Var = (hz3) ivVar.b;
        return hz3Var != null && (strB = hz3Var.b("X-Goog-Upload-Status")) != null && dbg.P("active", strB) && ivVar.a == 200;
    }

    @Override // defpackage.tfi
    public final g78 a() {
        j78 j78Var = new j78(new zw3(this, (byte) 3));
        Locale locale = Locale.ROOT;
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new x7h(Executors.defaultThreadFactory(), "Scotty-Uploader-ResumableTransfer-%d", new AtomicLong(0L)));
        executorServiceNewSingleThreadExecutor.submit(j78Var);
        executorServiceNewSingleThreadExecutor.shutdown();
        return j78Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.tfi
    public final synchronized void b(c2i c2iVar, int i, int i2) {
        try {
            if (!(i2 >= 0)) {
                throw new IllegalArgumentException("Progress threshold (millis) must be greater or equal to 0");
            }
            this.k = (epd) c2iVar;
            this.l = 1048576;
            this.m = i2;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // defpackage.tfi
    public final long c() {
        return this.f.c0();
    }

    public final void d(ufi ufiVar) throws ufi {
        if (this.h >= 60.0d) {
            throw ufiVar;
        }
        double dNextDouble = this.j.nextDouble();
        try {
            double d = this.h;
            long j = this.i;
            this.h = (j * dNextDouble) + d;
            Thread.sleep((long) (j * 1000 * dNextDouble));
        } catch (InterruptedException unused) {
        }
        this.i <<= 1;
    }

    public final iv g(boolean z) throws ufi {
        j27 j27Var;
        String str;
        boolean z2;
        hz3 hz3Var;
        iv ivVarH;
        hz3 hz3Var2 = this.a;
        xa5 xa5Var = this.f;
        boolean z3 = z;
        while (true) {
            if (z3) {
                hz3 hz3Var3 = hz3Var2 == null ? new hz3((byte) 1) : hz3Var2;
                while (true) {
                    try {
                        ivVarH = h(hz3Var3, "query", new lcg(""));
                        boolean zE = e(ivVarH);
                        hz3 hz3Var4 = (hz3) ivVarH.b;
                        if (zE) {
                            break;
                        }
                        if (f(ivVarH)) {
                            String strB = hz3Var4.b("X-Goog-Upload-Chunk-Granularity");
                            if (strB != null) {
                                try {
                                    Integer.parseInt(strB);
                                } catch (NumberFormatException e) {
                                    throw new ufi(5, "Server returned an invalid chunk granularity.", e);
                                }
                            }
                            try {
                                long j = Long.parseLong(hz3Var4.b("X-Goog-Upload-Size-Received"));
                                if (j < xa5Var.c()) {
                                    StringBuilder sbU = bjb.u(xa5Var.c(), "The server lost bytes that were previously committed. Our offset: ", ", server offset: ");
                                    sbU.append(j);
                                    throw new ufi(5, sbU.toString(), null);
                                }
                                if (j < xa5Var.c0()) {
                                    synchronized (xa5Var) {
                                        xa5Var.u = xa5Var.t;
                                    }
                                }
                                while (xa5Var.c0() < j) {
                                    try {
                                        if (!xa5Var.S()) {
                                            long jC0 = xa5Var.c0();
                                            StringBuilder sbU2 = bjb.u(j, "Upload stream does not have more data but it should. Maybe the caller passed in a data stream to upload with a mark position that didn't match the transfer handle? Confirmed offset from server: ", " Size: ");
                                            sbU2.append(jC0);
                                            throw new ufi(3, sbU2.toString(), null);
                                        }
                                        try {
                                            xa5Var.skip(j - xa5Var.c0());
                                            xa5Var.g();
                                        } catch (IOException e2) {
                                            throw new ufi(3, "Could not skip in the data stream.", e2);
                                        }
                                    } catch (IOException e3) {
                                        throw new ufi(3, "Could not call hasMoreData() on upload stream.", e3);
                                    }
                                }
                                if (xa5Var.c0() > xa5Var.c()) {
                                    xa5Var.g();
                                    this.i = 1L;
                                    this.h = 0.0d;
                                }
                                ivVarH = null;
                                break;
                            } catch (NumberFormatException e4) {
                                throw new ufi(5, "Failed to parse X-Goog-Upload-Size-Received header", e4);
                            }
                        }
                        if (ivVarH.a / 100 == 4) {
                            break;
                        }
                        d(new ufi(5, ivVarH.q(), null));
                    } catch (ufi e5) {
                        if (!bvc.c(e5.q)) {
                            throw e5;
                        }
                        d(e5);
                    }
                }
                if (ivVarH != null) {
                    return ivVarH;
                }
                z3 = false;
            }
            try {
                byte b = 25;
                if (xa5Var.S()) {
                    synchronized (xa5Var) {
                    }
                    j27Var = new j27(xa5Var, Boolean.TRUE, b);
                } else {
                    j27Var = new j27(xa5Var, Boolean.TRUE, b);
                }
                pp3 pp3Var = (pp3) j27Var.t;
                boolean zBooleanValue = ((Boolean) j27Var.u).booleanValue();
                try {
                    if (xa5Var.S()) {
                        str = zBooleanValue ? "upload, finalize" : "upload";
                    } else {
                        str = "finalize";
                    }
                    epd epdVar = this.k;
                    if (epdVar != null) {
                        epdVar.x(this);
                    }
                    if (hz3Var2 == null) {
                        z2 = true;
                        hz3Var = new hz3((byte) 1);
                    } else {
                        z2 = true;
                        hz3Var = hz3Var2;
                    }
                    hz3Var.c("X-Goog-Upload-Offset", Long.toString(xa5Var.c0()));
                    try {
                        iv ivVarH2 = h(hz3Var, str, pp3Var);
                        if (!e(ivVarH2)) {
                            if (!f(ivVarH2)) {
                                int i = ivVarH2.a;
                                if (i / 100 != 4 || i == 400) {
                                    d(new ufi(5, ivVarH2.q(), null));
                                    z3 = z2;
                                }
                            } else {
                                if (zBooleanValue) {
                                    throw new ufi(5, "Finalize call returned active state.", null);
                                }
                                if (xa5Var.c0() > xa5Var.c()) {
                                    xa5Var.g();
                                    this.i = 1L;
                                    this.h = 0.0d;
                                }
                            }
                        }
                        return ivVarH2;
                    } catch (ufi e6) {
                        if (!bvc.c(e6.q)) {
                            throw e6;
                        }
                        d(e6);
                    }
                } catch (IOException e7) {
                    throw new ufi(3, "Could not call hasMoreData() on upload stream.", e7);
                }
            } catch (IOException e8) {
                throw new ufi(3, "Could not call hasMoreData() on upload stream.", e8);
            }
        }
    }

    public final iv h(hz3 hz3Var, String str, pp3 pp3Var) throws ufi {
        Future futureA;
        synchronized (this) {
        }
        byte b = 1;
        hz3 hz3Var2 = new hz3((byte) 1);
        hz3Var2.c("X-Goog-Upload-Protocol", "resumable");
        hz3Var2.c("X-Goog-Upload-Command", str);
        for (String str2 : Collections.unmodifiableSet(hz3Var.b.keySet())) {
            Iterator it = hz3Var.a(str2).iterator();
            while (it.hasNext()) {
                hz3Var2.c(str2, (String) it.next());
            }
        }
        if (!hz3Var2.b.containsKey("X-Goog-Hash".toLowerCase(Locale.US))) {
            sra sraVarB = qqh.b();
            if (sraVarB.b()) {
                hz3Var2.c("X-Goog-Hash", (String) sraVarB.a());
            }
        }
        cr6 cr6VarT = this.g.t(str.equals("start") ? this.b : this.e, str.contains("start") ? this.c : "PUT", hz3Var2, pp3Var);
        if (this.k != null && !str.equals("start")) {
            synchronized (this) {
                cr6VarT.b(new q2a(this, this.k, b), this.l, this.m);
            }
        }
        synchronized (this) {
            futureA = cr6VarT.a();
        }
        try {
            vfi vfiVar = (vfi) ((FutureTask) futureA).get();
            ufi ufiVar = vfiVar.a;
            if (ufiVar == null) {
                return vfiVar.b;
            }
            if (ufiVar.q != 2) {
                throw ufiVar;
            }
            synchronized (this) {
            }
            throw new ufi(4, "", null);
        } catch (InterruptedException | ExecutionException e) {
            fn2.h(bjb.p("Unexpected error occurred: ", e.getMessage()), e);
            return null;
        }
    }

    public final iv i(boolean z) throws ufi {
        iv ivVarH;
        synchronized (this) {
        }
        this.i = 1L;
        this.h = 0.0d;
        while (true) {
            try {
                hz3 hz3Var = this.a;
                String str = this.d;
                if (str == null) {
                    str = "";
                }
                ivVarH = h(hz3Var, "start", new lcg(str));
                if (e(ivVarH)) {
                    break;
                }
                if (f(ivVarH)) {
                    hz3 hz3Var2 = (hz3) ivVarH.b;
                    String strB = hz3Var2.b("X-Goog-Upload-URL");
                    try {
                        new URL(strB);
                        this.e = strB;
                        synchronized (this) {
                            epd epdVar = this.k;
                            if (epdVar != null) {
                                String str2 = this.e;
                                if (str2 != null) {
                                    String str3 = "Scotty handle available: " + str2;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str3, null);
                                    }
                                    epdVar.g0(this.e);
                                }
                                this.k.getClass();
                            }
                        }
                        String strB2 = hz3Var2.b("X-Goog-Upload-Chunk-Granularity");
                        if (strB2 != null) {
                            try {
                                Integer.parseInt(strB2);
                            } catch (NumberFormatException e) {
                                throw new ufi(5, "Server returned an invalid chunk granularity.", e);
                            }
                        }
                        if (z) {
                            break;
                        }
                        return g(false);
                    } catch (MalformedURLException e2) {
                        throw new ufi(5, "Server returned an invalid upload url.", e2);
                    }
                }
                if (ivVarH.a / 100 == 4) {
                    break;
                }
                d(new ufi(5, ivVarH.q(), null));
            } catch (ufi e3) {
                if (!bvc.c(e3.q)) {
                    throw e3;
                }
                d(e3);
            }
        }
        return ivVarH;
    }
}
