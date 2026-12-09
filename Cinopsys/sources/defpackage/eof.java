package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eof {
    public final int a;
    public final int b;
    public final int c;

    public eof(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eof)) {
            return false;
        }
        eof eofVar = (eof) obj;
        return this.a == eofVar.a && this.b == eofVar.b && this.c == eofVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return bjb.r(cg5.s(this.a, this.b, "PullStats(synced=", ", failed=", ", skipped="), this.c, ")");
    }
}
