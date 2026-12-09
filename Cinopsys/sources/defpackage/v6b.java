package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class v6b extends l7b {
    public final float c;

    public v6b(float f) {
        super(3);
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof v6b) && Float.compare(this.c, ((v6b) obj).c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c);
    }

    public final String toString() {
        return "HorizontalTo(x=" + this.c + ")";
    }
}
