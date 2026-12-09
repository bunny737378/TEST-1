package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class af4 {
    public final String a;
    public final List b;

    public af4(String str, List list) {
        str.getClass();
        this.a = str;
        this.b = list;
    }

    public final /* synthetic */ String a() {
        return this.a;
    }

    public final /* synthetic */ List b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof af4)) {
            return false;
        }
        af4 af4Var = (af4) obj;
        return e77.i(this.a, af4Var.a) && this.b.equals(af4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "DownloadedFontFamily(family=" + this.a + ", fonts=" + this.b + ')';
    }
}
