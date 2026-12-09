package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ds2 implements it2 {
    public final br2 a;

    public ds2(br2 br2Var) {
        this.a = br2Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ds2) && this.a == ((ds2) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeCommentSource(kind=" + this.a + ")";
    }
}
