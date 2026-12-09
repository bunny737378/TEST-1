package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class y1g {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public y1g(int i, int i2, int i3, int i4) {
        if (i < 0) {
            ds.i(tb2.k(i, "lineIndex ", " must be >= 0"));
            throw null;
        }
        if (i2 < 0) {
            ds.i(tb2.k(i2, "columnIndex ", " must be >= 0"));
            throw null;
        }
        if (i3 < 0) {
            ds.i(tb2.k(i3, "inputIndex ", " must be >= 0"));
            throw null;
        }
        if (i4 < 0) {
            ds.i(tb2.k(i4, "length ", " must be >= 0"));
            throw null;
        }
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public final y1g a(int i, int i2) {
        if (i < 0) {
            ds.l(tb2.k(i, "beginIndex ", " + must be >= 0"));
            return null;
        }
        int i3 = this.d;
        if (i > i3) {
            ds.l(bjb.i(i, i3, "beginIndex ", " must be <= length "));
            return null;
        }
        if (i2 < 0) {
            ds.l(tb2.k(i2, "endIndex ", " + must be >= 0"));
            return null;
        }
        if (i2 > i3) {
            ds.l(bjb.i(i2, i3, "endIndex ", " must be <= length "));
            return null;
        }
        if (i > i2) {
            ds.l(bjb.i(i, i2, "beginIndex ", " must be <= endIndex "));
            return null;
        }
        if (i == 0 && i2 == i3) {
            return this;
        }
        return new y1g(this.a, this.b + i, this.c + i, i2 - i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && y1g.class == obj.getClass()) {
            y1g y1gVar = (y1g) obj;
            if (this.a == y1gVar.a && this.b == y1gVar.b && this.c == y1gVar.c && this.d == y1gVar.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), Integer.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d));
    }

    public final String toString() {
        return cg5.p(cg5.s(this.a, this.b, "SourceSpan{line=", ", column=", ", input="), this.c, ", length=", this.d, "}");
    }
}
