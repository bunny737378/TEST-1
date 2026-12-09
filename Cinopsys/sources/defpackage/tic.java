package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class tic implements g8b {
    public static final cic Companion = new cic();
    public final f4g a;
    public final bic b;
    public final sic c;
    public final String d;

    public /* synthetic */ tic(int i, f4g f4gVar, bic bicVar, sic sicVar, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, zhc.a.e());
            throw null;
        }
        this.a = f4gVar;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bicVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = sicVar;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tic)) {
            return false;
        }
        tic ticVar = (tic) obj;
        return e77.i(this.a, ticVar.a) && this.b == ticVar.b && e77.i(this.c, ticVar.c) && e77.i(this.d, ticVar.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        bic bicVar = this.b;
        int iHashCode2 = (iHashCode + (bicVar == null ? 0 : bicVar.hashCode())) * 31;
        sic sicVar = this.c;
        int iHashCode3 = (iHashCode2 + (sicVar == null ? 0 : sicVar.hashCode())) * 31;
        String str = this.d;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PurchaseButtonComponent(stack=");
        sb.append(this.a);
        sb.append(", action=");
        sb.append(this.b);
        sb.append(", method=");
        sb.append(this.c);
        sb.append(", name=");
        return tb2.p(sb, this.d, ')');
    }
}
