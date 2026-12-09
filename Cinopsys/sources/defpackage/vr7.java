package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class vr7 implements zr7 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final List e;

    public vr7(int i, String str, String str2, String str3, List list) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vr7)) {
            return false;
        }
        vr7 vr7Var = (vr7) obj;
        return e77.i(this.a, vr7Var.a) && e77.i(this.b, vr7Var.b) && e77.i(this.c, vr7Var.c) && this.d == vr7Var.d && this.e.equals(vr7Var.e);
    }

    public final int hashCode() {
        int iE = bjb.e(this.a.hashCode() * 31, 31, this.b);
        String str = this.c;
        return this.e.hashCode() + bjb.b(this.d, (iE + (str == null ? 0 : str.hashCode())) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("LikedList(listBackendId=", this.a, ", title=", this.b, ", ownerUsername=");
        cg5.w(this.d, this.c, ", itemCount=", ", posterUrls=", sbT);
        return ee6.i(")", sbT, this.e);
    }
}
