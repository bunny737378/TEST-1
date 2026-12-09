package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class mtf implements qtf {
    public static final ltf Companion = new ltf();
    public final dli a;

    public /* synthetic */ mtf(int i, dli dliVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = dliVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mtf) && e77.i(this.a, ((mtf) obj).a);
    }

    public final int hashCode() {
        dli dliVar = this.a;
        if (dliVar == null) {
            return 0;
        }
        return Integer.hashCode(dliVar.q);
    }

    public final String toString() {
        return "Fit(default=" + this.a + ')';
    }

    public mtf() {
        this.a = null;
    }
}
