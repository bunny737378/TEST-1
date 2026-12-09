package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class fs9 extends j5a {
    public final hs9 d;

    public fs9(hs9 hs9Var) {
        super(igk.b, hs9Var.a, "monthName");
        this.d = hs9Var;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fs9) && this.d.a.equals(((fs9) obj).d.a);
    }

    public final int hashCode() {
        return this.d.a.hashCode();
    }
}
