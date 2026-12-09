package defpackage;

import android.os.Process;
import android.system.Os;
import android.system.OsConstants;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class ce3 {
    public static final pv g = pv.d();
    public static final int h = 1000000;
    public ScheduledFuture e = null;
    public long f = -1;
    public final ConcurrentLinkedQueue a = new ConcurrentLinkedQueue();
    public final ScheduledExecutorService b = Executors.newSingleThreadScheduledExecutor();
    public final String c = "/proc/" + Integer.toString(Process.myPid()) + "/stat";
    public final long d = Os.sysconf(OsConstants._SC_CLK_TCK);

    public static boolean b(long j) {
        return j <= 0;
    }

    public final void a(qbh qbhVar) {
        synchronized (this) {
            try {
                this.b.schedule(new be3(this, qbhVar, (byte) 1), 0L, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                g.f("Unable to collect Cpu Metric: " + e.getMessage());
            }
        }
    }

    public final synchronized void c(long j, qbh qbhVar) {
        this.f = j;
        try {
            this.e = this.b.scheduleAtFixedRate(new be3(this, qbhVar, (byte) 0), 0L, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            g.f("Unable to start collecting Cpu Metrics: " + e.getMessage());
        }
    }

    public final void d(long j, qbh qbhVar) {
        long j2 = this.d;
        if (j2 == -1 || j2 == 0 || b(j)) {
            return;
        }
        if (this.e == null) {
            c(j, qbhVar);
        } else if (this.f != j) {
            e();
            c(j, qbhVar);
        }
    }

    public final void e() {
        ScheduledFuture scheduledFuture = this.e;
        if (scheduledFuture == null) {
            return;
        }
        scheduledFuture.cancel(false);
        this.e = null;
        this.f = -1L;
    }

    public final ee3 f(qbh qbhVar) {
        long j = this.d;
        pv pvVar = g;
        if (qbhVar == null) {
            return null;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(this.c));
            try {
                long jB = qbhVar.b() + qbhVar.q;
                String[] strArrSplit = bufferedReader.readLine().split(" ");
                long j2 = Long.parseLong(strArrSplit[13]);
                long j3 = Long.parseLong(strArrSplit[15]);
                long j4 = Long.parseLong(strArrSplit[14]);
                long j5 = Long.parseLong(strArrSplit[16]);
                de3 de3VarR = ee3.r();
                de3VarR.j();
                ((ee3) de3VarR.t).s(jB);
                double d = (j4 + j5) / j;
                int i = h;
                long jRound = Math.round(d * ((double) i));
                de3VarR.j();
                ((ee3) de3VarR.t).t(jRound);
                long jRound2 = Math.round(((j2 + j3) / j) * ((double) i));
                de3VarR.j();
                ((ee3) de3VarR.t).u(jRound2);
                ee3 ee3Var = (ee3) de3VarR.h();
                bufferedReader.close();
                return ee3Var;
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException e) {
            pvVar.f("Unable to read 'proc/[pid]/stat' file: " + e.getMessage());
            return null;
        } catch (ArrayIndexOutOfBoundsException e2) {
            e = e2;
            pvVar.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NullPointerException e3) {
            e = e3;
            pvVar.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        } catch (NumberFormatException e4) {
            e = e4;
            pvVar.f("Unexpected '/proc/[pid]/stat' file format encountered: " + e.getMessage());
            return null;
        }
    }
}
