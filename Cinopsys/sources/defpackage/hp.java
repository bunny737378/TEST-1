package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class hp implements gq {
    public final String a;
    public final boolean b;
    public final Map c;

    public hp(String str, boolean z) {
        this.a = str;
        this.b = z;
        this.c = jk8.S(new k3b("active_type", str), new k3b("had_top_hit", String.valueOf(z)));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hp)) {
            return false;
        }
        hp hpVar = (hp) obj;
        return this.a.equals(hpVar.a) && this.b == hpVar.b;
    }

    @Override // defpackage.gq
    public final String getName() {
        return "search_result_tap";
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SearchResultTap(activeType=" + this.a + ", hadTopHit=" + this.b + ")";
    }
}
