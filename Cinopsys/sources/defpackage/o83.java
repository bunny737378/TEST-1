package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class o83 {
    public static final o83 e = new o83("*", "*", mp4.q);
    public final String a;
    public final List b;
    public final String c;
    public final String d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o83(String str, String str2, List list) {
        this(str + '/' + str2, list);
        str.getClass();
        str2.getClass();
        list.getClass();
        this.c = str;
        this.d = str2;
    }

    public final String a(String str) {
        str.getClass();
        List list = this.b;
        int iG = bn1.G(list);
        if (iG < 0) {
            return null;
        }
        int i = 0;
        while (true) {
            la6 la6Var = (la6) list.get(i);
            if (edg.x0(la6Var.a, str, true)) {
                return la6Var.b;
            }
            if (i == iG) {
                return null;
            }
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof o83)) {
            return false;
        }
        o83 o83Var = (o83) obj;
        return edg.x0(this.c, o83Var.c, true) && edg.x0(this.d, o83Var.d, true) && e77.i(this.b, o83Var.b);
    }

    public final int hashCode() {
        Locale locale = Locale.ROOT;
        String lowerCase = this.c.toLowerCase(locale);
        lowerCase.getClass();
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.d.toLowerCase(locale);
        lowerCase2.getClass();
        int iHashCode2 = lowerCase2.hashCode();
        return (this.b.hashCode() * 31) + iHashCode2 + (iHashCode * 31) + iHashCode;
    }

    public final String toString() {
        List<la6> list = this.b;
        boolean zIsEmpty = list.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        int length = str.length();
        int i = 0;
        int length2 = 0;
        for (la6 la6Var : list) {
            length2 += la6Var.b.length() + la6Var.a.length() + 3;
        }
        StringBuilder sb = new StringBuilder(length + length2);
        sb.append(str);
        int size = list.size() - 1;
        if (size >= 0) {
            while (true) {
                la6 la6Var2 = (la6) list.get(i);
                sb.append("; ");
                sb.append(la6Var2.a);
                sb.append("=");
                String str2 = la6Var2.b;
                if (ma6.a(str2)) {
                    sb.append(ma6.b(str2));
                } else {
                    sb.append(str2);
                }
                if (i == size) {
                    break;
                }
                i++;
            }
        }
        return sb.toString();
    }

    public o83(String str, List list) {
        list.getClass();
        this.a = str;
        this.b = list;
    }

    public o83(String str, String str2, String str3, ArrayList arrayList) {
        this(str3, arrayList);
        this.c = str;
        this.d = str2;
    }
}
