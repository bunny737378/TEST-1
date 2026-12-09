package defpackage;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.temporal.ChronoUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class ia8 {
    public static final long a = LocalDate.MIN.toEpochDay();
    public static final long b = LocalDate.MAX.toEpochDay();
    public static final /* synthetic */ int c = 0;

    public static final int a(ea8 ea8Var, ea8 ea8Var2) {
        ea8Var.getClass();
        ea8Var2.getClass();
        return lyb.s(ea8Var.q.until(ea8Var2.q, ChronoUnit.DAYS));
    }

    public static final ea8 b(ea8 ea8Var, long j, xt3 xt3Var) throws Exception {
        LocalDate localDatePlusMonths;
        ea8Var.getClass();
        LocalDate localDate = ea8Var.q;
        xt3Var.getClass();
        try {
            if (xt3Var instanceof zt3) {
                long jAddExact = Math.addExact(localDate.toEpochDay(), Math.multiplyExact(j, ((zt3) xt3Var).d));
                long j2 = a;
                if (jAddExact > b || j2 > jAddExact) {
                    throw new DateTimeException("The resulting day " + jAddExact + " is out of supported LocalDate range.");
                }
                localDatePlusMonths = LocalDate.ofEpochDay(jAddExact);
                localDatePlusMonths.getClass();
            } else {
                if (!(xt3Var instanceof bu3)) {
                    throw new wv2();
                }
                localDatePlusMonths = localDate.plusMonths(Math.multiplyExact(j, ((bu3) xt3Var).d));
            }
            return new ea8(localDatePlusMonths);
        } catch (Exception e) {
            if (!(e instanceof DateTimeException) && !(e instanceof ArithmeticException)) {
                throw e;
            }
            throw new at3("The result of adding " + j + " of " + xt3Var + " to " + ea8Var + " is out of LocalDate range.", e, (byte) 0);
        }
    }

    public static final ea8 c(ea8 ea8Var, zq3 zq3Var) {
        ea8Var.getClass();
        LocalDate localDate = ea8Var.q;
        try {
            long j = zq3Var.a;
            LocalDate localDatePlusMonths = j != 0 ? localDate.plusMonths(j) : localDate;
            int i = zq3Var.b;
            if (i != 0) {
                localDatePlusMonths = localDatePlusMonths.plusDays(i);
            }
            return new ea8(localDatePlusMonths);
        } catch (DateTimeException unused) {
            throw new at3("The result of adding " + localDate + " to " + ea8Var + " is out of LocalDate range.", (byte) 0);
        }
    }
}
