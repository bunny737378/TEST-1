package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zzb implements z2c {
    public final th9 a;

    public zzb(th9 th9Var) {
        th9Var.getClass();
        this.a = th9Var;
    }

    public final th9 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzb) && this.a == ((zzb) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ClearGenreFilter(mediaTab=" + this.a + ")";
    }
}
