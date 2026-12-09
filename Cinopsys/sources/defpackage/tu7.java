package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class tu7 {
    public final float a;
    public final float b;
    public final List c;

    public tu7(float f, float f2, List list) {
        this.a = f;
        this.b = f2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tu7)) {
            return false;
        }
        tu7 tu7Var = (tu7) obj;
        return Float.compare(this.a, tu7Var.a) == 0 && Float.compare(this.b, tu7Var.b) == 0 && this.c.equals(tu7Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fk2.b(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return ee6.i(")", cg5.t("LineFrame(width=", this.a, ", top=", this.b, ", bottoms="), this.c);
    }
}
