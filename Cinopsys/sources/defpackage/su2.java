package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class su2 {
    public final String a;
    public final String b;
    public final ArrayList c;
    public final LinkedHashMap d;

    public su2(String str, String str2, ArrayList arrayList, LinkedHashMap linkedHashMap) {
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof su2)) {
            return false;
        }
        su2 su2Var = (su2) obj;
        return e77.i(this.a, su2Var.a) && e77.i(this.b, su2Var.b) && this.c.equals(su2Var.c) && this.d.equals(su2Var.d);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return this.d.hashCode() + ee6.g(this.c, (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbT = tb2.t("ModerationUndo(blockedKey=", this.a, ", hiddenRef=", this.b, ", comments=");
        sbT.append(this.c);
        sbT.append(", replies=");
        sbT.append(this.d);
        sbT.append(")");
        return sbT.toString();
    }
}
