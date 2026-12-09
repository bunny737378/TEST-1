package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class iwf {
    public final String a;
    public final String b;
    public final boolean c;
    public final mx6 d;
    public final ArrayList e;

    public iwf(String str, String str2, boolean z, mx6 mx6Var, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        mx6Var.getClass();
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = mx6Var;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwf)) {
            return false;
        }
        iwf iwfVar = (iwf) obj;
        return e77.i(this.a, iwfVar.a) && e77.i(this.b, iwfVar.b) && this.c == iwfVar.c && e77.i(this.d, iwfVar.d) && this.e.equals(iwfVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fk2.d(this.d, tb2.d(bjb.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("SmartListDisplayItem(localId=", this.a, ", name=", this.b, ", isSynced=");
        sbT.append(this.c);
        sbT.append(", filterChips=");
        sbT.append(this.d);
        sbT.append(", previewPosters=");
        sbT.append(this.e);
        sbT.append(")");
        return sbT.toString();
    }
}
