package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class hj9 {
    public final String a;
    public final Map b;

    public hj9(String str, Map map) {
        this.a = str;
        this.b = i53.Q(map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hj9)) {
            return false;
        }
        hj9 hj9Var = (hj9) obj;
        return e77.i(this.a, hj9Var.a) && e77.i(this.b, hj9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Key(key=" + this.a + ", extras=" + this.b + ")";
    }
}
