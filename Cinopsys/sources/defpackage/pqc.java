package defpackage;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class pqc {
    public static final int i;
    public jqc b;
    public final jqc e;
    public final jqc f;
    public final long g;
    public final long h;
    public long c = 500;
    public double d = 500.0d;
    public qbh a = new qbh();

    static {
        pv.d();
        i = 1000000;
    }

    public pqc(jqc jqcVar, hi2 hi2Var, f33 f33Var, String str) {
        v33 v33Var;
        long jLongValue;
        u33 u33Var;
        long jLongValue2;
        g43 g43Var;
        h43 h43Var;
        this.b = jqcVar;
        long j = str == "Trace" ? f33Var.j() : f33Var.j();
        byte b = 10;
        if (str == "Trace") {
            synchronized (h43.class) {
                h43Var = h43.E;
                if (h43Var == null) {
                    h43Var = new h43(b);
                    h43.E = h43Var;
                }
            }
            rra rraVar = f33Var.a.getLong("fpr_rl_trace_event_count_fg");
            if (rraVar.b() && f33.k(((Long) rraVar.a()).longValue())) {
                f33Var.c.e("com.google.firebase.perf.TraceEventCountForeground", ((Long) rraVar.a()).longValue());
                jLongValue = ((Long) rraVar.a()).longValue();
            } else {
                rra rraVarC = f33Var.c(h43Var);
                jLongValue = (rraVarC.b() && f33.k(((Long) rraVarC.a()).longValue())) ? ((Long) rraVarC.a()).longValue() : 300L;
            }
        } else {
            synchronized (v33.class) {
                v33Var = v33.E;
                if (v33Var == null) {
                    v33Var = new v33(b);
                    v33.E = v33Var;
                }
            }
            rra rraVar2 = f33Var.a.getLong("fpr_rl_network_event_count_fg");
            if (rraVar2.b() && f33.k(((Long) rraVar2.a()).longValue())) {
                f33Var.c.e("com.google.firebase.perf.NetworkEventCountForeground", ((Long) rraVar2.a()).longValue());
                jLongValue = ((Long) rraVar2.a()).longValue();
            } else {
                rra rraVarC2 = f33Var.c(v33Var);
                jLongValue = (rraVarC2.b() && f33.k(((Long) rraVarC2.a()).longValue())) ? ((Long) rraVarC2.a()).longValue() : 700L;
            }
        }
        long j2 = jLongValue;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.e = new jqc(j2, j, timeUnit);
        this.g = j2;
        long j3 = str == "Trace" ? f33Var.j() : f33Var.j();
        if (str == "Trace") {
            synchronized (g43.class) {
                g43Var = g43.E;
                if (g43Var == null) {
                    g43Var = new g43(b);
                    g43.E = g43Var;
                }
            }
            rra rraVar3 = f33Var.a.getLong("fpr_rl_trace_event_count_bg");
            if (rraVar3.b() && f33.k(((Long) rraVar3.a()).longValue())) {
                f33Var.c.e("com.google.firebase.perf.TraceEventCountBackground", ((Long) rraVar3.a()).longValue());
                jLongValue2 = ((Long) rraVar3.a()).longValue();
            } else {
                rra rraVarC3 = f33Var.c(g43Var);
                jLongValue2 = (rraVarC3.b() && f33.k(((Long) rraVarC3.a()).longValue())) ? ((Long) rraVarC3.a()).longValue() : 30L;
            }
        } else {
            synchronized (u33.class) {
                u33Var = u33.E;
                if (u33Var == null) {
                    u33Var = new u33(b);
                    u33.E = u33Var;
                }
            }
            rra rraVar4 = f33Var.a.getLong("fpr_rl_network_event_count_bg");
            if (rraVar4.b() && f33.k(((Long) rraVar4.a()).longValue())) {
                f33Var.c.e("com.google.firebase.perf.NetworkEventCountBackground", ((Long) rraVar4.a()).longValue());
                jLongValue2 = ((Long) rraVar4.a()).longValue();
            } else {
                rra rraVarC4 = f33Var.c(u33Var);
                jLongValue2 = (rraVarC4.b() && f33.k(((Long) rraVarC4.a()).longValue())) ? ((Long) rraVarC4.a()).longValue() : 70L;
            }
        }
        long j4 = jLongValue2;
        this.f = new jqc(j4, j3, timeUnit);
        this.h = j4;
    }

    public final synchronized void a(boolean z) {
        try {
            this.b = z ? this.e : this.f;
            this.c = z ? this.g : this.h;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x005b A[Catch: all -> 0x007b, TryCatch #0 {, blocks: (B:3:0x0001, B:9:0x002a, B:14:0x004f, B:16:0x005b, B:17:0x0069, B:19:0x0071, B:10:0x0032, B:11:0x003a, B:12:0x003d, B:13:0x0046), top: B:29:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0071 A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:9:0x002a, B:14:0x004f, B:16:0x005b, B:17:0x0069, B:19:0x0071, B:10:0x0032, B:11:0x003a, B:12:0x003d, B:13:0x0046), top: B:29:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0076 A[DONT_GENERATE] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x0076, please report this as an issue */
    public final synchronized boolean b() {
        double d;
        double d2;
        double seconds;
        double d3;
        double d4;
        qbh qbhVar = new qbh();
        qbh qbhVar2 = this.a;
        qbhVar2.getClass();
        double d5 = qbhVar.t - qbhVar2.t;
        jqc jqcVar = this.b;
        long j = jqcVar.a;
        long j2 = jqcVar.b;
        int[] iArr = iqc.a;
        TimeUnit timeUnit = jqcVar.c;
        int i2 = iArr[timeUnit.ordinal()];
        if (i2 == 1) {
            d = j / j2;
            d2 = 1.0E9d;
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    seconds = j / timeUnit.toSeconds(j2);
                } else {
                    d = j / j2;
                    d2 = 1000.0d;
                }
                d3 = (d5 * seconds) / ((double) i);
                if (d3 > 0.0d) {
                    this.d = Math.min(this.d + d3, this.c);
                    this.a = qbhVar;
                }
                d4 = this.d;
                if (d4 >= 1.0d) {
                    return false;
                }
                this.d = d4 - 1.0d;
                return true;
            }
            d = j / j2;
            d2 = 1000000.0d;
        }
        seconds = d * d2;
        d3 = (d5 * seconds) / ((double) i);
        if (d3 > 0.0d) {
            this.d = Math.min(this.d + d3, this.c);
            this.a = qbhVar;
        }
        d4 = this.d;
        if (d4 >= 1.0d) {
            return false;
        }
        this.d = d4 - 1.0d;
        return true;
    }
}
