package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class fbh {
    public static final ebh Companion = new ebh();
    public static final zj7[] g = {null, null, null, null, null, e77.H(ip7.t, new neg(25))};
    public final lzg a;
    public final Boolean b;
    public final lzg c;
    public final js6 d;
    public final abh e;
    public final List f;

    public /* synthetic */ fbh(int i, lzg lzgVar, Boolean bool, lzg lzgVar2, js6 js6Var, abh abhVar, List list) {
        if (9 != (i & 9)) {
            n7b.c0(i, 9, dbh.a.e());
            throw null;
        }
        this.a = lzgVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = lzgVar2;
        }
        this.d = js6Var;
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = abhVar;
        }
        if ((i & 32) == 0) {
            this.f = mp4.q;
        } else {
            this.f = list;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fbh)) {
            return false;
        }
        fbh fbhVar = (fbh) obj;
        return e77.i(this.a, fbhVar.a) && e77.i(this.b, fbhVar.b) && e77.i(this.c, fbhVar.c) && e77.i(this.d, fbhVar.d) && e77.i(this.e, fbhVar.e) && e77.i(this.f, fbhVar.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        lzg lzgVar = this.c;
        int iHashCode3 = (this.d.hashCode() + ((iHashCode2 + (lzgVar == null ? 0 : lzgVar.hashCode())) * 31)) * 31;
        abh abhVar = this.e;
        return this.f.hashCode() + ((iHashCode3 + (abhVar != null ? abhVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "Item(title=" + this.a + ", visible=" + this.b + ", description=" + this.c + ", icon=" + this.d + ", connector=" + this.e + ", overrides=" + this.f + ')';
    }
}
