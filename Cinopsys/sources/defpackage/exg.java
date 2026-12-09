package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class exg {
    public static final dxg Companion = new dxg();
    public final String a;
    public final String b;
    public final f4g c;

    public /* synthetic */ exg(int i, String str, String str2, f4g f4gVar) {
        if (5 != (i & 5)) {
            n7b.c0(i, 5, cxg.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        this.c = f4gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof exg)) {
            return false;
        }
        exg exgVar = (exg) obj;
        return e77.i(this.a, exgVar.a) && e77.i(this.b, exgVar.b) && e77.i(this.c, exgVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return this.c.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "Tab(id=" + this.a + ", name=" + this.b + ", stack=" + this.c + ')';
    }
}
