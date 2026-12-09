package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class vad {
    public final boolean a;
    public final float b;
    public final float c;
    public final long d;
    public final List e;
    public final float f;
    public final fv7 g;
    public final s96 h;
    public final dl6 i;

    public vad(boolean z, float f, float f2, long j, List list, float f3, fv7 fv7Var, s96 s96Var, dl6 dl6Var) {
        this.a = z;
        this.b = f;
        this.c = f2;
        this.d = j;
        this.e = list;
        this.f = f3;
        this.g = fv7Var;
        this.h = s96Var;
        this.i = dl6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vad)) {
            return false;
        }
        vad vadVar = (vad) obj;
        return this.a == vadVar.a && cf4.c(this.b, vadVar.b) && Float.compare(this.c, vadVar.c) == 0 && ili.a(this.d, vadVar.d) && this.e.equals(vadVar.e) && Float.compare(this.f, vadVar.f) == 0 && e77.i(this.g, vadVar.g) && e77.i(this.h, vadVar.h) && e77.i(this.i, vadVar.i);
    }

    public final int hashCode() {
        int iB = fk2.b(this.f, bjb.f(bjb.d(fk2.b(this.c, fk2.b(this.b, Boolean.hashCode(this.a) * 31, 31), 31), 31, this.d), 961, this.e), 31);
        fv7 fv7Var = this.g;
        int iHashCode = (iB + (fv7Var == null ? 0 : fv7Var.hashCode())) * 31;
        s96 s96Var = this.h;
        int iHashCode2 = (iHashCode + (s96Var == null ? 0 : s96Var.hashCode())) * 31;
        dl6 dl6Var = this.i;
        return (dl6Var != null ? dl6Var.hashCode() : 0) + iHashCode2;
    }

    public final String toString() {
        String strD = cf4.d(this.b);
        String strI = wl2.i(this.d);
        String str = "BlurredEdgeTreatment(shape=" + this.i + ")";
        StringBuilder sb = new StringBuilder("ResolvedHazeBlurStyle(blurEnabled=");
        sb.append(this.a);
        sb.append(", blurRadius=");
        sb.append(strD);
        sb.append(", noiseFactor=");
        sb.append(this.c);
        sb.append(", backgroundColor=");
        sb.append(strI);
        sb.append(", colorEffects=");
        sb.append(this.e);
        sb.append(", fallbackColorEffect=null, alpha=");
        sb.append(this.f);
        sb.append(", mask=");
        sb.append(this.g);
        sb.append(", progressive=");
        sb.append(this.h);
        sb.append(", blurredEdgeTreatment=");
        return tb2.q(sb, str, ")");
    }
}
