package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class kld {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final mx6 e;
    public final ArrayList f;

    public kld(String str, String str2, boolean z, boolean z2, mx6 mx6Var, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        mx6Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = z2;
        this.e = mx6Var;
        this.f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kld)) {
            return false;
        }
        kld kldVar = (kld) obj;
        return e77.i(this.a, kldVar.a) && e77.i(this.b, kldVar.b) && this.c == kldVar.c && this.d == kldVar.d && e77.i(this.e, kldVar.e) && this.f.equals(kldVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + fk2.d(this.e, tb2.d(tb2.d(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SavedFilterDisplayItem(localId=", this.a, ", name=", this.b, ", isEditable=");
        ee6.t(sbT, this.c, ", isSynced=", this.d, ", filterChips=");
        sbT.append(this.e);
        sbT.append(", previewPosters=");
        sbT.append(this.f);
        sbT.append(")");
        return sbT.toString();
    }
}
