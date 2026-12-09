package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tm2 implements um2 {
    public static final sm2 Companion = new sm2();
    public final int a;

    public /* synthetic */ tm2(int i, int i2) {
        if (1 == (i & 1)) {
            this.a = i2;
        } else {
            n7b.c0(i, 1, rm2.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tm2) && this.a == ((tm2) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return cg5.o(new StringBuilder("Hex(value="), this.a, ')');
    }
}
