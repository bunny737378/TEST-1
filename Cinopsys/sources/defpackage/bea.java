package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bea {
    public final long a;
    public final wh9 b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final Integer g;
    public final String h;
    public final String i;
    public final long j;

    public bea(long j, wh9 wh9Var, String str, int i, int i2, String str2, Integer num, String str3, String str4, long j2) {
        wh9Var.getClass();
        str.getClass();
        str4.getClass();
        this.a = j;
        this.b = wh9Var;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = str2;
        this.g = num;
        this.h = str3;
        this.i = str4;
        this.j = j2;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.e;
    }

    public final wh9 c() {
        return this.b;
    }

    public final int d() {
        return this.d;
    }

    public final String e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bea)) {
            return false;
        }
        bea beaVar = (bea) obj;
        return this.a == beaVar.a && this.b == beaVar.b && e77.i(this.c, beaVar.c) && this.d == beaVar.d && this.e == beaVar.e && e77.i(this.f, beaVar.f) && e77.i(this.g, beaVar.g) && e77.i(this.h, beaVar.h) && e77.i(this.i, beaVar.i) && this.j == beaVar.j;
    }

    public final String f() {
        return this.f;
    }

    public final Integer g() {
        return this.g;
    }

    public final int hashCode() {
        int iB = bjb.b(this.e, bjb.b(this.d, bjb.e(fk2.e(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31), 31);
        String str = this.f;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.g;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.h;
        return Long.hashCode(this.j) + bjb.e((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31, 31, this.i);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NoteDisplayItem(noteId=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", backendId=");
        sb.append(this.c);
        sb.append(", seasonNumber=");
        sb.append(this.d);
        sb.append(", episodeNumber=");
        sb.append(this.e);
        sb.append(", title=");
        sb.append(this.f);
        sb.append(", tmdbId=");
        sb.append(this.g);
        sb.append(", posterUrl=");
        sb.append(this.h);
        sb.append(", snippet=");
        sb.append(this.i);
        sb.append(", updatedAtMillis=");
        return cg5.q(sb, this.j, ")");
    }
}
