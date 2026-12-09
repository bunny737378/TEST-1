package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d7b extends l7b {
    public final float c;

    public d7b(float f) {
        super(3);
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d7b) && Float.compare(this.c, ((d7b) obj).c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    public final String toString() {
        return "RelativeHorizontalTo(dx=" + this.c + ")";
    }
}
