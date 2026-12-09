package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.view.View;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class bvc {
    public static /* synthetic */ boolean A(AtomicReference atomicReference, tdb tdbVar, tdb tdbVar2) {
        while (!atomicReference.compareAndSet(tdbVar, tdbVar2)) {
            if (atomicReference.get() != tdbVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void B(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            if (obj instanceof TypedArray) {
                ((TypedArray) obj).recycle();
                return;
            }
            if (obj instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) obj).release();
                return;
            } else if (obj instanceof MediaDrm) {
                ((MediaDrm) obj).release();
                return;
            } else {
                vbd.q();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) obj;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static /* synthetic */ boolean C(AtomicReference atomicReference, tdb tdbVar, tdb tdbVar2) {
        while (!atomicReference.compareAndSet(tdbVar, tdbVar2)) {
            if (atomicReference.get() != tdbVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ String D(int i) {
        switch (i) {
            case 1:
                return "OK";
            case 2:
                return "CANCELLED";
            case 3:
                return "UNKNOWN";
            case 4:
                return "INVALID_ARGUMENT";
            case 5:
                return "DEADLINE_EXCEEDED";
            case 6:
                return "NOT_FOUND";
            case 7:
                return "ALREADY_EXISTS";
            case 8:
                return "PERMISSION_DENIED";
            case 9:
                return "RESOURCE_EXHAUSTED";
            case 10:
                return "FAILED_PRECONDITION";
            case 11:
                return "ABORTED";
            case 12:
                return "OUT_OF_RANGE";
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return "UNIMPLEMENTED";
            case 14:
                return "INTERNAL";
            case 15:
                return "UNAVAILABLE";
            case 16:
                return "DATA_LOSS";
            case 17:
                return "UNAUTHENTICATED";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String E(int i) {
        if (i == 1) {
            return "IDLE";
        }
        if (i == 2) {
            return "QUEUING";
        }
        if (i != 3) {
            return i != 4 ? "null" : "RUNNING";
        }
        return "QUEUED";
    }

    public static final long a(int i, long j) {
        long j2;
        if (i == 1) {
            j2 = 1099511627776L;
        } else if (i == 2) {
            j2 = 1073741824;
        } else if (i == 3) {
            j2 = 1048576;
        } else if (i == 4) {
            j2 = 1024;
        } else {
            if (i != 5) {
                throw null;
            }
            j2 = 1;
        }
        return (j2 * j) / 1024;
    }

    public static final l9g b(int i) {
        return (l9g) l9g.b.get(d(i));
    }

    public static /* synthetic */ boolean c(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
                return false;
            case 4:
            case 5:
                return true;
            case 6:
                return false;
            default:
                throw null;
        }
    }

    public static /* synthetic */ byte d(int i) {
        switch (i) {
            case 1:
                return (byte) 0;
            case 2:
                return (byte) 1;
            case 3:
                return (byte) 2;
            case 4:
                return (byte) 3;
            case 5:
                return (byte) 4;
            case 6:
                return (byte) 5;
            case 7:
                return (byte) 6;
            case 8:
                return (byte) 7;
            case 9:
                return (byte) 8;
            case 10:
                return (byte) 9;
            case 11:
                return (byte) 10;
            case 12:
                return (byte) 11;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return (byte) 12;
            case 14:
                return (byte) 13;
            case 15:
                return (byte) 14;
            case 16:
                return (byte) 15;
            case 17:
                return (byte) 16;
            default:
                throw null;
        }
    }

    public static int f(int i, int i2, Map map) {
        return (map.hashCode() + i) * i2;
    }

    public static int g(t5h t5hVar, int i, int i2) {
        return (t5hVar.hashCode() + i) * i2;
    }

    public static xj7 h(uu5 uu5Var, sr9 sr9Var, e00 e00Var, float f, boolean z) {
        tl8.P(e00Var, uu5Var, sr9Var);
        return new xj7(f, z);
    }

    public static String i(String str, String str2, List list) {
        return str + list + str2;
    }

    public static String j(String str, String str2, boolean z) {
        return str + z + str2;
    }

    public static String k(StringBuilder sb, float f, String str) {
        sb.append(f);
        sb.append(str);
        return sb.toString();
    }

    public static String l(StringBuilder sb, boolean z, char c) {
        sb.append(z);
        sb.append(c);
        return sb.toString();
    }

    public static StringBuilder m(String str, Integer num, String str2, Integer num2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(num);
        sb.append(str2);
        sb.append(num2);
        sb.append(str3);
        return sb;
    }

    public static StringBuilder n(String str, Long l, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(l);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        return sb;
    }

    public static StringBuilder o(String str, boolean z, String str2, boolean z2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(z);
        sb.append(str2);
        sb.append(z2);
        sb.append(str3);
        return sb;
    }

    public static void p(float f, int i, uu5 uu5Var, uu5 uu5Var2, pr9 pr9Var) {
        uu5Var.i0(i);
        ayc.k(uu5Var2, ttf.h(pr9Var, f));
    }

    public static /* synthetic */ void q(int i, String str) {
        if (i == 0) {
            throw new NullPointerException(String.valueOf(str));
        }
    }

    public static void r(uu5 uu5Var, int i, int i2, cz2 cz2Var, uu5 uu5Var2) {
        uu5Var.i0(i);
        cz2Var.p(uu5Var2, Integer.valueOf(i2));
    }

    public static void s(pr9 pr9Var, float f, uu5 uu5Var, boolean z) {
        ayc.k(uu5Var, ttf.h(pr9Var, f));
        uu5Var.r(z);
    }

    public static void t(q6b q6bVar, float f, float f2, float f3, float f4) {
        q6bVar.i(f, f2);
        q6bVar.h(f3, f4);
        q6bVar.c();
    }

    public static void u(kad kadVar, int i, String str, boolean z) {
        kadVar.getClass();
        kadVar.d(Integer.valueOf(i), str, z);
    }

    public static /* synthetic */ void v(View view) {
        throw new ClassCastException();
    }

    public static /* synthetic */ void w(Object obj) throws Exception {
        boolean zIsTerminated;
        if (obj instanceof AutoCloseable) {
            ((AutoCloseable) obj).close();
            return;
        }
        if (!(obj instanceof ExecutorService)) {
            if (obj instanceof TypedArray) {
                ((TypedArray) obj).recycle();
                return;
            }
            if (obj instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) obj).release();
                return;
            } else if (obj instanceof MediaDrm) {
                ((MediaDrm) obj).release();
                return;
            } else {
                vbd.q();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) obj;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static void x(String str, String str2, String str3, StringBuilder sb, boolean z) {
        sb.append(str);
        sb.append(str2);
        sb.append(z);
        sb.append(str3);
    }

    public static void y(StringBuilder sb, int i, String str, boolean z, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(z);
        sb.append(str2);
    }

    public static void z(StringBuilder sb, t5h t5hVar, String str, t5h t5hVar2, String str2) {
        sb.append(t5hVar);
        sb.append(str);
        sb.append(t5hVar2);
        sb.append(str2);
    }
}
