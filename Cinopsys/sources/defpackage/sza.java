package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class sza {
    public final ArrayList a;
    public final ArrayList b;
    public final ArrayList c;
    public final ArrayList d;
    public final List e;

    public sza(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, List list) {
        arrayList3.getClass();
        arrayList4.getClass();
        this.a = arrayList;
        this.b = arrayList2;
        this.c = arrayList3;
        this.d = arrayList4;
        this.e = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sza)) {
            return false;
        }
        sza szaVar = (sza) obj;
        return this.a.equals(szaVar.a) && this.b.equals(szaVar.b) && this.c.equals(szaVar.c) && this.d.equals(szaVar.d) && this.e.equals(szaVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + ee6.g(this.d, ee6.g(this.c, ee6.g(this.b, this.a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OwnWatchedResult(shows=");
        sb.append(this.a);
        sb.append(", movies=");
        sb.append(this.b);
        sb.append(", showBackendIds=");
        sb.append(this.c);
        sb.append(", movieBackendIds=");
        sb.append(this.d);
        sb.append(", extractedColors=");
        return ee6.i(")", sb, this.e);
    }
}
