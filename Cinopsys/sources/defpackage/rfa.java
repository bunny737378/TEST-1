package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rfa {
    public final long a;
    public final wh9 b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final String g;
    public final long h;
    public final String i;
    public final String j;
    public final String k;
    public final Integer l;

    public rfa(long j, wh9 wh9Var, String str, int i, int i2, String str2, String str3, long j2, String str4, String str5, String str6, Integer num) {
        wh9Var.getClass();
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = wh9Var;
        this.c = str;
        this.d = i;
        this.e = i2;
        this.f = str2;
        this.g = str3;
        this.h = j2;
        this.i = str4;
        this.j = str5;
        this.k = str6;
        this.l = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rfa)) {
            return false;
        }
        rfa rfaVar = (rfa) obj;
        return this.a == rfaVar.a && this.b == rfaVar.b && e77.i(this.c, rfaVar.c) && this.d == rfaVar.d && this.e == rfaVar.e && e77.i(this.f, rfaVar.f) && e77.i(this.g, rfaVar.g) && this.h == rfaVar.h && e77.i(this.i, rfaVar.i) && e77.i(this.j, rfaVar.j) && e77.i(this.k, rfaVar.k) && e77.i(this.l, rfaVar.l);
    }

    public final int hashCode() {
        int iE = bjb.e(bjb.b(this.e, bjb.b(this.d, bjb.e(fk2.e(this.b, Long.hashCode(this.a) * 31, 31), 31, this.c), 31), 31), 31, this.f);
        String str = this.g;
        int iD = bjb.d((iE + (str == null ? 0 : str.hashCode())) * 31, 31, this.h);
        String str2 = this.i;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.j;
        int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.k;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.l;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NoteWithMedia(id=");
        sb.append(this.a);
        sb.append(", mediaType=");
        sb.append(this.b);
        sb.append(", backendId=");
        sb.append(this.c);
        sb.append(", seasonNumber=");
        sb.append(this.d);
        sb.append(", episodeNumber=");
        sb.append(this.e);
        sb.append(", noteText=");
        sb.append(this.f);
        sb.append(", updatedAt=");
        sb.append(this.g);
        sb.append(", localUpdatedAt=");
        sb.append(this.h);
        sb.append(", title=");
        sb.append(this.i);
        tb2.A(sb, ", englishTitle=", this.j, ", posterUrl=", this.k);
        sb.append(", tmdbId=");
        sb.append(this.l);
        sb.append(")");
        return sb.toString();
    }
}
