package defpackage;

import androidx.work.OverwritingInputMerger;

/* JADX INFO: loaded from: classes.dex */
public final class bdk {
    public final String a;
    public dck b;
    public final String c;
    public final String d;
    public ln3 e;
    public final ln3 f;
    public long g;
    public long h;
    public long i;
    public f63 j;
    public final int k;
    public k31 l;
    public long m;
    public long n;
    public final long o;
    public final long p;
    public boolean q;
    public hua r;
    public final int s;
    public final int t;
    public long u;
    public int v;
    public final int w;
    public String x;
    public final Boolean y;
    public static final String z = df8.g("WorkSpec");
    public static final vbd A = new vbd((byte) 23);

    public /* synthetic */ bdk(String str, dck dckVar, String str2, String str3, ln3 ln3Var, ln3 ln3Var2, long j, long j2, long j3, f63 f63Var, int i, k31 k31Var, long j4, long j5, long j6, long j7, boolean z2, hua huaVar, int i2, long j8, int i3, int i4, String str4, Boolean bool, int i5) {
        this(str, (i5 & 2) != 0 ? dck.q : dckVar, str2, (i5 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3, (i5 & 16) != 0 ? ln3.b : ln3Var, (i5 & 32) != 0 ? ln3.b : ln3Var2, (i5 & 64) != 0 ? 0L : j, (i5 & 128) != 0 ? 0L : j2, (i5 & 256) != 0 ? 0L : j3, (i5 & 512) != 0 ? f63.j : f63Var, (i5 & 1024) != 0 ? 0 : i, (i5 & 2048) != 0 ? k31.q : k31Var, (i5 & 4096) != 0 ? 30000L : j4, (i5 & 8192) != 0 ? -1L : j5, (i5 & 16384) == 0 ? j6 : 0L, (32768 & i5) != 0 ? -1L : j7, (65536 & i5) != 0 ? false : z2, (131072 & i5) != 0 ? hua.q : huaVar, (262144 & i5) != 0 ? 0 : i2, 0, (1048576 & i5) != 0 ? Long.MAX_VALUE : j8, (2097152 & i5) != 0 ? 0 : i3, (4194304 & i5) != 0 ? -256 : i4, (8388608 & i5) != 0 ? null : str4, (i5 & 16777216) != 0 ? Boolean.FALSE : bool);
    }

    public static bdk b(bdk bdkVar, String str, dck dckVar, String str2, ln3 ln3Var, int i, long j, int i2, int i3, long j2, int i4, int i5) {
        String str3 = (i5 & 1) != 0 ? bdkVar.a : str;
        dck dckVar2 = (i5 & 2) != 0 ? bdkVar.b : dckVar;
        String str4 = (i5 & 4) != 0 ? bdkVar.c : str2;
        String str5 = bdkVar.d;
        ln3 ln3Var2 = (i5 & 16) != 0 ? bdkVar.e : ln3Var;
        ln3 ln3Var3 = bdkVar.f;
        long j3 = bdkVar.g;
        long j4 = bdkVar.h;
        long j5 = bdkVar.i;
        f63 f63Var = bdkVar.j;
        int i6 = (i5 & 1024) != 0 ? bdkVar.k : i;
        k31 k31Var = bdkVar.l;
        long j6 = bdkVar.m;
        long j7 = (i5 & 8192) != 0 ? bdkVar.n : j;
        long j8 = bdkVar.o;
        long j9 = bdkVar.p;
        boolean z2 = bdkVar.q;
        hua huaVar = bdkVar.r;
        int i7 = (i5 & 262144) != 0 ? bdkVar.s : i2;
        int i8 = (i5 & 524288) != 0 ? bdkVar.t : i3;
        long j10 = (i5 & 1048576) != 0 ? bdkVar.u : j2;
        int i9 = (i5 & 2097152) != 0 ? bdkVar.v : i4;
        int i10 = bdkVar.w;
        String str6 = bdkVar.x;
        Boolean bool = bdkVar.y;
        str3.getClass();
        dckVar2.getClass();
        str4.getClass();
        str5.getClass();
        ln3Var2.getClass();
        ln3Var3.getClass();
        f63Var.getClass();
        k31Var.getClass();
        huaVar.getClass();
        return new bdk(str3, dckVar2, str4, str5, ln3Var2, ln3Var3, j3, j4, j5, f63Var, i6, k31Var, j6, j7, j8, j9, z2, huaVar, i7, i8, j10, i9, i10, str6, bool);
    }

    public final long a() {
        return nal.e(this.b == dck.q && this.k > 0, this.k, this.l, this.m, this.n, this.s, c(), this.g, this.i, this.h, this.u);
    }

    public final boolean c() {
        return this.h != 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bdk)) {
            return false;
        }
        bdk bdkVar = (bdk) obj;
        return e77.i(this.a, bdkVar.a) && this.b == bdkVar.b && e77.i(this.c, bdkVar.c) && e77.i(this.d, bdkVar.d) && e77.i(this.e, bdkVar.e) && e77.i(this.f, bdkVar.f) && this.g == bdkVar.g && this.h == bdkVar.h && this.i == bdkVar.i && e77.i(this.j, bdkVar.j) && this.k == bdkVar.k && this.l == bdkVar.l && this.m == bdkVar.m && this.n == bdkVar.n && this.o == bdkVar.o && this.p == bdkVar.p && this.q == bdkVar.q && this.r == bdkVar.r && this.s == bdkVar.s && this.t == bdkVar.t && this.u == bdkVar.u && this.v == bdkVar.v && this.w == bdkVar.w && e77.i(this.x, bdkVar.x) && e77.i(this.y, bdkVar.y);
    }

    public final int hashCode() {
        int iB = bjb.b(this.w, bjb.b(this.v, bjb.d(bjb.b(this.t, bjb.b(this.s, (this.r.hashCode() + tb2.d(bjb.d(bjb.d(bjb.d(bjb.d((this.l.hashCode() + bjb.b(this.k, (this.j.hashCode() + bjb.d(bjb.d(bjb.d((this.f.hashCode() + ((this.e.hashCode() + bjb.e(bjb.e((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31, this.d)) * 31)) * 31, 31, this.g), 31, this.h), 31, this.i)) * 31, 31)) * 31, 31, this.m), 31, this.n), 31, this.o), 31, this.p), 31, this.q)) * 31, 31), 31), 31, this.u), 31), 31);
        String str = this.x;
        int iHashCode = (iB + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.y;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return lra.p("{WorkSpec: ", this.a, "}");
    }

    public bdk(String str, dck dckVar, String str2, String str3, ln3 ln3Var, ln3 ln3Var2, long j, long j2, long j3, f63 f63Var, int i, k31 k31Var, long j4, long j5, long j6, long j7, boolean z2, hua huaVar, int i2, int i3, long j8, int i4, int i5, String str4, Boolean bool) {
        str.getClass();
        dckVar.getClass();
        str2.getClass();
        str3.getClass();
        ln3Var.getClass();
        ln3Var2.getClass();
        f63Var.getClass();
        k31Var.getClass();
        huaVar.getClass();
        this.a = str;
        this.b = dckVar;
        this.c = str2;
        this.d = str3;
        this.e = ln3Var;
        this.f = ln3Var2;
        this.g = j;
        this.h = j2;
        this.i = j3;
        this.j = f63Var;
        this.k = i;
        this.l = k31Var;
        this.m = j4;
        this.n = j5;
        this.o = j6;
        this.p = j7;
        this.q = z2;
        this.r = huaVar;
        this.s = i2;
        this.t = i3;
        this.u = j8;
        this.v = i4;
        this.w = i5;
        this.x = str4;
        this.y = bool;
    }
}
