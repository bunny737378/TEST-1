package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vi0 extends ph0 {
    public final char F;

    public vi0(char c) {
        this.F = c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vi0) && this.F == ((vi0) obj).F;
    }

    public final int hashCode() {
        return Character.hashCode(this.F);
    }

    public final String toString() {
        return "AstUnorderedList(bulletMarker=" + this.F + ")";
    }
}
