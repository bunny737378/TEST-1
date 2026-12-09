package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a0j {
    public final Object a;
    public final uzi b;
    public int c;
    public boolean d;

    public a0j(Object obj) {
        uzi uziVar = new uzi();
        this.a = obj;
        this.b = uziVar;
        this.c = 0;
        this.d = false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a0j) {
            a0j a0jVar = (a0j) obj;
            if (e77.i(this.a, a0jVar.a) && this.b == a0jVar.b && this.c == a0jVar.c && this.d == a0jVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        return Boolean.hashCode(this.d) + bjb.b(this.c, (this.b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31)) * 31, 31);
    }

    public final String toString() {
        return "Entry(key=" + this.a + ", store=" + this.b + ", refCount=" + this.c + ", isDisposable=" + this.d + ")";
    }
}
