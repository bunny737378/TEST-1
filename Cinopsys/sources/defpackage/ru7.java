package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class ru7 {
    public final av7 a;
    public final ew b;
    public final ew c;
    public final fv7 d;
    public final qu7 e;
    public final Map f;
    public final ArrayList g;
    public final float h;
    public final long i;
    public final long j;

    public ru7(av7 av7Var, ew ewVar, ew ewVar2, fv7 fv7Var, qu7 qu7Var, Map map, ArrayList arrayList, float f, long j, long j2) {
        this.a = av7Var;
        this.b = ewVar;
        this.c = ewVar2;
        this.d = fv7Var;
        this.e = qu7Var;
        this.f = map;
        this.g = arrayList;
        this.h = f;
        this.i = j;
        this.j = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ru7) {
            ru7 ru7Var = (ru7) obj;
            if (this.a.equals(ru7Var.a) && this.b == ru7Var.b && this.c == ru7Var.c && this.d.equals(ru7Var.d) && this.e.equals(ru7Var.e) && this.f.equals(ru7Var.f) && this.g.equals(ru7Var.g) && Float.compare(this.h, ru7Var.h) == 0 && ili.a(this.i, ru7Var.i) && ili.a(this.j, ru7Var.j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + bjb.d(fk2.b(this.h, ee6.g(this.g, bvc.f((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31, this.f), 31), 31), 31, this.i);
    }

    public final String toString() {
        String strI = wl2.i(this.i);
        String strI2 = wl2.i(this.j);
        StringBuilder sb = new StringBuilder("LineDrawing(layout=");
        sb.append(this.a);
        sb.append(", line=");
        sb.append(this.b);
        sb.append(", area=");
        sb.append(this.c);
        sb.append(", fill=");
        sb.append(this.d);
        sb.append(", content=");
        sb.append(this.e);
        sb.append(", labels=");
        sb.append(this.f);
        sb.append(", ticks=");
        sb.append(this.g);
        sb.append(", floor=");
        sb.append(this.h);
        sb.append(", ink=");
        return cg5.r(sb, strI, ", inkSecondary=", strI2, ")");
    }
}
