package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class jp implements gq {
    public final String a;
    public final String b;
    public final Map c;

    public jp(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = jk8.S(new k3b("banner_id", str), new k3b("banner_type", str2));
    }

    @Override // defpackage.gq
    public final Map a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jp)) {
            return false;
        }
        jp jpVar = (jp) obj;
        return e77.i(this.a, jpVar.a) && this.b.equals(jpVar.b);
    }

    @Override // defpackage.gq
    public final String getName() {
        return "settings_banner_click";
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return bjb.q("SettingsBannerClick(bannerId=", this.a, ", bannerType=", this.b, ")");
    }
}
