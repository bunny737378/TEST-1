package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b3j {
    public final ynh a;
    public final a3j b;

    public b3j(ynh ynhVar, a3j a3jVar) {
        ynhVar.getClass();
        this.a = ynhVar;
        this.b = a3jVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3j)) {
            return false;
        }
        b3j b3jVar = (b3j) obj;
        return e77.i(this.a, b3jVar.a) && this.b == b3jVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "WatchProviderWithType(provider=" + this.a + ", type=" + this.b + ")";
    }
}
