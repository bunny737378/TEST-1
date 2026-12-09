package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vqf {
    public static final uqf Companion = new uqf();
    public final pqf a;
    public final t2f b;

    public /* synthetic */ vqf(int i, pqf pqfVar, t2f t2fVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, tqf.a.e());
            throw null;
        }
        this.a = pqfVar;
        this.b = t2fVar;
    }

    public final t2f a() {
        return this.b;
    }

    public final pqf b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vqf)) {
            return false;
        }
        vqf vqfVar = (vqf) obj;
        return e77.i(this.a, vqfVar.a) && e77.i(this.b, vqfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SimklUserSettingsResponse(user=" + this.a + ", account=" + this.b + ")";
    }
}
