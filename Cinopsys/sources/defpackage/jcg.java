package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jcg implements x30 {
    public final String b;

    public /* synthetic */ jcg(String str) {
        this.b = str;
    }

    public static final /* synthetic */ jcg a(String str) {
        return new jcg(str);
    }

    public final /* synthetic */ String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof jcg) {
            return e77.i(this.b, ((jcg) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return lra.p("StringAnnotation(value=", this.b, ")");
    }
}
