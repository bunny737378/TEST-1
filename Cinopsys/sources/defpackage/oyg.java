package defpackage;

import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class oyg {
    public static final Logger k;
    public static final oyg l;
    public final ehd a;
    public final Logger b;
    public int c;
    public boolean d;
    public long e;
    public int f;
    public int g;
    public final ArrayList h;
    public final ArrayList i;
    public final dt j;

    static {
        Logger logger = Logger.getLogger(oyg.class.getName());
        logger.getClass();
        k = logger;
        nhk nhkVar = new nhk(tb2.q(new StringBuilder(), ohk.b, " TaskRunner"), true);
        ehd ehdVar = new ehd();
        ehdVar.q = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), nhkVar);
        l = new oyg(ehdVar);
    }

    public oyg(ehd ehdVar) {
        Logger logger = k;
        logger.getClass();
        this.a = ehdVar;
        this.b = logger;
        this.c = 10000;
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new dt(this, (byte) 5);
    }

    public final void a(hyg hygVar, long j, boolean z) {
        TimeZone timeZone = ohk.a;
        nyg nygVar = hygVar.c;
        nygVar.getClass();
        if (nygVar.d != hygVar) {
            ds.r("Check failed.");
            return;
        }
        boolean z2 = nygVar.f;
        nygVar.f = false;
        nygVar.d = null;
        this.h.remove(nygVar);
        if (j != -1 && !z2 && !nygVar.c) {
            nygVar.f(hygVar, j, true);
        }
        if (nygVar.e.isEmpty()) {
            return;
        }
        this.i.add(nygVar);
        if (z) {
            return;
        }
        e();
    }

    public final hyg b() {
        long j;
        hyg hygVar;
        boolean z;
        TimeZone timeZone = ohk.a;
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.isEmpty()) {
                return null;
            }
            long jNanoTime = System.nanoTime();
            int size = arrayList.size();
            long jMin = Long.MAX_VALUE;
            int i = 0;
            hyg hygVar2 = null;
            while (true) {
                if (i >= size) {
                    j = jNanoTime;
                    hygVar = null;
                    z = false;
                    break;
                }
                Object obj = arrayList.get(i);
                i++;
                hyg hygVar3 = (hyg) ((nyg) obj).e.get(0);
                j = jNanoTime;
                hygVar = null;
                long jMax = Math.max(0L, hygVar3.d - j);
                if (jMax > 0) {
                    jMin = Math.min(jMax, jMin);
                } else {
                    if (hygVar2 != null) {
                        z = true;
                        break;
                    }
                    hygVar2 = hygVar3;
                }
                jNanoTime = j;
            }
            ArrayList arrayList2 = this.h;
            if (hygVar2 != null) {
                TimeZone timeZone2 = ohk.a;
                hygVar2.d = -1L;
                nyg nygVar = hygVar2.c;
                nygVar.getClass();
                nygVar.e.remove(hygVar2);
                arrayList.remove(nygVar);
                nygVar.d = hygVar2;
                arrayList2.add(nygVar);
                if (z || (!this.d && !arrayList.isEmpty())) {
                    e();
                }
                return hygVar2;
            }
            if (this.d) {
                if (jMin >= this.e - j) {
                    return hygVar;
                }
                notify();
                return hygVar;
            }
            this.d = true;
            this.e = j + jMin;
            try {
                try {
                    TimeZone timeZone3 = ohk.a;
                    if (jMin > 0) {
                        long j2 = jMin / 1000000;
                        long j3 = jMin - (1000000 * j2);
                        if (j2 > 0 || jMin > 0) {
                            wait(j2, (int) j3);
                        }
                    }
                } catch (InterruptedException unused) {
                    TimeZone timeZone4 = ohk.a;
                    for (int size2 = arrayList2.size() - 1; -1 < size2; size2--) {
                        ((nyg) arrayList2.get(size2)).b();
                    }
                    for (int size3 = arrayList.size() - 1; -1 < size3; size3--) {
                        nyg nygVar2 = (nyg) arrayList.get(size3);
                        nygVar2.b();
                        if (nygVar2.e.isEmpty()) {
                            arrayList.remove(size3);
                        }
                    }
                }
                this.d = false;
            } catch (Throwable th) {
                this.d = false;
                throw th;
            }
        }
    }

    public final void c(nyg nygVar) {
        nygVar.getClass();
        TimeZone timeZone = ohk.a;
        if (nygVar.d == null) {
            boolean zIsEmpty = nygVar.e.isEmpty();
            ArrayList arrayList = this.i;
            if (zIsEmpty) {
                arrayList.remove(nygVar);
            } else {
                byte[] bArr = mhk.a;
                if (!arrayList.contains(nygVar)) {
                    arrayList.add(nygVar);
                }
            }
        }
        if (this.d) {
            notify();
        } else {
            e();
        }
    }

    public final nyg d() {
        int i;
        synchronized (this) {
            i = this.c;
            this.c = i + 1;
        }
        return new nyg(this, bjb.C(i, "Q"));
    }

    public final void e() {
        TimeZone timeZone = ohk.a;
        int i = this.f;
        if (i > this.g) {
            return;
        }
        this.f = i + 1;
        ((ThreadPoolExecutor) this.a.q).execute(this.j);
    }
}
