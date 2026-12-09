package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class w92 {
    public static final v92 Companion = new v92();
    public static final zj7[] c = {e77.H(ip7.t, new wg(19)), null};
    public final u92 a;
    public final String b;

    public /* synthetic */ w92(int i, u92 u92Var, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, s92.a.e());
            throw null;
        }
        this.a = u92Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof w92)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        String lowerCase = this.b.toLowerCase(locale);
        lowerCase.getClass();
        w92 w92Var = (w92) obj;
        String lowerCase2 = w92Var.b.toLowerCase(locale);
        lowerCase2.getClass();
        return lowerCase.equals(lowerCase2) && this.a == w92Var.a;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Checksum(algorithm=");
        sb.append(this.a);
        sb.append(", value=");
        return tb2.p(sb, this.b, ')');
    }
}
