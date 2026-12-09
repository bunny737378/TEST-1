package defpackage;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class q8f {
    public static final q8f a = new q8f();
    public static final Set b = ze0.f1(new String[]{"show", "anime"});

    public static boolean a(String str, xaf xafVar) {
        String str2;
        xafVar.getClass();
        return str == null || (str2 = xafVar.c) == null || str.equals(str2);
    }

    public static boolean b(String str, xaf xafVar, String str2) {
        str.getClass();
        xafVar.getClass();
        Set setA0 = ual.a0("movie");
        Long l = xafVar.a;
        if (l == null || String.valueOf(l).equals(str)) {
            return str2 == null || setA0.contains(str2);
        }
        return false;
    }

    public static boolean c(String str, xaf xafVar, String str2) {
        str.getClass();
        xafVar.getClass();
        Long l = xafVar.a;
        if (l == null || String.valueOf(l).equals(str)) {
            return str2 == null || b.contains(str2);
        }
        return false;
    }
}
