package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class t27 {
    public final int a;
    public final int b;
    public final Map c;

    public /* synthetic */ t27(int i, int i2, int i3, Map map) {
        this((i3 & 1) != 0 ? -1 : i, (i3 & 2) != 0 ? -1 : i2, (i3 & 4) != 0 ? np4.q : map);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t27)) {
            return false;
        }
        t27 t27Var = (t27) obj;
        return this.a == t27Var.a && this.b == t27Var.b && e77.i(this.c, t27Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return "InsertedViewInfo(mainViewId=" + this.a + ", complexViewId=" + this.b + ", children=" + this.c + ')';
    }

    public t27(int i, int i2, Map map) {
        this.a = i;
        this.b = i2;
        this.c = map;
    }
}
