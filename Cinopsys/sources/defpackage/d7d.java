package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d7d {
    public static final c7d Companion = new c7d();
    public final String a;

    public /* synthetic */ d7d(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, b7d.a.e());
            throw null;
        }
    }

    public final String a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d7d) && e77.i(this.a, ((d7d) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("ReorderListPayload(listLocalId=", this.a, ")");
    }

    public d7d(String str) {
        str.getClass();
        this.a = str;
    }
}
