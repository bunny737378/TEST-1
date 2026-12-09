package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class c52 implements Iterable, zc7 {
    public final char q;
    public final char t;

    static {
        new c52((char) 1, (char) 0);
    }

    public c52(char c, char c2) {
        this.q = c;
        this.t = (char) ul8.D(c, c2, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c52)) {
            return false;
        }
        char c = this.q;
        char c2 = this.t;
        if (c > c2) {
            c52 c52Var = (c52) obj;
            if (c52Var.q > c52Var.t) {
                return true;
            }
        }
        c52 c52Var2 = (c52) obj;
        return c == c52Var2.q && c2 == c52Var2.t;
    }

    public final int hashCode() {
        char c = this.q;
        char c2 = this.t;
        if (c > c2) {
            return -1;
        }
        return (c * 31) + c2;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new b52(this.q, this.t);
    }

    public final String toString() {
        return this.q + ".." + this.t;
    }
}
