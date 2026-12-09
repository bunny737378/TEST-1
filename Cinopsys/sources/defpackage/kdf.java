package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class kdf {
    public final ArrayList a;
    public final boolean b;

    public kdf(ArrayList arrayList, boolean z) {
        arrayList.getClass();
        this.a = arrayList;
        this.b = z;
    }

    public final boolean a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kdf)) {
            return false;
        }
        kdf kdfVar = (kdf) obj;
        return this.a.equals(kdfVar.a) && this.b == kdfVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ItemPage(items=" + this.a + ", complete=" + this.b + ")";
    }
}
