package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class j2c implements z2c {
    public final y0e a;

    public j2c(y0e y0eVar) {
        this.a = y0eVar;
    }

    public final y0e a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof j2c) && this.a == ((j2c) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ToggleSectionExpanded(section=" + this.a + ")";
    }
}
