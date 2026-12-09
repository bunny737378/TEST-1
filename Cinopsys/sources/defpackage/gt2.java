package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gt2 implements it2 {
    public final String a;

    public gt2(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof gt2) && this.a.equals(((gt2) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lra.p("UpdateCommentText(text=", this.a, ")");
    }
}
