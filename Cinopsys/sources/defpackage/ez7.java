package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ez7 implements gz7 {
    public final v9g a;

    public ez7(v9g v9gVar) {
        this.a = v9gVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ez7) && this.a == ((ez7) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ToggleStatusHideFilter(filter=" + this.a + ")";
    }
}
