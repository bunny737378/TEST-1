package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nl0 {
    public final boolean a;
    public final boolean b;
    public final String c;

    public nl0(String str, boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
        this.c = str;
    }

    public static nl0 a(nl0 nl0Var, String str, int i) {
        boolean z = (i & 2) != 0 ? nl0Var.b : true;
        if ((i & 4) != 0) {
            str = nl0Var.c;
        }
        nl0Var.getClass();
        return new nl0(str, false, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nl0)) {
            return false;
        }
        nl0 nl0Var = (nl0) obj;
        return this.a == nl0Var.a && this.b == nl0Var.b && e77.i(this.c, nl0Var.c);
    }

    public final int hashCode() {
        int iD = tb2.d(Boolean.hashCode(this.a) * 31, 31, this.b);
        String str = this.c;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return tb2.q(bvc.o("AuthCallbackUiState(isLoading=", this.a, ", isSuccess=", this.b, ", error="), this.c, ")");
    }
}
