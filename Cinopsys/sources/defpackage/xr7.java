package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class xr7 implements zr7 {
    public final String a;
    public final String b;
    public final int c;
    public final ArrayList d;

    public xr7(int i, String str, String str2, ArrayList arrayList) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = i;
        this.d = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xr7)) {
            return false;
        }
        xr7 xr7Var = (xr7) obj;
        return e77.i(this.a, xr7Var.a) && e77.i(this.b, xr7Var.b) && this.c == xr7Var.c && this.d.equals(xr7Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.b(this.c, bjb.e(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("OwnList(localId=", this.a, ", title=", this.b, ", itemCount=");
        sbT.append(this.c);
        sbT.append(", posterUrls=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
