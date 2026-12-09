package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class qo6 {
    public static final qo6 b;
    public static final qo6 c;
    public static final qo6 d;
    public static final qo6 e;
    public static final qo6 f;
    public static final qo6 g;
    public static final qo6 h;
    public static final qo6 i;
    public static final List j;
    public final String a;

    static {
        qo6 qo6Var = new qo6("GET");
        b = qo6Var;
        qo6 qo6Var2 = new qo6("POST");
        c = qo6Var2;
        qo6 qo6Var3 = new qo6("PUT");
        d = qo6Var3;
        qo6 qo6Var4 = new qo6("PATCH");
        e = qo6Var4;
        qo6 qo6Var5 = new qo6("DELETE");
        f = qo6Var5;
        qo6 qo6Var6 = new qo6("HEAD");
        g = qo6Var6;
        qo6 qo6Var7 = new qo6("OPTIONS");
        h = qo6Var7;
        i = new qo6("TRACE");
        j = bn1.O(qo6Var, qo6Var2, qo6Var3, qo6Var4, qo6Var5, qo6Var6, qo6Var7);
    }

    public qo6(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof qo6) && this.a.equals(((qo6) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
