package defpackage;

import j$.time.LocalDateTime;
import j$.time.format.DateTimeParseException;

/* JADX INFO: loaded from: classes.dex */
public final class ma8 {
    public static oa8 a(ma8 ma8Var, String str) {
        qa8 qa8VarO = uh7.O();
        ma8Var.getClass();
        str.getClass();
        qa8VarO.getClass();
        if (qa8VarO != na8.a()) {
            return (oa8) qa8VarO.c(str);
        }
        try {
            return new oa8(LocalDateTime.parse(qsh.H(str.toString())));
        } catch (DateTimeParseException e) {
            throw new pt3(e);
        }
    }

    public final id7 serializer() {
        return sa8.a;
    }
}
