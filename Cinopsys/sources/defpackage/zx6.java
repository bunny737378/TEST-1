package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class zx6 {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final boolean f;
    public final ArrayList g;

    public zx6(boolean z, int i, int i2, int i3, int i4, boolean z2, ArrayList arrayList) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = z2;
        this.g = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zx6)) {
            return false;
        }
        zx6 zx6Var = (zx6) obj;
        return this.a == zx6Var.a && this.b == zx6Var.b && this.c == zx6Var.c && this.d == zx6Var.d && this.e == zx6Var.e && this.f == zx6Var.f && this.g.equals(zx6Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + tb2.d(bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31), 31), 31, this.f);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InAppReviewConfig(enabled=");
        sb.append(this.a);
        sb.append(", minDaysSinceInstall=");
        sb.append(this.b);
        sb.append(", minSessions=");
        lra.B(sb, this.c, ", minActions=", this.d, ", cooldownDays=");
        bvc.y(sb, this.e, ", promptOncePerVersion=", this.f, ", triggerEvents=");
        sb.append(this.g);
        sb.append(")");
        return sb.toString();
    }
}
