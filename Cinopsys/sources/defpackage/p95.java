package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class p95 {
    public final float a;
    public final float b;
    public final float c;
    public final ArrayList d;
    public final long e;

    public p95(float f, float f2, float f3, ArrayList arrayList, long j) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = arrayList;
        this.e = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p95)) {
            return false;
        }
        p95 p95Var = (p95) obj;
        return Float.compare(this.a, p95Var.a) == 0 && Float.compare(this.b, p95Var.b) == 0 && Float.compare(this.c, p95Var.c) == 0 && this.d.equals(p95Var.d) && this.e == p95Var.e;
    }

    public final int hashCode() {
        return Long.hashCode(this.e) + ee6.g(this.d, fk2.b(this.c, fk2.b(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbT = cg5.t("FestiveRocket(launch=", this.a, ", x=", this.b, ", apexY=");
        sbT.append(this.c);
        sbT.append(", sparks=");
        sbT.append(this.d);
        sbT.append(", tint=");
        return cg5.q(sbT, this.e, ")");
    }
}
