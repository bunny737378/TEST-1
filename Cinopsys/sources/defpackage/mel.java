package defpackage;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class mel {
    public final boolean a;
    public final nx6 b;
    public final onk c;
    public final String d;
    public final String e;
    public final nx6 f;
    public final nx6 g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final scl k;

    public mel(boolean z, nx6 nx6Var, onk onkVar, String str, String str2, nx6 nx6Var2, nx6 nx6Var3, boolean z2, boolean z3, boolean z4, scl sclVar) {
        nx6Var.getClass();
        onkVar.getClass();
        str.getClass();
        str2.getClass();
        nx6Var2.getClass();
        nx6Var3.getClass();
        sclVar.getClass();
        this.a = z;
        this.b = nx6Var;
        this.c = onkVar;
        this.d = str;
        this.e = str2;
        this.f = nx6Var2;
        this.g = nx6Var3;
        this.h = z2;
        this.i = z3;
        this.j = z4;
        this.k = sclVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mel)) {
            return false;
        }
        mel melVar = (mel) obj;
        return this.a == melVar.a && this.b.equals(melVar.b) && e77.i(this.c, melVar.c) && e77.i(this.d, melVar.d) && e77.i(this.e, melVar.e) && this.f.equals(melVar.f) && this.g.equals(melVar.g) && this.h == melVar.h && this.i == melVar.i && this.j == melVar.j && e77.i(this.k, melVar.k);
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), this.b, this.c, this.d, this.e, this.f, this.g, Boolean.valueOf(this.h), Boolean.valueOf(this.i), Boolean.valueOf(this.j));
    }

    public final String toString() {
        boolean z = this.a;
        int length = String.valueOf(z).length();
        nx6 nx6Var = this.b;
        int length2 = String.valueOf(nx6Var).length();
        onk onkVar = this.c;
        int length3 = String.valueOf(onkVar).length();
        String str = this.d;
        int length4 = String.valueOf(str).length();
        String str2 = this.e;
        int length5 = String.valueOf(str2).length();
        nx6 nx6Var2 = this.f;
        int length6 = String.valueOf(nx6Var2).length();
        nx6 nx6Var3 = this.g;
        int length7 = String.valueOf(nx6Var3).length();
        boolean z2 = this.h;
        int length8 = String.valueOf(z2).length();
        boolean z3 = this.i;
        int length9 = String.valueOf(z3).length();
        boolean z4 = this.j;
        int length10 = String.valueOf(z4).length();
        scl sclVar = this.k;
        StringBuilder sb = new StringBuilder(length + 59 + length2 + 9 + length3 + 10 + length4 + 17 + length5 + 30 + length6 + 30 + length7 + 24 + length8 + 26 + length9 + 20 + length10 + 14 + String.valueOf(sclVar).length() + 1);
        sb.append("SharedStorageInfo(shouldUseSharedStorage=");
        sb.append(z);
        sb.append(", enabledBackings=");
        sb.append(nx6Var);
        sb.append(", secret=");
        sb.append(onkVar);
        sb.append(", dirPath=");
        sb.append(str);
        sb.append(", gmsCoreDirPath=");
        sb.append(str2);
        sb.append(", includeStaticConfigPackages=");
        sb.append(nx6Var2);
        sb.append(", excludeStaticConfigPackages=");
        sb.append(nx6Var3);
        sb.append(", hasStorageInfoFromGms=");
        sb.append(z2);
        sb.append(", allowEmptySnapshotToken=");
        sb.append(z3);
        sb.append(", enableCommitV2Api=");
        sb.append(z4);
        sb.append(", clientFlags=");
        sb.append(sclVar);
        sb.append(')');
        return sb.toString();
    }
}
