package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class r82 {
    public static final q82 Companion = new q82();
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public /* synthetic */ r82(int i, boolean z, boolean z2, boolean z3) {
        if ((i & 1) == 0) {
            this.a = false;
        } else {
            this.a = z;
        }
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z2;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r82)) {
            return false;
        }
        r82 r82Var = (r82) obj;
        return this.a == r82Var.a && this.b == r82Var.b && this.c == r82Var.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return lra.r(bvc.o("CheckInSharing(twitter=", this.a, ", mastodon=", this.b, ", tumblr="), this.c, ")");
    }
}
