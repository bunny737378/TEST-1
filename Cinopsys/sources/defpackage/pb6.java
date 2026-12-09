package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class pb6 {
    public final boolean a;
    public final String b;
    public final int c;
    public final float d;
    public final List e;

    public pb6(boolean z, String str, int i, float f, List list) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = i;
        this.d = f;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pb6)) {
            return false;
        }
        pb6 pb6Var = (pb6) obj;
        return this.a == pb6Var.a && e77.i(this.b, pb6Var.b) && this.c == pb6Var.c && Float.compare(this.d, pb6Var.d) == 0 && this.e.equals(pb6Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fk2.b(this.d, bjb.b(this.c, bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HeroMedium(isMovie=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", minutes=");
        sb.append(this.c);
        sb.append(", share=");
        sb.append(this.d);
        sb.append(", plays=");
        return ee6.i(")", sb, this.e);
    }
}
