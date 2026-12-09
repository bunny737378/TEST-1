package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jt6 {
    public final byte a;
    public final float b;
    public final byte c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final byte h;

    /* JADX WARN: Multi-variable type inference failed */
    public jt6(int i, float f, int i2, float f2, float f3, float f4, float f5, int i3) {
        this.a = i;
        this.b = f;
        this.c = i2;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.h = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jt6)) {
            return false;
        }
        jt6 jt6Var = (jt6) obj;
        return this.a == jt6Var.a && Float.compare(this.b, jt6Var.b) == 0 && this.c == jt6Var.c && Float.compare(this.d, jt6Var.d) == 0 && Float.compare(this.e, jt6Var.e) == 0 && Float.compare(this.f, jt6Var.f) == 0 && Float.compare(this.g, jt6Var.g) == 0 && this.h == jt6Var.h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.h) + fk2.b(this.g, fk2.b(this.f, fk2.b(this.e, fk2.b(this.d, bjb.b(this.c, fk2.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IdentitySize(avatar=");
        sb.append((int) this.a);
        sb.append(", initials=");
        sb.append(this.b);
        sb.append(", gap=");
        sb.append((int) this.c);
        sb.append(", name=");
        sb.append(this.d);
        sb.append(", nameLine=");
        tb2.z(sb, this.e, ", handle=", this.f, ", handleLine=");
        sb.append(this.g);
        sb.append(", check=");
        sb.append((int) this.h);
        sb.append(")");
        return sb.toString();
    }
}
