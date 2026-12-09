package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j88 extends gn5 {
    public final vjk x;

    public j88(vjk vjkVar) {
        this.x = vjkVar;
    }

    public final vjk b() {
        return this.x;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof j88) {
            return this.x == ((j88) obj).x;
        }
        return false;
    }

    public final int hashCode() {
        return this.x.hashCode();
    }

    public final String toString() {
        return "LoadedFontFamily(typeface=" + this.x + ")";
    }
}
