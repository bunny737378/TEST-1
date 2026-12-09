package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class igg {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final ArrayList f;

    public igg(boolean z, int i, int i2, int i3, int i4, ArrayList arrayList) {
        this.a = z;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof igg)) {
            return false;
        }
        igg iggVar = (igg) obj;
        return this.a == iggVar.a && this.b == iggVar.b && this.c == iggVar.c && this.d == iggVar.d && this.e == iggVar.e && this.f.equals(iggVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SupportPromptConfig(enabled=");
        sb.append(this.a);
        sb.append(", minDaysSinceInstall=");
        sb.append(this.b);
        sb.append(", minSessions=");
        lra.B(sb, this.c, ", minActions=", this.d, ", cooldownDays=");
        sb.append(this.e);
        sb.append(", triggerEvents=");
        sb.append(this.f);
        sb.append(")");
        return sb.toString();
    }
}
