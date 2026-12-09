package defpackage;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public interface tcg {
    static {
        int i = scg.a;
    }

    Set a();

    default void b(ut5 ut5Var) {
        for (Map.Entry entry : a()) {
            ut5Var.p((String) entry.getKey(), (List) entry.getValue());
        }
    }

    boolean c();

    List d(String str);

    default String e(String str) {
        str.getClass();
        List listD = d(str);
        if (listD != null) {
            return (String) ql2.M0(listD);
        }
        return null;
    }

    boolean isEmpty();

    Set names();
}
