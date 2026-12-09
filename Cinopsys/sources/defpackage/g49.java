package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g49 {
    public static final f49 Companion = new f49();
    public final String a;

    public /* synthetic */ g49(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, e49.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof g49) && e77.i(this.a, ((g49) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("MdblistReplyWriteRequest(content=", this.a, ")");
    }

    public g49(String str) {
        this.a = str;
    }
}
