package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class uaf {
    public static final taf Companion = new taf();
    public static final zj7[] c;
    public final List a;
    public final List b;

    static {
        b4f b4fVar = new b4f((byte) 13);
        ip7 ip7Var = ip7.t;
        c = new zj7[]{e77.H(ip7Var, b4fVar), e77.H(ip7Var, new b4f((byte) 14))};
    }

    public /* synthetic */ uaf(int i, List list, List list2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
    }

    public final List a() {
        return this.b;
    }

    public final List b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uaf)) {
            return false;
        }
        uaf uafVar = (uaf) obj;
        return e77.i(this.a, uafVar.a) && e77.i(this.b, uafVar.b);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "SimklHistoryWriteRequest(shows=" + this.a + ", movies=" + this.b + ")";
    }

    public uaf(List list, List list2) {
        this.a = list;
        this.b = list2;
    }

    public /* synthetic */ uaf(ArrayList arrayList) {
        this(arrayList, null);
    }
}
