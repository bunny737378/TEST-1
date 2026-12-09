package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class xbj implements ybj {
    public final int a;
    public final int b;
    public final Map c;

    public xbj(int i, int i2, Map map) {
        map.getClass();
        this.a = i;
        this.b = i2;
        this.c = map;
    }

    public final Map a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xbj)) {
            return false;
        }
        xbj xbjVar = (xbj) obj;
        return this.a == xbjVar.a && this.b == xbjVar.b && e77.i(this.c, xbjVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "Success(rows=", ", skipped=", ", remote=");
        sbS.append(this.c);
        sbS.append(")");
        return sbS.toString();
    }

    public /* synthetic */ xbj(int i, int i2, int i3) {
        this(i, (i3 & 2) != 0 ? 0 : i2, np4.q);
    }
}
