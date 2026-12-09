package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class gm2 implements um2 {
    public static final fm2 Companion = new fm2();
    public final String a;

    public /* synthetic */ gm2(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, em2.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof gm2) && e77.i(this.a, ((gm2) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Alias(value=" + ((Object) ("ColorAlias(value=" + this.a + ')')) + ')';
    }
}
