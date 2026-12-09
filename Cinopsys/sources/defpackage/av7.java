package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class av7 {
    public final List a;
    public final Map b;
    public final float c;

    public av7(List list, Map map, float f) {
        this.a = list;
        this.b = map;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof av7)) {
            return false;
        }
        av7 av7Var = (av7) obj;
        return this.a.equals(av7Var.a) && this.b.equals(av7Var.b) && Float.compare(this.c, av7Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + bvc.f(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LineLayout(points=");
        sb.append(this.a);
        sb.append(", labels=");
        sb.append(this.b);
        sb.append(", bottom=");
        return bvc.k(sb, this.c, ")");
    }
}
