package defpackage;

import android.content.pm.ActivityInfo;

/* JADX INFO: loaded from: classes2.dex */
public final class wgi {
    public final ActivityInfo a;
    public final yr2 b;

    public wgi(ActivityInfo activityInfo, yr2 yr2Var) {
        this.a = activityInfo;
        this.b = yr2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wgi)) {
            return false;
        }
        wgi wgiVar = (wgi) obj;
        return e77.i(this.a, wgiVar.a) && e77.i(this.b, wgiVar.b);
    }

    public final int hashCode() {
        ActivityInfo activityInfo = this.a;
        int iHashCode = (activityInfo == null ? 0 : activityInfo.hashCode()) * 31;
        yr2 yr2Var = this.b;
        return iHashCode + (yr2Var != null ? yr2Var.hashCode() : 0);
    }

    public final String toString() {
        return "TranslateTarget(google=" + this.a + ", backend=" + this.b + ")";
    }
}
