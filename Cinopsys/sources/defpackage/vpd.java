package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vpd {
    public final d8e a;
    public final int b;
    public final w47 c;
    public final gca d;

    public vpd(d8e d8eVar, int i, w47 w47Var, gca gcaVar) {
        this.a = d8eVar;
        this.b = i;
        this.c = w47Var;
        this.d = gcaVar;
    }

    public final dh7 a() {
        return this.d;
    }

    public final d8e b() {
        return this.a;
    }

    public final w47 c() {
        return this.c;
    }

    public final String toString() {
        return "ScrollCaptureCandidate(node=" + this.a + ", depth=" + this.b + ", viewportBoundsInWindow=" + this.c + ", coordinates=" + this.d + ")";
    }
}
