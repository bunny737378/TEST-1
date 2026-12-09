package defpackage;

import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class rtk {
    public final ul8 a;
    public boolean b;
    public long c;
    public long d;

    public rtk(ul8 ul8Var) {
        if (ul8Var != null) {
            this.a = ul8Var;
        } else {
            vbd.s("ticker");
            throw null;
        }
    }

    public final void a() {
        if (this.b) {
            ds.r("This stopwatch is already running.");
        } else {
            this.b = true;
            this.d = this.a.j0();
        }
    }

    public final String toString() {
        TimeUnit timeUnit;
        String str;
        long jJ0 = this.b ? (this.a.j0() - this.d) + this.c : this.c;
        long j = jJ0 / 86400000000000L;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (j > 0) {
            timeUnit = TimeUnit.DAYS;
        } else if (jJ0 / 3600000000000L > 0) {
            timeUnit = TimeUnit.HOURS;
        } else if (jJ0 / 60000000000L > 0) {
            timeUnit = TimeUnit.MINUTES;
        } else if (jJ0 / 1000000000 > 0) {
            timeUnit = TimeUnit.SECONDS;
        } else if (jJ0 / 1000000 > 0) {
            timeUnit = TimeUnit.MILLISECONDS;
        } else {
            timeUnit = jJ0 / 1000 > 0 ? TimeUnit.MICROSECONDS : timeUnit2;
        }
        String str2 = String.format(Locale.ROOT, "%.4g", Double.valueOf(jJ0 / timeUnit2.convert(1L, timeUnit)));
        switch (ptk.a[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        return lra.p(str2, " ", str);
    }
}
