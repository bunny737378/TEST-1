package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class one {
    public static final nne Companion = new nne();
    public static final zj7[] c = {e77.H(ip7.t, new s1e((byte) 17)), null};
    public final mz1 a;
    public final String b;

    public /* synthetic */ one(int i, mz1 mz1Var, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, mne.a.e());
            throw null;
        }
        this.a = mz1Var;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof one)) {
            return false;
        }
        one oneVar = (one) obj;
        return this.a == oneVar.a && e77.i(this.b, oneVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ShareRating(source=" + this.a + ", value=" + this.b + ")";
    }

    public one(mz1 mz1Var, String str) {
        str.getClass();
        this.a = mz1Var;
        this.b = str;
    }
}
