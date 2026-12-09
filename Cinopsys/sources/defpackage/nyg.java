package defpackage;

import java.util.ArrayList;
import java.util.TimeZone;
import java.util.concurrent.RejectedExecutionException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public final class nyg {
    public final oyg a;
    public final String b;
    public boolean c;
    public hyg d;
    public final ArrayList e = new ArrayList();
    public boolean f;

    public nyg(oyg oygVar, String str) {
        this.a = oygVar;
        this.b = str;
    }

    public static void c(nyg nygVar, String str, long j, et5 et5Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        boolean z = (i & 4) != 0;
        nygVar.getClass();
        str.getClass();
        et5Var.getClass();
        nygVar.d(new hc4(str, z, et5Var), j);
    }

    public final void a() {
        oyg oygVar = this.a;
        TimeZone timeZone = ohk.a;
        synchronized (oygVar) {
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final boolean b() {
        hyg hygVar = this.d;
        if (hygVar != null && hygVar.b) {
            this.f = true;
        }
        ArrayList arrayList = this.e;
        boolean z = false;
        for (int size = arrayList.size() - 1; -1 < size; size--) {
            if (((hyg) arrayList.get(size)).b) {
                Logger logger = this.a.b;
                hyg hygVar2 = (hyg) arrayList.get(size);
                if (logger.isLoggable(Level.FINE)) {
                    c6e.U(logger, hygVar2, this, "canceled");
                }
                arrayList.remove(size);
                z = true;
            }
        }
        return z;
    }

    public final void d(hyg hygVar, long j) {
        hygVar.getClass();
        synchronized (this.a) {
            if (this.c) {
                boolean z = hygVar.b;
                Logger logger = this.a.b;
                if (!z) {
                    if (logger.isLoggable(Level.FINE)) {
                        c6e.U(logger, hygVar, this, "schedule failed (queue is shutdown)");
                    }
                    throw new RejectedExecutionException();
                }
                if (logger.isLoggable(Level.FINE)) {
                    c6e.U(logger, hygVar, this, "schedule canceled (queue is shutdown)");
                }
            } else if (f(hygVar, j, false)) {
                this.a.c(this);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0040  */
    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:0x004e  */
    /* JADX WARN: Code duplicated, block: B:24:0x0063  */
    /* JADX WARN: Code duplicated, block: B:26:0x0072 A[LOOP:0: B:23:0x0061->B:26:0x0072, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:37:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[EDGE_INSN: B:38:0x0076->B:28:0x0076 BREAK  A[LOOP:0: B:23:0x0061->B:26:0x0072], SYNTHETIC] */
    public final boolean f(hyg hygVar, long j, boolean z) {
        int size;
        int size2;
        int i;
        Object obj;
        long j2;
        String strConcat;
        Logger logger = this.a.b;
        hygVar.getClass();
        nyg nygVar = hygVar.c;
        if (nygVar != this) {
            if (nygVar != null) {
                ds.r("task is in multiple queues");
                return false;
            }
            hygVar.c = this;
        }
        long jNanoTime = System.nanoTime();
        long j3 = jNanoTime + j;
        ArrayList arrayList = this.e;
        int iIndexOf = arrayList.indexOf(hygVar);
        if (iIndexOf == -1) {
            hygVar.d = j3;
            if (logger.isLoggable(Level.FINE)) {
                j2 = j3 - jNanoTime;
                if (z) {
                    strConcat = "run again after ".concat(c6e.e0(j2));
                } else {
                    strConcat = "scheduled after ".concat(c6e.e0(j2));
                }
                c6e.U(logger, hygVar, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((hyg) obj).d - jNanoTime <= j) {
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, hygVar);
            if (size2 == 0) {
                return true;
            }
        } else if (hygVar.d > j3) {
            arrayList.remove(iIndexOf);
            hygVar.d = j3;
            if (logger.isLoggable(Level.FINE)) {
                j2 = j3 - jNanoTime;
                if (z) {
                    strConcat = "run again after ".concat(c6e.e0(j2));
                } else {
                    strConcat = "scheduled after ".concat(c6e.e0(j2));
                }
                c6e.U(logger, hygVar, this, strConcat);
            }
            size = arrayList.size();
            size2 = 0;
            i = 0;
            while (true) {
                if (i < size) {
                    size2 = -1;
                    break;
                }
                obj = arrayList.get(i);
                i++;
                if (((hyg) obj).d - jNanoTime <= j) {
                    break;
                    break;
                }
                size2++;
            }
            if (size2 == -1) {
                size2 = arrayList.size();
            }
            arrayList.add(size2, hygVar);
            if (size2 == 0) {
                return true;
            }
        } else if (logger.isLoggable(Level.FINE)) {
            c6e.U(logger, hygVar, this, "already scheduled");
            return false;
        }
        return false;
    }

    public final void g() {
        oyg oygVar = this.a;
        TimeZone timeZone = ohk.a;
        synchronized (oygVar) {
            this.c = true;
            if (b()) {
                this.a.c(this);
            }
        }
    }

    public final String toString() {
        return this.b;
    }
}
