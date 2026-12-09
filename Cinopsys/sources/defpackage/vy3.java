package defpackage;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class vy3 {
    public final String a;
    public final p26 b;

    public vy3(Set set, p26 p26Var) {
        this.a = a(set);
        this.b = p26Var;
    }

    public static String a(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            sq0 sq0Var = (sq0) it.next();
            sb.append(sq0Var.a);
            sb.append('/');
            sb.append(sq0Var.b);
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }
}
