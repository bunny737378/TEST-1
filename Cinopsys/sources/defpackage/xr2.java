package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xr2 {
    public static final wr2 Companion = new wr2();
    public final ur2 a;

    public /* synthetic */ xr2(int i, ur2 ur2Var) {
        if (1 == (i & 1)) {
            this.a = ur2Var;
        } else {
            n7b.c0(i, 1, vr2.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof xr2) && e77.i(this.a, ((xr2) obj).a);
    }

    public final int hashCode() {
        return Integer.hashCode(this.a.a);
    }

    public final String toString() {
        return "CommentTraktIdWrapper(ids=" + this.a + ")";
    }

    public xr2(ur2 ur2Var) {
        this.a = ur2Var;
    }
}
