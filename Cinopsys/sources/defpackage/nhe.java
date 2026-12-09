package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nhe {
    public final boolean a;
    public final i41 b;
    public final String c;
    public final long d;
    public final long e;

    public nhe(boolean z, i41 i41Var, String str, long j, long j2) {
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
        if (!(obj instanceof nhe)) {
            return false;
        }
        nhe nheVar = (nhe) obj;
        return this.a == nheVar.a && this.b == nheVar.b && e77.i(this.c, nheVar.c) && this.d == nheVar.d && this.e == nheVar.e;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31;
        String str = this.c;
        return Long.hashCode(this.e) + bjb.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.d);
    }

    public final String toString() {
        return "DrivePrefsSnapshot(enabled=" + this.a + ", frequency=" + this.b + ", email=" + this.c + ", lastTime=" + this.d + ", lastSize=" + this.e + ")";
    }
}
