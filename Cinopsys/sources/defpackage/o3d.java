package defpackage;

import android.app.Application;
import android.content.Context;
import com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient;
import java.util.Collections;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class o3d implements se5 {
    public static final Random j = new Random();
    public static final HashMap k = new HashMap();
    public final Context b;
    public final ScheduledExecutorService c;
    public final nd5 d;
    public final wd5 e;
    public final jd5 f;
    public final hgc g;
    public final String h;
    public final HashMap a = new HashMap();
    public final HashMap i = new HashMap();

    public o3d(Context context, ScheduledExecutorService scheduledExecutorService, nd5 nd5Var, wd5 wd5Var, jd5 jd5Var, hgc hgcVar) {
        this.b = context;
        this.c = scheduledExecutorService;
        this.d = nd5Var;
        this.e = wd5Var;
        this.f = jd5Var;
        this.g = hgcVar;
        nd5Var.a();
        this.h = nd5Var.c.b;
        AtomicReference atomicReference = n3d.a;
        Application application = (Application) context.getApplicationContext();
        AtomicReference atomicReference2 = n3d.a;
        if (atomicReference2.get() == null) {
            n3d n3dVar = new n3d();
            while (!atomicReference2.compareAndSet(null, n3dVar)) {
                if (atomicReference2.get() != null) {
                }
            }
            y11.b(application);
            y11.w.a(n3dVar);
        }
        leg.V(scheduledExecutorService, new q23(this, (byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0032  */
    public final synchronized oe5 a(nd5 nd5Var, String str, wd5 wd5Var, jd5 jd5Var, Executor executor, s23 s23Var, s23 s23Var2, s23 s23Var3, z23 z23Var, a33 a33Var, g33 g33Var, gy0 gy0Var) {
        String str2;
        nd5 nd5Var2;
        jd5 jd5Var2;
        Context context;
        if (this.a.containsKey(str)) {
            str2 = str;
        } else {
            Context context2 = this.b;
            if (str.equals("firebase")) {
                nd5Var.a();
                nd5Var2 = nd5Var;
                if (nd5Var2.b.equals("[DEFAULT]")) {
                    jd5Var2 = jd5Var;
                }
                context = this.b;
                synchronized (this) {
                    try {
                        ScheduledExecutorService scheduledExecutorService = this.c;
                        pe8 pe8Var = new pe8();
                        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
                        pe8Var.q = copyOnWriteArraySet;
                        str2 = str;
                        pe8Var.t = new e33(nd5Var2, wd5Var, z23Var, s23Var2, context, str, copyOnWriteArraySet, g33Var, scheduledExecutorService);
                        oe5 oe5Var = new oe5(context2, jd5Var2, executor, s23Var, s23Var2, s23Var3, z23Var, a33Var, g33Var, pe8Var, gy0Var);
                        s23Var2.b();
                        s23Var3.b();
                        s23Var.b();
                        this.a.put(str2, oe5Var);
                        k.put(str2, oe5Var);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                nd5Var2 = nd5Var;
            }
            jd5Var2 = null;
            context = this.b;
            synchronized (this) {
                ScheduledExecutorService scheduledExecutorService2 = this.c;
                pe8 pe8Var2 = new pe8();
                CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
                pe8Var2.q = copyOnWriteArraySet2;
                str2 = str;
                pe8Var2.t = new e33(nd5Var2, wd5Var, z23Var, s23Var2, context, str, copyOnWriteArraySet2, g33Var, scheduledExecutorService2);
                oe5 oe5Var2 = new oe5(context2, jd5Var2, executor, s23Var, s23Var2, s23Var3, z23Var, a33Var, g33Var, pe8Var2, gy0Var);
                s23Var2.b();
                s23Var3.b();
                s23Var.b();
                this.a.put(str2, oe5Var2);
                k.put(str2, oe5Var2);
            }
        }
        return (oe5) this.a.get(str2);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0062  */
    public final synchronized oe5 b(String str) {
        Throwable th;
        pq6 pq6Var;
        try {
            try {
                s23 s23VarC = c(str, "fetch");
                s23 s23VarC2 = c(str, "activate");
                s23 s23VarC3 = c(str, "defaults");
                Context context = this.b;
                try {
                    boolean z = false;
                    g33 g33Var = new g33(context.getSharedPreferences("frc_" + this.h + "_" + str + "_settings", 0));
                    a33 a33Var = new a33(this.c, s23VarC2, s23VarC3);
                    nd5 nd5Var = this.d;
                    hgc hgcVar = this.g;
                    nd5Var.a();
                    if (nd5Var.b.equals("[DEFAULT]")) {
                        try {
                            if (str.equals("firebase")) {
                                pq6Var = new pq6(hgcVar);
                            } else {
                                pq6Var = null;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            throw th;
                        }
                    } else {
                        pq6Var = null;
                    }
                    if (pq6Var != null) {
                        m3d m3dVar = new m3d(pq6Var);
                        synchronized (a33Var.a) {
                            a33Var.a.add(m3dVar);
                        }
                    }
                    pq6 pq6Var2 = new pq6((byte) 25, z);
                    pq6Var2.t = s23VarC2;
                    pq6Var2.u = s23VarC3;
                    ScheduledExecutorService scheduledExecutorService = this.c;
                    gy0 gy0Var = new gy0((byte) 14, z);
                    gy0Var.w = Collections.newSetFromMap(new ConcurrentHashMap());
                    gy0Var.t = s23VarC2;
                    gy0Var.u = pq6Var2;
                    gy0Var.v = scheduledExecutorService;
                    return a(this.d, str, this.e, this.f, this.c, s23VarC, s23VarC2, s23VarC3, d(str, s23VarC, g33Var), a33Var, g33Var, gy0Var);
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th = th;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            th = th;
            throw th;
        }
    }

    public final s23 c(String str, String str2) {
        h33 h33Var;
        s23 s23Var;
        String strQ = tb2.q(tb2.t("frc_", this.h, "_", str, "_"), str2, ".json");
        ScheduledExecutorService scheduledExecutorService = this.c;
        Context context = this.b;
        HashMap map = h33.c;
        synchronized (h33.class) {
            HashMap map2 = h33.c;
            if (!map2.containsKey(strQ)) {
                map2.put(strQ, new h33(context, strQ));
            }
            h33Var = (h33) map2.get(strQ);
        }
        HashMap map3 = s23.d;
        synchronized (s23.class) {
            String str3 = h33Var.b;
            HashMap map4 = s23.d;
            if (!map4.containsKey(str3)) {
                map4.put(str3, new s23(scheduledExecutorService, h33Var));
            }
            s23Var = (s23) map4.get(str3);
        }
        return s23Var;
    }

    public final synchronized z23 d(String str, s23 s23Var, g33 g33Var) {
        wd5 wd5Var;
        Object ry2Var;
        ScheduledExecutorService scheduledExecutorService;
        Random random;
        String str2;
        nd5 nd5Var;
        wd5Var = this.e;
        nd5 nd5Var2 = this.d;
        nd5Var2.a();
        ry2Var = nd5Var2.b.equals("[DEFAULT]") ? this.g : new ry2((byte) 9);
        scheduledExecutorService = this.c;
        random = j;
        nd5 nd5Var3 = this.d;
        nd5Var3.a();
        str2 = nd5Var3.c.a;
        nd5Var = this.d;
        nd5Var.a();
        return new z23(wd5Var, ry2Var, scheduledExecutorService, random, s23Var, new ConfigFetchHttpClient(this.b, nd5Var.c.b, str2, str, g33Var.a.getLong("fetch_timeout_in_seconds", 60L), g33Var.a.getLong("fetch_timeout_in_seconds", 60L)), g33Var, this.i);
    }
}
