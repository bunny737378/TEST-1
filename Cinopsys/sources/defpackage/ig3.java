package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ig3 {
    public static final hg3 Companion = new hg3();
    public final xr2 a;
    public final xr2 b;
    public final xr2 c;
    public final xr2 d;
    public final xr2 e;
    public final String f;
    public final boolean g;
    public final euh h;

    public /* synthetic */ ig3(int i, xr2 xr2Var, xr2 xr2Var2, xr2 xr2Var3, xr2 xr2Var4, xr2 xr2Var5, String str, boolean z, euh euhVar) {
        if (32 != (i & 32)) {
            n7b.c0(i, 32, gg3.a.e());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = xr2Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = xr2Var2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = xr2Var3;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = xr2Var4;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = xr2Var5;
        }
        this.f = str;
        if ((i & 64) == 0) {
            this.g = false;
        } else {
            this.g = z;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = euhVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ig3)) {
            return false;
        }
        ig3 ig3Var = (ig3) obj;
        return e77.i(this.a, ig3Var.a) && e77.i(this.b, ig3Var.b) && e77.i(this.c, ig3Var.c) && e77.i(this.d, ig3Var.d) && e77.i(this.e, ig3Var.e) && e77.i(this.f, ig3Var.f) && this.g == ig3Var.g && e77.i(this.h, ig3Var.h);
    }

    public final int hashCode() {
        xr2 xr2Var = this.a;
        int iHashCode = (xr2Var == null ? 0 : xr2Var.hashCode()) * 31;
        xr2 xr2Var2 = this.b;
        int iHashCode2 = (iHashCode + (xr2Var2 == null ? 0 : xr2Var2.hashCode())) * 31;
        xr2 xr2Var3 = this.c;
        int iHashCode3 = (iHashCode2 + (xr2Var3 == null ? 0 : xr2Var3.hashCode())) * 31;
        xr2 xr2Var4 = this.d;
        int iHashCode4 = (iHashCode3 + (xr2Var4 == null ? 0 : xr2Var4.hashCode())) * 31;
        xr2 xr2Var5 = this.e;
        int iD = tb2.d(bjb.e((iHashCode4 + (xr2Var5 == null ? 0 : xr2Var5.hashCode())) * 31, 31, this.f), 31, this.g);
        euh euhVar = this.h;
        return iD + (euhVar != null ? euhVar.hashCode() : 0);
    }

    public final String toString() {
        return "CreateCommentRequest(movie=" + this.a + ", show=" + this.b + ", season=" + this.c + ", episode=" + this.d + ", list=" + this.e + ", comment=" + this.f + ", spoiler=" + this.g + ", gif=" + this.h + ")";
    }

    public ig3(xr2 xr2Var, xr2 xr2Var2, xr2 xr2Var3, xr2 xr2Var4, xr2 xr2Var5, String str, boolean z, euh euhVar, int i) {
        xr2Var = (i & 1) != 0 ? null : xr2Var;
        xr2Var2 = (i & 2) != 0 ? null : xr2Var2;
        xr2Var3 = (i & 4) != 0 ? null : xr2Var3;
        xr2Var4 = (i & 8) != 0 ? null : xr2Var4;
        xr2Var5 = (i & 16) != 0 ? null : xr2Var5;
        str.getClass();
        this.a = xr2Var;
        this.b = xr2Var2;
        this.c = xr2Var3;
        this.d = xr2Var4;
        this.e = xr2Var5;
        this.f = str;
        this.g = z;
        this.h = euhVar;
    }
}
