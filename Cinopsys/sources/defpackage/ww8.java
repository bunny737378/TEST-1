package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ww8 {
    public final cng a;
    public final int b;
    public final List c;

    public ww8(cng cngVar, int i, List list) {
        list.getClass();
        this.a = cngVar;
        this.b = i;
        this.c = list;
    }

    public final cng a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public final List c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ww8)) {
            return false;
        }
        ww8 ww8Var = (ww8) obj;
        return this.a == ww8Var.a && this.b == ww8Var.b && e77.i(this.c, ww8Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PhasePlan(phase=");
        sb.append(this.a);
        sb.append(", due=");
        sb.append(this.b);
        sb.append(", batch=");
        return ee6.i(")", sb, this.c);
    }
}
