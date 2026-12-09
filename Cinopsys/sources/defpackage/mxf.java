package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class mxf {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;

    public mxf(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mxf)) {
            return false;
        }
        mxf mxfVar = (mxf) obj;
        return this.a.equals(mxfVar.a) && this.b.equals(mxfVar.b) && this.c.equals(mxfVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ee6.g(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "SmartListReconcileActions(toInsert=" + this.a + ", toUpdate=" + this.b + ", toDeleteBackendIds=" + this.c + ")";
    }
}
