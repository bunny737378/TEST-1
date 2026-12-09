package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class raf {
    public static final qaf Companion = new qaf();
    public static final zj7[] i = {null, null, null, e77.H(ip7.t, new b4f(12)), null, null, null, null};
    public final String a;
    public final krf b;
    public final Boolean c;
    public final List d;
    public final iff e;
    public final String f;
    public final Boolean g;
    public final Long h;

    public /* synthetic */ raf(int i2, String str, krf krfVar, Boolean bool, List list, iff iffVar, String str2, Boolean bool2, Long l) {
        if (2 != (i2 & 2)) {
            n7b.c0(i2, 2, paf.a.e());
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        this.b = krfVar;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = bool;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = list;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = iffVar;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str2;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = bool2;
        }
        if ((i2 & 128) == 0) {
            this.h = null;
        } else {
            this.h = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof raf)) {
            return false;
        }
        raf rafVar = (raf) obj;
        return e77.i(this.a, rafVar.a) && e77.i(this.b, rafVar.b) && e77.i(this.c, rafVar.c) && e77.i(this.d, rafVar.d) && e77.i(this.e, rafVar.e) && e77.i(this.f, rafVar.f) && e77.i(this.g, rafVar.g) && e77.i(this.h, rafVar.h);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31)) * 31;
        Boolean bool = this.c;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List list = this.d;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        iff iffVar = this.e;
        int iHashCode4 = (iHashCode3 + (iffVar == null ? 0 : iffVar.hashCode())) * 31;
        String str2 = this.f;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.g;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Long l = this.h;
        return iHashCode6 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "SimklHistoryShow(title=" + this.a + ", ids=" + this.b + ", useTvdbAnimeSeasons=" + this.c + ", seasons=" + this.d + ", memo=" + this.e + ", status=" + this.f + ", isRewatch=" + this.g + ", rewatchId=" + this.h + ")";
    }

    public raf(String str, krf krfVar, Boolean bool, ArrayList arrayList, iff iffVar, String str2, Boolean bool2, Long l, int i2) {
        str = (i2 & 1) != 0 ? null : str;
        bool = (i2 & 4) != 0 ? null : bool;
        arrayList = (i2 & 8) != 0 ? null : arrayList;
        iffVar = (i2 & 16) != 0 ? null : iffVar;
        str2 = (i2 & 32) != 0 ? null : str2;
        bool2 = (i2 & 64) != 0 ? null : bool2;
        l = (i2 & 128) != 0 ? null : l;
        this.a = str;
        this.b = krfVar;
        this.c = bool;
        this.d = arrayList;
        this.e = iffVar;
        this.f = str2;
        this.g = bool2;
        this.h = l;
    }
}
