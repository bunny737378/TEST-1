package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class mo implements gq {
    public final String a;
    public final String b;
    public final Map c;

    public mo(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = str2;
        this.c = jk8.S(new k3b("badge", str), new k3b("level", str2));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mo)) {
            return false;
        }
        mo moVar = (mo) obj;
        return e77.i(this.a, moVar.a) && e77.i(this.b, moVar.b);
    }

    @Override // defpackage.gq
    public final String getName() {
        return "achievement_celebrated";
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("AchievementCelebrated(badge=", this.a, ", level=", this.b, ")");
    }
}
