package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ohe {
    public final boolean a;
    public final i41 b;
    public final String c;
    public final long d;
    public final long e;

    public ohe(boolean z, i41 i41Var, String str, long j, long j2) {
        i41Var.getClass();
        this.a = z;
        this.b = i41Var;
        this.c = str;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ohe)) {
            return false;
        }
        ohe oheVar = (ohe) obj;
        return this.a == oheVar.a && this.b == oheVar.b && e77.i(this.c, oheVar.c) && this.d == oheVar.d && this.e == oheVar.e;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        return Long.hashCode(this.e) + bjb.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        return "LocalPrefsSnapshot(enabled=" + this.a + ", frequency=" + this.b + ", dirUri=" + this.c + ", lastTime=" + this.d + ", lastSize=" + this.e + ")";
    }
}
