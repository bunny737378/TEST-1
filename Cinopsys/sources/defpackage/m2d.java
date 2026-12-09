package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m2d extends a7e {
    public final a7e h;
    public final int i;

    public m2d(a7e a7eVar, int i) {
        this.h = a7eVar;
        this.i = i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof m2d)) {
            return false;
        }
        m2d m2dVar = (m2d) obj;
        return m2dVar.h.equals(this.h) && m2dVar.i == this.i;
    }

    public final int hashCode() {
        return this.h.hashCode() + (this.i * 31);
    }
}
