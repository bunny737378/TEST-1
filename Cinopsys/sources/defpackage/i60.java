package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class i60 {
    public final int a;
    public final pe8 b;
    public final e50 c;
    public final String d;

    public i60(pe8 pe8Var, e50 e50Var, String str) {
        this.b = pe8Var;
        this.c = e50Var;
        this.d = str;
        this.a = Arrays.hashCode(new Object[]{pe8Var, e50Var, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof i60)) {
            return false;
        }
        i60 i60Var = (i60) obj;
        return dtk.i(this.b, i60Var.b) && dtk.i(this.c, i60Var.c) && dtk.i(this.d, i60Var.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
