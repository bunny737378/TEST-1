package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b52 extends x42 {
    public final int q;
    public boolean t;
    public int u;

    public b52(char c, char c2) {
        this.q = c2;
        boolean z = c <= c2;
        this.t = z;
        this.u = z ? c : c2;
    }

    @Override // defpackage.x42
    public final char a() {
        int i = this.u;
        if (i != this.q) {
            this.u = i + 1;
        } else {
            if (!this.t) {
                w46.b();
                return (char) 0;
            }
            this.t = false;
        }
        return (char) i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t;
    }
}
