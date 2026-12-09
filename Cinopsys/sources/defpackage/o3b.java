package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o3b {
    public final zv a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final float f;
    public final float g;

    public o3b(zv zvVar, int i, int i2, int i3, int i4, float f, float f2) {
        this.a = zvVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = f;
        this.g = f2;
    }

    public final b1d a(b1d b1dVar) {
        return b1dVar.m(((long) Float.floatToRawIntBits(this.f)) & 4294967295L);
    }

    public final long b(long j, boolean z) {
        if (z) {
            long j2 = h5h.b;
            if (h5h.c(j, j2)) {
                return j2;
            }
        }
        int i = h5h.c;
        int i2 = this.b;
        return ual.c(((int) (j >> 32)) + i2, ((int) (j & 4294967295L)) + i2);
    }

    public final int c(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return zsk.u(i, i3, i2) - i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o3b) {
            o3b o3bVar = (o3b) obj;
            if (this.a == o3bVar.a && this.b == o3bVar.b && this.c == o3bVar.c && this.d == o3bVar.d && this.e == o3bVar.e && Float.compare(this.f, o3bVar.f) == 0 && Float.compare(this.g, o3bVar.g) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.g) + fk2.b(this.f, bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ParagraphInfo(paragraph=");
        sb.append(this.a);
        sb.append(", startIndex=");
        sb.append(this.b);
        sb.append(", endIndex=");
        lra.B(sb, this.c, ", startLineIndex=", this.d, ", endLineIndex=");
        sb.append(this.e);
        sb.append(", top=");
        sb.append(this.f);
        sb.append(", bottom=");
        return bvc.k(sb, this.g, ")");
    }
}
