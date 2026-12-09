package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class e99 {
    public final LinkedHashMap a;
    public final String b;

    public e99(String str, LinkedHashMap linkedHashMap) {
        this.a = linkedHashMap;
        this.b = str;
    }

    public final String a(skg skgVar) {
        return (String) this.a.get(skgVar);
    }

    public final String b() {
        return this.b;
    }

    public final boolean c() {
        ArrayList arrayList = l99.b;
        if (arrayList != null && arrayList.isEmpty()) {
            return true;
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (this.a.get((skg) obj) != null) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e99)) {
            return false;
        }
        e99 e99Var = (e99) obj;
        return this.a.equals(e99Var.a) && e77.i(this.b, e99Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Watermarks(byCategory=" + this.a + ", journalCursor=" + this.b + ")";
    }
}
