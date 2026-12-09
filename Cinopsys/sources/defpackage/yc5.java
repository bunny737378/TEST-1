package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class yc5 {
    public final boolean a;
    public final u47 b;
    public final u47 c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final List h;

    public yc5(boolean z, u47 u47Var, u47 u47Var2, boolean z2, boolean z3, boolean z4, boolean z5, ArrayList arrayList, int i) {
        z3 = (i & 32) != 0 ? false : z3;
        z4 = (i & 64) != 0 ? true : z4;
        List list = (i & 256) != 0 ? mp4.q : arrayList;
        this.a = z;
        this.b = u47Var;
        this.c = u47Var2;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yc5)) {
            return false;
        }
        yc5 yc5Var = (yc5) obj;
        return this.a == yc5Var.a && this.b.equals(yc5Var.b) && this.c.equals(yc5Var.c) && this.d == yc5Var.d && this.e == yc5Var.e && this.f == yc5Var.f && this.g == yc5Var.g && this.h.equals(yc5Var.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + tb2.d(tb2.d(tb2.d(tb2.d((((this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31) + 1237) * 31, 31, this.d), 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilterSheetConfig(isShowsMode=");
        sb.append(this.a);
        sb.append(", yearRange=");
        sb.append(this.b);
        sb.append(", runtimeRange=");
        sb.append(this.c);
        sb.append(", showEpisodeTypes=false, showLanguages=");
        sb.append(this.d);
        sb.append(", singleLanguage=");
        ee6.t(sb, this.e, ", showYears=", this.f, ", canExclude=");
        sb.append(this.g);
        sb.append(", watchProviderOptions=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
