package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final class fw0 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;

    public /* synthetic */ fw0() {
        this(R.drawable.ic_trakt_icon_red, R.string.trakt_rating, R.string.backend_name_trakt, R.drawable.ic_trakt_icon_red, R.string.sync_picker_trakt_desc, false);
    }

    public final boolean a() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fw0)) {
            return false;
        }
        fw0 fw0Var = (fw0) obj;
        return this.a == fw0Var.a && this.b == fw0Var.b && this.c == fw0Var.c && this.d == fw0Var.d && this.e == fw0Var.e && this.f == fw0Var.f;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f) + bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "BackendBranding(iconRes=", ", ratingLabel=", ", nameRes=");
        lra.B(sbS, this.c, ", pickerLogoRes=", this.d, ", pickerDescriptionRes=");
        sbS.append(this.e);
        sbS.append(", monochromeIcon=");
        sbS.append(this.f);
        sbS.append(")");
        return sbS.toString();
    }

    public fw0(int i, int i2, int i3, int i4, int i5, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = z;
    }
}
