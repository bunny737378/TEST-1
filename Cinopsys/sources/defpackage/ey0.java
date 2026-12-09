package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ey0 extends fy0 {
    public static final xx0 Companion = new xx0();
    public final String b;
    public final int c;
    public final String d;
    public final String e;
    public final long f;
    public final String g;
    public final ay0 h;
    public final dy0 i;

    public /* synthetic */ ey0(int i, String str, int i2, String str2, String str3, long j, String str4, ay0 ay0Var, dy0 dy0Var) {
        if (191 != (i & 191)) {
            n7b.c0(i, 191, wx0.a.e());
            throw null;
        }
        this.b = str;
        this.c = i2;
        this.d = str2;
        this.e = str3;
        this.f = j;
        this.g = str4;
        if ((i & 64) == 0) {
            this.h = new ay0();
        } else {
            this.h = ay0Var;
        }
        this.i = dy0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ey0)) {
            return false;
        }
        ey0 ey0Var = (ey0) obj;
        return e77.i(this.b, ey0Var.b) && this.c == ey0Var.c && e77.i(this.d, ey0Var.d) && e77.i(this.e, ey0Var.e) && this.f == ey0Var.f && e77.i(this.g, ey0Var.g) && e77.i(this.h, ey0Var.h) && e77.i(this.i, ey0Var.i);
    }

    public final int hashCode() {
        return this.i.hashCode() + ((this.h.hashCode() + bjb.e(bjb.d(bjb.e(bjb.e(bjb.b(this.c, this.b.hashCode() * 31, 31), 31, this.d), 31, this.e), 31, this.f), 31, this.g)) * 31);
    }

    @Override // defpackage.xy4
    public final String toString() {
        return "Workflows(id=" + this.b + ", version=" + this.c + ", type=" + this.d + ", eventName=" + this.e + ", timestampMs=" + this.f + ", appUserID=" + this.g + ", context=" + this.h + ", properties=" + this.i + ')';
    }
}
