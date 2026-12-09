package defpackage;

import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class vq3 {
    public final u47 a;
    public final er3 b;
    public final qq3 c;
    public final String d;
    public final String e;

    public vq3(u47 u47Var, er3 er3Var, qq3 qq3Var, lr3 lr3Var, String str, String str2, String str3) {
        this.a = u47Var;
        this.b = er3Var;
        this.c = qq3Var;
        this.d = str;
        this.e = str2;
    }

    public final String a(dv1 dv1Var, Locale locale) {
        if (dv1Var == null) {
            String upperCase = this.c.a.toUpperCase(Locale.ROOT);
            upperCase.getClass();
            Object[] objArrCopyOf = Arrays.copyOf(new Object[]{upperCase}, 1);
            return String.format(this.d, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
        }
        int i = dv1Var.q;
        u47 u47Var = this.a;
        if (u47Var.b(i)) {
            this.b.getClass();
            return "";
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(new Object[]{sv1.a(u47Var.q, locale, 7), sv1.a(u47Var.t, locale, 7)}, 2);
        return String.format(this.e, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length));
    }
}
