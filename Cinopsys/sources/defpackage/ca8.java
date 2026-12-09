package defpackage;

import j$.time.DateTimeException;
import j$.time.LocalDate;
import j$.time.format.DateTimeParseException;

/* JADX INFO: loaded from: classes.dex */
public final class ca8 {
    public static ea8 a(long j) {
        try {
            LocalDate localDateOfEpochDay = LocalDate.ofEpochDay(j);
            localDateOfEpochDay.getClass();
            return new ea8(localDateOfEpochDay);
        } catch (DateTimeException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public static ea8 b(ca8 ca8Var, CharSequence charSequence) {
        s0 s0VarA = da8.a();
        ca8Var.getClass();
        charSequence.getClass();
        s0VarA.getClass();
        if (s0VarA != da8.a()) {
            return (ea8) s0VarA.c(charSequence);
        }
        try {
            return new ea8(LocalDate.parse(qsh.G(charSequence.toString())));
        } catch (DateTimeParseException e) {
            throw new pt3(e);
        }
    }

    public final id7 serializer() {
        return la8.a;
    }
}
