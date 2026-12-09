package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class no implements gq {
    public final String a;
    public final String b;
    public final Map c;

    public no(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = jk8.S(new k3b("badge", str), new k3b("from", str2));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof no)) {
            return false;
        }
        no noVar = (no) obj;
        return e77.i(this.a, noVar.a) && this.b.equals(noVar.b);
    }

    @Override // defpackage.gq
    public final String getName() {
        return "achievement_opened";
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("AchievementOpened(badge=", this.a, ", from=", this.b, ")");
    }
}
