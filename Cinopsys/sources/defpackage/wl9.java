package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wl9 {
    public final int a;
    public final float b;
    public final float c;

    public wl9(float f, float f2, int i) {
        this.a = i;
        this.b = f;
        this.c = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wl9)) {
            return false;
        }
        wl9 wl9Var = (wl9) obj;
        return this.a == wl9Var.a && Float.compare(this.b, wl9Var.b) == 0 && Float.compare(this.c, wl9Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + fk2.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MeterSpan(index=");
        sb.append(this.a);
        sb.append(", left=");
        sb.append(this.b);
        sb.append(", right=");
        return bvc.k(sb, this.c, ")");
    }
}
