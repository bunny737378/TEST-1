package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class yhk {
    public final i60 a;
    public final a85 b;

    public /* synthetic */ yhk(i60 i60Var, a85 a85Var) {
        this.a = i60Var;
        this.b = a85Var;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof yhk)) {
            return false;
        }
        yhk yhkVar = (yhk) obj;
        return dtk.i(this.a, yhkVar.a) && dtk.i(this.b, yhkVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    public final String toString() {
        pq6 pq6Var = new pq6(this);
        pq6Var.d("key", this.a);
        pq6Var.d("feature", this.b);
        return pq6Var.toString();
    }
}
