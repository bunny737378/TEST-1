package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class u24 implements m34 {
    public final z9h a;

    public u24(z9h z9hVar) {
        this.a = z9hVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof u24) && this.a == ((u24) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeTab(tab=" + this.a + ")";
    }
}
